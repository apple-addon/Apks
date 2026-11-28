package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26887b;

    public /* synthetic */ i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f26886a = r2
            r0.f26887b = r1
            r0.<init>()
            return
    }

    public /* synthetic */ i(p453w7.C6569f r1, N8.d r2) {
            r0 = this;
            r1 = 11
            r0.f26886a = r1
            r0.<init>()
            r0.f26887b = r2
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r11.f26887b
            int r11 = r11.f26886a
            switch(r11) {
                case 0: goto L1a4;
                case 1: goto L19b;
                case 2: goto L185;
                case 3: goto L17c;
                case 4: goto L170;
                case 5: goto Leb;
                case 6: goto Lbc;
                case 7: goto Laa;
                case 8: goto L82;
                case 9: goto L76;
                case 10: goto L54;
                case 11: goto L2a;
                case 12: goto L1d;
                default: goto La;
            }
        La:
            C8.c r12 = (C8.c) r12
            java.lang.String r11 = "event"
            kotlin.jvm.internal.l.g(r12, r11)
            z8.h r3 = (p514z8.h) r3
            v8.b r11 = r3.f87285h
            if (r11 == 0) goto L1c
            r11.g(r12)
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L1c:
            return r2
        L1d:
            w1.L r12 = (p447w1.L) r12
            p447w1.H.k(r12, r1)
            java.lang.String r3 = (java.lang.String) r3
            p447w1.H.l(r3, r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L2a:
            z0.S r12 = (p506z0.S) r12
            java.lang.String r11 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r12, r11)
            N8.c$b r11 = new N8.c$b
            r11.<init>()
            r11.f13233a = r2
            java.lang.String r12 = "ShelfItem"
            r11.f13234b = r12
            long r0 = java.lang.System.currentTimeMillis()
            r11.b(r0)
            N8.d r3 = (N8.d) r3
            if (r3 == 0) goto L4e
            N8.c r11 = r11.a()
            r3.k(r11, r2)
        L4e:
            w7.f0 r11 = new w7.f0
            r11.<init>()
            return r11
        L54:
            com.apple.android.music.library.model.LibrarySections r12 = (com.apple.android.music.library.model.LibrarySections) r12
            java.lang.String r11 = "it"
            kotlin.jvm.internal.l.g(r12, r11)
            ja.Y r11 = p202ja.Y.f60604a
            r11.getClass()
            ja.E0 r11 = p202ja.Y.j()
            com.apple.android.music.library.model.LibrarySections r3 = (com.apple.android.music.library.model.LibrarySections) r3
            O2.e$a r12 = p202ja.Y.z(r3)
            r0 = -1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r11 = r11.d(r12, r0)
            java.lang.Integer r11 = (java.lang.Integer) r11
            return r11
        L76:
            g0.b r3 = (p132g0.C4984b) r3
            android.view.ActionMode r11 = r3.f58399h
            if (r11 == 0) goto L7f
            r11.invalidateContentRect()
        L7f:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L82:
            r0 = r12
            X0.e r0 = (X0.e) r0
            java.lang.String r11 = "$this$Canvas"
            kotlin.jvm.internal.l.g(r0, r11)
            kotlin.Pair[] r3 = (kotlin.Pair[]) r3
            r11 = 3
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r3, r11)
            kotlin.Pair[] r11 = (kotlin.Pair[]) r11
            r12 = 14
            r1 = 0
            V0.S r1 = V0.AbstractC2555v.a.h(r11, r1, r1, r12)
            r8 = 0
            r9 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r10 = 126(0x7e, float:1.77E-43)
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Laa:
            java.lang.String r12 = (java.lang.String) r12
            float r11 = com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.f50041g
            java.lang.String r11 = "newName"
            kotlin.jvm.internal.l.g(r12, r11)
            r11 = 2
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment r3 = (com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment) r3
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment.h1(r3, r12, r2, r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lbc:
            java.lang.Throwable r12 = (java.lang.Throwable) r12
            int r11 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            java.util.Objects.toString(r12)
            com.apple.android.music.common.views.VocalAttenuationControl r3 = (com.apple.android.music.common.views.VocalAttenuationControl) r3
            q8.eg r11 = r3.f42506e
            android.widget.ImageView r11 = r11.f72272Z
            r11.setActivated(r1)
            q8.eg r11 = r3.f42506e
            com.apple.android.music.common.views.MaskingView r11 = r11.f72273a0
            r11.setActivated(r1)
            boolean r11 = r3.f42500M
            if (r11 == 0) goto Ldd
            Nj.r0 r11 = r3.p()
            r3.f42501Q = r11
        Ldd:
            com.apple.android.music.common.views.VocalAttenuationControl$b r11 = r3.f42503b
            if (r11 == 0) goto Le8
            com.apple.android.music.common.views.VocalAttenuationControl$d r12 = com.apple.android.music.common.views.VocalAttenuationControl.d.ON
            com.apple.android.music.player.fragment.V r11 = (com.apple.android.music.player.fragment.V) r11
            r11.a(r12)
        Le8:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Leb:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            int r11 = com.apple.android.music.common.activity.y.f41336X0
            com.apple.android.music.common.activity.y r3 = (com.apple.android.music.common.activity.y) r3
            boolean r11 = r12.booleanValue()
            android.content.Intent r12 = r3.getIntent()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "gotoMainActivity, consumptionOnlyModeLaunched = "
            r4.<init>(r5)
            r4.append(r11)
            java.lang.String r5 = ", this = "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "y"
            R6.b.f(r5, r4, r0)
            if (r11 == 0) goto L11a
            r3.finish()
            goto L16d
        L11a:
            boolean r11 = A.b.g()
            if (r11 == 0) goto L12f
            Qb.a r11 = Qb.a.f15781a
            r11.getClass()
            boolean r11 = Qb.a.h()
            if (r11 == 0) goto L12f
            r11 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            goto L132
        L12f:
            r11 = 2131364612(0x7f0a0b04, float:1.8349066E38)
        L132:
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainContentActivity> r4 = com.apple.android.music.common.MainContentActivity.class
            r0.<init>(r3, r4)
            java.lang.String r4 = "intent_destination_id"
            r0.putExtra(r4, r11)
            if (r12 == 0) goto L14d
            android.os.Bundle r11 = r12.getExtras()
            if (r11 == 0) goto L14d
            android.os.Bundle r11 = r12.getExtras()
            r0.putExtras(r11)
        L14d:
            java.lang.String r11 = "startEnterTransition"
            r12 = 2130771980(0x7f01000c, float:1.7147065E38)
            r0.putExtra(r11, r12)
            java.lang.String r11 = "startExitTransition"
            r12 = 2130771982(0x7f01000e, float:1.714707E38)
            r0.putExtra(r11, r12)
            java.lang.String r11 = "finishEnterTransition"
            r0.putExtra(r11, r12)
            java.lang.String r11 = "finishExitTransition"
            r12 = 2130771981(0x7f01000d, float:1.7147068E38)
            r0.putExtra(r11, r12)
            r3.startActivity(r0)
        L16d:
            r3.f41339U0 = r1
            return r2
        L170:
            kotlin.Pair r12 = (kotlin.Pair) r12
            com.apple.android.music.collection2.fragment.AlbumPageFragment r3 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r3
            E7.a<com.apple.android.music.mediaapi.models.Album> r11 = r3.f39675d
            r11.a()
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L17c:
            com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel r3 = (com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel) r3
            java.util.List r12 = (java.util.List) r12
            androidx.lifecycle.H r11 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.h(r3, r12)
            return r11
        L185:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            java.lang.String r11 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            q8.q4 r3 = (p338q8.AbstractC6074q4) r3
            android.widget.ImageView r11 = r3.f73250d0
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L194
            goto L195
        L194:
            r0 = 4
        L195:
            r11.setVisibility(r0)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L19b:
            androidx.room.w r3 = (androidx.room.w) r3
            androidx.room.c r12 = (androidx.room.C2969c) r12
            p5.c r11 = androidx.room.w.a(r3, r12)
            return r11
        L1a4:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r12 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r12
            java.lang.String r11 = "listener"
            kotlin.jvm.internal.l.g(r12, r11)
            Y9.f r3 = (Y9.f) r3
            r12.onPlaybackStateUpdated(r3)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
