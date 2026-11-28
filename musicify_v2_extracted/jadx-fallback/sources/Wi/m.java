package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Set<Xi.a.EnumC0281a> f25125b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Set<Xi.a.EnumC0281a> f25126c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p065cj.e f25127d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p065cj.e f25128e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p348qj.C6249l f25129a;

    static {
            Xi.a$a r0 = Xi.a.EnumC0281a.CLASS
            java.util.Set r0 = G.b.m(r0)
            Wi.m.f25125b = r0
            Xi.a$a r0 = Xi.a.EnumC0281a.FILE_FACADE
            Xi.a$a r1 = Xi.a.EnumC0281a.MULTIFILE_CLASS_PART
            Xi.a$a[] r0 = new Xi.a.EnumC0281a[]{r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            Wi.m.f25126c = r0
            cj.e r0 = new cj.e
            r1 = 1
            r2 = 2
            int[] r2 = new int[]{r1, r1, r2}
            r3 = 0
            r0.<init>(r2, r3)
            cj.e r0 = new cj.e
            r2 = 11
            int[] r2 = new int[]{r1, r1, r2}
            r0.<init>(r2, r3)
            Wi.m.f25127d = r0
            cj.e r0 = new cj.e
            r2 = 13
            int[] r1 = new int[]{r1, r1, r2}
            r0.<init>(r1, r3)
            Wi.m.f25128e = r0
            return
    }

    public final p388sj.t a(Ei.I r12, Wi.u r13) {
            r11 = this;
            java.lang.String r1 = "Could not read data from "
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "kotlinClass"
            kotlin.jvm.internal.l.g(r13, r0)
            Xi.a r0 = r13.b()
            java.lang.String[] r2 = r0.f26435c
            if (r2 != 0) goto L16
            java.lang.String[] r2 = r0.f26436d
        L16:
            r3 = 0
            if (r2 == 0) goto L24
            Xi.a$a r0 = r0.f26433a
            java.util.Set<Xi.a$a> r4 = Wi.m.f25126c
            boolean r0 = r4.contains(r0)
            if (r0 == 0) goto L24
            goto L25
        L24:
            r2 = r3
        L25:
            if (r2 != 0) goto L28
            goto L71
        L28:
            Xi.a r0 = r13.b()
            java.lang.String[] r0 = r0.f26437e
            if (r0 != 0) goto L31
            goto L71
        L31:
            kotlin.Pair r0 = p065cj.h.h(r2, r0)     // Catch: java.lang.Throwable -> L36 p109ej.j -> L38
            goto L6f
        L36:
            r0 = move-exception
            goto L4f
        L38:
            r0 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L36
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L36
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = r13.getLocation()     // Catch: java.lang.Throwable -> L36
            r4.append(r1)     // Catch: java.lang.Throwable -> L36
            java.lang.String r1 = r4.toString()     // Catch: java.lang.Throwable -> L36
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L36
            throw r2     // Catch: java.lang.Throwable -> L36
        L4f:
            qj.l r1 = r11.c()
            qj.m r1 = r1.f74443c
            r1.getClass()
            Xi.a r1 = r13.b()
            cj.e r1 = r1.f26434b
            qj.l r2 = r11.c()
            qj.m r2 = r2.f74443c
            cj.e r2 = Bf.d.d(r2)
            boolean r1 = r1.b(r2)
            if (r1 != 0) goto Lb8
            r0 = r3
        L6f:
            if (r0 != 0) goto L72
        L71:
            return r3
        L72:
            java.lang.Object r1 = r0.component1()
            r5 = r1
            cj.f r5 = (p065cj.f) r5
            java.lang.Object r0 = r0.component2()
            r4 = r0
            Yi.k r4 = (Yi.k) r4
            Wi.p r7 = new Wi.p
            r11.d(r13)
            r11.e(r13)
            sj.n r0 = r11.b(r13)
            r7.<init>(r13, r4, r5, r0)
            sj.t r2 = new sj.t
            Xi.a r13 = r13.b()
            cj.e r6 = r13.f26434b
            qj.l r8 = r11.c()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r13 = "scope for "
            r11.<init>(r13)
            r11.append(r7)
            java.lang.String r13 = " in "
            r11.append(r13)
            r11.append(r12)
            java.lang.String r9 = r11.toString()
            Wi.l r10 = Wi.l.f25124a
            r3 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r2
        Lb8:
            throw r0
    }

    public final p388sj.n b(Wi.u r1) {
            r0 = this;
            qj.l r0 = r0.c()
            qj.m r0 = r0.f74443c
            r0.getClass()
            Xi.a r0 = r1.b()
            int r0 = r0.f26439g
            r1 = r0 & 16
            if (r1 == 0) goto L1b
            r0 = r0 & 32
            if (r0 == 0) goto L18
            goto L1b
        L18:
            sj.n r0 = p388sj.n.UNSTABLE
            return r0
        L1b:
            sj.n r0 = p388sj.n.STABLE
            return r0
    }

    public final p348qj.C6249l c() {
            r0 = this;
            qj.l r0 = r0.f25129a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "components"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final p348qj.t<p065cj.e> d(Wi.u r8) {
            r7 = this;
            qj.l r0 = r7.c()
            qj.m r0 = r0.f74443c
            r0.getClass()
            Xi.a r0 = r8.b()
            cj.e r0 = r0.f26434b
            qj.l r1 = r7.c()
            qj.m r1 = r1.f74443c
            cj.e r1 = Bf.d.d(r1)
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto L21
            r7 = 0
            return r7
        L21:
            qj.t r0 = new qj.t
            Xi.a r1 = r8.b()
            cj.e r1 = r1.f26434b
            cj.e r2 = p065cj.e.f37353g
            qj.l r3 = r7.c()
            qj.m r3 = r3.f74443c
            cj.e r3 = Bf.d.d(r3)
            qj.l r7 = r7.c()
            qj.m r7 = r7.f74443c
            cj.e r7 = Bf.d.d(r7)
            Xi.a r4 = r8.b()
            cj.e r4 = r4.f26434b
            r7.getClass()
            boolean r4 = r4.f37355f
            if (r4 == 0) goto L4e
            r4 = r2
            goto L50
        L4e:
            cj.e r4 = p065cj.e.f37354h
        L50:
            r4.getClass()
            int r5 = r7.f29132b
            int r6 = r4.f29132b
            if (r6 <= r5) goto L5a
            goto L65
        L5a:
            if (r6 >= r5) goto L5d
            goto L64
        L5d:
            int r5 = r4.f29133c
            int r6 = r7.f29133c
            if (r5 <= r6) goto L64
            goto L65
        L64:
            r4 = r7
        L65:
            java.lang.String r5 = r8.getLocation()
            dj.b r6 = r8.e()
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final boolean e(Wi.u r2) {
            r1 = this;
            qj.l r0 = r1.c()
            qj.m r0 = r0.f74443c
            r0.getClass()
            qj.l r1 = r1.c()
            qj.m r1 = r1.f74443c
            r1.getClass()
            Xi.a r1 = r2.b()
            int r1 = r1.f26439g
            r1 = r1 & 2
            if (r1 == 0) goto L2c
            Xi.a r1 = r2.b()
            cj.e r1 = r1.f26434b
            cj.e r2 = Wi.m.f25127d
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L2c
            r1 = 1
            return r1
        L2c:
            r1 = 0
            return r1
    }

    public final p348qj.C6245h f(Wi.u r6) {
            r5 = this;
            java.lang.String r0 = "Could not read data from "
            Xi.a r1 = r6.b()
            java.lang.String[] r2 = r1.f26435c
            if (r2 != 0) goto Lc
            java.lang.String[] r2 = r1.f26436d
        Lc:
            r3 = 0
            if (r2 == 0) goto L1a
            Xi.a$a r1 = r1.f26433a
            java.util.Set<Xi.a$a> r4 = Wi.m.f25125b
            boolean r1 = r4.contains(r1)
            if (r1 == 0) goto L1a
            goto L1b
        L1a:
            r2 = r3
        L1b:
            if (r2 != 0) goto L1e
            goto L67
        L1e:
            Xi.a r1 = r6.b()
            java.lang.String[] r1 = r1.f26437e
            if (r1 != 0) goto L27
            goto L67
        L27:
            kotlin.Pair r0 = p065cj.h.f(r2, r1)     // Catch: java.lang.Throwable -> L2c p109ej.j -> L2e
            goto L65
        L2c:
            r0 = move-exception
            goto L45
        L2e:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2c
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = r6.getLocation()     // Catch: java.lang.Throwable -> L2c
            r4.append(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L2c
            r2.<init>(r0, r1)     // Catch: java.lang.Throwable -> L2c
            throw r2     // Catch: java.lang.Throwable -> L2c
        L45:
            qj.l r1 = r5.c()
            qj.m r1 = r1.f74443c
            r1.getClass()
            Xi.a r1 = r6.b()
            cj.e r1 = r1.f26434b
            qj.l r2 = r5.c()
            qj.m r2 = r2.f74443c
            cj.e r2 = Bf.d.d(r2)
            boolean r1 = r1.b(r2)
            if (r1 != 0) goto L8f
            r0 = r3
        L65:
            if (r0 != 0) goto L68
        L67:
            return r3
        L68:
            java.lang.Object r1 = r0.component1()
            cj.f r1 = (p065cj.f) r1
            java.lang.Object r0 = r0.component2()
            Yi.b r0 = (Yi.b) r0
            Wi.w r2 = new Wi.w
            r5.d(r6)
            r5.e(r6)
            sj.n r5 = r5.b(r6)
            r2.<init>(r6, r5)
            qj.h r5 = new qj.h
            Xi.a r6 = r6.b()
            cj.e r6 = r6.f26434b
            r5.<init>(r1, r0, r6, r2)
            return r5
        L8f:
            throw r0
    }
}
