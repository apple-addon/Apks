package p142ga;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.queuefa.viewholder.SharePlayQueueItemViewHolder$bind$1", f = "SharePlayQueueItemViewHolder.kt", l = {71}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p509z3.C7059w f58696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p142ga.p f58697c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.queuefa.viewholder.SharePlayQueueItemViewHolder$bind$1$1", f = "SharePlayQueueItemViewHolder.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<com.apple.android.music.model.SocialProfile> f58698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p142ga.p f58699b;

        public a(kotlin.jvm.internal.F<com.apple.android.music.model.SocialProfile> r1, p142ga.p r2, kotlin.coroutines.Continuation<? super ga.o.a> r3) {
                r0 = this;
                r0.f58698a = r1
                r0.f58699b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                ga.o$a r2 = new ga.o$a
                kotlin.jvm.internal.F<com.apple.android.music.model.SocialProfile> r0 = r1.f58698a
                ga.p r1 = r1.f58699b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                ga.o$a r0 = (ga.o.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                kotlin.jvm.internal.F<com.apple.android.music.model.SocialProfile> r3 = r2.f58698a
                T r0 = r3.f62969a
                r1 = r0
                com.apple.android.music.model.SocialProfile r1 = (com.apple.android.music.model.SocialProfile) r1
                if (r1 == 0) goto L11
                com.apple.android.music.model.Artwork r1 = r1.artwork
                goto L12
            L11:
                r1 = 0
            L12:
                ga.p r2 = r2.f58699b
                if (r1 == 0) goto L3e
                r1 = r0
                com.apple.android.music.model.SocialProfile r1 = (com.apple.android.music.model.SocialProfile) r1
                com.apple.android.music.model.Artwork r1 = r1.artwork
                java.lang.String r1 = r1.url
                if (r1 == 0) goto L3e
                com.apple.android.music.model.SocialProfile r0 = (com.apple.android.music.model.SocialProfile) r0
                com.apple.android.music.model.Artwork r0 = r0.artwork
                java.lang.String r0 = r0.url
                java.lang.String r1 = "url"
                kotlin.jvm.internal.l.f(r0, r1)
                int r0 = r0.length()
                if (r0 <= 0) goto L3e
                T r3 = r3.f62969a
                com.apple.android.music.model.SocialProfile r3 = (com.apple.android.music.model.SocialProfile) r3
                com.apple.android.music.model.Artwork r3 = r3.artwork
                java.lang.String r3 = r3.url
                q8.Dd r2 = r2.f58701v
                r2.o0(r3)
                goto L4d
            L3e:
                T r3 = r3.f62969a
                if (r3 == 0) goto L4d
                com.apple.android.music.model.SocialProfile r3 = (com.apple.android.music.model.SocialProfile) r3
                java.lang.String r3 = r3.getSubTitle()
                q8.Dd r2 = r2.f58701v
                r2.r0(r3)
            L4d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public o(p509z3.C7059w r1, p142ga.p r2, kotlin.coroutines.Continuation<? super p142ga.o> r3) {
            r0 = this;
            r0.f58696b = r1
            r0.f58697c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            ga.o r2 = new ga.o
            z3.w r0 = r1.f58696b
            ga.p r1 = r1.f58697c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            ga.o r0 = (p142ga.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f58695a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)     // Catch: java.lang.Exception -> L46
            goto L62
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            kotlin.jvm.internal.F r7 = J3.C1367y.a(r7)
            z3.w r1 = r6.f58696b
            z3.y r1 = r1.f86992d
            android.os.Bundle r1 = r1.f87167J
            r3 = 0
            if (r1 == 0) goto L29
            java.lang.String r4 = "com.apple.android.music.playback.metadata.METADATA_KEY_SOCIAL_PROFILE"
            java.lang.String r1 = r1.getString(r4)
            goto L2a
        L29:
            r1 = r3
        L2a:
            if (r1 == 0) goto L62
            com.apple.android.music.model.SocialProfile r1 = com.apple.android.music.utils.B0.k(r1)     // Catch: java.lang.Exception -> L46
            r7.f62969a = r1     // Catch: java.lang.Exception -> L46
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L46
            Oj.e r1 = Uj.q.f22955a     // Catch: java.lang.Exception -> L46
            ga.o$a r4 = new ga.o$a     // Catch: java.lang.Exception -> L46
            ga.p r5 = r6.f58697c     // Catch: java.lang.Exception -> L46
            r4.<init>(r7, r5, r3)     // Catch: java.lang.Exception -> L46
            r6.f58695a = r2     // Catch: java.lang.Exception -> L46
            java.lang.Object r6 = Nj.C1699g.f(r1, r4, r6)     // Catch: java.lang.Exception -> L46
            if (r6 != r0) goto L62
            return r0
        L46:
            r6 = move-exception
            java.lang.String r7 = p142ga.p.w
            java.lang.String r6 = r6.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "bind() ERROR msg: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            int r6 = android.util.Log.e(r7, r6)
            Nj.K.c(r6)
        L62:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
