package Y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Y0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0.j f26589a = null;

    static {
            Y0.j r0 = new Y0.j
            r0.<init>()
            Y0.j.f26589a = r0
            return
    }

    @Override // Y0.i
    public final java.lang.Object a(Y0.e r5, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r6) {
            r4 = this;
            long r0 = r5.f26561u
            r4 = 32
            long r2 = r0 >> r4
            int r4 = (int) r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r6 = (int) r0
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r6, r0)
            android.graphics.Canvas r6 = new android.graphics.Canvas
            r6.<init>(r4)
            V0.b r6 = V0.C2537c.a(r6)
            r0 = 0
            r5.c(r6, r0)
            return r4
    }
}
