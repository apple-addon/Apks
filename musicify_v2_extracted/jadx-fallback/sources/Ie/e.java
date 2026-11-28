package Ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Ie.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f7621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f7622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ie.f f7623e;

    public e(Ie.f r1, int r2, int r3) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f7623e = r1
            r0.<init>()
            r0.f7621c = r2
            r0.f7622d = r3
            return
    }

    @Override // Ie.b
    public final java.lang.Object[] d() {
            r0 = this;
            Ie.f r0 = r0.f7623e
            java.lang.Object[] r0 = r0.d()
            return r0
    }

    @Override // Ie.b
    public final int e() {
            r1 = this;
            Ie.f r0 = r1.f7623e
            int r0 = r0.e()
            int r1 = r1.f7621c
            int r0 = r0 + r1
            return r0
    }

    @Override // Ie.b
    public final int f() {
            r2 = this;
            Ie.f r0 = r2.f7623e
            int r0 = r0.e()
            int r1 = r2.f7621c
            int r0 = r0 + r1
            int r2 = r2.f7622d
            int r0 = r0 + r2
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f7622d
            Ie.l.a(r2, r0)
            int r0 = r1.f7621c
            int r2 = r2 + r0
            Ie.f r1 = r1.f7623e
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    @Override // Ie.f
    public final Ie.f q(int r2, int r3) {
            r1 = this;
            int r0 = r1.f7622d
            Ie.l.b(r2, r3, r0)
            int r0 = r1.f7621c
            int r2 = r2 + r0
            int r3 = r3 + r0
            Ie.f r1 = r1.f7623e
            Ie.f r1 = r1.q(r2, r3)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f7622d
            return r0
    }

    @Override // Ie.f, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            Ie.f r0 = r0.q(r1, r2)
            return r0
    }
}
