package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends M5.D {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static N5.Z f13007k;
    public static N5.Z l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.Object f13008m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f13009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.work.a f13010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.impl.WorkDatabase f13011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V5.b f13012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.List<N5.r> f13013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N5.C1665p f13014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.work.impl.utils.k f13015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.content.BroadcastReceiver.PendingResult f13017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final S5.p f13018j;

    static {
            java.lang.String r0 = "WorkManagerImpl"
            M5.r.b(r0)
            r0 = 0
            N5.Z.f13007k = r0
            N5.Z.l = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            N5.Z.f13008m = r0
            return
    }

    public Z(android.content.Context r4, androidx.work.a r5, V5.b r6, androidx.work.impl.WorkDatabase r7, java.util.List<N5.r> r8, N5.C1665p r9, S5.p r10) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f13016h = r0
            android.content.Context r4 = r4.getApplicationContext()
            boolean r0 = r4.isDeviceProtectedStorage()
            if (r0 != 0) goto L8f
            M5.r$a r0 = new M5.r$a
            int r1 = r5.f34057h
            r0.<init>()
            java.lang.Object r1 = M5.r.f12281a
            monitor-enter(r1)
            M5.r$a r2 = M5.r.f12282b     // Catch: java.lang.Throwable -> L8c
            if (r2 != 0) goto L20
            M5.r.f12282b = r0     // Catch: java.lang.Throwable -> L8c
        L20:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8c
            r3.f13009a = r4
            r3.f13012d = r6
            r3.f13011c = r7
            r3.f13014f = r9
            r3.f13018j = r10
            r3.f13010b = r5
            r3.f13013e = r8
            Nj.C r10 = r6.a()
            java.lang.String r0 = "getTaskCoroutineDispatcher(...)"
            kotlin.jvm.internal.l.f(r10, r0)
            Uj.d r10 = Nj.H.a(r10)
            androidx.work.impl.utils.k r0 = new androidx.work.impl.utils.k
            r0.<init>(r7)
            r3.f13015g = r0
            androidx.work.impl.utils.m r0 = r6.b()
            int r1 = N5.C1669u.f13120a
            N5.s r1 = new N5.s
            r1.<init>(r0, r8, r5, r7)
            r9.a(r1)
            androidx.work.impl.utils.ForceStopRunnable r8 = new androidx.work.impl.utils.ForceStopRunnable
            r8.<init>(r4, r3)
            r6.c(r8)
            int r3 = N5.A.f12974b
            boolean r3 = androidx.work.impl.utils.l.a(r4, r5)
            if (r3 == 0) goto L8b
            U5.A r3 = r7.g()
            f5.f r3 = r3.r()
            N5.y r5 = new N5.y
            r6 = 4
            r7 = 0
            r5.<init>(r6, r7)
            Qj.C r6 = new Qj.C
            r6.<init>(r3, r5)
            r3 = -1
            Qj.g r3 = com.apple.android.music.library3.Q0.g(r6, r3)
            Qj.g r3 = com.apple.android.music.library3.Q0.o(r3)
            N5.z r5 = new N5.z
            r5.<init>(r4, r7)
            Qj.b0 r4 = new Qj.b0
            r4.<init>(r3, r5)
            com.apple.android.music.library3.Q0.B(r4, r10)
        L8b:
            return
        L8c:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L8c
            throw r3
        L8f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "Cannot initialize WorkManager in direct boot mode"
            r3.<init>(r4)
            throw r3
    }

    @java.lang.Deprecated
    public static N5.Z e() {
            java.lang.Object r0 = N5.Z.f13008m
            monitor-enter(r0)
            N5.Z r1 = N5.Z.f13007k     // Catch: java.lang.Throwable -> L9
            if (r1 == 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return r1
        L9:
            r1 = move-exception
            goto Lf
        Lb:
            N5.Z r1 = N5.Z.l     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            return r1
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L9
            throw r1
    }

    public static N5.Z f(android.content.Context r2) {
            java.lang.Object r0 = N5.Z.f13008m
            monitor-enter(r0)
            N5.Z r1 = e()     // Catch: java.lang.Throwable -> L20
            if (r1 != 0) goto L2a
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L20
            boolean r1 = r2 instanceof androidx.work.a.b     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L22
            r1 = r2
            androidx.work.a$b r1 = (androidx.work.a.b) r1     // Catch: java.lang.Throwable -> L20
            androidx.work.a r1 = r1.a()     // Catch: java.lang.Throwable -> L20
            g(r2, r1)     // Catch: java.lang.Throwable -> L20
            N5.Z r1 = f(r2)     // Catch: java.lang.Throwable -> L20
            goto L2a
        L20:
            r2 = move-exception
            goto L2c
        L22:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L20
            java.lang.String r1 = "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L20
            throw r2     // Catch: java.lang.Throwable -> L20
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            return r1
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            throw r2
    }

    public static void g(android.content.Context r3, androidx.work.a r4) {
            java.lang.Object r0 = N5.Z.f13008m
            monitor-enter(r0)
            N5.Z r1 = N5.Z.f13007k     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            N5.Z r2 = N5.Z.l     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto Lc
            goto L16
        Lc:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r4 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L14
        L14:
            r3 = move-exception
            goto L2c
        L16:
            if (r1 != 0) goto L2a
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            N5.Z r1 = N5.Z.l     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L26
            N5.Z r3 = N5.b0.d(r3, r4)     // Catch: java.lang.Throwable -> L14
            N5.Z.l = r3     // Catch: java.lang.Throwable -> L14
        L26:
            N5.Z r3 = N5.Z.l     // Catch: java.lang.Throwable -> L14
            N5.Z.f13007k = r3     // Catch: java.lang.Throwable -> L14
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
    }

    @Override // M5.D
    public final M5.v b(java.lang.String r2, M5.j r3, java.util.List<M5.u> r4) {
            r1 = this;
            N5.C r0 = new N5.C
            r0.<init>(r1, r2, r3, r4)
            M5.v r1 = r0.h1()
            return r1
    }

    public final M5.w c(java.lang.String r6) {
            r5 = this;
            androidx.work.a r0 = r5.f13010b
            M5.c r0 = r0.f34061m
            java.lang.String r1 = "CancelWorkByTag_"
            java.lang.String r1 = r1.concat(r6)
            V5.b r2 = r5.f13012d
            androidx.work.impl.utils.m r2 = r2.b()
            java.lang.String r3 = "getSerialTaskExecutor(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            androidx.work.impl.utils.b r3 = new androidx.work.impl.utils.b
            r4 = 0
            r3.<init>(r5, r4, r6)
            M5.w r5 = M5.z.a(r0, r1, r2, r3)
            return r5
    }

    public final M5.v d(java.lang.String r5, M5.EnumC1649i r6, M5.B r7) {
            r4 = this;
            M5.i r0 = M5.EnumC1649i.UPDATE
            if (r6 != r0) goto L2e
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r5, r6)
            java.lang.String r6 = "workRequest"
            kotlin.jvm.internal.l.g(r7, r6)
            androidx.work.a r6 = r4.f13010b
            M5.c r6 = r6.f34061m
            java.lang.String r0 = "enqueueUniquePeriodic_"
            java.lang.String r0 = r0.concat(r5)
            V5.b r1 = r4.f13012d
            androidx.work.impl.utils.m r1 = r1.b()
            java.lang.String r2 = "getSerialTaskExecutor(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            N5.e0 r2 = new N5.e0
            r3 = 0
            r2.<init>(r4, r5, r7, r3)
            M5.w r4 = M5.z.a(r6, r0, r1, r2)
            return r4
        L2e:
            M5.i r0 = M5.EnumC1649i.KEEP
            if (r6 != r0) goto L35
            M5.j r6 = M5.j.KEEP
            goto L37
        L35:
            M5.j r6 = M5.j.REPLACE
        L37:
            N5.C r0 = new N5.C
            java.util.List r7 = java.util.Collections.singletonList(r7)
            r0.<init>(r4, r5, r6, r7)
            M5.v r4 = r0.h1()
            return r4
    }

    public final void h() {
            r2 = this;
            java.lang.Object r0 = N5.Z.f13008m
            monitor-enter(r0)
            r1 = 1
            r2.f13016h = r1     // Catch: java.lang.Throwable -> L11
            android.content.BroadcastReceiver$PendingResult r1 = r2.f13017i     // Catch: java.lang.Throwable -> L11
            if (r1 == 0) goto L13
            r1.finish()     // Catch: java.lang.Throwable -> L11
            r1 = 0
            r2.f13017i = r1     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r2 = move-exception
            goto L15
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    public final void i() {
            r4 = this;
            androidx.work.a r0 = r4.f13010b
            M5.c r0 = r0.f34061m
            java.lang.String r1 = "ReschedulingWork"
            N5.Y r2 = new N5.Y
            r3 = 0
            r2.<init>(r4, r3)
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r0, r4)
            boolean r4 = android.os.Trace.isEnabled()
            if (r4 == 0) goto L1a
            p415u5.a.b(r1)     // Catch: java.lang.Throwable -> L23
        L1a:
            r2.invoke()     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L22
            android.os.Trace.endSection()
        L22:
            return
        L23:
            r0 = move-exception
            if (r4 == 0) goto L29
            android.os.Trace.endSection()
        L29:
            throw r0
    }
}
