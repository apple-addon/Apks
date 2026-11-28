package Ei;

/* JADX INFO: renamed from: Ei.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1087u {

    /* JADX INFO: renamed from: Ei.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ei.C1087u.a f3473a = null;

        static {
                Ei.u$a r0 = new Ei.u$a
                java.lang.String r1 = "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;"
                r2 = 0
                java.lang.Class<dj.b> r3 = p087dj.b.class
                java.lang.String r4 = "outerClassId"
                r0.<init>(r3, r4, r1, r2)
                Ei.C1087u.a.f3473a = r0
                return
        }

        @Override // kotlin.jvm.internal.x, p445vi.n
        public final java.lang.Object get(java.lang.Object r1) {
                r0 = this;
                dj.b r1 = (p087dj.b) r1
                dj.b r0 = r1.e()
                return r0
        }
    }

    public static final Ei.InterfaceC1072e a(Ei.D r1, p087dj.b r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.h r1 = b(r1, r2)
            boolean r2 = r1 instanceof Ei.InterfaceC1072e
            if (r2 == 0) goto L15
            Ei.e r1 = (Ei.InterfaceC1072e) r1
            return r1
        L15:
            r1 = 0
            return r1
    }

    public static final Ei.InterfaceC1075h b(Ei.D r7, p087dj.b r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r8, r0)
            Ei.C r0 = p151gj.r.f58890a
            java.lang.Object r0 = r7.i0(r0)
            gj.q r0 = (p151gj.q) r0
            r1 = 0
            if (r0 == 0) goto L1a
            Ei.D r0 = r0.a()
            goto L1b
        L1a:
            r0 = r1
        L1b:
            r2 = 1
            dj.c r3 = r8.f56894b
            dj.c r8 = r8.f56893a
            if (r0 != 0) goto L7b
            Ei.P r7 = r7.o0(r8)
            dj.d r8 = r3.f56897a
            r8.getClass()
            java.util.List r8 = p087dj.d.e(r8)
            nj.l r7 = r7.l()
            java.lang.Object r0 = p042bi.v.b0(r8)
            dj.f r0 = (p087dj.f) r0
            Mi.c r3 = Mi.c.FROM_DESERIALIZATION
            nj.a r7 = (p288nj.a) r7
            Ei.h r7 = r7.g(r0, r3)
            if (r7 != 0) goto L45
            goto L12a
        L45:
            int r0 = r8.size()
            java.util.List r8 = r8.subList(r2, r0)
            java.util.Iterator r8 = r8.iterator()
        L51:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r8.next()
            dj.f r0 = (p087dj.f) r0
            boolean r2 = r7 instanceof Ei.InterfaceC1072e
            if (r2 != 0) goto L63
            goto L12a
        L63:
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            nj.l r7 = r7.S()
            Mi.c r2 = Mi.c.FROM_DESERIALIZATION
            Ei.h r7 = r7.g(r0, r2)
            boolean r0 = r7 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L76
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            goto L77
        L76:
            r7 = r1
        L77:
            if (r7 == 0) goto L12a
            goto L51
        L7a:
            return r7
        L7b:
            Ei.P r0 = r0.o0(r8)
            dj.d r4 = r3.f56897a
            r4.getClass()
            java.util.List r4 = p087dj.d.e(r4)
            nj.l r0 = r0.l()
            java.lang.Object r5 = p042bi.v.b0(r4)
            dj.f r5 = (p087dj.f) r5
            Mi.c r6 = Mi.c.FROM_DESERIALIZATION
            nj.a r0 = (p288nj.a) r0
            Ei.h r0 = r0.g(r5, r6)
            if (r0 != 0) goto L9e
        L9c:
            r0 = r1
            goto Ld2
        L9e:
            int r5 = r4.size()
            java.util.List r4 = r4.subList(r2, r5)
            java.util.Iterator r4 = r4.iterator()
        Laa:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Ld2
            java.lang.Object r5 = r4.next()
            dj.f r5 = (p087dj.f) r5
            boolean r6 = r0 instanceof Ei.InterfaceC1072e
            if (r6 != 0) goto Lbb
            goto L9c
        Lbb:
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            nj.l r0 = r0.S()
            Mi.c r6 = Mi.c.FROM_DESERIALIZATION
            Ei.h r0 = r0.g(r5, r6)
            boolean r5 = r0 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto Lce
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            goto Lcf
        Lce:
            r0 = r1
        Lcf:
            if (r0 == 0) goto L9c
            goto Laa
        Ld2:
            if (r0 != 0) goto L12c
            Ei.P r7 = r7.o0(r8)
            dj.d r8 = r3.f56897a
            r8.getClass()
            java.util.List r8 = p087dj.d.e(r8)
            nj.l r7 = r7.l()
            java.lang.Object r0 = p042bi.v.b0(r8)
            dj.f r0 = (p087dj.f) r0
            Mi.c r3 = Mi.c.FROM_DESERIALIZATION
            nj.a r7 = (p288nj.a) r7
            Ei.h r7 = r7.g(r0, r3)
            if (r7 != 0) goto Lf6
            goto L12a
        Lf6:
            int r0 = r8.size()
            java.util.List r8 = r8.subList(r2, r0)
            java.util.Iterator r8 = r8.iterator()
        L102:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L12b
            java.lang.Object r0 = r8.next()
            dj.f r0 = (p087dj.f) r0
            boolean r2 = r7 instanceof Ei.InterfaceC1072e
            if (r2 != 0) goto L113
            goto L12a
        L113:
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            nj.l r7 = r7.S()
            Mi.c r2 = Mi.c.FROM_DESERIALIZATION
            Ei.h r7 = r7.g(r0, r2)
            boolean r0 = r7 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L126
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            goto L127
        L126:
            r7 = r1
        L127:
            if (r7 == 0) goto L12a
            goto L102
        L12a:
            return r1
        L12b:
            return r7
        L12c:
            return r0
    }

    public static final Ei.InterfaceC1072e c(Ei.D r1, p087dj.b r2, Ei.H r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "classId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "notFoundClasses"
            kotlin.jvm.internal.l.g(r3, r0)
            Ei.e r1 = a(r1, r2)
            if (r1 == 0) goto L16
            return r1
        L16:
            Ei.u$a r1 = Ei.C1087u.a.f3473a
            Fj.i r1 = Fj.p.x(r1, r2)
            Ei.t r0 = Ei.C1086t.f3472a
            Fj.x r1 = Fj.t.H(r1, r0)
            java.util.List r1 = Fj.t.M(r1)
            Ei.e r1 = r3.a(r2, r1)
            return r1
    }
}
