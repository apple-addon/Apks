package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends androidx.lifecycle.e0.e implements androidx.lifecycle.e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.app.Application f31507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.e0.a f31508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f31509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.AbstractC2922u f31510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p218k5.c f31511e;

    public W() {
            r1 = this;
            r1.<init>()
            androidx.lifecycle.e0$a r0 = new androidx.lifecycle.e0$a
            r0.<init>()
            r1.f31508b = r0
            return
    }

    @android.annotation.SuppressLint({"LambdaLast"})
    public W(android.app.Application r2, p218k5.e r3, android.os.Bundle r4) {
            r1 = this;
            r1.<init>()
            k5.c r0 = r3.getSavedStateRegistry()
            r1.f31511e = r0
            androidx.lifecycle.u r3 = r3.getLifecycle()
            r1.f31510d = r3
            r1.f31509c = r4
            r1.f31507a = r2
            if (r2 == 0) goto L26
            androidx.lifecycle.e0$a r3 = androidx.lifecycle.e0.a.f31552c
            if (r3 != 0) goto L20
            androidx.lifecycle.e0$a r3 = new androidx.lifecycle.e0$a
            r3.<init>(r2)
            androidx.lifecycle.e0.a.f31552c = r3
        L20:
            androidx.lifecycle.e0$a r2 = androidx.lifecycle.e0.a.f31552c
            kotlin.jvm.internal.l.d(r2)
            goto L2b
        L26:
            androidx.lifecycle.e0$a r2 = new androidx.lifecycle.e0$a
            r2.<init>()
        L2b:
            r1.f31508b = r2
            return
    }

    @Override // androidx.lifecycle.e0.c
    public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r2) {
            r1 = this;
            java.lang.String r0 = r2.getCanonicalName()
            if (r0 == 0) goto Lb
            androidx.lifecycle.b0 r1 = r1.e(r2, r0)
            return r1
        Lb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Local and anonymous classes can not be ViewModels"
            r1.<init>(r2)
            throw r1
    }

    @Override // androidx.lifecycle.e0.c
    public final androidx.lifecycle.b0 b(java.lang.Class r4, p374s3.d r5) {
            r3 = this;
            androidx.lifecycle.e0$f r0 = androidx.lifecycle.e0.f31550b
            java.util.LinkedHashMap r1 = r5.f75176a
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L73
            androidx.lifecycle.U$b r2 = androidx.lifecycle.U.f31500a
            java.lang.Object r2 = r1.get(r2)
            if (r2 == 0) goto L62
            androidx.lifecycle.U$c r2 = androidx.lifecycle.U.f31501b
            java.lang.Object r2 = r1.get(r2)
            if (r2 == 0) goto L62
            androidx.lifecycle.e0$a$a r0 = androidx.lifecycle.e0.a.f31553d
            java.lang.Object r0 = r1.get(r0)
            android.app.Application r0 = (android.app.Application) r0
            java.lang.Class<androidx.lifecycle.AndroidViewModel> r1 = androidx.lifecycle.AndroidViewModel.class
            boolean r1 = r1.isAssignableFrom(r4)
            if (r1 == 0) goto L35
            if (r0 == 0) goto L35
            java.util.List<java.lang.Class<?>> r2 = androidx.lifecycle.X.f31512a
            java.lang.reflect.Constructor r2 = androidx.lifecycle.X.a(r2, r4)
            goto L3b
        L35:
            java.util.List<java.lang.Class<?>> r2 = androidx.lifecycle.X.f31513b
            java.lang.reflect.Constructor r2 = androidx.lifecycle.X.a(r2, r4)
        L3b:
            if (r2 != 0) goto L44
            androidx.lifecycle.e0$a r3 = r3.f31508b
            androidx.lifecycle.b0 r3 = r3.b(r4, r5)
            return r3
        L44:
            if (r1 == 0) goto L55
            if (r0 == 0) goto L55
            androidx.lifecycle.SavedStateHandle r3 = androidx.lifecycle.U.a(r5)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}
            androidx.lifecycle.b0 r3 = androidx.lifecycle.X.b(r4, r2, r3)
            return r3
        L55:
            androidx.lifecycle.SavedStateHandle r3 = androidx.lifecycle.U.a(r5)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            androidx.lifecycle.b0 r3 = androidx.lifecycle.X.b(r4, r2, r3)
            return r3
        L62:
            androidx.lifecycle.u r5 = r3.f31510d
            if (r5 == 0) goto L6b
            androidx.lifecycle.b0 r3 = r3.e(r4, r0)
            return r3
        L6b:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel."
            r3.<init>(r4)
            throw r3
        L73:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "VIEW_MODEL_KEY must always be provided by ViewModelProvider"
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.lifecycle.e0.c
    public final androidx.lifecycle.b0 c(p445vi.d r2, p374s3.d r3) {
            r1 = this;
            java.lang.String r0 = "modelClass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Class r2 = p287ni.a.h(r2)
            androidx.lifecycle.b0 r1 = r1.b(r2, r3)
            return r1
    }

    @Override // androidx.lifecycle.e0.e
    public final void d(androidx.lifecycle.b0 r2) {
            r1 = this;
            androidx.lifecycle.u r0 = r1.f31510d
            if (r0 == 0) goto Lc
            k5.c r1 = r1.f31511e
            kotlin.jvm.internal.l.d(r1)
            androidx.lifecycle.r.a(r2, r1, r0)
        Lc:
            return
    }

    public final androidx.lifecycle.b0 e(java.lang.Class r8, java.lang.String r9) {
            r7 = this;
            androidx.lifecycle.u r0 = r7.f31510d
            if (r0 == 0) goto La8
            java.lang.Class<androidx.lifecycle.AndroidViewModel> r1 = androidx.lifecycle.AndroidViewModel.class
            boolean r1 = r1.isAssignableFrom(r8)
            android.app.Application r2 = r7.f31507a
            if (r1 == 0) goto L17
            if (r2 == 0) goto L17
            java.util.List<java.lang.Class<?>> r3 = androidx.lifecycle.X.f31512a
            java.lang.reflect.Constructor r3 = androidx.lifecycle.X.a(r3, r8)
            goto L1d
        L17:
            java.util.List<java.lang.Class<?>> r3 = androidx.lifecycle.X.f31513b
            java.lang.reflect.Constructor r3 = androidx.lifecycle.X.a(r3, r8)
        L1d:
            if (r3 != 0) goto L3d
            if (r2 == 0) goto L28
            androidx.lifecycle.e0$a r7 = r7.f31508b
            androidx.lifecycle.b0 r7 = r7.a(r8)
            return r7
        L28:
            androidx.lifecycle.e0$d r7 = androidx.lifecycle.e0.d.f31555a
            if (r7 != 0) goto L33
            androidx.lifecycle.e0$d r7 = new androidx.lifecycle.e0$d
            r7.<init>()
            androidx.lifecycle.e0.d.f31555a = r7
        L33:
            androidx.lifecycle.e0$d r7 = androidx.lifecycle.e0.d.f31555a
            kotlin.jvm.internal.l.d(r7)
            androidx.lifecycle.b0 r7 = Mf.e.e(r8)
            return r7
        L3d:
            k5.c r4 = r7.f31511e
            kotlin.jvm.internal.l.d(r4)
            android.os.Bundle r5 = r4.a(r9)
            if (r5 != 0) goto L4a
            android.os.Bundle r5 = r7.f31509c
        L4a:
            if (r5 != 0) goto L52
            androidx.lifecycle.SavedStateHandle r7 = new androidx.lifecycle.SavedStateHandle
            r7.<init>()
            goto L68
        L52:
            java.lang.Class<androidx.lifecycle.SavedStateHandle> r7 = androidx.lifecycle.SavedStateHandle.class
            java.lang.ClassLoader r7 = r7.getClassLoader()
            kotlin.jvm.internal.l.d(r7)
            r5.setClassLoader(r7)
            ci.c r7 = p218k5.b.e(r5)
            androidx.lifecycle.SavedStateHandle r5 = new androidx.lifecycle.SavedStateHandle
            r5.<init>(r7)
            r7 = r5
        L68:
            androidx.lifecycle.T r5 = new androidx.lifecycle.T
            r5.<init>(r7, r9)
            r5.a(r0, r4)
            androidx.lifecycle.u$b r9 = r0.b()
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            if (r9 == r6) goto L8a
            androidx.lifecycle.u$b r6 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r9 = r9.a(r6)
            if (r9 == 0) goto L81
            goto L8a
        L81:
            androidx.lifecycle.s r9 = new androidx.lifecycle.s
            r9.<init>(r0, r4)
            r0.a(r9)
            goto L8d
        L8a:
            r4.d()
        L8d:
            if (r1 == 0) goto L9a
            if (r2 == 0) goto L9a
            java.lang.Object[] r7 = new java.lang.Object[]{r2, r7}
            androidx.lifecycle.b0 r7 = androidx.lifecycle.X.b(r8, r3, r7)
            goto La2
        L9a:
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            androidx.lifecycle.b0 r7 = androidx.lifecycle.X.b(r8, r3, r7)
        La2:
            java.lang.String r8 = "androidx.lifecycle.savedstate.vm.tag"
            r7.addCloseable(r8, r5)
            return r7
        La8:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.String r8 = "SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras)."
            r7.<init>(r8)
            throw r7
    }
}
