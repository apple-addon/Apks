package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13031d;

    public /* synthetic */ e0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f13028a = r4
            r0.f13029b = r1
            r0.f13030c = r2
            r0.f13031d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r26 = this;
            r0 = r26
            r1 = 1
            int r2 = r0.f13028a
            switch(r2) {
                case 0: goto L47;
                default: goto L8;
            }
        L8:
            java.lang.Object r2 = r0.f13029b
            w0.n4 r2 = (p446w0.C6461n4) r2
            x0.v<w0.o4> r3 = r2.f79432d
            z0.C0 r3 = r3.f82715g
            java.lang.Object r3 = r3.getValue()
            w0.o4 r3 = (p446w0.EnumC6468o4) r3
            int[] r4 = w0.L2.a.f78356a
            int r3 = r3.ordinal()
            r3 = r4[r3]
            if (r3 == r1) goto L3b
            r1 = 2
            r4 = 3
            r5 = 0
            java.lang.Object r0 = r0.f13031d
            Nj.G r0 = (Nj.G) r0
            if (r3 == r1) goto L32
            w0.I2 r1 = new w0.I2
            r1.<init>(r2, r5)
            Nj.C1699g.c(r0, r5, r5, r1, r4)
            goto L44
        L32:
            w0.H2 r1 = new w0.H2
            r1.<init>(r2, r5)
            Nj.C1699g.c(r0, r5, r5, r1, r4)
            goto L44
        L3b:
            java.lang.Object r0 = r0.f13030c
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L44:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L47:
            java.lang.Object r2 = r0.f13031d
            M5.B r2 = (M5.B) r2
            java.lang.Object r3 = r0.f13029b
            N5.Z r3 = (N5.Z) r3
            java.lang.Object r0 = r0.f13030c
            java.lang.String r0 = (java.lang.String) r0
            androidx.work.impl.WorkDatabase r4 = r3.f13011c
            U5.A r4 = r4.g()
            java.util.List r5 = r4.q(r0)
            int r6 = r5.size()
            if (r6 > r1) goto L1aa
            java.lang.Object r5 = p042bi.v.d0(r5)
            U5.z$b r5 = (U5.z.b) r5
            if (r5 != 0) goto L7f
            java.util.List r1 = Bd.c.l(r2)
            N5.C r2 = new N5.C
            M5.j r4 = M5.j.KEEP
            r2.<init>(r3, r0, r4, r1)
            androidx.work.impl.utils.d.a(r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L14c
        L7f:
            java.lang.String r6 = r5.f22192a
            U5.z r7 = r4.i(r6)
            if (r7 == 0) goto L19a
            boolean r7 = r7.c()
            if (r7 == 0) goto L192
            M5.C$b r7 = r5.f22193b
            M5.C$b r8 = M5.C.b.CANCELLED
            if (r7 != r8) goto Laa
            r4.a(r6)
            java.util.List r1 = Bd.c.l(r2)
            N5.C r2 = new N5.C
            M5.j r4 = M5.j.KEEP
            r2.<init>(r3, r0, r4, r1)
            androidx.work.impl.utils.d.a(r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L14c
        Laa:
            U5.z r4 = r2.f12241b
            java.lang.String r5 = r5.f22192a
            r14 = 0
            r16 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r17 = 33554430(0x1fffffe, float:9.4039537E-38)
            U5.z r0 = U5.z.b(r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r16, r17)
            java.lang.String r4 = "getProcessor(...)"
            N5.p r5 = r3.f13014f
            kotlin.jvm.internal.l.f(r5, r4)
            java.lang.String r4 = "getWorkDatabase(...)"
            androidx.work.impl.WorkDatabase r6 = r3.f13011c
            kotlin.jvm.internal.l.f(r6, r4)
            java.lang.String r4 = "<get-configuration>(...)"
            androidx.work.a r7 = r3.f13010b
            kotlin.jvm.internal.l.f(r7, r4)
            java.lang.String r4 = "getSchedulers(...)"
            java.util.List<N5.r> r3 = r3.f13013e
            kotlin.jvm.internal.l.f(r3, r4)
            U5.A r4 = r6.g()
            java.lang.String r8 = r0.f22169a
            U5.z r4 = r4.i(r8)
            if (r4 == 0) goto L183
            M5.C$b r9 = r4.f22170b
            boolean r9 = r9.a()
            if (r9 == 0) goto Lf4
            M5.D$a r0 = M5.D.a.NOT_APPLIED
            goto L14a
        Lf4:
            boolean r9 = r4.c()
            boolean r10 = r0.c()
            r9 = r9 ^ r10
            if (r9 != 0) goto L150
            java.lang.Object r9 = r5.f13109k
            monitor-enter(r9)
            N5.j0 r5 = r5.c(r8)     // Catch: java.lang.Throwable -> L14d
            if (r5 == 0) goto L10b
        L108:
            r25 = r1
            goto L10d
        L10b:
            r1 = 0
            goto L108
        L10d:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L14d
            if (r25 != 0) goto L127
            r1 = r3
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L117:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L127
            java.lang.Object r5 = r1.next()
            N5.r r5 = (N5.r) r5
            r5.a(r8)
            goto L117
        L127:
            N5.f0 r18 = new N5.f0
            java.util.Set<java.lang.String> r1 = r2.f12242c
            r21 = r0
            r24 = r1
            r22 = r3
            r20 = r4
            r19 = r6
            r23 = r8
            r18.<init>(r19, r20, r21, r22, r23, r24, r25)
            r2 = r18
            r0 = r19
            r1 = r22
            r0.runInTransaction(r2)
            if (r25 != 0) goto L148
            N5.C1669u.b(r7, r0, r1)
        L148:
            M5.D$a r0 = M5.D.a.NOT_APPLIED
        L14a:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L14c:
            return r0
        L14d:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L14d
            throw r0
        L150:
            r21 = r0
            r20 = r4
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Can't update "
            r1.<init>(r2)
            boolean r2 = r20.c()
            java.lang.String r3 = "OneTime"
            java.lang.String r4 = "Periodic"
            if (r2 == 0) goto L169
            r2 = r4
            goto L16a
        L169:
            r2 = r3
        L16a:
            r1.append(r2)
            java.lang.String r2 = " Worker to "
            r1.append(r2)
            boolean r2 = r21.c()
            if (r2 == 0) goto L179
            r3 = r4
        L179:
            java.lang.String r2 = " Worker. Update operation must preserve worker's type."
            java.lang.String r1 = J3.B.a(r1, r3, r2)
            r0.<init>(r1)
            throw r0
        L183:
            r0 = r8
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Worker with "
            java.lang.String r3 = " doesn't exist"
            java.lang.String r0 = F9.j.c(r2, r0, r3)
            r1.<init>(r0)
            throw r1
        L192:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type."
            r0.<init>(r1)
            throw r0
        L19a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "WorkSpec with "
            java.lang.String r3 = ", that matches a name \""
            java.lang.String r4 = "\", wasn't found"
            java.lang.String r0 = J3.C1344j.e(r2, r6, r3, r0, r4)
            r1.<init>(r0)
            throw r1
        L1aa:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Can't apply UPDATE policy to the chains of work."
            r0.<init>(r1)
            throw r0
    }
}
