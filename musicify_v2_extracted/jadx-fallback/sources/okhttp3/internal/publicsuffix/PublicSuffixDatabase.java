package okhttp3.internal.publicsuffix;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/publicsuffix/PublicSuffixDatabase;", "", "<init>", "()V", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f67450e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.List<java.lang.String> f67451f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final okhttp3.internal.publicsuffix.PublicSuffixDatabase f67452g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f67453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.CountDownLatch f67454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f67455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f67456d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final java.lang.String a(byte[] r18, byte[][] r19, int r20) {
                r0 = r18
                r1 = r19
                r2 = -1
                r3 = 1
                byte[] r4 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f67450e
                int r4 = r0.length
                r5 = 0
                r6 = r5
            Lb:
                if (r6 >= r4) goto L8e
                int r7 = r6 + r4
                int r7 = r7 / 2
            L11:
                r8 = 10
                if (r7 <= r2) goto L1b
                r9 = r0[r7]
                if (r9 == r8) goto L1b
                int r7 = r7 + r2
                goto L11
            L1b:
                int r9 = r7 + 1
                r10 = r3
            L1e:
                int r11 = r9 + r10
                r12 = r0[r11]
                if (r12 == r8) goto L26
                int r10 = r10 + r3
                goto L1e
            L26:
                int r8 = r11 - r9
                r12 = r20
                r10 = r5
                r13 = r10
                r14 = r13
            L2d:
                if (r10 == 0) goto L33
                r10 = 46
                r15 = r5
                goto L40
            L33:
                r15 = r1[r12]
                r15 = r15[r13]
                byte[] r16 = kk.b.f62957a
                r15 = r15 & 255(0xff, float:3.57E-43)
                r17 = r15
                r15 = r10
                r10 = r17
            L40:
                int r16 = r9 + r14
                r2 = r0[r16]
                byte[] r16 = kk.b.f62957a
                r2 = r2 & 255(0xff, float:3.57E-43)
                int r10 = r10 - r2
                if (r10 != 0) goto L61
                int r14 = r14 + r3
                int r13 = r13 + r3
                if (r14 == r8) goto L61
                r2 = r1[r12]
                int r2 = r2.length
                if (r2 != r13) goto L5e
                int r2 = r1.length
                int r2 = r2 - r3
                if (r12 != r2) goto L59
                goto L61
            L59:
                int r12 = r12 + r3
                r10 = r3
                r2 = -1
                r13 = -1
                goto L2d
            L5e:
                r10 = r15
                r2 = -1
                goto L2d
            L61:
                if (r10 >= 0) goto L66
            L63:
                r4 = r7
            L64:
                r2 = -1
                goto Lb
            L66:
                if (r10 <= 0) goto L6b
            L68:
                int r6 = r11 + 1
                goto L64
            L6b:
                int r2 = r8 - r14
                r10 = r1[r12]
                int r10 = r10.length
                int r10 = r10 - r13
                int r12 = r12 + r3
                int r13 = r1.length
            L73:
                if (r12 >= r13) goto L7b
                r14 = r1[r12]
                int r14 = r14.length
                int r10 = r10 + r14
                int r12 = r12 + r3
                goto L73
            L7b:
                if (r10 >= r2) goto L7e
                goto L63
            L7e:
                if (r10 <= r2) goto L81
                goto L68
            L81:
                java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
                java.lang.String r2 = "UTF_8"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.String r2 = new java.lang.String
                r2.<init>(r0, r9, r8, r1)
                return r2
            L8e:
                r0 = 0
                return r0
        }
    }

    static {
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 42
            r2 = 0
            r0[r2] = r1
            okhttp3.internal.publicsuffix.PublicSuffixDatabase.f67450e = r0
            java.lang.String r0 = "*"
            java.util.List r0 = Bd.c.l(r0)
            okhttp3.internal.publicsuffix.PublicSuffixDatabase.f67451f = r0
            okhttp3.internal.publicsuffix.PublicSuffixDatabase r0 = new okhttp3.internal.publicsuffix.PublicSuffixDatabase
            r0.<init>()
            okhttp3.internal.publicsuffix.PublicSuffixDatabase.f67452g = r0
            return
    }

    public PublicSuffixDatabase() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r2.f67453a = r0
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.f67454b = r0
            return
    }

    public static java.util.List c(java.lang.String r3) {
            r0 = 1
            char[] r0 = new char[r0]
            r1 = 46
            r2 = 0
            r0[r2] = r1
            java.util.List r3 = Gj.A.b0(r3, r0)
            java.lang.Object r0 = p042bi.v.l0(r3)
            java.lang.String r1 = ""
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L1c
            java.util.List r3 = p042bi.v.W(r3)
        L1c:
            return r3
    }

    public final java.lang.String a(java.lang.String r13) {
            r12 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = java.net.IDN.toUnicode(r13)
            java.lang.String r3 = "unicodeDomain"
            kotlin.jvm.internal.l.f(r2, r3)
            java.util.List r2 = c(r2)
            java.util.concurrent.atomic.AtomicBoolean r3 = r12.f67453a
            boolean r3 = r3.get()
            if (r3 != 0) goto L4f
            java.util.concurrent.atomic.AtomicBoolean r3 = r12.f67453a
            boolean r3 = r3.compareAndSet(r0, r1)
            if (r3 == 0) goto L4f
            r3 = r0
        L20:
            r12.b()     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L2f java.io.InterruptedIOException -> L40
            if (r3 == 0) goto L5c
        L25:
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.interrupt()
            goto L5c
        L2d:
            r12 = move-exception
            goto L45
        L2f:
            r4 = move-exception
            sk.h r5 = sk.h.f75819a     // Catch: java.lang.Throwable -> L2d
            sk.h r5 = sk.h.f75819a     // Catch: java.lang.Throwable -> L2d
            java.lang.String r6 = "Failed to read public suffix list"
            r5.getClass()     // Catch: java.lang.Throwable -> L2d
            r5 = 5
            sk.h.g(r5, r6, r4)     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L5c
            goto L25
        L40:
            java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L2d
            r3 = r1
            goto L20
        L45:
            if (r3 == 0) goto L4e
            java.lang.Thread r13 = java.lang.Thread.currentThread()
            r13.interrupt()
        L4e:
            throw r12
        L4f:
            java.util.concurrent.CountDownLatch r3 = r12.f67454b     // Catch: java.lang.InterruptedException -> L55
            r3.await()     // Catch: java.lang.InterruptedException -> L55
            goto L5c
        L55:
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r3.interrupt()
        L5c:
            byte[] r3 = r12.f67455c
            if (r3 == 0) goto L167
            int r3 = r2.size()
            byte[][] r4 = new byte[r3][]
            r5 = r0
        L67:
            if (r5 >= r3) goto L83
            java.lang.Object r6 = r2.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r8 = "UTF_8"
            kotlin.jvm.internal.l.f(r7, r8)
            byte[] r6 = r6.getBytes(r7)
            java.lang.String r7 = "this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.l.f(r6, r7)
            r4[r5] = r6
            int r5 = r5 + r1
            goto L67
        L83:
            r5 = r0
        L84:
            r6 = 0
            java.lang.String r7 = "publicSuffixListBytes"
            if (r5 >= r3) goto L9a
            byte[] r8 = r12.f67455c
            if (r8 == 0) goto L96
            java.lang.String r8 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.a.a(r8, r4, r5)
            if (r8 == 0) goto L94
            goto L9b
        L94:
            int r5 = r5 + r1
            goto L84
        L96:
            kotlin.jvm.internal.l.m(r7)
            throw r6
        L9a:
            r8 = r6
        L9b:
            if (r3 <= r1) goto Lbd
            java.lang.Object r5 = r4.clone()
            byte[][] r5 = (byte[][]) r5
            int r9 = r5.length
            int r9 = r9 - r1
            r10 = r0
        La6:
            if (r10 >= r9) goto Lbd
            byte[] r11 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f67450e
            r5[r10] = r11
            byte[] r11 = r12.f67455c
            if (r11 == 0) goto Lb9
            java.lang.String r11 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.a.a(r11, r5, r10)
            if (r11 == 0) goto Lb7
            goto Lbe
        Lb7:
            int r10 = r10 + r1
            goto La6
        Lb9:
            kotlin.jvm.internal.l.m(r7)
            throw r6
        Lbd:
            r11 = r6
        Lbe:
            if (r11 == 0) goto Ld7
            int r3 = r3 - r1
            r5 = r0
        Lc2:
            if (r5 >= r3) goto Ld7
            byte[] r7 = r12.f67456d
            if (r7 == 0) goto Ld1
            java.lang.String r7 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.a.a(r7, r4, r5)
            if (r7 == 0) goto Lcf
            goto Ld8
        Lcf:
            int r5 = r5 + r1
            goto Lc2
        Ld1:
            java.lang.String r12 = "publicSuffixExceptionListBytes"
            kotlin.jvm.internal.l.m(r12)
            throw r6
        Ld7:
            r7 = r6
        Ld8:
            r12 = 46
            if (r7 == 0) goto Leb
            java.lang.String r3 = "!"
            java.lang.String r3 = r3.concat(r7)
            char[] r4 = new char[r1]
            r4[r0] = r12
            java.util.List r12 = Gj.A.b0(r3, r4)
            goto L117
        Leb:
            if (r8 != 0) goto Lf2
            if (r11 != 0) goto Lf2
            java.util.List<java.lang.String> r12 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f67451f
            goto L117
        Lf2:
            bi.x r3 = p042bi.x.f36258a
            if (r8 == 0) goto Lff
            char[] r4 = new char[r1]
            r4[r0] = r12
            java.util.List r4 = Gj.A.b0(r8, r4)
            goto L100
        Lff:
            r4 = r3
        L100:
            if (r11 == 0) goto L10a
            char[] r3 = new char[r1]
            r3[r0] = r12
            java.util.List r3 = Gj.A.b0(r11, r3)
        L10a:
            int r12 = r4.size()
            int r5 = r3.size()
            if (r12 <= r5) goto L116
            r12 = r4
            goto L117
        L116:
            r12 = r3
        L117:
            int r3 = r2.size()
            int r4 = r12.size()
            r5 = 33
            if (r3 != r4) goto L130
            java.lang.Object r3 = r12.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            char r3 = r3.charAt(r0)
            if (r3 == r5) goto L130
            return r6
        L130:
            java.lang.Object r3 = r12.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            char r0 = r3.charAt(r0)
            if (r0 != r5) goto L146
            int r0 = r2.size()
            int r12 = r12.size()
        L144:
            int r0 = r0 - r12
            goto L150
        L146:
            int r0 = r2.size()
            int r12 = r12.size()
            int r12 = r12 + r1
            goto L144
        L150:
            java.util.List r12 = c(r13)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            bi.u r12 = p042bi.v.Q(r12)
            Fj.i r12 = Fj.t.A(r12, r0)
            r13 = 62
            java.lang.String r0 = "."
            java.lang.String r12 = Fj.t.F(r12, r0, r6, r13)
            return r12
        L167:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "Unable to load publicsuffixes.gz resource from the classpath."
            r12.<init>(r13)
            throw r12
    }

    public final void b() throws java.io.IOException {
            r6 = this;
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F     // Catch: java.lang.Throwable -> L61
            r0.<init>()     // Catch: java.lang.Throwable -> L61
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F     // Catch: java.lang.Throwable -> L61
            r1.<init>()     // Catch: java.lang.Throwable -> L61
            java.lang.Class<okhttp3.internal.publicsuffix.PublicSuffixDatabase> r2 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.class
            java.lang.String r3 = "publicsuffixes.gz"
            java.io.InputStream r2 = r2.getResourceAsStream(r3)     // Catch: java.lang.Throwable -> L61
            if (r2 != 0) goto L1a
        L14:
            java.util.concurrent.CountDownLatch r6 = r6.f67454b
            r6.countDown()
            return
        L1a:
            wk.p r3 = new wk.p     // Catch: java.lang.Throwable -> L61
            wk.r r2 = wk.v.f(r2)     // Catch: java.lang.Throwable -> L61
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L61
            wk.C r2 = wk.v.b(r3)     // Catch: java.lang.Throwable -> L61
            int r3 = r2.i()     // Catch: java.lang.Throwable -> L66
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L66
            r2.p(r3)     // Catch: java.lang.Throwable -> L66
            wk.f r5 = r2.f82377b     // Catch: java.lang.Throwable -> L66
            byte[] r3 = r5.n(r3)     // Catch: java.lang.Throwable -> L66
            r0.f62969a = r3     // Catch: java.lang.Throwable -> L66
            int r3 = r2.i()     // Catch: java.lang.Throwable -> L66
            long r3 = (long) r3     // Catch: java.lang.Throwable -> L66
            r2.p(r3)     // Catch: java.lang.Throwable -> L66
            wk.f r5 = r2.f82377b     // Catch: java.lang.Throwable -> L66
            byte[] r3 = r5.n(r3)     // Catch: java.lang.Throwable -> L66
            r1.f62969a = r3     // Catch: java.lang.Throwable -> L66
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L66
            r2.close()     // Catch: java.lang.Throwable -> L61
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L61
            T r0 = r0.f62969a     // Catch: java.lang.Throwable -> L63
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L63
            byte[] r0 = (byte[]) r0     // Catch: java.lang.Throwable -> L63
            r6.f67455c = r0     // Catch: java.lang.Throwable -> L63
            T r0 = r1.f62969a     // Catch: java.lang.Throwable -> L63
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.Throwable -> L63
            byte[] r0 = (byte[]) r0     // Catch: java.lang.Throwable -> L63
            r6.f67456d = r0     // Catch: java.lang.Throwable -> L63
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L61
            goto L14
        L61:
            r0 = move-exception
            goto L6d
        L63:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L61
            throw r0     // Catch: java.lang.Throwable -> L61
        L66:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L68
        L68:
            r1 = move-exception
            Bd.c.g(r2, r0)     // Catch: java.lang.Throwable -> L61
            throw r1     // Catch: java.lang.Throwable -> L61
        L6d:
            java.util.concurrent.CountDownLatch r6 = r6.f67454b
            r6.countDown()
            throw r0
    }
}
