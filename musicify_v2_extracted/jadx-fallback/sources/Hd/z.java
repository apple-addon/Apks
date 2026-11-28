package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements Jd.b<Hd.y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Md.d f6306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nd.m f6307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nd.p f6308c;

    public z(Md.d r1, Nd.m r2, Nd.p r3) {
            r0 = this;
            r0.<init>()
            r0.f6306a = r1
            r0.f6307b = r2
            r0.f6308c = r3
            return
    }

    @Override // Zh.a
    public final java.lang.Object get() {
            r6 = this;
            B3.h r1 = new B3.h
            r1.<init>()
            Qd.b r2 = new Qd.b
            r0 = 0
            r2.<init>(r0)
            Md.d r0 = r6.f6306a
            java.lang.Object r0 = r0.get()
            r3 = r0
            Md.e r3 = (Md.e) r3
            Nd.m r0 = r6.f6307b
            java.lang.Object r0 = r0.get()
            r4 = r0
            Nd.l r4 = (Nd.l) r4
            Nd.p r6 = r6.f6308c
            java.lang.Object r6 = r6.get()
            r5 = r6
            Nd.o r5 = (Nd.o) r5
            Hd.y r0 = new Hd.y
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
