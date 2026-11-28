package B9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperToken$2", f = "MediaApiTokenProviderImpl.kt", l = {}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B9.h f968b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperToken$2$newDevTokenResponse$1", f = "MediaApiTokenProviderImpl.kt", l = {91}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.DeveloperToken>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B9.h f970b;

        public a(B9.h r1, kotlin.coroutines.Continuation<? super B9.c.a> r2) {
                r0 = this;
                r0.f970b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                B9.c$a r1 = new B9.c$a
                B9.h r0 = r0.f970b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.responses.DeveloperToken> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                B9.c$a r0 = (B9.c.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f969a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                B9.h r4 = r3.f970b
                java.lang.String r4 = r4.f981b
                D1.v.e()
                r3.f969a = r2
                zb.e r4 = new zb.e
                r1 = 0
                r4.<init>(r2, r1)
                java.lang.Object r3 = Pb.e.b(r4, r3)
                if (r3 != r0) goto L2e
                return r0
            L2e:
                return r3
        }
    }

    public c(B9.h r1, kotlin.coroutines.Continuation<? super B9.c> r2) {
            r0 = this;
            r0.f968b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            B9.c r0 = new B9.c
            B9.h r1 = r1.f968b
            r0.<init>(r1, r3)
            r0.f967a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            B9.c r0 = (B9.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f967a
            Nj.G r5 = (Nj.G) r5
            B9.h r4 = r4.f968b
            java.lang.String r5 = r4.f981b
            kotlin.jvm.internal.F r5 = new kotlin.jvm.internal.F
            r5.<init>()
            s9.c r0 = r4.f980a
            java.lang.String r1 = "musicAndroid"
            java.lang.String r0 = r0.i(r1)
            r5.f62969a = r0
            if (r0 == 0) goto L2d
            int r0 = r0.length()
            if (r0 != 0) goto L25
            goto L2d
        L25:
            T r4 = r5.f62969a
            java.util.Objects.toString(r4)
            T r4 = r5.f62969a
            return r4
        L2d:
            r0 = 0
            B9.c$a r2 = new B9.c$a     // Catch: java.lang.Exception -> L46
            r2.<init>(r4, r0)     // Catch: java.lang.Exception -> L46
            ei.f r3 = p108ei.f.f57341a     // Catch: java.lang.Exception -> L46
            java.lang.Object r2 = Nj.C1699g.d(r3, r2)     // Catch: java.lang.Exception -> L46
            com.apple.android.music.storeapi.model.responses.DeveloperToken r2 = (com.apple.android.music.storeapi.model.responses.DeveloperToken) r2     // Catch: java.lang.Exception -> L46
            if (r2 == 0) goto L48
            java.lang.String r2 = r2.getToken()     // Catch: java.lang.Exception -> L46
            if (r2 == 0) goto L48
            r5.f62969a = r2     // Catch: java.lang.Exception -> L46
            goto L51
        L46:
            r2 = move-exception
            goto L4b
        L48:
            T r4 = r5.f62969a     // Catch: java.lang.Exception -> L46
            return r4
        L4b:
            r2.getMessage()
            r2.printStackTrace()
        L51:
            T r2 = r5.f62969a
            if (r2 != 0) goto L56
            return r0
        L56:
            java.util.Objects.toString(r2)
            T r0 = r5.f62969a
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L64
            s9.c r4 = r4.f980a
            r4.b(r1, r0)
        L64:
            T r4 = r5.f62969a
            return r4
    }
}
