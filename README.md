# Carbon Footprint Calculator

A full-stack web application that calculates a user's daily and weekly carbon footprint based on transportation and electronic device usage.


## ⚙️ How It Works

1. User enters activity details.
2. The frontend sends the data to the Spring Boot REST API.
3. The backend calculates carbon emissions.
4. Daily and weekly footprint values are generated.

## 📊 Carbon Emission Formula

- Car = Distance × 0.21
- Bike = Distance × 0.05
- Laptop = Hours × 0.05
- Mobile = Hours × 0.01

Daily Footprint = Car + Bike + Laptop + Mobile
Weekly Footprint = Daily Footprint × 7
