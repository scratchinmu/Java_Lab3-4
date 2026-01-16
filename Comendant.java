class Comendant extends Person implements people {
    public Comendant(String name, Mood mood){
        super(name, mood);
    }

    @Override
    public void fear(){
        this.mood = Mood.FEAR;
        System.out.println("Настроение коменданта изменилось на " + this.mood);
    }
    @Override
    public void nerveous(Gvozdik gvozdik){
        this.day = this.day + 1;
        if (this.mood == Mood.ANGRY){
            System.out.println("-- УБИРАЙСЯ ОТСЮДА ПРОЧЬ И БОЛЬШЕ НЕ ВОЗВРАЩАЙСЯ!!!");
            gvozdik.mood = Mood.SAD;
            System.out.println("Настроение Гвоздика изменилось на " + gvozdik.mood);
        }
    }

    @Override
    public void thing_to_do(){
        System.out.println("Скрипя зубами комендант принял бельё.");
    }
}
