package p292o2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final android.graphics.Bitmap a(android.graphics.drawable.Drawable r5, int r6, int r7, android.graphics.Bitmap.Config r8) {
            boolean r0 = r5 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto L44
            r0 = r5
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r1 = r0.getBitmap()
            if (r1 == 0) goto L3c
            if (r8 == 0) goto L19
            android.graphics.Bitmap r1 = r0.getBitmap()
            android.graphics.Bitmap$Config r1 = r1.getConfig()
            if (r1 != r8) goto L44
        L19:
            android.graphics.Bitmap r5 = r0.getBitmap()
            int r5 = r5.getWidth()
            if (r6 != r5) goto L32
            android.graphics.Bitmap r5 = r0.getBitmap()
            int r5 = r5.getHeight()
            if (r7 != r5) goto L32
            android.graphics.Bitmap r5 = r0.getBitmap()
            return r5
        L32:
            android.graphics.Bitmap r5 = r0.getBitmap()
            r8 = 1
            android.graphics.Bitmap r5 = android.graphics.Bitmap.createScaledBitmap(r5, r6, r7, r8)
            return r5
        L3c:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "bitmap is null"
            r5.<init>(r6)
            throw r5
        L44:
            android.graphics.Rect r0 = r5.getBounds()
            int r1 = r0.left
            int r2 = r0.top
            int r3 = r0.right
            int r0 = r0.bottom
            if (r8 != 0) goto L54
            android.graphics.Bitmap$Config r8 = android.graphics.Bitmap.Config.ARGB_8888
        L54:
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r6, r7, r8)
            r4 = 0
            r5.setBounds(r4, r4, r6, r7)
            android.graphics.Canvas r6 = new android.graphics.Canvas
            r6.<init>(r8)
            r5.draw(r6)
            r5.setBounds(r1, r2, r3, r0)
            return r8
    }

    public static /* synthetic */ android.graphics.Bitmap b(android.graphics.drawable.Drawable r1, int r2, int r3, int r4) {
            r0 = r4 & 1
            if (r0 == 0) goto L8
            int r2 = r1.getIntrinsicWidth()
        L8:
            r4 = r4 & 2
            if (r4 == 0) goto L10
            int r3 = r1.getIntrinsicHeight()
        L10:
            r4 = 0
            android.graphics.Bitmap r1 = a(r1, r2, r3, r4)
            return r1
    }
}
