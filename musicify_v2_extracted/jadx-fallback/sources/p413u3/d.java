package p413u3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.f0 f76413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.e0.c f76414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p374s3.a f76415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O2.j f76416d;

    public d(androidx.lifecycle.f0 r2, androidx.lifecycle.e0.c r3, p374s3.a r4) {
            r1 = this;
            java.lang.String r0 = "store"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "defaultExtras"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f76413a = r2
            r1.f76414b = r3
            r1.f76415c = r4
            O2.j r2 = new O2.j
            r2.<init>()
            r1.f76416d = r2
            return
    }

    public final androidx.lifecycle.b0 a(java.lang.String r5, p445vi.d r6) {
            r4 = this;
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            O2.j r0 = r4.f76416d
            monitor-enter(r0)
            androidx.lifecycle.f0 r1 = r4.f76413a     // Catch: java.lang.Throwable -> L2f
            r1.getClass()     // Catch: java.lang.Throwable -> L2f
            java.util.LinkedHashMap r1 = r1.f31556a     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r1 = r1.get(r5)     // Catch: java.lang.Throwable -> L2f
            androidx.lifecycle.b0 r1 = (androidx.lifecycle.b0) r1     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r6.c(r1)     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L37
            androidx.lifecycle.e0$c r4 = r4.f76414b     // Catch: java.lang.Throwable -> L2f
            boolean r5 = r4 instanceof androidx.lifecycle.e0.e     // Catch: java.lang.Throwable -> L2f
            if (r5 == 0) goto L31
            androidx.lifecycle.e0$e r4 = (androidx.lifecycle.e0.e) r4     // Catch: java.lang.Throwable -> L2f
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Throwable -> L2f
            r4.d(r1)     // Catch: java.lang.Throwable -> L2f
            goto L31
        L2f:
            r4 = move-exception
            goto L7d
        L31:
            java.lang.String r4 = "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel"
            kotlin.jvm.internal.l.e(r1, r4)     // Catch: java.lang.Throwable -> L2f
            goto L7b
        L37:
            s3.d r1 = new s3.d     // Catch: java.lang.Throwable -> L2f
            s3.a r2 = r4.f76415c     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2f
            androidx.lifecycle.e0$f r2 = androidx.lifecycle.e0.f31550b     // Catch: java.lang.Throwable -> L2f
            java.util.LinkedHashMap r3 = r1.f75176a     // Catch: java.lang.Throwable -> L2f
            r3.put(r2, r5)     // Catch: java.lang.Throwable -> L2f
            androidx.lifecycle.e0$c r2 = r4.f76414b     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = "factory"
            kotlin.jvm.internal.l.g(r2, r3)     // Catch: java.lang.Throwable -> L2f
            androidx.lifecycle.b0 r6 = r2.c(r6, r1)     // Catch: java.lang.Throwable -> L2f java.lang.AbstractMethodError -> L52
        L50:
            r1 = r6
            goto L64
        L52:
            java.lang.Class r3 = p287ni.a.h(r6)     // Catch: java.lang.Throwable -> L2f java.lang.AbstractMethodError -> L5b
            androidx.lifecycle.b0 r6 = r2.b(r3, r1)     // Catch: java.lang.Throwable -> L2f java.lang.AbstractMethodError -> L5b
            goto L50
        L5b:
            java.lang.Class r6 = p287ni.a.h(r6)     // Catch: java.lang.Throwable -> L2f
            androidx.lifecycle.b0 r6 = r2.a(r6)     // Catch: java.lang.Throwable -> L2f
            goto L50
        L64:
            androidx.lifecycle.f0 r4 = r4.f76413a     // Catch: java.lang.Throwable -> L2f
            r4.getClass()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r6 = "viewModel"
            kotlin.jvm.internal.l.g(r1, r6)     // Catch: java.lang.Throwable -> L2f
            java.util.LinkedHashMap r4 = r4.f31556a     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r4 = r4.put(r5, r1)     // Catch: java.lang.Throwable -> L2f
            androidx.lifecycle.b0 r4 = (androidx.lifecycle.b0) r4     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L7b
            r4.clear$lifecycle_viewmodel()     // Catch: java.lang.Throwable -> L2f
        L7b:
            monitor-exit(r0)
            return r1
        L7d:
            monitor-exit(r0)
            throw r4
    }
}
