package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f26138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f26140c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.SocialProfileActions$mutate$$inlined$singleFromCoroutine$1$1", f = "SocialProfileActions.kt", l = {41, 49}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f26142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f26143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f26144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f26145e;

        public a(Mh.a.C0120a r1, kotlin.coroutines.Continuation r2, p308oi.p r3, java.lang.String r4, java.lang.String r5) {
                r0 = this;
                r0.f26142b = r1
                gi.i r3 = (p150gi.i) r3
                r0.f26143c = r3
                r0.f26144d = r4
                r0.f26145e = r5
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Xa.k$a r0 = new Xa.k$a
                java.lang.String r4 = r6.f26144d
                Mh.a$a r1 = r6.f26142b
                gi.i r3 = r6.f26143c
                java.lang.String r5 = r6.f26145e
                r2 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Xa.k$a r0 = (Xa.k.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                java.lang.String r0 = "Social "
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r5.f26141a
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L21
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L15
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                goto L4b
            L12:
                r6 = move-exception
                goto L8f
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1d:
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                goto L35
            L21:
                p020ai.r.b(r6)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                w9.a r6 = r6.getMediaApi()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                gi.i r2 = r5.f26143c     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r5.f26141a = r4     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.Object r6 = r2.invoke(r6, r5)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                if (r6 != r1) goto L35
                goto L4a
            L35:
                if (r6 == 0) goto L62
                Xa.q r6 = Xa.q.f26161a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r6.getClass()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Xa.q.f26167g = r4     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Xa.p r6 = Xa.p.f26160a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r0 = r5.f26145e     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r5.f26141a = r3     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.Enum r6 = r6.a(r0, r5)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                if (r6 != r1) goto L4b
            L4a:
                return r1
            L4b:
                com.apple.android.music.model.SocialProfileStatus r6 = (com.apple.android.music.model.SocialProfileStatus) r6     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Xa.p r0 = Xa.p.f26160a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Mh.a$a r0 = r5.f26142b     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                boolean r0 = r0.e()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                if (r0 != 0) goto L9c
                Mh.a$a r0 = r5.f26142b     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r0.a(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                goto L9c
            L62:
                Xa.p r6 = Xa.p.f26160a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Xa.l r1 = new Xa.l     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r2 = r5.f26144d     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r3 = r5.f26145e     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r4 = 0
                r1.<init>(r2, r4, r3)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                C3.C0984b.i(r6, r1)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r1 = r5.f26144d     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r2 = r5.f26145e     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r3.<init>(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r3.append(r1)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r0 = " was rejected for "
                r3.append(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r3.append(r2)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r6.<init>(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                throw r6     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
            L8f:
                Mh.a$a r0 = r5.f26142b
                boolean r0 = r0.e()
                if (r0 != 0) goto L9c
                Mh.a$a r5 = r5.f26142b
                r5.c(r6)
            L9c:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Nj.J0 f26146a;

        public b(Nj.J0 r1) {
                r0 = this;
                r0.<init>()
                r0.f26146a = r1
                return
        }

        @Override // Dh.d
        public final void cancel() {
                r1 = this;
                Nj.J0 r1 = r1.f26146a
                r0 = 0
                r1.a(r0)
                return
        }
    }

    public k(p308oi.p r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            gi.i r1 = (p150gi.i) r1
            r0.f26138a = r1
            r0.f26139b = r2
            r0.f26140c = r3
            return
    }

    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> r8) {
            r7 = this;
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            Uj.d r0 = Nj.H.a(r0)
            Xa.k$a r1 = new Xa.k$a
            java.lang.String r5 = r7.f26139b
            gi.i r4 = r7.f26138a
            r2 = r8
            Mh.a$a r2 = (Mh.a.C0120a) r2
            r3 = 0
            java.lang.String r6 = r7.f26140c
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            r8 = 0
            Nj.J0 r7 = Nj.C1699g.c(r0, r8, r8, r1, r7)
            Xa.k$b r8 = new Xa.k$b
            r8.<init>(r7)
            r2.b(r8)
            return
    }
}
