package Si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qi.i f20666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qi.k f20667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Si.f f20668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p426uj.c0 f20669d;

    public d(Qi.i r2, Qi.k r3) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "typeParameterResolver"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f20666a = r2
            r1.f20667b = r3
            Si.f r2 = new Si.f
            r2.<init>()
            r1.f20668c = r2
            uj.c0 r3 = new uj.c0
            r3.<init>(r2)
            r1.f20669d = r3
            return
    }

    public final p426uj.H a(Ui.j r20, Si.a r21, p426uj.H r22) {
            r19 = this;
            r1 = r19
            r0 = r21
            r2 = r22
            r3 = 1
            Qi.i r6 = r1.f20666a
            r4 = 0
            if (r2 == 0) goto L17
            uj.W r5 = r2.U()
            if (r5 != 0) goto L13
            goto L17
        L13:
            r7 = r20
        L15:
            r8 = r5
            goto L23
        L17:
            Qi.f r5 = new Qi.f
            r7 = r20
            r5.<init>(r6, r7, r4)
            uj.W r5 = Gj.p.i(r5)
            goto L15
        L23:
            Ui.i r5 = r7.a()
            if (r5 == 0) goto L3b8
            boolean r10 = r5 instanceof Ui.g
            uj.l0 r11 = r0.f20655b
            Si.b r12 = r0.f20656c
            boolean r13 = r0.f20658e
            java.lang.String r14 = "getParameters(...)"
            if (r10 == 0) goto L163
            r10 = r5
            Ui.g r10 = (Ui.g) r10
            dj.c r15 = r10.c()
            if (r15 == 0) goto L14f
            if (r13 == 0) goto L9e
            dj.c r5 = Si.e.f20670a
            boolean r5 = r15.equals(r5)
            if (r5 == 0) goto L9e
            Qi.c r5 = r6.f15907a
            Bi.r r5 = r5.f15888p
            r5.getClass()
            vi.l<java.lang.Object>[] r15 = Bi.r.f1473e
            r15 = r15[r4]
            Bi.r$a r4 = r5.f1476c
            r4.getClass()
            java.lang.String r4 = "property"
            kotlin.jvm.internal.l.g(r15, r4)
            java.lang.String r4 = r15.getName()
            java.lang.String r4 = Bj.a.b(r4)
            dj.f r4 = p087dj.f.o(r4)
            java.lang.Object r15 = r5.f1475b
            java.lang.Object r15 = r15.getValue()
            nj.l r15 = (p288nj.l) r15
            r16 = 0
            Mi.c r9 = Mi.c.FROM_REFLECTION
            Ei.h r9 = r15.g(r4, r9)
            boolean r15 = r9 instanceof Ei.InterfaceC1072e
            if (r15 == 0) goto L80
            Ei.e r9 = (Ei.InterfaceC1072e) r9
            goto L82
        L80:
            r9 = r16
        L82:
            if (r9 != 0) goto L9b
            dj.b r9 = new dj.b
            dj.c r15 = Bi.s.f1485i
            r9.<init>(r15, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.util.List r4 = Bd.c.l(r4)
            Ei.H r5 = r5.f1474a
            Ei.e r4 = r5.a(r9, r4)
            goto L138
        L9b:
            r4 = r9
            goto L138
        L9e:
            r16 = 0
            Qi.c r4 = r6.f15907a
            Hi.N r4 = r4.f15887o
            Bi.m r4 = r4.f6405d
            Ei.e r4 = Di.d.b(r15, r4)
            if (r4 != 0) goto Lb0
            r4 = r16
            goto L138
        Lb0:
            java.lang.String r5 = Di.c.f2901a
            dj.d r5 = p151gj.h.g(r4)
            java.util.HashMap<dj.d, dj.c> r9 = Di.c.f2911k
            boolean r5 = r9.containsKey(r5)
            if (r5 == 0) goto L138
            Si.b r5 = Si.b.FLEXIBLE_LOWER_BOUND
            if (r12 == r5) goto L134
            uj.l0 r5 = p426uj.l0.SUPERTYPE
            if (r11 == r5) goto L134
            java.util.ArrayList r5 = r7.s()
            java.lang.Object r5 = p042bi.v.m0(r5)
            Ui.w r5 = (Ui.w) r5
            boolean r15 = r5 instanceof Ui.A
            if (r15 == 0) goto Ld7
            Ui.A r5 = (Ui.A) r5
            goto Ld9
        Ld7:
            r5 = r16
        Ld9:
            if (r5 == 0) goto L138
            Ki.G r15 = r5.m()
            if (r15 == 0) goto L138
            boolean r5 = r5.E()
            if (r5 != 0) goto L138
            dj.d r5 = p151gj.h.g(r4)
            java.lang.String r15 = Di.c.f2901a
            java.lang.Object r5 = r9.get(r5)
            dj.c r5 = (p087dj.c) r5
            if (r5 == 0) goto L11b
            Bi.m r9 = p232kj.d.e(r4)
            Ei.e r5 = r9.j(r5)
            uj.Y r5 = r5.i()
            java.util.List r5 = r5.getParameters()
            kotlin.jvm.internal.l.f(r5, r14)
            java.lang.Object r5 = p042bi.v.m0(r5)
            Ei.g0 r5 = (Ei.g0) r5
            if (r5 == 0) goto L138
            uj.p0 r5 = r5.B()
            if (r5 == 0) goto L138
            uj.p0 r9 = p426uj.p0.OUT_VARIANCE
            if (r5 == r9) goto L138
            goto L134
        L11b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Given class "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " is not a read-only collection"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L134:
            Ei.e r4 = Di.d.a(r4)
        L138:
            if (r4 != 0) goto L142
            Qi.c r4 = r6.f15907a
            sa.d r4 = r4.f15884k
            Ei.e r4 = r4.d(r10)
        L142:
            if (r4 == 0) goto L14b
            uj.Y r4 = r4.i()
            if (r4 == 0) goto L14b
            goto L17a
        L14b:
            r19.b(r20)
            throw r16
        L14f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Class type should have a FQ name: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>(r0)
            throw r1
        L163:
            r16 = 0
            boolean r4 = r5 instanceof Ui.x
            if (r4 == 0) goto L3a4
            Qi.k r4 = r1.f20667b
            Ui.x r5 = (Ui.x) r5
            Ei.g0 r4 = r4.a(r5)
            if (r4 == 0) goto L178
            uj.Y r4 = r4.i()
            goto L17a
        L178:
            r4 = r16
        L17a:
            if (r4 != 0) goto L17d
            return r16
        L17d:
            Si.b r5 = Si.b.FLEXIBLE_LOWER_BOUND
            if (r12 != r5) goto L183
        L181:
            r9 = 0
            goto L18a
        L183:
            if (r13 != 0) goto L181
            uj.l0 r5 = p426uj.l0.SUPERTYPE
            if (r11 == r5) goto L181
            r9 = r3
        L18a:
            if (r2 == 0) goto L191
            uj.Y r5 = r2.n0()
            goto L193
        L191:
            r5 = r16
        L193:
            boolean r5 = kotlin.jvm.internal.l.c(r5, r4)
            if (r5 == 0) goto L1a6
            boolean r5 = r7.n()
            if (r5 != 0) goto L1a6
            if (r9 == 0) goto L1a6
            uj.H r0 = r2.O0(r3)
            return r0
        L1a6:
            boolean r2 = r7.n()
            if (r2 != 0) goto L1c8
            java.util.ArrayList r2 = r7.s()
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L1c6
            java.util.List r2 = r4.getParameters()
            kotlin.jvm.internal.l.f(r2, r14)
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L1c6
            goto L1c8
        L1c6:
            r2 = 0
            goto L1c9
        L1c8:
            r2 = r3
        L1c9:
            java.util.List r5 = r4.getParameters()
            kotlin.jvm.internal.l.f(r5, r14)
            r10 = 10
            if (r2 == 0) goto L23b
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r11 = new java.util.ArrayList
            int r2 = p042bi.p.A(r5, r10)
            r11.<init>(r2)
            java.util.Iterator r10 = r5.iterator()
        L1e3:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L237
            java.lang.Object r2 = r10.next()
            Ei.g0 r2 = (Ei.g0) r2
            java.util.Set<Ei.g0> r3 = r0.f20659f
            r5 = r16
            boolean r3 = D1.c.p(r2, r5, r3)
            if (r3 == 0) goto L200
            uj.e0 r2 = p426uj.m0.k(r2, r0)
            r7 = r1
            r14 = r4
            goto L22b
        L200:
            uj.E r12 = new uj.E
            Qi.c r3 = r6.f15907a
            tj.c r13 = r3.f15874a
            Si.c r0 = new Si.c
            r3 = r21
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r7 = r1
            r15 = r2
            r14 = r4
            r12.<init>(r13, r0)
            boolean r2 = r20.n()
            r1 = 0
            r5 = 59
            r3 = 0
            r4 = 0
            r0 = r21
            Si.a r1 = Si.a.a(r0, r1, r2, r3, r4, r5)
            uj.c0 r0 = r7.f20669d
            Si.f r2 = r7.f20668c
            uj.d0 r2 = r2.d(r15, r1, r0, r12)
        L22b:
            r11.add(r2)
            r0 = r21
            r1 = r7
            r4 = r14
            r16 = 0
            r7 = r20
            goto L1e3
        L237:
            r14 = r4
        L238:
            r13 = 0
            goto L39f
        L23b:
            r7 = r1
            r14 = r4
            int r0 = r5.size()
            java.util.ArrayList r1 = r20.s()
            int r1 = r1.size()
            if (r0 == r1) goto L286
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = p042bi.p.A(r5, r10)
            r0.<init>(r1)
            java.util.Iterator r1 = r5.iterator()
        L25a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L281
            java.lang.Object r2 = r1.next()
            Ei.g0 r2 = (Ei.g0) r2
            uj.f0 r3 = new uj.f0
            wj.k r4 = wj.k.MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER
            dj.f r2 = r2.getName()
            java.lang.String r2 = r2.e()
            java.lang.String[] r2 = new java.lang.String[]{r2}
            wj.i r2 = wj.l.c(r4, r2)
            r3.<init>(r2)
            r0.add(r3)
            goto L25a
        L281:
            java.util.List r11 = p042bi.v.M0(r0)
            goto L238
        L286:
            java.util.ArrayList r0 = r20.s()
            bi.B r0 = p042bi.v.T0(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = p042bi.p.A(r0, r10)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L29b:
            r2 = r0
            bi.C r2 = (p042bi.C) r2
            java.util.Iterator<T> r4 = r2.f36212a
            boolean r4 = r4.hasNext()
            if (r4 == 0) goto L399
            java.lang.Object r2 = r2.next()
            bi.A r2 = (p042bi.A) r2
            T r4 = r2.f36209b
            Ui.w r4 = (Ui.w) r4
            r5.size()
            int r2 = r2.f36208a
            java.lang.Object r2 = r5.get(r2)
            Ei.g0 r2 = (Ei.g0) r2
            uj.l0 r10 = p426uj.l0.COMMON
            r11 = 7
            r12 = 0
            r13 = 0
            Si.a r10 = com.apple.android.music.library3.X0.h(r10, r12, r13, r11)
            kotlin.jvm.internal.l.d(r2)
            boolean r12 = r4 instanceof Ui.A
            if (r12 == 0) goto L380
            Ui.A r4 = (Ui.A) r4
            Ki.G r12 = r4.m()
            boolean r13 = r4.E()
            if (r13 == 0) goto L2da
            uj.p0 r13 = p426uj.p0.OUT_VARIANCE
            goto L2dc
        L2da:
            uj.p0 r13 = p426uj.p0.IN_VARIANCE
        L2dc:
            if (r12 == 0) goto L377
            uj.p0 r15 = r2.B()
            r17 = r3
            uj.p0 r3 = p426uj.p0.INVARIANT
            if (r15 != r3) goto L2e9
            goto L2f4
        L2e9:
            uj.p0 r3 = r2.B()
            if (r13 == r3) goto L2f4
        L2ef:
            r21 = r0
            r3 = 0
            goto L37b
        L2f4:
            java.lang.String r3 = "c"
            kotlin.jvm.internal.l.g(r6, r3)
            Ki.G r3 = r4.m()
            if (r3 == 0) goto L36f
            Qi.f r3 = new Qi.f
            r10 = 0
            r3.<init>(r6, r4, r10)
            java.util.Iterator r3 = r3.iterator()
        L309:
            r4 = r3
            Fj.e$a r4 = (Fj.e.a) r4
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L33b
            java.lang.Object r4 = r4.next()
            r10 = r4
            Fi.b r10 = (Fi.b) r10
            dj.c[] r15 = Ni.u.f13538b
            int r11 = r15.length
            r21 = r0
            r0 = 0
        L31f:
            if (r0 >= r11) goto L337
            r22 = r0
            r0 = r15[r22]
            r18 = r3
            dj.c r3 = r10.c()
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L332
            goto L33e
        L332:
            int r0 = r22 + 1
            r3 = r18
            goto L31f
        L337:
            r0 = r21
            r11 = 7
            goto L309
        L33b:
            r21 = r0
            r4 = 0
        L33e:
            Fi.b r4 = (Fi.b) r4
            uj.l0 r0 = p426uj.l0.COMMON
            r3 = 0
            r10 = 0
            r11 = 7
            Si.a r0 = com.apple.android.music.library3.X0.h(r0, r3, r10, r11)
            uj.z r0 = r7.d(r12, r0)
            if (r4 == 0) goto L36a
            Fi.g r10 = r0.getAnnotations()
            java.util.ArrayList r4 = p042bi.v.t0(r10, r4)
            boolean r10 = r4.isEmpty()
            if (r10 == 0) goto L360
            Fi.g$a$a r4 = Fi.g.a.f4448a
            goto L366
        L360:
            Fi.h r10 = new Fi.h
            r10.<init>(r4)
            r4 = r10
        L366:
            uj.z r0 = D1.c.u(r0, r4)
        L36a:
            uj.f0 r0 = D1.c.h(r0, r13, r2)
            goto L390
        L36f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Nullability annotations on unbounded wildcards aren't supported"
            r0.<init>(r1)
            throw r0
        L377:
            r17 = r3
            goto L2ef
        L37b:
            uj.e0 r0 = p426uj.m0.k(r2, r10)
            goto L390
        L380:
            r21 = r0
            r17 = r3
            r3 = 0
            uj.f0 r0 = new uj.f0
            uj.p0 r2 = p426uj.p0.INVARIANT
            uj.z r4 = r7.d(r4, r10)
            r0.<init>(r4, r2)
        L390:
            r1.add(r0)
            r0 = r21
            r3 = r17
            goto L29b
        L399:
            java.util.List r11 = p042bi.v.M0(r1)
            goto L238
        L39f:
            uj.H r0 = p426uj.C.c(r8, r14, r11, r9, r13)
            return r0
        L3a4:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown classifier kind: "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L3b8:
            r7 = r1
            r13 = 0
            r19.b(r20)
            throw r13
    }

    public final p426uj.Y b(Ui.j r1) {
            r0 = this;
            dj.c r0 = new dj.c
            r1.A()
            r0 = 0
            throw r0
    }

    public final p426uj.o0 c(Ui.f r7, Si.a r8, boolean r9) {
            r6 = this;
            r0 = 1
            java.lang.String r1 = "arrayType"
            kotlin.jvm.internal.l.g(r7, r1)
            Ki.G r1 = r7.u()
            boolean r2 = r1 instanceof Ui.u
            r3 = 0
            if (r2 == 0) goto L13
            r2 = r1
            Ui.u r2 = (Ui.u) r2
            goto L14
        L13:
            r2 = r3
        L14:
            if (r2 == 0) goto L1b
            Bi.p r2 = r2.getType()
            goto L1c
        L1b:
            r2 = r3
        L1c:
            Qi.f r4 = new Qi.f
            Qi.i r5 = r6.f20666a
            r4.<init>(r5, r7, r0)
            Qi.c r7 = r5.f15907a
            boolean r8 = r8.f20658e
            if (r2 == 0) goto L59
            Hi.N r6 = r7.f15887o
            Bi.m r6 = r6.f6405d
            uj.H r6 = r6.r(r2)
            Fi.n r7 = new Fi.n
            Fi.g r9 = r6.getAnnotations()
            r1 = 2
            Fi.g[] r1 = new Fi.g[r1]
            r2 = 0
            r1[r2] = r9
            r1[r0] = r4
            r7.<init>(r1)
            uj.z r6 = D1.c.u(r6, r7)
            java.lang.String r7 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"
            kotlin.jvm.internal.l.e(r6, r7)
            uj.H r6 = (p426uj.H) r6
            if (r8 == 0) goto L50
            return r6
        L50:
            uj.H r7 = r6.O0(r0)
            uj.o0 r6 = p426uj.C.a(r6, r7)
            return r6
        L59:
            uj.l0 r2 = p426uj.l0.COMMON
            r5 = 6
            Si.a r2 = com.apple.android.music.library3.X0.h(r2, r8, r3, r5)
            uj.z r6 = r6.d(r1, r2)
            if (r8 == 0) goto L76
            if (r9 == 0) goto L6b
            uj.p0 r8 = p426uj.p0.OUT_VARIANCE
            goto L6d
        L6b:
            uj.p0 r8 = p426uj.p0.INVARIANT
        L6d:
            Hi.N r7 = r7.f15887o
            Bi.m r7 = r7.f6405d
            uj.H r6 = r7.h(r8, r6, r4)
            return r6
        L76:
            Hi.N r8 = r7.f15887o
            Bi.m r8 = r8.f6405d
            uj.p0 r9 = p426uj.p0.INVARIANT
            uj.H r8 = r8.h(r9, r6, r4)
            Hi.N r7 = r7.f15887o
            Bi.m r7 = r7.f6405d
            uj.p0 r9 = p426uj.p0.OUT_VARIANCE
            uj.H r6 = r7.h(r9, r6, r4)
            uj.H r6 = r6.O0(r0)
            uj.o0 r6 = p426uj.C.a(r8, r6)
            return r6
    }

    public final p426uj.AbstractC6333z d(Ui.w r4, Si.a r5) {
            r3 = this;
            boolean r0 = r4 instanceof Ui.u
            Qi.i r1 = r3.f20666a
            if (r0 == 0) goto L24
            Ui.u r4 = (Ui.u) r4
            Bi.p r3 = r4.getType()
            if (r3 == 0) goto L19
            Qi.c r4 = r1.f15907a
            Hi.N r4 = r4.f15887o
            Bi.m r4 = r4.f6405d
            uj.H r3 = r4.t(r3)
            return r3
        L19:
            Qi.c r3 = r1.f15907a
            Hi.N r3 = r3.f15887o
            Bi.m r3 = r3.f6405d
            uj.H r3 = r3.x()
            return r3
        L24:
            boolean r0 = r4 instanceof Ui.j
            r2 = 0
            if (r0 == 0) goto L98
            Ui.j r4 = (Ui.j) r4
            boolean r0 = r5.f20658e
            if (r0 != 0) goto L36
            uj.l0 r0 = p426uj.l0.SUPERTYPE
            uj.l0 r1 = r5.f20655b
            if (r1 == r0) goto L36
            r2 = 1
        L36:
            boolean r0 = r4.n()
            r1 = 0
            if (r0 != 0) goto L55
            if (r2 != 0) goto L55
            uj.H r3 = r3.a(r4, r5, r1)
            if (r3 == 0) goto L46
            return r3
        L46:
            wj.k r3 = wj.k.UNRESOLVED_JAVA_CLASS
            java.lang.String r4 = r4.z()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            wj.i r3 = wj.l.c(r3, r4)
            return r3
        L55:
            Si.b r2 = Si.b.FLEXIBLE_LOWER_BOUND
            Si.a r2 = r5.c(r2)
            uj.H r1 = r3.a(r4, r2, r1)
            if (r1 != 0) goto L70
            wj.k r3 = wj.k.UNRESOLVED_JAVA_CLASS
            java.lang.String r4 = r4.z()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            wj.i r3 = wj.l.c(r3, r4)
            return r3
        L70:
            Si.b r2 = Si.b.FLEXIBLE_UPPER_BOUND
            Si.a r5 = r5.c(r2)
            uj.H r3 = r3.a(r4, r5, r1)
            if (r3 != 0) goto L8b
            wj.k r3 = wj.k.UNRESOLVED_JAVA_CLASS
            java.lang.String r4 = r4.z()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            wj.i r3 = wj.l.c(r3, r4)
            return r3
        L8b:
            if (r0 == 0) goto L93
            Si.i r4 = new Si.i
            r4.<init>(r1, r3)
            return r4
        L93:
            uj.o0 r3 = p426uj.C.a(r1, r3)
            return r3
        L98:
            boolean r0 = r4 instanceof Ui.f
            if (r0 == 0) goto La3
            Ui.f r4 = (Ui.f) r4
            uj.o0 r3 = r3.c(r4, r5, r2)
            return r3
        La3:
            boolean r0 = r4 instanceof Ui.A
            if (r0 == 0) goto Lbf
            Ui.A r4 = (Ui.A) r4
            Ki.G r4 = r4.m()
            if (r4 == 0) goto Lb4
            uj.z r3 = r3.d(r4, r5)
            return r3
        Lb4:
            Qi.c r3 = r1.f15907a
            Hi.N r3 = r3.f15887o
            Bi.m r3 = r3.f6405d
            uj.H r3 = r3.n()
            return r3
        Lbf:
            if (r4 != 0) goto Lcc
            Qi.c r3 = r1.f15907a
            Hi.N r3 = r3.f15887o
            Bi.m r3 = r3.f6405d
            uj.H r3 = r3.n()
            return r3
        Lcc:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unsupported type: "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
    }
}
