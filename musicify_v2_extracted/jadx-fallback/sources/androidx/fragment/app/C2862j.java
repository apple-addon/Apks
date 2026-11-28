package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2862j extends kotlin.jvm.internal.n implements p308oi.l<java.util.Map.Entry<java.lang.String, android.view.View>, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.Collection<java.lang.String> f31087a;

    public C2862j(java.util.Collection<java.lang.String> r1) {
            r0 = this;
            r0.f31087a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(java.util.Map.Entry<java.lang.String, android.view.View> r2) {
            r1 = this;
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.String r0 = "entry"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Collection<java.lang.String> r1 = r1.f31087a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.Object r2 = r2.getValue()
            android.view.View r2 = (android.view.View) r2
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            java.lang.String r2 = x2.E.d.e(r2)
            boolean r1 = p042bi.v.T(r1, r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
