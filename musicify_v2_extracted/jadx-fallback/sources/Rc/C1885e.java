package Rc;

/* JADX INFO: renamed from: Rc.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1885e implements Kc.v<android.graphics.Bitmap>, Kc.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Bitmap f17107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.b f17108b;

    public C1885e(Lc.b r2, android.graphics.Bitmap r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "Bitmap must not be null"
            P0.o.h(r3, r0)
            r1.f17107a = r3
            java.lang.String r3 = "BitmapPool must not be null"
            P0.o.h(r2, r3)
            r1.f17108b = r2
            return
    }

    public static Rc.C1885e d(Lc.b r1, android.graphics.Bitmap r2) {
            if (r2 != 0) goto L4
            r1 = 0
            return r1
        L4:
            Rc.e r0 = new Rc.e
            r0.<init>(r1, r2)
            return r0
    }

    @Override // Kc.r
    public final void a() {
            r0 = this;
            android.graphics.Bitmap r0 = r0.f17107a
            r0.prepareToDraw()
            return
    }

    @Override // Kc.v
    public final void b() {
            r1 = this;
            Lc.b r0 = r1.f17108b
            android.graphics.Bitmap r1 = r1.f17107a
            r0.c(r1)
            return
    }

    @Override // Kc.v
    public final java.lang.Class<android.graphics.Bitmap> c() {
            r0 = this;
            java.lang.Class<android.graphics.Bitmap> r0 = android.graphics.Bitmap.class
            return r0
    }

    @Override // Kc.v
    public final android.graphics.Bitmap get() {
            r0 = this;
            android.graphics.Bitmap r0 = r0.f17107a
            return r0
    }

    @Override // Kc.v
    public final int getSize() {
            r0 = this;
            android.graphics.Bitmap r0 = r0.f17107a
            int r0 = p103ed.l.c(r0)
            return r0
    }
}
