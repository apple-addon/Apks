package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Ic.k<java.io.InputStream, android.graphics.Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rc.C1884d f17155a;

    public u() {
            r1 = this;
            r1.<init>()
            Rc.d r0 = new Rc.d
            r0.<init>()
            r1.f17155a = r0
            return
    }

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ boolean a(java.io.InputStream r1, Ic.i r2) throws java.io.IOException {
            r0 = this;
            java.io.InputStream r1 = (java.io.InputStream) r1
            r0 = 1
            return r0
    }

    @Override // Ic.k
    public final Kc.v<android.graphics.Bitmap> b(java.io.InputStream r1, int r2, int r3, Ic.i r4) throws java.io.IOException {
            r0 = this;
            java.io.InputStream r1 = (java.io.InputStream) r1
            java.nio.ByteBuffer r1 = p103ed.a.b(r1)
            android.graphics.ImageDecoder$Source r1 = android.graphics.ImageDecoder.createSource(r1)
            Rc.d r0 = r0.f17155a
            Rc.e r0 = r0.c(r1, r2, r3, r4)
            return r0
    }
}
