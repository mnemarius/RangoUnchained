package io.github.RangoUnchained.Model.level;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;

import io.github.RangoUnchained.Model.level.GameLevel.LevelData;
import io.github.RangoUnchained.Model.level.GameLevel.LevelData.MetaData;

public class GameFileHandler {

    private static GameFileHandler fileHandler;

    private int levelNumber;

    private GameFileHandler() {}

    public static GameFileHandler getInstance() {
        if (fileHandler == null) {
            fileHandler = new GameFileHandler();
        }
        return fileHandler;
    }

    public void setLevelNumber(int levelNumber) {
        this.levelNumber = levelNumber;
    }

    /**
     * Reads level data from a file in the internal (read-only) assets directory.
     * Used for loading predefined levels like level1.json.
     */
    public GameLevel.LevelData readLevelDataFromAssets(String path) {
        try {
            Json json = new Json();
            json.setOutputType(JsonWriter.OutputType.json);
            FileHandle file = Gdx.files.internal(path);

            GameLevel.LevelData levelData = json.fromJson(GameLevel.LevelData.class, file.readString());

            if (levelData == null) return new GameLevel.LevelData();
            return levelData;

        } catch (Exception e) {
            Gdx.app.error("FILE_HANDLER", "Failed to read internal level file: " + path, e);
            return null;
        }
    }

    /**
     * Reads checkpoint or other modifiable level data from local storage.
     */
    public GameLevel.LevelData readLevelDataFromLocal(String path) {
        try {
            Json json = new Json();
            json.setOutputType(JsonWriter.OutputType.json);
            FileHandle file = Gdx.files.local(path);

            if (!file.exists()) return null;

            GameLevel.LevelData levelData = json.fromJson(GameLevel.LevelData.class, file.readString());

            if (levelData == null) return new GameLevel.LevelData();
            return levelData;

        } catch (Exception e) {
            Gdx.app.error("FILE_HANDLER", "Failed to read local file: " + path, e);
            return null;
        }
    }

    /**
     * Writes level data (typically checkpoint or save file) to local storage.
     */
    public void writeLevelDataToLocalFile(GameLevel.LevelData levelData, String path) {
        try {
            Json json = new Json();
            json.setOutputType(JsonWriter.OutputType.json);
            FileHandle file = Gdx.files.local(path);

            if (levelData.metaData == null) {
                levelData.metaData = new MetaData();
            }

            levelData.metaData.levelnr = levelNumber;

            file.writeString(json.prettyPrint(levelData), false);
        } catch (Exception e) {
            Gdx.app.error("FILE_HANDLER", "Failed to write local file: " + path, e);
        }
    }

    /**
     * Resets the checkpoint file to default (e.g., when player exits or starts new game).
     */
    public void resetCheckpointFile() {
        GameLevel.LevelData levelData = new GameLevel.LevelData();
        levelData.metaData = new MetaData();
        levelData.metaData.progress = 0;
        levelData.metaData.levelnr = levelNumber;

        writeLevelDataToLocalFile(levelData, "levels/checkpoint.json");
        writeLevelDataToLocalFile(levelData, "levels/checkpointBackup.json");
    }
}
