package io.github.RangoUnchained.android;

import android.util.Log;

import com.badlogic.gdx.Gdx;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.annotations.Nullable;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestoreException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import io.github.RangoUnchained.Model.Firebase.FirebaseManager;

public class FirebaseManagerAndroid implements FirebaseManager {
    private static final String TAG = "realTimeDB";
    FirebaseFirestore db = FirebaseFirestore.getInstance();
    FirebaseDatabase realTimeDB = FirebaseDatabase.getInstance();
    DatabaseReference myRef = realTimeDB.getReference();

    public FirebaseManagerAndroid () {
        db = FirebaseFirestore.getInstance();
        realTimeDB = FirebaseDatabase.getInstance();
        myRef = realTimeDB.getReference();
    }

    @Override
    public void loadScores(FirebaseManager.Callback callback) {
        // Fetch scores from Firestore
        db.collection("scores")
            .get()
            .addOnSuccessListener(querySnapshot -> {
                // Convert Firestore documents to a list of scores
                List<Integer> scores = new ArrayList<>();
                for (DocumentSnapshot doc : querySnapshot.getDocuments()) {
                    Long score = doc.getLong("score");
                    if (score != null) {
                        scores.add(score.intValue());
                    }
                }
                // Use the rendering thread to update the score-UI
                Gdx.app.postRunnable(() -> callback.onSuccess(scores));
            })
            .addOnFailureListener(e -> {
                Gdx.app.postRunnable(() -> callback.onError(e));
            });
    }

    @Override
    public void updateScore(Integer score) {
    }

    @Override
    public void retrieveData() {
        myRef.setValue("Hello, Firebase!");
    }

    @Override
    public void updateData(String id, Map<String, Object> updates) {

    }

    @Override
    public void deleteData(String path) {

    }

//    @Override
//    public void listenForUpdates(String id, ValueEventListener listener) {
//
//    }
}
