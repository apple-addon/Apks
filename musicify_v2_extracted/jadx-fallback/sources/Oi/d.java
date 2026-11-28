package Oi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p087dj.f f15170a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.f f15171b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p087dj.f f15172c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object f15173d = null;

    static {
            java.lang.String r0 = "message"
            dj.f r0 = p087dj.f.o(r0)
            Oi.d.f15170a = r0
            java.lang.String r0 = "allowedTargets"
            dj.f r0 = p087dj.f.o(r0)
            Oi.d.f15171b = r0
            java.lang.String r0 = "value"
            dj.f r0 = p087dj.f.o(r0)
            Oi.d.f15172c = r0
            dj.c r0 = Bi.s.a.f1541t
            dj.c r1 = Ni.B.f13455c
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            dj.c r0 = Bi.s.a.w
            dj.c r1 = Ni.B.f13456d
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r1)
            dj.c r0 = Bi.s.a.f1544x
            dj.c r1 = Ni.B.f13458f
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r3, r4}
            java.util.Map r0 = p042bi.H.s(r0)
            Oi.d.f15173d = r0
            return
    }

    public static Pi.g a(p087dj.c r2, Ui.d r3, Qi.i r4) {
            java.lang.String r0 = "kotlinName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "annotationOwner"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r4, r0)
            dj.c r0 = Bi.s.a.f1534m
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L2b
            dj.c r0 = Ni.B.f13457e
            java.lang.String r1 = "DEPRECATED_ANNOTATION"
            kotlin.jvm.internal.l.f(r0, r1)
            Ui.a r0 = r3.x(r0)
            if (r0 != 0) goto L25
            goto L2b
        L25:
            Oi.h r2 = new Oi.h
            r2.<init>(r0, r4)
            return r2
        L2b:
            java.lang.Object r0 = Oi.d.f15173d
            java.lang.Object r2 = r0.get(r2)
            dj.c r2 = (p087dj.c) r2
            if (r2 == 0) goto L41
            Ui.a r2 = r3.x(r2)
            if (r2 == 0) goto L41
            r3 = 0
            Pi.g r2 = b(r4, r2, r3)
            return r2
        L41:
            r2 = 0
            return r2
    }

    public static Pi.g b(Qi.i r3, Ui.InterfaceC2500a r4, boolean r5) {
            java.lang.String r0 = "annotation"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r3, r0)
            dj.b r0 = r4.e()
            dj.c r1 = Ni.B.f13455c
            java.lang.String r2 = "TARGET_ANNOTATION"
            kotlin.jvm.internal.l.f(r1, r2)
            dj.b r1 = dj.b.a.b(r1)
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L25
            Oi.m r5 = new Oi.m
            r5.<init>(r4, r3)
            return r5
        L25:
            dj.c r1 = Ni.B.f13456d
            java.lang.String r2 = "RETENTION_ANNOTATION"
            kotlin.jvm.internal.l.f(r1, r2)
            dj.b r1 = dj.b.a.b(r1)
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L3c
            Oi.k r5 = new Oi.k
            r5.<init>(r4, r3)
            return r5
        L3c:
            dj.c r1 = Ni.B.f13458f
            java.lang.String r2 = "DOCUMENTED_ANNOTATION"
            kotlin.jvm.internal.l.f(r1, r2)
            dj.b r1 = dj.b.a.b(r1)
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L55
            Oi.c r5 = new Oi.c
            dj.c r0 = Bi.s.a.f1544x
            r5.<init>(r3, r4, r0)
            return r5
        L55:
            dj.c r1 = Ni.B.f13457e
            java.lang.String r2 = "DEPRECATED_ANNOTATION"
            kotlin.jvm.internal.l.f(r1, r2)
            dj.b r1 = dj.b.a.b(r1)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L68
            r3 = 0
            return r3
        L68:
            Ri.i r0 = new Ri.i
            r0.<init>(r3, r4, r5)
            return r0
    }
}
