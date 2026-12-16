"""Check the offline app's manifest invariants using Python's standard library."""
from pathlib import Path
import unittest
import xml.etree.ElementTree as ET

ANDROID = "{http://schemas.android.com/apk/res/android}"
MANIFEST = Path(__file__).resolve().parents[1] / "app/src/main/AndroidManifest.xml"

class ManifestTests(unittest.TestCase):
    def setUp(self):
        self.root = ET.parse(MANIFEST).getroot()

    def test_no_internet_permission(self):
        for tag in ("uses-permission", "uses-permission-sdk-23"):
            for node in self.root.findall(tag):
                self.assertNotEqual(node.get(ANDROID + "name"), "android.permission.INTERNET")

    def test_application_privacy_defaults(self):
        app = self.root.find("application")
        self.assertIsNotNone(app)
        self.assertEqual(app.get(ANDROID + "allowBackup"), "false")
        self.assertEqual(app.get(ANDROID + "usesCleartextTraffic"), "false")

if __name__ == "__main__":
    unittest.main()
