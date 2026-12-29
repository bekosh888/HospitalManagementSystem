# HospitalManagementSystem

Java OOP жобасы: мұрагерлік, инкапсуляция, абстракция (`Billable` интерфейсі), объектілер арасындағы байланыстар (ассоциация, агрегация, композиция) және консольдік мәзір арқылы аурухана деректерін басқару.

## Жоба құрылымы
- `src/Billable.java` — `addCharge` және `payBill` әдістері бар интерфейс.
- `src/Person.java` — базалық класс (`id`, `name`, `age`, автоматты `idGenerator`).
- `src/Patient.java` — `Person` мұрагері, `Billable` іске асырады (`diagnosis`, `outstandingBalance`).
- `src/Doctor.java` — `Person` мұрагері (`specialization`, `salary`).
- `src/Department.java` — агрегация (`Doctor[]` сілтемелерін сырттан қабылдайды).
- `src/AppointmentDetails.java` — кездесу уақыты, күні және бөлмесі.
- `src/Appointment.java` — ассоциация (`Patient`, `Doctor`) және композиция (`private final AppointmentDetails`).
- `src/Main.java` — полиморфизм демонстрациясы және `0–8` консольдік мәзірі.
- `docs/` — UML класс диаграммасы.

## Іске қосу нұсқаулығы
1. Жобаны IntelliJ IDEA-да ашыңыз.
2. `src/Main.java` файлын ашып, **Run** (`Shift + F10`) басыңыз.
3. Консолдегі `0–8` мәзірі арқылы операцияларды орындаңыз (`0` — шығу).

## Тікелей және жанама суперкласс
- **Тікелей суперкласс:** `Person` — `Patient` пен `Doctor` кластарының тікелей ата-анасы (`extends Person`).
- **Жанама суперкласс:** `Object` — Java-дағы барлық кластардың түпкі ата-анасы; `Person` арқылы `Patient` пен `Doctor`-ға өтеді. Мұны `toString()` әдісін `@Override` арқылы қайта анықтау көрсетеді.

## Тест кестесі (Step 10)
| Test scenario | Input | Expected result | Actual result |
| :--- | :--- | :--- | :--- |
| Create patient and doctor objects | 3 patients, 3 doctors in `Main` | Unique IDs across both subclasses | Passed — IDs `1`–`6` generated uniquely |
| Invalid name, age or salary | Blank name, age `-5`/`150`, negative salary | Safe constructor default or unchanged existing value | Passed — defaults (`Unknown`, `0`, `Not assigned`) / state kept |
| Charge 2000 to balance 5000 | Menu `6`, ID `1`, amount `2000` | Balance becomes `7000` | Passed — `Charge added. Balance: 7000.0` |
| Pay 3000 from balance 7000 | Menu `7`, ID `1`, amount `3000` | Balance becomes `4000` | Passed — `Payment successful. Balance: 4000.0` |
| Pay 5000 from balance 4000 | Menu `7`, ID `1`, amount `5000` | Rejected; balance unchanged | Passed — rejected, balance stays `4000.0` |
| Zero, negative or nonfinite amount | Menu `6`/`7`, ID `1`, amount `0` / `-100` | Rejected; balance unchanged | Passed — rejected, balance unchanged |
| Update a doctor specialization | Menu `8`, ID `4`, `Interventional Cardiology`, then `4` | Appointment displays updated value | Passed — appointment shows updated specialization |
| Display department / appointment | Menu `3`, Menu `4` | Correct linked objects and owned details | Passed — departments, doctors, patients, details shown |
| Unknown ID or invalid menu input | Menu `5` with `999`, menu input `abc` | Error message; menu continues | Passed — error printed, menu remained active |
| Select Exit | Menu `0` | Application terminates normally | Passed — `Exiting...`, exit code `0` |