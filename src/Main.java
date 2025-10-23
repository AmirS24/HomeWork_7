//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Hero[] hero = {new Magic(), new Medic(), new Warrior()};
    for (Hero heroes : hero) {
        heroes.applySuperAbility();
        if (heroes instanceof Medic) {
            Medic medic = (Medic) heroes;
            medic.increaseExperience();
        }
    }
}

