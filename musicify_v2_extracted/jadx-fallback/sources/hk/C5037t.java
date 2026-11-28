package hk;

/* JADX INFO: renamed from: hk.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5037t extends p082de.AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hk.AbstractC5019a f59372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ik.c f59373c;

    public C5037t(hk.AbstractC5019a r2, gk.AbstractC5005c r3) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 15
            r1.<init>(r0)
            r1.f59372b = r2
            ik.c r2 = r3.f58901b
            r1.f59373c = r2
            return
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final byte A0() {
            r4 = this;
            hk.a r4 = r4.f59372b
            java.lang.String r0 = r4.l()
            r1 = 0
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)     // Catch: java.lang.IllegalArgumentException -> L2e
            ai.x r2 = Fi.i.m(r0)     // Catch: java.lang.IllegalArgumentException -> L2e
            if (r2 == 0) goto L24
            int r2 = r2.f29126a     // Catch: java.lang.IllegalArgumentException -> L2e
            r3 = 255(0xff, float:3.57E-43)
            int r3 = java.lang.Integer.compareUnsigned(r2, r3)     // Catch: java.lang.IllegalArgumentException -> L2e
            if (r3 <= 0) goto L1d
            goto L24
        L1d:
            byte r2 = (byte) r2     // Catch: java.lang.IllegalArgumentException -> L2e
            ai.v r3 = new ai.v     // Catch: java.lang.IllegalArgumentException -> L2e
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L2e
            goto L25
        L24:
            r3 = r1
        L25:
            if (r3 == 0) goto L2a
            byte r4 = r3.f29122a     // Catch: java.lang.IllegalArgumentException -> L2e
            return r4
        L2a:
            Gj.v.o(r0)     // Catch: java.lang.IllegalArgumentException -> L2e
            throw r1     // Catch: java.lang.IllegalArgumentException -> L2e
        L2e:
            java.lang.String r2 = "Failed to parse type 'UByte' for input '"
            r3 = 39
            java.lang.String r0 = J3.J.c(r3, r2, r0)
            r2 = 6
            r3 = 0
            hk.AbstractC5019a.r(r4, r0, r3, r1, r2)
            throw r1
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final int B() {
            r4 = this;
            hk.a r4 = r4.f59372b
            java.lang.String r0 = r4.l()
            r1 = 0
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)     // Catch: java.lang.IllegalArgumentException -> L19
            ai.x r2 = Fi.i.m(r0)     // Catch: java.lang.IllegalArgumentException -> L19
            if (r2 == 0) goto L15
            int r4 = r2.f29126a     // Catch: java.lang.IllegalArgumentException -> L19
            return r4
        L15:
            Gj.v.o(r0)     // Catch: java.lang.IllegalArgumentException -> L19
            throw r1     // Catch: java.lang.IllegalArgumentException -> L19
        L19:
            java.lang.String r2 = "Failed to parse type 'UInt' for input '"
            r3 = 39
            java.lang.String r0 = J3.J.c(r3, r2, r0)
            r2 = 6
            r3 = 0
            hk.AbstractC5019a.r(r4, r0, r3, r1, r2)
            throw r1
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final long I() {
            r4 = this;
            hk.a r4 = r4.f59372b
            java.lang.String r0 = r4.l()
            r1 = 0
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)     // Catch: java.lang.IllegalArgumentException -> L19
            ai.z r2 = Fi.i.n(r0)     // Catch: java.lang.IllegalArgumentException -> L19
            if (r2 == 0) goto L15
            long r0 = r2.f29130a     // Catch: java.lang.IllegalArgumentException -> L19
            return r0
        L15:
            Gj.v.o(r0)     // Catch: java.lang.IllegalArgumentException -> L19
            throw r1     // Catch: java.lang.IllegalArgumentException -> L19
        L19:
            java.lang.String r2 = "Failed to parse type 'ULong' for input '"
            r3 = 39
            java.lang.String r0 = J3.J.c(r3, r2, r0)
            r2 = 6
            r3 = 0
            hk.AbstractC5019a.r(r4, r0, r3, r1, r2)
            throw r1
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final short U() {
            r4 = this;
            hk.a r4 = r4.f59372b
            java.lang.String r0 = r4.l()
            r1 = 0
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)     // Catch: java.lang.IllegalArgumentException -> L2f
            ai.x r2 = Fi.i.m(r0)     // Catch: java.lang.IllegalArgumentException -> L2f
            if (r2 == 0) goto L25
            int r2 = r2.f29126a     // Catch: java.lang.IllegalArgumentException -> L2f
            r3 = 65535(0xffff, float:9.1834E-41)
            int r3 = java.lang.Integer.compareUnsigned(r2, r3)     // Catch: java.lang.IllegalArgumentException -> L2f
            if (r3 <= 0) goto L1e
            goto L25
        L1e:
            short r2 = (short) r2     // Catch: java.lang.IllegalArgumentException -> L2f
            ai.C r3 = new ai.C     // Catch: java.lang.IllegalArgumentException -> L2f
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L2f
            goto L26
        L25:
            r3 = r1
        L26:
            if (r3 == 0) goto L2b
            short r4 = r3.f29093a     // Catch: java.lang.IllegalArgumentException -> L2f
            return r4
        L2b:
            Gj.v.o(r0)     // Catch: java.lang.IllegalArgumentException -> L2f
            throw r1     // Catch: java.lang.IllegalArgumentException -> L2f
        L2f:
            java.lang.String r2 = "Failed to parse type 'UShort' for input '"
            r3 = 39
            java.lang.String r0 = J3.J.c(r3, r2, r0)
            r2 = 6
            r3 = 0
            hk.AbstractC5019a.r(r4, r0, r3, r1, r2)
            throw r1
    }

    @Override // ek.c, ek.a, ek.d
    public final p082de.AbstractC4927f a() {
            r0 = this;
            ik.c r0 = r0.f59373c
            return r0
    }

    @Override // ek.a
    public final int v0(p088dk.e r1) {
            r0 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unsupported"
            r0.<init>(r1)
            throw r0
    }
}
