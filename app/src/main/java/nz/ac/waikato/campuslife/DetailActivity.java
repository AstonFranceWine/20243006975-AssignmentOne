package nz.ac.waikato.campuslife;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen that shows the information of a single topic selected on the main
 * screen.
 *
 * <p>The topic is identified by {@link #EXTRA_TOPIC_INDEX}, the index of the
 * clicked tile. That index is used to read the matching entries of the three
 * arrays in {@code res/values/arrays.xml}; the arrays are aligned, so the same
 * position gives the title, the content and the image name of one topic.
 * Because the data is looked up by index, no {@code if} statement or
 * {@code switch} case is needed to tell the topics apart.</p>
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

    /** Resource type of the images listed in {@code string_array_images}. */
    private static final String DRAWABLE_TYPE = "drawable";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);
        String[] imageNames = getResources().getStringArray(R.array.string_array_images);

        int requested = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, 0);
        int index = Math.min(Math.max(requested, 0), titles.length - 1);

        TextView topicName = (TextView) findViewById(R.id.text_topic_name);
        topicName.setText(getString(TOPIC_LABEL_IDS[index]));

        TextView titleView = (TextView) findViewById(R.id.text_detail_title);
        titleView.setText(titles[index].trim());

        TextView contentView = (TextView) findViewById(R.id.text_detail_content);
        contentView.setText(contents[index].trim());

        ImageView iconView = (ImageView) findViewById(R.id.image_topic_icon);
        int iconId = getResources().getIdentifier(
                imageNames[index].trim(), DRAWABLE_TYPE, getPackageName());
        iconView.setImageResource((iconId == 0) ? R.drawable.img_btn_facilities : iconId);
    }
}
