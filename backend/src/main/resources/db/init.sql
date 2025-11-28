CREATE TABLE IF NOT EXISTS users (
  id SERIAL PRIMARY KEY,
  name VARCHAR(150),
  email VARCHAR(150) UNIQUE,
  password_hash VARCHAR(255),
  role VARCHAR(20),
  created_at TIMESTAMP DEFAULT now()
);

CREATE TABLE IF NOT EXISTS tickets (
  id SERIAL PRIMARY KEY,
  user_id INTEGER REFERENCES users(id),
  quantity INTEGER DEFAULT 1,
  price_cents INTEGER NOT NULL,
  status VARCHAR(20) NOT NULL,
  qr_payload TEXT,
  created_at TIMESTAMP DEFAULT now(),
  expires_at TIMESTAMP
);

CREATE TABLE IF NOT EXISTS ticket_usages (
  id SERIAL PRIMARY KEY,
  ticket_id INTEGER REFERENCES tickets(id),
  validated_by VARCHAR(150),
  validated_at TIMESTAMP DEFAULT now(),
  terminal_info TEXT
);

CREATE TABLE IF NOT EXISTS payments (
  id SERIAL PRIMARY KEY,
  ticket_id INTEGER REFERENCES tickets(id),
  provider VARCHAR(50),
  provider_payment_id VARCHAR(255),
  amount_cents INTEGER,
  status VARCHAR(20),
  created_at TIMESTAMP DEFAULT now()
);
