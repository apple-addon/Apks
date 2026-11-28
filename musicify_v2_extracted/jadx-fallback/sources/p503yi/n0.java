package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p087dj.b f85771a = null;

    static {
            dj.c r0 = new dj.c
            java.lang.String r1 = "java.lang.Void"
            r0.<init>(r1)
            dj.b r1 = new dj.b
            dj.c r2 = r0.b()
            dj.d r0 = r0.f56897a
            dj.f r0 = r0.f()
            r1.<init>(r2, r0)
            p503yi.n0.f85771a = r1
            return
    }

    public static p503yi.AbstractC6937j.e a(Ei.InterfaceC1088v r4) {
            yi.j$e r0 = new yi.j$e
            cj.d$b r1 = new cj.d$b
            java.lang.String r2 = Ni.J.a(r4)
            if (r2 != 0) goto L47
            boolean r2 = r4 instanceof Ei.V
            java.lang.String r3 = "asString(...)"
            if (r2 == 0) goto L24
            Ei.b r2 = p232kj.d.k(r4)
            dj.f r2 = r2.getName()
            java.lang.String r2 = r2.e()
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r2 = Ni.A.a(r2)
            goto L47
        L24:
            boolean r2 = r4 instanceof Ei.W
            if (r2 == 0) goto L3c
            Ei.b r2 = p232kj.d.k(r4)
            dj.f r2 = r2.getName()
            java.lang.String r2 = r2.e()
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r2 = Ni.A.b(r2)
            goto L47
        L3c:
            dj.f r2 = r4.getName()
            java.lang.String r2 = r2.e()
            kotlin.jvm.internal.l.f(r2, r3)
        L47:
            r3 = 1
            java.lang.String r4 = Wi.y.a(r4, r3)
            r1.<init>(r2, r4)
            r0.<init>(r1)
            return r0
    }

    public static p503yi.AbstractC6939l b(Ei.U r6) {
            java.lang.String r0 = "possiblyOverriddenProperty"
            kotlin.jvm.internal.l.g(r6, r0)
            Ei.b r6 = p151gj.h.t(r6)
            Ei.U r6 = (Ei.U) r6
            Ei.U r1 = r6.a()
            java.lang.String r6 = "getOriginal(...)"
            kotlin.jvm.internal.l.f(r1, r6)
            boolean r6 = r1 instanceof p388sj.u
            r0 = 0
            if (r6 == 0) goto L38
            r6 = r1
            sj.u r6 = (p388sj.u) r6
            ej.h$f<Yi.m, bj.a$c> r2 = p043bj.a.f36264d
            java.lang.String r3 = "propertySignature"
            kotlin.jvm.internal.l.f(r2, r3)
            r3 = r2
            Yi.m r2 = r6.f75780c0
            java.lang.Object r3 = p021aj.e.a(r2, r3)
            bj.a$c r3 = (bj.a.c) r3
            if (r3 == 0) goto Lb6
            yi.l$c r0 = new yi.l$c
            aj.c r4 = r6.f75781d0
            aj.g r5 = r6.f75782e0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L38:
            boolean r6 = r1 instanceof Pi.f
            if (r6 == 0) goto Lb6
            r6 = r1
            Pi.f r6 = (Pi.f) r6
            Ei.b0 r2 = r6.h()
            boolean r3 = r2 instanceof Ti.a
            if (r3 == 0) goto L4a
            Ti.a r2 = (Ti.a) r2
            goto L4b
        L4a:
            r2 = r0
        L4b:
            if (r2 == 0) goto L52
            Ki.x r2 = r2.a()
            goto L53
        L52:
            r2 = r0
        L53:
            boolean r3 = r2 instanceof Ki.z
            if (r3 == 0) goto L61
            yi.l$a r6 = new yi.l$a
            Ki.z r2 = (Ki.z) r2
            java.lang.reflect.Field r0 = r2.f11266a
            r6.<init>(r0)
            return r6
        L61:
            boolean r3 = r2 instanceof Ki.C
            if (r3 == 0) goto L95
            yi.l$b r1 = new yi.l$b
            Ki.C r2 = (Ki.C) r2
            java.lang.reflect.Method r2 = r2.f11214a
            Hi.V r6 = r6.f6441Z
            if (r6 == 0) goto L74
            Ei.b0 r6 = r6.h()
            goto L75
        L74:
            r6 = r0
        L75:
            boolean r3 = r6 instanceof Ti.a
            if (r3 == 0) goto L7c
            Ti.a r6 = (Ti.a) r6
            goto L7d
        L7c:
            r6 = r0
        L7d:
            if (r6 == 0) goto L84
            Ki.x r6 = r6.a()
            goto L85
        L84:
            r6 = r0
        L85:
            boolean r3 = r6 instanceof Ki.C
            if (r3 == 0) goto L8c
            Ki.C r6 = (Ki.C) r6
            goto L8d
        L8c:
            r6 = r0
        L8d:
            if (r6 == 0) goto L91
            java.lang.reflect.Method r0 = r6.f11214a
        L91:
            r1.<init>(r2, r0)
            return r1
        L95:
            yi.h0 r6 = new yi.h0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Incorrect resolution sequence for Java field "
            r0.<init>(r3)
            r0.append(r1)
            java.lang.String r1 = " (source = "
            r0.append(r1)
            r0.append(r2)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        Lb6:
            Hi.U r6 = r1.getGetter()
            kotlin.jvm.internal.l.d(r6)
            yi.j$e r6 = a(r6)
            Ei.W r1 = r1.e()
            if (r1 == 0) goto Lcb
            yi.j$e r0 = a(r1)
        Lcb:
            yi.l$d r1 = new yi.l$d
            r1.<init>(r6, r0)
            return r1
    }

    public static p503yi.AbstractC6937j c(Ei.InterfaceC1088v r8) {
            java.lang.String r0 = "possiblySubstitutedFunction"
            kotlin.jvm.internal.l.g(r8, r0)
            Ei.b r0 = p151gj.h.t(r8)
            Ei.v r0 = (Ei.InterfaceC1088v) r0
            Ei.v r0 = r0.a()
            java.lang.String r1 = "getOriginal(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r1 = r0 instanceof p388sj.b
            if (r1 == 0) goto L136
            r1 = r0
            sj.p r1 = (p388sj.p) r1
            ej.p r2 = r1.d0()
            boolean r3 = r2 instanceof Yi.h
            if (r3 == 0) goto L3c
            ej.f r3 = p065cj.h.f37361a
            r3 = r2
            Yi.h r3 = (Yi.h) r3
            aj.c r4 = r1.I()
            aj.g r5 = r1.G()
            cj.d$b r3 = p065cj.h.c(r3, r4, r5)
            if (r3 == 0) goto L3c
            yi.j$e r8 = new yi.j$e
            r8.<init>(r3)
            return r8
        L3c:
            boolean r3 = r2 instanceof Yi.c
            if (r3 == 0) goto L131
            ej.f r3 = p065cj.h.f37361a
            Yi.c r2 = (Yi.c) r2
            aj.c r3 = r1.I()
            aj.g r1 = r1.G()
            cj.d$b r1 = p065cj.h.a(r2, r3, r1)
            if (r1 == 0) goto L131
            Ei.k r0 = r8.d()
            java.lang.String r2 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            boolean r0 = p151gj.j.b(r0)
            if (r0 == 0) goto L67
            yi.j$e r8 = new yi.j$e
            r8.<init>(r1)
            return r8
        L67:
            Ei.k r0 = r8.d()
            kotlin.jvm.internal.l.f(r0, r2)
            boolean r0 = p151gj.j.d(r0)
            if (r0 == 0) goto L12b
            Ei.j r8 = (Ei.InterfaceC1077j) r8
            boolean r0 = r8.a0()
            r2 = 0
            java.lang.String r3 = ")V"
            java.lang.String r4 = "constructor-impl"
            java.lang.String r5 = "Invalid signature: "
            java.lang.String r6 = r1.f37351a
            java.lang.String r7 = r1.f37352b
            if (r0 == 0) goto Laa
            boolean r8 = kotlin.jvm.internal.l.c(r6, r4)
            if (r8 == 0) goto L94
            boolean r8 = Gj.w.x(r7, r3, r2)
            if (r8 == 0) goto L94
            goto Lf9
        L94:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r5)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        Laa:
            boolean r0 = kotlin.jvm.internal.l.c(r6, r4)
            if (r0 == 0) goto L115
            Ei.e r8 = r8.b0()
            java.lang.String r0 = "getConstructedClass(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            dj.b r8 = p232kj.d.f(r8)
            kotlin.jvm.internal.l.d(r8)
            java.lang.String r8 = r8.b()
            java.lang.String r8 = p065cj.b.b(r8)
            boolean r0 = Gj.w.x(r7, r3, r2)
            if (r0 == 0) goto Lf3
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "V"
            java.lang.String r1 = Gj.A.W(r7, r1)
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "desc"
            kotlin.jvm.internal.l.g(r8, r0)
            cj.d$b r1 = new cj.d$b
            r1.<init>(r6, r8)
            goto Lf9
        Lf3:
            boolean r8 = Gj.w.x(r7, r8, r2)
            if (r8 == 0) goto Lff
        Lf9:
            yi.j$e r8 = new yi.j$e
            r8.<init>(r1)
            return r8
        Lff:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r5)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        L115:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r5)
            r8.append(r1)
            java.lang.String r8 = r8.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        L12b:
            yi.j$d r8 = new yi.j$d
            r8.<init>(r1)
            return r8
        L131:
            yi.j$e r8 = a(r0)
            return r8
        L136:
            boolean r8 = r0 instanceof Pi.e
            r1 = 0
            if (r8 == 0) goto L179
            r8 = r0
            Pi.e r8 = (Pi.e) r8
            Ei.b0 r8 = r8.h()
            boolean r2 = r8 instanceof Ti.a
            if (r2 == 0) goto L149
            Ti.a r8 = (Ti.a) r8
            goto L14a
        L149:
            r8 = r1
        L14a:
            if (r8 == 0) goto L151
            Ki.x r8 = r8.a()
            goto L152
        L151:
            r8 = r1
        L152:
            boolean r2 = r8 instanceof Ki.C
            if (r2 == 0) goto L159
            r1 = r8
            Ki.C r1 = (Ki.C) r1
        L159:
            if (r1 == 0) goto L165
            java.lang.reflect.Method r8 = r1.f11214a
            if (r8 == 0) goto L165
            yi.j$c r0 = new yi.j$c
            r0.<init>(r8)
            return r0
        L165:
            yi.h0 r8 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Incorrect resolution sequence for Java method "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r8.<init>(r0)
            throw r8
        L179:
            boolean r8 = r0 instanceof Pi.b
            r2 = 41
            java.lang.String r3 = " ("
            if (r8 == 0) goto L1d8
            r8 = r0
            Pi.b r8 = (Pi.b) r8
            Ei.b0 r8 = r8.h()
            boolean r4 = r8 instanceof Ti.a
            if (r4 == 0) goto L18f
            Ti.a r8 = (Ti.a) r8
            goto L190
        L18f:
            r8 = r1
        L190:
            if (r8 == 0) goto L196
            Ki.x r1 = r8.a()
        L196:
            boolean r8 = r1 instanceof Ki.w
            if (r8 == 0) goto L1a4
            yi.j$b r8 = new yi.j$b
            Ki.w r1 = (Ki.w) r1
            java.lang.reflect.Constructor<?> r0 = r1.f11264a
            r8.<init>(r0)
            return r8
        L1a4:
            boolean r8 = r1 instanceof Ki.t
            if (r8 == 0) goto L1bb
            r8 = r1
            Ki.t r8 = (Ki.t) r8
            java.lang.Class<?> r4 = r8.f11260a
            boolean r4 = r4.isAnnotation()
            if (r4 == 0) goto L1bb
            yi.j$a r0 = new yi.j$a
            java.lang.Class<?> r8 = r8.f11260a
            r0.<init>(r8)
            return r0
        L1bb:
            yi.h0 r8 = new yi.h0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Incorrect resolution sequence for Java constructor "
            r4.<init>(r5)
            r4.append(r0)
            r4.append(r3)
            r4.append(r1)
            r4.append(r2)
            java.lang.String r0 = r4.toString()
            r8.<init>(r0)
            throw r8
        L1d8:
            dj.f r8 = r0.getName()
            dj.f r1 = Bi.s.f1479c
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L1eb
            boolean r8 = p151gj.g.k(r0)
            if (r8 == 0) goto L1eb
            goto L214
        L1eb:
            dj.f r8 = r0.getName()
            dj.f r1 = Bi.s.f1477a
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L1fe
            boolean r8 = p151gj.g.k(r0)
            if (r8 == 0) goto L1fe
            goto L214
        L1fe:
            dj.f r8 = r0.getName()
            dj.f r1 = Di.a.f2899e
            boolean r8 = kotlin.jvm.internal.l.c(r8, r1)
            if (r8 == 0) goto L219
            java.util.List r8 = r0.g()
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L219
        L214:
            yi.j$e r8 = a(r0)
            return r8
        L219:
            yi.h0 r8 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "Unknown origin of "
            r1.<init>(r4)
            r1.append(r0)
            r1.append(r3)
            java.lang.Class r0 = r0.getClass()
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = r1.toString()
            r8.<init>(r0)
            throw r8
    }
}
