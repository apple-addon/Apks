package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends p042bi.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F.c0<java.lang.Object> f3615b;

    public e0(F.c0<java.lang.Object> r1) {
            r0 = this;
            r0.f3615b = r1
            r0.<init>()
            return
    }

    @Override // p042bi.D
    public final int a() {
            r2 = this;
            int r0 = r2.f3614a
            int r1 = r0 + 1
            r2.f3614a = r1
            F.c0<java.lang.Object> r2 = r2.f3615b
            int r2 = r2.f(r0)
            return r2
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            int r0 = r1.f3614a
            F.c0<java.lang.Object> r1 = r1.f3615b
            int r1 = r1.h()
            if (r0 >= r1) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }
}
