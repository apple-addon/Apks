package Vi;

/* JADX INFO: renamed from: Vi.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2604a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vi.a0 f24289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Vi.AbstractC2607d.a f24290b;

    public C2604a(Vi.a0 r1, Vi.AbstractC2607d.a r2) {
            r0 = this;
            r0.<init>()
            r0.f24289a = r1
            r0.f24290b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            java.lang.String r0 = "$this$extractNullability"
            kotlin.jvm.internal.l.g(r5, r0)
            Vi.d$a r0 = r4.f24290b
            Vi.a0 r4 = r4.f24289a
            Fi.b r5 = (Fi.b) r5
            boolean r1 = r5 instanceof Pi.g
            if (r1 == 0) goto L18
            r1 = r5
            Pi.g r1 = (Pi.g) r1
            boolean r1 = r1.b()
            if (r1 != 0) goto L81
        L18:
            boolean r1 = r5 instanceof Ri.C2030i
            Qi.i r2 = r4.f24293c
            if (r1 == 0) goto L32
            Qi.c r1 = r2.f15907a
            Qi.d r1 = r1.f15892t
            r1.getClass()
            r1 = r5
            Ri.i r1 = (Ri.C2030i) r1
            boolean r1 = r1.f18395h
            if (r1 != 0) goto L81
            Ni.b r1 = Ni.EnumC1676b.TYPE_PARAMETER_BOUNDS
            Ni.b r3 = r4.f24294d
            if (r3 == r1) goto L81
        L32:
            xj.f r0 = r0.f24302a
            if (r0 == 0) goto L83
            uj.z r0 = (p426uj.AbstractC6333z) r0
            boolean r0 = Bi.m.G(r0)
            if (r0 == 0) goto L83
            Ni.c r4 = r4.e()
            r4.getClass()
            java.lang.String r0 = "annotation"
            kotlin.jvm.internal.l.g(r5, r0)
            dj.c r0 = Bi.s.a.f1541t
            java.lang.Object r5 = r4.c(r5, r0)
            r0 = 0
            if (r5 != 0) goto L54
            goto L78
        L54:
            java.util.ArrayList r4 = r4.a(r5, r0)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L5f
            goto L78
        L5f:
            java.util.Iterator r4 = r4.iterator()
        L63:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L78
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r1 = "TYPE"
            boolean r5 = kotlin.jvm.internal.l.c(r5, r1)
            if (r5 == 0) goto L63
            r0 = 1
        L78:
            if (r0 == 0) goto L83
            Qi.c r4 = r2.f15907a
            Qi.d r4 = r4.f15892t
            r4.getClass()
        L81:
            r4 = 1
            goto L84
        L83:
            r4 = 0
        L84:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
    }
}
