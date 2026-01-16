import java.util.Objects;

abstract class Person {
    public String name;
    public enum Mood {
        HAPPY, CALM, SAD, FEAR, ANGRY 
    }
    public Mood mood;
    public Person(String name, Mood mood){
        this.name = name;
        this.mood = mood;
    }

    public int day = 1;

    @Override
    public String toString() {
        return "Person{name='" + name + "', mood=" + mood + "}";
    }

    public boolean equals(Object obj) {
        if (this == obj){
             return true;
        }
        if (obj == null || getClass() != obj.getClass()){ 
            return false;
        }
        
        Person person = (Person) obj;
        
        return mood == person.mood &&
               Objects.equals(name, person.name) &&
               Objects.equals(mood, person.mood);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, mood);
    }

    public String getName() {
        return this.name;
    }

    public Mood getMood(){
        return this.mood;
    }

    public abstract void thing_to_do();
}