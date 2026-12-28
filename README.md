Name: Nana Akua Agyeibea Asare-Boye
ID Number: 10539321
Repository Link: https://github.com/asare-boye/dcit201-assignment1-java--10539321-


Terminal Output:
Your pin change from 0001 to 0011 is successful: true
Your pin change from 0006 to 0011 is unsuccessful: false
An anoumt of 2000.0 is withdrawn using new set pin: true
Caught an expection: Your phone number must start with 0 and be ten digits.

Latest Wallet Records:

Boye Nana (024****764): GHS 2120.00
Transaction History: 6
Nii Okai (026****650): GHS 30.00
Transaction History: 1

Q1 - Encapsulation:
a. Removing setBalance prevents the balance from being chanhed through uncontrolled menthods.
b. If balance id public, an external code can be used to decrese or increase the balance of MoMoWallet without the proper validations.

Q2 - Abstraction


Terminal Output:
Exception in thread "main" java.lang.Error: Unresolved compilation problem: 
        The field Vehicle.registrationNumber is not visible

        at Taxi.<init>(Taxi.java:8)
        at VehicleTest.main(VehicleTest.java:7)

getRegistration has been set to final, therefore chaning the method behaviour in subclasses is not allowed. This is to prevent the RegistrationNumber from being alerted.

Question 3 - Polymorphism
Terminal Output:
Staff Payroll
[EM-001] Akubah Asante (Salaried) 
Salary: GHS 6200.00
[EM-H002] Cal Kind (Hourly) 
Salary: GHS 27500.00
[EM-C065] Yaa Badu (Commission) 
Salary: GHS 7060.00
[EM-IN006] Joe Hulk (Intern) 
Salary: GHS 1200.00

Total Payroll: GHS 41960.00

End of Year Bonus (10%) for Akubah Asante: GHS 620.00
Custom Bonus (15%) for Akubah Asante: GHS 930.00

Staff Details
Akubah Asante is a on fixed salary.
Cal Kindis an hourly worker.
Cal Kind worked 200.0 hours
Yaa Baduis a commissioned worker.
Yaa Badu made GHS 58000.0 in sales.
Joe Hulk is a on fixed salary.

a. Compiler-Time: This is method overloading, It can be found in Payroll during the two calculateBonus methods. This compile decides which it should call.
b.Run-time Polymorphism: Shown at e.calcutePay(), e.getRole(), and System.out.println(e).
c. Though the array is stored under Employee[], java checks the specific objects that have been stored whn running the program.

Q4 - Abstraction
Terminal Output
Sending Notifications
[SMS] Sent to 0222222722: "This is a warning about COVID-..." | Cost: GHS 0.10
[Email] Sent to staff@ug.edu.gh: "This is reminder of the staff ..." | Cost: GHS 0.00
[Push] Sent to tok_etwi76590: "This is your world, take over!" | Cost: GHS 0.00
[SMS] Failed: Invalid Recipient (52687191)
Total Cost of Valid Notification is GHS 0.10
 Valid Notification Schedules
[SMS] Scheduled for 2026-12-27 12 13:00 to 0222222722
[Email] Scheduled for 2026-12-27 12 13:00 to staff@ug.edu.gh

Questions
a. Reason being because Notification has bee n marked abstract, there are certain methods


AI Use Declaration
I used AI in finding solutions with my Git commits and better understanding loops.
