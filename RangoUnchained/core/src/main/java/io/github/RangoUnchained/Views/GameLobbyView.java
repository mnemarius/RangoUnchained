package io.github.RangoUnchained.Views;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.ButtonGroup;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextArea;
import com.badlogic.gdx.scenes.scene2d.ui.TextField;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;

import java.util.HashMap;

import javax.swing.text.TableView;

import io.github.RangoUnchained.Controllers.GameController;
import io.github.RangoUnchained.Views.Utils.BaseScreen;
import io.github.RangoUnchained.Views.Utils.ButtonFactory;
import io.github.RangoUnchained.Views.Utils.Constants;

public class GameLobbyView extends BaseScreen {
    Table selectedRow;
    HashMap<Table, Boolean> rowSelectionMap = new HashMap<>();

    public GameLobbyView() {
        super(GameController.getInstance());
    }

    public void show() {
        super.show();
        createUI();
    }

    public void createUI(){
        Table table = new Table();
        table.setFillParent(true);

        stage.addActor(table);
        createLobbySelect(table);
        createMakeLobby(table);
    }

    public void createLobbySelect(Table table) {
        Gdx.input.setInputProcessor(stage);

        String[] rowLabels = {"Row 1", "Row 2", "Row 3", "Row 4", "Row 5"};

        for (String rowText : rowLabels) {
            // Create a nested table to act as a row
            Table row = new Table();
            row.setName(rowText); // Naming the row for identification
            row.setBackground(getSkin().newDrawable("white", Color.GRAY));

            // Add a label to the row
            Label rowLabel = new Label(rowText, getSkin());
            row.add(rowLabel).expandX().fillX().pad(5).center();
            row.add(new Label("hello", getSkin())).center();

            // Add the row (nested table) to the main table
            table.add(row).expandX().fillX().pad(5).row();
            rowSelectionMap.put(row, false);

            // Add listener to the row (nested table)
            row.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    selectRow(row);
                    System.out.println(row.getName() + " selected!");
                }
            });
        }
        table.row().pad(50);
        table.add(ButtonFactory.createButton("New Lobby", 300, 60, getSkin(), game,  () -> game.setView(new SelectLevelView()))).center().padBottom(20);
    }

    private void selectRow(Table row) {
        // Deselect the previously selected label
        if (selectedRow != null) {
            selectedRow.setBackground(getSkin().newDrawable("white", Color.GRAY));
            rowSelectionMap.put(selectedRow, false);
        }
        // Select the new label
        selectedRow = row;
        selectedRow.setBackground(getSkin().newDrawable("white", Color.DARK_GRAY));
        rowSelectionMap.put(selectedRow, true);
    }

    public void createMakeLobby(Table table){

        Table newLobbyTable = new Table();
        table.add(newLobbyTable).right().pad(50);
//        stage.addActor(table);

        TextField lobbyName = new TextField("", getSkin());
        newLobbyTable.add(lobbyName);
        newLobbyTable.row().pad(50);
        newLobbyTable.add(ButtonFactory.createButton("Create Lobby", 300, 60, getSkin(), game,
            () -> {

            game.setView(new ScoreboardView());
            }
        )).center().padBottom(20);
    }

}
