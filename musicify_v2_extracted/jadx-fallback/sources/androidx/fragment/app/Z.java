package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z implements androidx.lifecycle.InterfaceC2919q, p218k5.e, androidx.lifecycle.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.fragment.app.ComponentCallbacksC2867o f31021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.f0 f31022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.fragment.app.RunnableC2866n f31023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.e0.c f31024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.lifecycle.D f31025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p218k5.d f31026f;

    public Z(androidx.fragment.app.ComponentCallbacksC2867o r2, androidx.lifecycle.f0 r3, androidx.fragment.app.RunnableC2866n r4) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f31025e = r0
            r1.f31026f = r0
            r1.f31021a = r2
            r1.f31022b = r3
            r1.f31023c = r4
            return
    }

    public final void a(androidx.lifecycle.AbstractC2922u.a r1) {
            r0 = this;
            androidx.lifecycle.D r0 = r0.f31025e
            r0.g(r1)
            return
    }

    public final void b() {
            r3 = this;
            androidx.lifecycle.D r0 = r3.f31025e
            if (r0 != 0) goto L26
            androidx.lifecycle.D r0 = new androidx.lifecycle.D
            r0.<init>(r3)
            r3.f31025e = r0
            m5.b r0 = new m5.b
            I.x0 r1 = new I.x0
            r2 = 9
            r1.<init>(r3, r2)
            r0.<init>(r3, r1)
            k5.d r1 = new k5.d
            r1.<init>(r0)
            r3.f31026f = r1
            r0.a()
            androidx.fragment.app.n r3 = r3.f31023c
            r3.run()
        L26:
            return
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final p374s3.a getDefaultViewModelCreationExtras() {
            r5 = this;
            androidx.fragment.app.o r0 = r5.f31021a
            android.content.Context r1 = r0.requireContext()
            android.content.Context r1 = r1.getApplicationContext()
        La:
            boolean r2 = r1 instanceof android.content.ContextWrapper
            r3 = 0
            if (r2 == 0) goto L1d
            boolean r2 = r1 instanceof android.app.Application
            if (r2 == 0) goto L16
            android.app.Application r1 = (android.app.Application) r1
            goto L1e
        L16:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto La
        L1d:
            r1 = r3
        L1e:
            s3.d r2 = new s3.d
            r2.<init>(r3)
            java.util.LinkedHashMap r3 = r2.f75176a
            if (r1 == 0) goto L2c
            androidx.lifecycle.e0$a$a r4 = androidx.lifecycle.e0.a.f31553d
            r3.put(r4, r1)
        L2c:
            androidx.lifecycle.U$b r1 = androidx.lifecycle.U.f31500a
            r3.put(r1, r0)
            androidx.lifecycle.U$c r1 = androidx.lifecycle.U.f31501b
            r3.put(r1, r5)
            android.os.Bundle r5 = r0.getArguments()
            if (r5 == 0) goto L45
            androidx.lifecycle.U$d r5 = androidx.lifecycle.U.f31502c
            android.os.Bundle r0 = r0.getArguments()
            r3.put(r5, r0)
        L45:
            return r2
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final androidx.lifecycle.e0.c getDefaultViewModelProviderFactory() {
            r4 = this;
            androidx.fragment.app.o r0 = r4.f31021a
            androidx.lifecycle.e0$c r1 = r0.getDefaultViewModelProviderFactory()
            androidx.lifecycle.e0$c r2 = r0.mDefaultFactory
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L11
            r4.f31024d = r1
            return r1
        L11:
            androidx.lifecycle.e0$c r1 = r4.f31024d
            if (r1 != 0) goto L3b
            android.content.Context r1 = r0.requireContext()
            android.content.Context r1 = r1.getApplicationContext()
        L1d:
            boolean r2 = r1 instanceof android.content.ContextWrapper
            if (r2 == 0) goto L2f
            boolean r2 = r1 instanceof android.app.Application
            if (r2 == 0) goto L28
            android.app.Application r1 = (android.app.Application) r1
            goto L30
        L28:
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            goto L1d
        L2f:
            r1 = 0
        L30:
            androidx.lifecycle.W r2 = new androidx.lifecycle.W
            android.os.Bundle r3 = r0.getArguments()
            r2.<init>(r1, r0, r3)
            r4.f31024d = r2
        L3b:
            androidx.lifecycle.e0$c r4 = r4.f31024d
            return r4
    }

    @Override // androidx.lifecycle.C
    public final androidx.lifecycle.AbstractC2922u getLifecycle() {
            r0 = this;
            r0.b()
            androidx.lifecycle.D r0 = r0.f31025e
            return r0
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
            r0 = this;
            r0.b()
            k5.d r0 = r0.f31026f
            k5.c r0 = r0.f61877b
            return r0
    }

    @Override // androidx.lifecycle.g0
    public final androidx.lifecycle.f0 getViewModelStore() {
            r0 = this;
            r0.b()
            androidx.lifecycle.f0 r0 = r0.f31022b
            return r0
    }
}
