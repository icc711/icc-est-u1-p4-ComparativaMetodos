package models;

public class Persona {
    private String name;
    private int age;

    public int getCriterioOrdenamiento() {
        int valorNombre = 0;
        for(int i = 0; i < name.length(); i++){
            valorNombre += name.charAt(i);

        }
        return age * 100000 + valorNombre;
    }

    public Persona(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Persona [name=" + name + ", age=" + age + "]";
    }
    
}
