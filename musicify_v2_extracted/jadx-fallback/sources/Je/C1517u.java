package Je;

/* JADX INFO: renamed from: Je.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1517u extends Je.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Je.C1517u f9370e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.lang.Object[] f9371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f9372d;

    static {
            Je.u r0 = new Je.u
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r1, r2)
            Je.C1517u.f9370e = r0
            return
    }

    public C1517u(int r1, java.lang.Object[] r2) {
            r0 = this;
            r0.<init>()
            r0.f9371c = r2
            r0.f9372d = r1
            return
    }

    @Override // Je.r, Je.AbstractC1511n
    public final void d(java.lang.Object[] r3) {
            r2 = this;
            r0 = 0
            int r1 = r2.f9372d
            java.lang.Object[] r2 = r2.f9371c
            java.lang.System.arraycopy(r2, r0, r3, r0, r1)
            return
    }

    @Override // Je.AbstractC1511n
    public final int e() {
            r0 = this;
            int r0 = r0.f9372d
            return r0
    }

    @Override // Je.AbstractC1511n
    public final int f() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f9372d
            Je.C1507j.a(r2, r0)
            java.lang.Object[] r1 = r1.f9371c
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            return r1
    }

    @Override // Je.AbstractC1511n
    public final java.lang.Object[] n() {
            r0 = this;
            java.lang.Object[] r0 = r0.f9371c
            return r0
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f9372d
            return r0
    }
}
