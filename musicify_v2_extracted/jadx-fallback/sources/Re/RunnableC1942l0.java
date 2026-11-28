package Re;

/* JADX INFO: renamed from: Re.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1942l0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Re.C1947m0 f17968f;

    public RunnableC1942l0(Re.C1947m0 r1, int r2, java.lang.String r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            r0 = this;
            r0.<init>()
            r0.f17963a = r2
            r0.f17964b = r3
            r0.f17965c = r4
            r0.f17966d = r5
            r0.f17967e = r6
            r0.f17968f = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r15 = this;
            Re.m0 r0 = r15.f17968f
            Re.R0 r0 = r0.f18141a
            Re.x0 r0 = r0.f17597h
            Re.R0.g(r0)
            boolean r1 = r0.f18207b
            if (r1 != 0) goto L1a
            Re.m0 r15 = r15.f17968f
            java.lang.String r0 = "Persisted config not initialized. Not logging error/warn"
            java.lang.String r15 = r15.v()
            r1 = 6
            android.util.Log.println(r1, r15, r0)
            return
        L1a:
            Re.m0 r1 = r15.f17968f
            char r2 = r1.f17988c
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L7e
            Re.R0 r1 = r1.f18141a
            Re.j r1 = r1.f17595g
            java.lang.Boolean r2 = r1.f17899e
            if (r2 != 0) goto L69
            monitor-enter(r1)
            java.lang.Boolean r2 = r1.f17899e     // Catch: java.lang.Throwable -> L49
            if (r2 != 0) goto L65
            Re.R0 r2 = r1.f18141a     // Catch: java.lang.Throwable -> L49
            android.content.Context r2 = r2.f17583a     // Catch: java.lang.Throwable -> L49
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = p384se.f.a()     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L52
            java.lang.String r2 = r2.processName     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L4b
            boolean r2 = r2.equals(r5)     // Catch: java.lang.Throwable -> L49
            if (r2 == 0) goto L4b
            r2 = r4
            goto L4c
        L49:
            r15 = move-exception
            goto L67
        L4b:
            r2 = r3
        L4c:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L49
            r1.f17899e = r2     // Catch: java.lang.Throwable -> L49
        L52:
            java.lang.Boolean r2 = r1.f17899e     // Catch: java.lang.Throwable -> L49
            if (r2 != 0) goto L65
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L49
            r1.f17899e = r2     // Catch: java.lang.Throwable -> L49
            Re.m0 r2 = r1.j()     // Catch: java.lang.Throwable -> L49
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L49
            java.lang.String r5 = "My process not in the list of running processes"
            r2.b(r5)     // Catch: java.lang.Throwable -> L49
        L65:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
            goto L69
        L67:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L49
            throw r15
        L69:
            java.lang.Boolean r1 = r1.f17899e
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L78
            Re.m0 r1 = r15.f17968f
            r2 = 67
            r1.f17988c = r2
            goto L7e
        L78:
            Re.m0 r1 = r15.f17968f
            r2 = 99
            r1.f17988c = r2
        L7e:
            Re.m0 r1 = r15.f17968f
            long r5 = r1.f17989d
            r7 = 0
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 >= 0) goto L8d
            r5 = 118003(0x1ccf3, double:5.8301E-319)
            r1.f17989d = r5
        L8d:
            java.lang.String r1 = "01VDIWEA?"
            int r2 = r15.f17963a
            char r1 = r1.charAt(r2)
            Re.m0 r2 = r15.f17968f
            char r5 = r2.f17988c
            long r9 = r2.f17989d
            java.lang.String r2 = r15.f17964b
            java.lang.Object r6 = r15.f17965c
            java.lang.Object r11 = r15.f17966d
            java.lang.Object r12 = r15.f17967e
            java.lang.String r2 = Re.C1947m0.o(r4, r2, r6, r11, r12)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r11 = "2"
            r6.<init>(r11)
            r6.append(r1)
            r6.append(r5)
            r6.append(r9)
            java.lang.String r1 = ":"
            java.lang.String r1 = J3.B.a(r6, r1, r2)
            int r2 = r1.length()
            r5 = 1024(0x400, float:1.435E-42)
            if (r2 <= r5) goto Lcb
            java.lang.String r15 = r15.f17964b
            java.lang.String r1 = r15.substring(r3, r5)
        Lcb:
            Re.B0 r15 = r0.f18200f
            if (r15 == 0) goto L13b
            Re.x0 r0 = r15.f17184e
            r0.g()
            Re.x0 r2 = r15.f17184e
            android.content.SharedPreferences r2 = r2.q()
            java.lang.String r5 = r15.f17180a
            long r5 = r2.getLong(r5, r7)
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 != 0) goto Le7
            r15.a()
        Le7:
            if (r1 != 0) goto Leb
            java.lang.String r1 = ""
        Leb:
            android.content.SharedPreferences r2 = r0.q()
            java.lang.String r5 = r15.f17181b
            long r9 = r2.getLong(r5, r7)
            int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            java.lang.String r15 = r15.f17182c
            r6 = 1
            if (r2 > 0) goto L10f
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r0.putString(r15, r1)
            r0.putLong(r5, r6)
            r0.apply()
            return
        L10f:
            Re.o4 r2 = r0.e()
            java.security.SecureRandom r2 = r2.v0()
            long r11 = r2.nextLong()
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r11 = r11 & r13
            long r9 = r9 + r6
            long r13 = r13 / r9
            int r2 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r2 >= 0) goto L128
            r3 = r4
        L128:
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            if (r3 == 0) goto L135
            r0.putString(r15, r1)
        L135:
            r0.putLong(r5, r9)
            r0.apply()
        L13b:
            return
    }
}
