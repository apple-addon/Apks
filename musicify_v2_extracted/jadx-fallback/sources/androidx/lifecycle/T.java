package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T implements androidx.lifecycle.A, java.lang.AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f31497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.SavedStateHandle f31498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31499c;

    public T(androidx.lifecycle.SavedStateHandle r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f31497a = r2
            r0.f31498b = r1
            return
    }

    public final void a(androidx.lifecycle.AbstractC2922u r2, p218k5.c r3) {
            r1 = this;
            java.lang.String r0 = "registry"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "lifecycle"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.f31499c
            if (r0 != 0) goto L20
            r0 = 1
            r1.f31499c = r0
            r2.a(r1)
            androidx.lifecycle.SavedStateHandle r2 = r1.f31498b
            r3.b r2 = r2.f31496b
            r3.a r2 = r2.f74677e
            java.lang.String r1 = r1.f31497a
            r3.c(r1, r2)
            return
        L20:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Already attached to lifecycleOwner"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r2, androidx.lifecycle.AbstractC2922u.a r3) {
            r1 = this;
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            if (r3 != r0) goto Le
            r3 = 0
            r1.f31499c = r3
            androidx.lifecycle.u r2 = r2.getLifecycle()
            r2.d(r1)
        Le:
            return
    }
}
