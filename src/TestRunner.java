public class TestRunner {
    private static void check(String input, String expected, Object actual) {
        String result = String.valueOf(actual);
        System.out.println("| " + input + " | " + expected + " | " + result + " | "
                + (expected.equals(result) ? "PASS" : "FAIL") + " |");
    }

    public static void main(String[] args) {
        System.out.println("| Input | Expected | Actual | Status |\n|---|---|---|---|");
        Patient p = new Patient("Test", 30, "Flu", 5000);
        Doctor d = new Doctor("Doc", 40, "Surgery", 100);
        check("Create patient, then doctor", "true", p.getId() != d.getId());
        Doctor bad = new Doctor(" ", 121, "", -1);
        check("Constructor: blank name", "Unknown", bad.getName());
        check("Constructor: age 121", "0", bad.getAge());
        check("Constructor: salary -1", "0.0", bad.getSalary());
        d.setAge(-5);
        check("setAge(-5) on age 40", "40", d.getAge());
        d.setName(null);
        check("setName(null)", "Doc", d.getName());
        d.setSalary(Double.NaN);
        check("setSalary(NaN)", "100.0", d.getSalary());
        p.addCharge(2000);
        check("Charge 2000 to 5000", "7000.0", p.getOutstandingBalance());
        p.payBill(3000);
        check("Pay 3000 from 7000", "4000.0", p.getOutstandingBalance());
        check("Pay 5000 from 4000 accepted?", "false", p.payBill(5000));
        for (double a : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY}) {
            check("Charge or pay " + a + " accepted?", "false", p.addCharge(a) || p.payBill(a));
        }
        check("Balance after rejections", "4000.0", p.getOutstandingBalance());
    }
}
