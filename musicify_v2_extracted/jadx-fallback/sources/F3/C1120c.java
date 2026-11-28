package F3;

/* JADX INFO: renamed from: F3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1120c {
    public static android.graphics.Bitmap a(byte[] r10, int r11, int r12) throws java.io.IOException {
            r0 = -1
            r1 = 0
            r2 = 1
            if (r12 == r0) goto L26
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r0.inJustDecodeBounds = r2
            android.graphics.BitmapFactory.decodeByteArray(r10, r1, r11, r0)
            int r3 = r0.outWidth
            int r4 = r0.outHeight
            int r3 = java.lang.Math.max(r3, r4)
            r0.inJustDecodeBounds = r1
            r0.inSampleSize = r2
        L1b:
            if (r3 <= r12) goto L27
            int r4 = r0.inSampleSize
            int r4 = r4 * 2
            r0.inSampleSize = r4
            int r3 = r3 / 2
            goto L1b
        L26:
            r0 = 0
        L27:
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeByteArray(r10, r1, r11, r0)
            if (r0 == 0) goto L2f
            r0.inSampleSize = r2
        L2f:
            if (r3 == 0) goto L76
            java.io.ByteArrayInputStream r11 = new java.io.ByteArrayInputStream
            r11.<init>(r10)
            U2.a r10 = new U2.a     // Catch: java.lang.Throwable -> L6a
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L6a
            r11.close()
            int r10 = r10.c()
            switch(r10) {
                case 3: goto L4c;
                case 4: goto L4c;
                case 5: goto L49;
                case 6: goto L46;
                case 7: goto L46;
                case 8: goto L49;
                default: goto L45;
            }
        L45:
            goto L4e
        L46:
            r1 = 90
            goto L4e
        L49:
            r1 = 270(0x10e, float:3.78E-43)
            goto L4e
        L4c:
            r1 = 180(0xb4, float:2.52E-43)
        L4e:
            if (r1 == 0) goto L69
            android.graphics.Matrix r8 = new android.graphics.Matrix
            r8.<init>()
            float r10 = (float) r1
            r8.postRotate(r10)
            int r6 = r3.getWidth()
            int r7 = r3.getHeight()
            r4 = 0
            r5 = 0
            r9 = 0
            android.graphics.Bitmap r10 = android.graphics.Bitmap.createBitmap(r3, r4, r5, r6, r7, r8, r9)
            return r10
        L69:
            return r3
        L6a:
            r0 = move-exception
            r10 = r0
            r11.close()     // Catch: java.lang.Throwable -> L70
            goto L75
        L70:
            r0 = move-exception
            r11 = r0
            r10.addSuppressed(r11)
        L75:
            throw r10
        L76:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            r10.<init>()
            java.lang.String r11 = "Could not decode image data"
            z3.B r10 = p509z3.B.a(r10, r11)
            throw r10
    }
}
