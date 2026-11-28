package A5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.os.Handler f322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A5.d f323b;

    public e(android.os.Handler r1, A5.d r2) {
            r0 = this;
            r0.<init>()
            r0.f322a = r1
            r0.f323b = r2
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r2, androidx.lifecycle.AbstractC2922u.a r3) {
            r1 = this;
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            if (r3 != r0) goto L12
            android.os.Handler r3 = r1.f322a
            A5.d r0 = r1.f323b
            r3.removeCallbacks(r0)
            androidx.lifecycle.u r2 = r2.getLifecycle()
            r2.d(r1)
        L12:
            return
    }
}
