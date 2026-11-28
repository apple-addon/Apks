package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class s extends Gj.r {
    public static java.lang.String j(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            Gj.z r0 = new Gj.z
            r0.<init>(r2)
            Ba.c0 r2 = new Ba.c0
            r1 = 1
            r2.<init>(r3, r1)
            Fj.x r2 = Fj.t.H(r0, r2)
            java.lang.String r3 = "\n"
            r0 = 0
            r1 = 62
            java.lang.String r2 = Fj.t.F(r2, r3, r0, r1)
            return r2
    }

    public static /* synthetic */ java.lang.String k(java.lang.String r1) {
            java.lang.String r0 = "    "
            java.lang.String r1 = j(r1, r0)
            return r1
    }

    public static java.lang.String l(java.lang.String r13) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r13, r0)
            Gj.z r0 = new Gj.z
            r0.<init>(r13)
            java.util.List r0 = Fj.t.M(r0)
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r1.iterator()
        L1a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L31
            java.lang.Object r4 = r3.next()
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            boolean r5 = Gj.A.Q(r5)
            if (r5 != 0) goto L1a
            r2.add(r4)
            goto L1a
        L31:
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L40:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L71
            java.lang.Object r4 = r2.next()
            java.lang.String r4 = (java.lang.String) r4
            int r6 = r4.length()
        L51:
            r7 = -1
            if (r5 >= r6) goto L62
            char r8 = r4.charAt(r5)
            boolean r8 = Gj.C1149a.q(r8)
            if (r8 != 0) goto L5f
            goto L63
        L5f:
            int r5 = r5 + 1
            goto L51
        L62:
            r5 = r7
        L63:
            if (r5 != r7) goto L69
            int r5 = r4.length()
        L69:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            r3.add(r4)
            goto L40
        L71:
            java.util.Iterator r2 = r3.iterator()
            boolean r3 = r2.hasNext()
            r4 = 0
            if (r3 != 0) goto L7e
            r3 = r4
            goto L98
        L7e:
            java.lang.Object r3 = r2.next()
            java.lang.Comparable r3 = (java.lang.Comparable) r3
        L84:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L98
            java.lang.Object r6 = r2.next()
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            int r7 = r3.compareTo(r6)
            if (r7 <= 0) goto L84
            r3 = r6
            goto L84
        L98:
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto La1
            int r2 = r3.intValue()
            goto La2
        La1:
            r2 = r5
        La2:
            int r13 = r13.length()
            r0.size()
            int r0 = p042bi.o.s(r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r1 = r1.iterator()
        Lb6:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Le1
            java.lang.Object r3 = r1.next()
            int r7 = r5 + 1
            if (r5 < 0) goto Ldd
            java.lang.String r3 = (java.lang.String) r3
            if (r5 == 0) goto Lca
            if (r5 != r0) goto Ld2
        Lca:
            boolean r5 = Gj.A.Q(r3)
            if (r5 == 0) goto Ld2
            r3 = r4
            goto Ld6
        Ld2:
            java.lang.String r3 = Gj.B.m0(r2, r3)
        Ld6:
            if (r3 == 0) goto Ldb
            r6.add(r3)
        Ldb:
            r5 = r7
            goto Lb6
        Ldd:
            p042bi.o.z()
            throw r4
        Le1:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r13)
            r10 = 0
            r12 = 124(0x7c, float:1.74E-43)
            java.lang.String r8 = "\n"
            r9 = 0
            r11 = 0
            p042bi.v.h0(r6, r7, r8, r9, r10, r11, r12)
            java.lang.String r13 = r7.toString()
            return r13
    }

    public static java.lang.String m(java.lang.String r12) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "|"
            boolean r1 = Gj.A.Q(r0)
            if (r1 != 0) goto L9b
            Gj.z r1 = new Gj.z
            r1.<init>(r12)
            java.util.List r1 = Fj.t.M(r1)
            int r12 = r12.length()
            r1.size()
            int r2 = p042bi.o.s(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r1.iterator()
            r4 = 0
            r5 = r4
        L2e:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L87
            java.lang.Object r6 = r1.next()
            int r7 = r5 + 1
            r8 = 0
            if (r5 < 0) goto L83
            java.lang.String r6 = (java.lang.String) r6
            if (r5 == 0) goto L43
            if (r5 != r2) goto L4a
        L43:
            boolean r5 = Gj.A.Q(r6)
            if (r5 == 0) goto L4a
            goto L7c
        L4a:
            int r5 = r6.length()
            r9 = r4
        L4f:
            r10 = -1
            if (r9 >= r5) goto L60
            char r11 = r6.charAt(r9)
            boolean r11 = Gj.C1149a.q(r11)
            if (r11 != 0) goto L5d
            goto L61
        L5d:
            int r9 = r9 + 1
            goto L4f
        L60:
            r9 = r10
        L61:
            if (r9 != r10) goto L64
            goto L78
        L64:
            boolean r5 = Gj.w.D(r6, r0, r9, r4)
            if (r5 == 0) goto L78
            int r5 = r0.length()
            int r5 = r5 + r9
            java.lang.String r8 = r6.substring(r5)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.l.f(r8, r5)
        L78:
            if (r8 == 0) goto L7b
            goto L7c
        L7b:
            r8 = r6
        L7c:
            if (r8 == 0) goto L81
            r3.add(r8)
        L81:
            r5 = r7
            goto L2e
        L83:
            p042bi.o.z()
            throw r8
        L87:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r12)
            r7 = 0
            r8 = 0
            java.lang.String r5 = "\n"
            r6 = 0
            r9 = 124(0x7c, float:1.74E-43)
            p042bi.v.h0(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r12 = r4.toString()
            return r12
        L9b:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "marginPrefix must be non-blank string."
            r12.<init>(r0)
            throw r12
    }
}
