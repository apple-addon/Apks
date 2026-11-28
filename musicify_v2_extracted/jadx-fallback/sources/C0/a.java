package C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a<E> extends p042bi.AbstractC3139c<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D0.c f1554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1556c;

    public a(D0.c r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f1554a = r1
            r0.f1555b = r2
            int r1 = r1.d()
            p423ue.a.f(r2, r3, r1)
            int r3 = r3 - r2
            r0.f1556c = r3
            return
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            int r0 = r0.f1556c
            return r0
    }

    @Override // java.util.List
    public final E get(int r2) {
            r1 = this;
            int r0 = r1.f1556c
            p423ue.a.c(r2, r0)
            int r0 = r1.f1555b
            int r0 = r0 + r2
            D0.c r1 = r1.f1554a
            java.lang.Object r1 = r1.get(r0)
            return r1
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final java.util.List subList(int r3, int r4) {
            r2 = this;
            int r0 = r2.f1556c
            p423ue.a.f(r3, r4, r0)
            C0.a r0 = new C0.a
            int r1 = r2.f1555b
            int r3 = r3 + r1
            int r1 = r1 + r4
            D0.c r2 = r2.f1554a
            r0.<init>(r2, r3, r1)
            return r0
    }
}
