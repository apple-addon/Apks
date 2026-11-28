package p263mc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$playItem$1", f = "WidgetHelper.kt", l = {866}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f65316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f65317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f65318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f65319e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$playItem$1$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f65320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ F9.a f65321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f65322c;

        public a(boolean r1, F9.a r2, android.content.Context r3, kotlin.coroutines.Continuation<? super mc.Q.a> r4) {
                r0 = this;
                r0.f65320a = r1
                r0.f65321b = r2
                r0.f65322c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                mc.Q$a r3 = new mc.Q$a
                F9.a r0 = r2.f65321b
                android.content.Context r1 = r2.f65322c
                boolean r2 = r2.f65320a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                mc.Q$a r0 = (mc.Q.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                mc.O r3 = p263mc.O.f65263a
                boolean r3 = r2.f65320a
                java.lang.String r0 = "widget"
                android.content.Context r1 = r2.f65322c
                F9.a r2 = r2.f65321b
                if (r3 == 0) goto L15
                com.apple.android.music.player.L0.L(r2, r1, r0)
                goto L18
            L15:
                com.apple.android.music.player.L0.z(r2, r1, r0)
            L18:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$playItem$1$2", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J4.C1483x f65323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider f65324b;

        public b(J4.C1483x r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, kotlin.coroutines.Continuation<? super mc.Q.b> r3) {
                r0 = this;
                r0.f65323a = r1
                r0.f65324b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                mc.Q$b r2 = new mc.Q$b
                J4.x r0 = r1.f65323a
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.f65324b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                mc.Q$b r0 = (mc.Q.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                mc.O r2 = p263mc.O.f65263a
                mc.O r2 = p263mc.O.f65263a
                J4.x r0 = r1.f65323a
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.f65324b
                p263mc.O.a(r2, r0, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p182ia.a.InterfaceC0705a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider f65325a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.widget.WidgetHelper$playItem$1$3$onBrowserConnected$1", f = "WidgetHelper.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ J4.C1483x f65326a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider f65327b;

            public a(J4.C1483x r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, kotlin.coroutines.Continuation<? super mc.Q.c.a> r3) {
                    r0 = this;
                    r0.f65326a = r1
                    r0.f65327b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    mc.Q$c$a r2 = new mc.Q$c$a
                    J4.x r0 = r1.f65326a
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.f65327b
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    mc.Q$c$a r0 = (mc.Q.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    mc.O r2 = p263mc.O.f65263a
                    mc.O r2 = p263mc.O.f65263a
                    J4.x r0 = r1.f65326a
                    com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1 = r1.f65327b
                    p263mc.O.a(r2, r0, r1)
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public c(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r1) {
                r0 = this;
                r0.<init>()
                r0.f65325a = r1
                return
        }

        @Override // p182ia.a.InterfaceC0705a
        public final void onBrowserConnected(J4.C1483x r4) {
                r3 = this;
                java.lang.String r0 = "mediaBrowser"
                kotlin.jvm.internal.l.g(r4, r0)
                Uj.d r0 = p263mc.O.f65281t
                mc.Q$c$a r1 = new mc.Q$c$a
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = r3.f65325a
                r2 = 0
                r1.<init>(r4, r3, r2)
                r3 = 3
                Nj.C1699g.c(r0, r2, r2, r1, r3)
                return
        }
    }

    public Q(com.apple.android.music.mediaapi.models.MediaEntity r1, boolean r2, android.content.Context r3, int r4, kotlin.coroutines.Continuation<? super p263mc.Q> r5) {
            r0 = this;
            r0.f65316b = r1
            r0.f65317c = r2
            r0.f65318d = r3
            r0.f65319e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            mc.Q r0 = new mc.Q
            android.content.Context r3 = r6.f65318d
            int r4 = r6.f65319e
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r6.f65316b
            boolean r2 = r6.f65317c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            mc.Q r0 = (p263mc.Q) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f65315a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r15)
            goto L2f
        Ld:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L15:
            p020ai.r.b(r15)
            mc.O r15 = p263mc.O.f65263a
            rc.k r15 = p362rc.k.f74939c
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r14.f65316b
            java.lang.String r1 = r1.getCloudId()
            if (r1 != 0) goto L26
            java.lang.String r1 = ""
        L26:
            r14.f65315a = r2
            java.lang.Object r15 = r15.i(r1, r14)
            if (r15 != r0) goto L2f
            return r0
        L2f:
            com.apple.android.music.model.CollectionItemView r15 = (com.apple.android.music.model.CollectionItemView) r15
            r0 = 0
            r1 = 0
            if (r15 != 0) goto L3b
            com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f65316b
            com.apple.android.music.model.CollectionItemView r15 = r15.toCollectionItemView(r0, r1)
        L3b:
            r5 = r15
            mc.O r15 = p263mc.O.f65263a
            if (r5 == 0) goto L43
            r5.getId()
        L43:
            com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f65316b
            r15.getCloudId()
            if (r5 != 0) goto L4d
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L4d:
            java.lang.String r15 = r5.getId()
            if (r15 != 0) goto L56
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L56:
            com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f65316b
            int r15 = r15.getContentType()
            r13 = 3
            r3 = 6
            if (r15 != r3) goto L8b
            F9.a$b r15 = new F9.a$b
            r15.<init>()
            r15.f4114e = r2
            long r4 = r5.getPersistentId()
            r15.f4111b = r3
            r15.f4113d = r4
            r15.f4110a = r1
            r15.f4116g = r1
            r15.f4112c = r1
            F9.a r1 = new F9.a
            r1.<init>(r15)
            Uj.d r15 = p263mc.O.f65281t
            mc.Q$a r2 = new mc.Q$a
            boolean r3 = r14.f65317c
            android.content.Context r14 = r14.f65318d
            r2.<init>(r3, r1, r14, r0)
            Nj.C1699g.c(r15, r0, r0, r2, r13)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L8b:
            int r15 = r5.getContentType()
            r3 = 9
            if (r15 != r3) goto Ld3
            com.apple.android.music.player.L0 r14 = com.apple.android.music.player.L0.f45981a
            r14.getClass()
            java.lang.String r14 = r5.getId()
            if (r14 == 0) goto Ld1
            N8.f$a r14 = new N8.f$a
            r14.<init>()
            r14.f13262a = r1
            r14.f13263b = r2
            N8.f r14 = r14.a()
            java.lang.String r14 = r14.f13261c
            r5.setRecommendationId(r14)
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r14 = new com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder
            r14.<init>()
            com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider$Builder r14 = r14.sourceItem(r5)
            java.lang.String r15 = "widget"
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r14 = r14.playActivityFeatureName(r15)
            java.lang.String r15 = r5.getRecommendationId()
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider$Builder r14 = r14.recommendationId(r15)
            com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider r14 = r14.build()
            java.lang.String r15 = "build(...)"
            kotlin.jvm.internal.l.f(r14, r15)
            goto Lf9
        Ld1:
            r14 = r0
            goto Lf9
        Ld3:
            boolean r15 = r14.f65317c
            if (r15 == 0) goto Le8
            com.apple.android.music.player.L0 r3 = com.apple.android.music.player.L0.f45981a
            android.content.Context r4 = r14.f65318d
            r10 = 0
            r11 = 0
            r7 = -1
            r8 = 1
            r9 = 0
            r12 = 448(0x1c0, float:6.28E-43)
            r6 = r5
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r14 = com.apple.android.music.player.L0.m(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            goto Lf9
        Le8:
            com.apple.android.music.player.L0 r3 = com.apple.android.music.player.L0.f45981a
            android.content.Context r4 = r14.f65318d
            int r7 = r14.f65319e
            r10 = 0
            r11 = 0
            r8 = 0
            r9 = 1
            r12 = 448(0x1c0, float:6.28E-43)
            r6 = r5
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r14 = com.apple.android.music.player.L0.m(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        Lf9:
            ia.a r15 = p182ia.a.f59741a
            r15.getClass()
            J4.x r15 = p182ia.a.f59746f
            if (r15 == 0) goto L10d
            Uj.d r1 = p263mc.O.f65281t
            mc.Q$b r2 = new mc.Q$b
            r2.<init>(r15, r14, r0)
            Nj.C1699g.c(r1, r0, r0, r2, r13)
            goto L115
        L10d:
            mc.Q$c r15 = new mc.Q$c
            r15.<init>(r14)
            p182ia.a.c(r15)
        L115:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
