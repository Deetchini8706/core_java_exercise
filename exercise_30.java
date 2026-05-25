class SwitchDemo {

    static void check(Object obj) {

        if(obj instanceof Integer) {

            System.out.println("Integer Value");

        } else if(obj instanceof String) {

            System.out.println("String Value");

        } else if(obj instanceof Double) {

            System.out.println("Double Value");

        } else {

            System.out.println("Unknown Type");
        }
    }

    public static void main(String[] args) {

        check(10);
        check("Hello");
        check(5.5);
    }
}