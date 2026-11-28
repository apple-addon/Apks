package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends jk.C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final jk.w f61476e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jk.w f61477f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f61478g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f61479h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f61480i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.C6719i f61481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<jk.x.b> f61482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final jk.w f61483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f61484d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final wk.C6719i f61485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public jk.w f61486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f61487c;

        public a() {
                r2 = this;
                java.util.UUID r0 = java.util.UUID.randomUUID()
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "randomUUID().toString()"
                kotlin.jvm.internal.l.f(r0, r1)
                r2.<init>()
                wk.i r1 = wk.C6719i.f82416d
                wk.i r0 = wk.C6719i.a.c(r0)
                r2.f61485a = r0
                jk.w r0 = jk.x.f61476e
                r2.f61486b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f61487c = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.t f61488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final jk.C f61489b;

        public b(jk.t r1, jk.C r2) {
                r0 = this;
                r0.<init>()
                r0.f61488a = r1
                r0.f61489b = r2
                return
        }
    }

    static {
            r0 = 2
            java.util.regex.Pattern r1 = jk.w.f61470e
            java.lang.String r1 = "multipart/mixed"
            jk.w r1 = jk.w.a.a(r1)
            jk.x.f61476e = r1
            java.lang.String r1 = "multipart/alternative"
            jk.w.a.a(r1)
            java.lang.String r1 = "multipart/digest"
            jk.w.a.a(r1)
            java.lang.String r1 = "multipart/parallel"
            jk.w.a.a(r1)
            java.lang.String r1 = "multipart/form-data"
            jk.w r1 = jk.w.a.a(r1)
            jk.x.f61477f = r1
            byte[] r1 = new byte[r0]
            r1 = {x0038: FILL_ARRAY_DATA , data: [58, 32} // fill-array
            jk.x.f61478g = r1
            byte[] r1 = new byte[r0]
            r1 = {x003e: FILL_ARRAY_DATA , data: [13, 10} // fill-array
            jk.x.f61479h = r1
            byte[] r0 = new byte[r0]
            r0 = {x0044: FILL_ARRAY_DATA , data: [45, 45} // fill-array
            jk.x.f61480i = r0
            return
    }

    public x(wk.C6719i r2, jk.w r3, java.util.List<jk.x.b> r4) {
            r1 = this;
            java.lang.String r0 = "boundaryByteString"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f61481a = r2
            r1.f61482b = r4
            java.util.regex.Pattern r4 = jk.w.f61470e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r3)
            java.lang.String r3 = "; boundary="
            r4.append(r3)
            java.lang.String r2 = r2.A()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            jk.w r2 = jk.w.a.a(r2)
            r1.f61483c = r2
            r2 = -1
            r1.f61484d = r2
            return
    }

    @Override // jk.C
    public final long a() throws java.io.IOException {
            r4 = this;
            long r0 = r4.f61484d
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L10
            r0 = 0
            r1 = 1
            long r0 = r4.d(r0, r1)
            r4.f61484d = r0
        L10:
            return r0
    }

    @Override // jk.C
    public final jk.w b() {
            r0 = this;
            jk.w r0 = r0.f61483c
            return r0
    }

    @Override // jk.C
    public final void c(wk.InterfaceC6717g r2) throws java.io.IOException {
            r1 = this;
            r0 = 0
            r1.d(r2, r0)
            return
    }

    public final long d(wk.InterfaceC6717g r17, boolean r18) throws java.io.IOException {
            r16 = this;
            r0 = r16
            if (r18 == 0) goto Lb
            wk.f r1 = new wk.f
            r1.<init>()
            r2 = r1
            goto Lf
        Lb:
            r1 = 0
            r2 = r1
            r1 = r17
        Lf:
            java.util.List<jk.x$b> r3 = r0.f61482b
            int r4 = r3.size()
            r5 = 0
            r6 = 0
            r8 = r5
        L19:
            wk.i r9 = r0.f61481a
            byte[] r10 = jk.x.f61480i
            byte[] r11 = jk.x.f61479h
            if (r8 >= r4) goto La1
            java.lang.Object r12 = r3.get(r8)
            jk.x$b r12 = (jk.x.b) r12
            jk.t r13 = r12.f61488a
            kotlin.jvm.internal.l.d(r1)
            r1.W(r10)
            r1.X(r9)
            r1.W(r11)
            int r9 = r13.size()
            r10 = r5
        L3a:
            if (r10 >= r9) goto L58
            java.lang.String r14 = r13.e(r10)
            wk.g r14 = r1.P(r14)
            byte[] r15 = jk.x.f61478g
            wk.g r14 = r14.W(r15)
            java.lang.String r15 = r13.q(r10)
            wk.g r14 = r14.P(r15)
            r14.W(r11)
            int r10 = r10 + 1
            goto L3a
        L58:
            jk.C r9 = r12.f61489b
            jk.w r10 = r9.b()
            if (r10 == 0) goto L6f
            java.lang.String r12 = "Content-Type: "
            wk.g r12 = r1.P(r12)
            java.lang.String r10 = r10.f61472a
            wk.g r10 = r12.P(r10)
            r10.W(r11)
        L6f:
            long r12 = r9.a()
            r14 = -1
            int r10 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r10 == 0) goto L87
            java.lang.String r10 = "Content-Length: "
            wk.g r10 = r1.P(r10)
            wk.g r10 = r10.Z(r12)
            r10.W(r11)
            goto L90
        L87:
            if (r18 == 0) goto L90
            kotlin.jvm.internal.l.d(r2)
            r2.a()
            return r14
        L90:
            r1.W(r11)
            if (r18 == 0) goto L97
            long r6 = r6 + r12
            goto L9a
        L97:
            r9.c(r1)
        L9a:
            r1.W(r11)
            int r8 = r8 + 1
            goto L19
        La1:
            kotlin.jvm.internal.l.d(r1)
            r1.W(r10)
            r1.X(r9)
            r1.W(r10)
            r1.W(r11)
            if (r18 == 0) goto Lbb
            kotlin.jvm.internal.l.d(r2)
            long r0 = r2.f82414b
            long r6 = r6 + r0
            r2.a()
        Lbb:
            return r6
    }
}
