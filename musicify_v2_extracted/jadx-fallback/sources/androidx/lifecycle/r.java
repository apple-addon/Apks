package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/lifecycle/r$a;", "Lk5/c$a;", "<init>", "()V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements k5.c.a {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // k5.c.a
        public final void a(p218k5.e r5) {
                r4 = this;
                java.lang.String r4 = "owner"
                kotlin.jvm.internal.l.g(r5, r4)
                boolean r4 = r5 instanceof androidx.lifecycle.g0
                if (r4 == 0) goto L5f
                r4 = r5
                androidx.lifecycle.g0 r4 = (androidx.lifecycle.g0) r4
                androidx.lifecycle.f0 r4 = r4.getViewModelStore()
                k5.c r0 = r5.getSavedStateRegistry()
                r4.getClass()
                java.util.HashSet r1 = new java.util.HashSet
                java.util.LinkedHashMap r4 = r4.f31556a
                java.util.Set r2 = r4.keySet()
                java.util.Collection r2 = (java.util.Collection) r2
                r1.<init>(r2)
                java.util.Iterator r1 = r1.iterator()
            L28:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L4a
                java.lang.Object r2 = r1.next()
                java.lang.String r2 = (java.lang.String) r2
                java.lang.String r3 = "key"
                kotlin.jvm.internal.l.g(r2, r3)
                java.lang.Object r2 = r4.get(r2)
                androidx.lifecycle.b0 r2 = (androidx.lifecycle.b0) r2
                if (r2 != 0) goto L42
                goto L28
            L42:
                androidx.lifecycle.u r3 = r5.getLifecycle()
                androidx.lifecycle.r.a(r2, r0, r3)
                goto L28
            L4a:
                java.util.HashSet r5 = new java.util.HashSet
                java.util.Set r4 = r4.keySet()
                java.util.Collection r4 = (java.util.Collection) r4
                r5.<init>(r4)
                boolean r4 = r5.isEmpty()
                if (r4 != 0) goto L5e
                r0.d()
            L5e:
                return
            L5f:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r0 = "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: "
                r4.<init>(r0)
                r4.append(r5)
                java.lang.String r4 = r4.toString()
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r4 = r4.toString()
                r5.<init>(r4)
                throw r5
        }
    }

    public static final void a(androidx.lifecycle.b0 r1, p218k5.c r2, androidx.lifecycle.AbstractC2922u r3) {
            java.lang.String r0 = "registry"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "lifecycle"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "androidx.lifecycle.savedstate.vm.tag"
            java.lang.AutoCloseable r1 = r1.getCloseable(r0)
            androidx.lifecycle.T r1 = (androidx.lifecycle.T) r1
            if (r1 == 0) goto L38
            boolean r0 = r1.f31499c
            if (r0 != 0) goto L38
            r1.a(r3, r2)
            androidx.lifecycle.u$b r1 = r3.b()
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.INITIALIZED
            if (r1 == r0) goto L35
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r1 = r1.a(r0)
            if (r1 == 0) goto L2c
            goto L35
        L2c:
            androidx.lifecycle.s r1 = new androidx.lifecycle.s
            r1.<init>(r3, r2)
            r3.a(r1)
            return
        L35:
            r2.d()
        L38:
            return
    }
}
