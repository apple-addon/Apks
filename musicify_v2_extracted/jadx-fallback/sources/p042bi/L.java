package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends G.b {
    public static java.util.HashSet p(java.lang.Object... r2) {
            java.util.HashSet r0 = new java.util.HashSet
            int r1 = r2.length
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            p042bi.n.h0(r2, r0)
            return r0
    }

    public static java.util.LinkedHashSet q(java.lang.Object... r2) {
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            int r1 = r2.length
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            p042bi.n.h0(r2, r0)
            return r0
    }

    public static java.util.LinkedHashSet r(java.util.Set r6, java.lang.Object r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            int r1 = r6.size()
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r1 = 0
            r2 = r1
        L1a:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L35
            java.lang.Object r3 = r6.next()
            r4 = 1
            if (r2 != 0) goto L2f
            boolean r5 = kotlin.jvm.internal.l.c(r3, r7)
            if (r5 == 0) goto L2f
            r2 = r4
            r4 = r1
        L2f:
            if (r4 == 0) goto L1a
            r0.add(r3)
            goto L1a
        L35:
            return r0
    }

    public static java.util.Set s(java.util.Set r3, java.lang.Iterable r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Collection r4 = p042bi.s.G(r4)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L16
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r3 = p042bi.v.R0(r3)
            return r3
        L16:
            boolean r0 = r4 instanceof java.util.Set
            if (r0 == 0) goto L3d
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L25:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r3.next()
            r2 = r4
            java.util.Set r2 = (java.util.Set) r2
            boolean r2 = r2.contains(r1)
            if (r2 != 0) goto L25
            r0.add(r1)
            goto L25
        L3c:
            return r0
        L3d:
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            java.util.Collection r3 = (java.util.Collection) r3
            r0.<init>(r3)
            r0.removeAll(r4)
            return r0
    }

    public static java.util.Set t(java.lang.Object... r2) {
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            int r1 = r2.length
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            p042bi.n.h0(r2, r0)
            return r0
    }

    public static java.util.LinkedHashSet u(java.util.Set r2, java.lang.Iterable r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L1a
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L1b
        L1a:
            r0 = 0
        L1b:
            if (r0 == 0) goto L27
            int r0 = r0.intValue()
            int r1 = r2.size()
            int r1 = r1 + r0
            goto L2d
        L27:
            int r0 = r2.size()
            int r1 = r0 * 2
        L2d:
            int r0 = p042bi.G.n(r1)
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>(r0)
            java.util.Collection r2 = (java.util.Collection) r2
            r1.addAll(r2)
            p042bi.s.D(r3, r1)
            return r1
    }

    public static java.util.LinkedHashSet v(java.util.Set r2, java.lang.Object r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            int r1 = r2.size()
            int r1 = r1 + 1
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            java.util.Collection r2 = (java.util.Collection) r2
            r0.addAll(r2)
            r0.add(r3)
            return r0
    }
}
