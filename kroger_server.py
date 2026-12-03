
import os
import json
import subprocess
import urllib.parse
from http.server import BaseHTTPRequestHandler, HTTPServer

CLIENT_ID = os.environ["KROGER_CLIENT_ID"]
CLIENT_SECRET = os.environ["KROGER_CLIENT_SECRET"]

LOCATION_ID = "03400017"


def get_token():
    result = subprocess.check_output([
        "curl", "-fsS", "--compressed",
        "--max-time", "20",
        "-X", "POST",
        "https://api.kroger.com/v1/connect/oauth2/token",
        "-u", f"{CLIENT_ID}:{CLIENT_SECRET}",
        "-H", "Content-Type: application/x-www-form-urlencoded",
        "-d", "grant_type=client_credentials&scope=product.compact"
    ])

    return json.loads(result)["access_token"]


def search_products(term):
    token = get_token()

    params = urllib.parse.urlencode({
        "filter.term": term,
        "filter.locationId": LOCATION_ID,
        "filter.limit": 20
    })

    result = subprocess.check_output([
        "curl", "-fsS", "--compressed",
        "--max-time", "20",
        "https://api.kroger.com/v1/products?" + params,
        "-H", f"Authorization: Bearer {token}"
    ])

    data = json.loads(result)
    groceries = []

    for product in data.get("data", []):
        if product.get("snapEligible") is not True:
            continue

        items = product.get("items", [])

        if not items:
            continue

        price = items[0].get("price") or {}
        regular = price.get("regular")

        if regular is None:
            continue

        categories = product.get("categories") or ["Groceries"]

        groceries.append({
            "name": product["description"],
            "price": regular,
            "description": items[0].get("size", ""),
            "category": categories[0]
        })

    return groceries


class GroceryServer(BaseHTTPRequestHandler):

    def do_GET(self):
        path = urllib.parse.urlparse(self.path)

        if path.path != "/products":
            self.send_error(404)
            return

        params = urllib.parse.parse_qs(path.query)
        term = params.get("term", ["milk"])[0]

        try:
            result = search_products(term)
            status = 200

        except Exception as e:
            print("Error:", type(e).__name__, flush=True)

            if isinstance(e, subprocess.CalledProcessError):
                print("Curl exit code:", e.returncode, flush=True)

            result = {"error": "Unable to retrieve groceries"}
            status = 502

        self.send_response(status)
        self.send_header("Content-Type", "application/json")
        self.end_headers()
        self.wfile.write(json.dumps(result).encode())


print("Kroger server running on port 8000")
print("Store: Kroger Studemont, Houston")

HTTPServer(("127.0.0.1", 8000), GroceryServer).serve_forever()
