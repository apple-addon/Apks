package O4;

/* JADX INFO: renamed from: O4.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1808s implements androidx.lifecycle.C, androidx.lifecycle.g0, androidx.lifecycle.InterfaceC2919q, p218k5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R4.e f14720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O4.G f14721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.os.Bundle f14722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.AbstractC2922u.b f14723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final O4.P f14724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f14725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.os.Bundle f14726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R4.c f14727h;

    /* JADX INFO: renamed from: O4.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static O4.C1808s a(R4.e r9, O4.G r10, android.os.Bundle r11, androidx.lifecycle.AbstractC2922u.b r12, O4.P r13) {
                java.util.UUID r0 = java.util.UUID.randomUUID()
                java.lang.String r7 = r0.toString()
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.l.f(r7, r0)
                java.lang.String r0 = "destination"
                kotlin.jvm.internal.l.g(r10, r0)
                java.lang.String r0 = "hostLifecycleState"
                kotlin.jvm.internal.l.g(r12, r0)
                O4.s r1 = new O4.s
                r8 = 0
                r2 = r9
                r3 = r10
                r4 = r11
                r5 = r12
                r6 = r13
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                return r1
        }
    }

    static {
            return
    }

    public C1808s(R4.e r1, O4.G r2, android.os.Bundle r3, androidx.lifecycle.AbstractC2922u.b r4, O4.P r5, java.lang.String r6, android.os.Bundle r7) {
            r0 = this;
            r0.<init>()
            r0.f14720a = r1
            r0.f14721b = r2
            r0.f14722c = r3
            r0.f14723d = r4
            r0.f14724e = r5
            r0.f14725f = r6
            r0.f14726g = r7
            R4.c r1 = new R4.c
            r1.<init>(r0)
            r0.f14727h = r1
            K.L0 r1 = new K.L0
            r2 = 1
            r1.<init>(r0, r2)
            p020ai.l.b(r1)
            return
    }

    public final void a(androidx.lifecycle.AbstractC2922u.b r2) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            R4.c r1 = r1.f14727h
            r1.getClass()
            r1.f16859k = r2
            r1.b()
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L82
            boolean r1 = r5 instanceof O4.C1808s
            if (r1 != 0) goto L9
            goto L82
        L9:
            O4.s r5 = (O4.C1808s) r5
            java.lang.String r1 = r5.f14725f
            java.lang.String r2 = r4.f14725f
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L82
            O4.G r1 = r4.f14721b
            O4.G r2 = r5.f14721b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L82
            R4.c r1 = r4.f14727h
            androidx.lifecycle.D r1 = r1.f16858j
            R4.c r2 = r5.f14727h
            androidx.lifecycle.D r2 = r2.f16858j
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L82
            k5.c r1 = r4.getSavedStateRegistry()
            k5.c r2 = r5.getSavedStateRegistry()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L82
            android.os.Bundle r4 = r4.f14722c
            android.os.Bundle r5 = r5.f14722c
            boolean r1 = kotlin.jvm.internal.l.c(r4, r5)
            if (r1 != 0) goto L80
            if (r4 == 0) goto L82
            java.util.Set r1 = r4.keySet()
            if (r1 == 0) goto L82
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L5d
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L5d
            goto L80
        L5d:
            java.util.Iterator r1 = r1.iterator()
        L61:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L80
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r4.get(r2)
            if (r5 == 0) goto L78
            java.lang.Object r2 = r5.get(r2)
            goto L79
        L78:
            r2 = 0
        L79:
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 != 0) goto L61
            goto L82
        L80:
            r4 = 1
            return r4
        L82:
            return r0
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final p374s3.a getDefaultViewModelCreationExtras() {
            r6 = this;
            R4.c r0 = r6.f14727h
            r0.getClass()
            s3.d r1 = new s3.d
            r2 = 0
            r1.<init>(r2)
            androidx.lifecycle.U$b r3 = androidx.lifecycle.U.f31500a
            java.util.LinkedHashMap r4 = r1.f75176a
            O4.s r5 = r0.f16849a
            r4.put(r3, r5)
            androidx.lifecycle.U$c r3 = androidx.lifecycle.U.f31501b
            r4.put(r3, r5)
            android.os.Bundle r0 = r0.a()
            if (r0 == 0) goto L24
            androidx.lifecycle.U$d r3 = androidx.lifecycle.U.f31502c
            r4.put(r3, r0)
        L24:
            R4.e r6 = r6.f14720a
            if (r6 == 0) goto L35
            android.content.Context r6 = r6.f16866a
            android.content.Context r6 = r6.getApplicationContext()
            boolean r0 = r6 instanceof android.app.Application
            if (r0 == 0) goto L35
            android.app.Application r6 = (android.app.Application) r6
            goto L36
        L35:
            r6 = r2
        L36:
            if (r6 == 0) goto L39
            r2 = r6
        L39:
            if (r2 == 0) goto L40
            androidx.lifecycle.e0$a$a r6 = androidx.lifecycle.e0.a.f31553d
            r4.put(r6, r2)
        L40:
            return r1
    }

    @Override // androidx.lifecycle.InterfaceC2919q
    public final androidx.lifecycle.e0.c getDefaultViewModelProviderFactory() {
            r0 = this;
            R4.c r0 = r0.f14727h
            androidx.lifecycle.W r0 = r0.l
            return r0
    }

    @Override // androidx.lifecycle.C
    public final androidx.lifecycle.AbstractC2922u getLifecycle() {
            r0 = this;
            R4.c r0 = r0.f14727h
            androidx.lifecycle.D r0 = r0.f16858j
            return r0
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
            r0 = this;
            R4.c r0 = r0.f14727h
            k5.d r0 = r0.f16856h
            k5.c r0 = r0.f61877b
            return r0
    }

    @Override // androidx.lifecycle.g0
    public final androidx.lifecycle.f0 getViewModelStore() {
            r2 = this;
            R4.c r2 = r2.f14727h
            boolean r0 = r2.f16857i
            if (r0 == 0) goto L29
            androidx.lifecycle.D r0 = r2.f16858j
            androidx.lifecycle.u$b r0 = r0.f31431d
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r0 == r1) goto L21
            O4.P r0 = r2.f16853e
            if (r0 == 0) goto L19
            java.lang.String r2 = r2.f16854f
            androidx.lifecycle.f0 r2 = r0.getViewModelStore(r2)
            return r2
        L19:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph."
            r2.<init>(r0)
            throw r2
        L21:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed."
            r2.<init>(r0)
            throw r2
        L29:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state)."
            r2.<init>(r0)
            throw r2
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f14725f
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            O4.G r1 = r4.f14721b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            android.os.Bundle r0 = r4.f14722c
            if (r0 == 0) goto L3b
            java.util.Set r2 = r0.keySet()
            if (r2 == 0) goto L3b
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L1f:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3b
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            int r1 = r1 * 31
            java.lang.Object r3 = r0.get(r3)
            if (r3 == 0) goto L38
            int r3 = r3.hashCode()
            goto L39
        L38:
            r3 = 0
        L39:
            int r1 = r1 + r3
            goto L1f
        L3b:
            int r1 = r1 * 31
            R4.c r0 = r4.f14727h
            androidx.lifecycle.D r0 = r0.f16858j
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            k5.c r4 = r4.getSavedStateRegistry()
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r0 = this;
            R4.c r0 = r0.f14727h
            java.lang.String r0 = r0.toString()
            return r0
    }
}
