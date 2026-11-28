package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3918m extends com.apple.android.music.common.fragment.C3464a implements ia.a.c {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final java.util.LinkedList f46806Y = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p338q8.AbstractC6122t2 f46807H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f46808L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f46809M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public android.util.Size f46810Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public android.animation.AnimatorSet f46811T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f46812U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public android.os.Handler f46813V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.player.fragment.AbstractC3918m.j f46814W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public com.apple.android.music.player.fragment.AbstractC3918m.a f46815X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.player.e1 f46816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.player.Y0 f46817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f46818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N4.m f46819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.player.fragment.C3920n f46820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f46821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.databinding.k f46822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.player.fragment.AbstractC3918m.e f46823h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.player.fragment.AbstractC3918m.f f46824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.player.fragment.AbstractC3918m.g f46825k;
    public com.apple.android.music.player.fragment.AbstractC3918m.h l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.player.fragment.AbstractC3918m.i f46826x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Hh.f f46827y;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Z9.a.InterfaceC0318a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46828a;

        /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0553a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m.a f46829a;

            public RunnableC0553a(com.apple.android.music.player.fragment.AbstractC3918m.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f46829a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r0 = this;
                    com.apple.android.music.player.fragment.m$a r0 = r0.f46829a
                    com.apple.android.music.player.fragment.m r0 = r0.f46828a
                    r0.B1()
                    return
            }
        }

        public a(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.<init>()
                r0.f46828a = r1
                return
        }

        @Override // Z9.a.InterfaceC0318a
        public final void a() {
                r2 = this;
                com.apple.android.music.player.fragment.m r0 = r2.f46828a
                androidx.fragment.app.t r1 = r0.getActivity()
                if (r1 == 0) goto L14
                androidx.fragment.app.t r0 = r0.getActivity()
                com.apple.android.music.player.fragment.m$a$a r1 = new com.apple.android.music.player.fragment.m$a$a
                r1.<init>(r2)
                r0.runOnUiThread(r1)
            L14:
                return
        }

        @Override // Z9.a.InterfaceC0318a
        public final void b(p458wc.a[] r1, p458wc.a[] r2) {
                r0 = this;
                com.apple.android.music.player.fragment.m r0 = r0.f46828a
                r0.L1(r2)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.animation.ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.PlayerTransitionImageView f46830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.util.Size f46832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f46833d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ android.view.TextureView f46834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f46835f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f46836g;

        public b(com.apple.android.music.player.PlayerTransitionImageView r1, int r2, android.util.Size r3, int r4, android.view.TextureView r5, int r6, int r7) {
                r0 = this;
                r0.<init>()
                r0.f46830a = r1
                r0.f46831b = r2
                r0.f46832c = r3
                r0.f46833d = r4
                r0.f46834e = r5
                r0.f46835f = r6
                r0.f46836g = r7
                return
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(android.animation.ValueAnimator r7) {
                r6 = this;
                float r7 = r7.getAnimatedFraction()
                com.apple.android.music.player.PlayerTransitionImageView r0 = r6.f46830a
                android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                int r2 = r6.f46831b
                float r3 = (float) r2
                android.util.Size r4 = r6.f46832c
                int r5 = r4.getWidth()
                int r5 = r5 - r2
                float r2 = (float) r5
                float r2 = r2 * r7
                float r2 = r2 + r3
                int r2 = java.lang.Math.round(r2)
                r1.width = r2
                int r2 = r6.f46833d
                float r3 = (float) r2
                int r5 = r4.getHeight()
                int r5 = r5 - r2
                float r2 = (float) r5
                float r2 = r2 * r7
                float r2 = r2 + r3
                int r2 = java.lang.Math.round(r2)
                r1.height = r2
                r0.setLayoutParams(r1)
                android.view.TextureView r0 = r6.f46834e
                android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                int r2 = r6.f46835f
                float r3 = (float) r2
                int r5 = r4.getWidth()
                int r5 = r5 - r2
                float r2 = (float) r5
                float r2 = r2 * r7
                float r2 = r2 + r3
                int r2 = java.lang.Math.round(r2)
                r1.width = r2
                int r6 = r6.f46836g
                float r2 = (float) r6
                int r3 = r4.getHeight()
                int r3 = r3 - r6
                float r6 = (float) r3
                float r7 = r7 * r6
                float r7 = r7 + r2
                int r6 = java.lang.Math.round(r7)
                r1.height = r6
                r0.setLayoutParams(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends android.animation.AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f46837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.PlayerTransitionImageView f46839c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46840d;

        public c(com.apple.android.music.player.fragment.AbstractC3918m r1, boolean r2, com.apple.android.music.player.PlayerTransitionImageView r3) {
                r0 = this;
                r0.f46840d = r1
                r0.f46838b = r2
                r0.f46839c = r3
                r0.<init>()
                r1 = 0
                r0.f46837a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(android.animation.Animator r1) {
                r0 = this;
                r1 = 1
                r0.f46837a = r1
                return
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(android.animation.Animator r2) {
                r1 = this;
                boolean r2 = r1.f46838b
                if (r2 == 0) goto Le
                boolean r2 = r1.f46837a
                if (r2 != 0) goto Le
                com.apple.android.music.player.PlayerTransitionImageView r2 = r1.f46839c
                r0 = 4
                r2.setVisibility(r0)
            Le:
                com.apple.android.music.player.fragment.m r1 = r1.f46840d
                r2 = 0
                r1.f46811T = r2
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends androidx.databinding.h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46841a;

        public d(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.f46841a = r1
                r0.<init>()
                return
        }

        @Override // androidx.databinding.h.a
        public final void a(int r2, androidx.databinding.h r3) {
                r1 = this;
                com.apple.android.music.player.fragment.m r2 = r1.f46841a
                androidx.databinding.k r0 = r2.f46822g
                int r0 = r0.f30588a
                if (r0 != 0) goto Le
                r3.removeOnPropertyChangedCallback(r1)
                r2.startPostponedEnterTransition()
            Le:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46842a;

        public e(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.<init>()
                r0.f46842a = r1
                return
        }

        public void onEventMainThread(com.apple.android.music.events.PlayerFragmentExpandedEvent r1) {
                r0 = this;
                int r1 = r1.f43084a
                com.apple.android.music.player.fragment.m r0 = r0.f46842a
                r0.z1(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46843a;

        public f(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.<init>()
                r0.f46843a = r1
                return
        }

        public void onEventMainThread(com.apple.android.music.events.PlayerFragmentCollapsedEvent r1) {
                r0 = this;
                int r1 = r1.f43083a
                com.apple.android.music.player.fragment.m r0 = r0.f46843a
                r0.y1(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46844a;

        public g(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.<init>()
                r0.f46844a = r1
                return
        }

        public void onEventMainThread(com.apple.android.music.events.PlayerFragmentSlideEvent r1) {
                r0 = this;
                float r1 = r1.f43085a
                com.apple.android.music.player.fragment.m r0 = r0.f46844a
                r0.onBottomSheetSlide(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46845a;

        public h(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.<init>()
                r0.f46845a = r1
                return
        }

        public void onEventMainThread(com.apple.android.music.events.ConnectedToNetworkEvent r1) {
                r0 = this;
                com.apple.android.music.player.fragment.m r0 = r0.f46845a
                r1 = 1
                r0.A1(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46846a;

        public i(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.<init>()
                r0.f46846a = r1
                return
        }

        public void onEventMainThread(com.apple.android.music.events.NoNetworkEvent r1) {
                r0 = this;
                com.apple.android.music.player.fragment.m r0 = r0.f46846a
                r1 = 0
                r0.A1(r1)
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j implements com.apple.android.music.common.views.CustomTextView.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46847a;

        public j(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.<init>()
                r0.f46847a = r1
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$k */
    /* JADX INFO: compiled from: MusicApp */
    public class k implements android.os.Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46848a;

        public k(com.apple.android.music.player.fragment.AbstractC3918m r1) {
                r0 = this;
                r0.<init>()
                r0.f46848a = r1
                return
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message r5) {
                r4 = this;
                com.apple.android.music.player.fragment.m r4 = r4.f46848a
                android.util.SparseArray r0 = r4.r1(r5)
                r1 = 1
                if (r0 == 0) goto L17
                int r2 = r5.what
                java.lang.Object r0 = r0.get(r2)
                java.lang.Runnable r0 = (java.lang.Runnable) r0
                if (r0 == 0) goto L17
                r0.run()
                return r1
            L17:
                int r5 = r5.what
                r0 = 2131362287(0x7f0a01ef, float:1.834435E38)
                if (r5 == r0) goto L56
                r0 = 2131363708(0x7f0a077c, float:1.8347232E38)
                if (r5 == r0) goto L2d
                r0 = 2131364423(0x7f0a0a47, float:1.8348683E38)
                if (r5 == r0) goto L29
                goto L54
            L29:
                r4.G1()
                return r1
            L2d:
                J4.x r5 = r4.getMediaBrowser()
                if (r5 == 0) goto L54
                boolean r5 = r5.isPlaying()
                if (r5 == 0) goto L54
                androidx.lifecycle.u r5 = r4.getLifecycle()
                androidx.lifecycle.u$b r5 = r5.b()
                androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.STARTED
                boolean r5 = r5.a(r2)
                if (r5 == 0) goto L54
                r4.K1()
                android.os.Handler r4 = r4.f46813V
                r2 = 1000(0x3e8, double:4.94E-321)
                r4.sendEmptyMessageDelayed(r0, r2)
                return r1
            L54:
                r4 = 0
                return r4
            L56:
                com.apple.android.music.common.views.CustomTextView r5 = r4.t1()
                com.apple.android.music.common.views.CustomTextView r0 = r4.s1()
                boolean r2 = r5.h()
                if (r2 == 0) goto L6a
                boolean r5 = r5.j()
                if (r5 == 0) goto L77
            L6a:
                boolean r5 = r0.h()
                if (r5 == 0) goto L78
                boolean r5 = r0.j()
                if (r5 == 0) goto L77
                goto L78
            L77:
                return r1
            L78:
                r4.H1()
                r4.G1()
                return r1
        }
    }

    static {
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            com.apple.android.music.player.fragment.AbstractC3918m.f46806Y = r0
            return
    }

    public AbstractC3918m() {
            r2 = this;
            r2.<init>()
            androidx.databinding.k r0 = new androidx.databinding.k
            r1 = 2
            r0.<init>(r1)
            r2.f46822g = r0
            com.apple.android.music.player.fragment.m$d r1 = new com.apple.android.music.player.fragment.m$d
            r1.<init>(r2)
            r0.addOnPropertyChangedCallback(r1)
            r0 = 1
            r2.f46812U = r0
            return
    }

    public void A1(boolean r2) {
            r1 = this;
            q8.t2 r2 = r1.f46807H
            if (r2 == 0) goto Le
            java.lang.Boolean r0 = r2.f73530s0
            r2.r0(r0)
            q8.t2 r1 = r1.f46807H
            r1.n()
        Le:
            return
    }

    public final void B1() {
            r3 = this;
            q8.t2 r0 = r3.f46807H
            r1 = 0
            r0.t0(r1)
            com.apple.android.music.player.e1 r0 = r3.f46816a
            android.content.Context r2 = r3.getContext()
            r0.getClass()
            boolean r0 = r2 instanceof p212k.d
            if (r0 == 0) goto L2c
            k.d r2 = (p212k.d) r2
            boolean r0 = r2.isFinishing()
            if (r0 != 0) goto L2c
            androidx.fragment.app.H r0 = r2.M()
            java.lang.String r2 = "SharePlaySessionManagerFragment"
            androidx.fragment.app.o r0 = r0.E(r2)
            Wa.d r0 = (Wa.d) r0
            if (r0 == 0) goto L2c
            com.apple.android.music.utils.ExtensionsKt.w(r0)
        L2c:
            r0 = 0
            r3.f46809M = r0
            com.apple.android.music.player.fragment.m$a r0 = r3.f46815X
            if (r0 == 0) goto L44
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            Z9.a r0 = r0.b()
            if (r0 == 0) goto L44
            com.apple.android.music.player.fragment.m$a r2 = r3.f46815X
            r0.f(r2)
            r3.f46815X = r1
        L44:
            boolean r0 = com.apple.android.music.player.mediarouter.cast.ChromecastHelper.isChromecastEnabled()
            r3.I1(r0)
            return
    }

    public final void C1() {
            r3 = this;
            r3.H1()
            android.os.Handler r3 = r3.f46813V
            r0 = 2131364423(0x7f0a0a47, float:1.8348683E38)
            r1 = 3000(0xbb8, double:1.482E-320)
            r3.sendEmptyMessageDelayed(r0, r1)
            return
    }

    public abstract void D1();

    public final void E1(boolean r17, android.util.Size r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            r5 = r18
            r10 = 2
            r11 = 1
            r12 = 0
            boolean r2 = r0.f46808L
            if (r2 != r1) goto L19
            android.util.Size r2 = r0.f46810Q
            if (r5 == r2) goto L117
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L19
            goto L117
        L19:
            r0.f46808L = r1
            r0.f46810Q = r5
            android.view.TextureView r7 = r0.u1()
            com.apple.android.music.player.PlayerTransitionImageView r3 = r0.m1()
            if (r7 == 0) goto L117
            if (r3 != 0) goto L2b
            goto L117
        L2b:
            int r4 = r3.getWidth()
            int r6 = r3.getHeight()
            int r8 = r7.getWidth()
            int r9 = r7.getHeight()
            int r2 = r5.getWidth()
            if (r4 != r2) goto L56
            int r2 = r5.getHeight()
            if (r6 != r2) goto L56
            int r2 = r5.getWidth()
            if (r8 != r2) goto L56
            int r2 = r5.getHeight()
            if (r9 == r2) goto L54
            goto L56
        L54:
            r2 = r12
            goto L57
        L56:
            r2 = r11
        L57:
            boolean r13 = r0.f46812U
            r15 = 0
            if (r13 != 0) goto Ld9
            if (r2 == 0) goto Ld9
            android.util.Property r2 = android.view.View.ALPHA
            if (r1 == 0) goto L64
            r13 = r15
            goto L66
        L64:
            r13 = 1065353216(0x3f800000, float:1.0)
        L66:
            float[] r14 = new float[r11]
            r14[r12] = r13
            android.animation.ObjectAnimator r13 = android.animation.ObjectAnimator.ofFloat(r3, r2, r14)
            if (r1 == 0) goto L73
            r14 = 1065353216(0x3f800000, float:1.0)
            goto L74
        L73:
            r14 = r15
        L74:
            float[] r15 = new float[r11]
            r15[r12] = r14
            android.animation.ObjectAnimator r14 = android.animation.ObjectAnimator.ofFloat(r7, r2, r15)
            float[] r2 = new float[r10]
            r2 = {x0118: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r15 = android.animation.ValueAnimator.ofFloat(r2)
            com.apple.android.music.player.fragment.m$b r2 = new com.apple.android.music.player.fragment.m$b
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r15.addUpdateListener(r2)
            if (r1 != 0) goto La3
            r3.setVisibility(r12)
            android.view.animation.AccelerateInterpolator r2 = new android.view.animation.AccelerateInterpolator
            r2.<init>()
            r13.setInterpolator(r2)
            android.view.animation.DecelerateInterpolator r2 = new android.view.animation.DecelerateInterpolator
            r2.<init>()
            r14.setInterpolator(r2)
            goto Lb3
        La3:
            android.view.animation.DecelerateInterpolator r2 = new android.view.animation.DecelerateInterpolator
            r2.<init>()
            r13.setInterpolator(r2)
            android.view.animation.AccelerateInterpolator r2 = new android.view.animation.AccelerateInterpolator
            r2.<init>()
            r14.setInterpolator(r2)
        Lb3:
            android.animation.AnimatorSet r2 = new android.animation.AnimatorSet
            r2.<init>()
            r4 = 3
            android.animation.Animator[] r4 = new android.animation.Animator[r4]
            r4[r12] = r13
            r4[r11] = r14
            r4[r10] = r15
            r2.playTogether(r4)
            com.apple.android.music.player.fragment.m$c r4 = new com.apple.android.music.player.fragment.m$c
            r4.<init>(r0, r1, r3)
            r2.addListener(r4)
            android.animation.AnimatorSet r1 = r0.f46811T
            if (r1 == 0) goto Ld3
            r1.cancel()
        Ld3:
            r0.f46811T = r2
            r2.start()
            return
        Ld9:
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            int r2 = r18.getWidth()
            r0.width = r2
            int r2 = r18.getHeight()
            r0.height = r2
            r3.setLayoutParams(r0)
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            int r2 = r18.getWidth()
            r0.width = r2
            int r2 = r18.getHeight()
            r0.height = r2
            r7.setLayoutParams(r0)
            if (r1 == 0) goto L102
            r12 = 4
        L102:
            r3.setVisibility(r12)
            if (r1 == 0) goto L109
            r0 = r15
            goto L10b
        L109:
            r0 = 1065353216(0x3f800000, float:1.0)
        L10b:
            r3.setAlpha(r0)
            if (r1 == 0) goto L113
            r14 = 1065353216(0x3f800000, float:1.0)
            goto L114
        L113:
            r14 = r15
        L114:
            r7.setAlpha(r14)
        L117:
            return
    }

    public final void F1(p338q8.InterfaceC6171w0 r9, com.apple.android.music.player.PlayerTransitionImageView r10, com.apple.android.music.model.PlaybackItem r11) {
            r8 = this;
            androidx.fragment.app.t r0 = r8.getActivity()
            if (r0 == 0) goto L6e
            boolean r0 = r0.isDestroyed()
            if (r0 == 0) goto Ld
            goto L6e
        Ld:
            r10.k()
            java.lang.String r1 = r11.getImageUrl()
            long r2 = r11.getCollectionPersistentId()
            if (r1 == 0) goto L2a
            java.lang.String r0 = "content://"
            boolean r0 = r1.startsWith(r0)
            if (r0 == 0) goto L2a
            i7.f r0 = p179i7.f.INSTANCE
            java.io.InputStream r0 = r0.g(r2)
            if (r0 == 0) goto L2e
        L2a:
            r2 = r9
            r3 = r10
            r4 = r11
            goto L69
        L2e:
            boolean r0 = p179i7.a.i(r2)
            if (r0 != 0) goto L2a
            Hh.f r0 = r8.f46827y
            if (r0 == 0) goto L3b
            Eh.b.a(r0)
        L3b:
            r0 = 0
            r10.setImageDrawable(r0)
            long r2 = r11.getPersistentId()
            int r0 = r11.getContentType()
            zh.m r0 = r8.l1(r0, r2)
            zh.l r2 = p502yh.a.a()
            Mh.m r0 = r0.i(r2)
            com.apple.android.music.player.fragment.f r7 = new com.apple.android.music.player.fragment.f
            r7.<init>(r8, r9, r10, r11)
            r3 = r1
            com.apple.android.music.player.fragment.g r1 = new com.apple.android.music.player.fragment.g
            r2 = r8
            r4 = r9
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            Hh.f r8 = r0.j(r7, r1)
            r2.f46827y = r8
            return
        L69:
            r5 = 1
            r6 = 0
            com.apple.android.music.player.g1.i(r1, r2, r3, r4, r5, r6)
        L6e:
            return
    }

    public final void G1() {
            r3 = this;
            com.apple.android.music.common.views.CustomTextView r0 = r3.t1()
            com.apple.android.music.common.views.CustomTextView r1 = r3.s1()
            r2 = 1
            r0.setBlockAccessibilityAnnounceForMarquee(r2)
            r1.setBlockAccessibilityAnnounceForMarquee(r2)
            r0.setSelected(r2)
            r1.setSelected(r2)
            r2 = 0
            r0.setBlockAccessibilityAnnounceForMarquee(r2)
            r1.setBlockAccessibilityAnnounceForMarquee(r2)
            com.apple.android.music.player.fragment.m$j r2 = r3.f46814W
            r0.setMarqueeListener(r2)
            com.apple.android.music.player.fragment.m$j r3 = r3.f46814W
            r1.setMarqueeListener(r3)
            return
    }

    public final void H1() {
            r4 = this;
            com.apple.android.music.common.views.CustomTextView r0 = r4.t1()
            com.apple.android.music.common.views.CustomTextView r1 = r4.s1()
            r2 = 0
            r0.setMarqueeListener(r2)
            r1.setMarqueeListener(r2)
            android.os.Handler r2 = r4.f46813V
            r3 = 2131364423(0x7f0a0a47, float:1.8348683E38)
            r2.removeMessages(r3)
            android.os.Handler r4 = r4.f46813V
            r2 = 2131362287(0x7f0a01ef, float:1.834435E38)
            r4.removeMessages(r2)
            r4 = 0
            r0.setSelected(r4)
            r1.setSelected(r4)
            return
    }

    public final void I1(boolean r3) {
            r2 = this;
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r0 = r2.n1()
            if (r0 == 0) goto L16
            boolean r0 = r2.f46809M
            r1 = 4
            if (r0 == 0) goto Lc
            goto Lf
        Lc:
            if (r3 == 0) goto Lf
            r1 = 0
        Lf:
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r2 = r2.n1()
            r2.setVisibility(r1)
        L16:
            return
    }

    public final void J1(android.os.Bundle r8) {
            r7 = this;
            com.apple.android.music.playback.player.PlaybackFormat r0 = com.apple.android.music.playback.PlaybackExtras.readPlaybackFormat(r8)
            r1 = -1
            if (r0 == 0) goto Lc
            int r2 = r0.getBitDepth()
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r0 == 0) goto L14
            int r3 = r0.getSampleRate()
            goto L15
        L14:
            r3 = r1
        L15:
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.getCodecMimeType()
            goto L1d
        L1c:
            r0 = 0
        L1d:
            java.lang.String r4 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT"
            int r8 = r8.getInt(r4, r1)
            com.apple.android.music.model.AudioCapability r1 = com.apple.android.music.model.AudioCapability.Undefined
            int r4 = r1.getValue()
            J4.x r5 = r7.getMediaBrowser()
            if (r5 == 0) goto L47
            z3.y r6 = r5.i0()
            android.os.Bundle r6 = r6.f87167J
            if (r6 == 0) goto L47
            z3.y r4 = r5.i0()
            android.os.Bundle r4 = r4.f87167J
            java.lang.String r5 = "com.apple.android.music.playback.metadata.METADATA_KEY_AUDIO_FLAVOR"
            int r1 = r1.getValue()
            int r4 = r4.getInt(r5, r1)
        L47:
            com.apple.android.music.player.Y0 r1 = r7.f46817b
            r1.f46297T = r2
            r2 = 30
            r1.notifyPropertyChanged(r2)
            com.apple.android.music.player.Y0 r1 = r7.f46817b
            r1.f46298U = r3
            r2 = 31
            r1.notifyPropertyChanged(r2)
            com.apple.android.music.player.Y0 r1 = r7.f46817b
            r1.f46299V = r0
            r0 = 81
            r1.notifyPropertyChanged(r0)
            com.apple.android.music.player.Y0 r0 = r7.f46817b
            r0.f46300W = r8
            r8 = 33
            r0.notifyPropertyChanged(r8)
            com.apple.android.music.player.Y0 r8 = r7.f46817b
            r8.f46301X = r4
            r0 = 32
            r8.notifyPropertyChanged(r0)
            com.apple.android.music.player.Y0 r7 = r7.f46817b
            r7.notifyChange()
            return
    }

    public final void K1() {
            r4 = this;
            J4.x r0 = r4.getMediaBrowser()
            if (r0 == 0) goto L3d
            android.os.Bundle r1 = r0.g()
            java.lang.String r2 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
            r3 = 0
            boolean r1 = r1.getBoolean(r2, r3)
            if (r1 != 0) goto L3d
            com.apple.android.music.player.e1 r4 = r4.f46816a
            if (r4 == 0) goto L3d
            long r0 = r0.getCurrentPosition()
            boolean r2 = r4.f46403X
            if (r2 == 0) goto L20
            goto L3d
        L20:
            r4.f46407b0 = r0
            com.apple.android.music.player.Y0 r4 = r4.f46401V
            int r0 = (int) r0
            int r0 = r0 / 1000
            r4.f46305b = r0
            r0 = 122(0x7a, float:1.71E-43)
            r4.notifyPropertyChanged(r0)
            r0 = 448(0x1c0, float:6.28E-43)
            r4.notifyPropertyChanged(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r4.notifyPropertyChanged(r0)
            r0 = 449(0x1c1, float:6.29E-43)
            r4.notifyPropertyChanged(r0)
        L3d:
            return
    }

    public final void L1(p458wc.a[] r3) {
            r2 = this;
            int r0 = r3.length
            int r0 = r3.length
            if (r0 <= 0) goto L23
            int r0 = r3.length
            java.lang.String r0 = java.lang.String.valueOf(r0)
            q8.t2 r1 = r2.f46807H
            r1.t0(r0)
            q8.t2 r0 = r2.f46807H
            int r3 = r3.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r1 = 2132019103(0x7f14079f, float:1.9676531E38)
            java.lang.String r2 = r2.getString(r1, r3)
            r0.u0(r2)
        L23:
            return
    }

    public final void M1(float r2, int r3, int r4) {
            r1 = this;
            android.view.TextureView r0 = r1.u1()
            if (r0 != 0) goto L7
            goto L2d
        L7:
            if (r3 == 0) goto L19
            if (r4 != 0) goto Lc
            goto L19
        Lc:
            float r3 = (float) r3
            float r3 = r3 * r2
            float r2 = (float) r4
            float r3 = r3 / r2
            android.util.Size r2 = r1.i1(r3)
            r3 = 1
            r1.E1(r3, r2)
            return
        L19:
            android.util.Size r2 = r1.p1()
            int r3 = r2.getWidth()
            if (r3 <= 0) goto L2d
            int r3 = r2.getHeight()
            if (r3 <= 0) goto L2d
            r3 = 0
            r1.E1(r3, r2)
        L2d:
            return
    }

    public abstract void f1();

    public final void g1() {
            r2 = this;
            androidx.databinding.k r2 = r2.f46822g
            int r0 = r2.f30588a
            int r1 = r0 + (-1)
            if (r1 == r0) goto Ld
            r2.f30588a = r1
            r2.notifyChange()
        Ld:
            return
    }

    public final boolean h1(int r2) {
            r1 = this;
            androidx.fragment.app.o r1 = r1.getParentFragment()
            if (r1 == 0) goto L18
            boolean r0 = r1 instanceof com.apple.android.music.player.fragment.PlayerMainFragment
            if (r0 == 0) goto L18
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = (com.apple.android.music.player.fragment.PlayerMainFragment) r1
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r1.f46649c
            if (r1 == 0) goto L13
            int r1 = r1.f54409n0
            goto L14
        L13:
            r1 = -1
        L14:
            if (r1 != r2) goto L18
            r1 = 1
            return r1
        L18:
            r1 = 0
            return r1
    }

    public abstract android.util.Size i1(float r1);

    public final void j1() {
            r6 = this;
            androidx.fragment.app.t r0 = r6.getActivity()
            java.lang.String r1 = "owner"
            kotlin.jvm.internal.l.g(r0, r1)
            androidx.lifecycle.f0 r1 = r0.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r0.getDefaultViewModelProviderFactory()
            s3.a r0 = r0.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.String r3 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r0, r3)
            u3.d r3 = new u3.d
            r3.<init>(r1, r2, r0)
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r0 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto Le8
            java.lang.String r2 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r1 = r2.concat(r1)
            androidx.lifecycle.b0 r0 = r3.a(r1, r0)
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
            boolean r1 = r0.getSharePlayConnected()
            if (r1 == 0) goto Le4
            com.apple.android.music.player.X r1 = com.apple.android.music.player.X.a()
            Z9.a r1 = r1.b()
            wc.a[] r2 = r1.d()
            int r3 = r2.length
            r1.toString()
            int r3 = r2.length
            if (r3 <= 0) goto Le0
            boolean r3 = r6.f46809M
            if (r3 != 0) goto Ldc
            com.apple.android.music.player.fragment.m$a r3 = r6.f46815X
            if (r3 != 0) goto L67
            com.apple.android.music.player.fragment.m$a r3 = new com.apple.android.music.player.fragment.m$a
            r3.<init>(r6)
            r6.f46815X = r3
            r1.a(r3)
        L67:
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = r0.getRouteTypeString(r1)
            r1 = 1
            r6.f46809M = r1
            int r1 = r2.length
            java.lang.String r1 = java.lang.String.valueOf(r1)
            q8.t2 r3 = r6.f46807H
            r3.t0(r1)
            q8.t2 r1 = r6.f46807H
            int r3 = r2.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 2132019103(0x7f14079f, float:1.9676531E38)
            java.lang.String r3 = r6.getString(r4, r3)
            r1.u0(r3)
            int r1 = r2.length
            r3 = 0
        L93:
            if (r3 >= r1) goto Lc8
            r4 = r2[r3]
            boolean r5 = r4.f82302e
            if (r5 == 0) goto Lc5
            boolean r1 = r0.isEmpty()
            java.lang.String r2 = r4.f82301d
            if (r1 != 0) goto Lb4
            q8.t2 r1 = r6.f46807H
            r3 = 2132019653(0x7f1409c5, float:1.9677647E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r0}
            java.lang.String r0 = r6.getString(r3, r0)
            r1.v0(r0)
            goto Lc8
        Lb4:
            q8.t2 r0 = r6.f46807H
            r1 = 2132019649(0x7f1409c1, float:1.9677639E38)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r1 = r6.getString(r1, r2)
            r0.v0(r1)
            goto Lc8
        Lc5:
            int r3 = r3 + 1
            goto L93
        Lc8:
            q8.t2 r0 = r6.f46807H
            android.widget.LinearLayout r0 = r0.f73520i0
            com.apple.android.music.player.fragment.l r1 = new com.apple.android.music.player.fragment.l
            r1.<init>(r6)
            r0.setOnClickListener(r1)
            boolean r0 = com.apple.android.music.player.mediarouter.cast.ChromecastHelper.isChromecastEnabled()
            r6.I1(r0)
            return
        Ldc:
            r6.L1(r2)
            return
        Le0:
            r6.B1()
            return
        Le4:
            r6.B1()
            return
        Le8:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r6.<init>(r0)
            throw r6
    }

    public final void k1() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            if (r0 == 0) goto L15
            android.content.res.Resources r0 = r2.getResources()
            r1 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r0 = r0.getBoolean(r1)
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            androidx.fragment.app.o r1 = r2.getParentFragment()
            if (r0 == 0) goto L4a
            boolean r2 = r2.x1()
            if (r2 == 0) goto L4a
            boolean r2 = r1 instanceof com.apple.android.music.player.fragment.PlayerMainFragment
            if (r2 == 0) goto L4a
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = (com.apple.android.music.player.fragment.PlayerMainFragment) r1
            q8.Z4 r2 = r1.f46651d
            android.view.View r2 = r2.f71694e0
            float r0 = r2.getAlpha()
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L4a
            android.view.ViewPropertyAnimator r2 = r2.animate()
            android.view.ViewPropertyAnimator r2 = r2.alpha(r1)
            android.view.animation.AccelerateInterpolator r0 = new android.view.animation.AccelerateInterpolator
            r0.<init>()
            android.view.ViewPropertyAnimator r2 = r2.setInterpolator(r0)
            r2.start()
        L4a:
            return
    }

    public final p522zh.m l1(int r8, long r9) {
            r7 = this;
            java.util.concurrent.atomic.AtomicReference r5 = new java.util.concurrent.atomic.AtomicReference
            r0 = 0
            r5.<init>(r0)
            java.lang.String r1 = java.lang.String.valueOf(r9)
            M6.d r1 = F9.o.i(r8, r1)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto L2d
            Xh.c r1 = com.apple.android.medialibrary.library.a.f37767F
            java.lang.String r2 = "observable is null"
            java.util.Objects.requireNonNull(r1, r2)
            Kh.t r6 = new Kh.t
            r6.<init>(r1, r0)
            com.apple.android.music.player.fragment.h r0 = new com.apple.android.music.player.fragment.h
            r1 = r7
            r4 = r8
            r2 = r9
            r0.<init>(r1, r2, r4, r5)
            Mh.i r7 = r6.f(r0)
            return r7
        L2d:
            r2 = r9
            com.apple.android.medialibrary.library.MediaLibrary r7 = com.apple.android.medialibrary.library.a.d0()
            java.util.List r8 = java.util.Collections.singletonList(r1)
            com.apple.android.medialibrary.library.a r7 = (com.apple.android.medialibrary.library.a) r7
            zh.m r7 = r7.q(r8)
            com.apple.android.music.player.fragment.i r8 = new com.apple.android.music.player.fragment.i
            r8.<init>(r1, r5, r2)
            Mh.l r7 = r7.h(r8)
            return r7
    }

    public abstract com.apple.android.music.player.PlayerTransitionImageView m1();

    public abstract com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton n1();

    public abstract android.view.View[] o1();

    public void onBottomSheetSlide(float r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            com.apple.android.music.player.Y0 r3 = new com.apple.android.music.player.Y0
            r3.<init>()
            r2.f46817b = r3
            com.apple.android.music.player.e1 r3 = new com.apple.android.music.player.e1
            android.content.Context r0 = r2.getContext()
            com.apple.android.music.player.Y0 r1 = r2.f46817b
            r3.<init>(r0, r1)
            r2.f46816a = r3
            com.apple.android.music.player.fragment.m$e r3 = new com.apple.android.music.player.fragment.m$e
            r3.<init>(r2)
            r2.f46823h = r3
            com.apple.android.music.player.fragment.m$f r3 = new com.apple.android.music.player.fragment.m$f
            r3.<init>(r2)
            r2.f46824j = r3
            com.apple.android.music.player.fragment.m$g r3 = new com.apple.android.music.player.fragment.m$g
            r3.<init>(r2)
            r2.f46825k = r3
            com.apple.android.music.player.fragment.m$h r3 = new com.apple.android.music.player.fragment.m$h
            r3.<init>(r2)
            r2.l = r3
            com.apple.android.music.player.fragment.m$i r3 = new com.apple.android.music.player.fragment.m$i
            r3.<init>(r2)
            r2.f46826x = r3
            com.apple.android.music.player.fragment.m$j r3 = new com.apple.android.music.player.fragment.m$j
            r3.<init>(r2)
            r2.f46814W = r3
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            com.apple.android.music.player.fragment.m$k r1 = new com.apple.android.music.player.fragment.m$k
            r1.<init>(r2)
            r3.<init>(r0, r1)
            r2.f46813V = r3
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r3 = this;
            super.onDestroyView()
            Hh.f r0 = r3.f46827y
            r1 = 0
            if (r0 == 0) goto Ld
            Eh.b.a(r0)
            r3.f46827y = r1
        Ld:
            com.apple.android.music.player.fragment.m$e r0 = r3.f46823h
            if (r0 == 0) goto L1a
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$e r2 = r3.f46823h
            r0.l(r2)
        L1a:
            com.apple.android.music.player.fragment.m$f r0 = r3.f46824j
            if (r0 == 0) goto L27
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$f r2 = r3.f46824j
            r0.l(r2)
        L27:
            com.apple.android.music.player.fragment.m$g r0 = r3.f46825k
            if (r0 == 0) goto L34
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$g r2 = r3.f46825k
            r0.l(r2)
        L34:
            com.apple.android.music.player.fragment.m$h r0 = r3.l
            if (r0 == 0) goto L41
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$h r2 = r3.l
            r0.l(r2)
        L41:
            com.apple.android.music.player.fragment.m$i r0 = r3.f46826x
            if (r0 == 0) goto L4e
            lh.b r0 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$i r2 = r3.f46826x
            r0.l(r2)
        L4e:
            N4.m r0 = r3.f46819d
            if (r0 == 0) goto L5b
            com.apple.android.music.player.fragment.n r2 = r3.f46820e
            if (r2 == 0) goto L5b
            r0.j(r2)
            r3.f46819d = r1
        L5b:
            android.os.Handler r0 = r3.f46813V
            r0.removeCallbacksAndMessages(r1)
            com.apple.android.music.player.fragment.m$a r0 = r3.f46815X
            if (r0 == 0) goto L75
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            Z9.a r0 = r0.b()
            if (r0 == 0) goto L75
            com.apple.android.music.player.fragment.m$a r2 = r3.f46815X
            r0.f(r2)
            r3.f46815X = r1
        L75:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onHiddenChanged(boolean r3) {
            r2 = this;
            super.onHiddenChanged(r3)
            if (r3 != 0) goto L57
            android.view.TextureView r3 = r2.u1()
            if (r3 == 0) goto L30
            com.apple.android.music.player.e1 r3 = r2.f46816a
            android.view.TextureView r0 = r2.u1()
            android.graphics.SurfaceTexture r0 = r0.getSurfaceTexture()
            r3.getClass()
            if (r0 == 0) goto L30
            android.view.Surface r1 = new android.view.Surface
            r1.<init>(r0)
            J4.x r3 = r3.getMediaBrowser()
            if (r3 == 0) goto L30
            com.apple.android.music.player.X r3 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r3.f46290b
            if (r3 == 0) goto L30
            r3.setVideoOutputSurface(r1)
        L30:
            r2.k1()
            r2.C1()
            r2.j1()
            J4.x r3 = r2.getMediaBrowser()
            if (r3 == 0) goto L46
            android.os.Bundle r3 = r3.g()
            r2.J1(r3)
        L46:
            boolean r3 = r2.isResumed()
            if (r3 == 0) goto L56
            r3 = 3
            boolean r3 = r2.h1(r3)
            if (r3 == 0) goto L56
            r2.f1()
        L56:
            return
        L57:
            android.view.View[] r2 = r2.o1()
            com.apple.android.music.player.f1.e(r2)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onPause() {
            r2 = this;
            super.onPause()
            boolean r0 = r2.f46821f
            if (r0 == 0) goto L2c
            r0 = 0
            r2.f46821f = r0
            r0 = 3
            boolean r0 = r2.h1(r0)
            if (r0 != 0) goto L18
            r0 = 1
            boolean r0 = r2.h1(r0)
            if (r0 == 0) goto L2c
        L18:
            com.apple.android.music.player.e1 r0 = r2.f46816a
            J4.x r0 = r0.getMediaBrowser()
            if (r0 == 0) goto L2c
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46290b
            if (r0 == 0) goto L2c
            r1 = 0
            r0.setVideoOutputSurface(r1)
        L2c:
            android.view.View[] r2 = r2.o1()
            com.apple.android.music.player.f1.e(r2)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onResume() {
            r4 = this;
            super.onResume()
        L3:
            java.util.LinkedList r0 = com.apple.android.music.player.fragment.AbstractC3918m.f46806Y
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L15
            java.lang.Object r0 = r0.remove()
            android.graphics.SurfaceTexture r0 = (android.graphics.SurfaceTexture) r0
            r0.release()
            goto L3
        L15:
            boolean r0 = r4.f46821f
            r1 = 3
            if (r0 != 0) goto L62
            r0 = 1
            r4.f46821f = r0
            android.view.TextureView r2 = r4.u1()
            android.graphics.SurfaceTexture r2 = r2.getSurfaceTexture()
            if (r2 == 0) goto L5f
            boolean r3 = r4.h1(r1)
            if (r3 != 0) goto L33
            boolean r0 = r4.h1(r0)
            if (r0 == 0) goto L5b
        L33:
            boolean r0 = r4.isHidden()
            if (r0 != 0) goto L5b
            com.apple.android.music.player.e1 r0 = r4.f46816a
            r0.getClass()
            android.view.Surface r3 = new android.view.Surface
            r3.<init>(r2)
            J4.x r0 = r0.getMediaBrowser()
            if (r0 == 0) goto L54
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46290b
            if (r0 == 0) goto L54
            r0.setVideoOutputSurface(r3)
        L54:
            boolean r0 = r4.f46808L
            if (r0 != 0) goto L5b
            r4.D1()
        L5b:
            r4.g1()
            goto L62
        L5f:
            r0 = 0
            r4.f46821f = r0
        L62:
            boolean r0 = r4.h1(r1)
            if (r0 == 0) goto L71
            boolean r0 = r4.isHidden()
            if (r0 != 0) goto L71
            r4.f1()
        L71:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r5, android.os.Bundle r6) {
            r4 = this;
            super.onViewCreated(r5, r6)
            r4.k1()
            r6 = 2131364035(0x7f0a08c3, float:1.8347896E38)
            android.view.View r6 = r5.findViewById(r6)
            r0 = 2131362109(0x7f0a013d, float:1.834399E38)
            android.view.View r0 = r5.findViewById(r0)
            r1 = 2131364325(0x7f0a09e5, float:1.8348484E38)
            android.view.View r1 = r5.findViewById(r1)
            android.view.View[] r0 = new android.view.View[]{r0, r1}
            android.view.View r1 = r4.getView()
            r2 = 2131364033(0x7f0a08c1, float:1.8347892E38)
            android.view.View r1 = r1.findViewById(r2)
            if (r1 == 0) goto L35
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.c(r1)
            q8.t2 r1 = (p338q8.AbstractC6122t2) r1
            r4.f46807H = r1
            goto L3f
        L35:
            if (r6 == 0) goto L3f
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.c(r6)
            q8.t2 r1 = (p338q8.AbstractC6122t2) r1
            r4.f46807H = r1
        L3f:
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r1 = r1.getBoolean(r2)
            android.content.res.Resources r5 = r5.getResources()
            r2 = 2131165299(0x7f070073, float:1.7944811E38)
            float r5 = r5.getDimension(r2)
            if (r1 == 0) goto L5e
            int r1 = r6.getPaddingEnd()
            float r1 = (float) r1
            float r1 = r1 - r5
            goto L65
        L5e:
            int r1 = r6.getPaddingEnd()
            int r1 = -r1
            float r1 = (float) r1
            float r1 = r1 + r5
        L65:
            int r6 = r6.getPaddingTop()
            float r6 = (float) r6
            float r6 = r6 - r5
            r5 = 0
            r2 = r5
        L6d:
            r3 = 2
            if (r2 >= r3) goto L7b
            r3 = r0[r2]
            r3.setTranslationX(r1)
            r3.setTranslationY(r6)
            int r2 = r2 + 1
            goto L6d
        L7b:
            lh.b r6 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$e r0 = r4.f46823h
            r6.j(r5, r0, r5)
            lh.b r6 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$f r0 = r4.f46824j
            r6.j(r5, r0, r5)
            lh.b r6 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$g r0 = r4.f46825k
            r6.j(r5, r0, r5)
            lh.b r6 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$h r0 = r4.l
            r6.j(r5, r0, r5)
            lh.b r6 = p248lh.b.b()
            com.apple.android.music.player.fragment.m$i r0 = r4.f46826x
            r6.j(r5, r0, r5)
            r6 = 1
            r4.f46821f = r6
            android.view.TextureView r6 = r4.u1()
            r4.f46821f = r5
            com.apple.android.music.player.fragment.o r0 = new com.apple.android.music.player.fragment.o
            r0.<init>(r4)
            r6.setSurfaceTextureListener(r0)
            java.lang.Object r6 = r4.getSharedElementEnterTransition()
            boolean r0 = r6 instanceof p433v5.p
            if (r0 == 0) goto Lcc
            v5.p r6 = (p433v5.p) r6
            com.apple.android.music.player.fragment.j r5 = new com.apple.android.music.player.fragment.j
            r5.<init>(r4)
            r6.a(r5)
            goto Lce
        Lcc:
            r4.f46812U = r5
        Lce:
            r4.j1()
            return
    }

    public abstract android.util.Size p1();

    public abstract N8.e q1();

    public abstract android.util.SparseArray<java.lang.Runnable> r1(android.os.Message r1);

    public abstract com.apple.android.music.common.views.CustomTextView s1();

    public abstract com.apple.android.music.common.views.CustomTextView t1();

    public abstract android.view.TextureView u1();

    public abstract android.graphics.Matrix v1();

    public final void w1() {
            r6 = this;
            boolean r0 = com.apple.android.music.player.mediarouter.cast.ChromecastHelper.isChromecastEnabled()
            com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton r1 = r6.n1()
            r2 = 4
            if (r0 == 0) goto L92
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            if (r1 == 0) goto L97
            N4.m r3 = N4.m.d(r0)
            r6.f46819d = r3
            java.util.ArrayList r3 = p060ce.C3201a.f37219a
            java.lang.String r3 = "Must be called from the main thread."
            p283ne.C5538m.d(r3)
            java.lang.String r3 = "Must be called from the main thread."
            p283ne.C5538m.d(r3)
            ge.b r4 = p060ce.C3202b.f37221n
            p283ne.C5538m.d(r3)
            ce.b r3 = p060ce.C3202b.e(r0)     // Catch: java.lang.RuntimeException -> L2f
            goto L3c
        L2f:
            r3 = move-exception
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            ge.b r4 = p060ce.C3202b.f37221n
            java.lang.String r5 = "Failed to load module from Google Play services. Cast will not work properly. Might due to outdated Google Play services. Ignoring this failure silently."
            r4.c(r5, r3)
            r3 = 0
        L3c:
            if (r3 == 0) goto L47
            N4.l r3 = r3.b()
            if (r3 == 0) goto L47
            r1.setRouteSelector(r3)
        L47:
            java.lang.Object r3 = p060ce.C3201a.f37220b
            monitor-enter(r3)
            java.util.ArrayList r4 = p060ce.C3201a.f37219a     // Catch: java.lang.Throwable -> L8f
            java.lang.ref.WeakReference r5 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L8f
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L8f
            r4.add(r5)     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8f
            com.google.android.gms.internal.cast.N2 r3 = com.google.android.gms.internal.cast.N2.zzH
            com.google.android.gms.internal.cast.C4507t3.a(r3)
            N4.m r3 = r6.f46819d
            ce.b r4 = p060ce.C3202b.e(r0)
            N4.l r4 = r4.b()
            r3.getClass()
            r3 = 0
            boolean r4 = N4.m.i(r4, r3)
            if (r4 == 0) goto L74
            boolean r4 = r6.f46809M
            if (r4 == 0) goto L73
            goto L74
        L73:
            r2 = r3
        L74:
            r1.setVisibility(r2)
            com.apple.android.music.player.fragment.n r2 = new com.apple.android.music.player.fragment.n
            r2.<init>(r6, r0, r1)
            r6.f46820e = r2
            N4.m r1 = r6.f46819d
            ce.b r0 = p060ce.C3202b.e(r0)
            N4.l r0 = r0.b()
            com.apple.android.music.player.fragment.n r6 = r6.f46820e
            r2 = 2
            r1.a(r0, r6, r2)
            goto L97
        L8f:
            r6 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8f
            throw r6
        L92:
            if (r1 == 0) goto L97
            r1.setVisibility(r2)
        L97:
            return
    }

    public abstract boolean x1();

    public void y1(int r2) {
            r1 = this;
            androidx.fragment.app.o r0 = r1.getParentFragment()
            if (r0 == 0) goto L26
            androidx.fragment.app.o r0 = r1.getParentFragment()
            int r0 = r0.hashCode()
            if (r0 != r2) goto L26
            com.apple.android.music.player.e1 r2 = r1.f46816a
            java.lang.Runnable r0 = r2.f46405Z
            if (r0 == 0) goto L1c
            r0.run()
            r0 = 0
            r2.f46405Z = r0
        L1c:
            r1.H1()
            android.view.View[] r1 = r1.o1()
            com.apple.android.music.player.f1.e(r1)
        L26:
            return
    }

    public void z1(int r2) {
            r1 = this;
            androidx.fragment.app.o r0 = r1.getParentFragment()
            if (r0 == 0) goto L27
            androidx.fragment.app.o r0 = r1.getParentFragment()
            int r0 = r0.hashCode()
            if (r0 != r2) goto L27
            com.apple.android.music.player.e1 r2 = r1.f46816a
            r2.getClass()
            r1.C1()
            boolean r2 = r1.isResumed()
            if (r2 == 0) goto L27
            boolean r2 = r1.isHidden()
            if (r2 != 0) goto L27
            r1.f1()
        L27:
            return
    }
}
