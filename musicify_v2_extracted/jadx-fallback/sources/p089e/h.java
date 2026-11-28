package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p089e.y f56996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p089e.i f56997b;

    public /* synthetic */ h(p089e.y r1, p089e.i r2) {
            r0 = this;
            r0.<init>()
            r0.f56996a = r1
            r0.f56997b = r2
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r1, androidx.lifecycle.AbstractC2922u.a r2) {
            r0 = this;
            int r1 = p089e.i.f56998V
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            if (r2 != r1) goto L15
            e.i r1 = r0.f56997b
            android.window.OnBackInvokedDispatcher r1 = e.i.b.a(r1)
            e.y r0 = r0.f56996a
            r0.f57050e = r1
            boolean r1 = r0.f57052g
            r0.e(r1)
        L15:
            return
    }
}
