package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements Jd.b<y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Md.d f6306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Nd.m f6307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nd.p f6308c;

    public z(Md.d dVar, Nd.m mVar, Nd.p pVar) {
        this.f6306a = dVar;
        this.f6307b = mVar;
        this.f6308c = pVar;
    }

    @Override // Zh.a
    public final Object get() {
        return new y(new B3.h(), new Qd.b(0), (Md.e) this.f6306a.get(), (Nd.l) this.f6307b.get(), (Nd.o) this.f6308c.get());
    }
}
