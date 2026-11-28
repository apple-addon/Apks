package V0;

/* JADX INFO: renamed from: V0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2541g implements V0.O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Bitmap f23254a;

    public C2541g(android.graphics.Bitmap r1) {
            r0 = this;
            r0.<init>()
            r0.f23254a = r1
            return
    }

    public final int a() {
            r1 = this;
            android.graphics.Bitmap r1 = r1.f23254a
            android.graphics.Bitmap$Config r1 = r1.getConfig()
            kotlin.jvm.internal.l.d(r1)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ALPHA_8
            if (r1 != r0) goto Lf
            r1 = 1
            return r1
        Lf:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGB_565
            if (r1 != r0) goto L15
            r1 = 2
            return r1
        L15:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_4444
            if (r1 != r0) goto L1a
            goto L26
        L1a:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGBA_F16
            if (r1 != r0) goto L20
            r1 = 3
            return r1
        L20:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.HARDWARE
            if (r1 != r0) goto L26
            r1 = 4
            return r1
        L26:
            r1 = 0
            return r1
    }

    public final void b() {
            r0 = this;
            android.graphics.Bitmap r0 = r0.f23254a
            r0.prepareToDraw()
            return
    }

    @Override // V0.O
    public final int e() {
            r0 = this;
            android.graphics.Bitmap r0 = r0.f23254a
            int r0 = r0.getHeight()
            return r0
    }

    @Override // V0.O
    public final int g() {
            r0 = this;
            android.graphics.Bitmap r0 = r0.f23254a
            int r0 = r0.getWidth()
            return r0
    }
}
