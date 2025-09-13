package com.example.myapplication;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.menu_agregar) {
            startActivity(new Intent(this, AddContactActivity.class));
            return true;
        } else if (id == R.id.menu_listado) {
            startActivity(new Intent(this, ListContactsActivity.class));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
