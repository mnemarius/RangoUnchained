package io.github.RangoUnchained.Model.Firebase;

import java.util.List;
import java.util.Map;


public interface FirebaseManager {
    interface Callback {
        void onSuccess(List<Integer> scores);
        void onError(Exception e);
    }
    void loadScores(Callback callback);
    void updateScore(Integer score);

    void retrieveData();
    void updateData(String id, Map<String, Object>  updates);
    void deleteData(String path);
//    void listenForUpdates(String id, ValueEventListener listener);
}
