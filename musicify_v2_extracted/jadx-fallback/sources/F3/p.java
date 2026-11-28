package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends F3.AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f3792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E8.h f3793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E8.h f3794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F3.n f3795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.net.HttpURLConnection f3796k;
    public java.io.InputStream l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3797m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3798n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3799o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3800p;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F3.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E8.h f3801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f3802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3804d;

        public a() {
                r1 = this;
                r1.<init>()
                E8.h r0 = new E8.h
                r0.<init>()
                r1.f3801a = r0
                r0 = 8000(0x1f40, float:1.121E-41)
                r1.f3803c = r0
                r1.f3804d = r0
                return
        }

        @Override // F3.f.a
        public final F3.f createDataSource() {
                r4 = this;
                F3.p r0 = new F3.p
                java.lang.String r1 = r4.f3802b
                int r2 = r4.f3803c
                int r3 = r4.f3804d
                E8.h r4 = r4.f3801a
                r0.<init>(r1, r2, r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Uf.AbstractC2498y<java.lang.String, java.util.List<java.lang.String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> f3805a;

        public b(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r1) {
                r0 = this;
                r0.<init>()
                r0.f3805a = r1
                return
        }

        @Override // Uf.AbstractC2499z
        public final java.lang.Object a() {
                r0 = this;
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r0.f3805a
                return r0
        }

        @Override // java.util.Map
        public final boolean containsKey(java.lang.Object r1) {
                r0 = this;
                if (r1 == 0) goto Lc
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r0.f3805a
                boolean r0 = r0.containsKey(r1)
                if (r0 == 0) goto Lc
                r0 = 1
                return r0
            Lc:
                r0 = 0
                return r0
        }

        @Override // java.util.Map
        public final boolean containsValue(java.lang.Object r2) {
                r1 = this;
                java.util.Set r1 = r1.entrySet()
                Uf.o r1 = (Uf.C2489o) r1
                java.util.Iterator r1 = r1.iterator()
                r1.getClass()
                if (r2 != 0) goto L22
            Lf:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r1.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r2 = r2.getValue()
                if (r2 != 0) goto Lf
                goto L38
            L22:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L3a
                java.lang.Object r0 = r1.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r0 = r0.getValue()
                boolean r0 = r2.equals(r0)
                if (r0 == 0) goto L22
            L38:
                r1 = 1
                return r1
            L3a:
                r1 = 0
                return r1
        }

        @Override // Uf.AbstractC2498y, java.util.Map
        public final java.util.Set<java.util.Map.Entry<java.lang.String, java.util.List<java.lang.String>>> entrySet() {
                r1 = this;
                java.util.Set r1 = super.entrySet()
                F3.q r0 = new F3.q
                r0.<init>()
                Uf.v0$a r1 = Uf.v0.b(r1, r0)
                return r1
        }

        @Override // java.util.Map
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r1 == 0) goto La
                boolean r0 = Uf.Y.a(r1, r0)
                if (r0 == 0) goto La
                r0 = 1
                return r0
            La:
                r0 = 0
                return r0
        }

        @Override // java.util.Map
        public final java.lang.Object get(java.lang.Object r1) {
                r0 = this;
                if (r1 != 0) goto L4
                r0 = 0
                return r0
            L4:
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r0.f3805a
                java.lang.Object r0 = r0.get(r1)
                java.util.List r0 = (java.util.List) r0
                return r0
        }

        @Override // java.util.Map
        public final int hashCode() {
                r0 = this;
                java.util.Set r0 = r0.entrySet()
                int r0 = Uf.v0.c(r0)
                return r0
        }

        @Override // Uf.AbstractC2498y, java.util.Map
        public final boolean isEmpty() {
                r2 = this;
                boolean r0 = super.isEmpty()
                r1 = 1
                if (r0 != 0) goto L19
                int r0 = super.size()
                if (r0 != r1) goto L17
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r2 = r2.f3805a
                r0 = 0
                boolean r2 = r2.containsKey(r0)
                if (r2 == 0) goto L17
                goto L19
            L17:
                r2 = 0
                return r2
            L19:
                return r1
        }

        @Override // Uf.AbstractC2498y, java.util.Map
        public final java.util.Set<java.lang.String> keySet() {
                r1 = this;
                java.util.Set r1 = super.keySet()
                F3.r r0 = new F3.r
                r0.<init>()
                Uf.v0$a r1 = Uf.v0.b(r1, r0)
                return r1
        }

        @Override // Uf.AbstractC2498y, java.util.Map
        public final int size() {
                r2 = this;
                int r0 = super.size()
                java.util.Map<java.lang.String, java.util.List<java.lang.String>> r2 = r2.f3805a
                r1 = 0
                boolean r2 = r2.containsKey(r1)
                int r0 = r0 - r2
                return r0
        }
    }

    public p(java.lang.String r2, int r3, int r4, E8.h r5) {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            r1.f3792g = r2
            r1.f3790e = r3
            r1.f3791f = r4
            r1.f3793h = r5
            E8.h r2 = new E8.h
            r2.<init>()
            r1.f3794i = r2
            return
    }

    @Override // F3.f
    public final long b(F3.n r25) throws F3.u {
            r24 = this;
            r1 = r24
            r0 = r25
            r1.f3795j = r0
            r12 = 0
            r1.f3800p = r12
            r1.f3799o = r12
            r24.e(r25)
            r14 = 1
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: java.io.IOException -> L1e1
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.io.IOException -> L1e1
            r4 = 36
            long r2 = r2.getId()     // Catch: java.io.IOException -> L1e1
            int r2 = (int) r2     // Catch: java.io.IOException -> L1e1
            android.net.TrafficStats.setThreadStatsTag(r2)     // Catch: java.io.IOException -> L1e1
            java.net.URL r2 = new java.net.URL     // Catch: java.io.IOException -> L1e1
            android.net.Uri r3 = r0.f3759a     // Catch: java.io.IOException -> L1e1
            java.lang.String r3 = r3.toString()     // Catch: java.io.IOException -> L1e1
            r2.<init>(r3)     // Catch: java.io.IOException -> L1e1
            int r3 = r0.f3767i     // Catch: java.io.IOException -> L1e1
            r3 = r3 & r14
            if (r3 != r14) goto L32
            r9 = r14
            goto L34
        L32:
            r3 = 0
            r9 = r3
        L34:
            java.util.Map<java.lang.String, java.lang.String> r11 = r0.f3763e     // Catch: java.io.IOException -> L1e1
            int r3 = r0.f3761c     // Catch: java.io.IOException -> L1e1
            byte[] r4 = r0.f3762d     // Catch: java.io.IOException -> L1e1
            long r5 = r0.f3764f     // Catch: java.io.IOException -> L1e1
            long r7 = r0.f3765g     // Catch: java.io.IOException -> L1e1
            r10 = 1
            java.net.HttpURLConnection r2 = r1.h(r2, r3, r4, r5, r7, r9, r10, r11)     // Catch: java.io.IOException -> L1e1
            r1.f3796k = r2     // Catch: java.io.IOException -> L1e1
            int r3 = r2.getResponseCode()     // Catch: java.io.IOException -> L1e1
            r1.f3798n = r3     // Catch: java.io.IOException -> L1e1
            r2.getResponseMessage()     // Catch: java.io.IOException -> L1e1
            int r3 = r1.f3798n
            java.lang.String r4 = "Content-Range"
            r5 = 200(0xc8, float:2.8E-43)
            r6 = -1
            long r8 = r0.f3764f
            long r10 = r0.f3765g
            if (r3 < r5) goto L60
            r15 = 299(0x12b, float:4.19E-43)
            if (r3 <= r15) goto L66
        L60:
            r16 = r6
            r18 = r12
            goto L17b
        L66:
            r2.getContentType()
            int r3 = r1.f3798n
            if (r3 != r5) goto L72
            int r3 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r3 == 0) goto L72
            goto L73
        L72:
            r8 = r12
        L73:
            java.lang.String r3 = "Content-Encoding"
            java.lang.String r3 = r2.getHeaderField(r3)
            java.lang.String r5 = "gzip"
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 != 0) goto L13e
            int r5 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r5 == 0) goto L89
            r1.f3799o = r10
            goto L140
        L89:
            java.lang.String r5 = "Content-Length"
            java.lang.String r5 = r2.getHeaderField(r5)
            java.lang.String r4 = r2.getHeaderField(r4)
            java.util.regex.Pattern r10 = F3.x.f3813a
            java.lang.String r10 = "Inconsistent headers ["
            boolean r11 = android.text.TextUtils.isEmpty(r5)
            java.lang.String r15 = "]"
            if (r11 != 0) goto Lc1
            long r16 = java.lang.Long.parseLong(r5)     // Catch: java.lang.NumberFormatException -> Laa
            r22 = r16
            r16 = r6
            r6 = r22
            goto Lc5
        Laa:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r16 = r6
            java.lang.String r6 = "Unexpected Content-Length ["
            r11.<init>(r6)
            r11.append(r5)
            r11.append(r15)
            java.lang.String r6 = r11.toString()
            C3.C1005x.d(r6)
            goto Lc3
        Lc1:
            r16 = r6
        Lc3:
            r6 = r16
        Lc5:
            boolean r11 = android.text.TextUtils.isEmpty(r4)
            if (r11 != 0) goto L133
            java.util.regex.Pattern r11 = F3.x.f3813a
            java.util.regex.Matcher r11 = r11.matcher(r4)
            boolean r18 = r11.matches()
            if (r18 == 0) goto L133
            r18 = r12
            r12 = 2
            java.lang.String r12 = r11.group(r12)     // Catch: java.lang.NumberFormatException -> L11f
            r12.getClass()     // Catch: java.lang.NumberFormatException -> L11f
            long r12 = java.lang.Long.parseLong(r12)     // Catch: java.lang.NumberFormatException -> L11f
            java.lang.String r11 = r11.group(r14)     // Catch: java.lang.NumberFormatException -> L11f
            r11.getClass()     // Catch: java.lang.NumberFormatException -> L11f
            long r20 = java.lang.Long.parseLong(r11)     // Catch: java.lang.NumberFormatException -> L11f
            long r12 = r12 - r20
            r20 = 1
            long r12 = r12 + r20
            int r11 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r11 >= 0) goto Lfc
            r6 = r12
            goto L133
        Lfc:
            int r11 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r11 == 0) goto L133
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L11f
            r11.<init>(r10)     // Catch: java.lang.NumberFormatException -> L11f
            r11.append(r5)     // Catch: java.lang.NumberFormatException -> L11f
            java.lang.String r5 = "] ["
            r11.append(r5)     // Catch: java.lang.NumberFormatException -> L11f
            r11.append(r4)     // Catch: java.lang.NumberFormatException -> L11f
            r11.append(r15)     // Catch: java.lang.NumberFormatException -> L11f
            java.lang.String r5 = r11.toString()     // Catch: java.lang.NumberFormatException -> L11f
            C3.C1005x.g(r5)     // Catch: java.lang.NumberFormatException -> L11f
            long r6 = java.lang.Math.max(r6, r12)     // Catch: java.lang.NumberFormatException -> L11f
            goto L133
        L11f:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r10 = "Unexpected Content-Range ["
            r5.<init>(r10)
            r5.append(r4)
            r5.append(r15)
            java.lang.String r4 = r5.toString()
            C3.C1005x.d(r4)
        L133:
            int r4 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r4 == 0) goto L139
            long r6 = r6 - r8
            goto L13b
        L139:
            r6 = r16
        L13b:
            r1.f3799o = r6
            goto L140
        L13e:
            r1.f3799o = r10
        L140:
            r4 = 2000(0x7d0, float:2.803E-42)
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.io.IOException -> L154
            r1.l = r2     // Catch: java.io.IOException -> L154
            if (r3 == 0) goto L156
            java.util.zip.GZIPInputStream r2 = new java.util.zip.GZIPInputStream     // Catch: java.io.IOException -> L154
            java.io.InputStream r3 = r1.l     // Catch: java.io.IOException -> L154
            r2.<init>(r3)     // Catch: java.io.IOException -> L154
            r1.l = r2     // Catch: java.io.IOException -> L154
            goto L156
        L154:
            r0 = move-exception
            goto L172
        L156:
            r1.f3797m = r14
            r24.f(r25)
            r1.i(r8)     // Catch: java.io.IOException -> L161
            long r0 = r1.f3799o
            return r0
        L161:
            r0 = move-exception
            r1.g()
            boolean r1 = r0 instanceof F3.u
            if (r1 == 0) goto L16c
            F3.u r0 = (F3.u) r0
            throw r0
        L16c:
            F3.u r1 = new F3.u
            r1.<init>(r4, r14, r0)
            throw r1
        L172:
            r1.g()
            F3.u r1 = new F3.u
            r1.<init>(r4, r14, r0)
            throw r1
        L17b:
            java.util.Map r3 = r2.getHeaderFields()
            int r5 = r1.f3798n
            r6 = 416(0x1a0, float:5.83E-43)
            if (r5 != r6) goto L1ba
            java.lang.String r4 = r2.getHeaderField(r4)
            java.util.regex.Pattern r5 = F3.x.f3813a
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L194
        L191:
            r4 = r16
            goto L1ab
        L194:
            java.util.regex.Pattern r5 = F3.x.f3814b
            java.util.regex.Matcher r4 = r5.matcher(r4)
            boolean r5 = r4.matches()
            if (r5 == 0) goto L191
            java.lang.String r4 = r4.group(r14)
            r4.getClass()
            long r4 = java.lang.Long.parseLong(r4)
        L1ab:
            int r4 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r4 != 0) goto L1ba
            r1.f3797m = r14
            r24.f(r25)
            int r0 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r0 == 0) goto L1b9
            return r10
        L1b9:
            return r18
        L1ba:
            java.io.InputStream r0 = r2.getErrorStream()
            if (r0 == 0) goto L1c4
            Vf.b.b(r0)     // Catch: java.io.IOException -> L1c7
            goto L1c9
        L1c4:
            int r0 = C3.d0.f1720a     // Catch: java.io.IOException -> L1c7
            goto L1c9
        L1c7:
            int r0 = C3.d0.f1720a
        L1c9:
            r1.g()
            int r0 = r1.f3798n
            if (r0 != r6) goto L1d8
            F3.k r0 = new F3.k
            r2 = 2008(0x7d8, float:2.814E-42)
            r0.<init>(r2)
            goto L1d9
        L1d8:
            r0 = 0
        L1d9:
            F3.w r2 = new F3.w
            int r1 = r1.f3798n
            r2.<init>(r1, r0, r3)
            throw r2
        L1e1:
            r0 = move-exception
            r1.g()
            F3.u r0 = F3.u.a(r14, r0)
            throw r0
    }

    @Override // F3.f
    public final void close() throws F3.u {
            r6 = this;
            r0 = 0
            r1 = 0
            java.io.InputStream r2 = r6.l     // Catch: java.lang.Throwable -> La
            if (r2 == 0) goto L18
            r2.close()     // Catch: java.lang.Throwable -> La java.io.IOException -> Lc
            goto L18
        La:
            r2 = move-exception
            goto L2e
        Lc:
            r2 = move-exception
            F3.u r3 = new F3.u     // Catch: java.lang.Throwable -> La
            int r4 = C3.d0.f1720a     // Catch: java.lang.Throwable -> La
            r4 = 2000(0x7d0, float:2.803E-42)
            r5 = 3
            r3.<init>(r4, r5, r2)     // Catch: java.lang.Throwable -> La
            throw r3     // Catch: java.lang.Throwable -> La
        L18:
            r6.l = r1
            r6.g()
            boolean r2 = r6.f3797m
            if (r2 == 0) goto L26
            r6.f3797m = r0
            r6.d()
        L26:
            r6.f3796k = r1
            r6.f3795j = r1
            android.net.TrafficStats.clearThreadStatsTag()
            return
        L2e:
            r6.l = r1
            r6.g()
            boolean r3 = r6.f3797m
            if (r3 == 0) goto L3c
            r6.f3797m = r0
            r6.d()
        L3c:
            r6.f3796k = r1
            r6.f3795j = r1
            android.net.TrafficStats.clearThreadStatsTag()
            throw r2
    }

    public final void g() {
            r1 = this;
            java.net.HttpURLConnection r1 = r1.f3796k
            if (r1 == 0) goto Le
            r1.disconnect()     // Catch: java.lang.Exception -> L8
            return
        L8:
            r1 = move-exception
            java.lang.String r0 = "Unexpected error while disconnecting"
            C3.C1005x.e(r0, r1)
        Le:
            return
    }

    @Override // F3.f
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r1 = this;
            java.net.HttpURLConnection r1 = r1.f3796k
            if (r1 != 0) goto L7
            Uf.m0 r1 = Uf.m0.f22823g
            return r1
        L7:
            F3.p$b r0 = new F3.p$b
            java.util.Map r1 = r1.getHeaderFields()
            r0.<init>(r1)
            return r0
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r1 = this;
            java.net.HttpURLConnection r0 = r1.f3796k
            if (r0 == 0) goto L11
            java.net.URL r1 = r0.getURL()
            java.lang.String r1 = r1.toString()
            android.net.Uri r1 = android.net.Uri.parse(r1)
            return r1
        L11:
            F3.n r1 = r1.f3795j
            if (r1 == 0) goto L18
            android.net.Uri r1 = r1.f3759a
            return r1
        L18:
            r1 = 0
            return r1
    }

    public final java.net.HttpURLConnection h(java.net.URL r4, int r5, byte[] r6, long r7, long r9, boolean r11, boolean r12, java.util.Map<java.lang.String, java.lang.String> r13) throws java.io.IOException {
            r3 = this;
            java.net.URLConnection r4 = r4.openConnection()
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4
            int r0 = r3.f3790e
            r4.setConnectTimeout(r0)
            int r0 = r3.f3791f
            r4.setReadTimeout(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            E8.h r1 = r3.f3793h
            if (r1 == 0) goto L20
            java.util.Map r1 = r1.a()
            r0.putAll(r1)
        L20:
            E8.h r1 = r3.f3794i
            java.util.Map r1 = r1.a()
            r0.putAll(r1)
            r0.putAll(r13)
            java.util.Set r13 = r0.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L34:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r0 = r13.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r4.setRequestProperty(r1, r0)
            goto L34
        L50:
            java.util.regex.Pattern r13 = F3.x.f3813a
            r0 = 0
            int r13 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            r0 = -1
            if (r13 != 0) goto L60
            int r13 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r13 != 0) goto L60
            r7 = 0
            goto L77
        L60:
            java.lang.String r13 = "bytes="
            java.lang.String r2 = "-"
            java.lang.StringBuilder r13 = H.C1151a.g(r7, r13, r2)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 == 0) goto L73
            long r7 = r7 + r9
            r9 = 1
            long r7 = r7 - r9
            r13.append(r7)
        L73:
            java.lang.String r7 = r13.toString()
        L77:
            if (r7 == 0) goto L7e
            java.lang.String r8 = "Range"
            r4.setRequestProperty(r8, r7)
        L7e:
            java.lang.String r3 = r3.f3792g
            if (r3 == 0) goto L87
            java.lang.String r7 = "User-Agent"
            r4.setRequestProperty(r7, r3)
        L87:
            if (r11 == 0) goto L8c
            java.lang.String r3 = "gzip"
            goto L8e
        L8c:
            java.lang.String r3 = "identity"
        L8e:
            java.lang.String r7 = "Accept-Encoding"
            r4.setRequestProperty(r7, r3)
            r4.setInstanceFollowRedirects(r12)
            r3 = 1
            if (r6 == 0) goto L9b
            r7 = r3
            goto L9c
        L9b:
            r7 = 0
        L9c:
            r4.setDoOutput(r7)
            int r7 = F3.n.f3758j
            if (r5 == r3) goto Lb5
            r3 = 2
            if (r5 == r3) goto Lb2
            r3 = 3
            if (r5 != r3) goto Lac
            java.lang.String r3 = "HEAD"
            goto Lb7
        Lac:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            r3.<init>()
            throw r3
        Lb2:
            java.lang.String r3 = "POST"
            goto Lb7
        Lb5:
            java.lang.String r3 = "GET"
        Lb7:
            r4.setRequestMethod(r3)
            if (r6 == 0) goto Lce
            int r3 = r6.length
            r4.setFixedLengthStreamingMode(r3)
            r4.connect()
            java.io.OutputStream r3 = r4.getOutputStream()
            r3.write(r6)
            r3.close()
            return r4
        Lce:
            r4.connect()
            return r4
    }

    public final void i(long r8) throws java.io.IOException {
            r7 = this;
            r0 = 0
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r2 != 0) goto L7
            goto L45
        L7:
            r2 = 4096(0x1000, float:5.74E-42)
            byte[] r3 = new byte[r2]
        Lb:
            int r4 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r4 <= 0) goto L45
            long r4 = (long) r2
            long r4 = java.lang.Math.min(r8, r4)
            int r4 = (int) r4
            java.io.InputStream r5 = r7.l
            int r6 = C3.d0.f1720a
            r6 = 0
            int r4 = r5.read(r3, r6, r4)
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            boolean r5 = r5.isInterrupted()
            if (r5 != 0) goto L37
            r5 = -1
            if (r4 == r5) goto L31
            long r5 = (long) r4
            long r8 = r8 - r5
            r7.c(r4)
            goto Lb
        L31:
            F3.u r7 = new F3.u
            r7.<init>()
            throw r7
        L37:
            F3.u r7 = new F3.u
            java.io.InterruptedIOException r8 = new java.io.InterruptedIOException
            r8.<init>()
            r9 = 2000(0x7d0, float:2.803E-42)
            r0 = 1
            r7.<init>(r9, r0, r8)
            throw r7
        L45:
            return
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r7, int r8, int r9) throws F3.u {
            r6 = this;
            if (r9 != 0) goto L4
            r6 = 0
            return r6
        L4:
            long r0 = r6.f3799o     // Catch: java.io.IOException -> L32
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = -1
            if (r2 == 0) goto L1d
            long r4 = r6.f3800p     // Catch: java.io.IOException -> L32
            long r0 = r0 - r4
            r4 = 0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L17
            goto L27
        L17:
            long r4 = (long) r9     // Catch: java.io.IOException -> L32
            long r0 = java.lang.Math.min(r4, r0)     // Catch: java.io.IOException -> L32
            int r9 = (int) r0     // Catch: java.io.IOException -> L32
        L1d:
            java.io.InputStream r0 = r6.l     // Catch: java.io.IOException -> L32
            int r1 = C3.d0.f1720a     // Catch: java.io.IOException -> L32
            int r7 = r0.read(r7, r8, r9)     // Catch: java.io.IOException -> L32
            if (r7 != r3) goto L28
        L27:
            return r3
        L28:
            long r8 = r6.f3800p     // Catch: java.io.IOException -> L32
            long r0 = (long) r7     // Catch: java.io.IOException -> L32
            long r8 = r8 + r0
            r6.f3800p = r8     // Catch: java.io.IOException -> L32
            r6.c(r7)     // Catch: java.io.IOException -> L32
            return r7
        L32:
            r6 = move-exception
            int r7 = C3.d0.f1720a
            r7 = 2
            F3.u r6 = F3.u.a(r7, r6)
            throw r6
    }
}
