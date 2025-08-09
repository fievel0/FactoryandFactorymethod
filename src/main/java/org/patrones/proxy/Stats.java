package org.patrones.proxy;

import java.io.Serializable;
import java.util.Date;

public class Stats implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;

    private int level;

    private int kills;

    private int deaths;

    private Date createAt;

    private Date lastSave;


    public Stats(String name, int kills,  int level, int deaths) {
        this.name = name;
        this.kills = kills;
        this.level = level;
        this.deaths = deaths;
    }

    public String getName() {
        return name;
    }

    public Stats setName(String name) {
        this.name = name;
        return this;
    }

    public int getLevel() {
        return level;
    }

    public Stats setLevel(int level) {
        this.level = level;
        return this;
    }

    public int getKills() {
        return kills;
    }

    public Stats setKills(int kills) {
        this.kills = kills;
        return this;
    }

    public int getDeaths() {
        return deaths;
    }

    public Stats setDeaths(int deaths) {
        this.deaths = deaths;
        return this;
    }

    public Date getCreateAt() {
        return createAt;
    }

    public Stats setCreateAt(Date createAt) {
        this.createAt = createAt;
        return this;
    }

    public Date getLastSave() {
        return lastSave;
    }

    public Stats setLastSave(Date lastSave) {
        this.lastSave = lastSave;
        return this;
    }

    @Override
    public String toString() {
        return "Stats{" +
                "name='" + name + '\'' +
                ", level=" + level +
                ", kills=" + kills +
                ", deaths=" + deaths +
                ", createAt=" + createAt +
                ", lastSave=" + lastSave +
                '}';
    }
}
