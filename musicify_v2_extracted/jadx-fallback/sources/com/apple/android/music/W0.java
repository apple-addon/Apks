package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 implements com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f38236a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.SSLookupRequestProvider$executeLookupRequest$1", f = "SSLookupRequestProvider.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.W0 f38237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f38240d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f38241e;

        public a(com.apple.android.music.W0 r1, java.lang.String r2, java.lang.String r3, boolean r4, java.lang.String r5, kotlin.coroutines.Continuation<? super com.apple.android.music.W0.a> r6) {
                r0 = this;
                r0.f38237a = r1
                r0.f38238b = r2
                r0.f38239c = r3
                r0.f38240d = r4
                r0.f38241e = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.W0$a r0 = new com.apple.android.music.W0$a
                boolean r4 = r7.f38240d
                java.lang.String r5 = r7.f38241e
                com.apple.android.music.W0 r1 = r7.f38237a
                java.lang.String r2 = r7.f38238b
                java.lang.String r3 = r7.f38239c
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.W0$a r0 = (com.apple.android.music.W0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                com.apple.android.music.W0 r0 = r4.f38237a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                java.lang.String r5 = r0.f38236a     // Catch: java.lang.Exception -> L90
                java.lang.String r5 = r4.f38238b     // Catch: java.lang.Exception -> L90
                java.lang.String r1 = ","
                java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch: java.lang.Exception -> L90
                r2 = 6
                java.util.List r5 = Gj.A.a0(r5, r1, r2)     // Catch: java.lang.Exception -> L90
                java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Exception -> L90
                java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L90
                r2 = 10
                int r2 = p042bi.p.A(r5, r2)     // Catch: java.lang.Exception -> L90
                r1.<init>(r2)     // Catch: java.lang.Exception -> L90
                java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Exception -> L90
            L27:
                boolean r2 = r5.hasNext()     // Catch: java.lang.Exception -> L90
                if (r2 == 0) goto L3f
                java.lang.Object r2 = r5.next()     // Catch: java.lang.Exception -> L90
                java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L90
                java.lang.CharSequence r2 = Gj.A.k0(r2)     // Catch: java.lang.Exception -> L90
                java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L90
                r1.add(r2)     // Catch: java.lang.Exception -> L90
                goto L27
            L3f:
                java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> L90
                r5.<init>()     // Catch: java.lang.Exception -> L90
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L90
            L48:
                boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> L90
                if (r2 == 0) goto L5f
                java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> L90
                r3 = r2
                java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L90
                int r3 = r3.length()     // Catch: java.lang.Exception -> L90
                if (r3 <= 0) goto L48
                r5.add(r2)     // Catch: java.lang.Exception -> L90
                goto L48
            L5f:
                r1 = 0
                java.lang.String[] r1 = new java.lang.String[r1]     // Catch: java.lang.Exception -> L90
                java.lang.Object[] r5 = r5.toArray(r1)     // Catch: java.lang.Exception -> L90
                java.lang.String[] r5 = (java.lang.String[]) r5     // Catch: java.lang.Exception -> L90
                int r1 = r5.length     // Catch: java.lang.Exception -> L90
                if (r1 == 0) goto L79
                java.lang.String r1 = r4.f38239c     // Catch: java.lang.Exception -> L90
                boolean r2 = r4.f38240d     // Catch: java.lang.Exception -> L90
                java.lang.String r4 = r4.f38241e     // Catch: java.lang.Exception -> L90
                com.apple.android.music.storeapi.modelprivate.Response r4 = com.apple.android.music.playback.queue.LookupHelper.lookupMLCoreBlocking(r5, r1, r2, r4)     // Catch: java.lang.Exception -> L90
                java.util.Objects.toString(r4)     // Catch: java.lang.Exception -> L90
                goto L9b
            L79:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L90
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L90
                r1.<init>()     // Catch: java.lang.Exception -> L90
                java.lang.String r2 = "itemIds is empty! itemIds: "
                r1.append(r2)     // Catch: java.lang.Exception -> L90
                r1.append(r5)     // Catch: java.lang.Exception -> L90
                java.lang.String r5 = r1.toString()     // Catch: java.lang.Exception -> L90
                r4.<init>(r5)     // Catch: java.lang.Exception -> L90
                throw r4     // Catch: java.lang.Exception -> L90
            L90:
                java.lang.String r4 = r0.f38236a
                com.apple.android.music.storeapi.modelprivate.Response r4 = new com.apple.android.music.storeapi.modelprivate.Response
                r4.<init>()
                r5 = -1
                r4.setStatusCode(r5)
            L9b:
                com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin$NetworkResponseKotlinNative r5 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin$NetworkResponseKotlinNative
                int r0 = r4.getStatusCode()
                byte[] r1 = r4.getBody()
                byte[] r2 = r4.getBody()
                int r2 = r2.length
                r3 = 1
                com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = com.apple.android.mediaservices.javanative.common.Data.DataPtr.create(r1, r2, r3)
                com.apple.android.music.storeapi.modelprivate.Headers r4 = r4.getHeaders()
                java.util.Map r4 = p042bi.H.y(r4)
                r5.<init>(r0, r1, r4)
                return r5
        }
    }

    public W0() {
            r1 = this;
            r1.<init>()
            java.lang.Class<com.apple.android.music.W0> r0 = com.apple.android.music.W0.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f38236a = r0
            return
    }

    @Override // com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.b
    public final com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative a(java.lang.String r9, java.lang.String r10, java.lang.String r11, boolean r12) {
            r8 = this;
            java.lang.String r0 = "caller"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "itemIdentifiers"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "keyProfile"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.android.music.W0$a r1 = new com.apple.android.music.W0$a
            r7 = 0
            r2 = r8
            r6 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            ei.f r8 = p108ei.f.f57341a
            java.lang.Object r8 = Nj.C1699g.d(r8, r1)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin$NetworkResponseKotlinNative r8 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative) r8
            return r8
    }
}
