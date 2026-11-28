package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/player2/FullScreenVideoActivity;", "Lk/d;", "Lia/a$a;", "Lia/a$c;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullScreenVideoActivity extends p212k.d implements p182ia.a.InterfaceC0705a, ia.a.c {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f47214n0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final p020ai.t f47215d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p020ai.t f47216e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f47217f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f47218g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f47219h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f47220i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public p338q8.G f47221j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final p020ai.t f47222k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final p020ai.t f47223l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final com.apple.android.music.player2.FullScreenVideoActivity.b f47224m0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47225a;

        public a(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f47225a = r1
                return
        }

        @Override // z3.F.c
        public final void onCues(B3.c r2) {
                r1 = this;
                java.lang.String r0 = "cueGroup"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47225a
                q8.G r1 = r1.f47221j0
                if (r1 == 0) goto L13
                Uf.l0 r2 = r2.f872a
                androidx.media3.ui.SubtitleView r1 = r1.f69965Z
                r1.setCues(r2)
                return
            L13:
                java.lang.String r1 = "binding"
                kotlin.jvm.internal.l.m(r1)
                r1 = 0
                throw r1
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F r3, z3.F.b r4) {
                r2 = this;
                java.lang.String r0 = "player"
                kotlin.jvm.internal.l.g(r3, r0)
                r0 = 4
                r1 = 5
                int[] r0 = new int[]{r0, r1}
                z3.q r4 = r4.f86462a
                boolean r4 = r4.a(r0)
                if (r4 == 0) goto L91
                int r4 = r3.getPlaybackState()
                boolean r3 = r3.getPlayWhenReady()
                int r3 = com.apple.android.music.player.f1.b(r4, r3)
                int r4 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                com.apple.android.music.player2.FullScreenVideoActivity r2 = r2.f47225a
                r4 = 2
                if (r3 == r4) goto L28
                r3 = 1
                goto L29
            L28:
                r3 = 0
            L29:
                com.apple.android.music.player2.FullScreenVideoViewModel r4 = r2.U()
                boolean r4 = r4.isPauseDisplayed()
                if (r3 == r4) goto L3a
                com.apple.android.music.player2.FullScreenVideoViewModel r4 = r2.U()
                r4.setPauseDisplayed(r3)
            L3a:
                com.apple.android.music.player2.FullScreenVideoViewModel r4 = r2.U()
                r4.resetFadePlayerControlsJob()
                r4 = 128(0x80, float:1.8E-43)
                if (r3 == 0) goto L4f
                android.view.Window r0 = r2.getWindow()
                if (r0 == 0) goto L58
                r0.addFlags(r4)
                goto L58
            L4f:
                android.view.Window r0 = r2.getWindow()
                if (r0 == 0) goto L58
                r0.clearFlags(r4)
            L58:
                if (r3 == 0) goto L67
                com.apple.android.music.player2.FullScreenVideoViewModel r3 = r2.U()
                G5.e r4 = new G5.e
                r4.<init>(r2, r1)
                r3.resetIncrementPlaybackPositionJob(r4)
                goto L82
            L67:
                com.apple.android.music.player2.FullScreenVideoViewModel r3 = r2.U()
                r3.cancelIncrementPlaybackPositionJob()
                com.apple.android.music.player2.FullScreenVideoViewModel r3 = r2.U()
                J4.x r4 = r2.getMediaBrowser()
                if (r4 == 0) goto L7d
                long r0 = r4.getCurrentPosition()
                goto L7f
            L7d:
                r0 = 0
            L7f:
                r3.notifyPlaybackPosition(r0)
            L82:
                J4.x r3 = r2.getMediaBrowser()
                if (r3 == 0) goto L8d
                z3.W r3 = r3.O()
                goto L8e
            L8d:
                r3 = 0
            L8e:
                r2.X(r3)
            L91:
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r9) {
                r8 = this;
                java.lang.String r0 = "metadata"
                kotlin.jvm.internal.l.g(r9, r0)
                int r0 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                com.apple.android.music.player2.FullScreenVideoActivity r8 = r8.f47225a
                com.apple.android.music.player2.FullScreenVideoViewModel r0 = r8.U()
                java.lang.CharSequence r1 = r9.f87169a
                java.lang.String r2 = ""
                if (r1 == 0) goto L23
                java.lang.String r1 = r1.toString()
                if (r1 == 0) goto L23
                java.lang.CharSequence r1 = Gj.A.k0(r1)
                java.lang.String r1 = r1.toString()
                if (r1 != 0) goto L24
            L23:
                r1 = r2
            L24:
                r0.setMediaTitle(r1)
                com.apple.android.music.player2.FullScreenVideoViewModel r0 = r8.U()
                java.lang.CharSequence r1 = r9.f87170b
                if (r1 == 0) goto L41
                java.lang.String r1 = r1.toString()
                if (r1 == 0) goto L41
                java.lang.CharSequence r1 = Gj.A.k0(r1)
                java.lang.String r1 = r1.toString()
                if (r1 != 0) goto L40
                goto L41
            L40:
                r2 = r1
            L41:
                r0.setMediaSubtitle(r2)
                com.apple.android.music.player2.FullScreenVideoViewModel r0 = r8.U()
                long r0 = r0.getTotalDurationMillis()
                com.apple.android.music.player2.FullScreenVideoViewModel r2 = r8.U()
                J4.x r3 = r8.getMediaBrowser()
                r4 = 0
                if (r3 == 0) goto L5d
                long r6 = r3.getDuration()
                goto L5e
            L5d:
                r6 = r4
            L5e:
                r2.setTotalDurationMillis(r6)
                com.apple.android.music.player2.FullScreenVideoViewModel r2 = r8.U()
                long r2 = r2.getTotalDurationMillis()
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 == 0) goto L81
                int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r0 != 0) goto L81
                q8.G r0 = r8.f47221j0
                if (r0 == 0) goto L81
                boolean r0 = r0.f69968c0
                if (r0 != 0) goto L81
                com.apple.android.music.player2.FullScreenVideoViewModel r0 = r8.U()
                r1 = 1
                r0.setArePlayerControlsVisible(r1)
            L81:
                android.os.Bundle r9 = r9.f87167J
                if (r9 == 0) goto L90
                java.lang.String r0 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
                int r9 = r9.getInt(r0)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
                goto L91
            L90:
                r9 = 0
            L91:
                if (r9 != 0) goto L97
                C3.C0993k.e()
                return
            L97:
                r0 = 2
                int r1 = r9.intValue()
                if (r1 == r0) goto Lcc
                r0 = 7
                int r1 = r9.intValue()
                if (r1 == r0) goto Lcc
                r0 = 6
                int r1 = r9.intValue()
                if (r1 == r0) goto Lcc
                r0 = 3
                int r1 = r9.intValue()
                if (r1 == r0) goto Lcc
                r0 = 4
                int r1 = r9.intValue()
                if (r1 != r0) goto Lbb
                goto Lcc
            Lbb:
                int r9 = r9.intValue()
                if (r9 != 0) goto Lc9
                boolean r9 = r8.f47217f0
                if (r9 != 0) goto Lc8
                r8.finish()
            Lc8:
                return
            Lc9:
                r8.finish()
            Lcc:
                return
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W r2) {
                r1 = this;
                java.lang.String r0 = "videoSize"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47225a
                r1.X(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47226a;

        public b(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f47226a = r1
                return
        }

        public final void onEventMainThread(com.apple.android.music.events.FuseEvictionAlertCustomMessageEvent r2) {
                r1 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.model.notifications.PushType r0 = com.apple.android.music.model.notifications.PushType.FuseSlotEvictionAlertCustomMessage
                com.apple.android.music.model.notifications.Payload r2 = r2.f43081a
                com.apple.android.music.pushnotifications.controllers.PushNotificationsService.saveFuseDialogEvent(r0, r2)
                int r2 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                r2 = 2131362821(0x7f0a0405, float:1.8345433E38)
                com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47226a
                r1.setResult(r2)
                r1.finish()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$localeChangedFlow$2$1", f = "FullScreenVideoActivity.kt", l = {188}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Pj.t<? super java.util.Locale>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47229c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p448w2.a<android.content.res.Configuration> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.util.Locale f47230a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Pj.t<java.util.Locale> f47231b;

            public a(Pj.t<? super java.util.Locale> r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f47231b = r1
                    java.util.Locale r1 = java.util.Locale.getDefault()
                    r0.f47230a = r1
                    return
            }

            @Override // p448w2.a
            public final void accept(android.content.res.Configuration r2) {
                    r1 = this;
                    android.content.res.Configuration r2 = (android.content.res.Configuration) r2
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.l.g(r2, r0)
                    android.os.LocaleList r2 = r2.getLocales()
                    r0 = 0
                    java.util.Locale r2 = r2.get(r0)
                    java.util.Locale r0 = r1.f47230a
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                    if (r0 != 0) goto L29
                    int r0 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                    java.util.Locale r0 = r1.f47230a
                    java.util.Objects.toString(r0)
                    java.util.Objects.toString(r2)
                    r1.f47230a = r2
                    Pj.t<java.util.Locale> r1 = r1.f47231b
                    r1.e(r2)
                L29:
                    return
            }
        }

        public c(com.apple.android.music.player2.FullScreenVideoActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.FullScreenVideoActivity.c> r2) {
                r0 = this;
                r0.f47229c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player2.FullScreenVideoActivity$c r0 = new com.apple.android.music.player2.FullScreenVideoActivity$c
                com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47229c
                r0.<init>(r1, r3)
                r0.f47228b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Pj.t<? super java.util.Locale> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Pj.t r1 = (Pj.t) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.FullScreenVideoActivity$c r0 = (com.apple.android.music.player2.FullScreenVideoActivity.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f47227a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L35
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                java.lang.Object r7 = r6.f47228b
                Pj.t r7 = (Pj.t) r7
                com.apple.android.music.player2.FullScreenVideoActivity$c$a r1 = new com.apple.android.music.player2.FullScreenVideoActivity$c$a
                r1.<init>(r7)
                com.apple.android.music.player2.FullScreenVideoActivity r3 = r6.f47229c
                r3.F(r1)
                Ba.F r4 = new Ba.F
                r5 = 6
                r4.<init>(r3, r5, r1)
                r6.f47227a = r2
                java.lang.Object r6 = Pj.r.a(r7, r4, r6)
                if (r6 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$localeChangedFlow$2$2", f = "FullScreenVideoActivity.kt", l = {194}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.util.Locale>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f47233b;

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player2.FullScreenVideoActivity$d r1 = new com.apple.android.music.player2.FullScreenVideoActivity$d
                r0 = 2
                r1.<init>(r0, r3)
                r1.f47233b = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.util.Locale> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.FullScreenVideoActivity$d r0 = (com.apple.android.music.player2.FullScreenVideoActivity.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f47232a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f47233b
                Qj.h r4 = (Qj.InterfaceC1833h) r4
                java.util.Locale r1 = java.util.Locale.getDefault()
                r3.f47232a = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47234a;

        public e(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f47234a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                com.apple.android.music.player2.c r4 = new com.apple.android.music.player2.c
                com.apple.android.music.player2.FullScreenVideoActivity r2 = r2.f47234a
                r4.<init>(r2)
                r2 = -1750232665(0xffffffff97ad91a7, float:-1.1216631E-24)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 0
                r1 = 54
                p036bc.e.b(r0, r2, r3, r1, r4)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements J4.C1483x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47235a;

        public f(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f47235a = r1
                return
        }

        @Override // J4.B.a
        public final Zf.q<J4.v4> i(J4.B r2, J4.r4 r3, android.os.Bundle r4) {
                r1 = this;
                java.lang.String r0 = "controller"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "args"
                kotlin.jvm.internal.l.g(r4, r2)
                java.lang.String r2 = r3.f8990b
                java.lang.String r3 = "com.apple.android.music.playback.event.EVENT_TRACKS_CHANGED"
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 == 0) goto L1b
                int r2 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47235a
                r1.Y(r4)
            L1b:
                r1 = 0
                Zf.o r1 = F9.i.e(r1)
                return r1
        }

        @Override // J4.B.a
        public final void l(J4.B r2) {
                r1 = this;
                java.lang.String r0 = "controller"
                kotlin.jvm.internal.l.g(r2, r0)
                int r0 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47235a
                ai.t r0 = r1.f47216e0
                java.lang.Object r0 = r0.getValue()
                J4.x$a r0 = (J4.C1483x.a) r0
                com.apple.android.music.player.C3890e.H(r0)
                ai.t r1 = r1.f47215d0
                java.lang.Object r1 = r1.getValue()
                z3.F$c r1 = (z3.F.c) r1
                r2.m(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47236a;

        public g(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                r0 = this;
                r0.f47236a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                com.apple.android.music.player2.FullScreenVideoActivity r0 = r0.f47236a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47237a;

        public h(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                r0 = this;
                r0.f47237a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                com.apple.android.music.player2.FullScreenVideoActivity r0 = r0.f47237a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47238a;

        public i(com.apple.android.music.player2.FullScreenVideoActivity r1) {
                r0 = this;
                r0.f47238a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                com.apple.android.music.player2.FullScreenVideoActivity r0 = r0.f47238a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$updateTracks$2", f = "FullScreenVideoActivity.kt", l = {572}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47240b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player2.FullScreenVideoActivity$updateTracks$2$ccLanguage$1", f = "FullScreenVideoActivity.kt", l = {573}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaPlayerTrackInfo>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f47241a;

            public a() {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.player2.FullScreenVideoActivity$j$a r0 = new com.apple.android.music.player2.FullScreenVideoActivity$j$a
                    r1 = 2
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.player2.FullScreenVideoActivity$j$a r0 = (com.apple.android.music.player2.FullScreenVideoActivity.j.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r3.f47241a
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
                    O2.e$a<java.lang.String> r4 = p202ja.C5125l.f60868a
                    r3.f47241a = r2
                    Qj.b0 r4 = p202ja.C5125l.a()
                    java.lang.Object r3 = com.apple.android.music.library3.Q0.v(r4, r3)
                    if (r3 != r0) goto L27
                    return r0
                L27:
                    return r3
            }
        }

        public j(com.apple.android.music.player2.FullScreenVideoActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.FullScreenVideoActivity.j> r2) {
                r0 = this;
                r0.f47240b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player2.FullScreenVideoActivity$j r1 = new com.apple.android.music.player2.FullScreenVideoActivity$j
                com.apple.android.music.player2.FullScreenVideoActivity r0 = r0.f47240b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.FullScreenVideoActivity$j r0 = (com.apple.android.music.player2.FullScreenVideoActivity.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f47239a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2c
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Xj.c r6 = Nj.Y.f13596a
                Xj.b r6 = Xj.b.f26480b
                com.apple.android.music.player2.FullScreenVideoActivity$j$a r1 = new com.apple.android.music.player2.FullScreenVideoActivity$j$a
                r3 = 2
                r4 = 0
                r1.<init>(r3, r4)
                r5.f47239a = r2
                java.lang.Object r6 = Nj.C1699g.f(r6, r1, r5)
                if (r6 != r0) goto L2c
                return r0
            L2c:
                com.apple.android.music.playback.model.MediaPlayerTrackInfo r6 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r6
                int r0 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                com.apple.android.music.player2.FullScreenVideoActivity r5 = r5.f47240b
                com.apple.android.music.player2.FullScreenVideoViewModel r0 = r5.U()
                com.apple.android.music.playback.model.MediaPlayerTrackInfo r6 = r0.getAvailableTrack(r6)
                r5.W(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends android.database.ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.AudioManager f47242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Integer f47243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47244c;

        public k(com.apple.android.music.player2.FullScreenVideoActivity r1, android.os.Handler r2) {
                r0 = this;
                r0.f47244c = r1
                r0.<init>(r2)
                java.lang.String r2 = "audio"
                java.lang.Object r1 = r1.getSystemService(r2)
                boolean r2 = r1 instanceof android.media.AudioManager
                if (r2 == 0) goto L12
                android.media.AudioManager r1 = (android.media.AudioManager) r1
                goto L13
            L12:
                r1 = 0
            L13:
                r0.f47242a = r1
                r1 = -1
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0.f47243b = r1
                return
        }

        @Override // android.database.ContentObserver
        public final boolean deliverSelfNotifications() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean r3) {
                r2 = this;
                android.media.AudioManager r3 = r2.f47242a
                if (r3 == 0) goto Le
                r0 = 3
                int r0 = r3.getStreamVolume(r0)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                goto Lf
            Le:
                r0 = 0
            Lf:
                java.lang.Integer r1 = r2.f47243b
                boolean r1 = kotlin.jvm.internal.l.c(r0, r1)
                if (r1 != 0) goto L22
                r2.f47243b = r0
                if (r3 == 0) goto L22
                int r0 = com.apple.android.music.player2.FullScreenVideoActivity.f47214n0
                com.apple.android.music.player2.FullScreenVideoActivity r2 = r2.f47244c
                r2.T(r3)
            L22:
                return
        }
    }

    public FullScreenVideoActivity() {
            r5 = this;
            r5.<init>()
            Aa.e r0 = new Aa.e
            r1 = 6
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f47215d0 = r0
            Aa.f r0 = new Aa.f
            r1 = 7
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f47216e0 = r0
            com.apple.android.music.player2.FullScreenVideoActivity$g r0 = new com.apple.android.music.player2.FullScreenVideoActivity$g
            r0.<init>(r5)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player2.FullScreenVideoViewModel> r3 = com.apple.android.music.player2.FullScreenVideoViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.player2.FullScreenVideoActivity$h r3 = new com.apple.android.music.player2.FullScreenVideoActivity$h
            r3.<init>(r5)
            com.apple.android.music.player2.FullScreenVideoActivity$i r4 = new com.apple.android.music.player2.FullScreenVideoActivity$i
            r4.<init>(r5)
            r1.<init>(r2, r3, r0, r4)
            r5.f47220i0 = r1
            Ba.A r0 = new Ba.A
            r1 = 4
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f47222k0 = r0
            G5.d r0 = new G5.d
            r1 = 3
            r0.<init>(r5, r1)
            ai.t r0 = p020ai.l.b(r0)
            r5.f47223l0 = r0
            com.apple.android.music.player2.FullScreenVideoActivity$b r0 = new com.apple.android.music.player2.FullScreenVideoActivity$b
            r0.<init>(r5)
            r5.f47224m0 = r0
            return
    }

    public static final boolean S(com.apple.android.music.player2.FullScreenVideoActivity r1, G5.b r2) {
            if (r2 == 0) goto L7
            G5.b$b r1 = r2.getState()
            goto L8
        L7:
            r1 = 0
        L8:
            G5.b$b r0 = G5.b.C0055b.f5021c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L1e
            G5.b$a r1 = r2.a()
            G5.b$a r2 = G5.b.a.f5018c
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L1e
            r1 = 1
            return r1
        L1e:
            r1 = 0
            return r1
    }

    public final void T(android.media.AudioManager r7) {
            r6 = this;
            r0 = 3
            int r1 = r7.getStreamVolume(r0)
            int r2 = r7.getStreamMinVolume(r0)
            int r3 = r7.getStreamMaxVolume(r0)
            com.apple.android.music.player2.FullScreenVideoViewModel r4 = r6.U()
            com.apple.android.music.player2.FullScreenVideoViewModel r5 = r6.U()
            int r3 = r5.getVolumeAsset(r1, r2, r3)
            r4.setVolumeVectorResId(r3)
            if (r1 == r2) goto L27
            boolean r7 = r7.isStreamMute(r0)
            if (r7 == 0) goto L25
            goto L27
        L25:
            r7 = 0
            goto L28
        L27:
            r7 = 1
        L28:
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = r6.U()
            boolean r0 = r0.isMuteDisplayed()
            if (r7 == r0) goto L39
            com.apple.android.music.player2.FullScreenVideoViewModel r6 = r6.U()
            r6.setMuteDisplayed(r7)
        L39:
            return
    }

    public final com.apple.android.music.player2.FullScreenVideoViewModel U() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f47220i0
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = (com.apple.android.music.player2.FullScreenVideoViewModel) r0
            return r0
    }

    public final void V(J4.C1483x r4) {
            r3 = this;
            ai.t r0 = r3.f47215d0
            java.lang.Object r1 = r0.getValue()
            z3.F$c r1 = (z3.F.c) r1
            r4.Y(r1)
            ai.t r1 = r3.f47216e0
            java.lang.Object r1 = r1.getValue()
            J4.x$a r1 = (J4.C1483x.a) r1
            com.apple.android.music.player.C3890e.F(r1)
            java.lang.Object r1 = r0.getValue()
            z3.F$c r1 = (z3.F.c) r1
            r2 = 4
            int[] r2 = new int[]{r2}
            z3.F$b r2 = com.apple.android.music.player.f1.c(r2)
            r1.onEvents(r4, r2)
            java.lang.Object r0 = r0.getValue()
            z3.F$c r0 = (z3.F.c) r0
            z3.y r1 = r4.i0()
            r0.onMediaMetadataChanged(r1)
            android.os.Bundle r4 = r4.g()
            r3.Y(r4)
            return
    }

    public final void W(com.apple.android.music.playback.model.MediaPlayerTrackInfo r5) {
            r4 = this;
            java.util.Objects.toString(r5)
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 1
            r0.<init>(r1)
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_SET_TEXT_TRACK"
            r0.putParcelable(r1, r5)
            J4.x r1 = r4.getMediaBrowser()
            if (r1 == 0) goto L1e
            J4.r4 r2 = new J4.r4
            java.lang.String r3 = "com.apple.android.music.playback.command.SET_TEXT_TRACK"
            r2.<init>(r3, r0)
            r1.q0(r2, r0)
        L1e:
            com.apple.android.music.player2.FullScreenVideoViewModel r4 = r4.U()
            r4.setSelectedSubtitleTrack(r5)
            return
    }

    public final void X(p509z3.W r6) {
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L8
            int r1 = r6.f86692a     // Catch: java.lang.Exception -> L6
            goto L9
        L6:
            r6 = move-exception
            goto L4e
        L8:
            r1 = r0
        L9:
            if (r6 == 0) goto Le
            int r2 = r6.f86693b     // Catch: java.lang.Exception -> L6
            goto Lf
        Le:
            r2 = r0
        Lf:
            if (r6 == 0) goto L14
            float r6 = r6.f86694c     // Catch: java.lang.Exception -> L6
            goto L16
        L14:
            r6 = 1065353216(0x3f800000, float:1.0)
        L16:
            if (r1 == 0) goto L1c
            if (r2 == 0) goto L1c
            r3 = 1
            goto L1d
        L1c:
            r3 = r0
        L1d:
            r5.f47217f0 = r3     // Catch: java.lang.Exception -> L6
            r4 = 0
            if (r3 == 0) goto L3d
            float r1 = (float) r1     // Catch: java.lang.Exception -> L6
            float r1 = r1 * r6
            int r6 = p347qi.a.b(r1)     // Catch: java.lang.Exception -> L6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6
            r1.<init>()     // Catch: java.lang.Exception -> L6
            r1.append(r6)     // Catch: java.lang.Exception -> L6
            java.lang.String r6 = ":"
            r1.append(r6)     // Catch: java.lang.Exception -> L6
            r1.append(r2)     // Catch: java.lang.Exception -> L6
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> L6
            goto L3e
        L3d:
            r6 = r4
        L3e:
            if (r6 == 0) goto L53
            q8.G r1 = r5.f47221j0     // Catch: java.lang.Exception -> L6
            if (r1 == 0) goto L48
            r1.o0(r6)     // Catch: java.lang.Exception -> L6
            return
        L48:
            java.lang.String r6 = "binding"
            kotlin.jvm.internal.l.m(r6)     // Catch: java.lang.Exception -> L6
            throw r4     // Catch: java.lang.Exception -> L6
        L4e:
            p080dc.c.c(r6)
            r5.f47217f0 = r0
        L53:
            return
    }

    public final void Y(android.os.Bundle r8) {
            r7 = this;
            r0 = 0
            if (r8 == 0) goto Lc
            com.apple.android.music.playback.model.MediaPlayerTrackInfo[] r8 = com.apple.android.music.playback.PlaybackExtras.readAvailableTracks(r8)     // Catch: java.lang.Exception -> L8
            goto Ld
        L8:
            r8 = move-exception
            p080dc.c.c(r8)
        Lc:
            r8 = r0
        Ld:
            if (r8 != 0) goto L10
            return
        L10:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            kotlin.jvm.internal.b r8 = D1.c.s(r8)
        L1e:
            boolean r3 = r8.hasNext()
            r4 = 3
            if (r3 == 0) goto L59
            java.lang.Object r3 = r8.next()
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r3 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r3
            int r5 = r3.getType()
            r6 = 1
            if (r5 == r6) goto L48
            if (r5 == r4) goto L38
            r4 = 4
            if (r5 == r4) goto L38
            goto L1e
        L38:
            m1.o r4 = com.apple.android.music.utils.ExtensionsKt.f51081a
            int r4 = r3.getRoleFlags()
            r5 = 16384(0x4000, float:2.2959E-41)
            r4 = r4 & r5
            if (r4 != r5) goto L44
            goto L1e
        L44:
            r2.add(r3)
            goto L1e
        L48:
            java.lang.String r4 = r3.getDisplayName()
            if (r4 == 0) goto L1e
            int r4 = r4.length()
            if (r4 != 0) goto L55
            goto L1e
        L55:
            r1.add(r3)
            goto L1e
        L59:
            com.apple.android.music.player2.FullScreenVideoViewModel r8 = r7.U()
            r8.setSubtitleTracks(r2)
            com.apple.android.music.player2.FullScreenVideoViewModel r8 = r7.U()
            r8.setLanguageTracks(r1)
            androidx.lifecycle.x r8 = E.a.g(r7)
            com.apple.android.music.player2.FullScreenVideoActivity$j r1 = new com.apple.android.music.player2.FullScreenVideoActivity$j
            r1.<init>(r7, r0)
            Nj.C1699g.c(r8, r0, r0, r1, r4)
            return
    }

    public final void Z(android.view.Surface r2) {
            r1 = this;
            J4.x r0 = r1.getMediaBrowser()
            if (r0 == 0) goto L18
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46290b
            if (r0 == 0) goto L11
            r0.setVideoOutputSurface(r2)
        L11:
            if (r2 == 0) goto L15
            r2 = 1
            goto L16
        L15:
            r2 = 0
        L16:
            r1.f47219h0 = r2
        L18:
            return
    }

    @Override // p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(J4.C1483x r2) {
            r1 = this;
            java.lang.String r0 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.V(r2)
            boolean r2 = r1.f47218g0
            if (r2 == 0) goto L25
            q8.G r2 = r1.f47221j0
            if (r2 == 0) goto L1e
            android.view.SurfaceView r2 = r2.f69967b0
            android.view.SurfaceHolder r2 = r2.getHolder()
            android.view.Surface r2 = r2.getSurface()
            r1.Z(r2)
            return
        L1e:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L25:
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r9) {
            r8 = this;
            e.G r0 = new e.G
            r1 = 0
            r2 = 2
            e.E r3 = p089e.E.f56982a
            r0.<init>(r1, r1, r2, r3)
            e.G r4 = new e.G
            r4.<init>(r1, r1, r2, r3)
            p089e.n.a(r8, r0, r4)
            super.onCreate(r9)
            r9 = 2131558456(0x7f0d0038, float:1.8742228E38)
            androidx.databinding.ViewDataBinding r9 = androidx.databinding.g.e(r8, r9)
            q8.G r9 = (p338q8.G) r9
            android.view.SurfaceView r0 = r9.f69967b0
            r3 = 1
            r0.setSecure(r3)
            p1.i1$b r0 = new p1.i1$b
            r0.<init>(r8)
            androidx.compose.ui.platform.ComposeView r4 = r9.f69964Y
            r4.setViewCompositionStrategy(r0)
            com.apple.android.music.player2.FullScreenVideoActivity$e r0 = new com.apple.android.music.player2.FullScreenVideoActivity$e
            r0.<init>(r8)
            H0.h r5 = new H0.h
            r6 = 687349397(0x28f81e95, float:2.7546794E-14)
            r5.<init>(r6, r0, r3)
            r4.setContent(r5)
            androidx.media3.ui.SubtitleView r0 = r9.f69965Z
            java.lang.String r4 = "subtitlesView"
            kotlin.jvm.internal.l.f(r0, r4)
            r0.setViewType(r2)     // Catch: java.lang.Throwable -> L48
            goto L4b
        L48:
            r0.setViewType(r3)
        L4b:
            java.util.List<java.lang.String> r2 = p036bc.g.f35687K
            r0.setCustomTypefaceUris(r2)
            android.content.res.Resources r2 = r0.getResources()
            r4 = 2131166733(0x7f07060d, float:1.794772E38)
            float r2 = r2.getFloat(r4)
            android.content.res.Resources r4 = r0.getResources()
            r5 = 2131166732(0x7f07060c, float:1.7947718E38)
            float r4 = r4.getFloat(r5)
            android.content.res.Resources r5 = r0.getResources()
            r6 = 2131166734(0x7f07060e, float:1.7947722E38)
            float r5 = r5.getFloat(r6)
            android.content.res.Resources r6 = r0.getResources()
            r7 = 2131166731(0x7f07060b, float:1.7947716E38)
            float r6 = r6.getFloat(r7)
            r0.f32075f = r2
            r0.f32076g = r4
            r0.f32077h = r5
            r0.f32078j = r6
            r0.a()
            android.content.res.Resources r2 = r0.getResources()
            r4 = 2131166735(0x7f07060f, float:1.7947724E38)
            float r2 = r2.getFloat(r4)
            r0.setBackgroundRadius(r2)
            r8.f47221j0 = r9
            android.view.SurfaceView r9 = r9.f69967b0
            android.view.SurfaceHolder r9 = r9.getHolder()
            com.apple.android.music.player2.d r0 = new com.apple.android.music.player2.d
            r0.<init>(r8)
            r9.addCallback(r0)
            android.content.ContentResolver r9 = r8.getContentResolver()
            android.net.Uri r0 = android.provider.Settings.System.CONTENT_URI
            ai.t r2 = r8.f47222k0
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.player2.FullScreenVideoActivity$k r2 = (com.apple.android.music.player2.FullScreenVideoActivity.k) r2
            r9.registerContentObserver(r0, r3, r2)
            androidx.lifecycle.x r9 = E.a.g(r8)
            com.apple.android.music.player2.e r0 = new com.apple.android.music.player2.e
            r2 = 0
            r0.<init>(r8, r2)
            r3 = 3
            Nj.C1699g.c(r9, r2, r2, r0, r3)
            q8.G r9 = r8.f47221j0
            if (r9 == 0) goto L13e
            Gf.m r0 = new Gf.m
            r4 = 2
            r0.<init>(r8, r4)
            androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f69963X
            r9.setOnClickListener(r0)
            java.lang.String r9 = "audio"
            java.lang.Object r9 = r8.getSystemService(r9)
            boolean r0 = r9 instanceof android.media.AudioManager
            if (r0 == 0) goto Le0
            android.media.AudioManager r9 = (android.media.AudioManager) r9
            goto Le1
        Le0:
            r9 = r2
        Le1:
            if (r9 == 0) goto Le6
            r8.T(r9)
        Le6:
            Qj.b0 r9 = p202ja.C5125l.a()
            androidx.lifecycle.CoroutineLiveData r9 = androidx.lifecycle.C2916n.b(r9, r2, r3)
            U5.N r0 = new U5.N
            r4 = 6
            r0.<init>(r8, r4)
            com.apple.android.music.player2.FullScreenVideoActivity$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.player2.FullScreenVideoActivity$sam$androidx_lifecycle_Observer$0
            r4.<init>(r0)
            r9.observe(r8, r4)
            androidx.lifecycle.x r9 = E.a.g(r8)
            com.apple.android.music.player2.f r0 = new com.apple.android.music.player2.f
            r0.<init>(r8, r2)
            Nj.C1699g.c(r9, r2, r2, r0, r3)
            lh.b r9 = p248lh.b.b()
            com.apple.android.music.player2.FullScreenVideoActivity$b r0 = r8.f47224m0
            r9.j(r1, r0, r1)
            android.view.Window r9 = r8.getWindow()
            android.view.Window r8 = r8.getWindow()
            android.view.View r8 = r8.getDecorView()
            x2.v r0 = new x2.v
            r0.<init>(r8)
            int r8 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r8 < r1) goto L12e
            x2.W$c r8 = new x2.W$c
            r8.<init>(r9, r0)
            goto L133
        L12e:
            x2.W$a r8 = new x2.W$a
            r8.<init>(r9, r0)
        L133:
            r8.c()
            r9 = 519(0x207, float:7.27E-43)
            android.view.WindowInsetsController r8 = r8.f82835a
            r8.hide(r9)
            return
        L13e:
            java.lang.String r8 = "binding"
            kotlin.jvm.internal.l.m(r8)
            throw r2
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
            r2 = this;
            super.onDestroy()
            J4.x r0 = r2.getMediaBrowser()
            ai.t r1 = r2.f47216e0
            java.lang.Object r1 = r1.getValue()
            J4.x$a r1 = (J4.C1483x.a) r1
            com.apple.android.music.player.C3890e.H(r1)
            if (r0 == 0) goto L1f
            ai.t r1 = r2.f47215d0
            java.lang.Object r1 = r1.getValue()
            z3.F$c r1 = (z3.F.c) r1
            r0.m(r1)
        L1f:
            android.content.ContentResolver r0 = r2.getContentResolver()
            ai.t r1 = r2.f47222k0
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.player2.FullScreenVideoActivity$k r1 = (com.apple.android.music.player2.FullScreenVideoActivity.k) r1
            r0.unregisterContentObserver(r1)
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.player2.FullScreenVideoActivity$b r2 = r2.f47224m0
            r0.l(r2)
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onPause() {
            r1 = this;
            super.onPause()
            boolean r0 = r1.f47219h0
            if (r0 == 0) goto Lb
            r0 = 0
            r1.Z(r0)
        Lb:
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onResume() {
            r1 = this;
            super.onResume()
            boolean r0 = r1.f47218g0
            if (r0 == 0) goto L20
            q8.G r0 = r1.f47221j0
            if (r0 == 0) goto L19
            android.view.SurfaceView r0 = r0.f69967b0
            android.view.SurfaceHolder r0 = r0.getHolder()
            android.view.Surface r0 = r0.getSurface()
            r1.Z(r0)
            return
        L19:
            java.lang.String r1 = "binding"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
        L20:
            return
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
            r3 = this;
            super.onStart()
            ia.a r0 = p182ia.a.f59741a
            r0.getClass()
            J4.x r0 = p182ia.a.f59746f
            r1 = 0
            if (r0 == 0) goto L2c
            r3.V(r0)
            boolean r0 = r3.f47218g0
            if (r0 == 0) goto L32
            q8.G r0 = r3.f47221j0
            if (r0 == 0) goto L26
            android.view.SurfaceView r0 = r0.f69967b0
            android.view.SurfaceHolder r0 = r0.getHolder()
            android.view.Surface r0 = r0.getSurface()
            r3.Z(r0)
            goto L32
        L26:
            java.lang.String r3 = "binding"
            kotlin.jvm.internal.l.m(r3)
            throw r1
        L2c:
            p182ia.a.a(r3)
            p182ia.a.b()
        L32:
            java.lang.String r0 = "captioning"
            java.lang.Object r0 = r3.getSystemService(r0)
            boolean r2 = r0 instanceof android.view.accessibility.CaptioningManager
            if (r2 == 0) goto L3f
            r1 = r0
            android.view.accessibility.CaptioningManager r1 = (android.view.accessibility.CaptioningManager) r1
        L3f:
            if (r1 == 0) goto L59
            com.apple.android.music.player2.FullScreenVideoViewModel r3 = r3.U()
            android.view.accessibility.CaptioningManager$CaptionStyle r0 = r1.getUserStyle()
            java.lang.String r2 = "getUserStyle(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            float r1 = r1.getFontScale()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r3.setCaptionStyle(r0, r1)
        L59:
            return
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
            r2 = this;
            super.onStop()
            J4.x r0 = r2.getMediaBrowser()
            if (r0 == 0) goto L14
            ai.t r1 = r2.f47215d0
            java.lang.Object r1 = r1.getValue()
            z3.F$c r1 = (z3.F.c) r1
            r0.m(r1)
        L14:
            p182ia.a.f(r2)
            return
    }
}
