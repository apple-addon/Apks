package p276n6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int a(android.graphics.Bitmap r3) {
            boolean r0 = r3.isRecycled()
            if (r0 != 0) goto L34
            int r3 = r3.getAllocationByteCount()     // Catch: java.lang.Exception -> Lb
            return r3
        Lb:
            int r0 = r3.getWidth()
            int r1 = r3.getHeight()
            int r1 = r1 * r0
            android.graphics.Bitmap$Config r3 = r3.getConfig()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ALPHA_8
            if (r3 != r0) goto L1e
            r3 = 1
            goto L32
        L1e:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            r2 = 2
            if (r3 != r0) goto L25
        L23:
            r3 = r2
            goto L32
        L25:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_4444
            if (r3 != r0) goto L2a
            goto L23
        L2a:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGBA_F16
            if (r3 != r0) goto L31
            r3 = 8
            goto L32
        L31:
            r3 = 4
        L32:
            int r1 = r1 * r3
            return r1
        L34:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot obtain size for recycled bitmap: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r1 = " ["
            r0.append(r1)
            int r1 = r3.getWidth()
            r0.append(r1)
            java.lang.String r1 = " x "
            r0.append(r1)
            int r1 = r3.getHeight()
            r0.append(r1)
            java.lang.String r1 = "] + "
            r0.append(r1)
            android.graphics.Bitmap$Config r3 = r3.getConfig()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
