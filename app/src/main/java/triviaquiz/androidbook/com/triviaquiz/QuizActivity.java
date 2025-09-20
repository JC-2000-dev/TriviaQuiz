package triviaquiz.androidbook.com.triviaquiz;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;

/**
 * Created by JC on 20/09/2016.
 */
public class QuizActivity extends Activity {

    public static final String GAME_PREFERENCES = "GamePrefs";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash);
    }
}
    SharedPreferences settings = getSharedPreferences(GAME_PREFERENCES,MODE_PRIVATE);
    SharedPreferences.Editor prefEditor = settings.edit();
    prefEditor.PutString("User Name","Joe Doe");
    prefEditor.putInt("Age",22);
    prefEditor.commit();




}
