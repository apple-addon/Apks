package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3902e extends com.apple.android.music.player.fragment.AbstractC3918m implements p161ha.e {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f46745k0 = 0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f46746Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public byte[] f46747a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public android.animation.AnimatorSet f46748b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public android.util.Size f46749c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public android.graphics.Matrix f46750d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.AbstractC3902e.d f46751e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.AbstractC3902e.C0552e f46752f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f46753g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f46754h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f46755i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public android.view.accessibility.AccessibilityManager f46756j0;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f46757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3902e f46759c;

        public a(com.apple.android.music.player.fragment.AbstractC3902e r1, int r2) {
                r0 = this;
                r0.f46759c = r1
                r0.f46758b = r2
                r0.<init>()
                r1 = 0
                r0.f46757a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                r1 = 1
                r0.f46757a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                boolean r2 = r1.f46757a
                com.apple.android.music.player.fragment.e r0 = r1.f46759c
                int r1 = r1.f46758b
                r0.Y1(r1, r2)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3902e f46760a;

        public b(com.apple.android.music.player.fragment.AbstractC3902e r1) {
                r0 = this;
                r0.<init>()
                r0.f46760a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                com.apple.android.music.player.fragment.e r2 = r2.f46760a
                android.view.View r0 = r2.S1()
                float r0 = r0.getAlpha()
                r1 = 1065353216(0x3f800000, float:1.0)
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L17
                r0 = 0
                int[] r0 = new int[r0]
                r1 = 4
                r2.N1(r1, r0)
            L17:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f46761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f46762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f46763c;
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f46764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3902e f46765b;

        public d(com.apple.android.music.player.fragment.AbstractC3902e r1) {
                r0 = this;
                r0.<init>()
                r0.f46765b = r1
                return
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F r11, z3.F.b r12) {
                r10 = this;
                r0 = 4
                r1 = 5
                int[] r2 = new int[]{r0, r1}
                z3.q r12 = r12.f86462a
                boolean r2 = r12.a(r2)
                com.apple.android.music.player.fragment.e r3 = r10.f46765b
                r4 = 0
                if (r2 == 0) goto La1
                int r2 = r11.getPlaybackState()
                boolean r5 = r11.getPlayWhenReady()
                r10.f46764a = r5
                int r10 = com.apple.android.music.player.f1.b(r2, r5)
                com.apple.android.music.player.Y0 r5 = r3.f46817b
                r5.f46307d = r10
                r6 = 326(0x146, float:4.57E-43)
                r5.notifyPropertyChanged(r6)
                r3.K1()
                com.apple.android.music.player.Y0 r5 = r3.f46817b
                com.apple.android.music.player.f1.j(r11, r5)
                com.apple.android.music.player.e1 r5 = r3.f46816a
                com.apple.android.music.player.Y0 r6 = r3.f46817b
                r5.f46401V = r6
                r5 = 1
                if (r10 == 0) goto L3b
                if (r10 != r5) goto L45
            L3b:
                android.os.Handler r6 = r3.f46813V
                r7 = 2131363708(0x7f0a077c, float:1.8347232E38)
                r8 = 100
                r6.sendEmptyMessageDelayed(r7, r8)
            L45:
                r3.X1(r2)
                if (r10 != r5) goto L51
                r3.O1()
                r3.a2()
                goto L54
            L51:
                r3.O1()
            L54:
                z3.W r10 = r11.O()
                int r2 = r10.f86692a
                int r5 = r10.f86693b
                float r10 = r10.f86694c
                r3.M1(r10, r2, r5)
                J4.x r10 = r3.getMediaBrowser()
                if (r10 == 0) goto La1
                android.os.Bundle r10 = r10.g()
                com.apple.android.music.player.Y0 r2 = r3.f46817b
                java.lang.String r5 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
                boolean r5 = r10.getBoolean(r5, r4)
                r2.k(r5)
                com.apple.android.music.player.Y0 r2 = r3.f46817b
                java.lang.String r5 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_SET_RADIO_LIKE_STATE"
                r10.getBoolean(r5, r4)
                r5 = 270(0x10e, float:3.78E-43)
                r2.notifyPropertyChanged(r5)
                com.apple.android.music.player.Y0 r2 = r3.f46817b
                java.lang.String r5 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_CAN_SET_CONTINUOUS_PLAYBACK"
                boolean r5 = r10.getBoolean(r5, r4)
                r2.f46296Q = r5
                r5 = 35
                r2.notifyPropertyChanged(r5)
                com.apple.android.music.player.Y0 r2 = r3.f46817b
                java.lang.String r5 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON"
                r6 = 2
                int r10 = r10.getInt(r5, r6)
                r2.f46294L = r10
                r10 = 327(0x147, float:4.58E-43)
                r2.notifyPropertyChanged(r10)
            La1:
                android.util.SparseBooleanArray r10 = r12.f86832a
                r2 = 9
                boolean r10 = r10.get(r2)
                if (r10 == 0) goto Lb7
                boolean r10 = r11.getShuffleModeEnabled()
                com.apple.android.music.player.Y0 r5 = r3.f46817b
                boolean r6 = r5.f46314x
                if (r10 == r6) goto Lb7
                r5.f46314x = r10
            Lb7:
                android.util.SparseBooleanArray r10 = r12.f86832a
                r5 = 8
                boolean r10 = r10.get(r5)
                if (r10 == 0) goto Lcd
                int r10 = r11.getRepeatMode()
                com.apple.android.music.player.Y0 r6 = r3.f46817b
                int r7 = r6.f46293H
                if (r10 == r7) goto Lcd
                r6.f46293H = r10
            Lcd:
                android.util.SparseBooleanArray r10 = r12.f86832a
                boolean r10 = r10.get(r4)
                if (r10 == 0) goto Ldc
                z3.M r10 = r11.getCurrentTimeline()
                r3.c2(r10)
            Ldc:
                int[] r10 = new int[]{r0, r1, r2, r5, r4}
                boolean r10 = r12.a(r10)
                if (r10 == 0) goto Leb
                com.apple.android.music.player.Y0 r10 = r3.f46817b
                com.apple.android.music.player.f1.j(r11, r10)
            Leb:
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r8) {
                r7 = this;
                r0 = 1
                com.apple.android.music.player.fragment.e r1 = r7.f46765b
                J4.x r2 = r1.getMediaBrowser()
                android.os.Bundle r3 = r8.f87167J
                if (r3 == 0) goto L10
                java.lang.String r4 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
                r3.getString(r4)
            L10:
                com.apple.android.music.model.BaseContentItem r3 = r1.f46818c
                com.apple.android.music.model.PlaybackItem r4 = com.apple.android.music.player.P.b(r8)
                boolean r3 = com.apple.android.music.player.f1.h(r4, r3)
                com.apple.android.music.player.Y0 r4 = r1.f46817b
                int r4 = r4.f46293H
                r5 = 0
                if (r4 == 0) goto L27
                boolean r4 = r7.f46764a
                if (r4 == 0) goto L27
                r4 = r0
                goto L28
            L27:
                r4 = r5
            L28:
                r7.f46764a = r5
                byte[] r7 = r1.f46747a0
                byte[] r6 = r8.f87179k
                boolean r7 = java.util.Arrays.equals(r7, r6)
                r0 = r0 ^ r7
                if (r7 != 0) goto L37
                r1.f46747a0 = r6
            L37:
                if (r3 != 0) goto L3d
                if (r7 == 0) goto L3d
                if (r4 == 0) goto L51
            L3d:
                int r7 = com.apple.android.music.player.fragment.AbstractC3902e.f46745k0
                com.apple.android.music.player.fragment.e$c r7 = new com.apple.android.music.player.fragment.e$c
                r7.<init>()
                r7.f46761a = r3
                r7.f46762b = r0
                r7.f46763c = r4
                com.apple.android.music.model.BaseContentItem r0 = com.apple.android.music.player.P.a(r8)
                r1.b2(r8, r0, r7)
            L51:
                if (r2 == 0) goto L67
                com.apple.android.music.player.Y0 r7 = r1.f46817b
                android.os.Bundle r8 = r2.g()
                java.lang.String r0 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
                boolean r8 = r8.getBoolean(r0, r5)
                r7.k(r8)
                com.apple.android.music.player.Y0 r7 = r1.f46817b
                com.apple.android.music.player.f1.j(r2, r7)
            L67:
                return
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W r3) {
                r2 = this;
                int r0 = r3.f86692a
                int r1 = r3.f86693b
                float r3 = r3.f86694c
                com.apple.android.music.player.fragment.e r2 = r2.f46765b
                r2.M1(r3, r0, r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0552e implements J4.C1483x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3902e f46766a;

        public C0552e(com.apple.android.music.player.fragment.AbstractC3902e r1) {
                r0 = this;
                r0.<init>()
                r0.f46766a = r1
                return
        }

        @Override // J4.B.a
        public final Zf.q<J4.v4> i(J4.B r1, J4.r4 r2, android.os.Bundle r3) {
                r0 = this;
                java.lang.String r1 = "com.apple.android.music.playback.event.EVENT_AUDIO_VARIANT_CHANGED"
                java.lang.String r2 = r2.f8990b
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L16
                com.apple.android.music.playback.player.PlaybackFormat r1 = com.apple.android.music.playback.PlaybackExtras.readPlaybackFormat(r3)
                com.apple.android.music.player.fragment.e r0 = r0.f46766a
                r0.V1(r1)
                r0.J1(r3)
            L16:
                r0 = 0
                Zf.o r0 = F9.i.e(r0)
                return r0
        }
    }

    public AbstractC3902e() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.player.fragment.e$d r0 = new com.apple.android.music.player.fragment.e$d
            r0.<init>(r1)
            r1.f46751e0 = r0
            com.apple.android.music.player.fragment.e$e r0 = new com.apple.android.music.player.fragment.e$e
            r0.<init>(r1)
            r1.f46752f0 = r0
            r0 = 0
            r1.f46753g0 = r0
            r1.f46754h0 = r0
            r1.f46755i0 = r0
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public void D1() {
            r7 = this;
            J4.x r0 = r7.getMediaBrowser()
            if (r0 == 0) goto L36
            com.apple.android.music.player.fragment.e$d r1 = r7.f46751e0
            r0.m(r1)
            r0.Y(r1)
            com.apple.android.music.player.fragment.e$e r2 = r7.f46752f0
            com.apple.android.music.player.C3890e.H(r2)
            com.apple.android.music.player.C3890e.F(r2)
            z3.y r2 = r0.i0()
            r1.onMediaMetadataChanged(r2)
            r2 = 5
            r3 = 0
            r4 = 4
            r5 = 8
            r6 = 9
            int[] r2 = new int[]{r4, r2, r3, r5, r6}
            z3.F$b r2 = com.apple.android.music.player.f1.c(r2)
            r1.onEvents(r0, r2)
            android.os.Bundle r0 = r0.g()
            r7.J1(r0)
        L36:
            return
    }

    public final void N1(int r7, int... r8) {
            r6 = this;
            r0 = 0
            android.view.View r1 = r6.S1()
            android.view.accessibility.AccessibilityManager r2 = r6.f46756j0
            boolean r2 = r2.isTouchExplorationEnabled()
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L18
            float r2 = r1.getAlpha()
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L18
            return
        L18:
            android.util.Property r2 = android.view.View.ALPHA
            if (r7 != 0) goto L1d
            goto L1e
        L1d:
            r3 = 0
        L1e:
            r4 = 1
            float[] r4 = new float[r4]
            r4[r0] = r3
            android.animation.ObjectAnimator r2 = android.animation.ObjectAnimator.ofFloat(r1, r2, r4)
            android.animation.AnimatorSet r3 = new android.animation.AnimatorSet
            r3.<init>()
            android.animation.AnimatorSet$Builder r4 = r3.play(r2)
            android.animation.Animator r5 = r6.Q1(r7)
            if (r5 == 0) goto L39
            r4.with(r5)
        L39:
            if (r7 != 0) goto L47
            r1.setVisibility(r7)
            android.view.animation.AccelerateInterpolator r1 = new android.view.animation.AccelerateInterpolator
            r1.<init>()
            r2.setInterpolator(r1)
            goto L4f
        L47:
            android.view.animation.DecelerateInterpolator r1 = new android.view.animation.DecelerateInterpolator
            r1.<init>()
            r2.setInterpolator(r1)
        L4f:
            r6.Z1(r7)
            int r1 = r8.length
            if (r1 != 0) goto L58
            r0 = 500(0x1f4, double:2.47E-321)
            goto L5b
        L58:
            r8 = r8[r0]
            long r0 = (long) r8
        L5b:
            r3.setDuration(r0)
            com.apple.android.music.player.fragment.e$a r8 = new com.apple.android.music.player.fragment.e$a
            r8.<init>(r6, r7)
            r3.addListener(r8)
            android.animation.AnimatorSet r7 = r6.f46748b0
            if (r7 == 0) goto L6d
            r7.cancel()
        L6d:
            r6.f46748b0 = r3
            r3.start()
            return
    }

    public final void O1() {
            r2 = this;
            android.os.Handler r0 = r2.f46813V
            r1 = 2131363707(0x7f0a077b, float:1.834723E38)
            boolean r0 = r0.hasMessages(r1)
            if (r0 == 0) goto L10
            android.os.Handler r2 = r2.f46813V
            r2.removeMessages(r1)
        L10:
            return
    }

    public abstract com.apple.android.music.player.E0 P1();

    public abstract android.animation.Animator Q1(int r1);

    public abstract android.view.View R1();

    public abstract android.view.View S1();

    public abstract android.view.View T1();

    public abstract Dh.e<com.apple.android.music.model.CollectionItemView> U1();

    public abstract void V1(com.apple.android.music.playback.player.PlaybackFormat r1);

    public abstract boolean W1();

    public abstract void X1(int r1);

    public void Y1(int r3, boolean r4) {
            r2 = this;
            r0 = 4
            r1 = 0
            if (r3 != r0) goto Le
            if (r4 != 0) goto Le
            android.view.View r4 = r2.S1()
            r4.setVisibility(r3)
            goto L25
        Le:
            if (r3 != 0) goto L25
            android.view.View r3 = r2.R1()
            if (r3 == 0) goto L1e
            r4 = 2131364094(0x7f0a08fe, float:1.8348015E38)
            android.view.View r3 = r3.findViewById(r4)
            goto L1f
        L1e:
            r3 = r1
        L1f:
            if (r3 == 0) goto L25
            r4 = 1
            r3.setEnabled(r4)
        L25:
            r2.f46748b0 = r1
            return
    }

    public void Z1(int r2) {
            r1 = this;
            r0 = 4
            if (r2 != r0) goto L18
            android.view.View r1 = r1.R1()
            if (r1 == 0) goto L11
            r2 = 2131364094(0x7f0a08fe, float:1.8348015E38)
            android.view.View r1 = r1.findViewById(r2)
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 == 0) goto L18
            r2 = 0
            r1.setEnabled(r2)
        L18:
            return
    }

    public void a2() {
            r3 = this;
            J4.x r0 = r3.getMediaBrowser()
            android.view.View r1 = r3.S1()
            int r1 = r1.getVisibility()
            if (r1 != 0) goto L26
            if (r0 == 0) goto L26
            boolean r0 = r0.isPlaying()
            if (r0 == 0) goto L26
            android.os.Handler r0 = r3.f46813V
            r1 = 2131363707(0x7f0a077b, float:1.834723E38)
            android.os.Message r0 = r0.obtainMessage(r1)
            android.os.Handler r3 = r3.f46813V
            r1 = 3000(0xbb8, double:1.482E-320)
            r3.sendMessageDelayed(r0, r1)
        L26:
            return
    }

    public void b2(p509z3.y r6, com.apple.android.music.model.BaseContentItem r7, com.apple.android.music.player.fragment.AbstractC3902e.c r8) {
            r5 = this;
            boolean r7 = r8.f46761a
            if (r7 == 0) goto L82
            android.os.Bundle r7 = r6.f87167J
            if (r7 == 0) goto L12
            java.lang.String r0 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"
            boolean r7 = r7.getBoolean(r0)
            com.apple.android.music.player.Y0 r0 = r5.f46817b
            r0.f46295M = r7
        L12:
            J4.x r7 = r5.getMediaBrowser()
            if (r7 == 0) goto L45
            long r0 = r7.getDuration()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L45
            com.apple.android.music.player.Y0 r0 = r5.f46817b
            long r1 = r7.getDuration()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r3
            int r7 = (int) r1
            r0.f46306c = r7
            r7 = 122(0x7a, float:1.71E-43)
            r0.notifyPropertyChanged(r7)
            r7 = 448(0x1c0, float:6.28E-43)
            r0.notifyPropertyChanged(r7)
            r7 = 123(0x7b, float:1.72E-43)
            r0.notifyPropertyChanged(r7)
            r7 = 449(0x1c1, float:6.29E-43)
            r0.notifyPropertyChanged(r7)
        L45:
            com.apple.android.music.model.BaseContentItem r7 = com.apple.android.music.player.P.a(r6)
            r5.f46746Z = r7
            Dh.e r7 = r5.U1()
            if (r7 == 0) goto L5c
            com.apple.android.music.model.BaseContentItem r0 = r5.f46818c
            com.apple.android.music.model.PlaybackItem r7 = com.apple.android.music.player.f1.d(r6, r0, r7)
            com.apple.android.music.model.BaseContentItem r7 = (com.apple.android.music.model.BaseContentItem) r7
            r5.f46818c = r7
            goto L64
        L5c:
            com.apple.android.music.model.PlaybackItem r7 = com.apple.android.music.player.P.b(r6)
            com.apple.android.music.model.BaseContentItem r7 = (com.apple.android.music.model.BaseContentItem) r7
            r5.f46818c = r7
        L64:
            com.apple.android.music.player.e1 r7 = r5.f46816a
            if (r7 == 0) goto L78
            com.apple.android.music.model.BaseContentItem r0 = r5.f46746Z
            android.os.Bundle r1 = r6.f87167J
            if (r1 == 0) goto L76
            java.lang.String r2 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r1 = r1.getInt(r2)
            r7.f46406a0 = r1
        L76:
            r7.f41702j = r0
        L78:
            r7 = 3
            boolean r7 = r5.h1(r7)
            if (r7 == 0) goto L82
            r5.C1()
        L82:
            byte[] r6 = r6.f87179k
            boolean r7 = r8.f46762b
            if (r7 != 0) goto L8c
            if (r6 != 0) goto L8b
            goto L8c
        L8b:
            return
        L8c:
            com.apple.android.music.player.E0 r6 = r5.P1()
            com.apple.android.music.player.PlayerTransitionImageView r7 = r5.m1()
            com.apple.android.music.model.BaseContentItem r8 = r5.f46818c
            r5.F1(r6, r7, r8)
            return
    }

    public abstract void c2(p509z3.M r1);

    public abstract androidx.recyclerview.widget.RecyclerView getRecyclerView();

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.util.Size i1(float r7) {
            r6 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 < 0) goto La
            r1 = 1071877689(0x3fe38e39, float:1.7777778)
            goto Lb
        La:
            r1 = r7
        Lb:
            android.util.Size r2 = r6.f46749c0
            int r2 = r2.getHeight()
            android.util.Size r3 = new android.util.Size
            float r4 = (float) r2
            float r4 = r4 * r1
            int r4 = java.lang.Math.round(r4)
            r3.<init>(r4, r2)
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            int r4 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r5 = 1073741824(0x40000000, float:2.0)
            if (r4 <= 0) goto L38
            float r7 = r7 / r1
            int r1 = r3.getWidth()
            float r1 = (float) r1
            float r1 = r1 / r5
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r4 = r4 / r5
            r2.setScale(r7, r0, r1, r4)
            goto L50
        L38:
            int r4 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r4 >= 0) goto L4d
            float r1 = r1 / r7
            int r7 = r3.getWidth()
            float r7 = (float) r7
            float r7 = r7 / r5
            int r4 = r3.getHeight()
            float r4 = (float) r4
            float r4 = r4 / r5
            r2.setScale(r0, r1, r7, r4)
            goto L50
        L4d:
            r2.setScale(r0, r0)
        L50:
            android.graphics.Matrix r7 = r6.f46750d0
            r7.set(r2)
            android.view.TextureView r6 = r6.u1()
            r6.setTransform(r2)
            return r3
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            android.content.res.Resources r2 = r1.getResources()
            r0 = 2131166494(0x7f07051e, float:1.7947235E38)
            int r2 = r2.getDimensionPixelSize(r0)
            android.util.Size r0 = new android.util.Size
            r0.<init>(r2, r2)
            r1.f46749c0 = r0
            android.graphics.Matrix r2 = new android.graphics.Matrix
            r2.<init>()
            r1.f46750d0 = r2
            r2.reset()
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r0 = "accessibility"
            java.lang.Object r2 = r2.getSystemService(r0)
            android.view.accessibility.AccessibilityManager r2 = (android.view.accessibility.AccessibilityManager) r2
            r1.f46756j0 = r2
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public void onHiddenChanged(boolean r2) {
            r1 = this;
            super.onHiddenChanged(r2)
            r1.O1()
            r2 = 0
            int[] r0 = new int[r2]
            r1.N1(r2, r0)
            r1.a2()
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r2 = this;
            super.onStop()
            J4.x r0 = r2.getMediaBrowser()
            if (r0 == 0) goto Le
            com.apple.android.music.player.fragment.e$d r1 = r2.f46751e0
            r0.m(r1)
        Le:
            com.apple.android.music.player.fragment.e$e r2 = r2.f46752f0
            com.apple.android.music.player.C3890e.H(r2)
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r2, android.os.Bundle r3) {
            r1 = this;
            super.onViewCreated(r2, r3)
            androidx.recyclerview.widget.RecyclerView r3 = r1.getRecyclerView()
            com.apple.android.music.player.fragment.a r0 = new com.apple.android.music.player.fragment.a
            r0.<init>(r1)
            r3.j(r0)
            android.view.View r3 = r1.T1()
            if (r3 == 0) goto L2d
            android.view.View r3 = r1.T1()
            com.apple.android.music.player.fragment.b r0 = new com.apple.android.music.player.fragment.b
            r0.<init>(r1)
            r3.setOnClickListener(r0)
            android.view.View r3 = r1.T1()
            com.apple.android.music.player.fragment.c r0 = new com.apple.android.music.player.fragment.c
            r0.<init>(r1)
            r3.setOnTouchListener(r0)
        L2d:
            com.apple.android.music.player.fragment.d r3 = new com.apple.android.music.player.fragment.d
            r0 = 0
            r3.<init>(r1, r0)
            r2.post(r3)
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.util.Size p1() {
            r0 = this;
            android.util.Size r0 = r0.f46749c0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public android.util.SparseArray<java.lang.Runnable> r1(android.os.Message r2) {
            r1 = this;
            android.util.SparseArray r2 = new android.util.SparseArray
            r2.<init>()
            com.apple.android.music.player.fragment.e$b r0 = new com.apple.android.music.player.fragment.e$b
            r0.<init>(r1)
            r1 = 2131363707(0x7f0a077b, float:1.834723E38)
            r2.put(r1, r0)
            return r2
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final android.graphics.Matrix v1() {
            r0 = this;
            android.graphics.Matrix r0 = r0.f46750d0
            return r0
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public void y1(int r1) {
            r0 = this;
            super.y1(r1)
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L13
            boolean r1 = r0.f46754h0
            if (r1 != 0) goto L13
            boolean r1 = r0.W1()
            r0.f46754h0 = r1
        L13:
            return
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public void z1(int r2) {
            r1 = this;
            super.z1(r2)
            androidx.fragment.app.o r0 = r1.getParentFragment()
            if (r0 == 0) goto L1f
            androidx.fragment.app.o r0 = r1.getParentFragment()
            int r0 = r0.hashCode()
            if (r0 != r2) goto L1f
            r1.O1()
            r2 = 0
            int[] r0 = new int[r2]
            r1.N1(r2, r0)
            r1.a2()
        L1f:
            return
    }
}
