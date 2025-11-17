package com.example.a3rdmilestone_alarmmanager;

import android.os.Bundle;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        createNotificationChannel();

        AlarmScheduler.setDailyAlarm(
                this,
                8, 0,
                "Breakfast Reminder",
                "It's time for your breakfast 😊"
        );

        AlarmScheduler.setDailyAlarm(
                this,
                13, 0,
                "Lunch Reminder",
                "Don't forget to have your lunch 🍽"
        );

        AlarmScheduler.setDailyAlarm(
                this,
                19, 0,
                "Dinner Reminder",
                "It's time for your dinner 🥗"
        );

        AlarmScheduler.setDailyAlarm(
                this,
                10, 0,
                "Water Reminder",
                "Have you had enough water today? 🚰"
        );

    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "MealReminderChannel";
            String description = "Channel for meal and water reminders";
            int importance = NotificationManager.IMPORTANCE_HIGH;

            NotificationChannel channel = new NotificationChannel("mealReminder", name, importance);
            channel.setDescription(description);

            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }
    }
}
