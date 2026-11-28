package Rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Ic.k<java.nio.ByteBuffer, android.graphics.Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rc.n f17109a;

    public g(Rc.n r1) {
            r0 = this;
            r0.<init>()
            r0.f17109a = r1
            return
    }

    @Override // Ic.k
    public final boolean a(java.nio.ByteBuffer r1, Ic.i r2) throws java.io.IOException {
            r0 = this;
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            r0 = 1
            return r0
    }

    @Override // Ic.k
    public final Kc.v<android.graphics.Bitmap> b(java.nio.ByteBuffer r7, int r8, int r9, Ic.i r10) throws java.io.IOException {
            r6 = this;
            java.nio.ByteBuffer r7 = (java.nio.ByteBuffer) r7
            Rc.t$a r1 = new Rc.t$a
            Rc.n r0 = r6.f17109a
            java.util.ArrayList r6 = r0.f17135d
            Lc.g r2 = r0.f17134c
            r1.<init>(r7, r6, r2)
            Rc.n$a r5 = Rc.n.f17130k
            r2 = r8
            r3 = r9
            r4 = r10
            Rc.e r6 = r0.a(r1, r2, r3, r4, r5)
            return r6
    }
}
