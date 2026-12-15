package com.example.mychatapp;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

import Classes.User;

import static org.junit.Assert.assertNotNull;

@RunWith(AndroidJUnit4.class)
public class ActivityIntegrationTest {
    private final Instrumentation instrumentation =
            InstrumentationRegistry.getInstrumentation();

    @Test
    public void registerButton_opensRegistrationForm() {
        Instrumentation.ActivityMonitor monitor =
                instrumentation.addMonitor(RegisterActivity.class.getName(), null, false);

        try (ActivityScenario<LoginActivity> scenario =
                     ActivityScenario.launch(LoginActivity.class)) {
            scenario.onActivity(activity ->
                    activity.findViewById(R.id.btnRegister).performClick());

            Activity destination = instrumentation.waitForMonitorWithTimeout(monitor, 5000);
            assertNotNull("RegisterActivity did not open", destination);
            assertFormViewsPresent(destination);
            destination.finish();
        } finally {
            instrumentation.removeMonitor(monitor);
        }
    }

    @Test
    public void addContactButton_opensContactForm() {
        Context context = instrumentation.getTargetContext();
        User user = new User();
        user.setPhone("5550100");
        user.setPassword("test-password");

        Intent intent = new Intent(context, SelecttContactActivity.class);
        intent.putExtra("user", user);

        Instrumentation.ActivityMonitor monitor =
                instrumentation.addMonitor(AddContactsActivity.class.getName(), null, false);

        try (ActivityScenario<SelecttContactActivity> scenario =
                     ActivityScenario.launch(intent)) {
            scenario.onActivity(activity ->
                    activity.findViewById(R.id.btnAddContact).performClick());

            Activity destination = instrumentation.waitForMonitorWithTimeout(monitor, 5000);
            assertNotNull("AddContactsActivity did not open", destination);
            assertFormViewsPresent(destination);
            destination.finish();
        } finally {
            instrumentation.removeMonitor(monitor);
        }
    }

    private void assertFormViewsPresent(Activity activity) {
        instrumentation.runOnMainSync(() -> {
            assertNotNull(activity.findViewById(R.id.etFirstName));
            assertNotNull(activity.findViewById(R.id.etLastName));
            assertNotNull(activity.findViewById(R.id.etPhone));
            assertNotNull(activity.findViewById(R.id.btnSave));
        });
    }
}