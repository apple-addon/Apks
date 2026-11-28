package Rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends Rf.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Rf.n f18283d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.lang.Object[] f18284c;

    static {
            Rf.n r0 = new Rf.n
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r0.<init>(r1)
            Rf.n.f18283d = r0
            return
    }

    public n(java.lang.Object[] r1) {
            r0 = this;
            r0.<init>()
            r0.f18284c = r1
            return
    }

    @Override // Rf.l, Rf.i
    public final void d(java.lang.Object[] r2) {
            r1 = this;
            java.lang.Object[] r1 = r1.f18284c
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
            java.lang.Object[] r0 = r0.f18284c
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            r0 = 0
            Rf.C2021g.a(r2, r0)
            java.lang.Object[] r1 = r1.f18284c
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            r0 = 0
            return r0
    }
}
