package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13002d;

    public /* synthetic */ W(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f12999a = r4
            r0.f13000b = r1
            r0.f13001c = r2
            r0.f13002d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r12 = this;
            int r0 = r12.f12999a
            switch(r0) {
                case 0: goto L2e;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r12.f13000b
            androidx.work.impl.WorkDatabase r0 = (androidx.work.impl.WorkDatabase) r0
            U5.A r0 = r0.g()
            java.lang.Object r1 = r12.f13001c
            java.lang.String r1 = (java.lang.String) r1
            java.util.List r0 = r0.k(r1)
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r12.f13002d
            N5.Z r2 = (N5.Z) r2
            androidx.work.impl.utils.c.a(r2, r1)
            goto L19
        L2d:
            return
        L2e:
            java.lang.Object r0 = r12.f13000b
            N5.X r0 = (N5.X) r0
            java.lang.Object r1 = r12.f13001c
            N5.v r1 = (N5.C1670v) r1
            java.lang.Object r12 = r12.f13002d
            androidx.work.WorkerParameters$a r12 = (androidx.work.WorkerParameters.a) r12
            N5.p r6 = r0.f13003a
            r6.getClass()
            U5.r r0 = r1.f13121a
            java.lang.String r10 = r0.f22155a
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            androidx.work.impl.WorkDatabase r2 = r6.f13103e
            N5.m r3 = new N5.m
            r3.<init>(r6, r9, r10)
            java.lang.Object r2 = r2.runInTransaction(r3)
            r8 = r2
            U5.z r8 = (U5.z) r8
            if (r8 != 0) goto L70
            M5.r r12 = M5.r.a()
            r0.toString()
            r12.getClass()
            V5.c r12 = r6.f13102d
            N5.o r1 = new N5.o
            r1.<init>(r6, r0)
            V5.c$a r12 = r12.f23502d
            r12.execute(r1)
            goto L127
        L70:
            java.lang.Object r11 = r6.f13109k
            monitor-enter(r11)
            java.lang.Object r2 = r6.f13109k     // Catch: java.lang.Throwable -> Laa
            monitor-enter(r2)     // Catch: java.lang.Throwable -> Laa
            N5.j0 r3 = r6.c(r10)     // Catch: java.lang.Throwable -> L128
            if (r3 == 0) goto L7e
            r3 = 1
            goto L7f
        L7e:
            r3 = 0
        L7f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L128
            if (r3 == 0) goto Lbc
            java.util.HashMap r12 = r6.f13106h     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r12 = r12.get(r10)     // Catch: java.lang.Throwable -> Laa
            java.util.Set r12 = (java.util.Set) r12     // Catch: java.lang.Throwable -> Laa
            java.util.Iterator r2 = r12.iterator()     // Catch: java.lang.Throwable -> Laa
            java.lang.Object r2 = r2.next()     // Catch: java.lang.Throwable -> Laa
            N5.v r2 = (N5.C1670v) r2     // Catch: java.lang.Throwable -> Laa
            U5.r r2 = r2.f13121a     // Catch: java.lang.Throwable -> Laa
            int r2 = r2.f22156b     // Catch: java.lang.Throwable -> Laa
            int r3 = r0.f22156b     // Catch: java.lang.Throwable -> Laa
            if (r2 != r3) goto Lae
            r12.add(r1)     // Catch: java.lang.Throwable -> Laa
            M5.r r12 = M5.r.a()     // Catch: java.lang.Throwable -> Laa
            r0.toString()     // Catch: java.lang.Throwable -> Laa
            r12.getClass()     // Catch: java.lang.Throwable -> Laa
            goto Lba
        Laa:
            r0 = move-exception
            r12 = r0
            goto L12c
        Lae:
            V5.c r12 = r6.f13102d     // Catch: java.lang.Throwable -> Laa
            N5.o r1 = new N5.o     // Catch: java.lang.Throwable -> Laa
            r1.<init>(r6, r0)     // Catch: java.lang.Throwable -> Laa
            V5.c$a r12 = r12.f23502d     // Catch: java.lang.Throwable -> Laa
            r12.execute(r1)     // Catch: java.lang.Throwable -> Laa
        Lba:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Laa
            goto L127
        Lbc:
            int r2 = r8.f22187t     // Catch: java.lang.Throwable -> Laa
            int r3 = r0.f22156b     // Catch: java.lang.Throwable -> Laa
            if (r2 == r3) goto Ld0
            V5.c r12 = r6.f13102d     // Catch: java.lang.Throwable -> Laa
            N5.o r1 = new N5.o     // Catch: java.lang.Throwable -> Laa
            r1.<init>(r6, r0)     // Catch: java.lang.Throwable -> Laa
            V5.c$a r12 = r12.f23502d     // Catch: java.lang.Throwable -> Laa
            r12.execute(r1)     // Catch: java.lang.Throwable -> Laa
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Laa
            goto L127
        Ld0:
            N5.j0$a r2 = new N5.j0$a     // Catch: java.lang.Throwable -> Laa
            android.content.Context r3 = r6.f13100b     // Catch: java.lang.Throwable -> Laa
            androidx.work.a r4 = r6.f13101c     // Catch: java.lang.Throwable -> Laa
            V5.c r5 = r6.f13102d     // Catch: java.lang.Throwable -> Laa
            androidx.work.impl.WorkDatabase r7 = r6.f13103e     // Catch: java.lang.Throwable -> Laa
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Laa
            if (r12 == 0) goto Le1
            r2.f13070h = r12     // Catch: java.lang.Throwable -> Laa
        Le1:
            N5.j0 r12 = new N5.j0     // Catch: java.lang.Throwable -> Laa
            r12.<init>(r2)     // Catch: java.lang.Throwable -> Laa
            V5.c r2 = r12.f13055e     // Catch: java.lang.Throwable -> Laa
            Nj.C r2 = r2.f23500b     // Catch: java.lang.Throwable -> Laa
            Nj.t0 r3 = Nj.C1727u0.c()     // Catch: java.lang.Throwable -> Laa
            ei.e r2 = r2.plus(r3)     // Catch: java.lang.Throwable -> Laa
            N5.l0 r3 = new N5.l0     // Catch: java.lang.Throwable -> Laa
            r4 = 0
            r3.<init>(r12, r4)     // Catch: java.lang.Throwable -> Laa
            T1.c$d r2 = M5.q.b(r2, r3)     // Catch: java.lang.Throwable -> Laa
            N5.n r3 = new N5.n     // Catch: java.lang.Throwable -> Laa
            r3.<init>(r6, r2, r12)     // Catch: java.lang.Throwable -> Laa
            V5.c r4 = r6.f13102d     // Catch: java.lang.Throwable -> Laa
            V5.c$a r4 = r4.f23502d     // Catch: java.lang.Throwable -> Laa
            T1.c$d$a r2 = r2.f20786b     // Catch: java.lang.Throwable -> Laa
            r2.o(r3, r4)     // Catch: java.lang.Throwable -> Laa
            java.util.HashMap r2 = r6.f13105g     // Catch: java.lang.Throwable -> Laa
            r2.put(r10, r12)     // Catch: java.lang.Throwable -> Laa
            java.util.HashSet r12 = new java.util.HashSet     // Catch: java.lang.Throwable -> Laa
            r12.<init>()     // Catch: java.lang.Throwable -> Laa
            r12.add(r1)     // Catch: java.lang.Throwable -> Laa
            java.util.HashMap r1 = r6.f13106h     // Catch: java.lang.Throwable -> Laa
            r1.put(r10, r12)     // Catch: java.lang.Throwable -> Laa
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Laa
            M5.r r12 = M5.r.a()
            r0.toString()
            r12.getClass()
        L127:
            return
        L128:
            r0 = move-exception
            r12 = r0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L128
            throw r12     // Catch: java.lang.Throwable -> Laa
        L12c:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> Laa
            throw r12
    }
}
