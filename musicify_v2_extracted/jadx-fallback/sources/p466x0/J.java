package p466x0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements p308oi.l<p133g1.b, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p446w0.i6 f82538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f82539b;

    public J(p446w0.i6 r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f82538a = r1
            r0.f82539b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(p133g1.b r1) {
            r0 = this;
            g1.b r1 = (p133g1.b) r1
            android.view.KeyEvent r1 = r1.f58485a
            w0.i6 r1 = r0.f82538a
            boolean r1 = r1.b()
            if (r1 != 0) goto L13
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.t0<java.lang.Boolean> r0 = r0.f82539b
            r0.setValue(r1)
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
    }
}
