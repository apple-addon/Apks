package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p348qj.C6251n f74386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p348qj.C6243f f74387b;

    public E(p348qj.C6251n r3) {
            r2 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f74386a = r3
            qj.f r0 = new qj.f
            qj.l r3 = r3.f74461a
            Ei.D r1 = r3.f74442b
            Ei.H r3 = r3.l
            r0.<init>(r1, r3)
            r2.f74387b = r0
            return
    }

    public final p348qj.H a(Ei.InterfaceC1078k r4) {
            r3 = this;
            boolean r0 = r4 instanceof Ei.I
            if (r0 == 0) goto L18
            qj.H$b r0 = new qj.H$b
            Ei.I r4 = (Ei.I) r4
            dj.c r4 = r4.c()
            qj.n r3 = r3.f74386a
            aj.c r1 = r3.f74462b
            aj.g r2 = r3.f74464d
            Wi.p r3 = r3.f74467g
            r0.<init>(r4, r1, r2, r3)
            return r0
        L18:
            boolean r3 = r4 instanceof p388sj.j
            if (r3 == 0) goto L21
            sj.j r4 = (p388sj.j) r4
            qj.H$a r3 = r4.f75731Y
            return r3
        L21:
            r3 = 0
            return r3
    }

    public final Fi.g b(ej.h.d r3, int r4, p348qj.EnumC6240c r5) {
            r2 = this;
            aj.b$a r0 = p021aj.b.f29152c
            java.lang.Boolean r4 = r0.c(r4)
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto Lf
            Fi.g$a$a r2 = Fi.g.a.f4448a
            return r2
        Lf:
            sj.y r4 = new sj.y
            qj.n r0 = r2.f74386a
            qj.l r0 = r0.f74461a
            tj.c r0 = r0.f74441a
            qj.y r1 = new qj.y
            r1.<init>(r2, r3, r5)
            r4.<init>(r0, r1)
            return r4
    }

    public final Fi.g c(Yi.m r4, boolean r5) {
            r3 = this;
            aj.b$a r0 = p021aj.b.f29152c
            int r1 = r4.f27235d
            java.lang.Boolean r0 = r0.c(r1)
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L11
            Fi.g$a$a r3 = Fi.g.a.f4448a
            return r3
        L11:
            sj.y r0 = new sj.y
            qj.n r1 = r3.f74386a
            qj.l r1 = r1.f74461a
            tj.c r1 = r1.f74441a
            qj.z r2 = new qj.z
            r2.<init>(r3, r5, r4)
            r0.<init>(r1, r2)
            return r0
    }

    public final p388sj.c d(Yi.c r15, boolean r16) {
            r14 = this;
            qj.n r12 = r14.f74386a
            Ei.k r1 = r12.f74463c
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r1, r2)
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            sj.c r2 = new sj.c
            int r3 = r15.f27099d
            qj.c r13 = p348qj.EnumC6240c.FUNCTION
            Fi.g r3 = r14.b(r15, r3, r13)
            Ei.b$a r5 = Ei.InterfaceC1069b.a.DECLARATION
            aj.g r8 = r12.f74464d
            r0 = r2
            r2 = 0
            r11 = 0
            aj.c r7 = r12.f74462b
            aj.h r9 = r12.f74465e
            Wi.p r10 = r12.f74467g
            r6 = r15
            r4 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            bi.x r2 = p042bi.x.f36258a
            qj.n r2 = p348qj.C6251n.b(r12, r0, r2)
            java.util.List<Yi.t> r3 = r15.f27100e
            java.lang.String r4 = "getValueParameterList(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            qj.E r2 = r2.f74469i
            java.util.List r2 = r2.g(r3, r15, r13)
            aj.b$b r3 = p021aj.b.f29153d
            int r4 = r15.f27099d
            java.lang.Object r3 = r3.c(r4)
            Yi.w r3 = (Yi.w) r3
            Ei.p r3 = p348qj.J.a(r3)
            r0.Y0(r2, r3)
            uj.H r2 = r1.m()
            r0.V0(r2)
            boolean r1 = r1.h0()
            r0.f6339T = r1
            aj.b$a r1 = p021aj.b.f29163o
            int r2 = r15.f27099d
            java.lang.Boolean r1 = r1.c(r2)
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ 1
            r0.f6344Y = r1
            return r0
    }

    public final p388sj.v e(Yi.h r28) {
            r27 = this;
            r0 = r27
            r6 = r28
            java.lang.String r1 = "proto"
            kotlin.jvm.internal.l.g(r6, r1)
            int r1 = r6.f27170c
            r12 = 1
            r1 = r1 & r12
            if (r1 != r12) goto L13
            int r1 = r6.f27171d
        L11:
            r13 = r1
            goto L1d
        L13:
            int r1 = r6.f27172e
            r2 = r1 & 63
            int r1 = r1 >> 8
            int r1 = r1 << 6
            int r1 = r1 + r2
            goto L11
        L1d:
            qj.c r1 = p348qj.EnumC6240c.FUNCTION
            Fi.g r3 = r0.b(r6, r13, r1)
            int r2 = r6.f27170c
            r4 = r2 & 32
            Fi.g$a$a r14 = Fi.g.a.f4448a
            r5 = 32
            qj.n r15 = r0.f74386a
            if (r4 != r5) goto L30
            goto L35
        L30:
            r4 = 64
            r2 = r2 & r4
            if (r2 != r4) goto L44
        L35:
            sj.a r2 = new sj.a
            qj.l r4 = r15.f74461a
            tj.c r4 = r4.f74441a
            qj.A r5 = new qj.A
            r5.<init>(r0, r6, r1)
            r2.<init>(r4, r5)
            goto L45
        L44:
            r2 = r14
        L45:
            Ei.k r0 = r15.f74463c
            dj.c r0 = p232kj.d.g(r0)
            int r1 = r6.f27173f
            aj.c r4 = r15.f74462b
            dj.f r1 = p348qj.F.b(r4, r1)
            dj.c r0 = r0.a(r1)
            dj.c r1 = p348qj.K.f74407a
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
            aj.h r0 = p021aj.h.f29181b
        L61:
            r9 = r0
            goto L66
        L63:
            aj.h r0 = r15.f74465e
            goto L61
        L66:
            sj.v r0 = new sj.v
            int r1 = r6.f27173f
            dj.f r4 = p348qj.F.b(r4, r1)
            aj.b$b r1 = p021aj.b.f29164p
            java.lang.Object r1 = r1.c(r13)
            Yi.i r1 = (Yi.i) r1
            Ei.b$a r5 = p348qj.J.b(r1)
            aj.g r8 = r15.f74464d
            r1 = r2
            r2 = 0
            r11 = 0
            r7 = r1
            Ei.k r1 = r15.f74463c
            r10 = r7
            aj.c r7 = r15.f74462b
            r16 = r10
            Wi.p r10 = r15.f74467g
            r26 = r12
            r12 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            java.util.List<Yi.r> r1 = r6.f27176j
            java.lang.String r2 = "getTypeParameterList(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            qj.n r1 = p348qj.C6251n.b(r15, r0, r1)
            Yi.p r2 = p021aj.f.b(r6, r8)
            r3 = 0
            qj.N r4 = r1.f74468h
            if (r2 == 0) goto Lb1
            uj.z r2 = r4.g(r2)
            if (r2 == 0) goto Lb1
            Hi.W r2 = p151gj.g.h(r0, r2, r12)
            r17 = r2
            goto Lb3
        Lb1:
            r17 = r3
        Lb3:
            Ei.k r2 = r15.f74463c
            boolean r5 = r2 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto Lbc
            Ei.e r2 = (Ei.InterfaceC1072e) r2
            goto Lbd
        Lbc:
            r2 = r3
        Lbd:
            if (r2 == 0) goto Lc6
            Ei.X r2 = r2.H0()
            r18 = r2
            goto Lc8
        Lc6:
            r18 = r3
        Lc8:
            java.util.List<Yi.p> r2 = r6.f27178x
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto Ld4
            goto Ld5
        Ld4:
            r2 = r3
        Ld5:
            if (r2 != 0) goto L10b
            java.util.List<java.lang.Integer> r2 = r6.f27179y
            java.lang.String r5 = "getContextReceiverTypeIdList(...)"
            kotlin.jvm.internal.l.f(r2, r5)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r5 = new java.util.ArrayList
            r7 = 10
            int r7 = p042bi.p.A(r2, r7)
            r5.<init>(r7)
            java.util.Iterator r2 = r2.iterator()
        Lef:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L10a
            java.lang.Object r7 = r2.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            kotlin.jvm.internal.l.d(r7)
            int r7 = r7.intValue()
            Yi.p r7 = r8.a(r7)
            r5.add(r7)
            goto Lef
        L10a:
            r2 = r5
        L10b:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r2.iterator()
            r7 = 0
        L117:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto L13a
            java.lang.Object r9 = r2.next()
            int r10 = r7 + 1
            if (r7 < 0) goto L136
            Yi.p r9 = (Yi.p) r9
            uj.z r9 = r4.g(r9)
            Hi.W r7 = p151gj.g.b(r0, r9, r3, r14, r7)
            if (r7 == 0) goto L134
            r5.add(r7)
        L134:
            r7 = r10
            goto L117
        L136:
            p042bi.o.z()
            throw r3
        L13a:
            java.util.List r20 = r4.b()
            java.util.List<Yi.t> r2 = r6.f27163L
            java.lang.String r3 = "getValueParameterList(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            qj.c r3 = p348qj.EnumC6240c.FUNCTION
            qj.E r1 = r1.f74469i
            java.util.List r21 = r1.g(r2, r6, r3)
            Yi.p r1 = p021aj.f.c(r6, r8)
            uj.z r22 = r4.g(r1)
            aj.b$b r1 = p021aj.b.f29154e
            java.lang.Object r1 = r1.c(r13)
            Yi.j r1 = (Yi.j) r1
            Ei.B r23 = p348qj.I.a(r1)
            aj.b$b r1 = p021aj.b.f29153d
            java.lang.Object r1 = r1.c(r13)
            Yi.w r1 = (Yi.w) r1
            Ei.p r24 = p348qj.J.a(r1)
            bi.y r25 = p042bi.y.f36259a
            r16 = r0
            r19 = r5
            r16.a1(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r0 = r16
            aj.b$a r1 = p021aj.b.f29165q
            java.lang.Boolean r1 = r1.c(r13)
            boolean r1 = r1.booleanValue()
            r0.f6359y = r1
            aj.b$a r1 = p021aj.b.f29166r
            java.lang.Boolean r1 = r1.c(r13)
            boolean r1 = r1.booleanValue()
            r0.f6335H = r1
            aj.b$a r1 = p021aj.b.f29169u
            java.lang.Boolean r1 = r1.c(r13)
            boolean r1 = r1.booleanValue()
            r0.f6336L = r1
            aj.b$a r1 = p021aj.b.f29167s
            java.lang.Boolean r1 = r1.c(r13)
            boolean r1 = r1.booleanValue()
            r0.f6337M = r1
            aj.b$a r1 = p021aj.b.f29168t
            java.lang.Boolean r1 = r1.c(r13)
            boolean r1 = r1.booleanValue()
            r0.f6338Q = r1
            aj.b$a r1 = p021aj.b.f29170v
            java.lang.Boolean r1 = r1.c(r13)
            boolean r1 = r1.booleanValue()
            r0.f6343X = r1
            aj.b$a r1 = p021aj.b.w
            java.lang.Boolean r1 = r1.c(r13)
            boolean r1 = r1.booleanValue()
            r0.f6339T = r1
            aj.b$a r1 = p021aj.b.f29171x
            java.lang.Boolean r1 = r1.c(r13)
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ 1
            r0.f6344Y = r1
            qj.l r1 = r15.f74461a
            qj.k$a r1 = r1.f74452m
            r1.getClass()
            return r0
    }

    public final p388sj.u f(Yi.m r27) {
            r26 = this;
            r0 = r26
            r15 = r27
            java.lang.String r1 = "proto"
            kotlin.jvm.internal.l.g(r15, r1)
            int r1 = r15.f27234c
            r2 = 1
            r1 = r1 & r2
            r20 = 6
            if (r1 != r2) goto L14
            int r1 = r15.f27235d
            goto L1d
        L14:
            int r1 = r15.f27236e
            r3 = r1 & 63
            int r1 = r1 >> 8
            int r1 = r1 << 6
            int r1 = r1 + r3
        L1d:
            sj.u r4 = new sj.u
            qj.n r3 = r0.f74386a
            r5 = r2
            Ei.k r2 = r3.f74463c
            qj.c r6 = p348qj.EnumC6240c.PROPERTY
            Fi.g r6 = r0.b(r15, r1, r6)
            aj.b$b r7 = p021aj.b.f29154e
            java.lang.Object r7 = r7.c(r1)
            Yi.j r7 = (Yi.j) r7
            Ei.B r7 = p348qj.I.a(r7)
            aj.b$b r8 = p021aj.b.f29153d
            java.lang.Object r8 = r8.c(r1)
            Yi.w r8 = (Yi.w) r8
            Ei.p r8 = p348qj.J.a(r8)
            aj.b$a r9 = p021aj.b.f29172y
            java.lang.Boolean r9 = r9.c(r1)
            boolean r9 = r9.booleanValue()
            int r10 = r15.f27237f
            aj.c r11 = r3.f74462b
            dj.f r10 = p348qj.F.b(r11, r10)
            aj.b$b r11 = p021aj.b.f29164p
            java.lang.Object r11 = r11.c(r1)
            Yi.i r11 = (Yi.i) r11
            Ei.b$a r11 = p348qj.J.b(r11)
            aj.b$a r12 = p021aj.b.f29138C
            java.lang.Boolean r12 = r12.c(r1)
            boolean r12 = r12.booleanValue()
            aj.b$a r13 = p021aj.b.f29137B
            java.lang.Boolean r13 = r13.c(r1)
            boolean r13 = r13.booleanValue()
            aj.b$a r14 = p021aj.b.f29140E
            java.lang.Boolean r14 = r14.c(r1)
            boolean r14 = r14.booleanValue()
            aj.b$a r5 = p021aj.b.f29141F
            java.lang.Boolean r5 = r5.c(r1)
            boolean r5 = r5.booleanValue()
            r17 = r2
            aj.b$a r2 = p021aj.b.f29142G
            java.lang.Boolean r2 = r2.c(r1)
            boolean r2 = r2.booleanValue()
            r18 = r1
            aj.g r1 = r3.f74464d
            r19 = 0
            r21 = r1
            aj.c r1 = r3.f74462b
            r22 = r1
            aj.h r1 = r3.f74465e
            r23 = r1
            Wi.p r1 = r3.f74467g
            r0 = r13
            r13 = r5
            r5 = r7
            r7 = r9
            r9 = r11
            r11 = r0
            r0 = r3
            r3 = r19
            r16 = r22
            r19 = r1
            r1 = r4
            r4 = r6
            r6 = r8
            r8 = r10
            r10 = r12
            r12 = r14
            r14 = r2
            r2 = r17
            r17 = r21
            r21 = r18
            r18 = r23
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r4 = r1
            r1 = r17
            java.util.List<Yi.r> r2 = r15.f27240j
            java.lang.String r3 = "getTypeParameterList(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            qj.n r2 = p348qj.C6251n.b(r0, r4, r2)
            aj.b$a r3 = p021aj.b.f29173z
            r14 = r21
            java.lang.Boolean r3 = r3.c(r14)
            boolean r9 = r3.booleanValue()
            Fi.g$a$a r3 = Fi.g.a.f4448a
            r5 = 64
            r6 = 32
            if (r9 == 0) goto L104
            int r7 = r15.f27234c
            r8 = r7 & 32
            if (r8 != r6) goto Lee
            goto Lf1
        Lee:
            r7 = r7 & r5
            if (r7 != r5) goto L104
        Lf1:
            qj.c r7 = p348qj.EnumC6240c.PROPERTY_GETTER
            sj.a r8 = new sj.a
            qj.l r10 = r0.f74461a
            tj.c r10 = r10.f74441a
            qj.A r11 = new qj.A
            r12 = r26
            r11.<init>(r12, r15, r7)
            r8.<init>(r10, r11)
            goto L107
        L104:
            r12 = r26
            r8 = r3
        L107:
            Yi.p r7 = p021aj.f.d(r15, r1)
            qj.N r10 = r2.f74468h
            uj.z r7 = r10.g(r7)
            java.util.List r11 = r10.b()
            Ei.k r13 = r0.f74463c
            r16 = r5
            boolean r5 = r13 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto L120
            Ei.e r13 = (Ei.InterfaceC1072e) r13
            goto L121
        L120:
            r13 = 0
        L121:
            if (r13 == 0) goto L128
            Ei.X r5 = r13.H0()
            goto L129
        L128:
            r5 = 0
        L129:
            int r13 = r15.f27234c
            r6 = r13 & 32
            r19 = r0
            r0 = 32
            if (r6 != r0) goto L135
            r0 = 1
            goto L136
        L135:
            r0 = 0
        L136:
            if (r0 == 0) goto L13b
            Yi.p r0 = r15.f27241k
            goto L149
        L13b:
            r0 = r13 & 64
            r6 = r16
            if (r0 != r6) goto L148
            int r0 = r15.l
            Yi.p r0 = r1.a(r0)
            goto L149
        L148:
            r0 = 0
        L149:
            if (r0 == 0) goto L156
            uj.z r0 = r10.g(r0)
            if (r0 == 0) goto L156
            Hi.W r0 = p151gj.g.h(r4, r0, r8)
            goto L157
        L156:
            r0 = 0
        L157:
            java.util.List<Yi.p> r6 = r15.f27242x
            r8 = r6
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 != 0) goto L163
            goto L164
        L163:
            r6 = 0
        L164:
            r13 = 10
            if (r6 != 0) goto L19d
            java.util.List<java.lang.Integer> r6 = r15.f27243y
            java.lang.String r8 = "getContextReceiverTypeIdList(...)"
            kotlin.jvm.internal.l.f(r6, r8)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r8 = new java.util.ArrayList
            r16 = r0
            int r0 = p042bi.p.A(r6, r13)
            r8.<init>(r0)
            java.util.Iterator r0 = r6.iterator()
        L180:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L19b
            java.lang.Object r6 = r0.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            kotlin.jvm.internal.l.d(r6)
            int r6 = r6.intValue()
            Yi.p r6 = r1.a(r6)
            r8.add(r6)
            goto L180
        L19b:
            r6 = r8
            goto L19f
        L19d:
            r16 = r0
        L19f:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r8 = new java.util.ArrayList
            int r0 = p042bi.p.A(r6, r13)
            r8.<init>(r0)
            java.util.Iterator r0 = r6.iterator()
            r1 = 0
        L1af:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L1d7
            java.lang.Object r6 = r0.next()
            int r17 = r1 + 1
            if (r1 < 0) goto L1d2
            Yi.p r6 = (Yi.p) r6
            uj.z r6 = r10.g(r6)
            r22 = r13
            r13 = 0
            Hi.W r1 = p151gj.g.b(r4, r6, r13, r3, r1)
            r8.add(r1)
            r1 = r17
            r13 = r22
            goto L1af
        L1d2:
            r13 = 0
            p042bi.o.z()
            throw r13
        L1d7:
            r3 = r4
            r6 = r5
            r4 = r7
            r5 = r11
            r22 = r13
            r7 = r16
            r0 = 0
            r3.S0(r4, r5, r6, r7, r8)
            r4 = r3
            aj.b$a r1 = p021aj.b.f29152c
            java.lang.Boolean r3 = r1.c(r14)
            boolean r3 = r3.booleanValue()
            aj.b$b r5 = p021aj.b.f29153d
            java.lang.Object r6 = r5.c(r14)
            Yi.w r6 = (Yi.w) r6
            aj.b$b r7 = p021aj.b.f29154e
            java.lang.Object r8 = r7.c(r14)
            Yi.j r8 = (Yi.j) r8
            if (r6 == 0) goto L3b8
            if (r8 == 0) goto L3b0
            if (r3 == 0) goto L20b
            int r1 = r1.f29175a
            r16 = 1
            int r1 = r16 << r1
            goto L20e
        L20b:
            r16 = 1
            r1 = 0
        L20e:
            int r3 = r8.getNumber()
            int r8 = r7.f29175a
            int r3 = r3 << r8
            r1 = r1 | r3
            int r3 = r6.getNumber()
            int r6 = r5.f29175a
            int r3 = r3 << r6
            r1 = r1 | r3
            aj.b$a r3 = p021aj.b.f29146K
            r3.getClass()
            aj.b$a r6 = p021aj.b.f29147L
            r6.getClass()
            aj.b$a r8 = p021aj.b.f29148M
            r8.getClass()
            Ei.b0$a r13 = Ei.b0.f3431a
            if (r9 == 0) goto L2b7
            int r9 = r15.f27234c
            r10 = 256(0x100, float:3.59E-43)
            r9 = r9 & r10
            if (r9 != r10) goto L23b
            int r9 = r15.f27228M
            goto L23c
        L23b:
            r9 = r1
        L23c:
            java.lang.Boolean r10 = r3.c(r9)
            boolean r10 = r10.booleanValue()
            java.lang.Boolean r11 = r6.c(r9)
            boolean r11 = r11.booleanValue()
            java.lang.Boolean r17 = r8.c(r9)
            boolean r17 = r17.booleanValue()
            r18 = r0
            qj.c r0 = p348qj.EnumC6240c.PROPERTY_GETTER
            Fi.g r0 = r12.b(r15, r9, r0)
            if (r10 == 0) goto L29c
            r22 = r3
            Hi.U r3 = new Hi.U
            java.lang.Object r23 = r7.c(r9)
            Yi.j r23 = (Yi.j) r23
            Ei.B r23 = p348qj.I.a(r23)
            java.lang.Object r9 = r5.c(r9)
            Yi.w r9 = (Yi.w) r9
            Ei.p r9 = p348qj.J.a(r9)
            r10 = r10 ^ 1
            r24 = r7
            r7 = r9
            r9 = r11
            Ei.b$a r11 = r4.getKind()
            r12 = 0
            r25 = r5
            r5 = r0
            r0 = r8
            r8 = r10
            r10 = r17
            r17 = r2
            r2 = r6
            r6 = r23
            r23 = r24
            r24 = r16
            r16 = r1
            r1 = r22
            r22 = r25
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L29a:
            r6 = r3
            goto L2af
        L29c:
            r17 = r2
            r22 = r5
            r2 = r6
            r23 = r7
            r24 = r16
            r5 = r0
            r16 = r1
            r1 = r3
            r0 = r8
            Hi.U r3 = p151gj.g.c(r4, r5)
            goto L29a
        L2af:
            uj.z r3 = r4.getReturnType()
            r6.P0(r3)
            goto L2c8
        L2b7:
            r18 = r0
            r17 = r2
            r22 = r5
            r2 = r6
            r23 = r7
            r0 = r8
            r24 = r16
            r16 = r1
            r1 = r3
            r6 = r18
        L2c8:
            aj.b$a r3 = p021aj.b.f29136A
            java.lang.Boolean r3 = r3.c(r14)
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L35b
            int r3 = r15.f27234c
            r5 = 512(0x200, float:7.17E-43)
            r3 = r3 & r5
            if (r3 != r5) goto L2de
            int r3 = r15.f27229Q
            goto L2e0
        L2de:
            r3 = r16
        L2e0:
            java.lang.Boolean r1 = r1.c(r3)
            boolean r1 = r1.booleanValue()
            java.lang.Boolean r2 = r2.c(r3)
            boolean r9 = r2.booleanValue()
            java.lang.Boolean r0 = r0.c(r3)
            boolean r10 = r0.booleanValue()
            qj.c r0 = p348qj.EnumC6240c.PROPERTY_SETTER
            r2 = r26
            Fi.g r5 = r2.b(r15, r3, r0)
            if (r1 == 0) goto L355
            Hi.V r7 = new Hi.V
            r8 = r23
            java.lang.Object r8 = r8.c(r3)
            Yi.j r8 = (Yi.j) r8
            Ei.B r8 = p348qj.I.a(r8)
            r11 = r22
            java.lang.Object r3 = r11.c(r3)
            Yi.w r3 = (Yi.w) r3
            Ei.p r3 = p348qj.J.a(r3)
            r1 = r1 ^ 1
            Ei.b$a r11 = r4.getKind()
            r12 = 0
            r25 = r8
            r8 = r1
            r1 = r6
            r6 = r25
            r25 = r7
            r7 = r3
            r3 = r25
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            bi.x r5 = p042bi.x.f36258a
            r6 = r17
            qj.n r5 = p348qj.C6251n.b(r6, r3, r5)
            Yi.t r6 = r15.f27227L
            java.util.List r6 = Bd.c.l(r6)
            qj.E r5 = r5.f74469i
            java.util.List r0 = r5.g(r6, r15, r0)
            java.lang.Object r0 = p042bi.v.z0(r0)
            Ei.n0 r0 = (Ei.n0) r0
            if (r0 == 0) goto L351
            r3.f6462y = r0
            r6 = r3
            goto L360
        L351:
            Hi.V.I0(r20)
            throw r18
        L355:
            r1 = r6
            Hi.V r6 = p151gj.g.d(r4, r5)
            goto L360
        L35b:
            r2 = r26
            r1 = r6
            r6 = r18
        L360:
            aj.b$a r0 = p021aj.b.f29139D
            java.lang.Boolean r0 = r0.c(r14)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L376
            qj.w r0 = new qj.w
            r0.<init>(r2, r15, r4)
            r13 = r18
            r4.M0(r13, r0)
        L376:
            r0 = r19
            Ei.k r0 = r0.f74463c
            boolean r3 = r0 instanceof Ei.InterfaceC1072e
            if (r3 == 0) goto L381
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            goto L382
        L381:
            r0 = 0
        L382:
            if (r0 == 0) goto L389
            Ei.f r0 = r0.getKind()
            goto L38a
        L389:
            r0 = 0
        L38a:
            Ei.f r3 = Ei.EnumC1073f.ANNOTATION_CLASS
            if (r0 != r3) goto L397
            qj.x r0 = new qj.x
            r0.<init>(r2, r15, r4)
            r13 = 0
            r4.M0(r13, r0)
        L397:
            Hi.A r0 = new Hi.A
            r3 = 0
            Fi.g r3 = r2.c(r15, r3)
            r0.<init>(r3, r4)
            Hi.A r3 = new Hi.A
            r5 = r24
            Fi.g r2 = r2.c(r15, r5)
            r3.<init>(r2, r4)
            r4.Q0(r1, r6, r0, r3)
            return r4
        L3b0:
            r0 = 11
            p021aj.b.a(r0)
            r18 = 0
            throw r18
        L3b8:
            r18 = r0
            p021aj.b.a(r22)
            throw r18
    }

    public final java.util.List g(java.util.List r24, ej.h.d r25, p348qj.EnumC6240c r26) {
            r23 = this;
            r1 = r23
            qj.n r7 = r1.f74386a
            Ei.k r0 = r7.f74463c
            java.lang.String r2 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor"
            kotlin.jvm.internal.l.e(r0, r2)
            r9 = r0
            Ei.a r9 = (Ei.InterfaceC1068a) r9
            Ei.k r0 = r9.d()
            java.lang.String r2 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            qj.H r2 = r1.a(r0)
            r0 = r24
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r8 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r8.<init>(r3)
            java.util.Iterator r20 = r0.iterator()
            r21 = 0
            r5 = r21
        L32:
            boolean r0 = r20.hasNext()
            if (r0 == 0) goto Lde
            java.lang.Object r0 = r20.next()
            int r22 = r5 + 1
            r10 = 0
            if (r5 < 0) goto Lda
            r6 = r0
            Yi.t r6 = (Yi.t) r6
            int r0 = r6.f27389c
            r3 = 1
            r0 = r0 & r3
            if (r0 != r3) goto L4e
            int r0 = r6.f27390d
            r11 = r0
            goto L50
        L4e:
            r11 = r21
        L50:
            if (r2 == 0) goto L71
            aj.b$a r0 = p021aj.b.f29152c
            java.lang.Boolean r0 = r0.c(r11)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L71
            sj.y r12 = new sj.y
            qj.l r0 = r7.f74461a
            tj.c r13 = r0.f74441a
            qj.B r0 = new qj.B
            r3 = r25
            r4 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.<init>(r13, r0)
            goto L73
        L71:
            Fi.g$a$a r12 = Fi.g.a.f4448a
        L73:
            int r0 = r6.f27391e
            aj.c r1 = r7.f74462b
            dj.f r13 = p348qj.F.b(r1, r0)
            aj.g r0 = r7.f74464d
            Yi.p r1 = p021aj.f.e(r6, r0)
            qj.N r3 = r7.f74468h
            uj.z r14 = r3.g(r1)
            aj.b$a r1 = p021aj.b.f29143H
            java.lang.Boolean r1 = r1.c(r11)
            boolean r15 = r1.booleanValue()
            aj.b$a r1 = p021aj.b.f29144I
            java.lang.Boolean r1 = r1.c(r11)
            boolean r16 = r1.booleanValue()
            aj.b$a r1 = p021aj.b.f29145J
            java.lang.Boolean r1 = r1.c(r11)
            boolean r17 = r1.booleanValue()
            int r1 = r6.f27389c
            r4 = r1 & 16
            r11 = 16
            if (r4 != r11) goto Lb0
            Yi.p r0 = r6.f27394h
            goto Lbe
        Lb0:
            r1 = r1 & 32
            r4 = 32
            if (r1 != r4) goto Lbd
            int r1 = r6.f27395j
            Yi.p r0 = r0.a(r1)
            goto Lbe
        Lbd:
            r0 = r10
        Lbe:
            if (r0 == 0) goto Lc4
            uj.z r10 = r3.g(r0)
        Lc4:
            r18 = r10
            Ei.b0$a r19 = Ei.b0.f3431a
            r0 = r8
            Hi.e0 r8 = new Hi.e0
            r10 = 0
            r11 = r5
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0.add(r8)
            r1 = r23
            r8 = r0
            r5 = r22
            goto L32
        Lda:
            p042bi.o.z()
            throw r10
        Lde:
            r0 = r8
            java.util.List r0 = p042bi.v.M0(r0)
            return r0
    }
}
