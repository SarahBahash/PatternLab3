/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3.pattenrs;

/**
 *
 * @author sarah
 */
// Prototype interface
interface GameLevel extends Cloneable {
    GameLevel clone();
    void customize();
}

// Terrain
class Terrain implements GameLevel {
    private final String type;
    private final int difficulty;
    public Terrain(String type, int difficulty) {
        this.type = type; this.difficulty = difficulty;
    }
    @Override
    public GameLevel clone() {
        return new Terrain(type, difficulty);
    }
    @Override
    public void customize() {
        System.out.println("Customizing terrain: " + type);
        System.out.println("Setting terrain difficulty: " + difficulty);
    }
}

// Obstacles
class Obstacles implements GameLevel {
    private final String type;
    private final int count;
    public Obstacles(String type, int count) {
        this.type = type; this.count = count;
    }
    @Override
    public GameLevel clone() {
        return new Obstacles(type, count);
    }
    @Override
    public void customize() {
        System.out.println("Customizing obstacles: " + type);
        System.out.println("Setting obstacle count: " + count);
    }
}

class EnemyPlacements implements GameLevel {
    private final String type;
    private final int count;
    public EnemyPlacements(String type, int count) {
        this.type = type; this.count = count;}
    @Override
    public GameLevel clone() {
        return new EnemyPlacements(type, count);}
    @Override
    public void customize() {
        System.out.println("Customizing enemy placements: " + type);
        System.out.println("Setting enemy count: " + count);
    }}
public class LevelDesignTool {
    public static void main(String[] args) {
        GameLevel terrain = new Terrain("Grassy Plains", 1);
        GameLevel obstacles = new Obstacles("Trees", 5);
        GameLevel enemies = new EnemyPlacements("Goblins", 3);

        GameLevel l1t = terrain.clone(); l1t.customize();
        GameLevel l1o = obstacles.clone(); l1o.customize();
        GameLevel l1e = enemies.clone(); l1e.customize();

        GameLevel l2t = terrain.clone(); l2t.customize();
        GameLevel l2o = obstacles.clone(); l2o.customize();
        GameLevel l2e = enemies.clone(); l2e.customize();
    }
}
