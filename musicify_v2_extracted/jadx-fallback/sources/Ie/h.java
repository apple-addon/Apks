package Ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends Ie.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ie.h f7625e = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient java.lang.Object[] f7626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f7627d;

    static {
            Ie.h r0 = new Ie.h
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r1, r2)
            Ie.h.f7625e = r0
            return
    }

    public h(int r1, java.lang.Object[] r2) {
            r0 = this;
            r0.<init>()
            r0.f7626c = r2
            r0.f7627d = r1
            return
    }

    @Override // Ie.b
    public final java.lang.Object[] d() {
            r0 = this;
            java.lang.Object[] r0 = r0.f7626c
            return r0
    }

    @Override // Ie.b
    public final int e() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ie.b
    public final int f() {
            r0 = this;
            int r0 = r0.f7627d
            return r0
    }

    @Override // Ie.f, Ie.b
    public final int g(java.lang.Object[] r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.f7626c
            r1 = 0
            int r2 = r2.f7627d
            java.lang.System.arraycopy(r0, r1, r3, r1, r2)
            return r2
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f7627d
            Ie.l.a(r2, r0)
            java.lang.Object[] r1 = r1.f7626c
            r1 = r1[r2]
            java.util.Objects.requireNonNull(r1)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f7627d
            return r0
    }
}
