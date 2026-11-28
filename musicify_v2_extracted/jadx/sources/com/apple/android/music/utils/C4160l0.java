package com.apple.android.music.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.net.Uri;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.apple.android.music.utils.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4160l0 {
    public static void a(Bitmap bitmap, int i10, float f10) {
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i11 = width * height;
        int[] iArr = new int[i11];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            F f11 = F.f51085a;
            int iRed = Color.red(i13);
            int iGreen = Color.green(i13);
            int iBlue = Color.blue(i13);
            int iAlpha = Color.alpha(i13);
            int iRed2 = Color.red(i10);
            int iGreen2 = Color.green(i10);
            int iBlue2 = Color.blue(i10);
            int iAlpha2 = Color.alpha(i10);
            float f12 = 1 - f10;
            int i14 = (int) ((iRed2 * f12) + (iRed * f10));
            int i15 = (int) ((iGreen2 * f12) + (iGreen * f10));
            int i16 = (int) ((iBlue2 * f12) + (iBlue * f10));
            iArr[i12] = iAlpha != 0 ? Color.argb(iAlpha, i14, i15, i16) : iAlpha2 != 0 ? Color.argb(iAlpha2, i14, i15, i16) : Color.rgb(i14, i15, i16);
        }
        bitmap.setPixels(iArr, 0, width, 0, 0, width, height);
    }

    public static void b(Bitmap bitmap, float f10) {
        if (bitmap == null) {
            return;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i10 = width * height;
        int[] iArr = new int[i10];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            F f11 = F.f51085a;
            float[] fArr = new float[3];
            Color.colorToHSV(i12, fArr);
            fArr[1] = fArr[1] * f10;
            iArr[i11] = Color.HSVToColor(fArr);
        }
        bitmap.setPixels(iArr, 0, width, 0, 0, width, height);
    }

    public static Uri c(Context context, Uri uri, String str) {
        InputStream inputStreamOpenInputStream;
        File file = new File(context.getExternalCacheDir() != null ? context.getExternalCacheDir() : context.getCacheDir(), str);
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
            inputStreamOpenInputStream = null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY];
            while (true) {
                int i10 = inputStreamOpenInputStream.read(bArr);
                if (i10 == -1) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStreamOpenInputStream.close();
                    return Uri.fromFile(file);
                }
                fileOutputStream.write(bArr, 0, i10);
            }
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return null;
        } catch (IOException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public static Bitmap d(Bitmap bitmap, float f10, float f11) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(f10 / width, f11 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }
}
