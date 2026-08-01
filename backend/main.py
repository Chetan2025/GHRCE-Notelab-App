from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from notes import router
from utils.db import Base, engine

# FastAPI app banao
app = FastAPI()

#load database

Base.metadata.create_all(bind=engine)

# Frontend se CORS error aaye isliye yeh middleware add kiya
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)


app.include_router(router.notes_router, prefix="/ghrce") # ghrce app
