package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.LinkedHashSet f1451a = null;

    static {
            java.util.Set<Bi.p> r0 = Bi.p.NUMBER_TYPES
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r0.next()
            Bi.p r2 = (Bi.p) r2
            java.lang.String r3 = "primitiveType"
            kotlin.jvm.internal.l.g(r2, r3)
            dj.c r3 = Bi.s.l
            dj.f r2 = r2.p()
            dj.c r2 = r3.a(r2)
            r1.add(r2)
            goto L13
        L32:
            dj.d r0 = Bi.s.a.f1528f
            dj.c r0 = r0.g()
            java.util.ArrayList r0 = p042bi.v.v0(r0, r1)
            dj.d r1 = Bi.s.a.f1530h
            dj.c r1 = r1.g()
            java.util.ArrayList r0 = p042bi.v.v0(r1, r0)
            dj.d r1 = Bi.s.a.f1532j
            dj.c r1 = r1.g()
            java.util.ArrayList r0 = p042bi.v.v0(r1, r0)
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L59:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L7d
            java.lang.Object r2 = r0.next()
            dj.c r2 = (p087dj.c) r2
            java.lang.String r3 = "topLevelFqName"
            kotlin.jvm.internal.l.g(r2, r3)
            dj.b r3 = new dj.b
            dj.c r4 = r2.b()
            dj.d r2 = r2.f56897a
            dj.f r2 = r2.f()
            r3.<init>(r4, r2)
            r1.add(r3)
            goto L59
        L7d:
            Bi.d.f1451a = r1
            return
    }
}
