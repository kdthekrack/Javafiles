class StaticDemo {
    static int count;

    static {
        count = 100;
        System.out.println("Static Block Executed");
    }

    static void show() {
        System.out.println("Static Method");
    }

    static class Inner {
        void display() {
            System.out.println("Static Nested Class");
        }
    }

    public static void main(String[] args) {
        System.out.println("Count: " + count);
        show();

        StaticDemo.Inner obj = new StaticDemo.Inner();
        obj.display();
    }
}