package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.H f85654a;

    public G(p503yi.H r1) {
            r0 = this;
            r0.<init>()
            r0.f85654a = r1
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            dj.b r0 = p503yi.n0.f85771a
            yi.H r11 = r11.f85654a
            Ei.v r0 = r11.x()
            yi.j r0 = p503yi.n0.c(r0)
            boolean r1 = r0 instanceof p503yi.AbstractC6937j.d
            r2 = 0
            r3 = 10
            yi.E r4 = r11.f85656g
            if (r1 == 0) goto L70
            boolean r1 = r11.t()
            if (r1 == 0) goto L53
            java.lang.Class r0 = r4.g()
            java.util.List r11 = r11.getParameters()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = p042bi.p.A(r11, r3)
            r1.<init>(r2)
            java.util.Iterator r11 = r11.iterator()
        L32:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L49
            java.lang.Object r2 = r11.next()
            vi.k r2 = (p445vi.k) r2
            java.lang.String r2 = r2.getName()
            kotlin.jvm.internal.l.d(r2)
            r1.add(r2)
            goto L32
        L49:
            zi.a$a r11 = p523zi.a.EnumC0925a.POSITIONAL_CALL
            zi.a$b r2 = zi.a.b.KOTLIN
            zi.a r3 = new zi.a
            r3.<init>(r0, r1, r11, r2)
            return r3
        L53:
            yi.j$d r0 = (p503yi.AbstractC6937j.d) r0
            cj.d$b r0 = r0.f85745a
            java.lang.String r0 = r0.f37352b
            r4.getClass()
            java.lang.String r1 = "desc"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.Class r1 = r4.g()
            yi.E$b r0 = r4.v(r0, r2)
            java.util.ArrayList r0 = r0.f85650a
            java.lang.reflect.Constructor r0 = p503yi.E.x(r1, r0)
            goto Ld6
        L70:
            boolean r1 = r0 instanceof p503yi.AbstractC6937j.e
            if (r1 == 0) goto Lbd
            Ei.v r1 = r11.x()
            Ei.k r3 = r1.d()
            java.lang.String r5 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            boolean r3 = p151gj.j.d(r3)
            if (r3 == 0) goto Lb0
            boolean r3 = r1 instanceof Ei.InterfaceC1077j
            if (r3 == 0) goto Lb0
            Ei.j r1 = (Ei.InterfaceC1077j) r1
            boolean r1 = r1.a0()
            if (r1 == 0) goto Lb0
            zi.l$b r1 = new zi.l$b
            Ei.v r2 = r11.x()
            yi.j$e r0 = (p503yi.AbstractC6937j.e) r0
            cj.d$b r0 = r0.f85747a
            java.lang.String r0 = r0.f37352b
            Ei.v r11 = r11.x()
            java.util.List r11 = r11.g()
            java.lang.String r3 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r11, r3)
            r1.<init>(r2, r4, r0, r11)
            return r1
        Lb0:
            yi.j$e r0 = (p503yi.AbstractC6937j.e) r0
            cj.d$b r0 = r0.f85747a
            java.lang.String r1 = r0.f37351a
            java.lang.String r0 = r0.f37352b
            java.lang.reflect.Method r0 = r4.m(r1, r0)
            goto Ld6
        Lbd:
            boolean r1 = r0 instanceof p503yi.AbstractC6937j.c
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.reflect.Member"
            if (r1 == 0) goto Lcb
            yi.j$c r0 = (p503yi.AbstractC6937j.c) r0
            java.lang.reflect.Method r0 = r0.f85744a
            kotlin.jvm.internal.l.e(r0, r5)
            goto Ld6
        Lcb:
            boolean r1 = r0 instanceof p503yi.AbstractC6937j.b
            if (r1 == 0) goto L166
            yi.j$b r0 = (p503yi.AbstractC6937j.b) r0
            java.lang.reflect.Constructor<?> r0 = r0.f85743a
            kotlin.jvm.internal.l.e(r0, r5)
        Ld6:
            boolean r1 = r0 instanceof java.lang.reflect.Constructor
            if (r1 == 0) goto Le5
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
            Ei.v r1 = r11.x()
            zi.i r0 = r11.v(r0, r1, r2)
            goto L138
        Le5:
            boolean r1 = r0 instanceof java.lang.reflect.Method
            if (r1 == 0) goto L141
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            int r1 = r0.getModifiers()
            boolean r1 = java.lang.reflect.Modifier.isStatic(r1)
            if (r1 != 0) goto L112
            boolean r1 = r11.u()
            if (r1 == 0) goto L10c
            zi.i$g$a r1 = new zi.i$g$a
            Ei.v r3 = r11.x()
            java.lang.Object r4 = r11.f85658j
            java.lang.Object r3 = Fd.d.c(r4, r3)
            r1.<init>(r0, r3)
        L10a:
            r0 = r1
            goto L138
        L10c:
            zi.i$g$e r1 = new zi.i$g$e
            r1.<init>(r0)
            goto L10a
        L112:
            Ei.v r1 = r11.x()
            Fi.g r1 = r1.getAnnotations()
            dj.c r3 = p503yi.p0.f85781a
            Fi.b r1 = r1.x(r3)
            if (r1 == 0) goto L134
            boolean r1 = r11.u()
            if (r1 == 0) goto L12e
            zi.i$g$b r1 = new zi.i$g$b
            r1.<init>(r0)
            goto L10a
        L12e:
            zi.i$g$f r1 = new zi.i$g$f
            r1.<init>(r0)
            goto L10a
        L134:
            zi.i$g r0 = r11.w(r0, r2)
        L138:
            Ei.v r11 = r11.x()
            zi.h r11 = Fd.d.d(r11, r0, r2)
            return r11
        L141:
            yi.h0 r1 = new yi.h0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not compute caller for function: "
            r2.<init>(r3)
            Ei.v r11 = r11.x()
            r2.append(r11)
            java.lang.String r11 = " (member = "
            r2.append(r11)
            r2.append(r0)
            r11 = 41
            r2.append(r11)
            java.lang.String r11 = r2.toString()
            r1.<init>(r11)
            throw r1
        L166:
            boolean r11 = r0 instanceof p503yi.AbstractC6937j.a
            if (r11 == 0) goto L1a0
            yi.j$a r0 = (p503yi.AbstractC6937j.a) r0
            java.lang.Class r6 = r4.g()
            java.util.List<java.lang.reflect.Method> r10 = r0.f85742a
            r11 = r10
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r7 = new java.util.ArrayList
            int r0 = p042bi.p.A(r11, r3)
            r7.<init>(r0)
            java.util.Iterator r11 = r11.iterator()
        L182:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L196
            java.lang.Object r0 = r11.next()
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            java.lang.String r0 = r0.getName()
            r7.add(r0)
            goto L182
        L196:
            zi.a$a r8 = p523zi.a.EnumC0925a.POSITIONAL_CALL
            zi.a$b r9 = zi.a.b.JAVA
            zi.a r5 = new zi.a
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        L1a0:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
    }
}
