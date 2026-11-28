package p507z1;

/* JADX INFO: renamed from: z1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7031t implements p507z1.InterfaceC7034w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f86405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<p507z1.A>> f86406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f86407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Object f86408d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList f86409e;

    public C7031t(p507z1.C7015c r38, p507z1.X r39, java.util.List<p507z1.C7015c.d<p507z1.A>> r40, O1.c r41, D1.f.a r42) {
            r37 = this;
            r0 = r37
            r1 = r38
            r2 = r39
            r0.<init>()
            r0.f86405a = r1
            r3 = r40
            r0.f86406b = r3
            ai.m r3 = p020ai.m.NONE
            O4.z r4 = new O4.z
            r5 = 9
            r4.<init>(r0, r5)
            ai.k r4 = p020ai.l.a(r3, r4)
            r0.f86407c = r4
            O4.A r4 = new O4.A
            r4.<init>(r0, r5)
            ai.k r3 = p020ai.l.a(r3, r4)
            r0.f86408d = r3
            z1.c r3 = p507z1.C7017e.f86361a
            java.util.ArrayList r3 = r1.f86349d
            bi.x r4 = p042bi.x.f36258a
            if (r3 == 0) goto L3b
            z1.d r5 = new z1.d
            r5.<init>()
            java.util.List r3 = p042bi.v.E0(r3, r5)
            goto L3c
        L3b:
            r3 = r4
        L3c:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            bi.l r6 = new bi.l
            r6.<init>()
            r7 = r3
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
            r8 = 0
            r9 = r8
            r10 = r9
        L50:
            z1.y r11 = r2.f86332b
            if (r9 >= r7) goto L122
            java.lang.Object r12 = r3.get(r9)
            z1.c$d r12 = (p507z1.C7015c.d) r12
            T r13 = r12.f86357a
            z1.y r13 = (p507z1.C7036y) r13
            z1.y r13 = r11.a(r13)
            r14 = 14
            z1.c$d r12 = p507z1.C7015c.d.a(r12, r13, r8, r8, r14)
        L68:
            int r13 = r12.f86358b
            if (r10 >= r13) goto La7
            boolean r14 = r6.isEmpty()
            if (r14 != 0) goto La7
            java.lang.Object r14 = r6.last()
            z1.c$d r14 = (p507z1.C7015c.d) r14
            int r15 = r14.f86359c
            T r8 = r14.f86357a
            if (r13 >= r15) goto L89
            z1.c$d r14 = new z1.c$d
            r14.<init>(r10, r13, r8)
            r5.add(r14)
            r10 = r13
        L87:
            r8 = 0
            goto L68
        L89:
            z1.c$d r13 = new z1.c$d
            r13.<init>(r10, r15, r8)
            r5.add(r13)
        L91:
            boolean r8 = r6.isEmpty()
            int r10 = r14.f86359c
            if (r8 != 0) goto L87
            java.lang.Object r8 = r6.last()
            z1.c$d r8 = (p507z1.C7015c.d) r8
            int r8 = r8.f86359c
            if (r10 != r8) goto L87
            r6.removeLast()
            goto L91
        La7:
            if (r10 >= r13) goto Lb2
            z1.c$d r8 = new z1.c$d
            r8.<init>(r10, r13, r11)
            r5.add(r8)
            r10 = r13
        Lb2:
            java.lang.Object r8 = r6.u()
            z1.c$d r8 = (p507z1.C7015c.d) r8
            T r11 = r12.f86357a
            int r12 = r12.f86359c
            if (r8 == 0) goto L111
            int r14 = r8.f86359c
            T r15 = r8.f86357a
            int r8 = r8.f86358b
            if (r8 != r13) goto Lde
            if (r14 != r12) goto Lde
            r6.removeLast()
            z1.c$d r8 = new z1.c$d
            z1.y r15 = (p507z1.C7036y) r15
            z1.y r11 = (p507z1.C7036y) r11
            z1.y r11 = r15.a(r11)
            r8.<init>(r13, r12, r11)
            r6.addLast(r8)
            r16 = r3
            goto L11b
        Lde:
            if (r8 != r14) goto Lf6
            r16 = r3
            z1.c$d r3 = new z1.c$d
            r3.<init>(r8, r14, r15)
            r5.add(r3)
            r6.removeLast()
            z1.c$d r3 = new z1.c$d
            r3.<init>(r13, r12, r11)
            r6.addLast(r3)
            goto L11b
        Lf6:
            r16 = r3
            if (r14 < r12) goto L10b
            z1.c$d r3 = new z1.c$d
            z1.y r15 = (p507z1.C7036y) r15
            z1.y r11 = (p507z1.C7036y) r11
            z1.y r8 = r15.a(r11)
            r3.<init>(r13, r12, r8)
            r6.addLast(r3)
            goto L11b
        L10b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L111:
            r16 = r3
            z1.c$d r3 = new z1.c$d
            r3.<init>(r13, r12, r11)
            r6.addLast(r3)
        L11b:
            int r9 = r9 + 1
            r3 = r16
            r8 = 0
            goto L50
        L122:
            java.lang.String r3 = r1.f86347b
            int r7 = r3.length()
            if (r10 > r7) goto L158
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L158
            java.lang.Object r3 = r6.last()
            z1.c$d r3 = (p507z1.C7015c.d) r3
            z1.c$d r7 = new z1.c$d
            T r8 = r3.f86357a
            int r3 = r3.f86359c
            r7.<init>(r10, r3, r8)
            r5.add(r7)
        L142:
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L156
            java.lang.Object r7 = r6.last()
            z1.c$d r7 = (p507z1.C7015c.d) r7
            int r7 = r7.f86359c
            if (r3 != r7) goto L156
            r6.removeLast()
            goto L142
        L156:
            r10 = r3
            goto L122
        L158:
            int r6 = r3.length()
            if (r10 >= r6) goto L16a
            z1.c$d r6 = new z1.c$d
            int r7 = r3.length()
            r6.<init>(r10, r7, r11)
            r5.add(r6)
        L16a:
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L17a
            z1.c$d r6 = new z1.c$d
            r7 = 0
            r6.<init>(r7, r7, r11)
            r5.add(r6)
            goto L17b
        L17a:
            r7 = 0
        L17b:
            java.util.ArrayList r6 = new java.util.ArrayList
            int r8 = r5.size()
            r6.<init>(r8)
            int r8 = r5.size()
            r9 = r7
        L189:
            if (r9 >= r8) goto L285
            java.lang.Object r10 = r5.get(r9)
            z1.c$d r10 = (p507z1.C7015c.d) r10
            int r12 = r10.f86358b
            z1.c r13 = new z1.c
            int r14 = r10.f86359c
            if (r12 == r14) goto L1a3
            java.lang.String r15 = r3.substring(r12, r14)
            java.lang.String r7 = "substring(...)"
            kotlin.jvm.internal.l.f(r15, r7)
            goto L1a5
        L1a3:
            java.lang.String r15 = ""
        L1a5:
            I.J0 r7 = new I.J0
            r23 = r3
            r3 = 11
            r7.<init>(r3)
            java.util.List r3 = p507z1.C7017e.a(r1, r12, r14, r7)
            if (r3 != 0) goto L1b5
            r3 = r4
        L1b5:
            r13.<init>(r15, r3)
            T r3 = r10.f86357a
            z1.y r3 = (p507z1.C7036y) r3
            int r7 = r3.f86421b
            if (r7 != 0) goto L1f0
            int r7 = r11.f86421b
            z1.y r24 = new z1.y
            int r12 = r3.f86427h
            K1.n r1 = r3.f86428i
            r34 = r1
            int r1 = r3.f86420a
            r35 = r4
            r36 = r5
            long r4 = r3.f86422c
            r25 = r1
            K1.m r1 = r3.f86423d
            r29 = r1
            z1.B r1 = r3.f86424e
            r30 = r1
            K1.f r1 = r3.f86425f
            int r3 = r3.f86426g
            r31 = r1
            r32 = r3
            r27 = r4
            r26 = r7
            r33 = r12
            r24.<init>(r25, r26, r27, r29, r30, r31, r32, r33, r34)
            r3 = r24
            goto L1f4
        L1f0:
            r35 = r4
            r36 = r5
        L1f4:
            z1.v r1 = new z1.v
            z1.X r4 = new z1.X
            z1.y r3 = r11.a(r3)
            z1.L r5 = r2.f86331a
            r4.<init>(r5, r3)
            java.util.List<z1.c$d<? extends z1.c$a>> r3 = r13.f86346a
            if (r3 != 0) goto L208
            r19 = r35
            goto L20a
        L208:
            r19 = r3
        L20a:
            java.util.List<z1.c$d<z1.A>> r3 = r0.f86406b
            java.util.ArrayList r5 = new java.util.ArrayList
            int r7 = r3.size()
            r5.<init>(r7)
            r7 = r3
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
            r12 = 0
        L21d:
            int r13 = r10.f86358b
            if (r12 >= r7) goto L25f
            java.lang.Object r16 = r3.get(r12)
            r2 = r16
            z1.c$d r2 = (p507z1.C7015c.d) r2
            r16 = r3
            int r3 = r2.f86358b
            r18 = r4
            int r4 = r2.f86359c
            boolean r3 = p507z1.C7017e.b(r13, r14, r3, r4)
            if (r3 == 0) goto L256
            int r3 = r2.f86358b
            if (r13 > r3) goto L240
            if (r4 > r14) goto L240
        L23d:
            r17 = r3
            goto L246
        L240:
            java.lang.String r17 = "placeholder can not overlap with paragraph."
            F1.a.a(r17)
            goto L23d
        L246:
            z1.c$d r3 = new z1.c$d
            r20 = r4
            int r4 = r17 - r13
            int r13 = r20 - r13
            T r2 = r2.f86357a
            r3.<init>(r4, r13, r2)
            r5.add(r3)
        L256:
            int r12 = r12 + 1
            r2 = r39
            r3 = r16
            r4 = r18
            goto L21d
        L25f:
            r18 = r4
            H1.d r16 = new H1.d
            r22 = r41
            r21 = r42
            r20 = r5
            r17 = r15
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            r1.<init>(r2, r13, r14)
            r6.add(r1)
            int r9 = r9 + 1
            r1 = r38
            r2 = r39
            r3 = r23
            r4 = r35
            r5 = r36
            r7 = 0
            goto L189
        L285:
            r0.f86409e = r6
            return
    }

    @Override // p507z1.InterfaceC7034w
    public final boolean a() {
            r4 = this;
            java.util.ArrayList r4 = r4.f86409e
            int r0 = r4.size()
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L1d
            java.lang.Object r3 = r4.get(r2)
            z1.v r3 = (p507z1.C7033v) r3
            H1.d r3 = r3.f86417a
            boolean r3 = r3.a()
            if (r3 == 0) goto L1a
            r4 = 1
            return r4
        L1a:
            int r2 = r2 + 1
            goto L8
        L1d:
            return r1
    }

    @Override // p507z1.InterfaceC7034w
    public final float b() {
            r0 = this;
            java.lang.Object r0 = r0.f86408d
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    @Override // p507z1.InterfaceC7034w
    public final float c() {
            r0 = this;
            java.lang.Object r0 = r0.f86407c
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }
}
