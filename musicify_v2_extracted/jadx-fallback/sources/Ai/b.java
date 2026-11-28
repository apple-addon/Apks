package Ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.LinkedHashSet f494a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.b f495b = null;

    static {
            dj.c r0 = Ni.B.f13453a
            dj.c r1 = Ni.B.f13460h
            dj.c r2 = Ni.B.f13461i
            dj.c r3 = Ni.B.f13455c
            dj.c r4 = Ni.B.f13456d
            dj.c r5 = Ni.B.f13458f
            dj.c[] r0 = new p087dj.c[]{r0, r1, r2, r3, r4, r5}
            java.util.List r0 = p042bi.o.t(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L1f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L43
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
            goto L1f
        L43:
            Ai.b.f494a = r1
            dj.c r0 = Ni.B.f13459g
            java.lang.String r1 = "REPEATABLE_ANNOTATION"
            kotlin.jvm.internal.l.f(r0, r1)
            dj.b r1 = new dj.b
            dj.c r2 = r0.b()
            dj.d r0 = r0.f56897a
            dj.f r0 = r0.f()
            r1.<init>(r2, r0)
            Ai.b.f495b = r1
            return
    }
}
