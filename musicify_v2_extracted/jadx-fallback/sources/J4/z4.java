package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z4 implements C3.InterfaceC0989g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.InterfaceC0989g f9156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9157b;

    public z4(C3.InterfaceC0989g r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f9156a = r1
            r0.f9157b = r2
            return
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<android.graphics.Bitmap> a(p509z3.y r3) {
            r2 = this;
            C3.g r0 = r2.f9156a
            Zf.q r3 = r0.a(r3)
            if (r3 != 0) goto La
            r2 = 0
            return r2
        La:
            G8.p r0 = new G8.p
            r1 = 2
            r0.<init>(r2, r1)
            Zf.h r2 = Zf.h.INSTANCE
            Zf.f$a r2 = Zf.m.k1(r3, r0, r2)
            return r2
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<android.graphics.Bitmap> b(android.net.Uri r3) {
            r2 = this;
            C3.g r0 = r2.f9156a
            Zf.q r3 = r0.b(r3)
            G8.p r0 = new G8.p
            r1 = 2
            r0.<init>(r2, r1)
            Zf.h r2 = Zf.h.INSTANCE
            Zf.f$a r2 = Zf.m.k1(r3, r0, r2)
            return r2
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<android.graphics.Bitmap> c(byte[] r3) {
            r2 = this;
            C3.g r0 = r2.f9156a
            Zf.q r3 = r0.c(r3)
            G8.p r0 = new G8.p
            r1 = 2
            r0.<init>(r2, r1)
            Zf.h r2 = Zf.h.INSTANCE
            Zf.f$a r2 = Zf.m.k1(r3, r0, r2)
            return r2
    }
}
