package com.example.ghrce.utils;

import android.content.Context;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import okhttp3.ResponseBody;

public class PdfDownloader {

    // PDF Save
    public static File savePdf(Context context, ResponseBody body, String fileName) throws IOException {

        File folder = new File(context.getCacheDir(), "pdf");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, fileName);

        InputStream input = null;
        OutputStream output = null;

        try {

            input = body.byteStream();
            output = new FileOutputStream(file);

            byte[] buffer = new byte[4096];
            int read;

            while ((read = input.read(buffer)) != -1) {
                output.write(buffer, 0, read);
            }

            output.flush();

        } finally {

            if (input != null)
                input.close();

            if (output != null)
                output.close();
        }

        return file;
    }

    // Cache me file already hai ya nahi
    public static File getPdfFile(Context context, String fileName) {

        File folder = new File(context.getCacheDir(), "pdf");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        return new File(folder, fileName);
    }
}