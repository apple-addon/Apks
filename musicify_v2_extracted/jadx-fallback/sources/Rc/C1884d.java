package Rc;

/* JADX INFO: renamed from: Rc.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1884d implements Ic.k<android.graphics.ImageDecoder.Source, android.graphics.Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.c f17106a;

    public C1884d() {
            r1 = this;
            r1.<init>()
            Lc.c r0 = new Lc.c
            r0.<init>()
            r1.f17106a = r0
            return
    }

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ boolean a(android.graphics.ImageDecoder.Source r1, Ic.i r2) throws java.io.IOException {
            r0 = this;
            android.graphics.ImageDecoder$Source r1 = (android.graphics.ImageDecoder.Source) r1
            r0 = 1
            return r0
    }

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ Kc.v<android.graphics.Bitmap> b(android.graphics.ImageDecoder.Source r1, int r2, int r3, Ic.i r4) throws java.io.IOException {
            r0 = this;
            android.graphics.ImageDecoder$Source r1 = (android.graphics.ImageDecoder.Source) r1
            Rc.e r0 = r0.c(r1, r2, r3, r4)
            return r0
    }

    public final Rc.C1885e c(android.graphics.ImageDecoder.Source r2, int r3, int r4, Ic.i r5) throws java.io.IOException {
            r1 = this;
            Qc.a r0 = new Qc.a
            r0.<init>(r3, r4, r5)
            android.graphics.Bitmap r2 = android.graphics.ImageDecoder.decodeBitmap(r2, r0)
            java.lang.String r3 = "BitmapImageDecoder"
            r4 = 2
            boolean r3 = android.util.Log.isLoggable(r3, r4)
            if (r3 == 0) goto L18
            r2.getWidth()
            r2.getHeight()
        L18:
            Rc.e r3 = new Rc.e
            Lc.c r1 = r1.f17106a
            r3.<init>(r1, r2)
            return r3
    }
}
