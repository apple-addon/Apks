package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f77037b;

    public /* synthetic */ b0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f77036a = r2
            r0.f77037b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r12 = this;
            java.lang.Object r0 = r12.f77037b
            int r12 = r12.f77036a
            switch(r12) {
                case 0: goto L246;
                default: goto L7;
            }
        L7:
            dj.b r12 = p503yi.n0.f85771a
            yi.H r0 = (p503yi.H) r0
            Ei.v r12 = r0.x()
            yi.j r12 = p503yi.n0.c(r12)
            boolean r1 = r12 instanceof p503yi.AbstractC6937j.e
            r2 = 0
            r3 = 1
            yi.E r4 = r0.f85656g
            if (r1 == 0) goto L134
            Ei.v r1 = r0.x()
            Ei.k r5 = r1.d()
            java.lang.String r6 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            boolean r5 = p151gj.j.d(r5)
            if (r5 == 0) goto L5a
            boolean r5 = r1 instanceof Ei.InterfaceC1077j
            if (r5 == 0) goto L5a
            Ei.j r1 = (Ei.InterfaceC1077j) r1
            boolean r1 = r1.a0()
            if (r1 != 0) goto L3b
            goto L5a
        L3b:
            yi.h0 r12 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            Ei.v r0 = r0.x()
            Ei.k r0 = r0.d()
            r1.append(r0)
            java.lang.String r0 = " cannot have default arguments"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r12.<init>(r0)
            throw r12
        L5a:
            Ei.v r1 = r0.x()
            java.util.List r5 = r1.g()
            java.lang.String r7 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r5, r7)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r8 = r5 instanceof java.util.Collection
            if (r8 == 0) goto L77
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L77
            goto L8f
        L77:
            java.util.Iterator r5 = r5.iterator()
        L7b:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L8f
            java.lang.Object r8 = r5.next()
            Ei.n0 r8 = (Ei.n0) r8
            boolean r8 = r8.z0()
            if (r8 == 0) goto L7b
            goto Lfd
        L8f:
            Ei.k r5 = r1.d()
            kotlin.jvm.internal.l.f(r5, r6)
            boolean r5 = p151gj.j.f(r5)
            if (r5 == 0) goto Lfd
            zi.h r5 = r0.n()
            java.lang.reflect.Member r5 = r5.a()
            kotlin.jvm.internal.l.d(r5)
            int r5 = r5.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isStatic(r5)
            if (r5 == 0) goto Lfd
            Fj.f r1 = p232kj.d.l(r1)
            Fj.f$a r5 = new Fj.f$a
            r5.<init>(r1)
        Lba:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Lf5
            java.lang.Object r1 = r5.next()
            r6 = r1
            Ei.b r6 = (Ei.InterfaceC1069b) r6
            java.util.List r6 = r6.g()
            kotlin.jvm.internal.l.f(r6, r7)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r8 = r6 instanceof java.util.Collection
            if (r8 == 0) goto Lde
            r8 = r6
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto Lde
            goto Lba
        Lde:
            java.util.Iterator r6 = r6.iterator()
        Le2:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto Lba
            java.lang.Object r8 = r6.next()
            Ei.n0 r8 = (Ei.n0) r8
            boolean r8 = r8.z0()
            if (r8 == 0) goto Le2
            goto Lf6
        Lf5:
            r1 = r2
        Lf6:
            boolean r5 = r1 instanceof Ei.InterfaceC1088v
            if (r5 == 0) goto Lfd
            Ei.v r1 = (Ei.InterfaceC1088v) r1
            goto Lfe
        Lfd:
            r1 = r2
        Lfe:
            if (r1 == 0) goto L112
            yi.j r12 = p503yi.n0.c(r1)
            yi.j$e r12 = (p503yi.AbstractC6937j.e) r12
            cj.d$b r12 = r12.f85747a
            java.lang.String r1 = r12.f37351a
            java.lang.String r12 = r12.f37352b
            java.lang.reflect.Method r12 = r4.k(r1, r12, r3)
            goto L1de
        L112:
            yi.j$e r12 = (p503yi.AbstractC6937j.e) r12
            cj.d$b r12 = r12.f85747a
            java.lang.String r1 = r12.f37351a
            zi.h r5 = r0.n()
            java.lang.reflect.Member r5 = r5.a()
            kotlin.jvm.internal.l.d(r5)
            int r5 = r5.getModifiers()
            boolean r5 = java.lang.reflect.Modifier.isStatic(r5)
            r5 = r5 ^ r3
            java.lang.String r12 = r12.f37352b
            java.lang.reflect.Method r12 = r4.k(r1, r12, r5)
            goto L1de
        L134:
            boolean r1 = r12 instanceof p503yi.AbstractC6937j.d
            r5 = 10
            if (r1 == 0) goto L1a2
            boolean r1 = r0.t()
            if (r1 == 0) goto L17a
            java.lang.Class r12 = r4.g()
            java.util.List r0 = r0.getParameters()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = p042bi.p.A(r0, r5)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L157:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L16e
            java.lang.Object r2 = r0.next()
            vi.k r2 = (p445vi.k) r2
            java.lang.String r2 = r2.getName()
            kotlin.jvm.internal.l.d(r2)
            r1.add(r2)
            goto L157
        L16e:
            zi.a$a r0 = p523zi.a.EnumC0925a.CALL_BY_NAME
            zi.a$b r2 = zi.a.b.KOTLIN
            zi.a r3 = new zi.a
            r3.<init>(r12, r1, r0, r2)
            r2 = r3
            goto L245
        L17a:
            yi.j$d r12 = (p503yi.AbstractC6937j.d) r12
            cj.d$b r12 = r12.f85745a
            java.lang.String r12 = r12.f37352b
            r4.getClass()
            java.lang.String r1 = "desc"
            kotlin.jvm.internal.l.g(r12, r1)
            java.lang.Class r1 = r4.g()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
            yi.E$b r12 = r4.v(r12, r6)
            java.util.ArrayList r12 = r12.f85650a
            p503yi.E.j(r5, r12, r3)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            java.lang.reflect.Constructor r12 = p503yi.E.x(r1, r5)
            goto L1de
        L1a2:
            boolean r1 = r12 instanceof p503yi.AbstractC6937j.a
            if (r1 == 0) goto L1dd
            yi.j$a r12 = (p503yi.AbstractC6937j.a) r12
            java.lang.Class r7 = r4.g()
            java.util.List<java.lang.reflect.Method> r11 = r12.f85742a
            r12 = r11
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r8 = new java.util.ArrayList
            int r0 = p042bi.p.A(r12, r5)
            r8.<init>(r0)
            java.util.Iterator r12 = r12.iterator()
        L1be:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L1d2
            java.lang.Object r0 = r12.next()
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            java.lang.String r0 = r0.getName()
            r8.add(r0)
            goto L1be
        L1d2:
            zi.a$a r9 = p523zi.a.EnumC0925a.CALL_BY_NAME
            zi.a$b r10 = zi.a.b.JAVA
            zi.a r6 = new zi.a
            r6.<init>(r7, r8, r9, r10, r11)
            r2 = r6
            goto L245
        L1dd:
            r12 = r2
        L1de:
            boolean r1 = r12 instanceof java.lang.reflect.Constructor
            if (r1 == 0) goto L1ed
            java.lang.reflect.Constructor r12 = (java.lang.reflect.Constructor) r12
            Ei.v r1 = r0.x()
            zi.i r12 = r0.v(r12, r1, r3)
            goto L23b
        L1ed:
            boolean r1 = r12 instanceof java.lang.reflect.Method
            if (r1 == 0) goto L23a
            Ei.v r1 = r0.x()
            Fi.g r1 = r1.getAnnotations()
            dj.c r4 = p503yi.p0.f85781a
            Fi.b r1 = r1.x(r4)
            if (r1 == 0) goto L22b
            Ei.v r1 = r0.x()
            Ei.k r1 = r1.d()
            java.lang.String r4 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r1, r4)
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            boolean r1 = r1.Z()
            if (r1 != 0) goto L22b
            java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12
            boolean r1 = r0.u()
            if (r1 == 0) goto L225
            zi.i$g$b r1 = new zi.i$g$b
            r1.<init>(r12)
        L223:
            r12 = r1
            goto L23b
        L225:
            zi.i$g$f r1 = new zi.i$g$f
            r1.<init>(r12)
            goto L223
        L22b:
            java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12
            zi.h r1 = r0.n()
            boolean r1 = r1.c()
            zi.i$g r12 = r0.w(r12, r1)
            goto L23b
        L23a:
            r12 = r2
        L23b:
            if (r12 == 0) goto L245
            Ei.v r0 = r0.x()
            zi.h r2 = Fd.d.d(r0, r12, r3)
        L245:
            return r2
        L246:
            wj.k r12 = wj.k.CANNOT_COMPUTE_ERASED_BOUND
            uj.c0 r0 = (p426uj.c0) r0
            java.lang.String r0 = r0.toString()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            wj.i r12 = wj.l.c(r12, r0)
            return r12
    }
}
