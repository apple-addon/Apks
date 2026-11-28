package androidx.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m0<T> extends T<T> {
    public final T<T> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f32821x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f32822y;

    /* JADX WARN: Illegal instructions before constructor call */
    public m0(T<T> pagedList) {
        kotlin.jvm.internal.l.g(pagedList, "pagedList");
        b0<?, T> b0VarN = pagedList.n();
        Nj.G g10 = pagedList.f32606b;
        Nj.C c10 = pagedList.f32607c;
        V<T> v9 = pagedList.f32608d;
        v9.getClass();
        super(b0VarN, g10, c10, new V(v9), pagedList.f32609e);
        this.l = pagedList;
        this.f32821x = true;
        this.f32822y = true;
    }

    @Override // androidx.paging.T
    public final void e(C2929b callback) {
        kotlin.jvm.internal.l.g(callback, "callback");
    }

    @Override // androidx.paging.T
    public final Object g() {
        return this.l.g();
    }

    @Override // androidx.paging.T
    public final boolean q() {
        return this.f32822y;
    }

    @Override // androidx.paging.T
    public final boolean r() {
        return this.f32821x;
    }

    @Override // androidx.paging.T
    public final void u(int i10) {
    }
}
