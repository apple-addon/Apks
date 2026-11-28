package gk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements p044bk.c<gk.t> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.u f58938a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fk.g0 f58939b = null;

    static {
            gk.u r0 = new gk.u
            r0.<init>()
            gk.u.f58938a = r0
            java.lang.String r0 = "kotlinx.serialization.json.JsonLiteral"
            dk.d$i r1 = dk.d.i.f56960a
            fk.g0 r0 = p088dk.h.a(r0, r1)
            gk.u.f58939b = r0
            return
    }

    @Override // p044bk.b
    public final java.lang.Object deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r2 = "decoder"
            kotlin.jvm.internal.l.g(r3, r2)
            gk.k r2 = O2.j.b(r3)
            gk.l r2 = r2.A()
            boolean r3 = r2 instanceof gk.t
            if (r3 == 0) goto L14
            gk.t r2 = (gk.t) r2
            return r2
        L14:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Unexpected JSON element, expected JsonLiteral, had "
            r3.<init>(r0)
            java.lang.Class r0 = r2.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.String r3 = J3.C1330c.c(r1, r0, r3)
            java.lang.String r2 = r2.toString()
            r0 = -1
            hk.u r2 = O1.q.e(r3, r2, r0)
            throw r2
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
            r0 = this;
            fk.g0 r0 = gk.u.f58939b
            return r0
    }

    @Override // p044bk.j
    public final void serialize(ek.d r4, java.lang.Object r5) {
            r3 = this;
            gk.t r5 = (gk.t) r5
            java.lang.String r3 = "encoder"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "value"
            kotlin.jvm.internal.l.g(r5, r3)
            O2.j.c(r4)
            boolean r3 = r5.f58935a
            java.lang.String r0 = r5.f58937c
            if (r3 == 0) goto L19
            r4.D0(r0)
            return
        L19:
            dk.e r3 = r5.f58936b
            if (r3 == 0) goto L25
            ek.d r3 = r4.H(r3)
            r3.D0(r0)
            return
        L25:
            java.lang.Long r3 = Gj.v.r(r0)
            if (r3 == 0) goto L33
            long r0 = r3.longValue()
            r4.T(r0)
            return
        L33:
            ai.z r3 = Fi.i.n(r0)
            if (r3 == 0) goto L45
            fk.F r5 = fk.x0.f58374b
            ek.d r4 = r4.H(r5)
            long r0 = r3.f29130a
            r4.T(r0)
            return
        L45:
            r3 = 0
            boolean r5 = Gj.v.n(r0)     // Catch: java.lang.NumberFormatException -> L55
            if (r5 == 0) goto L55
            double r1 = java.lang.Double.parseDouble(r0)     // Catch: java.lang.NumberFormatException -> L55
            java.lang.Double r5 = java.lang.Double.valueOf(r1)     // Catch: java.lang.NumberFormatException -> L55
            goto L56
        L55:
            r5 = r3
        L56:
            if (r5 == 0) goto L60
            double r0 = r5.doubleValue()
            r4.r(r0)
            return
        L60:
            java.lang.String r5 = "true"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L6b
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            goto L75
        L6b:
            java.lang.String r5 = "false"
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L75
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
        L75:
            if (r3 == 0) goto L7f
            boolean r3 = r3.booleanValue()
            r4.h0(r3)
            return
        L7f:
            r4.D0(r0)
            return
    }
}
