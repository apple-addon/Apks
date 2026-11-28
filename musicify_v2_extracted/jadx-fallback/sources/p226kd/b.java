package p226kd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends p185id.a {
    public static final int[] l = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p174i2.a f62823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f62824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f62825h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p205jd.e f62826j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f62827k;

    static {
            int[] r0 = p205jd.a.f61095d
            p226kd.b.l = r0
            return
    }

    public b(p174i2.a r4, int r5, p303od.p r6) {
            r3 = this;
            r3.<init>()
            r3.f59779b = r5
            com.fasterxml.jackson.core.f$b r6 = com.fasterxml.jackson.core.f.b.STRICT_DUPLICATE_DETECTION
            boolean r6 = r6.e(r5)
            r0 = 0
            if (r6 == 0) goto L14
            kd.a r6 = new kd.a
            r6.<init>(r3)
            goto L15
        L14:
            r6 = r0
        L15:
            kd.c r1 = new kd.c
            r2 = 0
            r1.<init>(r2, r0, r6)
            r3.f59781d = r1
            com.fasterxml.jackson.core.f$b r6 = com.fasterxml.jackson.core.f.b.WRITE_NUMBERS_AS_STRINGS
            boolean r6 = r6.e(r5)
            r3.f59780c = r6
            int[] r6 = p226kd.b.l
            r3.f62824g = r6
            jd.e r6 = p282nd.e.f65873h
            r3.f62826j = r6
            r3.f62823f = r4
            com.fasterxml.jackson.core.f$b r4 = com.fasterxml.jackson.core.f.b.ESCAPE_NON_ASCII
            boolean r4 = r4.e(r5)
            if (r4 == 0) goto L3b
            r4 = 127(0x7f, float:1.78E-43)
            r3.f62825h = r4
        L3b:
            com.fasterxml.jackson.core.f$b r4 = com.fasterxml.jackson.core.f.b.QUOTE_FIELD_NAMES
            boolean r4 = r4.e(r5)
            r4 = r4 ^ 1
            r3.f62827k = r4
            return
    }

    @Override // com.fasterxml.jackson.core.f
    public final void A0(java.lang.String r1, java.lang.String r2) throws java.io.IOException {
            r0 = this;
            r0.n(r1)
            r0.o0(r2)
            return
    }

    public final void N0(java.lang.String r5) throws java.io.IOException {
            r4 = this;
            kd.c r0 = r4.f59781d
            java.lang.String r0 = r0.b()
            java.lang.String r1 = "Can not "
            java.lang.String r2 = ", expecting field name (context: "
            java.lang.String r3 = ")"
            java.lang.String r5 = J3.C1344j.e(r1, r5, r2, r0, r3)
            r4.a(r5)
            r4 = 0
            throw r4
    }

    public final void O0(int r3, java.lang.String r4) throws java.io.IOException {
            r2 = this;
            r0 = 2
            r1 = 1
            if (r3 == 0) goto L2f
            if (r3 == r1) goto L29
            if (r3 == r0) goto L23
            r0 = 3
            if (r3 == r0) goto L1d
            r0 = 5
            if (r3 == r0) goto L18
            int r2 = p282nd.j.f65896a
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r3 = "Internal error: this code path should never get executed"
            r2.<init>(r3)
            throw r2
        L18:
            r2.N0(r4)
            r2 = 0
            throw r2
        L1d:
            com.fasterxml.jackson.core.m r3 = r2.f52471a
            r3.b(r2)
            return
        L23:
            com.fasterxml.jackson.core.m r3 = r2.f52471a
            r3.j(r2)
            return
        L29:
            com.fasterxml.jackson.core.m r3 = r2.f52471a
            r3.a(r2)
            return
        L2f:
            kd.c r3 = r2.f59781d
            int r3 = r3.f52475a
            if (r3 != r1) goto L3b
            com.fasterxml.jackson.core.m r3 = r2.f52471a
            r3.g(r2)
            return
        L3b:
            if (r3 != r0) goto L42
            com.fasterxml.jackson.core.m r3 = r2.f52471a
            r3.c(r2)
        L42:
            return
    }

    public final com.fasterxml.jackson.core.f P0(com.fasterxml.jackson.core.f.b r4) {
            r3 = this;
            int r0 = r4.g()
            int r1 = r3.f59779b
            int r2 = ~r0
            r1 = r1 & r2
            r3.f59779b = r1
            int r1 = p185id.a.f59778e
            r0 = r0 & r1
            if (r0 == 0) goto L29
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.WRITE_NUMBERS_AS_STRINGS
            r1 = 0
            if (r4 != r0) goto L17
            r3.f59780c = r1
            goto L29
        L17:
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.ESCAPE_NON_ASCII
            if (r4 != r0) goto L1e
            r3.f62825h = r1
            goto L29
        L1e:
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.STRICT_DUPLICATE_DETECTION
            if (r4 != r0) goto L29
            kd.c r0 = r3.f59781d
            r1 = 0
            r0.f62829d = r1
            r3.f59781d = r0
        L29:
            com.fasterxml.jackson.core.f$b r0 = com.fasterxml.jackson.core.f.b.QUOTE_FIELD_NAMES
            if (r4 != r0) goto L30
            r4 = 1
            r3.f62827k = r4
        L30:
            return r3
    }
}
