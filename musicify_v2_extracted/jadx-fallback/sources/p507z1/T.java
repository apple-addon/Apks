package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D1.f.a f86323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.c f86324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O1.n f86325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p038be.C f86326d;

    public T(D1.f.a r1, O1.c r2, O1.n r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f86323a = r1
            r0.f86324b = r2
            r0.f86325c = r3
            if (r4 <= 0) goto L11
            be.C r1 = new be.C
            r1.<init>(r4)
            goto L12
        L11:
            r1 = 0
        L12:
            r0.f86326d = r1
            return
    }

    public static p507z1.Q a(p507z1.T r12, java.lang.String r13, p507z1.X r14, int r15, long r16, int r18) {
            r1 = r18 & 4
            r2 = 1
            if (r1 == 0) goto L7
            r3 = r2
            goto L9
        L7:
            r1 = 2
            r3 = r1
        L9:
            r1 = r18 & 8
            r4 = 0
            if (r1 == 0) goto Lf
            goto L10
        Lf:
            r2 = r4
        L10:
            r1 = r18 & 16
            if (r1 == 0) goto L19
            r1 = 2147483647(0x7fffffff, float:NaN)
            r5 = r1
            goto L1a
        L19:
            r5 = r15
        L1a:
            r1 = r18 & 32
            if (r1 == 0) goto L25
            r1 = 15
            long r6 = O1.b.b(r4, r4, r1)
            goto L27
        L25:
            r6 = r16
        L27:
            O1.n r8 = r12.f86325c
            O1.c r9 = r12.f86324b
            D1.f$a r10 = r12.f86323a
            r12.getClass()
            z1.c r1 = new z1.c
            r1.<init>(r13)
            r11 = 32
            r0 = r12
            r4 = r2
            r2 = r14
            z1.Q r0 = b(r0, r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            return r0
    }

    public static p507z1.Q b(p507z1.T r16, p507z1.C7015c r17, p507z1.X r18, int r19, boolean r20, int r21, long r22, O1.n r24, O1.c r25, D1.f.a r26, int r27) {
            r12 = 4
            r0 = r27 & 4
            r13 = 1
            if (r0 == 0) goto L8
            r6 = r13
            goto La
        L8:
            r6 = r19
        La:
            bi.x r3 = p042bi.x.f36258a
            r16.getClass()
            z1.P r0 = new z1.P
            r1 = r17
            r2 = r18
            r5 = r20
            r4 = r21
            r10 = r22
            r8 = r24
            r7 = r25
            r9 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r7 = r0
            r0 = 0
            r1 = r16
            be.C r8 = r1.f86326d
            if (r8 == 0) goto L5b
            z1.k r1 = new z1.k
            r1.<init>(r7)
            java.lang.Object r2 = r8.f35900a
            F.w r2 = (F.C1114w) r2
            if (r2 == 0) goto L3e
            java.lang.Object r1 = r2.c(r1)
            z1.Q r1 = (p507z1.Q) r1
            goto L4c
        L3e:
            java.lang.Object r2 = r8.f35901b
            z1.k r2 = (p507z1.C7023k) r2
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L5b
            java.lang.Object r1 = r8.f35902c
            z1.Q r1 = (p507z1.Q) r1
        L4c:
            if (r1 != 0) goto L4f
            goto L5b
        L4f:
            z1.s r2 = r1.f86314b
            z1.t r2 = r2.f86397a
            boolean r2 = r2.a()
            if (r2 == 0) goto L5a
            goto L5b
        L5a:
            r0 = r1
        L5b:
            r9 = 32
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r0 == 0) goto L87
            z1.s r0 = r0.f86314b
            float r1 = r0.f86400d
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            float r2 = r0.f86401e
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            long r3 = (long) r1
            long r3 = r3 << r9
            long r1 = (long) r2
            long r1 = r1 & r14
            long r1 = r1 | r3
            long r1 = O1.b.d(r10, r1)
            z1.Q r3 = new z1.Q
            r3.<init>(r7, r0, r1)
            return r3
        L87:
            r2 = r18
            r0 = r24
            z1.X r2 = p507z1.Y.a(r2, r0)
            z1.t r0 = new z1.t
            r1 = r17
            r4 = r25
            r5 = r26
            r0.<init>(r1, r2, r3, r4, r5)
            int r1 = O1.a.j(r10)
            r2 = 5
            r3 = 2
            if (r20 != 0) goto Laa
            if (r6 != r3) goto La5
            goto Laa
        La5:
            if (r6 != r12) goto La8
            goto Laa
        La8:
            if (r6 != r2) goto Lb5
        Laa:
            boolean r4 = O1.a.d(r10)
            if (r4 == 0) goto Lb5
            int r4 = O1.a.h(r10)
            goto Lb8
        Lb5:
            r4 = 2147483647(0x7fffffff, float:NaN)
        Lb8:
            if (r20 != 0) goto Lc3
            if (r6 != r3) goto Lbd
            goto Lc5
        Lbd:
            if (r6 != r12) goto Lc0
            goto Lc5
        Lc0:
            if (r6 != r2) goto Lc3
            goto Lc5
        Lc3:
            r13 = r21
        Lc5:
            if (r1 != r4) goto Lc8
            goto Ld7
        Lc8:
            float r2 = r0.b()
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            int r4 = p425ui.j.h(r2, r1, r4)
        Ld7:
            z1.s r1 = new z1.s
            int r2 = O1.a.g(r10)
            r3 = 0
            long r2 = O1.a.C0145a.b(r3, r4, r3, r2)
            r17 = r0
            r16 = r1
            r18 = r2
            r21 = r6
            r20 = r13
            r16.<init>(r17, r18, r20, r21)
            r0 = r16
            z1.Q r1 = new z1.Q
            float r2 = r0.f86400d
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            float r3 = r0.f86401e
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            float r3 = (float) r3
            int r3 = (int) r3
            long r4 = (long) r2
            long r4 = r4 << r9
            long r2 = (long) r3
            long r2 = r2 & r14
            long r2 = r2 | r4
            long r2 = O1.b.d(r10, r2)
            r1.<init>(r7, r0, r2)
            if (r8 == 0) goto L12b
            java.lang.Object r0 = r8.f35900a
            F.w r0 = (F.C1114w) r0
            if (r0 == 0) goto L122
            z1.k r2 = new z1.k
            r2.<init>(r7)
            r0.d(r2, r1)
            return r1
        L122:
            z1.k r0 = new z1.k
            r0.<init>(r7)
            r8.f35901b = r0
            r8.f35902c = r1
        L12b:
            return r1
    }
}
