-- Drop tables if they exist to ensure a clean setup
DROP TABLE IF EXISTS passages;
DROP TABLE IF EXISTS vehicles;
DROP TABLE IF EXISTS stations;

-- Create the stations table
CREATE TABLE stations (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    location VARCHAR(255)
);

-- Create the vehicles table
CREATE TABLE vehicles (
    id SERIAL PRIMARY KEY,
    license_plate VARCHAR(50) NOT NULL UNIQUE,
    type VARCHAR(50) NOT NULL, -- 'Light' or 'Heavy'
    brand VARCHAR(100)
);

-- Create the passages table
CREATE TABLE passages (
    id SERIAL PRIMARY KEY,
    vehicle_id INT NOT NULL,
    station_id INT NOT NULL,
    passage_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fee NUMERIC(10, 2) NOT NULL,
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(id),
    FOREIGN KEY (station_id) REFERENCES stations(id)
);

-- Insert sample data

-- Sample stations
INSERT INTO stations (name, location) VALUES
('North Gate', 'Highway A1, KM 10'),
('South Gate', 'Highway A1, KM 50'),
('East Gate', 'Highway B2, KM 5');

-- Sample vehicles
INSERT INTO vehicles (license_plate, type, brand) VALUES
('AB-123-CD', 'Light', 'Toyota'),
('EF-456-GH', 'Heavy', 'Volvo'),
('IJ-789-KL', 'Light', 'Ford');

-- Sample passages (optional, for testing)
-- INSERT INTO passages (vehicle_id, station_id, fee) VALUES
-- (1, 1, 5.50),
-- (2, 2, 12.75);
