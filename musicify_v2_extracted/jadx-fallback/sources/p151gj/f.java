package p151gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p151gj.f f58873a = null;

    static {
            gj.f r0 = new gj.f
            r0.<init>()
            p151gj.f.f58873a = r0
            return
    }

    public static Ei.b0 c(Ei.InterfaceC1068a r3) {
        L0:
            boolean r0 = r3 instanceof Ei.InterfaceC1069b
            if (r0 == 0) goto L26
            r0 = r3
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            Ei.b$a r1 = r0.getKind()
            Ei.b$a r2 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            if (r1 == r2) goto L10
            goto L26
        L10:
            java.util.Collection r3 = r0.k()
            java.lang.String r0 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object r3 = p042bi.v.A0(r3)
            Ei.b r3 = (Ei.InterfaceC1069b) r3
            if (r3 == 0) goto L24
            goto L0
        L24:
            r3 = 0
            return r3
        L26:
            Ei.b0 r3 = r3.h()
            return r3
    }

    public final boolean a(Ei.InterfaceC1078k r7, Ei.InterfaceC1078k r8, boolean r9) {
            r6 = this;
            boolean r0 = r7 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L19
            boolean r0 = r8 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L19
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            Ei.e r8 = (Ei.InterfaceC1072e) r8
            uj.Y r6 = r7.i()
            uj.Y r7 = r8.i()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            return r6
        L19:
            boolean r0 = r7 instanceof Ei.g0
            if (r0 == 0) goto L2c
            boolean r0 = r8 instanceof Ei.g0
            if (r0 == 0) goto L2c
            Ei.g0 r7 = (Ei.g0) r7
            Ei.g0 r8 = (Ei.g0) r8
            gj.d r0 = p151gj.d.f58869a
            boolean r6 = r6.b(r7, r8, r9, r0)
            return r6
        L2c:
            boolean r0 = r7 instanceof Ei.InterfaceC1068a
            if (r0 == 0) goto Le9
            boolean r0 = r8 instanceof Ei.InterfaceC1068a
            if (r0 == 0) goto Le9
            Ei.a r7 = (Ei.InterfaceC1068a) r7
            Ei.a r8 = (Ei.InterfaceC1068a) r8
            vj.g$a r0 = vj.g.a.f77905a
            java.lang.String r1 = "a"
            kotlin.jvm.internal.l.g(r7, r1)
            java.lang.String r1 = "b"
            kotlin.jvm.internal.l.g(r8, r1)
            java.lang.String r1 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r0, r1)
            boolean r1 = r7.equals(r8)
            r2 = 1
            if (r1 == 0) goto L52
            goto Le7
        L52:
            dj.f r1 = r7.getName()
            dj.f r3 = r8.getName()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            r3 = 0
            if (r1 != 0) goto L63
            goto Le8
        L63:
            boolean r1 = r7 instanceof Ei.A
            if (r1 == 0) goto L7d
            boolean r1 = r8 instanceof Ei.A
            if (r1 == 0) goto L7d
            r1 = r7
            Ei.A r1 = (Ei.A) r1
            boolean r1 = r1.h0()
            r4 = r8
            Ei.A r4 = (Ei.A) r4
            boolean r4 = r4.h0()
            if (r1 == r4) goto L7d
            goto Le8
        L7d:
            Ei.k r1 = r7.d()
            Ei.k r4 = r8.d()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L9d
            if (r9 != 0) goto L8e
            goto Le8
        L8e:
            Ei.b0 r1 = c(r7)
            Ei.b0 r4 = c(r8)
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 != 0) goto L9d
            goto Le8
        L9d:
            boolean r1 = p151gj.h.o(r7)
            if (r1 != 0) goto Le8
            boolean r1 = p151gj.h.o(r8)
            if (r1 == 0) goto Laa
            goto Le8
        Laa:
            Ei.k r1 = r7.d()
            Ei.k r4 = r8.d()
            boolean r5 = r1 instanceof Ei.InterfaceC1069b
            if (r5 != 0) goto Lc0
            boolean r5 = r4 instanceof Ei.InterfaceC1069b
            if (r5 == 0) goto Lbb
            goto Lc0
        Lbb:
            boolean r6 = r6.a(r1, r4, r9)
            goto Lc1
        Lc0:
            r6 = r3
        Lc1:
            if (r6 != 0) goto Lc4
            goto Le8
        Lc4:
            gj.e r6 = new gj.e
            r6.<init>(r7, r8, r9)
            gj.l r9 = new gj.l
            vj.e$a r1 = vj.e.a.f77904b
            r9.<init>(r6, r0, r1)
            r6 = 0
            gj.l$c r0 = r9.m(r7, r8, r6, r2)
            gj.l$c$a r0 = r0.b()
            gj.l$c$a r1 = gj.l.c.a.OVERRIDABLE
            if (r0 != r1) goto Le8
            gj.l$c r6 = r9.m(r8, r7, r6, r2)
            gj.l$c$a r6 = r6.b()
            if (r6 != r1) goto Le8
        Le7:
            return r2
        Le8:
            return r3
        Le9:
            boolean r6 = r7 instanceof Ei.I
            if (r6 == 0) goto L102
            boolean r6 = r8 instanceof Ei.I
            if (r6 == 0) goto L102
            Ei.I r7 = (Ei.I) r7
            dj.c r6 = r7.c()
            Ei.I r8 = (Ei.I) r8
            dj.c r7 = r8.c()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            return r6
        L102:
            boolean r6 = kotlin.jvm.internal.l.c(r7, r8)
            return r6
    }

    public final boolean b(Ei.g0 r4, Ei.g0 r5, boolean r6, p308oi.p<? super Ei.InterfaceC1078k, ? super Ei.InterfaceC1078k, java.lang.Boolean> r7) {
            r3 = this;
            java.lang.String r0 = "a"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "b"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r4.equals(r5)
            if (r0 == 0) goto L11
            goto L4d
        L11:
            Ei.k r0 = r4.d()
            Ei.k r1 = r5.d()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L20
            goto L4f
        L20:
            Ei.k r0 = r4.d()
            Ei.k r1 = r5.d()
            boolean r2 = r0 instanceof Ei.InterfaceC1069b
            if (r2 != 0) goto L36
            boolean r2 = r1 instanceof Ei.InterfaceC1069b
            if (r2 == 0) goto L31
            goto L36
        L31:
            boolean r3 = r3.a(r0, r1, r6)
            goto L40
        L36:
            java.lang.Object r3 = r7.invoke(r0, r1)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
        L40:
            if (r3 != 0) goto L43
            goto L4f
        L43:
            int r3 = r4.getIndex()
            int r4 = r5.getIndex()
            if (r3 != r4) goto L4f
        L4d:
            r3 = 1
            return r3
        L4f:
            r3 = 0
            return r3
    }
}
