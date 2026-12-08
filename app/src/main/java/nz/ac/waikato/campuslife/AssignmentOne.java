package nz.ac.waikato.campuslife;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

/**
 * Main screen of the CampusLife app.
 *
 * <p>The banner and the four topic tiles are declared in the portrait and the
 * landscape version of {@code activity_main.xml}. Both layouts use the same
 * view ids, so one click handler serves them both.</p>
 */
public class AssignmentOne extends AppCompatActivity {

    /** Labels of the four topics, ordered like the arrays in res/values. */
    private static final int[] TOPIC_LABEL_IDS = {
            R.string.label_facilities,
            R.string.label_events,
            R.string.label_clubs,
            R.string.label_support
    };

    /** Tile id to topic index. */
    private final Map<Integer, Integer> mTopicIndexByTile = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mTopicIndexByTile.put(R.id.button_facilities, 0);
        mTopicIndexByTile.put(R.id.button_events, 1);
        mTopicIndexByTile.put(R.id.button_clubs, 2);
        mTopicIndexByTile.put(R.id.button_support, 3);
    }

    /**
     * Handles a click on any of the four topic tiles: confirms the click with a
     * Toast and opens the detail screen for the matching topic.
     *
     * @param view the tile that was clicked
     */
    public void onTopicClick(View view) {
        Integer topic = mTopicIndexByTile.get(view.getId());
        int index = (topic == null) ? 0 : topic;

        Toast.makeText(this,
                getString(R.string.toast_topic_clicked, getString(TOPIC_LABEL_IDS[index])),
                Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_TOPIC_INDEX, index);
        startActivity(intent);
    }
}
