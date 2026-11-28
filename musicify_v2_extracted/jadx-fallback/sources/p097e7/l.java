package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements com.apple.mediaservices.amskit.network.IAndroidNetworkProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f57172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f57173b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57174a = null;

        static {
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod[] r0 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Get     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Post     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Connect     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Delete     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Head     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Options     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Patch     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Put     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Trace     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                e7.l.a.f57174a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.NetworkProvider", f = "NetworkProvider.kt", l = {49}, m = "submitRequest")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p097e7.l f57175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener f57176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p097e7.l f57178d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57179e;

        public b(p097e7.l r1, kotlin.coroutines.Continuation<? super e7.l.b> r2) {
                r0 = this;
                r0.f57178d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                r7.f57177c = r8
                int r8 = r7.f57179e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r8 = r8 | r0
                r7.f57179e = r8
                r4 = 0
                r5 = 0
                e7.l r0 = r7.f57178d
                r1 = 0
                r2 = 0
                r3 = 0
                r6 = r7
                java.lang.Object r7 = r0.submitRequest(r1, r2, r3, r4, r5, r6)
                return r7
        }
    }

    public l(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            r1.f57172a = r2
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<e7.l> r0 = p097e7.l.class
            vi.d r2 = r2.b(r0)
            java.lang.String r2 = r2.i()
            r1.f57173b = r2
            return
    }

    public static com.apple.android.music.storeapi.modelprivate.Request.Method a(com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod r1) {
            int[] r0 = e7.l.a.f57174a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto L29;
                case 2: goto L26;
                case 3: goto L23;
                case 4: goto L20;
                case 5: goto L1d;
                case 6: goto L1a;
                case 7: goto L17;
                case 8: goto L14;
                case 9: goto L11;
                default: goto Lb;
            }
        Lb:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L11:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Trace
            return r1
        L14:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Put
            return r1
        L17:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Patch
            return r1
        L1a:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Options
            return r1
        L1d:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Head
            return r1
        L20:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Delete
            return r1
        L23:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.Connect
            return r1
        L26:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            return r1
        L29:
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            return r1
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public final void shutdown() {
            r0 = this;
            return
    }

    @Override // com.apple.mediaservices.amskit.network.IAndroidNetworkProvider
    public final java.lang.Object submitRequest(java.lang.String r14, com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod r15, java.lang.Iterable<kotlin.Pair<java.lang.String, java.lang.String>> r16, byte[] r17, int r18, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.Response> r19) {
            r13 = this;
            r0 = r16
            r6 = r17
            r1 = r19
            boolean r2 = r1 instanceof e7.l.b
            if (r2 == 0) goto L1a
            r2 = r1
            e7.l$b r2 = (e7.l.b) r2
            int r3 = r2.f57179e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f57179e = r3
        L18:
            r7 = r2
            goto L20
        L1a:
            e7.l$b r2 = new e7.l$b
            r2.<init>(r13, r1)
            goto L18
        L20:
            java.lang.Object r1 = r7.f57177c
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r7.f57179e
            r9 = 10
            r10 = 1
            if (r2 == 0) goto L46
            if (r2 != r10) goto L3e
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener r13 = r7.f57176b
            e7.l r14 = r7.f57175a
            p020ai.r.b(r1)     // Catch: java.lang.Exception -> L3a
            r12 = r1
            r1 = r13
            r13 = r14
            r14 = r12
            goto L11b
        L3a:
            r0 = move-exception
            r13 = r0
            goto L182
        L3e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L46:
            p020ai.r.b(r1)
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.Exception -> L7f
            boolean r1 = r0 instanceof java.util.Collection     // Catch: java.lang.Exception -> L7f
            r11 = 0
            if (r1 == 0) goto L5a
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Exception -> L7f
            r1.size()     // Catch: java.lang.Exception -> L7f
            goto L71
        L5a:
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L7f
            r2 = r11
        L5f:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Exception -> L7f
            if (r3 == 0) goto L71
            r1.next()     // Catch: java.lang.Exception -> L7f
            int r2 = r2 + r10
            if (r2 < 0) goto L6c
            goto L5f
        L6c:
            p042bi.o.y()     // Catch: java.lang.Exception -> L7f
            r14 = 0
            throw r14     // Catch: java.lang.Exception -> L7f
        L71:
            if (r6 == 0) goto L82
            int r1 = r6.length     // Catch: java.lang.Exception -> L7f
            java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Exception -> L7f
            r2.<init>(r1)     // Catch: java.lang.Exception -> L7f
            goto L82
        L7a:
            r12 = r14
            r14 = r13
            r13 = r12
            goto L182
        L7f:
            r0 = move-exception
            r14 = r0
            goto L7a
        L82:
            java.util.Objects.toString(r15)     // Catch: java.lang.Exception -> L7f
            java.lang.String r1 = ",   "
            r5 = 62
            r2 = 0
            r3 = 0
            r4 = 0
            p042bi.v.j0(r0, r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L7f
            com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener r1 = new com.apple.mediaservices.amskit.network.AMSOKHTTPMetricsListener     // Catch: java.lang.Exception -> L7f
            r1.<init>()     // Catch: java.lang.Exception -> L7f
            android.net.Uri r14 = android.net.Uri.parse(r14)     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request$Builder r2 = new com.apple.android.music.storeapi.modelprivate.Request$Builder     // Catch: java.lang.Exception -> L7f
            r2.<init>()     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request$Builder r14 = r2.setUri(r14)     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request$Builder r14 = r14.followRedirects(r11)     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request$Method r15 = a(r15)     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request$Builder r14 = r14.setMethod(r15)     // Catch: java.lang.Exception -> L7f
            int r15 = p042bi.p.A(r0, r9)     // Catch: java.lang.Exception -> L7f
            int r15 = p042bi.G.n(r15)     // Catch: java.lang.Exception -> L7f
            r2 = 16
            if (r15 >= r2) goto Lba
            r15 = r2
        Lba:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> L7f
            r2.<init>(r15)     // Catch: java.lang.Exception -> L7f
            java.util.Iterator r15 = r0.iterator()     // Catch: java.lang.Exception -> L7f
        Lc3:
            boolean r0 = r15.hasNext()     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto Lee
            java.lang.Object r0 = r15.next()     // Catch: java.lang.Exception -> L7f
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Exception -> L7f
            java.lang.Object r3 = r0.getFirst()     // Catch: java.lang.Exception -> L7f
            java.lang.Object r0 = r0.getSecond()     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L7f
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L7f
            kotlin.Pair r4 = new kotlin.Pair     // Catch: java.lang.Exception -> L7f
            r4.<init>(r3, r0)     // Catch: java.lang.Exception -> L7f
            java.lang.Object r0 = r4.getFirst()     // Catch: java.lang.Exception -> L7f
            java.lang.Object r3 = r4.getSecond()     // Catch: java.lang.Exception -> L7f
            r2.put(r0, r3)     // Catch: java.lang.Exception -> L7f
            goto Lc3
        Lee:
            com.apple.android.music.storeapi.modelprivate.Request$Builder r14 = r14.addHeaders(r2)     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request$Builder r14 = r14.setBodyOptional(r6)     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request$Builder r14 = r14.enableCache(r10)     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request$Builder r14 = r14.enforceIdmsOidPinning(r10)     // Catch: java.lang.Exception -> L7f
            java.lang.String r15 = "okhttp3_listener"
            com.apple.android.music.storeapi.modelprivate.Request$Builder r14 = r14.tagger(r15, r1)     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Request r14 = r14.build()     // Catch: java.lang.Exception -> L7f
            r7.f57175a = r13     // Catch: java.lang.Exception -> L7f
            r7.f57176b = r1     // Catch: java.lang.Exception -> L7f
            r7.f57179e = r10     // Catch: java.lang.Exception -> L7f
            sb.d$b r15 = p382sb.d.f75574a     // Catch: java.lang.Exception -> L7f
            sb.c r15 = sb.d.a.a()     // Catch: java.lang.Exception -> L7f
            java.lang.Object r14 = r15.a(r14, r7)     // Catch: java.lang.Exception -> L7f
            if (r14 != r8) goto L11b
            return r8
        L11b:
            com.apple.android.music.storeapi.modelprivate.Response r14 = (com.apple.android.music.storeapi.modelprivate.Response) r14     // Catch: java.lang.Exception -> L7f
            java.lang.String r15 = r13.f57173b     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Headers r2 = r14.getHeaders()     // Catch: java.lang.Exception -> L7f
            java.lang.String r3 = ",   "
            r7 = 62
            r4 = 0
            r5 = 0
            r6 = 0
            p042bi.v.j0(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L7f
            int r15 = r14.getStatusCode()     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Headers r0 = r14.getHeaders()     // Catch: java.lang.Exception -> L7f
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L7f
            int r3 = p042bi.p.A(r0, r9)     // Catch: java.lang.Exception -> L7f
            r2.<init>(r3)     // Catch: java.lang.Exception -> L7f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L7f
        L142:
            boolean r3 = r0.hasNext()     // Catch: java.lang.Exception -> L7f
            if (r3 == 0) goto L163
            java.lang.Object r3 = r0.next()     // Catch: java.lang.Exception -> L7f
            kotlin.Pair r3 = (kotlin.Pair) r3     // Catch: java.lang.Exception -> L7f
            java.lang.Object r4 = r3.getFirst()     // Catch: java.lang.Exception -> L7f
            java.lang.Object r3 = r3.getSecond()     // Catch: java.lang.Exception -> L7f
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L7f
            kotlin.Pair r5 = new kotlin.Pair     // Catch: java.lang.Exception -> L7f
            r5.<init>(r4, r3)     // Catch: java.lang.Exception -> L7f
            r2.add(r5)     // Catch: java.lang.Exception -> L7f
            goto L142
        L163:
            byte[] r0 = r14.getBody()     // Catch: java.lang.Exception -> L7f
            android.content.Context r3 = r13.f57172a     // Catch: java.lang.Exception -> L7f
            com.apple.mediaservices.amskit.network.HTTPMetrics r1 = r1.getMetrics(r3)     // Catch: java.lang.Exception -> L7f
            com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$Response r3 = new com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$Response     // Catch: java.lang.Exception -> L7f
            r3.<init>(r15, r2, r0, r1)     // Catch: java.lang.Exception -> L7f
            r14.getStatusCode()     // Catch: java.lang.Exception -> L7f
            com.apple.android.music.storeapi.modelprivate.Headers r15 = r14.getHeaders()     // Catch: java.lang.Exception -> L7f
            r15.count()     // Catch: java.lang.Exception -> L7f
            byte[] r14 = r14.getBody()     // Catch: java.lang.Exception -> L7f
            int r13 = r14.length     // Catch: java.lang.Exception -> L7f
            return r3
        L182:
            java.lang.String r14 = r14.f57173b
            throw r13
    }
}
