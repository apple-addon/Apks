package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {
    public static final char[] l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.util.regex.Pattern f574m = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.u f576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jk.u.a f578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk.A.a f579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jk.t.a f580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public jk.w f581g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jk.x.a f583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final jk.q.a f584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public jk.C f585k;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends jk.C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final jk.C f586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final jk.w f587b;

        public a(jk.C r1, jk.w r2) {
                r0 = this;
                r0.<init>()
                r0.f586a = r1
                r0.f587b = r2
                return
        }

        @Override // jk.C
        public final long a() throws java.io.IOException {
                r2 = this;
                jk.C r2 = r2.f586a
                long r0 = r2.a()
                return r0
        }

        @Override // jk.C
        public final jk.w b() {
                r0 = this;
                jk.w r0 = r0.f587b
                return r0
        }

        @Override // jk.C
        public final void c(wk.InterfaceC6717g r1) throws java.io.IOException {
                r0 = this;
                jk.C r0 = r0.f586a
                r0.c(r1)
                return
        }
    }

    static {
            r0 = 16
            char[] r0 = new char[r0]
            r0 = {x0012: FILL_ARRAY_DATA , data: [48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70} // fill-array
            Ak.C.l = r0
            java.lang.String r0 = "(.*/)?(\\.|%2e|%2E){1,2}(/.*)?"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            Ak.C.f574m = r0
            return
    }

    public C(java.lang.String r1, jk.u r2, java.lang.String r3, jk.t r4, jk.w r5, boolean r6, boolean r7, boolean r8) {
            r0 = this;
            r0.<init>()
            r0.f575a = r1
            r0.f576b = r2
            r0.f577c = r3
            jk.A$a r1 = new jk.A$a
            r1.<init>()
            r0.f579e = r1
            r0.f581g = r5
            r0.f582h = r6
            if (r4 == 0) goto L1d
            jk.t$a r1 = r4.f()
            r0.f580f = r1
            goto L24
        L1d:
            jk.t$a r1 = new jk.t$a
            r1.<init>()
            r0.f580f = r1
        L24:
            if (r7 == 0) goto L2e
            jk.q$a r1 = new jk.q$a
            r1.<init>()
            r0.f584j = r1
            return
        L2e:
            if (r8 == 0) goto L63
            jk.x$a r1 = new jk.x$a
            r1.<init>()
            r0.f583i = r1
            jk.w r0 = jk.x.f61477f
            java.lang.String r2 = "type"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = r0.f61473b
            java.lang.String r3 = "multipart"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L4b
            r1.f61486b = r0
            return
        L4b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "multipart != "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L63:
            return
    }

    public final void a(java.lang.String r4, java.lang.String r5, boolean r6) {
            r3 = this;
            jk.q$a r3 = r3.f584j
            if (r6 == 0) goto L24
            r3.getClass()
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r4, r6)
            java.util.ArrayList r6 = r3.f61440a
            r0 = 0
            java.lang.String r1 = " \"':;<=>@[]^`{}|/\\?#&!$(),~"
            r2 = 83
            java.lang.String r4 = jk.u.b.a(r0, r0, r2, r4, r1)
            r6.add(r4)
            java.util.ArrayList r3 = r3.f61441b
            java.lang.String r4 = jk.u.b.a(r0, r0, r2, r5, r1)
            r3.add(r4)
            return
        L24:
            r3.getClass()
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.String r6 = "value"
            kotlin.jvm.internal.l.g(r5, r6)
            java.util.ArrayList r6 = r3.f61440a
            r0 = 0
            java.lang.String r1 = " \"':;<=>@[]^`{}|/\\?#&!$(),~"
            r2 = 91
            java.lang.String r4 = jk.u.b.a(r0, r0, r2, r4, r1)
            r6.add(r4)
            java.util.ArrayList r3 = r3.f61441b
            java.lang.String r4 = jk.u.b.a(r0, r0, r2, r5, r1)
            r3.add(r4)
            return
    }

    public final void b(java.lang.String r2, java.lang.String r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "Content-Type"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L1e
            java.util.regex.Pattern r2 = jk.w.f61470e     // Catch: java.lang.IllegalArgumentException -> L11
            jk.w r2 = jk.w.a.a(r3)     // Catch: java.lang.IllegalArgumentException -> L11
            r1.f581g = r2     // Catch: java.lang.IllegalArgumentException -> L11
            return
        L11:
            r1 = move-exception
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Malformed content type: "
            java.lang.String r3 = A.b.e(r4, r3)
            r2.<init>(r3, r1)
            throw r2
        L1e:
            jk.t$a r1 = r1.f580f
            if (r4 == 0) goto L26
            r1.d(r2, r3)
            return
        L26:
            r1.a(r2, r3)
            return
    }

    public final void c(jk.t r2, jk.C r3) {
            r1 = this;
            jk.x$a r1 = r1.f583i
            r1.getClass()
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "Content-Type"
            java.lang.String r0 = r2.d(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "Content-Length"
            java.lang.String r0 = r2.d(r0)
            if (r0 != 0) goto L25
            jk.x$b r0 = new jk.x$b
            r0.<init>(r2, r3)
            java.util.ArrayList r1 = r1.f61487c
            r1.add(r0)
            return
        L25:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Unexpected header: Content-Length"
            r1.<init>(r2)
            throw r1
        L2d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Unexpected header: Content-Type"
            r1.<init>(r2)
            throw r1
    }

    public final void d(java.lang.String r5, java.lang.String r6, boolean r7) {
            r4 = this;
            java.lang.String r0 = r4.f577c
            r1 = 0
            if (r0 == 0) goto L30
            jk.u r2 = r4.f576b
            jk.u$a r0 = r2.g(r0)
            r4.f578d = r0
            if (r0 == 0) goto L12
            r4.f577c = r1
            goto L30
        L12:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Malformed URL. Base: "
            r6.<init>(r7)
            r6.append(r2)
            java.lang.String r7 = ", Relative: "
            r6.append(r7)
            java.lang.String r4 = r4.f577c
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
            throw r5
        L30:
            if (r7 == 0) goto L67
            jk.u$a r4 = r4.f578d
            r4.getClass()
            java.lang.String r7 = "encodedName"
            kotlin.jvm.internal.l.g(r5, r7)
            java.util.ArrayList r7 = r4.f61468g
            if (r7 != 0) goto L47
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r4.f61468g = r7
        L47:
            java.util.ArrayList r7 = r4.f61468g
            kotlin.jvm.internal.l.d(r7)
            r0 = 0
            java.lang.String r2 = " \"'<>#&="
            r3 = 211(0xd3, float:2.96E-43)
            java.lang.String r5 = jk.u.b.a(r0, r0, r3, r5, r2)
            r7.add(r5)
            java.util.ArrayList r4 = r4.f61468g
            kotlin.jvm.internal.l.d(r4)
            if (r6 == 0) goto L63
            java.lang.String r1 = jk.u.b.a(r0, r0, r3, r6, r2)
        L63:
            r4.add(r1)
            return
        L67:
            jk.u$a r4 = r4.f578d
            r4.a(r5, r6)
            return
    }
}
