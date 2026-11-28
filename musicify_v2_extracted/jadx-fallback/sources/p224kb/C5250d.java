package p224kb;

/* JADX INFO: renamed from: kb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5250d<T> implements p522zh.p {

    /* JADX INFO: renamed from: kb.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$getSocialPlaylistsSingle$$inlined$singleFromCoroutine$1$1", f = "BrowseRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p224kb.E f62713c;

        public a(Mh.a.C0120a r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                com.google.gson.Gson r0 = p224kb.C5252f.f62724a
                r1.f62712b = r2
                r2 = 2
                r1.<init>(r2, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                kb.d$a r2 = new kb.d$a
                Mh.a$a r1 = r1.f62712b
                com.google.gson.Gson r0 = p224kb.C5252f.f62724a
                r2.<init>(r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                kb.d$a r0 = (p224kb.C5250d.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f62711a
                Mh.a$a r2 = r5.f62712b
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 != r3) goto L13
                kb.E r5 = r5.f62713c
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                goto L31
            L11:
                r5 = move-exception
                goto L58
            L13:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1b:
                p020ai.r.b(r6)
                kb.E r6 = p224kb.E.f62677a     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                D1.v.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                r5.f62713c = r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                r5.f62711a = r3     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                java.lang.Object r5 = Bb.g.e(r5)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                if (r5 != r0) goto L2e
                return r0
            L2e:
                r4 = r6
                r6 = r5
                r5 = r4
            L31:
                com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse r6 = (com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse) r6     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                r5.getClass()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                java.lang.String r5 = "<this>"
                kotlin.jvm.internal.l.g(r6, r5)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                com.google.gson.Gson r5 = p224kb.E.f62678b     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                java.lang.String r6 = r5.toJson(r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                java.lang.Class<com.apple.android.music.model.SocialPlaylistResponse> r0 = com.apple.android.music.model.SocialPlaylistResponse.class
                java.lang.Object r5 = r5.fromJson(r6, r0)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                java.lang.String r6 = "fromJson(...)"
                kotlin.jvm.internal.l.f(r5, r6)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                com.apple.android.music.model.SocialPlaylistResponse r5 = (com.apple.android.music.model.SocialPlaylistResponse) r5     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                boolean r6 = r2.e()     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                if (r6 != 0) goto L61
                r2.a(r5)     // Catch: java.lang.Exception -> L11 java.util.concurrent.CancellationException -> L61
                goto L61
            L58:
                boolean r6 = r2.e()
                if (r6 != 0) goto L61
                r2.c(r5)
            L61:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: kb.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f62714a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f62714a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f62714a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r4) {
            r3 = this;
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            Uj.d r3 = Nj.H.a(r3)
            kb.d$a r0 = new kb.d$a
            com.google.gson.Gson r1 = p224kb.C5252f.f62724a
            Mh.a$a r4 = (Mh.a.C0120a) r4
            r1 = 0
            r0.<init>(r4, r1)
            r2 = 3
            Nj.J0 r3 = Nj.C1699g.c(r3, r1, r1, r0, r2)
            kb.d$b r0 = new kb.d$b
            r0.<init>(r3)
            r4.b(r0)
            return
    }
}
