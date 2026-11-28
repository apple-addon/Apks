package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends Rf.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.Object[] f18285f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Rf.o f18286g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object[] f18287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient java.lang.Object[] f18288e;

    static {
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            Rf.o.f18285f = r0
            Rf.o r1 = new Rf.o
            r1.<init>(r0, r0)
            Rf.o.f18286g = r1
            return
    }

    public o(java.lang.Object[] r1, java.lang.Object[] r2) {
            r0 = this;
            r0.<init>()
            r0.f18287d = r1
            r0.f18288e = r2
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            if (r1 == 0) goto L5
            java.lang.Object[] r0 = r0.f18288e
            int r0 = r0.length
        L5:
            r0 = 0
            return r0
    }

    @Override // Rf.i
    public final void d(java.lang.Object[] r2) {
            r1 = this;
            java.lang.Object[] r1 = r1.f18287d
            r0 = 0
            java.lang.System.arraycopy(r1, r0, r2, r0, r0)
            return
    }

    @Override // Rf.i
    public final int e() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Rf.i
    public final int f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Rf.i
    public final java.lang.Object[] g() {
            r0 = this;
            java.lang.Object[] r0 = r0.f18287d
            return r0
    }

    @Override // Rf.m, java.util.Collection, java.util.Set
    public final int hashCode() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Rf.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final java.util.Iterator iterator() {
            r1 = this;
            Rf.l r0 = r1.f18282b
            if (r0 != 0) goto La
            Rf.j r0 = Rf.l.f18280b
            Rf.n r0 = Rf.n.f18283d
            r1.f18282b = r0
        La:
            r1 = 0
            Rf.j r1 = r0.q(r1)
            return r1
    }

    @Override // Rf.m
    public final Rf.j n() {
            r1 = this;
            Rf.l r0 = r1.f18282b
            if (r0 != 0) goto La
            Rf.j r0 = Rf.l.f18280b
            Rf.n r0 = Rf.n.f18283d
            r1.f18282b = r0
        La:
            r1 = 0
            Rf.j r1 = r0.q(r1)
            return r1
    }

    @Override // Rf.m
    public final void q() {
            r0 = this;
            return
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
            r0 = this;
            r0 = 0
            return r0
    }
}
