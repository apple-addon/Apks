package p382sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements p382sb.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f75576c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.y f75577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jk.y f75578b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75579a = null;

        static {
                com.apple.android.music.storeapi.modelprivate.Request$Method[] r0 = com.apple.android.music.storeapi.modelprivate.Request.Method.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Put     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Patch     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Connect     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Delete     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Options     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Trace     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                sb.g.a.f75579a = r0
                return
        }
    }

    public g() {
            r6 = this;
            r6.<init>()
            jk.y$a r0 = new jk.y$a
            r0.<init>()
            I.k1 r1 = new I.k1
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS
            r3 = 20
            r1.<init>(r3, r2)
            r0.f61524b = r1
            lb.a r1 = Oc.c.h()
            boolean r1 = r1.m()
            if (r1 == 0) goto L24
            lb.a r1 = Oc.c.h()
            r1.n()
        L24:
            java.net.Proxy r1 = r0.f61534m
            r3 = 0
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L2f
            r0.f61522C = r3
        L2f:
            r0.f61534m = r3
            sb.k r1 = new sb.k
            r1.<init>()
            r0.f61532j = r1
            r0.f61533k = r3
            r4 = 60
            r0.a(r4, r2)
            r0.b(r4, r2)
            r0.c(r4, r2)
            jk.k r1 = jk.k.f61402e
            jk.k[] r1 = new jk.k[]{r1}
            java.util.ArrayList r1 = p042bi.o.p(r1)
            java.util.List<jk.k> r2 = r0.f61540s
            boolean r2 = r1.equals(r2)
            if (r2 != 0) goto L59
            r0.f61522C = r3
        L59:
            java.util.List r1 = kk.b.x(r1)
            r0.f61540s = r1
            sb.l r1 = new sb.l
            r1.<init>()
            java.util.ArrayList r2 = r0.f61525c
            r2.add(r1)
            sb.a r1 = new sb.a
            r1.<init>()
            java.util.ArrayList r2 = r0.f61526d
            r2.add(r1)
            jk.y r1 = new jk.y
            r1.<init>(r0)
            r6.f75577a = r1
            jk.y$a r0 = r1.b()
            jk.c r1 = new jk.c
            java.io.File r2 = new java.io.File
            lb.a r3 = Oc.c.h()
            Ck.b0 r3 = r3.a()
            java.lang.Object r3 = r3.f2301a
            android.content.Context r3 = (android.content.Context) r3
            java.io.File r3 = r3.getCacheDir()
            java.lang.String r4 = "OkHttpCache"
            r2.<init>(r3, r4)
            r3 = 52428800(0x3200000, double:2.5903269E-316)
            r1.<init>(r2, r3)
            r0.f61533k = r1
            jk.y r1 = new jk.y
            r1.<init>(r0)
            r6.f75578b = r1
            return
    }

    @Override // p382sb.c
    public final java.lang.Object a(com.apple.android.music.storeapi.modelprivate.Request r17, p150gi.c r18) {
            r16 = this;
            r0 = r16
            r4 = r17
            r1 = r18
            r2 = 2
            boolean r3 = r1 instanceof p382sb.h
            if (r3 == 0) goto L1a
            r3 = r1
            sb.h r3 = (p382sb.h) r3
            int r5 = r3.f75587h
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1a
            int r5 = r5 - r6
            r3.f75587h = r5
            goto L1f
        L1a:
            sb.h r3 = new sb.h
            r3.<init>(r0, r1)
        L1f:
            java.lang.Object r1 = r3.f75585f
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f75587h
            r6 = 1
            if (r5 == 0) goto L45
            if (r5 != r6) goto L3d
            kotlin.jvm.internal.F r0 = r3.f75584e
            kotlin.jvm.internal.F r2 = r3.f75583d
            jk.A r4 = r3.f75582c
            com.apple.android.music.storeapi.modelprivate.Request r5 = r3.f75581b
            sb.g r3 = r3.f75580a
            p020ai.r.b(r1)
            r6 = r2
            r2 = r1
            r1 = r0
            r0 = r3
            goto L290
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L45:
            p020ai.r.b(r1)
            jk.t$a r1 = new jk.t$a
            r1.<init>()
            com.apple.android.music.storeapi.modelprivate.Headers r5 = r4.getHeaders()
            java.util.Iterator r5 = r5.iterator()
        L55:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L79
            java.lang.Object r8 = r5.next()
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r9 = r8.getSecond()
            java.lang.String r9 = r9.toString()
            int r10 = r9.length()
            if (r10 <= 0) goto L55
            java.lang.Object r8 = r8.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            r1.a(r8, r9)
            goto L55
        L79:
            com.apple.android.music.storeapi.modelprivate.Headers r5 = r4.getHeaders()
            java.util.List r5 = r5.getHeaders$StoreApi_musicRelease()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            boolean r8 = r5 instanceof java.util.Collection
            java.lang.String r9 = "User-Agent"
            if (r8 == 0) goto L93
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L93
            goto Lb0
        L93:
            java.util.Iterator r5 = r5.iterator()
        L97:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto Lb0
            java.lang.Object r8 = r5.next()
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r8 = r8.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = Gj.w.y(r8, r9, r6)
            if (r8 == 0) goto L97
            goto Lba
        Lb0:
            Oc.c.h()
            java.lang.String r5 = p243lb.a.j()
            r1.a(r9, r5)
        Lba:
            java.util.Map r5 = r4.getParams()
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = r5.size()
            r8.<init>(r9)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        Lcf:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto Lfb
            java.lang.Object r9 = r5.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getKey()
            java.lang.Object r9 = r9.getValue()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = "="
            r11.append(r10)
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            r8.add(r9)
            goto Lcf
        Lfb:
            r11 = 0
            r12 = 0
            java.lang.String r9 = "&"
            r10 = 0
            r13 = 62
            java.lang.String r5 = p042bi.v.j0(r8, r9, r10, r11, r12, r13)
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.l.g(r5, r8)
            int r9 = r5.length()
            r10 = 0
            if (r9 <= 0) goto L114
            r9 = r5
            goto L115
        L114:
            r9 = r10
        L115:
            if (r9 == 0) goto L120
            java.lang.String r11 = "?"
            java.lang.String r9 = r11.concat(r9)
            if (r9 == 0) goto L120
            r5 = r9
        L120:
            jk.A$a r9 = new jk.A$a
            r9.<init>()
            android.net.Uri r11 = r4.getUri()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            r12.append(r5)
            java.lang.String r5 = r12.toString()
            r9.h(r5)
            jk.t r1 = r1.e()
            r9.e(r1)
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r9.g(r1, r4)
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = r4.getMethod()
            kotlin.jvm.internal.l.g(r1, r8)
            int[] r5 = sb.g.a.f75579a
            int r1 = r1.ordinal()
            r1 = r5[r1]
            switch(r1) {
                case 1: goto L177;
                case 2: goto L174;
                case 3: goto L171;
                case 4: goto L16e;
                case 5: goto L16b;
                case 6: goto L168;
                case 7: goto L165;
                case 8: goto L162;
                case 9: goto L15f;
                default: goto L159;
            }
        L159:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L15f:
            java.lang.String r1 = "TRACE"
            goto L179
        L162:
            java.lang.String r1 = "OPTIONS"
            goto L179
        L165:
            java.lang.String r1 = "HEAD"
            goto L179
        L168:
            java.lang.String r1 = "DELETE"
            goto L179
        L16b:
            java.lang.String r1 = "CONNECT"
            goto L179
        L16e:
            java.lang.String r1 = "GET"
            goto L179
        L171:
            java.lang.String r1 = "PATCH"
            goto L179
        L174:
            java.lang.String r1 = "PUT"
            goto L179
        L177:
            java.lang.String r1 = "POST"
        L179:
            com.apple.android.music.storeapi.modelprivate.Request$Method r11 = r4.getMethod()
            kotlin.jvm.internal.l.g(r11, r8)
            int r8 = r11.ordinal()
            r5 = r5[r8]
            if (r5 == r6) goto L18f
            if (r5 == r2) goto L18f
            r8 = 3
            if (r5 == r8) goto L18f
            r5 = r10
            goto L19d
        L18f:
            byte[] r5 = r4.getBody()
            java.lang.String r8 = "content"
            kotlin.jvm.internal.l.g(r5, r8)
            int r8 = r5.length
            jk.B r5 = jk.C.a.a(r8, r10, r5)
        L19d:
            r9.f(r1, r5)
            jk.A r8 = r9.b()
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F
            r1.<init>()
            r5 = 0
            byte[] r9 = new byte[r5]
            r1.f62969a = r9
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            java.io.ByteArrayInputStream r11 = new java.io.ByteArrayInputStream
            byte[] r12 = new byte[r5]
            r11.<init>(r12)
            r9.f62969a = r11
            java.util.Map r11 = r4.getTagger()
            java.lang.String r12 = "okhttp3_listener"
            java.lang.Object r11 = r11.get(r12)
            boolean r12 = r11 instanceof jk.p
            if (r12 == 0) goto L1cd
            jk.p r11 = (jk.p) r11
            goto L1ce
        L1cd:
            r11 = r10
        L1ce:
            if (r11 != 0) goto L1df
            lb.a r11 = Oc.c.h()
            com.apple.android.music.metrics.f r11 = r11.f64291c
            if (r11 == 0) goto L1de
            sb.b r11 = new sb.b
            r11.<init>()
            goto L1df
        L1de:
            r11 = r10
        L1df:
            kotlin.jvm.internal.F r12 = new kotlin.jvm.internal.F
            r12.<init>()
            jk.y r13 = r0.f75577a
            r12.f62969a = r13
            boolean r13 = r4.getShouldCache()
            if (r13 == 0) goto L1f2
            jk.y r13 = r0.f75578b
            r12.f62969a = r13
        L1f2:
            boolean r13 = r4.getEnforceIdmsOidPinning()
            if (r13 == 0) goto L21c
            T r13 = r12.f62969a
            jk.y r13 = (jk.y) r13
            jk.y$a r13 = r13.b()
            javax.net.ssl.HostnameVerifier r14 = javax.net.ssl.HttpsURLConnection.getDefaultHostnameVerifier()
            sb.j r15 = new sb.j
            r15.<init>(r14)
            javax.net.ssl.HostnameVerifier r14 = r13.f61542u
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto L213
            r13.f61522C = r10
        L213:
            r13.f61542u = r15
            jk.y r10 = new jk.y
            r10.<init>(r13)
            r12.f62969a = r10
        L21c:
            if (r11 == 0) goto L235
            T r10 = r12.f62969a
            jk.y r10 = (jk.y) r10
            jk.y$a r10 = r10.b()
            byte[] r12 = kk.b.f62957a
            J4.R2 r12 = new J4.R2
            r12.<init>(r11)
            r10.f61527e = r12
            jk.y r11 = new jk.y
            r11.<init>(r10)
            goto L23a
        L235:
            T r10 = r12.f62969a
            r11 = r10
            jk.y r11 = (jk.y) r11
        L23a:
            r3.f75580a = r0
            r3.f75581b = r4
            r3.f75582c = r8
            r3.f75583d = r1
            r3.f75584e = r9
            r3.f75587h = r6
            Nj.l r10 = new Nj.l
            kotlin.coroutines.Continuation r3 = com.apple.android.music.library3.W.c(r3)
            r10.<init>(r6, r3)
            r10.s()
            boolean r3 = r4.getFollowRedirects()
            if (r3 == 0) goto L259
            goto L264
        L259:
            jk.y$a r3 = r11.b()
            r3.f61530h = r5
            jk.y r11 = new jk.y
            r11.<init>(r3)
        L264:
            nk.e r11 = r11.a(r8)
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.String r5 = "sendRequest called here"
            r3.<init>(r5)
            Vi.E r5 = new Vi.E
            r5.<init>(r11, r2)
            r10.u(r5)
            r6 = r1
            sb.i r1 = new sb.i
            r5 = r9
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r11.z0(r1)
            java.lang.Object r1 = r2.r()
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r7) goto L28b
            return r7
        L28b:
            r2 = r1
            r1 = r5
            r4 = r8
            r5 = r17
        L290:
            jk.D r2 = (jk.D) r2
            com.apple.android.music.storeapi.modelprivate.Response r3 = new com.apple.android.music.storeapi.modelprivate.Response
            r3.<init>()
            T r6 = r6.f62969a
            byte[] r6 = (byte[]) r6
            r3.setBody(r6)
            T r1 = r1.f62969a
            java.io.InputStream r1 = (java.io.InputStream) r1
            r3.setBodyStream(r1)
            int r1 = r2.f61296d
            r3.setStatusCode(r1)
            jk.t r1 = r2.f61298f
            java.util.TreeMap r6 = r1.g()
            java.util.TreeMap r7 = new java.util.TreeMap
            r7.<init>(r6)
            com.apple.android.music.storeapi.modelprivate.Headers r6 = r3.getHeaders()
            r6.putAll(r7)
            int r6 = r3.getStatusCode()
            r7 = 302(0x12e, float:4.23E-43)
            jk.D r2 = r2.f61300h
            if (r6 == r7) goto L2e0
            if (r2 == 0) goto L2e0
            jk.A r6 = r2.f61293a
            if (r6 == 0) goto L2e0
            jk.t r6 = r6.f61280c
            java.util.TreeMap r6 = r6.g()
            com.apple.android.music.storeapi.modelprivate.Headers r7 = r5.getHeaders()
            r7.clear()
            com.apple.android.music.storeapi.modelprivate.Headers r5 = r5.getHeaders()
            r5.putAll(r6)
        L2e0:
            kotlin.jvm.internal.l.d(r4)
            r0.getClass()
            jk.u r0 = r4.f61278a
            java.net.URI r4 = r0.i()
            r4.toString()
            if (r2 == 0) goto L323
            jk.A r2 = r2.f61293a
            if (r2 == 0) goto L323
            jk.t r2 = r2.f61280c
            java.util.TreeMap r2 = r2.g()
            java.util.TreeMap r4 = new java.util.TreeMap
            r4.<init>(r2)
            java.util.Set r2 = r4.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L308:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L323
            java.lang.Object r4 = r2.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            java.util.Objects.toString(r5)
            java.util.Objects.toString(r4)
            goto L308
        L323:
            java.net.URI r0 = r0.i()
            r0.toString()
            java.util.TreeMap r0 = r1.g()
            java.util.TreeMap r1 = new java.util.TreeMap
            r1.<init>(r0)
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L33b:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L356
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r1)
            goto L33b
        L356:
            return r3
    }
}
