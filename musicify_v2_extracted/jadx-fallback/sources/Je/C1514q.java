package Je;

/* JADX INFO: renamed from: Je.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1514q extends Je.r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f9362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f9363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Je.r f9364e;

    public C1514q(Je.r r1, int r2, int r3) {
            r0 = this;
            r0.f9364e = r1
            r0.<init>()
            r0.f9362c = r2
            r0.f9363d = r3
            return
    }

    @Override // Je.AbstractC1511n
    public final int e() {
            r2 = this;
            Je.r r0 = r2.f9364e
            int r0 = r0.f()
            int r1 = r2.f9362c
            int r0 = r0 + r1
            int r2 = r2.f9363d
            int r0 = r0 + r2
            return r0
    }

    @Override // Je.AbstractC1511n
    public final int f() {
            r1 = this;
            Je.r r0 = r1.f9364e
            int r0 = r0.f()
            int r1 = r1.f9362c
            int r0 = r0 + r1
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            int r0 = r1.f9363d
            Je.C1507j.a(r2, r0)
            int r0 = r1.f9362c
            int r2 = r2 + r0
            Je.r r1 = r1.f9364e
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    @Override // Je.AbstractC1511n
    public final java.lang.Object[] n() {
            r0 = this;
            Je.r r0 = r0.f9364e
            java.lang.Object[] r0 = r0.n()
            return r0
    }

    @Override // Je.r
    public final Je.r q(int r2, int r3) {
            r1 = this;
            int r0 = r1.f9363d
            Je.C1507j.b(r2, r3, r0)
            int r0 = r1.f9362c
            int r2 = r2 + r0
            int r3 = r3 + r0
            Je.r r1 = r1.f9364e
            Je.r r1 = r1.q(r2, r3)
            return r1
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
            r0 = this;
            int r0 = r0.f9363d
            return r0
    }

    @Override // Je.r, java.util.List
    public final /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
            r0 = this;
            Je.r r0 = r0.q(r1, r2)
            return r0
    }
}
