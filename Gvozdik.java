class Gvozdik extends Person implements Hooligan {
    public Gvozdik(String name, Mood mood) {
        super(name, mood);
    }

    @Override
    public void thing_to_do(){
        System.out.println("Гвоздик приходит в прачечную.");
        this.day = this.day + 1;
    }

    @Override
    public void shame(){
        this.mood = Mood.CALM;
        System.out.println("Настроение Гвоздика изменилось на " + this.mood);
    }
    
    @Override
    public void sociality(Comendant comendant){
        if (Math.random() > 0.9){
            comendant.mood = Mood.ANGRY;
            System.out.println("Комендант приходит в ярость.");
        }
    }

    public void contact(backet backet){
        System.out.println(backet.describe());
    }
}