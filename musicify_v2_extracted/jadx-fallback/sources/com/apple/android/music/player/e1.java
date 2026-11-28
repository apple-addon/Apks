package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 extends com.apple.android.music.common.r implements ia.a.c {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f46398i0 = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public com.google.android.material.bottomsheet.BottomSheetBehavior f46399T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f46400U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.apple.android.music.player.Y0 f46401V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public androidx.recyclerview.widget.p f46402W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f46403X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.apple.android.music.player.fragment.Q f46404Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public java.lang.Runnable f46405Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f46406a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f46407b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f46408c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.apple.android.music.player.fragment.PlayerMainFragment.l f46409d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f46410e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f46411f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.apple.android.music.common.actionsheet.ReactionsViewModel f46412g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f46413h0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Runnable f46414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f46415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.view.View f46416c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.e1 f46417d;

        public a(com.apple.android.music.player.e1 r1, java.lang.Runnable r2, java.util.ArrayList r3, android.view.View r4) {
                r0 = this;
                r0.<init>()
                r0.f46417d = r1
                r0.f46414a = r2
                r0.f46415b = r3
                r0.f46416c = r4
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                java.lang.Runnable r0 = r4.f46414a
                r0.run()
                java.util.ArrayList r0 = r4.f46415b
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
                com.apple.android.music.player.e1 r2 = r4.f46417d
                android.view.View r4 = r4.f46416c
                r3 = 0
                r2.a0(r0, r4, r1, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f46418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f46419b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.e1 f46420c;

        public b(com.apple.android.music.player.e1 r1, java.util.ArrayList r2, android.view.View r3) {
                r0 = this;
                r0.<init>()
                r0.f46420c = r1
                r0.f46418a = r2
                r0.f46419b = r3
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r4 = this;
                java.util.ArrayList r0 = r4.f46418a
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
                com.apple.android.music.player.e1 r2 = r4.f46420c
                android.view.View r4 = r4.f46419b
                r3 = 0
                r2.a0(r0, r4, r1, r3)
                return
        }
    }

    public e1(android.content.Context r2, com.apple.android.music.player.Y0 r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            r2 = 0
            r1.f46408c0 = r2
            r1.f46413h0 = r2
            r1.f46400U = r0
            r1.f46401V = r3
            return
    }

    public static void I0(android.view.View r5, com.apple.android.music.player.Y0 r6) {
            int r0 = r6.f46293H
            boolean r1 = r6.f46295M
            r2 = 0
            r3 = 1
            if (r1 != 0) goto Lf
            boolean r6 = r6.f46315y
            if (r6 != 0) goto Ld
            goto Lf
        Ld:
            r6 = r2
            goto L10
        Lf:
            r6 = r3
        L10:
            if (r0 != r3) goto L18
            if (r6 != 0) goto L18
            r1 = 2131232283(0x7f08061b, float:1.808067E38)
            goto L1b
        L18:
            r1 = 2131232281(0x7f080619, float:1.8080667E38)
        L1b:
            boolean r4 = r5 instanceof android.widget.ImageView
            if (r4 == 0) goto L25
            r4 = r5
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r4.setImageResource(r1)
        L25:
            r1 = r6 ^ 1
            r5.setActivated(r1)
            if (r0 == 0) goto L2d
            r2 = r3
        L2d:
            r5.setSelected(r2)
            r1 = r6 ^ 1
            r5.setEnabled(r1)
            if (r6 == 0) goto L43
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132018278(0x7f140466, float:1.9674858E38)
            java.lang.String r6 = r6.getString(r0)
            goto L70
        L43:
            if (r0 != 0) goto L51
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132019104(0x7f1407a0, float:1.9676533E38)
            java.lang.String r6 = r6.getString(r0)
            goto L70
        L51:
            if (r0 != r3) goto L5f
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132019336(0x7f140888, float:1.9677004E38)
            java.lang.String r6 = r6.getString(r0)
            goto L70
        L5f:
            r6 = 2
            if (r0 != r6) goto L6e
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2132019332(0x7f140884, float:1.9676996E38)
            java.lang.String r6 = r6.getString(r0)
            goto L70
        L6e:
            java.lang.String r6 = ""
        L70:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r5.getResources()
            r2 = 2132019331(0x7f140883, float:1.9676994E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.setContentDescription(r6)
            return
    }

    public static void J0(android.view.View r3, com.apple.android.music.player.Y0 r4) {
            boolean r0 = r4.f46314x
            boolean r1 = r4.f46295M
            if (r1 != 0) goto Ld
            boolean r4 = r4.l
            if (r4 != 0) goto Lb
            goto Ld
        Lb:
            r4 = 0
            goto Le
        Ld:
            r4 = 1
        Le:
            r1 = r4 ^ 1
            r3.setActivated(r1)
            r3.setSelected(r0)
            r1 = r4 ^ 1
            r3.setEnabled(r1)
            boolean r1 = r3 instanceof android.widget.ImageView
            if (r1 == 0) goto L28
            r1 = r3
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r2 = 2131232286(0x7f08061e, float:1.8080677E38)
            r1.setImageResource(r2)
        L28:
            if (r4 == 0) goto L36
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2132018278(0x7f140466, float:1.9674858E38)
            java.lang.String r4 = r4.getString(r0)
            goto L4f
        L36:
            if (r0 == 0) goto L44
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2132019112(0x7f1407a8, float:1.967655E38)
            java.lang.String r4 = r4.getString(r0)
            goto L4f
        L44:
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2132019104(0x7f1407a0, float:1.9676533E38)
            java.lang.String r4 = r4.getString(r0)
        L4f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2132019726(0x7f140a0e, float:1.9677795E38)
            java.lang.String r1 = r1.getString(r2)
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.setContentDescription(r4)
            return
    }

    public static void K0(android.content.Context r1, android.os.Bundle r2) {
            boolean r0 = r1 instanceof com.apple.android.music.common.activity.PlayerActivity
            if (r0 == 0) goto L12
            com.apple.android.music.common.activity.PlayerActivity r1 = (com.apple.android.music.common.activity.PlayerActivity) r1
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = r1.Z0()
            if (r1 == 0) goto L23
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            r1.s1(r0, r2)
            return
        L12:
            com.apple.android.music.common.fragment.MusicContentFragment r1 = x0(r1)
            if (r1 == 0) goto L23
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = r1.q1()
            if (r1 == 0) goto L23
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            r1.s1(r0, r2)
        L23:
            return
    }

    public static void L0(android.content.Context r3) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = com.apple.android.music.utils.G.f51115m
            r2 = 1
            r0.putBoolean(r1, r2)
            K0(r3, r0)
            return
    }

    public static void M0(android.content.Context r3) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = com.apple.android.music.utils.G.f51116n
            r2 = 1
            r0.putBoolean(r1, r2)
            boolean r1 = r3 instanceof com.apple.android.music.common.activity.PlayerActivity
            if (r1 == 0) goto L1d
            com.apple.android.music.common.activity.PlayerActivity r3 = (com.apple.android.music.common.activity.PlayerActivity) r3
            com.apple.android.music.player.fragment.PlayerMainFragment r3 = r3.Z0()
            if (r3 == 0) goto L2e
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE
            r3.s1(r1, r0)
            return
        L1d:
            com.apple.android.music.common.fragment.MusicContentFragment r3 = x0(r3)
            if (r3 == 0) goto L2e
            com.apple.android.music.player.fragment.PlayerMainFragment r3 = r3.q1()
            if (r3 == 0) goto L2e
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE
            r3.s1(r1, r0)
        L2e:
            return
    }

    public static boolean N0(int r6, com.apple.android.music.model.BaseContentItem r7, com.apple.android.music.player.Y0 r8) {
            r0 = 0
            if (r7 == 0) goto L8
            int r1 = r7.getContentType()
            goto L9
        L8:
            r1 = r0
        L9:
            if (r8 == 0) goto Le
            boolean r2 = r8.f46304a
            goto Lf
        Le:
            r2 = r0
        Lf:
            if (r8 == 0) goto L14
            int r8 = r8.f46306c
            goto L15
        L14:
            r8 = r0
        L15:
            r3 = 1
            if (r7 == 0) goto L38
            r7.getNameRaw()
            r7.getContentType()
            boolean r4 = r7 instanceof com.apple.android.music.model.RadioStation
            if (r4 == 0) goto L38
            com.apple.android.music.model.RadioStation r7 = (com.apple.android.music.model.RadioStation) r7
            com.apple.android.music.model.RadioStation$StreamType r4 = r7.getStreamType()
            com.apple.android.music.model.RadioStation$StreamType r5 = com.apple.android.music.model.RadioStation.StreamType.Other
            if (r4 != r5) goto L38
            r7.isLiveRadio()
            com.apple.android.music.model.RadioStation$StreamType r7 = r7.getStreamType()
            java.util.Objects.toString(r7)
            r7 = r3
            goto L39
        L38:
            r7 = r0
        L39:
            r4 = 3
            if (r6 == r4) goto L57
            r4 = 4
            if (r6 == r4) goto L57
            r4 = 6
            r5 = 300(0x12c, float:4.2E-43)
            if (r6 != r4) goto L46
            if (r8 > r5) goto L57
        L46:
            r4 = 5
            if (r6 != r4) goto L4b
            if (r8 > r5) goto L57
        L4b:
            r6 = 9
            if (r1 != r6) goto L56
            if (r2 != 0) goto L56
            if (r8 <= r5) goto L56
            if (r7 != 0) goto L56
            goto L57
        L56:
            return r0
        L57:
            return r3
    }

    public static void w0(android.widget.ImageView r1, boolean r2, int r3) {
            if (r3 != 0) goto L3
            return
        L3:
            r0 = 1
            if (r3 != r0) goto L16
            if (r2 == 0) goto Lf
            r2 = 2131232274(0x7f080612, float:1.8080653E38)
            r3 = 2132019923(0x7f140ad3, float:1.9678195E38)
            goto L1c
        Lf:
            r2 = 2131232264(0x7f080608, float:1.8080632E38)
            r3 = 2132019127(0x7f1407b7, float:1.967658E38)
            goto L1c
        L16:
            r2 = 2131232266(0x7f08060a, float:1.8080636E38)
            r3 = 2132019153(0x7f1407d1, float:1.9676633E38)
        L1c:
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            r1.setImageDrawable(r2)
            android.content.res.Resources r2 = r1.getResources()
            java.lang.String r2 = r2.getString(r3)
            r1.setContentDescription(r2)
            return
    }

    public static com.apple.android.music.common.fragment.MusicContentFragment x0(android.content.Context r1) {
            boolean r0 = r1 instanceof com.apple.android.music.common.MainActivity
            if (r0 == 0) goto L20
            com.apple.android.music.common.MainActivity r1 = (com.apple.android.music.common.MainActivity) r1
            androidx.fragment.app.H r1 = r1.M()
            r0 = 2131363878(0x7f0a0826, float:1.8347577E38)
            androidx.fragment.app.o r1 = r1.D(r0)
            if (r1 == 0) goto L20
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            androidx.fragment.app.o r1 = r1.f30903y
            boolean r0 = r1 instanceof com.apple.android.music.common.fragment.MusicContentFragment
            if (r0 == 0) goto L20
            com.apple.android.music.common.fragment.MusicContentFragment r1 = (com.apple.android.music.common.fragment.MusicContentFragment) r1
            return r1
        L20:
            r1 = 0
            return r1
    }

    public static java.lang.String y0(com.apple.android.music.model.PlaybackItem r2) {
            if (r2 != 0) goto L4
            r2 = 0
            return r2
        L4:
            int r0 = r2.getContentType()
            r1 = 1
            if (r0 != r1) goto L32
            r0 = r2
            com.apple.android.music.model.Song r0 = (com.apple.android.music.model.Song) r0
            boolean r0 = r0.isShowComposer()
            if (r0 == 0) goto L32
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r1 = r2.getDescription()
            java.lang.String r2 = r2.getSubTitle()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2}
            r1 = 2132017918(0x7f1402fe, float:1.9674128E38)
            java.lang.String r2 = r0.getString(r1, r2)
            return r2
        L32:
            int r0 = r2.getContentType()
            r1 = 9
            if (r0 != r1) goto L5a
            java.lang.String r0 = r2.getNowPlayingSubtitle()
            if (r0 == 0) goto L5a
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.String r2 = r2.getNowPlayingSubtitle()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r1 = 2132019285(0x7f140855, float:1.96769E38)
            java.lang.String r2 = r0.getString(r1, r2)
            return r2
        L5a:
            java.lang.String r2 = r2.getNowPlayingSubtitle()
            return r2
    }

    public final void A0(android.content.Context r4, com.apple.android.music.model.CollectionItemView r5) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 == 0) goto L51
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 != 0) goto L13
            goto L51
        L13:
            boolean r3 = r4 instanceof androidx.fragment.app.ActivityC2871t
            if (r3 == 0) goto L50
            if (r5 == 0) goto L50
            int r3 = r5.getLikeState()
            java.lang.String r0 = "contextualAction"
            r1 = 2
            r2 = 1
            if (r3 != r1) goto L3a
            r5.getTitle()
            r5.getId()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r5)
            com.apple.android.music.metrics.b.S(r4, r3, r0)
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            com.apple.android.medialibrary.library.MediaLibrary$f r3 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r2)
            F9.o.v(r5, r3, r2, r2)
            return
        L3a:
            com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r5)
            com.apple.android.music.metrics.b.A(r4, r3, r0)
            r5.getTitle()
            r5.getId()
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            com.apple.android.medialibrary.library.MediaLibrary$f r3 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r1)
            F9.o.v(r5, r3, r1, r2)
        L50:
            return
        L51:
            com.apple.android.music.common.activity.BaseActivity r3 = r3.I()
            com.apple.android.music.common.r.u0(r3)
            return
    }

    public final void B0(android.content.Context r17, com.apple.android.music.model.CollectionItemView r18, com.apple.android.music.model.CollectionItemView r19) {
            r16 = this;
            r0 = r17
            boolean r1 = r0 instanceof androidx.fragment.app.ActivityC2871t
            if (r1 == 0) goto L36
            r3 = r0
            androidx.fragment.app.t r3 = (androidx.fragment.app.ActivityC2871t) r3
            if (r18 == 0) goto L36
            r6 = -1
            r7 = 0
            r8 = 0
            r2 = r16
            r4 = r18
            r5 = r19
            r2.U(r3, r4, r5, r6, r7, r8)
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.PlayerActivity
            if (r0 == 0) goto L36
            com.apple.android.music.common.activity.BaseActivity r0 = r16.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r12 = "button"
            r13 = 0
            r11 = 0
            r14 = 0
            r15 = 0
            r9 = r16
            r10 = r18
            java.util.ArrayList r3 = r9.N(r10, r11, r12, r13, r14, r15)
            java.lang.String r4 = "showContextMenu"
            com.apple.android.music.metrics.b.v(r0, r1, r2, r4, r3)
        L36:
            return
    }

    public final void C0(com.apple.android.music.model.CollectionItemView r11) {
            r10 = this;
            J4.x r0 = r10.getMediaBrowser()
            if (r0 == 0) goto L44
            r1 = 0
            r10.f46408c0 = r1
            int r1 = r10.f46406a0
            com.apple.android.music.model.BaseContentItem r2 = r10.f41702j
            com.apple.android.music.player.Y0 r3 = r10.f46401V
            boolean r1 = N0(r1, r2, r3)
            if (r1 == 0) goto L2a
            long r1 = r10.f46407b0
            r3 = 30000(0x7530, double:1.4822E-319)
            long r1 = r1 + r3
            com.apple.android.music.player.Y0 r3 = r10.f46401V
            int r3 = r3.f46306c
            long r3 = (long) r3
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            long r1 = java.lang.Math.min(r1, r3)
            r0.seekTo(r1)
            goto L2d
        L2a:
            r0.y()
        L2d:
            if (r11 == 0) goto L44
            com.apple.android.music.common.activity.BaseActivity r3 = r10.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SKIP
            java.lang.String r6 = r11.getId()
            java.lang.String r7 = r11.getUrl()
            r8 = 0
            r9 = 0
            com.apple.android.music.metrics.b.t(r3, r4, r5, r6, r7, r8, r9)
        L44:
            return
    }

    public final void D0(com.apple.android.music.model.CollectionItemView r17) {
            r16 = this;
            J4.x r0 = r16.getMediaBrowser()
            if (r0 == 0) goto L46
            r1 = 0
            r2 = r16
            r2.f46408c0 = r1
            boolean r1 = r0.getPlayWhenReady()
            if (r1 == 0) goto L2c
            r0.pause()
            if (r17 == 0) goto L46
            com.apple.android.music.common.activity.BaseActivity r2 = r2.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PAUSE
            java.lang.String r5 = r17.getId()
            java.lang.String r6 = r17.getUrl()
            r7 = 0
            r8 = 0
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
            return
        L2c:
            r0.play()
            if (r17 == 0) goto L46
            com.apple.android.music.common.activity.BaseActivity r9 = r2.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r12 = r17.getId()
            java.lang.String r13 = r17.getUrl()
            r14 = 0
            r15 = 0
            com.apple.android.music.metrics.b.t(r9, r10, r11, r12, r13, r14, r15)
        L46:
            return
    }

    public final void E0(com.apple.android.music.model.CollectionItemView r11) {
            r10 = this;
            J4.x r0 = r10.getMediaBrowser()
            if (r0 == 0) goto L3e
            r1 = 1
            r10.f46408c0 = r1
            int r1 = r10.f46406a0
            com.apple.android.music.model.BaseContentItem r2 = r10.f41702j
            com.apple.android.music.player.Y0 r3 = r10.f46401V
            boolean r1 = N0(r1, r2, r3)
            if (r1 == 0) goto L24
            long r1 = r10.f46407b0
            r3 = 30000(0x7530, double:1.4822E-319)
            long r1 = r1 - r3
            r3 = 0
            long r1 = java.lang.Math.max(r3, r1)
            r0.seekTo(r1)
            goto L27
        L24:
            r0.w()
        L27:
            if (r11 == 0) goto L3e
            com.apple.android.music.common.activity.BaseActivity r3 = r10.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.BACK
            java.lang.String r6 = r11.getId()
            java.lang.String r7 = r11.getUrl()
            r8 = 0
            r9 = 0
            com.apple.android.music.metrics.b.t(r3, r4, r5, r6, r7, r8, r9)
        L3e:
            return
    }

    public final void F0(p509z3.C7059w r3) {
            r2 = this;
            J4.x r2 = r2.getMediaBrowser()
            if (r2 == 0) goto L24
            z3.y r3 = r3.f86992d
            android.os.Bundle r3 = r3.f87167J
            if (r3 == 0) goto L24
            java.lang.String r0 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r0 = r3.getLong(r0)
            z3.M r3 = r2.getCurrentTimeline()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            int r3 = r3.b(r0)
            r0 = -1
            if (r3 == r0) goto L24
            r2.seekToDefaultPosition(r3)
        L24:
            return
    }

    public final void G0(com.apple.android.music.model.PlaybackItem r11, com.apple.android.music.model.CollectionItemView r12, java.lang.String r13, android.content.Context r14, android.view.View r15) {
            r10 = this;
            if (r11 != 0) goto L4
            goto L18a
        L4:
            int r0 = r11.getContentType()
            r1 = 0
            r3 = 4
            r4 = 1
            if (r0 != r4) goto L26
            java.lang.String r0 = r11.getCollectionId()
            if (r0 != 0) goto L3d
            long r5 = r11.getPersistentId()
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L3d
            if (r13 != 0) goto L3d
            int r0 = r12.getContentType()
            if (r0 == r3) goto L3d
            goto L18a
        L26:
            int r0 = r11.getContentType()
            r5 = 2
            if (r0 != r5) goto L3d
            java.lang.String r0 = r11.getCollectionId()
            if (r0 != 0) goto L3d
            java.lang.String r0 = r12.getId()
            if (r0 != 0) goto L3d
            if (r13 != 0) goto L3d
            goto L18a
        L3d:
            java.util.ArrayList r0 = new java.util.ArrayList
            r5 = 3
            r0.<init>(r5)
            java.lang.String r5 = "0"
            r6 = 27
            r7 = 30
            if (r13 == 0) goto L72
            boolean r8 = r5.equals(r13)
            if (r8 != 0) goto L72
            int r8 = r11.getContentType()
            if (r8 == r7) goto L72
            int r8 = r11.getContentType()
            if (r8 == r6) goto L72
            com.apple.android.music.model.ArtistCollectionItem r8 = new com.apple.android.music.model.ArtistCollectionItem
            r8.<init>()
            r8.setArtistId(r13)
            r8.setId(r13)
            java.lang.String r13 = r11.getArtistName()
            r8.setTitle(r13)
            r0.add(r8)
        L72:
            java.lang.String r13 = r11.getCollectionId()
            if (r13 == 0) goto Lab
            java.lang.String r13 = r11.getCollectionId()
            boolean r13 = r5.equals(r13)
            if (r13 != 0) goto Lab
            int r13 = r11.getContentType()
            if (r13 == r7) goto Lab
            int r13 = r11.getContentType()
            if (r13 == r6) goto Lab
            com.apple.android.music.model.AlbumCollectionItem r13 = new com.apple.android.music.model.AlbumCollectionItem
            r13.<init>()
            java.lang.String r5 = r11.getCollectionId()
            r13.setId(r5)
            boolean r5 = r11.isInLibrary()
            r13.setInLibrary(r5)
            java.lang.String r5 = r11.getCollectionName()
            r13.setTitle(r5)
            r0.add(r13)
        Lab:
            int r13 = r12.getContentType()
            r5 = 0
            if (r13 != r3) goto Le4
            com.apple.android.music.model.PlaylistCollectionItem r13 = new com.apple.android.music.model.PlaylistCollectionItem
            r13.<init>()
            java.lang.String r8 = r12.getId()
            r13.setId(r8)
            long r8 = r12.getPersistentId()
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r1 == 0) goto Lc8
            r1 = r4
            goto Lc9
        Lc8:
            r1 = r5
        Lc9:
            r13.setInLibrary(r1)
            long r1 = r12.getPersistentId()
            r13.setPersistentId(r1)
            java.lang.String r1 = r12.getTitle()
            r13.setTitle(r1)
            java.lang.String r12 = r12.getArtworkToken()
            r13.setArtworkToken(r12)
            r0.add(r13)
        Le4:
            int r12 = r11.getContentType()
            if (r12 != r7) goto L10a
            r12 = r11
            com.apple.android.music.model.Movie r12 = (com.apple.android.music.model.Movie) r12
            com.apple.android.music.model.ArtistCollectionItem r13 = new com.apple.android.music.model.ArtistCollectionItem
            r13.<init>()
            java.lang.String r1 = r12.getArtistId()
            r13.setId(r1)
            long r1 = r12.getArtistPersistentId()
            r13.setPersistentId(r1)
            java.lang.String r12 = r12.getArtistName()
            r13.setTitle(r12)
            r0.add(r13)
        L10a:
            int r12 = r11.getContentType()
            if (r12 != r6) goto L134
            com.apple.android.music.model.Show r12 = new com.apple.android.music.model.Show
            r12.<init>()
            java.lang.String r13 = r11.getCollectionId()
            r12.setId(r13)
            java.lang.String r13 = r11.getArtistName()
            r12.setTitle(r13)
            boolean r13 = r11.isInLibrary()
            r12.setInLibrary(r13)
            long r1 = r11.getCollectionPersistentId()
            r12.setPersistentId(r1)
            r0.add(r12)
        L134:
            int r11 = r0.size()
            if (r11 <= r4) goto L16e
            boolean r10 = r14 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r10 == 0) goto L18a
            com.apple.android.music.common.activity.BaseActivity r14 = (com.apple.android.music.common.activity.BaseActivity) r14
            V9.a r10 = new V9.a
            r10.<init>()
            r10.f23522a = r0
            com.apple.android.music.player.C0 r11 = new com.apple.android.music.player.C0
            r11.<init>()
            android.os.Bundle r12 = new android.os.Bundle
            r12.<init>()
            java.lang.String r13 = "dataSource"
            r12.putSerializable(r13, r10)
            r11.setArguments(r12)
            androidx.fragment.app.H r10 = r14.M()
            r10.getClass()
            androidx.fragment.app.a r12 = new androidx.fragment.app.a
            r12.<init>(r10)
            java.lang.String r10 = "playeractionsheet"
            r12.d(r5, r11, r10, r4)
            r12.h(r4)
            return
        L16e:
            int r11 = r0.size()
            if (r11 != r4) goto L18a
            java.lang.Runnable r11 = r10.f46405Z
            if (r11 == 0) goto L17e
            com.apple.android.music.player.e1$a r12 = new com.apple.android.music.player.e1$a
            r12.<init>(r10, r11, r0, r15)
            goto L183
        L17e:
            com.apple.android.music.player.e1$b r12 = new com.apple.android.music.player.e1$b
            r12.<init>(r10, r0, r15)
        L183:
            r10.f46405Z = r12
            com.google.android.material.bottomsheet.BottomSheetBehavior r10 = r10.f46399T
            r10.M(r3)
        L18a:
            return
    }

    public final void H0(long r2, boolean r4) {
            r1 = this;
            J4.x r0 = r1.getMediaBrowser()
            if (r0 == 0) goto L15
            r0.seekTo(r2)
            if (r4 == 0) goto L15
            boolean r2 = r0.getPlayWhenReady()
            if (r2 != 0) goto L15
            r2 = 0
            r1.D0(r2)
        L15:
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0.a
    public final com.apple.android.music.player.fragment.PlayerMainFragment.l c() {
            r0 = this;
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = r0.f46409d0
            return r0
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void h(android.view.View r14) {
            r13 = this;
            J4.x r0 = r13.getMediaBrowser()
            if (r0 != 0) goto L8
            goto Lee
        L8:
            androidx.recyclerview.widget.p r1 = r13.f46402W
            boolean r2 = r1 instanceof com.apple.android.music.player.C3884b
            if (r2 == 0) goto L1c
            com.apple.android.music.player.b r1 = (com.apple.android.music.player.C3884b) r1
            com.apple.android.music.player.z0 r2 = r1.f46336C
            if (r2 == 0) goto L1c
            com.apple.android.music.player.z0 r1 = r1.f46336C
            boolean r1 = r1.l
            if (r1 == 0) goto L1c
            goto Lee
        L1c:
            int r1 = r14.getId()
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            switch(r1) {
                case 2131362204: goto L94;
                case 2131362220: goto L5a;
                case 2131362221: goto L2a;
                default: goto L28;
            }
        L28:
            goto Lee
        L2a:
            com.apple.android.music.player.Y0 r13 = r13.f46401V
            boolean r1 = r13.f46295M
            if (r1 != 0) goto L3c
            boolean r1 = r13.l
            if (r1 != 0) goto L35
            goto L3c
        L35:
            boolean r13 = r13.f46314x
            r13 = r13 ^ r6
            r0.setShuffleModeEnabled(r13)
            return
        L3c:
            android.view.View r13 = r14.getRootView()
            W7.d$c r14 = W7.d.c.SHUFFLE_UNAVAILABLE
            android.content.Context r0 = W7.d.f24797a
            if (r13 == 0) goto Lee
            android.content.res.Resources r0 = r13.getResources()
            int r1 = W7.d.c.e(r14)
            java.lang.CharSequence r0 = r0.getText(r1)
            java.lang.String r0 = r0.toString()
            W7.d.g(r13, r0, r14, r3, r2)
            return
        L5a:
            com.apple.android.music.player.Y0 r13 = r13.f46401V
            boolean r1 = r13.f46295M
            if (r1 != 0) goto L76
            boolean r1 = r13.f46315y
            if (r1 != 0) goto L65
            goto L76
        L65:
            int r13 = r13.f46293H
            if (r13 == 0) goto L71
            if (r13 == r6) goto L72
            if (r13 == r5) goto L6f
            r4 = r13
            goto L72
        L6f:
            r4 = r6
            goto L72
        L71:
            r4 = r5
        L72:
            r0.setRepeatMode(r4)
            return
        L76:
            android.view.View r13 = r14.getRootView()
            W7.d$c r14 = W7.d.c.REPEAT_UNAVAILABLE
            android.content.Context r0 = W7.d.f24797a
            if (r13 == 0) goto Lee
            android.content.res.Resources r0 = r13.getResources()
            int r1 = W7.d.c.e(r14)
            java.lang.CharSequence r0 = r0.getText(r1)
            java.lang.String r0 = r0.toString()
            W7.d.g(r13, r0, r14, r3, r2)
            return
        L94:
            com.apple.android.music.player.Y0 r0 = r13.f46401V
            int r0 = r0.f46294L
            r1 = 327(0x147, float:4.58E-43)
            if (r0 != r5) goto Lb3
            android.content.Context r14 = r14.getContext()
            com.apple.android.music.player.L0.P(r14, r4)
            com.apple.android.music.player.Y0 r14 = r13.f46401V
            r14.f46294L = r6
            r14.notifyPropertyChanged(r1)
            com.apple.android.music.player.Y0 r14 = r13.f46401V
            r14.notifyChange()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DEACTIVATE
        Lb1:
            r6 = r3
            goto Lcb
        Lb3:
            if (r0 != r6) goto Lb1
            android.content.Context r14 = r14.getContext()
            com.apple.android.music.player.L0.P(r14, r6)
            com.apple.android.music.player.Y0 r14 = r13.f46401V
            r14.f46294L = r5
            r14.notifyPropertyChanged(r1)
            com.apple.android.music.player.Y0 r14 = r13.f46401V
            r14.notifyChange()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTIVATE
            goto Lb1
        Lcb:
            if (r6 == 0) goto Lee
            com.apple.android.music.common.activity.BaseActivity r14 = r13.K()
            boolean r14 = r14 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r14 == 0) goto Lde
            com.apple.android.music.common.activity.BaseActivity r14 = r13.K()
            com.apple.android.music.common.activity.TopNavigationActivity r14 = (com.apple.android.music.common.activity.TopNavigationActivity) r14
            r14.Y0()
        Lde:
            com.apple.android.music.common.activity.BaseActivity r4 = r13.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r9 = 0
            r10 = 0
            java.lang.String r7 = "autoPlay"
            r8 = 0
            r11 = 0
            r12 = 0
            com.apple.android.music.metrics.b.u(r4, r5, r6, r7, r8, r9, r10, r11, r12)
        Lee:
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0.a
    public final boolean r() {
            r0 = this;
            boolean r0 = r0.f46411f0
            return r0
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0.a
    public final boolean v() {
            r0 = this;
            boolean r0 = r0.f46410e0
            return r0
    }

    public final void z0() {
            r3 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = r3.f46399T
            int r0 = r3.f54409n0
            r1 = 4
            r2 = 3
            if (r0 != r2) goto Lc
            r3.M(r1)
            return
        Lc:
            if (r0 != r1) goto L11
            r3.M(r2)
        L11:
            return
    }
}
