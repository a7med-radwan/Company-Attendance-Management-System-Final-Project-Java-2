# نظام إدارة الحضور والغياب للشركة (Company Attendance Management System)

هذا هو المشروع النهائي لمساق برمجة 2 (جافا)، وهو عبارة عن نظام متكامل لإدارة حضور وغياب الموظفين في شركة، مع مستويات مختلفة من الصلاحيات (مدير النظام، المدير، الموظف).

## مميزات النظام (System Features)

### 1. مدير النظام (Admin)
- إضافة وإدارة المديرين.
- عرض سجلات الحضور لجميع الموظفين.
- الموافقة أو رفض طلبات الإجازة.
- التحكم الكامل في بيانات النظام.

### 2. المدير (Manager)
- إضافة وإدارة الموظفين التابعين له.
- عرض سجلات الحضور للموظفين في قسمه.
- متابعة الأداء اليومي.

### 3. الموظف (Employee)
- تسجيل الحضور والانصراف.
- عرض سجل الحضور الخاص به.
- تقديم طلبات الإجازة.

## متطلبات التشغيل (Requirements)
- **Java Development Kit (JDK)**: إصدار 19 أو أحدث.
- **IDE**: يفضل استخدام NetBeans أو IntelliJ IDEA.

## كيفية التشغيل (How to Run)
1. قم بتحميل المشروع (Clone/Download).
2. افتح المشروع باستخدام NetBeans.
3. قم ببناء المشروع (Build) لتوليد ملف `Main.jar`.
4. يمكنك تشغيل النظام مباشرة من خلال ملف `Main.java`.

---

# Company Attendance Management System

This is a comprehensive Java-based system for managing employee attendance and leave requests, developed as a final project for the Java 2 programming course.

## System Features

### 1. Admin
- Manage managers (Add/Edit).
- View attendance records for all employees.
- Approve or reject leave requests.
- Full access to system data.

### 2. Manager
- Manage employees under their supervision.
- View attendance records for their team.
- Monitor daily performance.

### 3. Employee
- Clock in and out.
- View personal attendance history.
- Submit leave requests.

## Technical Details
- **Language**: Java
- **Database**: File-based storage (`.txt` and `.data` files using Object Serialization).
- **Architecture**: Modular class design (Admin, Manager, Employee, Person).

## Requirements
- **JDK**: Version 19 or higher.
- **Built with**: NetBeans IDE.

---
**Development Team**:
Ahmed Radwan
