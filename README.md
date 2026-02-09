# Autonomous Insurance Claims Processing Agent

## 📌 Project Overview
The **Autonomous Insurance Claims Processing Agent** is a full-stack application designed to automate the initial processing of insurance claims submitted through FNOL (First Notice of Loss) documents.

The system extracts key claim information from FNOL PDF/TXT files, validates mandatory fields, applies predefined business rules, and intelligently routes claims to the appropriate workflow while providing a clear explanation for each decision.

This project demonstrates document processing, rule-based automation, backend intelligence, and a modern frontend user experience.

---

## 🎯 Key Features
- Upload FNOL documents (PDF / TXT)
- Automatic extraction of insurance claim fields
- Detection of missing or inconsistent data
- Rule-based claim classification and routing
- Explanation for routing decisions
- Clean, responsive UI with Tailwind CSS
- Visual display using tables and charts

---

## 🧱 Tech Stack

### Backend
- Java 17
- Spring Boot
- REST APIs
- Apache PDFBox
- Maven

### Frontend
- React.js
- Tailwind CSS
- Recharts
- Fetch API
- Node.js & npm
---

## 📑 Extracted FNOL Fields

### Policy Information
- Policy Number
- Policyholder Name
- Policy Effective Dates

### Incident Information
- Incident Date
- Incident Time
- Location
- Description

### Involved Parties
- Claimant
- Third Parties
- Contact Details

### Asset Details
- Asset Type
- Asset ID
- Estimated Damage

### Mandatory Fields
- Claim Type
- Attachments
- Initial Estimate

---

## 🔁 Claim Routing Rules

| Condition | Routing Decision |
|--------|------------------|
| Estimated damage < ₹25,000 | Fast-track |
| Any mandatory field missing | Manual Review |
| Description contains keywords like fraud, staged, inconsistent | Investigation |
| Claim type = Injury | Specialist Queue |

---

## ⚙️ Backend Setup

### Prerequisites
- Java 17 or above
- Maven

### Run Backend
```bash
cd backend
mvn spring-boot:run

Backend runs on:

http://localhost:8080

API Endpoint:

POST /api/claims/process

🎨 Frontend Setup
Prerequisites

Node.js (18+)

npm

Run Frontend
cd frontend
npm install
npm run dev


Frontend runs on:

http://localhost:3000

🧪 Application Flow

User uploads FNOL document via UI

Frontend sends the document to backend API

Backend extracts and validates claim data

Business rules are applied

Routing decision and reasoning are generated

Frontend displays:

Extracted fields in table format

Missing fields

Routing decision

Explanation

Visual summary chart

📤 Sample Output (JSON)
{
  "extractedFields": {
    "policyNumber": "POL12345",
    "claimType": "Vehicle",
    "estimatedDamage": "20000"
  },
  "missingFields": [],
  "recommendedRoute": "Fast-track",
  "reasoning": "Estimated damage is below the threshold and all mandatory fields are present."
}

💡 Business Value

Reduces manual claim processing effort

Improves accuracy and consistency

Speeds up claim routing decisions

Enhances transparency through explanations

🚀 Future Enhancements

AI/LLM-based intelligent field extraction

OCR support for scanned documents

Authentication and role-based access

Claim history and analytics dashboard

Dockerized deployment

👤 Author

Pattabhi Ram
Java Full Stack Developer
Spring Boot | React.js | Tailwind CSS

📄 License

This project is developed for assessment purposes.

