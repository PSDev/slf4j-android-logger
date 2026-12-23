package de.psdev.slf4j.android.logger.sample;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MainActivity extends Activity {

    private static final Logger LOGGER = LoggerFactory.getLogger(MainActivity.class);

    @Override
    protected void onCreate(final Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LOGGER.trace("trace is below the configured level");
        LOGGER.debug("debug with argument {}", 1);
        LOGGER.atInfo().addArgument(2).log("fluent info with argument {}");
        LOGGER.error("error with exception", new IllegalStateException("sample"));

        final TextView textView = new TextView(this);
        textView.setText(LoggerFactory.getILoggerFactory().getClass().getName());
        setContentView(textView);
    }
}
