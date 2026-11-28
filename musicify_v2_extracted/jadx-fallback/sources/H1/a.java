package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Re.Q, p286nh.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5972a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f5972a = r1
            r0.<init>()
            return
    }

    public static void g(float r6, float[] r7) {
            r0 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r1 = 0
            r2 = 1
            r3 = 1073741824(0x40000000, float:2.0)
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            if (r0 > 0) goto L14
            float r6 = r6 * r3
            float r4 = r4 - r6
            r7[r5] = r4
            r7[r2] = r1
            return
        L14:
            r7[r5] = r1
            float r6 = r6 * r3
            float r6 = r6 - r4
            r7[r2] = r6
            return
    }

    public static final boolean h(java.io.File r2) {
            boolean r0 = r2.isDirectory()
            if (r0 == 0) goto L25
            java.io.File[] r0 = r2.listFiles()
            if (r0 == 0) goto L25
            kotlin.jvm.internal.b r0 = D1.c.s(r0)
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            java.io.File r1 = (java.io.File) r1
            kotlin.jvm.internal.l.d(r1)
            boolean r1 = h(r1)
            if (r1 != 0) goto L10
        L25:
            boolean r2 = r2.delete()
            return r2
    }

    public static final void i(p507z1.C7030s r10, V0.InterfaceC2557x r11, V0.AbstractC2555v r12, float r13, V0.e0 r14, K1.i r15, X0.f r16) {
            java.util.ArrayList r10 = r10.f86404h
            int r0 = r10.size()
            r1 = 0
        L7:
            if (r1 >= r0) goto L28
            java.lang.Object r2 = r10.get(r1)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r3 = r2.f86410a
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r9 = r16
            r3.l(r4, r5, r6, r7, r8, r9)
            z1.b r2 = r2.f86410a
            float r2 = r2.d()
            r3 = 0
            r11.a(r3, r2)
            int r1 = r1 + 1
            goto L7
        L28:
            return
    }

    public static final void j(java.lang.String r1, p295o5.a r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "sql"
            kotlin.jvm.internal.l.g(r1, r0)
            o5.c r1 = r2.J0(r1)
            r1.H0()     // Catch: java.lang.Throwable -> L15
            r1.close()
            return
        L15:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r0 = move-exception
            N5.b0.b(r1, r2)
            throw r0
    }

    public static final long k(R0.d r6) {
            android.view.DragEvent r6 = r6.f16291a
            float r0 = r6.getX()
            float r6 = r6.getY()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r2 = (long) r6
            r6 = 32
            long r0 = r0 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            return r0
    }

    public static final java.lang.Object l(Uj.u r2, boolean r3, Uj.u r4, p308oi.p r5) {
            r0 = 0
            if (r5 != 0) goto Lc
            java.lang.Object r4 = com.apple.android.music.library3.W.e(r5, r4, r2)     // Catch: java.lang.Throwable -> L8 Nj.U -> La
            goto L1b
        L8:
            r4 = move-exception
            goto L15
        La:
            r3 = move-exception
            goto L55
        Lc:
            r1 = 2
            kotlin.jvm.internal.J.d(r1, r5)     // Catch: java.lang.Throwable -> L8 Nj.U -> La
            java.lang.Object r4 = r5.invoke(r4, r2)     // Catch: java.lang.Throwable -> L8 Nj.U -> La
            goto L1b
        L15:
            Nj.u r5 = new Nj.u
            r5.<init>(r4, r0)
            r4 = r5
        L1b:
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r5) goto L20
            goto L28
        L20:
            java.lang.Object r0 = r2.n0(r4)
            Uj.y r1 = Nj.y0.f13680b
            if (r0 != r1) goto L29
        L28:
            return r5
        L29:
            r2.C0()
            boolean r5 = r0 instanceof Nj.C1726u
            if (r5 == 0) goto L50
            if (r3 != 0) goto L4b
            r3 = r0
            Nj.u r3 = (Nj.C1726u) r3
            java.lang.Throwable r3 = r3.f13662a
            boolean r5 = r3 instanceof Nj.Q0
            if (r5 == 0) goto L4b
            Nj.Q0 r3 = (Nj.Q0) r3
            Nj.R0 r3 = r3.f13581a
            if (r3 != r2) goto L4b
            boolean r2 = r4 instanceof Nj.C1726u
            if (r2 != 0) goto L46
            goto L54
        L46:
            Nj.u r4 = (Nj.C1726u) r4
            java.lang.Throwable r2 = r4.f13662a
            throw r2
        L4b:
            Nj.u r0 = (Nj.C1726u) r0
            java.lang.Throwable r2 = r0.f13662a
            throw r2
        L50:
            java.lang.Object r4 = Nj.y0.a(r0)
        L54:
            return r4
        L55:
            Nj.u r4 = new Nj.u
            java.lang.Throwable r3 = r3.f13588a
            r4.<init>(r3, r0)
            r2.m0(r4)
            throw r3
    }

    public static final void m(R8.a r7, java.lang.String r8) {
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r7, r0)
            R8.b r1 = new R8.b
            r4 = 0
            r5 = 0
            r6 = 12
            r2 = r7
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            throw r1
    }

    public static void n(int r6) {
            if (r6 != 0) goto L3
            return
        L3:
            R8.b r0 = new R8.b
            R8.a r1 = R8.a.Failed
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r4 = 0
            r5 = 8
            r2 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
    }

    public static final void o(int r3, java.lang.String r4) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error code: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.append(r3)
            if (r4 == 0) goto L21
            java.lang.String r3 = ", message: "
            java.lang.String r3 = r3.concat(r4)
            r0.append(r3)
        L21:
            java.lang.String r3 = r0.toString()
            android.database.SQLException r4 = new android.database.SQLException
            r4.<init>(r3)
            throw r4
    }

    public static final void p() {
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f5972a
            switch(r2) {
                case 4: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.s5 r2 = com.google.android.gms.internal.measurement.C4690s5.f53879b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.r5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4683r5) r2
            double r0 = r2.a()
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
        L16:
            com.google.android.gms.internal.measurement.t5 r2 = com.google.android.gms.internal.measurement.C4697t5.f53887b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.w5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4718w5) r2
            boolean r2 = r2.n()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // p286nh.a
    public p286nh.a b(boolean r1) {
            r0 = this;
            return r0
    }

    @Override // p286nh.a
    public p286nh.a c() {
            r0 = this;
            return r0
    }

    @Override // p286nh.a
    public p286nh.a d(android.graphics.drawable.Drawable r1) {
            r0 = this;
            return r0
    }

    @Override // p286nh.a
    public void destroy() {
            r0 = this;
            return
    }

    @Override // p286nh.a
    public void e() {
            r0 = this;
            return
    }

    @Override // p286nh.a
    public boolean f(android.graphics.Canvas r1) {
            r0 = this;
            r0 = 1
            return r0
    }
}
