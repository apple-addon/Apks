package N9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$handleLyricsShareUri$1", f = "LyricsShareDeepLinkHandler.kt", l = {86, 124}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.Bundle f13322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.lifecycle.d0 f13323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f13325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f13326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ android.net.Uri f13327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f13328g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f13329a;

        public a(p089e.i r1) {
                r0 = this;
                r0.f13329a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                e.i r0 = r0.f13329a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f13330a;

        public b(p089e.i r1) {
                r0 = this;
                r0.f13330a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                e.i r0 = r0.f13330a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f13331a;

        public c(p089e.i r1) {
                r0 = this;
                r0.f13331a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                e.i r0 = r0.f13331a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    public d(java.lang.String r1, androidx.fragment.app.ActivityC2871t r2, android.net.Uri r3, int r4, kotlin.coroutines.Continuation<? super N9.d> r5) {
            r0 = this;
            r0.f13325d = r1
            r0.f13326e = r2
            r0.f13327f = r3
            r0.f13328g = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            N9.d r0 = new N9.d
            android.net.Uri r3 = r6.f13327f
            int r4 = r6.f13328g
            java.lang.String r1 = r6.f13325d
            androidx.fragment.app.t r2 = r6.f13326e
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
            N9.d r0 = (N9.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f13324c
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r2) goto L16
            androidx.lifecycle.d0 r0 = r12.f13323b
            android.os.Bundle r1 = r12.f13322a
            p020ai.r.b(r13)
            goto L132
        L16:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1e:
            p020ai.r.b(r13)
            goto L35
        L22:
            p020ai.r.b(r13)
            com.apple.android.music.navigation.deeplink.E r13 = com.apple.android.music.navigation.deeplink.E.f45573a
            java.lang.String r1 = r12.f13325d
            androidx.fragment.app.t r5 = r12.f13326e
            r12.f13324c = r4
            java.lang.Object r13 = r13.a(r1, r5, r12)
            if (r13 != r0) goto L35
            goto L12f
        L35:
            com.apple.android.music.navigation.deeplink.E$a r13 = (com.apple.android.music.navigation.deeplink.E.a) r13
            androidx.fragment.app.t r1 = r12.f13326e
            androidx.lifecycle.D r1 = r1.f61764a
            androidx.lifecycle.u$b r1 = r1.f31431d
            androidx.lifecycle.u$b r5 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r1 = r1.a(r5)
            if (r1 != 0) goto L4f
            N9.h r13 = N9.h.f13346a
            android.net.Uri r12 = r12.f13327f
            java.util.Objects.toString(r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L4f:
            if (r13 != 0) goto L62
            N9.h r13 = N9.h.f13346a
            com.apple.android.music.navigation.deeplink.e r13 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
            android.net.Uri r0 = r12.f13327f
            androidx.fragment.app.t r12 = r12.f13326e
            r13.getClass()
            com.apple.android.music.navigation.deeplink.C3836e.d(r0, r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L62:
            r1 = r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r5 = r12.f13325d
            java.lang.String r6 = r13.f45574a
            java.lang.String r7 = "adamId"
            r2.putString(r7, r6)
            java.lang.String r6 = r13.f45575b
            java.lang.String r7 = "url"
            r2.putString(r7, r6)
            java.lang.String r6 = "highlightItemId"
            r2.putString(r6, r5)
            Qb.a r5 = Qb.a.f15781a
            r5.getClass()
            boolean r5 = Qb.a.h()
            if (r5 != 0) goto Lb2
            com.apple.android.music.navigation.deeplink.b r0 = new com.apple.android.music.navigation.deeplink.b
            N9.h r12 = N9.h.f13346a
            r12.getClass()
            com.apple.android.music.navigation.deeplink.j r12 = N9.h.f13347b
            int r1 = r12.f45628c
            com.apple.android.music.common.z r3 = r12.f45629d
            r4 = 0
            r5 = 0
            r6 = 24
            r0.<init>(r1, r2, r3, r4, r5, r6)
            Pj.c r12 = M9.p.f12363f
            r12.e(r0)
            lh.b r12 = p248lh.b.b()
            com.apple.android.music.common.event.UpsellEvent r0 = new com.apple.android.music.common.event.UpsellEvent
            com.apple.android.music.model.CollectionItemView r13 = r13.f45576c
            r0.<init>(r13)
            r12.f(r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lb2:
            androidx.fragment.app.t r5 = r12.f13326e
            N9.d$a r6 = new N9.d$a
            r6.<init>(r5)
            androidx.lifecycle.d0 r7 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel> r9 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.class
            vi.d r8 = r8.b(r9)
            N9.d$b r9 = new N9.d$b
            r9.<init>(r5)
            N9.d$c r10 = new N9.d$c
            r10.<init>(r5)
            r7.<init>(r8, r9, r6, r10)
            J4.x r5 = p182ia.a.f59746f
            if (r5 == 0) goto Le4
            int r6 = r5.getPlaybackState()
            boolean r8 = r5.getPlayWhenReady()
            int r6 = com.apple.android.music.player.f1.b(r6, r8)
            if (r6 != r4) goto Le4
            r6 = r4
            goto Le5
        Le4:
            r6 = r3
        Le5:
            if (r5 == 0) goto Lfd
            z3.y r5 = r5.i0()
            if (r5 == 0) goto Lfd
            android.os.Bundle r5 = r5.f87167J
            if (r5 == 0) goto Lfd
            java.lang.String r8 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_TYPE"
            int r5 = r5.getInt(r8, r3)
            java.lang.Integer r8 = new java.lang.Integer
            r8.<init>(r5)
            goto Lfe
        Lfd:
            r8 = 0
        Lfe:
            if (r8 != 0) goto L101
            goto L108
        L101:
            int r5 = r8.intValue()
            r9 = 3
            if (r5 == r9) goto L115
        L108:
            if (r8 != 0) goto L10b
            goto L113
        L10b:
            int r5 = r8.intValue()
            r8 = 6
            if (r5 != r8) goto L113
            goto L115
        L113:
            r5 = r3
            goto L116
        L115:
            r5 = r4
        L116:
            if (r6 != 0) goto L148
            if (r5 == 0) goto L11b
            goto L148
        L11b:
            N9.h r5 = N9.h.f13346a
            com.apple.android.music.model.CollectionItemView r13 = r13.f45576c
            int r6 = r12.f13328g
            androidx.fragment.app.t r8 = r12.f13326e
            r12.f13322a = r2
            r12.f13323b = r7
            r12.f13324c = r1
            java.lang.Object r13 = N9.h.a(r5, r13, r6, r8, r12)
            if (r13 != r0) goto L130
        L12f:
            return r0
        L130:
            r1 = r2
            r0 = r7
        L132:
            if (r13 == 0) goto L146
            java.lang.String r13 = com.apple.android.music.utils.G.f51125x
            r1.putBoolean(r13, r4)
            java.lang.Object r13 = r0.getValue()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r13 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r13
            java.lang.String r0 = r12.f13325d
            int r12 = r12.f13328g
            r13.setLyricsDeeplink(r0, r12, r3)
        L146:
            r7 = r1
            goto L156
        L148:
            java.lang.Object r13 = r7.getValue()
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r13 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r13
            java.lang.String r0 = r12.f13325d
            int r12 = r12.f13328g
            r13.setLyricsDeeplink(r0, r12, r4)
            r7 = r2
        L156:
            com.apple.android.music.navigation.deeplink.b r5 = new com.apple.android.music.navigation.deeplink.b
            N9.h r12 = N9.h.f13346a
            r12.getClass()
            com.apple.android.music.navigation.deeplink.j r12 = N9.h.f13347b
            int r6 = r12.f45628c
            com.apple.android.music.common.z r8 = r12.f45629d
            r9 = 0
            r10 = 0
            r11 = 24
            r5.<init>(r6, r7, r8, r9, r10, r11)
            Pj.c r12 = M9.p.f12363f
            r12.e(r5)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
