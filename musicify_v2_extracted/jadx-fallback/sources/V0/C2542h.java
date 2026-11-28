package V0;

/* JADX INFO: renamed from: V0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2542h {
    public static final android.graphics.Bitmap a(V0.O r1) {
            boolean r0 = r1 instanceof V0.C2541g
            if (r0 == 0) goto L9
            V0.g r1 = (V0.C2541g) r1
            android.graphics.Bitmap r1 = r1.f23254a
            return r1
        L9:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Unable to obtain android.graphics.Bitmap"
            r1.<init>(r0)
            throw r1
    }

    public static final android.graphics.Bitmap.Config b(int r1) {
            if (r1 != 0) goto L5
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            return r1
        L5:
            r0 = 1
            if (r1 != r0) goto Lb
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ALPHA_8
            return r1
        Lb:
            r0 = 2
            if (r1 != r0) goto L11
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGB_565
            return r1
        L11:
            r0 = 3
            if (r1 != r0) goto L17
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.RGBA_F16
            return r1
        L17:
            r0 = 4
            if (r1 != r0) goto L1d
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.HARDWARE
            return r1
        L1d:
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            return r1
    }
}
