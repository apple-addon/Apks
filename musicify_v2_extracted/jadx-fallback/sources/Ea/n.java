package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper$searchTopResult$2", f = "VoiceSearchHelper.kt", l = {519}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.storeapi.model.responses.search.VoiceSearchData f3354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ea.b.InterfaceC0038b f3355c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.q<java.lang.String, java.util.Map<java.lang.String, ? extends java.lang.String>, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, java.lang.Object> {
        @Override // p308oi.q
        public final java.lang.Object invoke(java.lang.String r1, java.util.Map<java.lang.String, ? extends java.lang.String> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r3) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                java.util.Map r2 = (java.util.Map) r2
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
                java.lang.Object r0 = r0.receiver
                w9.a r0 = (p455w9.InterfaceC6589a) r0
                java.lang.Object r0 = r0.g(r1, r3)
                return r0
        }
    }

    public n(com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r1, Ea.b.InterfaceC0038b r2, kotlin.coroutines.Continuation<? super Ea.n> r3) {
            r0 = this;
            r0.f3354b = r1
            r0.f3355c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Ea.n r2 = new Ea.n
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r0 = r1.f3354b
            Ea.b$b r1 = r1.f3355c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Ea.n r0 = (Ea.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            r0 = 0
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f3353a
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            p020ai.r.b(r15)
            goto L57
        Le:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L16:
            p020ai.r.b(r15)
            com.apple.android.music.storeapi.model.responses.search.VoiceSearchData r1 = r14.f3354b
            java.lang.String r3 = r1.getType()
            java.lang.String r1 = r1.getId()
            Ea.b r4 = Ea.b.f3295a
            Ea.b$c r4 = Ea.b.c.ARTIST
            java.lang.String r4 = r4.g()
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L63
            Ea.b r0 = Ea.b.f3295a
            Ea.n$a r7 = new Ea.n$a
            w9.a r9 = Ea.b.b(r0)
            java.lang.String r12 = "getArtistDefaultPlayableContent(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
            r13 = 0
            r8 = 3
            java.lang.Class<w9.a> r10 = p455w9.InterfaceC6589a.class
            java.lang.String r11 = "getArtistDefaultPlayableContent"
            r7.<init>(r8, r9, r10, r11, r12, r13)
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r14.f3353a = r2
            r3 = r1
            Ea.b$b r1 = r14.f3355c
            r5 = r14
            r2 = r7
            java.lang.Object r0 = Ea.b.c(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto L57
            return r6
        L57:
            java.lang.String r0 = Ea.b.f3296b
            java.lang.String r1 = "Artist"
            int r0 = android.util.Log.w(r0, r1)
            Nj.K.c(r0)
            goto L7d
        L63:
            r3 = r1
            java.util.List r1 = Bd.c.l(r3)
            java.util.Collection r1 = (java.util.Collection) r1
            Mh.a r1 = p224kb.l.b(r1)
            Ea.l r2 = new Ea.l
            Ea.b$b r4 = r14.f3355c
            r2.<init>(r3, r0, r4)
            Ea.m r3 = new Ea.m
            r3.<init>(r4, r0)
            r1.j(r2, r3)
        L7d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
