package nz.ac.waikato.campuslife;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen that shows the information of a single topic selected on the main
 * screen.
 */
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
    }
}
