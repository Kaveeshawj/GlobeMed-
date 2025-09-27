# GlobeMed — Healthcare Management System

## Project summary
GlobeMed is a modular healthcare management system that integrates **patient records**, **role-based access**, **appointment scheduling**, **billing & insurance processing**, **report generation**, and **security**. The system focuses on maintainability and extensibility by using well-known design patterns.

---

## Key features
- Role-based GUI restrictions (Doctor / Pharmacist / Receptionist / Admin)  
- Intelligent appointment scheduling with conflict prevention  
- Billing & insurance processing using modular workflows  
- Flexible report generation (medical, diagnostic, financial)  
- Authentication, encryption, and state rollback support

---

## Design patterns used
- **Decorator** — role-based GUI & dynamic permissions  
- **Mediator** — centralized appointment & billing coordination  
- **Chain of Responsibility** — insurance claim and authentication workflows  
- **Builder** — step-by-step bill/invoice construction  
- **Prototype** — cloneable billing templates  
- **Visitor** — report generation logic separation  
- **Memento** — state save/restore for critical data  
- **Bridge** — optional support for UI/data abstraction, staff hierarchies, and memory optimization

---

## Tech stack
- **Language:** Java  
- **GUI:** Swing (Standalone Desktop Application)  
- **Database:** MySQL  
- **Build Tool:** Maven  
- **UML & Docs:** UML class diagrams, screenshots, assignment report  

---

## 📸 Screenshots 
<img width="1016" height="806" alt="image" src="https://github.com/user-attachments/assets/91cafd2f-22a2-4401-ab3a-2231f1d9272f" />
*Login page showing role selection* 

<img width="1481" height="860" alt="image" src="https://github.com/user-attachments/assets/1d4abbc6-5157-4c44-a67a-e4efd5adef7d" />
*Doctor dashboard: full patient record view*  

<img width="1478" height="867" alt="image" src="https://github.com/user-attachments/assets/7c15a30f-3ff4-40c4-93db-72debb939f11" />
*Pharmacist view: prescriptions only*  

<img width="1480" height="862" alt="image" src="https://github.com/user-attachments/assets/2e914b22-0f81-41b7-8dc8-30f3a2ba880c" />
*Receptionist scheduler view with available slots*  

<img width="1480" height="863" alt="image" src="https://github.com/user-attachments/assets/6dcd6748-856e-4a09-b313-a95ea6778403" />
*Create appointment flow + conflict prevention message*

<img width="1481" height="862" alt="image" src="https://github.com/user-attachments/assets/6199ba76-b4de-4e25-b071-a0c7d6a0b54b" />
*Bill building UI showing line items added step-by-step*  

<img width="1481" height="867" alt="image" src="https://github.com/user-attachments/assets/69d6a926-bf18-4fc8-8ac8-3c7c8d18d580" />
*Insurance claim flow visual showing Chain of Responsibility handlers*  

<img width="1481" height="864" alt="image" src="https://github.com/user-attachments/assets/a8f1971d-529e-45e0-bb5f-faf495f6ca4e" />
*Generating a patient/financial report (Visitor)*  

---

## How to run (example — update to match your project)
1. Clone the repo  
   ```bash
   git clone https://github.com/Kaveeshawj/globemed.git
   cd globemed



**Author:** Kaveesha Wijeweera

---

