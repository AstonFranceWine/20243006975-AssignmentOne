package nz.ac.waikato.campuslife;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen that shows the information of a single topic selected on the main
 * screen.
 *
 * <p>The topic is identified by {@link #EXTRA_TOPIC_INDEX}, the index of the
 * clicked tile, which is used to read the matching entries of the arrays in
 * {@code res/values/arrays.xml}.</p>
 */
public class DetailActivity extends AppCompatActivity {

    /** Intent extra that carries the zero based index of the selected topic. */
    public static final String EXTRA_TOPIC_INDEX = "nz.ac.waikato.campuslife.extra.TOPIC_INDEX";

    /** Labels of the four topics, ordered like the arrays in res/values. */
    private static final int[] TOPIC_LABEL_IDS = {
            R.string.label_facilities,
            R.string.label_events,
            R.string.label_clubs,
            R.string.label_support
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        int requested = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, 0);
        int index = Math.min(Math.max(requested, 0), TOPIC_LABEL_IDS.length - 1);

        TextView topicName = (TextView) findViewById(R.id.text_topic_name);
        topicName.setText(getString(TOPIC_LABEL_IDS[index]));
    }
}
