package F8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F8.b f4051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.download.controller.DownloadService f4052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H8.b f4053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p379s8.a f4054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p418u8.c f4055e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$createAssetDownloadable$$inlined$singleFromCoroutine$1$1", f = "DownloadablesFactoryImpl.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f4057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F8.b f4058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.download.controller.DownloadService f4059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ H8.b f4060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p379s8.a f4061f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p418u8.c f4062g;

        public a(Mh.a.C0120a r1, kotlin.coroutines.Continuation r2, F8.b r3, com.apple.android.music.download.controller.DownloadService r4, H8.b r5, p379s8.a r6, p418u8.c r7) {
                r0 = this;
                r0.f4057b = r1
                r0.f4058c = r3
                r0.f4059d = r4
                r0.f4060e = r5
                r0.f4061f = r6
                r0.f4062g = r7
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                F8.c$a r0 = new F8.c$a
                u8.c r7 = r8.f4062g
                Mh.a$a r1 = r8.f4057b
                F8.b r3 = r8.f4058c
                com.apple.android.music.download.controller.DownloadService r4 = r8.f4059d
                H8.b r5 = r8.f4060e
                s8.a r6 = r8.f4061f
                r2 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                F8.c$a r0 = (F8.c.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f4056a
                Mh.a$a r2 = r9.f4057b
                H8.b r5 = r9.f4060e
                F8.b r3 = r9.f4058c
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 != r4) goto L16
                p020ai.r.b(r10)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                goto L32
            L13:
                r0 = move-exception
                r9 = r0
                goto L55
            L16:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1e:
                p020ai.r.b(r10)
                r10 = r4
                com.apple.android.music.download.controller.DownloadService r4 = r9.f4059d     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                s8.a r6 = r9.f4061f     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                u8.c r7 = r9.f4062g     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                r9.f4056a = r10     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                r8 = r9
                java.lang.Object r10 = F8.b.a(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                if (r10 != r0) goto L32
                return r0
            L32:
                z8.a r10 = (p514z8.a) r10     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                z8.d r9 = new z8.d     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                java.util.Map<z8.f$e, z8.e> r0 = r3.f4049a     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                z8.f$e r1 = z8.f.e.ASSET     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                z8.e r0 = (p514z8.e) r0     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                if (r0 != 0) goto L48
                z8.e r0 = new z8.e     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                r1 = 7
                r0.<init>(r1)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
            L48:
                r9.<init>(r5, r10, r0)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                boolean r10 = r2.e()     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                if (r10 != 0) goto L5e
                r2.a(r9)     // Catch: java.lang.Exception -> L13 java.util.concurrent.CancellationException -> L5e
                goto L5e
            L55:
                boolean r10 = r2.e()
                if (r10 != 0) goto L5e
                r2.c(r9)
            L5e:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f4063a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f4063a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f4063a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public c(F8.b r1, com.apple.android.music.download.controller.DownloadService r2, H8.b r3, p379s8.a r4, p418u8.c r5) {
            r0 = this;
            r0.<init>()
            r0.f4051a = r1
            r0.f4052b = r2
            r0.f4053c = r3
            r0.f4054d = r4
            r0.f4055e = r5
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r10) {
            r9 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            F8.c$a r1 = new F8.c$a
            u8.c r8 = r9.f4055e
            F8.b r4 = r9.f4051a
            com.apple.android.music.download.controller.DownloadService r5 = r9.f4052b
            H8.b r6 = r9.f4053c
            r2 = r10
            Mh.a$a r2 = (Mh.a.C0120a) r2
            r3 = 0
            s8.a r7 = r9.f4054d
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9 = 3
            r10 = 0
            Nj.J0 r9 = Nj.C1699g.c(r0, r10, r10, r1, r9)
            F8.c$b r10 = new F8.c$b
            r10.<init>(r9)
            r2.b(r10)
            return
    }
}
