

public abstract class Difficulty {

    protected String name;

    protected String getName() {
        return name;
    }

    protected abstract int getVelocityX();

    protected abstract int getGravity();

    protected abstract int getPipeGap();
}
class EasyDifficulty extends Difficulty {

    protected EasyDifficulty() {
        name = "Easy";
    }

    @Override
    protected int getVelocityX() {
        return -3;
    }

    @Override
    protected int getGravity() {
        return 1;
    }

    @Override
    protected int getPipeGap() {
        return Constants.baseHeight / 2;
    }
}
class MediumDifficulty extends Difficulty {

    protected MediumDifficulty() {
        name = "Medium";
    }

    @Override
    protected int getVelocityX() {
        return -4;
    }

    @Override
    protected int getGravity() {
        return 1;
    }

    @Override
    protected int getPipeGap() {
        return Constants.baseHeight / 3;
    }
}
class HardDifficulty extends Difficulty {

    protected HardDifficulty() {
        name = "Hard";
    }

    @Override
    protected int getVelocityX() {
        return -5;
    }

    @Override
    protected int getGravity() {
        return 2;
    }

    @Override
    protected int getPipeGap() {
        return Constants.baseHeight / 5;
    }
}