package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Aj.u f536a = null;

    static {
            Aj.u r0 = new Aj.u
            r0.<init>()
            Aj.u.f536a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            Ei.v r6 = (Ei.InterfaceC1088v) r6
            Aj.v r5 = Aj.v.f537a
            java.lang.String r5 = "$this$Checks"
            kotlin.jvm.internal.l.g(r6, r5)
            Ei.X r5 = r6.L()
            if (r5 != 0) goto L13
            Ei.X r5 = r6.O()
        L13:
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L78
            uj.z r2 = r6.getReturnType()
            if (r2 == 0) goto L2b
            uj.z r3 = r5.getType()
            java.lang.String r4 = "getType(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            boolean r2 = D1.c.r(r2, r3)
            goto L2c
        L2b:
            r2 = r1
        L2c:
            if (r2 != 0) goto L77
            Aj.v r2 = Aj.v.f537a
            r2.getClass()
            oj.f r5 = r5.getValue()
            java.lang.String r2 = "getValue(...)"
            kotlin.jvm.internal.l.f(r5, r2)
            boolean r2 = r5 instanceof p309oj.d
            if (r2 != 0) goto L42
        L40:
            r5 = r1
            goto L75
        L42:
            oj.d r5 = (p309oj.d) r5
            Ei.e r5 = r5.f67428a
            boolean r2 = r5.h0()
            if (r2 != 0) goto L4d
            goto L40
        L4d:
            dj.b r2 = p232kj.d.f(r5)
            if (r2 != 0) goto L54
            goto L40
        L54:
            Ei.D r5 = p232kj.d.j(r5)
            Ei.h r5 = Ei.C1087u.b(r5, r2)
            boolean r2 = r5 instanceof Ei.f0
            if (r2 == 0) goto L63
            Ei.f0 r5 = (Ei.f0) r5
            goto L64
        L63:
            r5 = r0
        L64:
            if (r5 != 0) goto L67
            goto L40
        L67:
            uj.z r6 = r6.getReturnType()
            if (r6 == 0) goto L40
            uj.H r5 = r5.H()
            boolean r5 = D1.c.r(r6, r5)
        L75:
            if (r5 == 0) goto L78
        L77:
            r1 = 1
        L78:
            if (r1 != 0) goto L7d
            java.lang.String r5 = "receiver must be a supertype of the return type"
            return r5
        L7d:
            return r0
    }
}
