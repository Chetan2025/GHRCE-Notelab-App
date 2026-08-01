import os
from dotenv import load_dotenv

# Load .env file
load_dotenv()

RAPIDAPI_HOST = os.getenv("RAPIDAPI_HOST")
RAPIDAPI_KEY = os.getenv("RAPIDAPI_KEY")

DB_URL = os.getenv("DB_URL")