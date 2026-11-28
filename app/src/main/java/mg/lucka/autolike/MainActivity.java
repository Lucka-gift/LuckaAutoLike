package mg.lucka.autolike;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Stub temporaire : l'interface réelle sera créée à l'étape 2
        TextView tv = new TextView(this);
        tv.setText("Lucka AutoLike - étape 1 OK");
        tv.setTextColor(getResources().getColor(R.color.text));
        tv.setPadding(48, 96, 48, 48);
        setContentView(tv);
    }
}
