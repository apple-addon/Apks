package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m0<T> extends androidx.paging.T<T> {
    public final androidx.paging.T<T> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f32821x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f32822y;

    public m0(androidx.paging.T<T> r8) {
            r7 = this;
            java.lang.String r0 = "pagedList"
            kotlin.jvm.internal.l.g(r8, r0)
            androidx.paging.b0 r2 = r8.n()
            Nj.G r3 = r8.f32606b
            Nj.C r4 = r8.f32607c
            androidx.paging.V<T> r0 = r8.f32608d
            r0.getClass()
            androidx.paging.V r5 = new androidx.paging.V
            r5.<init>(r0)
            androidx.paging.T$d r6 = r8.f32609e
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r1.l = r8
            r7 = 1
            r1.f32821x = r7
            r1.f32822y = r7
            return
    }

    @Override // androidx.paging.T
    public final void e(androidx.paging.C2929b r1) {
            r0 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // androidx.paging.T
    public final java.lang.Object g() {
            r0 = this;
            androidx.paging.T<T> r0 = r0.l
            java.lang.Object r0 = r0.g()
            return r0
    }

    @Override // androidx.paging.T
    public final boolean q() {
            r0 = this;
            boolean r0 = r0.f32822y
            return r0
    }

    @Override // androidx.paging.T
    public final boolean r() {
            r0 = this;
            boolean r0 = r0.f32821x
            return r0
    }

    @Override // androidx.paging.T
    public final void u(int r1) {
            r0 = this;
            return
    }
}
