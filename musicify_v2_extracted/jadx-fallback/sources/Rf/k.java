package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Rf.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f18277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f18278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rf.l f18279e;

    public k(Rf.l r1, int r2, int r3) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f18279e = r1
            r0.<init>()
            r0.f18277c = r2
            r0.f18278d = r3
            return
    }

    @Override // Rf.i
    public final int e() {
            r2 = this;
            Rf.l r0 = r2.f18279e
            int r0 = r0.f()
            int r1 = r2.f18277c
            int r0 = r0 + r1
            int r2 = r2.f18278d
            int r0 = r0 + r2
            return r0
    }

    @Override // Rf.i
    public final int f() {
            r1 = this;
            Rf.l r0 = r1.f18279e
            int r0 = r0.f()
            int r1 = r1.f18277c
            int r0 = r0 + r1
            return r0
    }

    @Override // Rf.i
    public final java.lang.Object[] g() {
            r0 = this;
            Rf.l r0 = r0.f18279e
            java.lang.Object[] r0 = r0.g()
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f18278d
            Rf.C2021g.a(r2, r0)
            int r0 = r1.f18277c
            int r2 = r2 + r0
            Rf.l r1 = r1.f18279e
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    @Override // Rf.l
    public final Rf.l n(int r2, int r3) {
            r1 = this;
            int r0 = r1.f18278d
            Rf.C2021g.b(r2, r3, r0)
            int r0 = r1.f18277c
            int r2 = r2 + r0
            int r3 = r3 + r0
            Rf.l r1 = r1.f18279e
            Rf.l r1 = r1.n(r2, r3)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f18278d
            return r0
    }

    @Override // Rf.l, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            Rf.l r0 = r0.n(r1, r2)
            return r0
    }
}
