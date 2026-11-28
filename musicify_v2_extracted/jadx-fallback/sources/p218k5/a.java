package p218k5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p218k5.e f61872a;

    /* JADX INFO: renamed from: k5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0736a implements k5.c.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.LinkedHashSet f61873a;

        public C0736a(p218k5.c r2) {
                r1 = this;
                java.lang.String r0 = "registry"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                r1.f61873a = r0
                java.lang.String r0 = "androidx.savedstate.Restarter"
                r2.c(r0, r1)
                return
        }

        @Override // k5.c.b
        public final android.os.Bundle a() {
                r2 = this;
                r0 = 0
                kotlin.Pair[] r1 = new kotlin.Pair[r0]
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r1, r0)
                kotlin.Pair[] r0 = (kotlin.Pair[]) r0
                android.os.Bundle r0 = p352r2.c.a(r0)
                java.util.LinkedHashSet r2 = r2.f61873a
                java.util.List r2 = p042bi.v.M0(r2)
                java.lang.String r1 = "classes_to_restore"
                p218k5.f.c(r1, r2, r0)
                return r0
        }
    }

    public a(p218k5.e r2) {
            r1 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f61872a = r2
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r5, androidx.lifecycle.AbstractC2922u.a r6) {
            r4 = this;
            androidx.lifecycle.u$a r0 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            if (r6 != r0) goto La1
            androidx.lifecycle.u r5 = r5.getLifecycle()
            r5.d(r4)
            k5.e r4 = r4.f61872a
            k5.c r5 = r4.getSavedStateRegistry()
            java.lang.String r6 = "androidx.savedstate.Restarter"
            android.os.Bundle r5 = r5.a(r6)
            if (r5 != 0) goto L1b
            goto L98
        L1b:
            java.lang.String r6 = "classes_to_restore"
            java.util.ArrayList r5 = r5.getStringArrayList(r6)
            if (r5 == 0) goto L99
            java.util.Iterator r5 = r5.iterator()
        L27:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L98
            java.lang.Object r6 = r5.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "Class "
            java.lang.Class<k5.a> r1 = p218k5.a.class
            java.lang.ClassLoader r1 = r1.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> L8b
            r2 = 0
            java.lang.Class r1 = java.lang.Class.forName(r6, r2, r1)     // Catch: java.lang.ClassNotFoundException -> L8b
            java.lang.Class<k5.c$a> r3 = k5.c.a.class
            java.lang.Class r1 = r1.asSubclass(r3)     // Catch: java.lang.ClassNotFoundException -> L8b
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.ClassNotFoundException -> L8b
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L6f
            java.lang.reflect.Constructor r0 = r1.getDeclaredConstructor(r3)     // Catch: java.lang.NoSuchMethodException -> L6f
            r1 = 1
            r0.setAccessible(r1)
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L62
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Exception -> L62
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Exception -> L62
            k5.c$a r0 = (k5.c.a) r0     // Catch: java.lang.Exception -> L62
            r0.a(r4)
            goto L27
        L62:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r0 = "Failed to instantiate "
            java.lang.String r6 = A.b.e(r0, r6)
            r5.<init>(r6, r4)
            throw r5
        L6f:
            r4 = move-exception
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            java.lang.String r0 = r1.getSimpleName()
            r6.append(r0)
            java.lang.String r0 = " must have default constructor in order to be automatically recreated"
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6, r4)
            throw r5
        L8b:
            r4 = move-exception
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r1 = " wasn't found"
            java.lang.String r6 = F9.j.c(r0, r6, r1)
            r5.<init>(r6, r4)
            throw r5
        L98:
            return
        L99:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\""
            r4.<init>(r5)
            throw r4
        La1:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            java.lang.String r5 = "Next event must be ON_CREATE"
            r4.<init>(r5)
            throw r4
    }
}
