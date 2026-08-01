package com.example.ghrce.utils;

import android.app.Dialog;
import android.content.Context;
import com.example.ghrce.R;

public class LoadingDialog {
    private final Dialog dialog;

    public LoadingDialog(Context context) { // consturctre init function
        dialog = new Dialog(context);
        dialog.setContentView(R.layout.loading_dialog);
        dialog.setCancelable(false);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
    }

    public void show() {
        dialog.show();
    }

    public void dismiss() {
        dialog.dismiss();
    }
}
