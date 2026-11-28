package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X0 implements com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f38244a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.SSNetworkProvider$sendRequest$1", f = "SSNetworkProvider.kt", l = {58}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.mediaservices.javanative.common.Data.DataPtr f38246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.X0 f38247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative f38248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative f38249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f38250f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38251g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f38252h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38253j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38254k;

        public a(com.apple.android.mediaservices.javanative.common.Data.DataPtr r1, com.apple.android.music.X0 r2, com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r3, com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r4, boolean r5, java.lang.String r6, int r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation<? super com.apple.android.music.X0.a> r10) {
                r0 = this;
                r0.f38246b = r1
                r0.f38247c = r2
                r0.f38248d = r3
                r0.f38249e = r4
                r0.f38250f = r5
                r0.f38251g = r6
                r0.f38252h = r7
                r0.f38253j = r8
                r0.f38254k = r9
                r1 = 2
                r0.<init>(r1, r10)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
                r11 = this;
                com.apple.android.music.X0$a r0 = new com.apple.android.music.X0$a
                java.lang.String r8 = r11.f38253j
                java.lang.String r9 = r11.f38254k
                com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r11.f38246b
                com.apple.android.music.X0 r2 = r11.f38247c
                com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r3 = r11.f38248d
                com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r4 = r11.f38249e
                boolean r5 = r11.f38250f
                java.lang.String r6 = r11.f38251g
                int r7 = r11.f38252h
                r10 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.X0$a r0 = (com.apple.android.music.X0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                r18 = this;
                r0 = r18
                com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r0.f38246b
                fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                int r3 = r0.f38245a
                boolean r4 = r0.f38250f
                r5 = -1
                com.apple.android.music.X0 r6 = r0.f38247c
                r7 = 0
                r8 = 1
                if (r3 == 0) goto L22
                if (r3 != r8) goto L1a
                p020ai.r.b(r19)     // Catch: java.lang.Exception -> Lc5
                r0 = r19
                goto Lc2
            L1a:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L22:
                p020ai.r.b(r19)
                com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()     // Catch: java.lang.Exception -> Lc5
                if (r3 == 0) goto L3e
                com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()     // Catch: java.lang.Exception -> Lc5
                byte[] r3 = r3.toBytes()     // Catch: java.lang.Exception -> Lc5
                if (r3 == 0) goto L3e
                com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()     // Catch: java.lang.Exception -> Lc5
                byte[] r1 = r1.toBytes()     // Catch: java.lang.Exception -> Lc5
                goto L40
            L3e:
                byte[] r1 = new byte[r7]     // Catch: java.lang.Exception -> Lc5
            L40:
                com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r3 = r0.f38248d     // Catch: java.lang.Exception -> Lc5
                com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r9 = r0.f38249e     // Catch: java.lang.Exception -> Lc5
                r6.getClass()     // Catch: java.lang.Exception -> Lc5
                java.util.LinkedHashMap r10 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> Lc5
                r10.<init>()     // Catch: java.lang.Exception -> Lc5
                long r11 = r3.size()     // Catch: java.lang.Exception -> Lc5
                r13 = 0
            L52:
                int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
                if (r15 >= 0) goto L6d
                java.lang.String r15 = r3.get(r13)     // Catch: java.lang.Exception -> Lc5
                java.lang.String r7 = r9.get(r13)     // Catch: java.lang.Exception -> Lc5
                kotlin.jvm.internal.l.d(r15)     // Catch: java.lang.Exception -> Lc5
                kotlin.jvm.internal.l.d(r7)     // Catch: java.lang.Exception -> Lc5
                r10.put(r15, r7)     // Catch: java.lang.Exception -> Lc5
                r16 = 1
                long r13 = r13 + r16
                r7 = 0
                goto L52
            L6d:
                tb.c$a r3 = new tb.c$a     // Catch: java.lang.Exception -> Lc5
                r3.<init>()     // Catch: java.lang.Exception -> Lc5
                com.apple.android.music.storeapi.modelprivate.Request$Builder r7 = r3.f76198j     // Catch: java.lang.Exception -> Lc5
                java.lang.String r9 = r0.f38251g     // Catch: java.lang.Exception -> Lc5
                int r11 = r0.f38252h     // Catch: java.lang.Exception -> Lc5
                java.lang.String r12 = r0.f38253j     // Catch: java.lang.Exception -> Lc5
                java.lang.String r13 = r0.f38254k     // Catch: java.lang.Exception -> Lc5
                com.apple.android.music.storeapi.modelprivate.Request$Method r9 = com.apple.android.music.X0.c(r6, r9)     // Catch: java.lang.Exception -> Lc5
                r3.e(r9)     // Catch: java.lang.Exception -> Lc5
                int r9 = r12.length()     // Catch: java.lang.Exception -> Lc5
                if (r9 <= 0) goto L8c
                r3.f76189a = r12     // Catch: java.lang.Exception -> Lc5
                goto L8f
            L8c:
                r3.f(r13)     // Catch: java.lang.Exception -> Lc5
            L8f:
                r3.d(r10)     // Catch: java.lang.Exception -> Lc5
                java.lang.String r9 = "X-Guid"
                P8.a r10 = p242la.C5335f0.z()     // Catch: java.lang.Exception -> Lc5
                com.apple.android.music.foothill.impl.d r10 = r10.a()     // Catch: java.lang.Exception -> Lc5
                java.lang.String r10 = r10.a()     // Catch: java.lang.Exception -> Lc5
                r3.c(r9, r10)     // Catch: java.lang.Exception -> Lc5
                kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> Lc5
                r3.b(r1)     // Catch: java.lang.Exception -> Lc5
                if (r11 <= 0) goto Lb0
                int r11 = r11 * 1000
                r7.setReadTimeout(r11)     // Catch: java.lang.Exception -> Lc5
            Lb0:
                if (r4 == 0) goto Lb5
                r7.streamMode()     // Catch: java.lang.Exception -> Lc5
            Lb5:
                tb.b r1 = r3.a()     // Catch: java.lang.Exception -> Lc5
                r0.f38245a = r8     // Catch: java.lang.Exception -> Lc5
                java.lang.Object r0 = p400tb.c.a(r1, r0)     // Catch: java.lang.Exception -> Lc5
                if (r0 != r2) goto Lc2
                return r2
            Lc2:
                tb.f r0 = (p400tb.f) r0     // Catch: java.lang.Exception -> Lc5
                goto Lde
            Lc5:
                java.lang.String r0 = r6.f38244a
                com.apple.android.music.storeapi.modelprivate.Request$Builder r0 = new com.apple.android.music.storeapi.modelprivate.Request$Builder
                r0.<init>()
                com.apple.android.music.storeapi.modelprivate.Request r0 = r0.build()
                com.apple.android.music.storeapi.modelprivate.Response r1 = new com.apple.android.music.storeapi.modelprivate.Response
                r1.<init>()
                r1.setStatusCode(r5)
                tb.f r2 = new tb.f
                r2.<init>(r0, r1)
                r0 = r2
            Lde:
                B extends com.apple.android.music.storeapi.modelprivate.Response r1 = r0.f76211b
                int r1 = r1.getStatusCode()
                B extends com.apple.android.music.storeapi.modelprivate.Response r0 = r0.f76211b
                if (r1 != r5) goto Lf0
                r1 = 0
                byte[] r2 = new byte[r1]
                com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = com.apple.android.mediaservices.javanative.common.Data.DataPtr.create(r2, r1, r8)
                goto L111
            Lf0:
                r1 = 0
                if (r4 == 0) goto L104
                com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = com.apple.android.music.X0.b(r6, r0)     // Catch: java.lang.Exception -> Lf8
                goto L111
            Lf8:
                java.lang.String r2 = r6.f38244a
                r0.setStatusCode(r5)
                byte[] r2 = new byte[r1]
                com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = com.apple.android.mediaservices.javanative.common.Data.DataPtr.create(r2, r1, r8)
                goto L111
            L104:
                byte[] r1 = r0.getBody()
                byte[] r2 = r0.getBody()
                int r2 = r2.length
                com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = com.apple.android.mediaservices.javanative.common.Data.DataPtr.create(r1, r2, r8)
            L111:
                com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin$NetworkResponseKotlinNative r2 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin$NetworkResponseKotlinNative
                int r3 = r0.getStatusCode()
                com.apple.android.music.storeapi.modelprivate.Headers r0 = r0.getHeaders()
                java.util.Map r0 = p042bi.H.y(r0)
                r2.<init>(r3, r1, r0)
                return r2
        }
    }

    public X0() {
            r1 = this;
            r1.<init>()
            java.lang.Class<com.apple.android.music.X0> r0 = com.apple.android.music.X0.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f38244a = r0
            return
    }

    public static final com.apple.android.mediaservices.javanative.common.Data.DataPtr b(com.apple.android.music.X0 r5, com.apple.android.music.storeapi.modelprivate.Response r6) {
            r5.getClass()
            com.apple.android.music.storeapi.modelprivate.Headers r5 = r6.getHeaders()
            java.lang.String r0 = "Content-Length"
            java.lang.String r5 = r5.get(r0)
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = 0
            if (r5 == 0) goto L27
            java.lang.Integer r5 = Gj.v.q(r5)
            if (r5 == 0) goto L27
            int r2 = r5.intValue()
            if (r2 <= 0) goto L1f
            goto L20
        L1f:
            r5 = r1
        L20:
            if (r5 == 0) goto L27
            int r5 = r5.intValue()
            goto L28
        L27:
            r5 = r0
        L28:
            java.io.InputStream r6 = r6.bodyAsInputStream()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r5 = com.apple.android.mediaservices.javanative.common.Data.DataPtr.create(r5)     // Catch: java.lang.Throwable -> L50
            byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L41
        L32:
            r3 = 0
            int r3 = r6.read(r2, r3, r0)     // Catch: java.lang.Throwable -> L41
            if (r3 < 0) goto L43
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r5.get()     // Catch: java.lang.Throwable -> L41
            r4.appendBytes(r2, r3)     // Catch: java.lang.Throwable -> L41
            goto L32
        L41:
            r0 = move-exception
            goto L4c
        L43:
            Bd.c.g(r6, r1)
            java.lang.String r6 = "use(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            return r5
        L4c:
            r5.close()     // Catch: java.lang.Throwable -> L50
            throw r0     // Catch: java.lang.Throwable -> L50
        L50:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L52
        L52:
            r0 = move-exception
            Bd.c.g(r6, r5)
            throw r0
    }

    public static final com.apple.android.music.storeapi.modelprivate.Request.Method c(com.apple.android.music.X0 r1, java.lang.String r2) {
            r1.getClass()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r2 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.String r2 = "get"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L1e
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.GET
            return r1
        L1e:
            java.lang.String r2 = "post"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L29
            com.apple.android.music.storeapi.modelprivate.Request$Method r1 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            return r1
        L29:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Not Implemented yet"
            r1.<init>(r2)
            throw r1
    }

    @Override // com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.c
    public final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative a(java.lang.String r13, java.lang.String r14, java.lang.String r15, com.apple.android.mediaservices.javanative.common.Data.DataPtr r16, com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r17, com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r18, int r19, boolean r20) {
            r12 = this;
            java.lang.String r0 = "method"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "urlFromBagKey"
            kotlin.jvm.internal.l.g(r15, r0)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r0 = r16.get()
            if (r0 == 0) goto L18
            r0.getLength()
        L18:
            com.apple.android.music.X0$a r1 = new com.apple.android.music.X0$a
            r11 = 0
            r3 = r12
            r7 = r13
            r10 = r14
            r9 = r15
            r2 = r16
            r4 = r17
            r5 = r18
            r8 = r19
            r6 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            ei.f r12 = p108ei.f.f57341a
            java.lang.Object r12 = Nj.C1699g.d(r12, r1)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin$NetworkResponseKotlinNative r12 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative) r12
            return r12
    }
}
