package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L {
    public static final p426uj.o0 a(p426uj.o0 r1, boolean r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.n r2 = p426uj.C6322n.a.a(r1, r2)
            if (r2 == 0) goto Lc
            return r2
        Lc:
            uj.H r2 = b(r1)
            if (r2 == 0) goto L13
            return r2
        L13:
            r2 = 0
            uj.o0 r1 = r1.L0(r2)
            return r1
    }

    public static final p426uj.H b(p426uj.o0 r7) {
            uj.Y r7 = r7.n0()
            boolean r0 = r7 instanceof p426uj.C6332y
            r1 = 0
            if (r0 == 0) goto Lc
            uj.y r7 = (p426uj.C6332y) r7
            goto Ld
        Lc:
            r7 = r1
        Ld:
            if (r7 != 0) goto L10
            goto L6e
        L10:
            java.util.LinkedHashSet<uj.z> r0 = r7.f77086b
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
            r4 = r3
        L23:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L42
            java.lang.Object r5 = r0.next()
            uj.z r5 = (p426uj.AbstractC6333z) r5
            boolean r6 = p426uj.m0.e(r5)
            if (r6 == 0) goto L3e
            uj.o0 r4 = r5.K0()
            uj.o0 r5 = a(r4, r3)
            r4 = 1
        L3e:
            r2.add(r5)
            goto L23
        L42:
            if (r4 != 0) goto L46
            r2 = r1
            goto L6c
        L46:
            uj.z r7 = r7.f77085a
            if (r7 == 0) goto L59
            boolean r0 = p426uj.m0.e(r7)
            if (r0 == 0) goto L5a
            uj.o0 r7 = r7.K0()
            uj.o0 r7 = a(r7, r3)
            goto L5a
        L59:
            r7 = r1
        L5a:
            r2.isEmpty()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>(r2)
            r0.hashCode()
            uj.y r2 = new uj.y
            r2.<init>(r0)
            r2.f77085a = r7
        L6c:
            if (r2 != 0) goto L6f
        L6e:
            return r1
        L6f:
            uj.H r7 = r2.f()
            return r7
    }

    public static final p426uj.H c(p426uj.H r1, p426uj.H r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "abbreviatedType"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = p133g1.c.l(r1)
            if (r0 == 0) goto L11
            return r1
        L11:
            uj.a r0 = new uj.a
            r0.<init>(r1, r2)
            return r0
    }
}
