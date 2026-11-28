package M3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements M3.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M3.a f12013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p509z3.I> f12014b;

    public c(M3.a r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f12013a = r1
            r0.f12014b = r2
            return
    }

    @Override // M3.i
    public final V3.k.a<M3.g> a(M3.f r3, M3.d r4) {
            r2 = this;
            Q3.b r0 = new Q3.b
            M3.a r1 = r2.f12013a
            r1.getClass()
            M3.h r1 = new M3.h
            r1.<init>(r3, r4)
            java.util.List<z3.I> r2 = r2.f12014b
            r0.<init>(r1, r2)
            return r0
    }

    @Override // M3.i
    public final V3.k.a<M3.g> createPlaylistParser() {
            r2 = this;
            Q3.b r0 = new Q3.b
            M3.a r1 = r2.f12013a
            V3.k$a r1 = r1.createPlaylistParser()
            java.util.List<z3.I> r2 = r2.f12014b
            r0.<init>(r1, r2)
            return r0
    }
}
