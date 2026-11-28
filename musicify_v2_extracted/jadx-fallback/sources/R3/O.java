package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public final class O extends R3.AbstractC1851a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F3.n f16676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final F3.f.a f16677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p509z3.r f16678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f16679k;
    public final V3.i l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f16680m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final R3.M f16681n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p509z3.C7059w f16682o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public F3.C f16683p;

    public O(p509z3.C7059w.j r28, F3.f.a r29, V3.i r30) {
            r27 = this;
            r0 = r27
            r1 = r28
            r0.<init>()
            r2 = r29
            r0.f16677i = r2
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f16679k = r2
            r4 = r30
            r0.l = r4
            r4 = 1
            r0.f16680m = r4
            z3.w$c$a r5 = new z3.w$c$a
            r5.<init>()
            z3.w$e$a r6 = new z3.w$e$a
            r6.<init>()
            java.util.List r12 = java.util.Collections.EMPTY_LIST
            Uf.l0 r7 = Uf.l0.f22820e
            z3.w$f$a r7 = new z3.w$f$a
            r7.<init>()
            z3.w$h r19 = p509z3.C7059w.h.f87090d
            android.net.Uri r8 = android.net.Uri.EMPTY
            android.net.Uri r9 = r1.f87106a
            java.lang.String r17 = r9.toString()
            r17.getClass()
            Uf.l0 r9 = Uf.E.E(r1)
            Uf.E r14 = Uf.E.y(r9)
            android.net.Uri r9 = r6.f87052b
            if (r9 == 0) goto L4b
            java.util.UUID r9 = r6.f87051a
            if (r9 == 0) goto L4a
            goto L4b
        L4a:
            r4 = 0
        L4b:
            F3.m.y(r4)
            r4 = 0
            if (r8 == 0) goto L6f
            r9 = r7
            z3.w$g r7 = new z3.w$g
            java.util.UUID r10 = r6.f87051a
            if (r10 == 0) goto L5f
            z3.w$e r10 = new z3.w$e
            r10.<init>(r6)
        L5d:
            r6 = r9
            goto L61
        L5f:
            r10 = r4
            goto L5d
        L61:
            r9 = 0
            r11 = 0
            r13 = 0
            r15 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            r16 = r7
            goto L72
        L6f:
            r6 = r7
            r16 = r4
        L72:
            z3.w r13 = new z3.w
            z3.w$d r15 = new z3.w$d
            r15.<init>(r5)
            z3.w$f r5 = new z3.w$f
            r5.<init>(r6)
            z3.y r18 = p509z3.y.f87122L
            r14 = r17
            r17 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r0.f16682o = r13
            z3.r$a r5 = new z3.r$a
            r5.<init>()
            java.lang.String r6 = r1.f87107b
            java.lang.String r7 = "text/x-unknown"
            java.lang.Object r6 = Tf.g.a(r6, r7)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = p509z3.A.n(r6)
            r5.f86959n = r6
            java.lang.String r6 = r1.f87108c
            r5.f86950d = r6
            int r6 = r1.f87109d
            r5.f86951e = r6
            int r6 = r1.f87110e
            r5.f86952f = r6
            java.lang.String r6 = r1.f87111f
            r5.f86948b = r6
            java.lang.String r6 = r1.f87112g
            if (r6 == 0) goto Lb3
            r4 = r6
        Lb3:
            r5.f86947a = r4
            z3.r r4 = new z3.r
            r4.<init>(r5)
            r0.f16678j = r4
            java.util.Map r26 = java.util.Collections.EMPTY_MAP
            java.lang.String r4 = "The uri must be set."
            android.net.Uri r15 = r1.f87106a
            F3.m.u(r15, r4)
            F3.n r14 = new F3.n
            r22 = -1
            r24 = 0
            r18 = 0
            r16 = 1
            r17 = 0
            r20 = 0
            r25 = 1
            r14.<init>(r15, r16, r17, r18, r20, r22, r24, r25, r26)
            r0.f16676h = r14
            R3.M r1 = new R3.M
            r4 = 1
            r5 = 0
            r6 = r13
            r1.<init>(r2, r4, r5, r6)
            r0.f16681n = r1
            return
    }

    @Override // R3.InterfaceC1871v
    public final p509z3.C7059w b() {
            r0 = this;
            z3.w r0 = r0.f16682o
            return r0
    }

    @Override // R3.InterfaceC1871v
    public final R3.InterfaceC1870u h(R3.InterfaceC1871v.b r12, V3.b r13, long r14) {
            r11 = this;
            R3.N r0 = new R3.N
            F3.C r3 = r11.f16683p
            R3.z$a r8 = new R3.z$a
            R3.z$a r13 = r11.f16703c
            java.util.concurrent.CopyOnWriteArrayList<R3.z$a$a> r13 = r13.f16844c
            r14 = 0
            r8.<init>(r13, r14, r12)
            V3.i r7 = r11.l
            boolean r9 = r11.f16680m
            F3.n r1 = r11.f16676h
            F3.f$a r2 = r11.f16677i
            z3.r r4 = r11.f16678j
            long r5 = r11.f16679k
            r10 = 0
            r0.<init>(r1, r2, r3, r4, r5, r7, r8, r9, r10)
            return r0
    }

    @Override // R3.InterfaceC1871v
    public final void j(R3.InterfaceC1870u r1) {
            r0 = this;
            R3.N r1 = (R3.N) r1
            r0 = 0
            V3.j r1 = r1.f16666j
            r1.c(r0)
            return
    }

    @Override // R3.InterfaceC1871v
    public final void maybeThrowSourceInfoRefreshError() {
            r0 = this;
            return
    }

    @Override // R3.AbstractC1851a
    public final void r(F3.C r1) {
            r0 = this;
            r0.f16683p = r1
            R3.M r1 = r0.f16681n
            r0.s(r1)
            return
    }

    @Override // R3.AbstractC1851a
    public final void t() {
            r0 = this;
            return
    }
}
