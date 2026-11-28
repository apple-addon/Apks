package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4160l0 {
    public static void a(android.graphics.Bitmap r15, int r16, float r17) {
            r0 = 1
            if (r15 != 0) goto L4
            return
        L4:
            int r4 = r15.getWidth()
            int r8 = r15.getHeight()
            int r9 = r4 * r8
            int[] r2 = new int[r9]
            r5 = 0
            r6 = 0
            r3 = 0
            r7 = r4
            r1 = r15
            r1.getPixels(r2, r3, r4, r5, r6, r7, r8)
            r1 = 0
        L19:
            if (r1 >= r9) goto L6d
            r3 = r2[r1]
            com.apple.android.music.utils.F r5 = com.apple.android.music.utils.F.f51085a
            int r5 = android.graphics.Color.red(r3)
            int r6 = android.graphics.Color.green(r3)
            int r7 = android.graphics.Color.blue(r3)
            int r3 = android.graphics.Color.alpha(r3)
            int r10 = android.graphics.Color.red(r16)
            int r11 = android.graphics.Color.green(r16)
            int r12 = android.graphics.Color.blue(r16)
            int r13 = android.graphics.Color.alpha(r16)
            float r5 = (float) r5
            float r5 = r5 * r17
            float r10 = (float) r10
            float r14 = (float) r0
            float r14 = r14 - r17
            float r10 = r10 * r14
            float r10 = r10 + r5
            int r5 = (int) r10
            float r6 = (float) r6
            float r6 = r6 * r17
            float r10 = (float) r11
            float r10 = r10 * r14
            float r10 = r10 + r6
            int r6 = (int) r10
            float r7 = (float) r7
            float r7 = r7 * r17
            float r10 = (float) r12
            float r10 = r10 * r14
            float r10 = r10 + r7
            int r7 = (int) r10
            if (r3 == 0) goto L5e
            int r3 = android.graphics.Color.argb(r3, r5, r6, r7)
            goto L69
        L5e:
            if (r13 == 0) goto L65
            int r3 = android.graphics.Color.argb(r13, r5, r6, r7)
            goto L69
        L65:
            int r3 = android.graphics.Color.rgb(r5, r6, r7)
        L69:
            r2[r1] = r3
            int r1 = r1 + r0
            goto L19
        L6d:
            r5 = 0
            r6 = 0
            r3 = 0
            r7 = r4
            r1 = r15
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static void b(android.graphics.Bitmap r10, float r11) {
            r0 = 1
            if (r10 != 0) goto L4
            return
        L4:
            int r4 = r10.getWidth()
            int r8 = r10.getHeight()
            int r9 = r4 * r8
            int[] r2 = new int[r9]
            r6 = 0
            r3 = 0
            r5 = 0
            r7 = r4
            r1 = r10
            r1.getPixels(r2, r3, r4, r5, r6, r7, r8)
            r10 = 0
        L19:
            if (r10 >= r9) goto L32
            r3 = r2[r10]
            com.apple.android.music.utils.F r5 = com.apple.android.music.utils.F.f51085a
            r5 = 3
            float[] r5 = new float[r5]
            android.graphics.Color.colorToHSV(r3, r5)
            r3 = r5[r0]
            float r3 = r3 * r11
            r5[r0] = r3
            int r3 = android.graphics.Color.HSVToColor(r5)
            r2[r10] = r3
            int r10 = r10 + r0
            goto L19
        L32:
            r6 = 0
            r3 = 0
            r5 = 0
            r7 = r4
            r1.setPixels(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static android.net.Uri c(android.content.Context r4, android.net.Uri r5, java.lang.String r6) {
            java.io.File r0 = r4.getExternalCacheDir()
            if (r0 == 0) goto Lb
            java.io.File r0 = r4.getExternalCacheDir()
            goto Lf
        Lb:
            java.io.File r0 = r4.getCacheDir()
        Lf:
            java.io.File r1 = new java.io.File
            r1.<init>(r0, r6)
            r6 = 0
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.io.FileNotFoundException -> L1e
            java.io.InputStream r4 = r4.openInputStream(r5)     // Catch: java.io.FileNotFoundException -> L1e
            goto L23
        L1e:
            r4 = move-exception
            r4.printStackTrace()
            r4 = r6
        L23:
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
            r5.<init>(r1)     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
            r0 = 2048(0x800, float:2.87E-42)
            byte[] r0 = new byte[r0]     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
        L2c:
            int r2 = r4.read(r0)     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
            r3 = -1
            if (r2 == r3) goto L3c
            r3 = 0
            r5.write(r0, r3, r2)     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
            goto L2c
        L38:
            r4 = move-exception
            goto L4a
        L3a:
            r4 = move-exception
            goto L4e
        L3c:
            r5.flush()     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
            r5.close()     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
            r4.close()     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
            android.net.Uri r4 = android.net.Uri.fromFile(r1)     // Catch: java.io.IOException -> L38 java.io.FileNotFoundException -> L3a
            return r4
        L4a:
            r4.printStackTrace()
            goto L51
        L4e:
            r4.printStackTrace()
        L51:
            return r6
    }

    public static android.graphics.Bitmap d(android.graphics.Bitmap r9, float r10, float r11) {
            if (r9 != 0) goto L4
            r9 = 0
            return r9
        L4:
            int r0 = r9.getWidth()
            int r1 = r9.getHeight()
            android.graphics.Matrix r7 = new android.graphics.Matrix
            r7.<init>()
            float r0 = (float) r0
            float r10 = r10 / r0
            float r0 = (float) r1
            float r11 = r11 / r0
            r7.postScale(r10, r11)
            int r5 = r9.getWidth()
            int r6 = r9.getHeight()
            r8 = 1
            r3 = 0
            r4 = 0
            r2 = r9
            android.graphics.Bitmap r9 = android.graphics.Bitmap.createBitmap(r2, r3, r4, r5, r6, r7, r8)
            return r9
    }
}
