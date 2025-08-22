db = db.getSiblingDB("linkShortener");
db.createUser({
  user: "root",
  pwd: "example",
  roles: [{ role: "readWrite", db: "linkShortener" }]
});

db.createCollection("link");

db.link.insertOne({
  original_link: "https://github.com/Henrique-Oli-Mattos",
  shorten_link: "abc123"
});