package p288nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f66143b;

    public /* synthetic */ r(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f66142a = r2
            r0.f66143b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r9.f66143b
            int r9 = r9.f66142a
            switch(r9) {
                case 0: goto L183;
                case 1: goto Lde;
                default: goto L9;
            }
        L9:
            dj.b r9 = p503yi.n0.f85771a
            yi.a0 r2 = (p503yi.a0) r2
            Ei.U r9 = r2.x()
            yi.l r9 = p503yi.n0.b(r9)
            boolean r3 = r9 instanceof p503yi.AbstractC6939l.c
            if (r3 == 0) goto Lc5
            yi.l$c r9 = (p503yi.AbstractC6939l.c) r9
            ej.f r3 = p065cj.h.f37361a
            Yi.m r3 = r9.f85759b
            aj.c r4 = r9.f85761d
            aj.g r5 = r9.f85762e
            cj.d$a r4 = p065cj.h.b(r3, r4, r5, r0)
            if (r4 == 0) goto Ld7
            Ei.U r9 = r9.f85758a
            r5 = 0
            if (r9 == 0) goto Lc1
            Ei.b$a r6 = r9.getKind()
            Ei.b$a r7 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            if (r6 != r7) goto L38
        L36:
            r0 = r5
            goto L8d
        L38:
            Ei.k r6 = r9.d()
            if (r6 == 0) goto Lbd
            boolean r7 = p151gj.h.l(r6)
            if (r7 == 0) goto L63
            Ei.k r7 = r6.d()
            Ei.f r8 = Ei.EnumC1073f.CLASS
            boolean r8 = p151gj.h.n(r7, r8)
            if (r8 != 0) goto L58
            Ei.f r8 = Ei.EnumC1073f.ENUM_CLASS
            boolean r7 = p151gj.h.n(r7, r8)
            if (r7 == 0) goto L63
        L58:
            Ei.e r6 = (Ei.InterfaceC1072e) r6
            java.util.LinkedHashSet r7 = Bi.d.f1451a
            boolean r6 = Bi.e.i(r6)
            if (r6 != 0) goto L63
            goto L8d
        L63:
            Ei.k r6 = r9.d()
            boolean r6 = p151gj.h.l(r6)
            if (r6 == 0) goto L36
            Hi.A r6 = r9.v0()
            if (r6 == 0) goto L81
            Fi.g r6 = r6.getAnnotations()
            dj.c r7 = Ni.A.f13451a
            boolean r6 = r6.c0(r7)
            if (r6 == 0) goto L81
            r6 = r0
            goto L8b
        L81:
            Fi.g r6 = r9.getAnnotations()
            dj.c r7 = Ni.A.f13451a
            boolean r6 = r6.c0(r7)
        L8b:
            if (r6 == 0) goto L36
        L8d:
            yi.E r2 = r2.f85705g
            if (r0 != 0) goto Lac
            boolean r0 = p065cj.h.d(r3)
            if (r0 == 0) goto L98
            goto Lac
        L98:
            Ei.k r9 = r9.d()
            boolean r0 = r9 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto La7
            Ei.e r9 = (Ei.InterfaceC1072e) r9
            java.lang.Class r9 = p503yi.p0.k(r9)
            goto Lb4
        La7:
            java.lang.Class r9 = r2.g()
            goto Lb4
        Lac:
            java.lang.Class r9 = r2.g()
            java.lang.Class r9 = r9.getEnclosingClass()
        Lb4:
            if (r9 == 0) goto Ld7
            java.lang.String r0 = r4.f37349a     // Catch: java.lang.NoSuchFieldException -> Ld7
            java.lang.reflect.Field r1 = r9.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> Ld7
            goto Ld7
        Lbd:
            Ni.C1685k.a(r0)
            throw r1
        Lc1:
            Ni.C1685k.a(r5)
            throw r1
        Lc5:
            boolean r0 = r9 instanceof p503yi.AbstractC6939l.a
            if (r0 == 0) goto Lce
            yi.l$a r9 = (p503yi.AbstractC6939l.a) r9
            java.lang.reflect.Field r1 = r9.f85755a
            goto Ld7
        Lce:
            boolean r0 = r9 instanceof p503yi.AbstractC6939l.b
            if (r0 == 0) goto Ld3
            goto Ld7
        Ld3:
            boolean r9 = r9 instanceof p503yi.AbstractC6939l.d
            if (r9 == 0) goto Ld8
        Ld7:
            return r1
        Ld8:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        Lde:
            r3 = r2
            sj.j r3 = (p388sj.j) r3
            Ei.f r9 = r3.l
            boolean r9 = r9.a()
            if (r9 == 0) goto L14a
            Ei.b0$a r8 = Ei.b0.f3431a
            gj.g$a r2 = new gj.g$a
            Fi.g$a$a r5 = Fi.g.a.f4448a
            Ei.b$a r7 = Ei.InterfaceC1069b.a.DECLARATION
            r4 = 0
            r6 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.util.List r9 = java.util.Collections.EMPTY_LIST
            int r0 = p151gj.h.f58874a
            Ei.f r0 = Ei.EnumC1073f.ENUM_CLASS
            Ei.f r4 = r3.l
            if (r4 == r0) goto L134
            boolean r0 = r4.a()
            if (r0 == 0) goto L107
            goto L134
        L107:
            boolean r0 = p151gj.h.q(r3)
            if (r0 == 0) goto L118
            Ei.q$d r0 = Ei.C1084q.f3452a
            if (r0 == 0) goto L112
            goto L138
        L112:
            r9 = 51
            p151gj.h.a(r9)
            throw r1
        L118:
            boolean r0 = p151gj.h.k(r3)
            if (r0 == 0) goto L129
            Ei.q$h r0 = Ei.C1084q.l
            if (r0 == 0) goto L123
            goto L138
        L123:
            r9 = 52
            p151gj.h.a(r9)
            throw r1
        L129:
            Ei.q$h r0 = Ei.C1084q.f3456e
            if (r0 == 0) goto L12e
            goto L138
        L12e:
            r9 = 53
            p151gj.h.a(r9)
            throw r1
        L134:
            Ei.q$d r0 = Ei.C1084q.f3452a
            if (r0 == 0) goto L144
        L138:
            r2.Y0(r9, r0)
            uj.H r9 = r3.m()
            r2.V0(r9)
            r1 = r2
            goto L182
        L144:
            r9 = 49
            p151gj.h.a(r9)
            throw r1
        L14a:
            Yi.b r9 = r3.f75733e
            java.util.List<Yi.c> r9 = r9.f27040M
            java.lang.String r2 = "getConstructorList(...)"
            kotlin.jvm.internal.l.f(r9, r2)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r9 = r9.iterator()
        L159:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L175
            java.lang.Object r2 = r9.next()
            r4 = r2
            Yi.c r4 = (Yi.c) r4
            aj.b$a r5 = p021aj.b.f29162n
            int r4 = r4.f27099d
            java.lang.Boolean r4 = r5.c(r4)
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L159
            goto L176
        L175:
            r2 = r1
        L176:
            Yi.c r2 = (Yi.c) r2
            if (r2 == 0) goto L182
            qj.n r9 = r3.f75739x
            qj.E r9 = r9.f74469i
            sj.c r1 = r9.d(r2, r0)
        L182:
            return r1
        L183:
            nj.s r2 = (p288nj.s) r2
            nj.l r9 = r2.f66144b
            r0 = 3
            java.util.Collection r9 = nj.o.a.a(r9, r1, r0)
            java.util.Collection r9 = r2.i(r9)
            return r9
    }
}
