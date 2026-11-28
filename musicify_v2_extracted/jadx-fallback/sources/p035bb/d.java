package p035bb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35600b;

    public /* synthetic */ d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35599a = r2
            r0.f35600b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r10) {
            r9 = this;
            r0 = 0
            java.lang.Object r1 = r9.f35600b
            int r9 = r9.f35599a
            switch(r9) {
                case 0: goto L6c;
                case 1: goto L1f;
                case 2: goto Le;
                default: goto L8;
            }
        L8:
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController r1 = (com.apple.android.music.collection.mediaapi.controller.AlbumPageController) r1
            com.apple.android.music.collection.mediaapi.controller.AlbumPageController.L(r1, r10)
            return
        Le:
            java.lang.String r9 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46482J0
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r1 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r1
            com.apple.android.music.player.e1 r9 = r1.f46816a
            android.content.Context r10 = r10.getContext()
            r9.getClass()
            com.apple.android.music.player.e1.M0(r10)
            return
        L1f:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r1
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r2 = r1.f38940g
            if (r2 == 0) goto L66
            r4 = 0
            r6 = 0
            r3 = 0
            r7 = 6
            r8 = 0
            android.animation.Animator r9 = com.apple.android.music.collection.mediaapi.controller.PlaylistPageController.animateHeader$default(r2, r3, r4, r6, r7, r8)
            q8.tb r10 = r1.f38934d
            java.lang.String r2 = "mBinding"
            if (r10 == 0) goto L62
            q8.R1 r10 = r10.f73573i0
            java.lang.String r3 = "uberSearchFilter"
            kotlin.jvm.internal.l.f(r10, r3)
            r1.D1(r10)
            m7.f r10 = r1.z1()
            int r10 = r10.b()
            if (r9 == 0) goto L52
            com.apple.android.music.collection.mediaapi.fragment.a2 r0 = new com.apple.android.music.collection.mediaapi.fragment.a2
            r0.<init>(r1, r10)
            r9.addListener(r0)
            goto L5d
        L52:
            q8.tb r9 = r1.f38934d
            if (r9 == 0) goto L5e
            q8.R1 r9 = r9.f73573i0
            android.view.View r9 = r9.f30564d
            r9.setBackgroundColor(r10)
        L5d:
            return
        L5e:
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L62:
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L66:
            java.lang.String r9 = "playlistPageController"
            kotlin.jvm.internal.l.m(r9)
            throw r0
        L6c:
            com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
            if (r9 == 0) goto L79
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            boolean r9 = r9.isReady()
            goto L7a
        L79:
            r9 = 0
        L7a:
            com.apple.android.music.social.lightidentity.a r1 = (com.apple.android.music.social.lightidentity.a) r1
            r1.showLoader(r9)
            kotlin.jvm.internal.B r10 = new kotlin.jvm.internal.B
            r10.<init>()
            q8.i7 r2 = r1.f50289b
            if (r2 == 0) goto Lad
            com.apple.android.music.common.views.CustomEditText r2 = r2.f72597d0
            if (r2 == 0) goto L91
            android.text.Editable r2 = r2.getText()
            goto L92
        L91:
            r2 = r0
        L92:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r3 = r1.f1()
            java.lang.String r3 = r3.getUserName()
            boolean r3 = r2.equals(r3)
            r3 = r3 ^ 1
            r10.f62965a = r3
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r3 = r1.f1()
            r3.setUserName(r2)
        Lad:
            if (r9 != 0) goto Lb7
            androidx.fragment.app.t r9 = r1.getActivity()
            com.apple.android.music.common.r.u0(r9)
            goto Lf0
        Lb7:
            boolean r9 = r1.f50290c
            if (r9 == 0) goto Ld6
            q8.i7 r9 = r1.f50289b
            if (r9 == 0) goto Lc2
            java.lang.String r9 = r9.f72601h0
            goto Lc3
        Lc2:
            r9 = r0
        Lc3:
            if (r9 == 0) goto Ld6
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r9 = r1.f1()
            q8.i7 r10 = r1.f50289b
            if (r10 == 0) goto Lcf
            java.lang.String r0 = r10.f72601h0
        Lcf:
            kotlin.jvm.internal.l.d(r0)
            r9.updateProfileImage(r0)
            goto Lf0
        Ld6:
            androidx.lifecycle.C r9 = r1.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r9, r2)
            androidx.lifecycle.x r9 = E.a.g(r9)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.social.lightidentity.a$b r3 = new com.apple.android.music.social.lightidentity.a$b
            r3.<init>(r1, r10, r0)
            r10 = 2
            Nj.C1699g.c(r9, r2, r0, r3, r10)
        Lf0:
            return
    }
}
