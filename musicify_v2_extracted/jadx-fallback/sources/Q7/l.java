package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$refreshForBanner$1", f = "UpsellBannerUtils.kt", l = {62}, m = "invokeSuspend")
public final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f15720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ R7.a f15721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.lang.Object> f15722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.notifications.BannerTargetLocation f15723e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$refreshForBanner$1$payloadSingle$1", f = "UpsellBannerUtils.kt", l = {64}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.model.notifications.InappPayload>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.notifications.BannerTargetLocation f15725b;

        public a(com.apple.android.music.model.notifications.BannerTargetLocation r1, kotlin.coroutines.Continuation<? super Q7.l.a> r2) {
                r0 = this;
                r0.f15725b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                Q7.l$a r1 = new Q7.l$a
                com.apple.android.music.model.notifications.BannerTargetLocation r0 = r0.f15725b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.model.notifications.InappPayload> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Q7.l$a r0 = (Q7.l.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f15724a
                com.apple.android.music.model.notifications.BannerTargetLocation r2 = r4.f15725b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                goto L3a
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                R7.e r5 = new R7.e     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                r5.<init>()     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                android.content.Context r5 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                com.apple.android.music.model.notifications.NotificationsDB r5 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r5)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                java.lang.String r1 = r2.getLocation()     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                zh.m r5 = r5.getNotificationSingle(r1)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                r4.f15724a = r3     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                java.lang.Object r5 = com.apple.android.music.utils.P0.a(r5, r4)     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                if (r5 != r0) goto L3a
                return r0
            L3a:
                com.apple.android.music.model.notifications.InappPayload r5 = (com.apple.android.music.model.notifications.InappPayload) r5     // Catch: java.lang.Throwable -> L3d java.util.concurrent.CancellationException -> L45
                return r5
            L3d:
                Q7.n$a r4 = Q7.n.f15730a
                java.util.Objects.toString(r2)
                com.apple.android.music.model.notifications.InappPayload r4 = Q7.n.f15731b
                return r4
            L45:
                r4 = move-exception
                throw r4
        }
    }

    public l(R7.a r1, p308oi.a r2, com.apple.android.music.model.notifications.BannerTargetLocation r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f15721c = r1
            r0.f15722d = r2
            r0.f15723e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            Q7.l r0 = new Q7.l
            oi.a<java.lang.Object> r1 = r3.f15722d
            com.apple.android.music.model.notifications.BannerTargetLocation r2 = r3.f15723e
            R7.a r3 = r3.f15721c
            r0.<init>(r3, r1, r2, r5)
            r0.f15720b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Q7.l r0 = (Q7.l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f15719a
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1a
            if (r1 != r3) goto L12
            java.lang.Object r0 = r6.f15720b
            Nj.G r0 = (Nj.G) r0
            p020ai.r.b(r7)
            goto L39
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f15720b
            Nj.G r7 = (Nj.G) r7
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Q7.l$a r4 = new Q7.l$a
            com.apple.android.music.model.notifications.BannerTargetLocation r5 = r6.f15723e
            r4.<init>(r5, r2)
            r6.f15720b = r7
            r6.f15719a = r3
            java.lang.Object r1 = Nj.C1699g.f(r1, r4, r6)
            if (r1 != r0) goto L37
            return r0
        L37:
            r0 = r7
            r7 = r1
        L39:
            java.lang.String r1 = "withContext(...)"
            kotlin.jvm.internal.l.f(r7, r1)
            com.apple.android.music.model.notifications.InappPayload r7 = (com.apple.android.music.model.notifications.InappPayload) r7
            R7.a r1 = r6.f15721c
            if (r1 == 0) goto L48
            java.lang.String r2 = r1.j()
        L48:
            if (r2 == 0) goto L68
            boolean r1 = Gj.A.Q(r2)
            if (r1 == 0) goto L51
            goto L68
        L51:
            Q7.n$a r1 = Q7.n.f15730a
            r7.getBannerId()
            java.lang.String r1 = r7.getBannerId()
            r2.equals(r1)
            java.lang.String r7 = r7.getBannerId()
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L77
            goto L71
        L68:
            Q7.n$a r1 = Q7.n.f15730a
            r7.getBannerId()
            com.apple.android.music.model.notifications.InappPayload r1 = Q7.n.f15731b
            if (r7 == r1) goto L77
        L71:
            oi.a<java.lang.Object> r6 = r6.f15722d
            r6.invoke()
            goto L81
        L77:
            Q7.n$b r6 = new Q7.n$b
            r6.<init>()
            java.lang.String r7 = "refreshForBanner(): Page should NOT refresh/reload. But execute commitViewCount() to persist the number of views on any displayed banner."
            Nj.H.c(r0, r7, r6)
        L81:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
