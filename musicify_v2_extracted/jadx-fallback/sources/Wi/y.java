package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y {
    public static java.lang.String a(Ei.InterfaceC1088v r6, int r7) {
            r0 = 1
            r1 = r7 & 1
            r2 = 0
            if (r1 == 0) goto L8
            r1 = r0
            goto L9
        L8:
            r1 = r2
        L9:
            r7 = r7 & 2
            if (r7 == 0) goto Le
            goto Lf
        Le:
            r0 = r2
        Lf:
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.l.g(r6, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            if (r0 == 0) goto L32
            boolean r0 = r6 instanceof Ei.InterfaceC1077j
            if (r0 == 0) goto L22
            java.lang.String r0 = "<init>"
            goto L2f
        L22:
            dj.f r0 = r6.getName()
            java.lang.String r0 = r0.e()
            java.lang.String r2 = "asString(...)"
            kotlin.jvm.internal.l.f(r0, r2)
        L2f:
            r7.append(r0)
        L32:
            java.lang.String r0 = "("
            r7.append(r0)
            Ei.X r0 = r6.O()
            Dj.c r2 = Dj.c.f2977a
            java.lang.String r3 = "getType(...)"
            if (r0 == 0) goto L53
            uj.z r0 = r0.getType()
            kotlin.jvm.internal.l.f(r0, r3)
            Wi.D r4 = Wi.D.f25070k
            java.lang.Object r0 = Bd.c.m(r0, r4, r2)
            Wi.q r0 = (Wi.q) r0
            r7.append(r0)
        L53:
            java.util.List r0 = r6.g()
            java.util.Iterator r0 = r0.iterator()
        L5b:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L7a
            java.lang.Object r4 = r0.next()
            Ei.n0 r4 = (Ei.n0) r4
            uj.z r4 = r4.getType()
            kotlin.jvm.internal.l.f(r4, r3)
            Wi.D r5 = Wi.D.f25070k
            java.lang.Object r4 = Bd.c.m(r4, r5, r2)
            Wi.q r4 = (Wi.q) r4
            r7.append(r4)
            goto L5b
        L7a:
            java.lang.String r0 = ")"
            r7.append(r0)
            if (r1 == 0) goto Lc0
            boolean r0 = r6 instanceof Ei.InterfaceC1077j
            if (r0 == 0) goto L86
            goto La8
        L86:
            uj.z r0 = r6.getReturnType()
            kotlin.jvm.internal.l.d(r0)
            dj.f r1 = Bi.m.f1460e
            dj.d r1 = Bi.s.a.f1525d
            boolean r0 = Bi.m.E(r0, r1)
            if (r0 == 0) goto Lae
            uj.z r0 = r6.getReturnType()
            kotlin.jvm.internal.l.d(r0)
            boolean r0 = p426uj.m0.e(r0)
            if (r0 != 0) goto Lae
            boolean r0 = r6 instanceof Ei.V
            if (r0 != 0) goto Lae
        La8:
            java.lang.String r6 = "V"
            r7.append(r6)
            goto Lc0
        Lae:
            uj.z r6 = r6.getReturnType()
            kotlin.jvm.internal.l.d(r6)
            Wi.D r0 = Wi.D.f25070k
            java.lang.Object r6 = Bd.c.m(r6, r0, r2)
            Wi.q r6 = (Wi.q) r6
            r7.append(r6)
        Lc0:
            java.lang.String r6 = r7.toString()
            return r6
    }

    public static final java.lang.String b(Ei.InterfaceC1068a r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = p151gj.h.o(r3)
            r1 = 0
            if (r0 == 0) goto Ld
            goto L33
        Ld:
            Ei.k r0 = r3.d()
            boolean r2 = r0 instanceof Ei.InterfaceC1072e
            if (r2 == 0) goto L18
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 != 0) goto L1c
            goto L33
        L1c:
            dj.f r2 = r0.getName()
            boolean r2 = r2.f56906b
            if (r2 == 0) goto L25
            goto L33
        L25:
            Ei.a r3 = r3.a()
            boolean r2 = r3 instanceof Ei.a0
            if (r2 == 0) goto L30
            Ei.a0 r3 = (Ei.a0) r3
            goto L31
        L30:
            r3 = r1
        L31:
            if (r3 != 0) goto L34
        L33:
            return r1
        L34:
            r1 = 3
            java.lang.String r3 = a(r3, r1)
            java.lang.String r3 = com.apple.android.music.library3.librarypin.p.p(r0, r3)
            return r3
    }
}
