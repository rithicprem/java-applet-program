class AMIL {
    void java() {
        System.out.println("Java Programming");
    }
}

class BCA {
    void OS() {
        System.out.println("Operating System");
    }
}

class BSC_CS {
    void CWS() {
        System.out.println("Cloud Web Services");
    }
}

public class MainApp {
    public static void main(String[] args) {
        AMIL a = new AMIL();
        BCA b = new BCA();
        BSC_CS c = new BSC_CS();

        a.java();
        b.OS();
        c.CWS();
    }
}