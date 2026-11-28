package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.lifecycle.U.b f31500a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.lifecycle.U.c f31501b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.lifecycle.U.d f31502c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.lifecycle.e0.c {
        @Override // androidx.lifecycle.e0.c
        public final androidx.lifecycle.b0 c(p445vi.d r1, p374s3.d r2) {
                r0 = this;
                java.lang.String r0 = "modelClass"
                kotlin.jvm.internal.l.g(r1, r0)
                androidx.lifecycle.SavedStateHandlesVM r0 = new androidx.lifecycle.SavedStateHandlesVM
                r0.<init>()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements s3.a.b<p218k5.e> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements s3.a.b<androidx.lifecycle.g0> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements s3.a.b<android.os.Bundle> {
    }

    static {
            androidx.lifecycle.U$b r0 = new androidx.lifecycle.U$b
            r0.<init>()
            androidx.lifecycle.U.f31500a = r0
            androidx.lifecycle.U$c r0 = new androidx.lifecycle.U$c
            r0.<init>()
            androidx.lifecycle.U.f31501b = r0
            androidx.lifecycle.U$d r0 = new androidx.lifecycle.U$d
            r0.<init>()
            androidx.lifecycle.U.f31502c = r0
            return
    }

    public static final androidx.lifecycle.SavedStateHandle a(p374s3.a r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            androidx.lifecycle.U$b r0 = androidx.lifecycle.U.f31500a
            java.lang.Object r0 = r7.a(r0)
            k5.e r0 = (p218k5.e) r0
            if (r0 == 0) goto Lbf
            androidx.lifecycle.U$c r1 = androidx.lifecycle.U.f31501b
            java.lang.Object r1 = r7.a(r1)
            androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
            if (r1 == 0) goto Lb7
            androidx.lifecycle.U$d r2 = androidx.lifecycle.U.f31502c
            java.lang.Object r2 = r7.a(r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            androidx.lifecycle.e0$f r3 = androidx.lifecycle.e0.f31550b
            java.lang.Object r7 = r7.a(r3)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto Laf
            k5.c r0 = r0.getSavedStateRegistry()
            k5.c$b r0 = r0.b()
            boolean r3 = r0 instanceof androidx.lifecycle.V
            r4 = 0
            if (r3 == 0) goto L3b
            androidx.lifecycle.V r0 = (androidx.lifecycle.V) r0
            goto L3c
        L3b:
            r0 = r4
        L3c:
            if (r0 == 0) goto La7
            androidx.lifecycle.SavedStateHandlesVM r1 = c(r1)
            java.util.Map r3 = r1.getHandles()
            java.lang.Object r3 = r3.get(r7)
            androidx.lifecycle.SavedStateHandle r3 = (androidx.lifecycle.SavedStateHandle) r3
            if (r3 != 0) goto La6
            r0.b()
            android.os.Bundle r3 = r0.f31505c
            if (r3 != 0) goto L56
            goto L7c
        L56:
            boolean r5 = r3.containsKey(r7)
            if (r5 != 0) goto L5d
            goto L7c
        L5d:
            android.os.Bundle r5 = r3.getBundle(r7)
            if (r5 != 0) goto L70
            r5 = 0
            kotlin.Pair[] r6 = new kotlin.Pair[r5]
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r6, r5)
            kotlin.Pair[] r5 = (kotlin.Pair[]) r5
            android.os.Bundle r5 = p352r2.c.a(r5)
        L70:
            r3.remove(r7)
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L7b
            r0.f31505c = r4
        L7b:
            r4 = r5
        L7c:
            if (r4 != 0) goto L7f
            goto L80
        L7f:
            r2 = r4
        L80:
            if (r2 != 0) goto L88
            androidx.lifecycle.SavedStateHandle r0 = new androidx.lifecycle.SavedStateHandle
            r0.<init>()
            goto L9e
        L88:
            java.lang.Class<androidx.lifecycle.SavedStateHandle> r0 = androidx.lifecycle.SavedStateHandle.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            kotlin.jvm.internal.l.d(r0)
            r2.setClassLoader(r0)
            ci.c r0 = p218k5.b.e(r2)
            androidx.lifecycle.SavedStateHandle r2 = new androidx.lifecycle.SavedStateHandle
            r2.<init>(r0)
            r0 = r2
        L9e:
            java.util.Map r1 = r1.getHandles()
            r1.put(r7, r0)
            return r0
        La6:
            return r3
        La7:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call"
            r7.<init>(r0)
            throw r7
        Laf:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `VIEW_MODEL_KEY`"
            r7.<init>(r0)
            throw r7
        Lb7:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`"
            r7.<init>(r0)
            throw r7
        Lbf:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`"
            r7.<init>(r0)
            throw r7
    }

    public static final <T extends p218k5.e & androidx.lifecycle.g0> void b(T r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.lifecycle.u r0 = r3.getLifecycle()
            androidx.lifecycle.u$b r0 = r0.b()
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            if (r0 == r1) goto L1e
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED
            if (r0 != r1) goto L16
            goto L1e
        L16:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            r3.<init>(r0)
            throw r3
        L1e:
            k5.c r0 = r3.getSavedStateRegistry()
            k5.c$b r0 = r0.b()
            if (r0 != 0) goto L49
            androidx.lifecycle.V r0 = new androidx.lifecycle.V
            k5.c r1 = r3.getSavedStateRegistry()
            r2 = r3
            androidx.lifecycle.g0 r2 = (androidx.lifecycle.g0) r2
            r0.<init>(r1, r2)
            k5.c r1 = r3.getSavedStateRegistry()
            java.lang.String r2 = "androidx.lifecycle.internal.SavedStateHandlesProvider"
            r1.c(r2, r0)
            androidx.lifecycle.u r3 = r3.getLifecycle()
            androidx.lifecycle.S r1 = new androidx.lifecycle.S
            r1.<init>(r0)
            r3.a(r1)
        L49:
            return
    }

    public static final androidx.lifecycle.SavedStateHandlesVM c(androidx.lifecycle.g0 r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.lifecycle.U$a r0 = new androidx.lifecycle.U$a
            r0.<init>()
            r1 = 4
            androidx.lifecycle.e0 r2 = androidx.lifecycle.e0.b.a(r2, r0, r1)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<androidx.lifecycle.SavedStateHandlesVM> r1 = androidx.lifecycle.SavedStateHandlesVM.class
            vi.d r0 = r0.b(r1)
            u3.d r2 = r2.f31551a
            java.lang.String r1 = "androidx.lifecycle.internal.SavedStateHandlesVM"
            androidx.lifecycle.b0 r2 = r2.a(r1, r0)
            androidx.lifecycle.SavedStateHandlesVM r2 = (androidx.lifecycle.SavedStateHandlesVM) r2
            return r2
    }
}
