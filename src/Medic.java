public class Medic extends Hero
        implements HavingSuperAbility {
    double healPoints;
    double Experience = 0.1;

    public void increaseExperience() {
        healPoints = healPoints * Experience;// я понимаю, можно было и написать просто 0.1.
        System.out.println("Опыт Medic(а) увеличился на 10%! Теперь Medic лечит: " + healPoints);
    }

    @Override
    public void applySuperAbility() {
        super.applySuperAbility();
        System.out.println("Medic применил супер исцеление");
    }
}
