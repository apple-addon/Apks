package kk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f62957a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final jk.t f62958b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jk.E f62959c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wk.x f62960d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.TimeZone f62961e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Gj.n f62962f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f62963g = null;

    static {
            r0 = 0
            byte[] r1 = new byte[r0]
            kk.b.f62957a = r1
            java.lang.String[] r2 = new java.lang.String[r0]
            jk.t r2 = jk.t.b.c(r2)
            kk.b.f62958b = r2
            wk.f r2 = new wk.f
            r2.<init>()
            r2.c0(r0, r1)
            long r3 = (long) r0
            jk.E r5 = new jk.E
            r9 = 0
            r5.<init>(r9, r3, r2)
            kk.b.f62959c = r5
            r5 = r3
            r7 = r3
            c(r3, r5, r7)
            jk.B r2 = new jk.B
            r2.<init>(r0, r9, r1)
            wk.i r1 = wk.C6719i.f82416d
            java.lang.String r1 = "efbbbf"
            wk.i r1 = wk.C6719i.a.b(r1)
            java.lang.String r2 = "feff"
            wk.i r2 = wk.C6719i.a.b(r2)
            java.lang.String r3 = "fffe"
            wk.i r3 = wk.C6719i.a.b(r3)
            java.lang.String r4 = "0000ffff"
            wk.i r4 = wk.C6719i.a.b(r4)
            java.lang.String r5 = "ffff0000"
            wk.i r5 = wk.C6719i.a.b(r5)
            wk.i[] r1 = new wk.C6719i[]{r1, r2, r3, r4, r5}
            java.util.ArrayList r6 = p042bi.n.p0(r1)
            p042bi.s.O(r6)
            int r2 = r6.size()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>(r2)
            r3 = r0
        L5d:
            if (r3 >= r2) goto L6a
            r4 = -1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r9.add(r4)
            int r3 = r3 + 1
            goto L5d
        L6a:
            r2 = r0
            r3 = r2
        L6c:
            r10 = 5
            if (r2 >= r10) goto L82
            r4 = r1[r2]
            int r5 = r3 + 1
            int r4 = p042bi.o.q(r6, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r9.set(r4, r3)
            int r2 = r2 + 1
            r3 = r5
            goto L6c
        L82:
            java.lang.Object r2 = r6.get(r0)
            wk.i r2 = (wk.C6719i) r2
            int r2 = r2.n()
            if (r2 <= 0) goto L15e
            r2 = r0
        L8f:
            int r3 = r6.size()
            if (r2 >= r3) goto L100
            java.lang.Object r3 = r6.get(r2)
            wk.i r3 = (wk.C6719i) r3
            int r4 = r2 + 1
            r5 = r4
        L9e:
            int r7 = r6.size()
            if (r5 >= r7) goto Lfe
            java.lang.Object r7 = r6.get(r5)
            wk.i r7 = (wk.C6719i) r7
            r7.getClass()
            java.lang.String r8 = "prefix"
            kotlin.jvm.internal.l.g(r3, r8)
            int r8 = r3.n()
            boolean r8 = r7.w(r0, r3, r8)
            if (r8 == 0) goto Lfe
            int r8 = r7.n()
            int r11 = r3.n()
            if (r8 == r11) goto Le6
            java.lang.Object r7 = r9.get(r5)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            java.lang.Object r8 = r9.get(r2)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r7 <= r8) goto Le3
            r6.remove(r5)
            r9.remove(r5)
            goto L9e
        Le3:
            int r5 = r5 + 1
            goto L9e
        Le6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "duplicate option: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        Lfe:
            r2 = r4
            goto L8f
        L100:
            wk.f r4 = new wk.f
            r4.<init>()
            int r8 = r6.size()
            r7 = 0
            r2 = 0
            r5 = 0
            wk.x.a.a(r2, r4, r5, r6, r7, r8, r9)
            long r2 = r4.f82414b
            r5 = 4
            long r5 = (long) r5
            long r2 = r2 / r5
            int r2 = (int) r2
            int[] r3 = new int[r2]
        L118:
            if (r0 >= r2) goto L123
            int r5 = r4.t()
            r3[r0] = r5
            int r0 = r0 + 1
            goto L118
        L123:
            wk.x r0 = new wk.x
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r10)
            java.lang.String r2 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            wk.i[] r1 = (wk.C6719i[]) r1
            r0.<init>(r1, r3)
            kk.b.f62960d = r0
            java.lang.String r0 = "GMT"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            kotlin.jvm.internal.l.d(r0)
            kk.b.f62961e = r0
            Gj.n r0 = new Gj.n
            java.lang.String r1 = "([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)"
            r0.<init>(r1)
            kk.b.f62962f = r0
            java.lang.Class<jk.y> r0 = jk.y.class
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = "okhttp3."
            java.lang.String r0 = Gj.A.V(r0, r1)
            java.lang.String r1 = "Client"
            java.lang.String r0 = Gj.A.W(r0, r1)
            kk.b.f62963g = r0
            return
        L15e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "the empty byte string is not a supported option"
            r0.<init>(r1)
            throw r0
    }

    public static final boolean a(jk.u r2, jk.u r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r2.f61455d
            java.lang.String r1 = r3.f61455d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L26
            int r0 = r2.f61456e
            int r1 = r3.f61456e
            if (r0 != r1) goto L26
            java.lang.String r2 = r2.f61452a
            java.lang.String r3 = r3.f61452a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L26
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    public static final int b(java.lang.String r5, long r6, java.util.concurrent.TimeUnit r8) {
            r0 = 0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 < 0) goto L44
            if (r8 == 0) goto L3c
            long r6 = r8.toMillis(r6)
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r8 > 0) goto L2c
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r8 != 0) goto L2a
            if (r2 > 0) goto L1a
            goto L2a
        L1a:
            java.lang.String r6 = " too small."
            java.lang.String r5 = r5.concat(r6)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L2a:
            int r5 = (int) r6
            return r5
        L2c:
            java.lang.String r6 = " too large."
            java.lang.String r5 = r5.concat(r6)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L3c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "unit == null"
            r5.<init>(r6)
            throw r5
        L44:
            java.lang.String r6 = " < 0"
            java.lang.String r5 = r5.concat(r6)
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public static final void c(long r4, long r6, long r8) {
            long r0 = r6 | r8
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L12
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 > 0) goto L12
            long r4 = r4 - r6
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r4 < 0) goto L12
            return
        L12:
            java.lang.ArrayIndexOutOfBoundsException r4 = new java.lang.ArrayIndexOutOfBoundsException
            r4.<init>()
            throw r4
    }

    public static final void d(java.io.Closeable r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.close()     // Catch: java.lang.Exception -> L8 java.lang.RuntimeException -> L9
        L8:
            return
        L9:
            r1 = move-exception
            throw r1
    }

    public static final void e(java.net.Socket r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.close()     // Catch: java.lang.RuntimeException -> L9 java.lang.Exception -> L16 java.lang.AssertionError -> L18
            return
        L9:
            r2 = move-exception
            java.lang.String r0 = r2.getMessage()
            java.lang.String r1 = "bio == null"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L17
        L16:
            return
        L17:
            throw r2
        L18:
            r2 = move-exception
            throw r2
    }

    public static final int f(int r1, int r2, java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
        L5:
            if (r1 >= r2) goto L15
            char r0 = r3.charAt(r1)
            boolean r0 = Gj.A.G(r4, r0)
            if (r0 == 0) goto L12
            return r1
        L12:
            int r1 = r1 + 1
            goto L5
        L15:
            return r2
    }

    public static final int g(java.lang.String r1, char r2, int r3, int r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
        L5:
            if (r3 >= r4) goto L11
            char r0 = r1.charAt(r3)
            if (r0 != r2) goto Le
            return r3
        Le:
            int r3 = r3 + 1
            goto L5
        L11:
            return r4
    }

    public static final boolean h(wk.I r2) {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r1 = "timeUnit"
            kotlin.jvm.internal.l.g(r0, r1)
            r0 = 100
            boolean r2 = u(r2, r0)     // Catch: java.io.IOException -> Le
            return r2
        Le:
            r2 = 0
            return r2
    }

    public static final java.lang.String i(java.lang.String r2, java.lang.Object... r3) {
            java.lang.String r0 = "format"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Locale r0 = java.util.Locale.US
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            int r1 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
            java.lang.String r2 = java.lang.String.format(r0, r2, r3)
            return r2
    }

    public static final boolean j(java.lang.String[] r6, java.lang.String[] r7, java.util.Comparator<? super java.lang.String> r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r6.length
            r1 = 0
            if (r0 != 0) goto La
            goto L31
        La:
            if (r7 == 0) goto L31
            int r0 = r7.length
            if (r0 != 0) goto L10
            goto L31
        L10:
            int r0 = r6.length
            r2 = r1
        L12:
            if (r2 >= r0) goto L31
            r3 = r6[r2]
            kotlin.jvm.internal.b r4 = D1.c.s(r7)
        L1a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L2e
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r8.compare(r3, r5)
            if (r5 != 0) goto L1a
            r6 = 1
            return r6
        L2e:
            int r2 = r2 + 1
            goto L12
        L31:
            return r1
    }

    public static final long k(jk.D r2) {
            jk.t r2 = r2.f61298f
            java.lang.String r0 = "Content-Length"
            java.lang.String r2 = r2.d(r0)
            r0 = -1
            if (r2 == 0) goto L10
            long r0 = java.lang.Long.parseLong(r2)     // Catch: java.lang.NumberFormatException -> L10
        L10:
            return r0
    }

    @java.lang.SafeVarargs
    public static final <T> java.util.List<T> l(T... r1) {
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r1 = r1.clone()
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r0 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.util.List r1 = p042bi.o.t(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            java.lang.String r0 = "unmodifiableList(listOf(*elements.clone()))"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final int m(java.lang.String r4) {
            int r0 = r4.length()
            r1 = 0
        L5:
            if (r1 >= r0) goto L20
            char r2 = r4.charAt(r1)
            r3 = 31
            int r3 = kotlin.jvm.internal.l.h(r2, r3)
            if (r3 <= 0) goto L1f
            r3 = 127(0x7f, float:1.78E-43)
            int r2 = kotlin.jvm.internal.l.h(r2, r3)
            if (r2 < 0) goto L1c
            goto L1f
        L1c:
            int r1 = r1 + 1
            goto L5
        L1f:
            return r1
        L20:
            r4 = -1
            return r4
    }

    public static final int n(int r2, int r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
        L5:
            if (r2 >= r3) goto L27
            char r0 = r4.charAt(r2)
            r1 = 9
            if (r0 != r1) goto L10
            goto L23
        L10:
            r1 = 10
            if (r0 != r1) goto L15
            goto L23
        L15:
            r1 = 12
            if (r0 != r1) goto L1a
            goto L23
        L1a:
            r1 = 13
            if (r0 != r1) goto L1f
            goto L23
        L1f:
            r1 = 32
            if (r0 != r1) goto L26
        L23:
            int r2 = r2 + 1
            goto L5
        L26:
            return r2
        L27:
            return r3
    }

    public static final int o(int r2, int r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r3 = r3 + (-1)
            if (r2 > r3) goto L2d
        L9:
            char r0 = r4.charAt(r3)
            r1 = 9
            if (r0 != r1) goto L12
            goto L25
        L12:
            r1 = 10
            if (r0 != r1) goto L17
            goto L25
        L17:
            r1 = 12
            if (r0 != r1) goto L1c
            goto L25
        L1c:
            r1 = 13
            if (r0 != r1) goto L21
            goto L25
        L21:
            r1 = 32
            if (r0 != r1) goto L2a
        L25:
            if (r3 == r2) goto L2d
            int r3 = r3 + (-1)
            goto L9
        L2a:
            int r3 = r3 + 1
            return r3
        L2d:
            return r2
    }

    public static final java.lang.String[] p(java.lang.String[] r8, java.lang.String[] r9, java.util.Comparator<? super java.lang.String> r10) {
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r1 = r8.length
            r2 = 0
            r3 = r2
        Ld:
            if (r3 >= r1) goto L27
            r4 = r8[r3]
            int r5 = r9.length
            r6 = r2
        L13:
            if (r6 >= r5) goto L24
            r7 = r9[r6]
            int r7 = r10.compare(r4, r7)
            if (r7 != 0) goto L21
            r0.add(r4)
            goto L24
        L21:
            int r6 = r6 + 1
            goto L13
        L24:
            int r3 = r3 + 1
            goto Ld
        L27:
            java.lang.String[] r8 = new java.lang.String[r2]
            java.lang.Object[] r8 = r0.toArray(r8)
            java.lang.String[] r8 = (java.lang.String[]) r8
            return r8
    }

    public static final boolean q(java.lang.String r1) {
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "Authorization"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 != 0) goto L28
            java.lang.String r0 = "Cookie"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 != 0) goto L28
            java.lang.String r0 = "Proxy-Authorization"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 != 0) goto L28
            java.lang.String r0 = "Set-Cookie"
            boolean r1 = r1.equalsIgnoreCase(r0)
            if (r1 == 0) goto L26
            goto L28
        L26:
            r1 = 0
            return r1
        L28:
            r1 = 1
            return r1
    }

    public static final int r(char r2) {
            r0 = 48
            if (r0 > r2) goto La
            r1 = 58
            if (r2 >= r1) goto La
            int r2 = r2 - r0
            return r2
        La:
            r0 = 97
            if (r0 > r2) goto L15
            r0 = 103(0x67, float:1.44E-43)
            if (r2 >= r0) goto L15
            int r2 = r2 + (-87)
            return r2
        L15:
            r0 = 65
            if (r0 > r2) goto L20
            r0 = 71
            if (r2 >= r0) goto L20
            int r2 = r2 + (-55)
            return r2
        L20:
            r2 = -1
            return r2
    }

    public static final java.nio.charset.Charset s(wk.InterfaceC6718h r1, java.nio.charset.Charset r2) throws java.io.IOException {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "default"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.x r0 = kk.b.f62960d
            int r1 = r1.x0(r0)
            r0 = -1
            if (r1 == r0) goto L6b
            if (r1 == 0) goto L63
            r2 = 1
            if (r1 == r2) goto L5b
            r2 = 2
            if (r1 == r2) goto L53
            r2 = 3
            java.lang.String r0 = "forName(...)"
            if (r1 == r2) goto L3e
            r2 = 4
            if (r1 != r2) goto L38
            Gj.b r1 = Gj.C1150b.f5516a
            r1.getClass()
            java.nio.charset.Charset r1 = Gj.C1150b.f5518c
            if (r1 != 0) goto L37
            java.lang.String r1 = "UTF-32LE"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            kotlin.jvm.internal.l.f(r1, r0)
            Gj.C1150b.f5518c = r1
        L37:
            return r1
        L38:
            java.lang.AssertionError r1 = new java.lang.AssertionError
            r1.<init>()
            throw r1
        L3e:
            Gj.b r1 = Gj.C1150b.f5516a
            r1.getClass()
            java.nio.charset.Charset r1 = Gj.C1150b.f5519d
            if (r1 != 0) goto L52
            java.lang.String r1 = "UTF-32BE"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            kotlin.jvm.internal.l.f(r1, r0)
            Gj.C1150b.f5519d = r1
        L52:
            return r1
        L53:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_16LE
            java.lang.String r2 = "UTF_16LE"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
        L5b:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_16BE
            java.lang.String r2 = "UTF_16BE"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
        L63:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r2 = "UTF_8"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
        L6b:
            return r2
    }

    public static final int t(wk.C r2) throws java.io.IOException {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            byte r0 = r2.c()
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r0 = r0 << 16
            byte r1 = r2.c()
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            byte r2 = r2.c()
            r2 = r2 & 255(0xff, float:3.57E-43)
            r2 = r2 | r0
            return r2
    }

    public static final boolean u(wk.I r12, int r13) throws java.io.IOException {
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.String r1 = "timeUnit"
            kotlin.jvm.internal.l.g(r0, r1)
            long r1 = java.lang.System.nanoTime()
            wk.J r3 = r12.q()
            boolean r3 = r3.e()
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 == 0) goto L24
            wk.J r3 = r12.q()
            long r6 = r3.c()
            long r6 = r6 - r1
            goto L25
        L24:
            r6 = r4
        L25:
            wk.J r3 = r12.q()
            long r8 = (long) r13
            long r8 = r0.toNanos(r8)
            long r8 = java.lang.Math.min(r6, r8)
            long r8 = r8 + r1
            r3.d(r8)
            wk.f r13 = new wk.f     // Catch: java.lang.Throwable -> L4b java.io.InterruptedIOException -> L78
            r13.<init>()     // Catch: java.lang.Throwable -> L4b java.io.InterruptedIOException -> L78
        L3b:
            r8 = 8192(0x2000, double:4.0474E-320)
            long r8 = r12.m0(r13, r8)     // Catch: java.lang.Throwable -> L4b java.io.InterruptedIOException -> L78
            r10 = -1
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 == 0) goto L4d
            r13.a()     // Catch: java.lang.Throwable -> L4b java.io.InterruptedIOException -> L78
            goto L3b
        L4b:
            r13 = move-exception
            goto L63
        L4d:
            int r13 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r0 = 1
            if (r13 != 0) goto L5a
            wk.J r12 = r12.q()
            r12.a()
            return r0
        L5a:
            wk.J r12 = r12.q()
            long r1 = r1 + r6
            r12.d(r1)
            return r0
        L63:
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 != 0) goto L6f
            wk.J r12 = r12.q()
            r12.a()
            goto L77
        L6f:
            wk.J r12 = r12.q()
            long r1 = r1 + r6
            r12.d(r1)
        L77:
            throw r13
        L78:
            int r13 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r13 != 0) goto L84
            wk.J r12 = r12.q()
            r12.a()
            goto L8c
        L84:
            wk.J r12 = r12.q()
            long r1 = r1 + r6
            r12.d(r1)
        L8c:
            r12 = 0
            return r12
    }

    public static final jk.t v(java.util.List<qk.c> r3) {
            jk.t$a r0 = new jk.t$a
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r3.next()
            qk.c r1 = (qk.c) r1
            wk.i r2 = r1.f74503a
            java.lang.String r2 = r2.A()
            wk.i r1 = r1.f74504b
            java.lang.String r1 = r1.A()
            r0.c(r2, r1)
            goto L9
        L25:
            jk.t r3 = r0.e()
            return r3
    }

    public static final java.lang.String w(jk.u r3, boolean r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            java.lang.String r1 = r3.f61455d
            java.lang.String r2 = ":"
            boolean r0 = Gj.A.F(r1, r2, r0)
            if (r0 == 0) goto L18
            java.lang.String r0 = "["
            r2 = 93
            java.lang.String r1 = J3.J.c(r2, r0, r1)
        L18:
            int r0 = r3.f61456e
            if (r4 != 0) goto L3e
            java.lang.String r3 = r3.f61452a
            java.lang.String r4 = "scheme"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = "http"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L2e
            r3 = 80
            goto L3a
        L2e:
            java.lang.String r4 = "https"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L39
            r3 = 443(0x1bb, float:6.21E-43)
            goto L3a
        L39:
            r3 = -1
        L3a:
            if (r0 == r3) goto L3d
            goto L3e
        L3d:
            return r1
        L3e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r4 = 58
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            return r3
    }

    public static final <T> java.util.List<T> x(java.util.List<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.ArrayList r1 = p042bi.v.O0(r1)
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            java.lang.String r0 = "unmodifiableList(toMutableList())"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final int y(int r2, java.lang.String r3) {
            if (r3 == 0) goto L1a
            long r2 = java.lang.Long.parseLong(r3)     // Catch: java.lang.NumberFormatException -> L1a
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L11
            r2 = 2147483647(0x7fffffff, float:NaN)
            return r2
        L11:
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L19
            r2 = 0
            return r2
        L19:
            int r2 = (int) r2
        L1a:
            return r2
    }

    public static final java.lang.String z(int r1, int r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int r1 = n(r1, r2, r3)
            int r2 = o(r1, r2, r3)
            java.lang.String r1 = r3.substring(r1, r2)
            java.lang.String r2 = "this as java.lang.String…ing(startIndex, endIndex)"
            kotlin.jvm.internal.l.f(r1, r2)
            return r1
    }
}
