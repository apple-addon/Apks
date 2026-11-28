package I;

/* JADX INFO: renamed from: I.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1246j0<T> implements I.A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6779a;

    public C1246j0() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public C1246j0(int r1) {
            r0 = this;
            r0.<init>()
            r0.f6779a = r1
            return
    }

    @Override // I.InterfaceC1249l
    public final /* bridge */ /* synthetic */ I.j1 a(I.S0 r1) {
            r0 = this;
            I.n1 r0 = r0.a(r1)
            return r0
    }

    @Override // I.A, I.InterfaceC1249l
    public final <V extends I.AbstractC1262s> I.n1<V> a(I.S0<T, V> r1) {
            r0 = this;
            I.v1 r1 = new I.v1
            int r0 = r0.f6779a
            r1.<init>(r0)
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof I.C1246j0
            if (r0 == 0) goto Le
            I.j0 r2 = (I.C1246j0) r2
            int r2 = r2.f6779a
            int r1 = r1.f6779a
            if (r2 != r1) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f6779a
            return r0
    }
}
