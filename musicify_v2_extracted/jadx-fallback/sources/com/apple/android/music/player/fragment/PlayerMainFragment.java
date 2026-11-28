package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerMainFragment extends com.apple.android.music.common.fragment.C3464a implements ia.a.c {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final java.lang.String f46629g0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final java.lang.String f46630h0 = null;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final java.lang.String f46631i0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final java.lang.String f46632j0 = null;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final java.util.LinkedList f46633k0 = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.player.Y0 f46634H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f46635L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.model.BaseContentItem f46636M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f46637Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.PlayerMainFragment.k f46638T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.PlayerMainFragment.h f46639U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel f46640V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public com.apple.android.music.common.MainActivityViewModel f46641W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.player.fragment.PlayerMainFragment.l> f46642X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public android.os.Handler f46643Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public com.apple.android.music.player.fragment.PlayerMainFragment.d f46644Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.player.fragment.PlayerMainFragment.l f46645a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public com.apple.android.music.player.fragment.PlayerMainFragment.i f46646a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f46647b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final java.util.LinkedList f46648b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> f46649c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.PlayerMainFragment.a f46650c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p338q8.Z4 f46651d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.player.fragment.PlayerMainFragment.c f46652d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.drawable.LayerDrawable f46653e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public com.apple.android.music.player.fragment.PlayerMainFragment.b f46654e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f46655f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public com.apple.android.music.player.fragment.ViewTreeObserverOnWindowFocusChangeListenerC3913j0 f46656f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f46657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f46658h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f46659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f46660k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.player.E0 f46661x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.player.e1 f46662y;




    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46663a;

        public a(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f46663a = r1
                return
        }

        public void onEventMainThread(com.apple.android.music.events.PlayerFragmentExpandedEvent r2) {
                r1 = this;
                lh.b r2 = p248lh.b.b()
                r2.l(r1)
                com.apple.android.music.player.fragment.PlayerMainFragment r1 = r1.f46663a
                com.apple.android.music.player.fragment.PlayerMainFragment$l r2 = r1.f46645a
                com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
                if (r2 != r0) goto L11
                r2 = 1
                goto L12
            L11:
                r2 = 0
            L12:
                r0 = 0
                com.apple.android.music.player.fragment.PlayerMainFragment.h1(r1, r2, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Z9.a.InterfaceC0318a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.viewmodel.PlayerActivityViewModel f46664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46665b;

        public b(com.apple.android.music.player.fragment.PlayerMainFragment r1, com.apple.android.music.viewmodel.PlayerActivityViewModel r2) {
                r0 = this;
                r0.<init>()
                r0.f46665b = r1
                r0.f46664a = r2
                return
        }

        @Override // Z9.a.InterfaceC0318a
        public final void a() {
                r0 = this;
                return
        }

        @Override // Z9.a.InterfaceC0318a
        public final void b(p458wc.a[] r5, p458wc.a[] r6) {
                r4 = this;
                com.apple.android.music.player.fragment.PlayerMainFragment r5 = r4.f46665b
                android.content.Context r0 = r5.getContext()
                if (r0 == 0) goto L69
                int r0 = r6.length
                r1 = 0
            La:
                if (r1 >= r0) goto L18
                r2 = r6[r1]
                boolean r3 = r2.f82302e
                if (r3 == 0) goto L15
                java.lang.String r0 = r2.f82301d
                goto L1a
            L15:
                int r1 = r1 + 1
                goto La
            L18:
                java.lang.String r0 = ""
            L1a:
                com.apple.android.music.viewmodel.PlayerActivityViewModel r4 = r4.f46664a
                android.content.Context r1 = r5.getContext()
                java.lang.String r4 = r4.getRouteTypeString(r1)
                boolean r1 = r4.isEmpty()
                if (r1 != 0) goto L3b
                int r1 = r6.length
                java.lang.String r1 = java.lang.String.valueOf(r1)
                java.lang.Object[] r4 = new java.lang.Object[]{r1, r0, r4}
                r0 = 2132019651(0x7f1409c3, float:1.9677643E38)
                java.lang.String r4 = r5.getString(r0, r4)
                goto L4b
            L3b:
                int r4 = r6.length
                java.lang.String r4 = java.lang.String.valueOf(r4)
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}
                r0 = 2132019652(0x7f1409c4, float:1.9677645E38)
                java.lang.String r4 = r5.getString(r0, r4)
            L4b:
                q8.Z4 r0 = r5.f46651d
                q8.V9 r0 = r0.f71690a0
                r0.s0(r4)
                q8.Z4 r4 = r5.f46651d
                q8.V9 r4 = r4.f71690a0
                int r6 = r6.length
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                java.lang.Object[] r6 = new java.lang.Object[]{r6}
                r0 = 2132019103(0x7f14079f, float:1.9676531E38)
                java.lang.String r5 = r5.getString(r0, r6)
                r4.t0(r5)
            L69:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Dh.e<com.apple.android.music.model.CollectionItemView> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46666a;

        public c(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f46666a = r1
                return
        }

        @Override // Dh.e
        public final void accept(com.apple.android.music.model.CollectionItemView r5) throws java.lang.Throwable {
                r4 = this;
                com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
                if (r5 == 0) goto L48
                com.apple.android.music.player.fragment.PlayerMainFragment r4 = r4.f46666a
                com.apple.android.music.model.BaseContentItem r0 = r4.f46636M
                if (r0 == 0) goto L48
                long r0 = r0.getPersistentId()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L22
                com.apple.android.music.model.BaseContentItem r0 = r4.f46636M
                long r0 = r0.getPersistentId()
                long r2 = r5.getPersistentId()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L3a
            L22:
                com.apple.android.music.model.BaseContentItem r0 = r4.f46636M
                java.lang.String r0 = r0.getId()
                if (r0 == 0) goto L48
                com.apple.android.music.model.BaseContentItem r0 = r4.f46636M
                java.lang.String r0 = r0.getId()
                java.lang.String r1 = r5.getId()
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L48
            L3a:
                com.apple.android.music.model.BaseContentItem r0 = r4.f46636M
                com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
                r0.overwriteLibraryDataFrom(r5)
                com.apple.android.music.model.BaseContentItem r4 = r4.f46636M
                r5 = -1082130432(0xffffffffbf800000, float:-1.0)
                r4.setProgress(r5)
            L48:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46667a;

        public d(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f46667a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                com.apple.android.music.player.fragment.PlayerMainFragment r0 = r5.f46667a
                com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r0.f46645a
                com.apple.android.music.player.fragment.PlayerMainFragment$l r2 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
                if (r1 != r2) goto L66
                q8.Z4 r1 = r0.f46651d
                android.widget.ViewSwitcher r1 = r1.f71693d0
                int r1 = r1.getVisibility()
                if (r1 != 0) goto L66
                boolean r1 = r0.isResumed()
                if (r1 == 0) goto L66
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r0.f46649c
                int r1 = r1.f54409n0
                r2 = 3
                if (r1 == r2) goto L22
                r2 = 1
                if (r1 != r2) goto L66
            L22:
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r1 = r0.f46640V
                boolean r1 = r1.isThermalThrottled()
                if (r1 != 0) goto L66
                boolean r1 = p202ja.C5143u0.e()
                if (r1 != 0) goto L66
                q8.Z4 r1 = r0.f46651d
                android.widget.ViewSwitcher r1 = r1.f71693d0
                android.view.View r1 = r1.getCurrentView()
                androidx.databinding.DataBinderMapperImpl r2 = androidx.databinding.g.f30584a
                androidx.databinding.ViewDataBinding r1 = androidx.databinding.ViewDataBinding.o(r1)
                q8.Xf r1 = (p338q8.Xf) r1
                com.apple.android.music.player.PlayerTransitionImageView r2 = r1.f71591a0
                int r2 = r2.getVisibility()
                if (r2 == 0) goto L66
                android.view.TextureView r2 = r1.f71592b0
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                boolean r3 = r3 instanceof Y7.d
                if (r3 == 0) goto L66
                android.view.TextureView$SurfaceTextureListener r3 = r2.getSurfaceTextureListener()
                Y7.d r3 = (Y7.d) r3
                boolean r3 = r3.c()
                if (r3 == 0) goto L66
                r3 = 0
                android.view.View r4 = r1.f71588X
                android.view.View r1 = r1.f71589Y
                com.apple.android.music.player.g1.a(r2, r4, r1, r3)
            L66:
                android.os.Handler r0 = r0.f46643Y
                r1 = 42
                r0.postDelayed(r5, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends com.apple.android.music.player.fragment.PlayerMainFragment.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f46668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f46669c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46670d;

        public e(com.apple.android.music.player.fragment.PlayerMainFragment r2) {
                r1 = this;
                r1.f46670d = r2
                r1.<init>()
                r0 = 0
                r1.f46685a = r0
                q8.Z4 r0 = r2.f46651d
                com.apple.android.music.player.LyricsBackgroundLayerView r0 = r0.f71687X
                float r0 = r0.f46055a
                r1.f46668b = r0
                android.content.res.Resources r2 = r2.getResources()
                r0 = 2131165399(0x7f0700d7, float:1.7945014E38)
                float r2 = r2.getDimension(r0)
                r1.f46669c = r2
                return
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(android.view.View r12, android.graphics.Outline r13) {
                r11 = this;
                java.lang.String r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
                com.apple.android.music.player.fragment.PlayerMainFragment r0 = r11.f46670d
                boolean r0 = r0.isTablet()
                float r1 = r11.f46669c
                float r2 = r11.f46668b
                if (r0 == 0) goto L70
                int r0 = android.os.Build.VERSION.SDK_INT
                r3 = 33
                if (r0 < r3) goto L70
                android.graphics.Path r0 = new android.graphics.Path
                r0.<init>()
                float r3 = r1 - r2
                float r11 = r11.f46685a
                float r3 = r3 * r11
                float r3 = r3 + r2
                float r4 = I6.P.a(r1, r2, r11, r2)
                float r5 = I6.P.a(r1, r2, r11, r2)
                float r2 = I6.P.a(r1, r2, r11, r2)
                r6 = 0
                float r7 = I6.P.a(r1, r6, r11, r6)
                float r8 = I6.P.a(r1, r6, r11, r6)
                float r9 = I6.P.a(r1, r6, r11, r6)
                float r11 = I6.P.a(r1, r6, r11, r6)
                r1 = 8
                float[] r1 = new float[r1]
                r10 = 0
                r1[r10] = r3
                r3 = 1
                r1[r3] = r4
                r3 = 2
                r1[r3] = r5
                r3 = 3
                r1[r3] = r2
                r2 = 4
                r1[r2] = r7
                r2 = 5
                r1[r2] = r8
                r2 = 6
                r1[r2] = r9
                r2 = 7
                r1[r2] = r11
                android.graphics.RectF r11 = new android.graphics.RectF
                int r2 = r12.getWidth()
                float r2 = (float) r2
                int r12 = r12.getHeight()
                float r12 = (float) r12
                r11.<init>(r6, r6, r2, r12)
                android.graphics.Path$Direction r12 = android.graphics.Path.Direction.CW
                r0.addRoundRect(r11, r1, r12)
                r13.setPath(r0)
                return
            L70:
                int r5 = r12.getWidth()
                int r6 = r12.getHeight()
                float r1 = r1 - r2
                float r11 = r11.f46685a
                float r1 = r1 * r11
                float r7 = r1 + r2
                r3 = 0
                r4 = 0
                r2 = r13
                r2.setRoundRect(r3, r4, r5, r6, r7)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends android.graphics.drawable.ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.graphics.BitmapShader f46671a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f46672b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float[] f46673c;

        public f(com.apple.android.music.player.fragment.PlayerMainFragment r5) {
                r4 = this;
                r4.<init>()
                android.content.Context r0 = r5.getContext()
                r1 = 2131100616(0x7f0603c8, float:1.7813618E38)
                int r0 = r0.getColor(r1)
                int[] r0 = new int[]{r0}
                android.graphics.BitmapShader r1 = new android.graphics.BitmapShader
                android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
                r3 = 1
                android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r3, r3, r2)
                android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.CLAMP
                r1.<init>(r0, r2, r2)
                r4.f46671a = r1
                android.content.Context r5 = r5.getContext()
                r0 = 2131100759(0x7f060457, float:1.7813909E38)
                int r5 = r5.getColor(r0)
                r0 = 0
                r1 = -1
                int[] r5 = new int[]{r5, r0, r1}
                r4.f46672b = r5
                r5 = 3
                float[] r5 = new float[r5]
                r5 = {x003e: FILL_ARRAY_DATA , data: [0, 1045220557, 1065353216} // fill-array
                r4.f46673c = r5
                return
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final android.graphics.Shader resize(int r9, int r10) {
                r8 = this;
                android.graphics.LinearGradient r0 = new android.graphics.LinearGradient
                float r4 = (float) r10
                float[] r6 = r8.f46673c
                android.graphics.Shader$TileMode r7 = android.graphics.Shader.TileMode.CLAMP
                r1 = 0
                r2 = 0
                r3 = 0
                int[] r5 = r8.f46672b
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                android.graphics.ComposeShader r9 = new android.graphics.ComposeShader
                android.graphics.BitmapShader r8 = r8.f46671a
                android.graphics.PorterDuff$Mode r10 = android.graphics.PorterDuff.Mode.SRC_IN
                r9.<init>(r0, r8, r10)
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.C3464a f46674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46675b;

        public g(com.apple.android.music.player.fragment.PlayerMainFragment r1, com.apple.android.music.common.fragment.C3464a r2) {
                r0 = this;
                r0.<init>()
                r0.f46675b = r1
                r0.f46674a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r2 = this;
                com.apple.android.music.common.fragment.a r0 = r2.f46674a
                boolean r1 = r0 instanceof com.apple.android.music.player.fragment.AbstractC3918m
                if (r1 == 0) goto L13
                com.apple.android.music.player.fragment.m r0 = (com.apple.android.music.player.fragment.AbstractC3918m) r0
                r0.D1()
                com.apple.android.music.player.fragment.PlayerMainFragment r2 = r2.f46675b
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r2 = r2.f46649c
                com.apple.android.music.player.e1 r0 = r0.f46816a
                r0.f46399T = r2
            L13:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements J4.C1483x.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46676a;

        public h(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f46676a = r1
                return
        }

        @Override // J4.B.a
        public final void u(J4.B r2, android.os.Bundle r3) {
                r1 = this;
                java.lang.String r2 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
                java.lang.String r2 = "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"
                boolean r0 = r3.containsKey(r2)
                if (r0 == 0) goto L1d
                boolean r2 = r3.getBoolean(r2)
                java.lang.String r0 = "com.apple.android.music.EXTRA_REMOTE_PARTY_ROUTE_TYPE"
                java.lang.String r3 = r3.getString(r0)
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                com.apple.android.music.player.fragment.PlayerMainFragment r1 = r1.f46676a
                r1.v1(r3, r2)
            L1d:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i extends com.google.android.material.bottomsheet.BottomSheetBehavior.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.view.View f46677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f46678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f46679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f46680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f46681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f46682f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final M9.e f46683g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46684h;

        public i(com.apple.android.music.player.fragment.PlayerMainFragment r6) {
                r5 = this;
                r5.f46684h = r6
                r5.<init>()
                r0 = 0
                r5.f46677a = r0
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r5.f46678b = r0
                r5.f46679c = r0
                r5.f46680d = r0
                r0 = -822083584(0xffffffffcf000000, float:-2.1474836E9)
                r5.f46682f = r0
                androidx.fragment.app.t r0 = r6.getActivity()
                boolean r0 = r0 instanceof com.apple.android.music.common.activity.PlayerActivity
                r1 = 1065353216(0x3f800000, float:1.0)
                if (r0 == 0) goto L63
                androidx.fragment.app.t r6 = r6.getActivity()
                com.apple.android.music.common.activity.PlayerActivity r6 = (com.apple.android.music.common.activity.PlayerActivity) r6
                r6.getClass()
                r0 = 2131362151(0x7f0a0167, float:1.8344074E38)
                android.view.View r0 = r6.findViewById(r0)
                r2 = 2131362150(0x7f0a0166, float:1.8344072E38)
                if (r0 != 0) goto L37
                android.view.View r0 = r6.findViewById(r2)
            L37:
                android.view.View r2 = r6.findViewById(r2)
                if (r2 == 0) goto L4d
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r0)
                com.apple.android.music.common.behavior.StaticCollapsedBottomSheetBehavior r2 = (com.apple.android.music.common.behavior.StaticCollapsedBottomSheetBehavior) r2
                com.apple.android.music.common.activity.PlayerActivity$FlatBottomNavigationHolder r3 = new com.apple.android.music.common.activity.PlayerActivity$FlatBottomNavigationHolder
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r4 = r6.f41243Z0
                com.apple.android.music.player.PlayerBottomSheetBehavior r4 = (com.apple.android.music.player.PlayerBottomSheetBehavior) r4
                r3.<init>(r6, r0, r2, r4)
                goto L56
            L4d:
                com.apple.android.music.common.activity.PlayerActivity$StackedBottomNavigationHolder r3 = new com.apple.android.music.common.activity.PlayerActivity$StackedBottomNavigationHolder
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r2 = r6.f41243Z0
                com.apple.android.music.player.PlayerBottomSheetBehavior r2 = (com.apple.android.music.player.PlayerBottomSheetBehavior) r2
                r3.<init>(r6, r0, r2)
            L56:
                r5.f46683g = r3
                boolean r5 = r3.a()
                if (r5 == 0) goto L60
                r1 = 1056964608(0x3f000000, float:0.5)
            L60:
                r3.f12331b = r1
                return
            L63:
                androidx.fragment.app.o r0 = r6.getParentFragment()
                boolean r0 = r0 instanceof com.apple.android.music.common.fragment.MusicContentFragment
                if (r0 == 0) goto L7d
                androidx.fragment.app.o r6 = r6.getParentFragment()
                com.apple.android.music.common.fragment.MusicContentFragment r6 = (com.apple.android.music.common.fragment.MusicContentFragment) r6
                r6.getClass()
                com.apple.android.music.common.fragment.MusicContentFragment$e r0 = new com.apple.android.music.common.fragment.MusicContentFragment$e
                r0.<init>(r6)
                r5.f46683g = r0
                r0.f12331b = r1
            L7d:
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void b(android.view.View r5, float r6) {
                r4 = this;
                W7.d.a()
                com.apple.android.music.player.fragment.PlayerMainFragment r5 = r4.f46684h
                android.content.Context r0 = r5.getContext()
                if (r0 == 0) goto Lc5
                r0 = 0
                int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r1 < 0) goto Lc5
                float r1 = r4.f46682f
                int r2 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r2 != 0) goto L18
                goto Lc5
            L18:
                if (r2 <= 0) goto L1c
                r2 = r0
                goto L1f
            L1c:
                r2 = 1008981770(0x3c23d70a, float:0.01)
            L1f:
                int r3 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r3 > 0) goto L46
                float r6 = java.lang.Math.max(r0, r6)
                java.lang.String r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
                q8.Z4 r0 = r5.f46651d
                q8.V9 r0 = r0.f71690a0
                com.apple.android.music.player.NowPlayingContentView r0 = r0.f71367k0
                android.view.TextureView r0 = r0.getVideoDisplay()
                android.graphics.SurfaceTexture r0 = r0.getSurfaceTexture()
                if (r0 == 0) goto L3f
                android.view.Surface r1 = new android.view.Surface
                r1.<init>(r0)
                goto L40
            L3f:
                r1 = 0
            L40:
                if (r1 == 0) goto L59
                r5.u1(r1)
                goto L59
            L46:
                int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r0 <= 0) goto L59
                int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                if (r0 > 0) goto L59
                java.lang.String r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
                android.view.Surface r0 = r5.k1()
                if (r0 == 0) goto L59
                r5.u1(r0)
            L59:
                r4.f46682f = r6
                M9.e r0 = r4.f46683g
                if (r0 == 0) goto L6a
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r0.f12330a
                if (r1 != 0) goto L67
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r5.f46649c
                r0.f12330a = r1
            L67:
                r0.b(r6)
            L6a:
                r4.d(r6)     // Catch: java.lang.IllegalArgumentException -> L6e
                goto Lb7
            L6e:
                r0 = move-exception
                android.view.View r1 = r4.f46677a
                int r1 = r1.getId()
                r2 = -1
                if (r1 == r2) goto L8d
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                android.content.res.Resources r1 = r1.getResources()
                android.view.View r4 = r4.f46677a
                int r4 = r4.getId()
                java.lang.String r4 = r1.getResourceName(r4)
                goto L8f
            L8d:
                java.lang.String r4 = "View.NO_ID"
            L8f:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Current fragment: "
                r1.<init>(r2)
                com.apple.android.music.player.fragment.PlayerMainFragment$l r5 = r5.f46645a
                r1.append(r5)
                java.lang.String r5 = "   coverArtContainerId: "
                r1.append(r5)
                r1.append(r4)
                java.lang.String r4 = "   slideOffset: "
                r1.append(r4)
                r1.append(r6)
                java.lang.String r4 = r1.toString()
                java.lang.Exception r5 = new java.lang.Exception
                r5.<init>(r4, r0)
                p080dc.c.c(r5)
            Lb7:
                lh.b r4 = p248lh.b.b()
                com.apple.android.music.events.PlayerFragmentSlideEvent r5 = new com.apple.android.music.events.PlayerFragmentSlideEvent
                r5.<init>()
                r5.f43085a = r6
                r4.f(r5)
            Lc5:
                return
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.c
        public final void c(android.view.View r11, int r12) {
                r10 = this;
                com.apple.android.music.player.fragment.PlayerMainFragment r0 = r10.f46684h
                r1 = 0
                r2 = 5
                r3 = 1
                r4 = 4
                r5 = 3
                r6 = 2
                if (r12 != r6) goto Lc
                goto Lb9
            Lc:
                if (r12 != r5) goto L4e
                r7 = 1065353216(0x3f800000, float:1.0)
                r10.b(r11, r7)
                com.apple.android.music.player.e1 r7 = r0.f46662y
                r7.getClass()
                q8.Z4 r7 = r0.f46651d
                com.apple.android.music.player.LyricsBackgroundLayerView r7 = r7.f71687X
                r8 = 0
                r7.c(r8)
                boolean r7 = r0.isResumed()
                if (r7 == 0) goto L33
                android.graphics.PorterDuff$Mode r7 = android.graphics.PorterDuff.Mode.ADD
                q8.Z4 r7 = r0.f46651d
                android.view.View r7 = r7.f71694e0
                android.view.View[] r7 = new android.view.View[]{r7}
                com.apple.android.music.player.f1.k(r7)
            L33:
                r0.o1()
                r7 = 8
                r11.sendAccessibilityEvent(r7)
                lh.b r11 = p248lh.b.b()
                com.apple.android.music.events.PlayerFragmentExpandedEvent r7 = new com.apple.android.music.events.PlayerFragmentExpandedEvent
                r7.<init>()
                int r8 = r0.hashCode()
                r7.f43084a = r8
                r11.f(r7)
                goto Lb9
            L4e:
                r7 = 0
                if (r12 != r4) goto Lb1
                r10.b(r11, r7)
                com.apple.android.music.player.e1 r7 = r0.f46662y
                java.lang.Runnable r8 = r7.f46405Z
                if (r8 == 0) goto L5f
                r8.run()
                r7.f46405Z = r1
            L5f:
                q8.Z4 r7 = r0.f46651d
                com.apple.android.music.player.LyricsBackgroundLayerView r7 = r7.f71687X
                r7.c(r3)
                q8.Z4 r7 = r0.f46651d
                android.view.View r7 = r7.f71694e0
                android.view.View[] r7 = new android.view.View[]{r7}
                com.apple.android.music.player.f1.e(r7)
                com.apple.android.music.player.fragment.PlayerMainFragment$l r7 = r0.f46645a
                if (r7 == 0) goto L96
                ja.u0 r8 = p202ja.C5143u0.f60961a
                ja.I0 r8 = p202ja.I0.f60480a
                O2.e$a<java.lang.String> r8 = p202ja.C5143u0.f60969i
                java.lang.String r9 = "key"
                kotlin.jvm.internal.l.g(r8, r9)
                java.lang.String r7 = r7.name()
                ja.I0 r9 = p202ja.I0.f60480a
                r9.getClass()
                com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r9 = com.apple.android.music.AppleMusicApplication.a.c()
                ja.E0 r9 = r9.e()
                r9.h(r8, r7)
            L96:
                r0.o1()
                r7 = 65536(0x10000, float:9.1835E-41)
                r11.sendAccessibilityEvent(r7)
                lh.b r11 = p248lh.b.b()
                com.apple.android.music.events.PlayerFragmentCollapsedEvent r7 = new com.apple.android.music.events.PlayerFragmentCollapsedEvent
                r7.<init>()
                int r8 = r0.hashCode()
                r7.f43083a = r8
                r11.f(r7)
                goto Lb9
            Lb1:
                if (r12 != r2) goto Lb9
                r10.b(r11, r7)
                r0.o1()
            Lb9:
                M9.e r10 = r10.f46683g
                if (r10 == 0) goto Lc0
                r10.c(r12)
            Lc0:
                java.util.LinkedList r10 = r0.f46648b0
                boolean r11 = r10.isEmpty()
                if (r11 != 0) goto Ldc
                if (r12 == r6) goto Ldc
                if (r12 == r3) goto Ldc
            Lcc:
                boolean r11 = r10.isEmpty()
                if (r11 != 0) goto Ldc
                java.lang.Object r11 = r10.poll()
                java.lang.Runnable r11 = (java.lang.Runnable) r11
                r11.run()
                goto Lcc
            Ldc:
                androidx.fragment.app.t r10 = r0.getActivity()
                boolean r10 = r10 instanceof com.apple.android.music.common.activity.PlayerActivity
                if (r10 == 0) goto L113
                androidx.fragment.app.t r10 = r0.getActivity()
                com.apple.android.music.common.activity.PlayerActivity r10 = (com.apple.android.music.common.activity.PlayerActivity) r10
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r11 = r10.f41243Z0
                if (r11 == 0) goto L10f
                int r11 = r11.f54409n0
                if (r11 != r6) goto Lf5
                com.apple.android.music.common.activity.PlayerActivity$m r1 = r10.f41236S0
                goto L103
            Lf5:
                if (r11 != r5) goto Lfa
                com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.EXPAND_PLAYER
                goto L103
            Lfa:
                if (r11 != r4) goto Lff
                com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.COLLAPSE_PLAYER
                goto L103
            Lff:
                if (r11 != r2) goto L103
                com.apple.android.music.common.activity.PlayerActivity$m r1 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
            L103:
                r10.f41236S0 = r1
                boolean r11 = r10.f41250g1
                if (r11 == 0) goto L113
                com.apple.android.music.common.activity.PlayerActivity$c r10 = r10.f41252i1
                r10.run()
                return
            L10f:
                com.apple.android.music.common.activity.PlayerActivity$m r11 = com.apple.android.music.common.activity.PlayerActivity.m.HIDE_PLAYER
                r10.f41236S0 = r11
            L113:
                return
        }

        public final void d(float r20) {
                r19 = this;
                r0 = r19
                r1 = r20
                r2 = 0
                int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                com.apple.android.music.player.fragment.PlayerMainFragment r4 = r0.f46684h
                r5 = 4
                r6 = 0
                r7 = 1065353216(0x3f800000, float:1.0)
                if (r3 != 0) goto L1e
                q8.Z4 r8 = r4.f46651d
                android.widget.FrameLayout r8 = r8.f71695f0
                r8.setAlpha(r2)
                q8.Z4 r8 = r4.f46651d
                android.widget.ViewSwitcher r8 = r8.f71693d0
                r8.setVisibility(r5)
                goto L42
            L1e:
                q8.Z4 r8 = r4.f46651d
                android.widget.FrameLayout r8 = r8.f71695f0
                float r8 = r8.getAlpha()
                int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r8 != 0) goto L31
                q8.Z4 r8 = r4.f46651d
                android.widget.FrameLayout r8 = r8.f71695f0
                r8.setAlpha(r7)
            L31:
                q8.Z4 r8 = r4.f46651d
                android.widget.ViewSwitcher r8 = r8.f71693d0
                int r8 = r8.getVisibility()
                if (r8 == 0) goto L42
                q8.Z4 r8 = r4.f46651d
                android.widget.ViewSwitcher r8 = r8.f71693d0
                r8.setVisibility(r6)
            L42:
                android.view.View r8 = r0.f46677a
                if (r8 != 0) goto L4c
                android.view.View r8 = com.apple.android.music.player.fragment.PlayerMainFragment.f1(r4)
                r0.f46677a = r8
            L4c:
                android.view.View r8 = r0.f46677a
                if (r8 == 0) goto L344
                int r8 = r8.getWidth()
                if (r8 <= 0) goto L344
                android.view.View r8 = r0.f46677a
                int r8 = r8.getHeight()
                if (r8 <= 0) goto L344
                float r8 = r0.f46678b
                r9 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
                if (r8 != 0) goto L6f
                r8 = 1
                r0.f46681e = r8
                android.view.View r8 = r0.f46677a
                r0.f(r8)
                goto L71
            L6f:
                r0.f46681e = r6
            L71:
                android.graphics.Rect r8 = new android.graphics.Rect
                r8.<init>()
                q8.Z4 r9 = r4.f46651d
                q8.V9 r9 = r9.f71690a0
                androidx.cardview.widget.CardView r9 = r9.f71368l0
                r9.getDrawingRect(r8)
                q8.Z4 r9 = r4.f46651d
                androidx.constraintlayout.widget.ConstraintLayout r10 = r9.f71696g0
                q8.V9 r9 = r9.f71690a0
                androidx.cardview.widget.CardView r9 = r9.f71368l0
                r10.offsetDescendantRectToMyCoords(r9, r8)
                int r9 = r8.left
                int r8 = r8.top
                q8.Z4 r10 = r4.f46651d
                q8.V9 r10 = r10.f71690a0
                androidx.cardview.widget.CardView r10 = r10.f71368l0
                int r10 = r10.getWidth()
                q8.Z4 r11 = r4.f46651d
                q8.V9 r11 = r11.f71690a0
                androidx.cardview.widget.CardView r11 = r11.f71368l0
                int r11 = r11.getHeight()
                q8.Z4 r12 = r4.f46651d
                q8.V9 r12 = r12.f71690a0
                androidx.cardview.widget.CardView r12 = r12.f71368l0
                float r12 = r12.getRadius()
                android.graphics.Rect r13 = new android.graphics.Rect
                r13.<init>()
                android.view.View r14 = r0.f46677a
                r14.getDrawingRect(r13)
                q8.Z4 r14 = r4.f46651d
                androidx.constraintlayout.widget.ConstraintLayout r14 = r14.f71696g0
                android.view.View r15 = r0.f46677a
                r14.offsetDescendantRectToMyCoords(r15, r13)
                int r14 = r13.left
                float r14 = (float) r14
                android.view.View r15 = r0.f46677a
                float r15 = r15.getPivotX()
                r16 = r6
                android.view.View r6 = r0.f46677a
                float r6 = r6.getScaleX()
                float r6 = r7 - r6
                float r6 = r6 * r15
                float r6 = r6 + r14
                int r13 = r13.top
                float r13 = (float) r13
                android.view.View r14 = r0.f46677a
                float r14 = r14.getPivotY()
                android.view.View r15 = r0.f46677a
                float r15 = r15.getScaleY()
                float r15 = r7 - r15
                float r15 = r15 * r14
                float r15 = r15 + r13
                android.view.View r13 = r0.f46677a
                int r13 = r13.getWidth()
                float r13 = (float) r13
                float r14 = r0.f46678b
                float r13 = r13 * r14
                android.view.View r14 = r0.f46677a
                int r14 = r14.getHeight()
                float r14 = (float) r14
                r17 = r7
                float r7 = r0.f46679c
                float r14 = r14 * r7
                float r7 = (float) r9
                float r9 = I6.P.a(r6, r7, r1, r7)
                float r8 = (float) r8
                float r18 = I6.P.a(r15, r8, r1, r8)
                float r9 = r9 - r6
                float r6 = r18 - r15
                float r10 = (float) r10
                float r13 = I6.P.a(r13, r10, r1, r10)
                float r11 = (float) r11
                float r14 = I6.P.a(r14, r11, r1, r11)
                android.view.View r15 = r0.f46677a
                int r15 = r15.getWidth()
                float r15 = (float) r15
                float r13 = r13 / r15
                android.view.View r15 = r0.f46677a
                int r15 = r15.getHeight()
                float r15 = (float) r15
                float r14 = r14 / r15
                android.view.View r15 = r0.f46677a
                r15.setTranslationX(r9)
                android.view.View r9 = r0.f46677a
                r9.setTranslationY(r6)
                boolean r6 = java.lang.Float.isInfinite(r13)
                if (r6 != 0) goto L139
                android.view.View r6 = r0.f46677a
                r6.setScaleX(r13)
            L139:
                boolean r6 = java.lang.Float.isInfinite(r14)
                if (r6 != 0) goto L144
                android.view.View r6 = r0.f46677a
                r6.setScaleY(r14)
            L144:
                android.view.View r6 = r0.f46677a
                boolean r9 = r6 instanceof androidx.cardview.widget.CardView
                if (r9 == 0) goto L156
                float r9 = r0.f46680d
                float r9 = I6.P.a(r9, r12, r1, r12)
                androidx.cardview.widget.CardView r6 = (androidx.cardview.widget.CardView) r6
                float r9 = r9 / r13
                r6.setRadius(r9)
            L156:
                androidx.fragment.app.o r6 = r4.m1()
                if (r6 == 0) goto L167
                boolean r9 = r6 instanceof com.apple.android.music.player.fragment.AbstractC3918m
                if (r9 == 0) goto L167
                com.apple.android.music.player.fragment.m r6 = (com.apple.android.music.player.fragment.AbstractC3918m) r6
                android.graphics.Matrix r6 = r6.v1()
                goto L168
            L167:
                r6 = 0
            L168:
                if (r6 == 0) goto L207
                q8.Z4 r9 = r4.f46651d
                q8.V9 r9 = r9.f71690a0
                com.apple.android.music.player.NowPlayingContentView r9 = r9.f71367k0
                boolean r9 = r9.f46087e
                if (r9 == 0) goto L207
                android.view.TextureView r9 = com.apple.android.music.player.fragment.PlayerMainFragment.g1(r4)
                if (r9 == 0) goto L207
                r9 = 9
                float[] r9 = new float[r9]
                r6.getValues(r9)
                r6 = r9[r16]
                r9 = r9[r5]
                android.view.View r12 = r0.f46677a
                int r12 = r12.getWidth()
                float r12 = (float) r12
                android.view.View r15 = r0.f46677a
                int r15 = r15.getHeight()
                float r15 = (float) r15
                float r12 = r12 / r15
                android.view.View r15 = r0.f46677a
                int r15 = r15.getWidth()
                float r15 = (float) r15
                float r15 = r15 * r13
                android.view.View r13 = r0.f46677a
                int r13 = r13.getHeight()
                float r13 = (float) r13
                float r13 = r13 * r14
                float r15 = r15 / r13
                android.graphics.Matrix r13 = new android.graphics.Matrix
                r13.<init>()
                int r14 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
                r18 = 1073741824(0x40000000, float:2.0)
                if (r14 <= 0) goto L1c8
                float r12 = r12 / r15
                float r12 = r12 * r6
                android.view.View r6 = r0.f46677a
                int r6 = r6.getWidth()
                float r6 = (float) r6
                float r6 = r6 / r18
                android.view.View r14 = r0.f46677a
                int r14 = r14.getHeight()
                float r14 = (float) r14
                float r14 = r14 / r18
                r13.setScale(r12, r9, r6, r14)
                goto L1f9
            L1c8:
                int r14 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
                if (r14 >= 0) goto L1e4
                float r15 = r15 / r12
                float r15 = r15 * r9
                android.view.View r9 = r0.f46677a
                int r9 = r9.getWidth()
                float r9 = (float) r9
                float r9 = r9 / r18
                android.view.View r12 = r0.f46677a
                int r12 = r12.getHeight()
                float r12 = (float) r12
                float r12 = r12 / r18
                r13.setScale(r6, r15, r9, r12)
                goto L1f9
            L1e4:
                android.view.View r12 = r0.f46677a
                int r12 = r12.getWidth()
                float r12 = (float) r12
                float r12 = r12 / r18
                android.view.View r14 = r0.f46677a
                int r14 = r14.getHeight()
                float r14 = (float) r14
                float r14 = r14 / r18
                r13.setScale(r6, r9, r12, r14)
            L1f9:
                android.view.TextureView r6 = com.apple.android.music.player.fragment.PlayerMainFragment.g1(r4)
                r6.setTransform(r13)
                android.view.TextureView r6 = com.apple.android.music.player.fragment.PlayerMainFragment.g1(r4)
                r6.invalidate()
            L207:
                com.apple.android.music.player.fragment.PlayerMainFragment$l r6 = r4.f46645a
                com.apple.android.music.player.fragment.PlayerMainFragment$l r9 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
                if (r6 != r9) goto L286
                int r6 = r4.f46658h
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r9 = r4.f46649c
                boolean r12 = r9.f54396f
                r13 = -1
                if (r12 == 0) goto L218
                r14 = r13
                goto L21a
            L218:
                int r14 = r9.f54394e
            L21a:
                int r6 = r6 - r14
                float r6 = (float) r6
                int r14 = r4.f46657g
                if (r12 == 0) goto L221
                goto L223
            L221:
                int r13 = r9.f54394e
            L223:
                int r9 = r14 - r13
                float r9 = (float) r9
                float r6 = r6 / r9
                float r9 = r6 - r2
                int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r6 > 0) goto L230
                float r6 = r1 / r9
                goto L232
            L230:
                r6 = r17
            L232:
                int r9 = r4.f46655f
                float r9 = (float) r9
                float r12 = (float) r14
                float r7 = I6.P.a(r2, r7, r6, r7)
                float r8 = I6.P.a(r2, r8, r6, r8)
                float r7 = r7 - r2
                float r8 = r8 - r2
                float r9 = I6.P.a(r9, r10, r6, r10)
                float r10 = I6.P.a(r12, r11, r6, r11)
                q8.Z4 r11 = r4.f46651d
                android.widget.ViewSwitcher r11 = r11.f71693d0
                r11.setTranslationX(r7)
                q8.Z4 r7 = r4.f46651d
                android.widget.ViewSwitcher r7 = r7.f71693d0
                r7.setTranslationY(r8)
                q8.Z4 r7 = r4.f46651d
                android.widget.ViewSwitcher r7 = r7.f71693d0
                android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
                int r8 = java.lang.Math.round(r9)
                r7.width = r8
                int r8 = java.lang.Math.round(r10)
                r7.height = r8
                q8.Z4 r8 = r4.f46651d
                android.widget.ViewSwitcher r8 = r8.f71693d0
                r8.setLayoutParams(r7)
                q8.Z4 r7 = r4.f46651d
                android.widget.ViewSwitcher r7 = r7.f71693d0
                android.view.ViewOutlineProvider r7 = r7.getOutlineProvider()
                com.apple.android.music.player.fragment.PlayerMainFragment$j r7 = (com.apple.android.music.player.fragment.PlayerMainFragment.j) r7
                float r6 = r17 - r6
                r7.f46685a = r6
                q8.Z4 r6 = r4.f46651d
                android.widget.ViewSwitcher r6 = r6.f71693d0
                r6.invalidateOutline()
            L286:
                androidx.fragment.app.o r6 = r4.m1()
                boolean r7 = r0.f46681e
                if (r7 == 0) goto L292
                int r7 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
                if (r7 < 0) goto L344
            L292:
                double r7 = (double) r1
                double r7 = java.lang.Math.log(r7)
                r9 = 4602678819172646912(0x3fe0000000000000, double:0.5)
                double r7 = r7 * r9
                float r7 = (float) r7
                float r7 = r7 + r17
                float r7 = java.lang.Math.max(r2, r7)
                boolean r8 = r6 instanceof p161ha.e
                if (r8 == 0) goto L2bf
                ha.e r6 = (p161ha.e) r6
                java.util.List r6 = r6.D0()
                java.util.Iterator r6 = r6.iterator()
            L2af:
                boolean r8 = r6.hasNext()
                if (r8 == 0) goto L2bf
                java.lang.Object r8 = r6.next()
                android.view.View r8 = (android.view.View) r8
                r8.setAlpha(r7)
                goto L2af
            L2bf:
                q8.Z4 r6 = r4.f46651d
                com.apple.android.music.player.LyricsBackgroundLayerView r6 = r6.f71687X
                r6.setAlpha(r7)
                r6 = -1013579776(0xffffffffc3960000, float:-300.0)
                float r6 = r6 * r1
                double r6 = (double) r6
                double r6 = java.lang.Math.exp(r6)
                float r6 = (float) r6
                q8.Z4 r7 = r4.f46651d
                q8.V9 r7 = r7.f71690a0
                android.view.View r7 = r7.f30564d
                r7.setAlpha(r6)
                androidx.fragment.app.o r7 = r4.getParentFragment()
                boolean r8 = r7 instanceof p161ha.e
                if (r8 == 0) goto L2fa
                ha.e r7 = (p161ha.e) r7
                java.util.List r7 = r7.D0()
                java.util.Iterator r7 = r7.iterator()
            L2ea:
                boolean r8 = r7.hasNext()
                if (r8 == 0) goto L2fa
                java.lang.Object r8 = r7.next()
                android.view.View r8 = (android.view.View) r8
                r8.setAlpha(r6)
                goto L2ea
            L2fa:
                int r1 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
                if (r1 != 0) goto L31a
                q8.Z4 r0 = r4.f46651d
                q8.V9 r0 = r0.f71690a0
                androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f71359c0
                r0.setVisibility(r5)
                q8.Z4 r0 = r4.f46651d
                q8.V9 r0 = r0.f71690a0
                android.view.View r0 = r0.f30564d
                r0.setElevation(r2)
                q8.Z4 r0 = r4.f46651d
                android.widget.FrameLayout r0 = r0.f71695f0
                r1 = r17
                r0.setElevation(r1)
                return
            L31a:
                if (r3 != 0) goto L322
                android.view.View r0 = r0.f46677a
                r0.setVisibility(r5)
                return
            L322:
                android.view.View r0 = r0.f46677a
                r1 = r16
                r0.setVisibility(r1)
                q8.Z4 r0 = r4.f46651d
                q8.V9 r0 = r0.f71690a0
                androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f71359c0
                r0.setVisibility(r1)
                q8.Z4 r0 = r4.f46651d
                q8.V9 r0 = r0.f71690a0
                android.view.View r0 = r0.f30564d
                r1 = 1065353216(0x3f800000, float:1.0)
                r0.setElevation(r1)
                q8.Z4 r0 = r4.f46651d
                android.widget.FrameLayout r0 = r0.f71695f0
                r0.setElevation(r2)
            L344:
                return
        }

        public final void e() {
                r2 = this;
                android.view.View r0 = r2.f46677a
                if (r0 == 0) goto L28
                float r1 = r2.f46678b
                r0.setScaleX(r1)
                android.view.View r0 = r2.f46677a
                float r1 = r2.f46679c
                r0.setScaleY(r1)
                android.view.View r0 = r2.f46677a
                boolean r1 = r0 instanceof androidx.cardview.widget.CardView
                if (r1 == 0) goto L1d
                androidx.cardview.widget.CardView r0 = (androidx.cardview.widget.CardView) r0
                float r1 = r2.f46680d
                r0.setRadius(r1)
            L1d:
                r0 = 0
                r2.f46677a = r0
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r2.f46678b = r0
                r2.f46679c = r0
                r2.f46680d = r0
            L28:
                return
        }

        public final void f(android.view.View r2) {
                r1 = this;
                r1.f46677a = r2
                float r2 = r2.getScaleX()
                r1.f46678b = r2
                android.view.View r2 = r1.f46677a
                float r2 = r2.getScaleY()
                r1.f46679c = r2
                android.view.View r2 = r1.f46677a
                boolean r0 = r2 instanceof androidx.cardview.widget.CardView
                if (r0 == 0) goto L1d
                androidx.cardview.widget.CardView r2 = (androidx.cardview.widget.CardView) r2
                float r2 = r2.getRadius()
                goto L1f
            L1d:
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            L1f:
                r1.f46680d = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public abstract class j extends android.view.ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f46685a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k implements z3.F.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46686a;

        public k(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f46686a = r1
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
                com.apple.android.music.player.fragment.PlayerMainFragment r3 = r10.f46686a
                r4 = 0
                if (r2 == 0) goto Lce
                int r2 = r11.getPlaybackState()
                boolean r5 = r11.getPlayWhenReady()
                int r2 = com.apple.android.music.player.f1.b(r2, r5)
                int r5 = r3.f46637Q
                r6 = 1
                if (r5 == r2) goto L24
                r5 = r6
                goto L25
            L24:
                r5 = r4
            L25:
                r3.f46637Q = r2
                com.apple.android.music.player.Y0 r7 = r3.f46634H
                r7.f46307d = r2
                r2 = 326(0x146, float:4.57E-43)
                r7.notifyPropertyChanged(r2)
                J4.x r2 = r3.getMediaBrowser()
                if (r2 == 0) goto L60
                com.apple.android.music.player.e1 r7 = r3.f46662y
                if (r7 == 0) goto L60
                long r8 = r2.getCurrentPosition()
                boolean r2 = r7.f46403X
                if (r2 == 0) goto L43
                goto L60
            L43:
                r7.f46407b0 = r8
                com.apple.android.music.player.Y0 r2 = r7.f46401V
                int r7 = (int) r8
                int r7 = r7 / 1000
                r2.f46305b = r7
                r7 = 122(0x7a, float:1.71E-43)
                r2.notifyPropertyChanged(r7)
                r7 = 448(0x1c0, float:6.28E-43)
                r2.notifyPropertyChanged(r7)
                r7 = 123(0x7b, float:1.72E-43)
                r2.notifyPropertyChanged(r7)
                r7 = 449(0x1c1, float:6.29E-43)
                r2.notifyPropertyChanged(r7)
            L60:
                com.apple.android.music.player.e1 r2 = r3.f46662y
                com.apple.android.music.player.Y0 r7 = r3.f46634H
                r2.f46401V = r7
                q8.Z4 r2 = r3.f46651d
                r2.s0(r7)
                com.apple.android.music.player.Y0 r2 = r3.f46634H
                com.apple.android.music.player.f1.j(r11, r2)
                J4.x r2 = r3.getMediaBrowser()
                r7 = 270(0x10e, float:3.78E-43)
                if (r2 == 0) goto La5
                android.os.Bundle r2 = r2.g()
                com.apple.android.music.player.Y0 r8 = r3.f46634H
                java.lang.String r9 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
                boolean r9 = r2.getBoolean(r9, r4)
                r8.k(r9)
                com.apple.android.music.player.Y0 r8 = r3.f46634H
                java.lang.String r9 = "com.apple.android.music.playback.playbackstate.EXTRA_CAN_SET_RADIO_LIKE_STATE"
                r2.getBoolean(r9, r4)
                r8.notifyPropertyChanged(r7)
                java.lang.String r7 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE"
                r8 = 3
                int r2 = r2.getInt(r7, r8)
                if (r2 == 0) goto L9f
                if (r2 != r6) goto L9d
                goto L9f
            L9d:
                r2 = r4
                goto La0
            L9f:
                r2 = r6
            La0:
                com.apple.android.music.player.Y0 r7 = r3.f46634H
                r7.f46303Z = r2
                goto Lb3
            La5:
                com.apple.android.music.player.Y0 r2 = r3.f46634H
                r2.k(r4)
                com.apple.android.music.player.Y0 r2 = r3.f46634H
                r2.notifyPropertyChanged(r7)
                com.apple.android.music.player.Y0 r2 = r3.f46634H
                r2.f46303Z = r4
            Lb3:
                if (r5 == 0) goto Lce
                com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r2 = r3.f46649c
                int r2 = r2.f54409n0
                if (r2 == r6) goto Lc4
                r5 = 2
                if (r2 == r5) goto Lc4
                com.apple.android.music.player.fragment.PlayerMainFragment$i r10 = r3.f46646a0
                r10.e()
                goto Lce
            Lc4:
                java.util.LinkedList r2 = r3.f46648b0
                com.apple.android.music.player.fragment.t0 r5 = new com.apple.android.music.player.fragment.t0
                r5.<init>(r10)
                r2.add(r5)
            Lce:
                android.util.SparseBooleanArray r10 = r12.f86832a
                r2 = 9
                boolean r10 = r10.get(r2)
                if (r10 == 0) goto Le4
                boolean r10 = r11.getShuffleModeEnabled()
                com.apple.android.music.player.Y0 r5 = r3.f46634H
                boolean r6 = r5.f46314x
                if (r10 == r6) goto Le4
                r5.f46314x = r10
            Le4:
                android.util.SparseBooleanArray r10 = r12.f86832a
                r5 = 8
                boolean r10 = r10.get(r5)
                if (r10 == 0) goto Lfa
                int r10 = r11.getRepeatMode()
                com.apple.android.music.player.Y0 r6 = r3.f46634H
                int r7 = r6.f46293H
                if (r10 == r7) goto Lfa
                r6.f46293H = r10
            Lfa:
                int[] r10 = new int[]{r0, r1, r2, r4, r5}
                boolean r10 = r12.a(r10)
                if (r10 == 0) goto L109
                com.apple.android.music.player.Y0 r10 = r3.f46634H
                com.apple.android.music.player.f1.j(r11, r10)
            L109:
                return
        }

        @Override // z3.F.c
        public final void onMediaMetadataChanged(p509z3.y r9) {
                r8 = this;
                com.apple.android.music.player.fragment.PlayerMainFragment r8 = r8.f46686a
                com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r8.f46640V
                float r0 = r0.getPlayerAspectRatio()
                com.apple.android.music.model.PlaybackItem r1 = com.apple.android.music.player.P.b(r9)
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r3 = 0
                if (r2 <= 0) goto L19
                com.apple.android.music.model.BaseContentItem r2 = r8.f46636M
                boolean r0 = com.apple.android.music.player.g1.f(r1, r0, r2)
                goto L1a
            L19:
                r0 = r3
            L1a:
                com.apple.android.music.model.BaseContentItem r2 = r8.f46636M
                boolean r1 = com.apple.android.music.player.f1.h(r1, r2)
                if (r1 != 0) goto L24
                if (r0 == 0) goto L101
            L24:
                com.apple.android.music.model.BaseContentItem r0 = com.apple.android.music.player.P.a(r9)
                J4.x r1 = r8.getMediaBrowser()
                if (r1 == 0) goto L5b
                long r4 = r1.getDuration()
                r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r2 == 0) goto L5b
                com.apple.android.music.player.Y0 r2 = r8.f46634H
                long r4 = r1.getDuration()
                r6 = 1000(0x3e8, double:4.94E-321)
                long r4 = r4 / r6
                int r1 = (int) r4
                r2.f46306c = r1
                r1 = 122(0x7a, float:1.71E-43)
                r2.notifyPropertyChanged(r1)
                r1 = 448(0x1c0, float:6.28E-43)
                r2.notifyPropertyChanged(r1)
                r1 = 123(0x7b, float:1.72E-43)
                r2.notifyPropertyChanged(r1)
                r1 = 449(0x1c1, float:6.29E-43)
                r2.notifyPropertyChanged(r1)
            L5b:
                com.apple.android.music.model.BaseContentItem r1 = com.apple.android.music.player.P.a(r9)
                r8.f46635L = r1
                com.apple.android.music.model.BaseContentItem r1 = r8.f46636M
                com.apple.android.music.player.fragment.PlayerMainFragment$c r2 = r8.f46652d0
                com.apple.android.music.model.PlaybackItem r1 = com.apple.android.music.player.f1.d(r9, r1, r2)
                com.apple.android.music.model.BaseContentItem r1 = (com.apple.android.music.model.BaseContentItem) r1
                r8.f46636M = r1
                com.apple.android.music.player.e1 r1 = r8.f46662y
                if (r1 == 0) goto L81
                com.apple.android.music.model.BaseContentItem r2 = r8.f46635L
                android.os.Bundle r9 = r9.f87167J
                if (r9 == 0) goto L7f
                java.lang.String r4 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
                int r9 = r9.getInt(r4)
                r1.f46406a0 = r9
            L7f:
                r1.f41702j = r2
            L81:
                q8.Z4 r9 = r8.f46651d
                if (r9 == 0) goto Le0
                com.apple.android.music.model.BaseContentItem r1 = r8.f46636M
                r9.p0(r1)
                com.apple.android.music.model.BaseContentItem r9 = r8.f46636M
                if (r9 != 0) goto L8f
                goto Lae
            L8f:
                int r9 = r9.getContentType()
                r1 = 2
                if (r9 == r1) goto La2
                r1 = 3
                if (r9 == r1) goto La2
                r1 = 4
                if (r9 == r1) goto La2
                r1 = 6
                if (r9 == r1) goto La2
                r9 = 1065353216(0x3f800000, float:1.0)
                goto La5
            La2:
                r9 = 1071877689(0x3fe38e39, float:1.7777778)
            La5:
                q8.Z4 r1 = r8.f46651d
                q8.V9 r1 = r1.f71690a0
                com.apple.android.music.player.NowPlayingContentView r1 = r1.f71367k0
                r1.setVideoThumbnailAspectRatio(r9)
            Lae:
                q8.Z4 r9 = r8.f46651d
                r9.o0(r0)
                q8.Z4 r9 = r8.f46651d
                q8.V9 r9 = r9.f71690a0
                androidx.constraintlayout.widget.ConstraintLayout r9 = r9.f71359c0
                android.content.Context r9 = r9.getContext()
                r0 = 2132018915(0x7f1406e3, float:1.967615E38)
                java.lang.String r9 = r9.getString(r0)
                com.apple.android.music.model.BaseContentItem r0 = r8.f46636M
                java.lang.String r0 = r0.getTitle()
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                java.lang.String r9 = java.lang.String.format(r9, r0)
                q8.Z4 r0 = r8.f46651d
                q8.V9 r0 = r0.f71690a0
                androidx.constraintlayout.widget.ConstraintLayout r0 = r0.f71359c0
                r0.setContentDescription(r9)
                q8.Z4 r9 = r8.f46651d
                r9.n()
            Le0:
                androidx.fragment.app.t r9 = r8.getActivity()
                if (r9 == 0) goto L101
                androidx.fragment.app.t r9 = r8.getActivity()
                boolean r9 = r9.isFinishing()
                if (r9 != 0) goto L101
                androidx.fragment.app.G r9 = r8.getChildFragmentManager()
                java.lang.String r0 = "actionsheet"
                androidx.fragment.app.o r9 = r9.E(r0)
                com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r9 = (com.apple.android.music.common.actionsheet.ActionSheetDialogFragment) r9
                if (r9 == 0) goto L101
                com.apple.android.music.utils.ExtensionsKt.w(r9)
            L101:
                J4.x r9 = r8.getMediaBrowser()
                if (r9 == 0) goto L11b
                com.apple.android.music.player.Y0 r0 = r8.f46634H
                android.os.Bundle r1 = r9.g()
                java.lang.String r2 = "com.apple.android.music.playback.playbackstate.EXTRA_LIVE_STREAM"
                boolean r1 = r1.getBoolean(r2, r3)
                r0.k(r1)
                com.apple.android.music.player.Y0 r8 = r8.f46634H
                com.apple.android.music.player.f1.j(r9, r8)
            L11b:
                return
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W r8) {
                r7 = this;
                int r0 = r8.f86692a
                com.apple.android.music.player.fragment.PlayerMainFragment r7 = r7.f46686a
                q8.Z4 r1 = r7.f46651d
                if (r1 == 0) goto L96
                q8.V9 r1 = r1.f71690a0
                com.apple.android.music.player.NowPlayingContentView r1 = r1.f71367k0
                if (r1 != 0) goto L10
                goto L96
            L10:
                r2 = 1065353216(0x3f800000, float:1.0)
                if (r0 == 0) goto L89
                int r3 = r8.f86693b
                if (r3 != 0) goto L19
                goto L89
            L19:
                float r0 = (float) r0
                float r8 = r8.f86694c
                float r0 = r0 * r8
                float r8 = (float) r3
                float r0 = r0 / r8
                int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r8 < 0) goto L27
                r8 = 1071877689(0x3fe38e39, float:1.7777778)
                goto L28
            L27:
                r8 = r0
            L28:
                android.view.TextureView r1 = r1.getVideoDisplay()
                int r1 = r1.getHeight()
                float r1 = (float) r1
                float r3 = r1 * r8
                int r3 = java.lang.Math.round(r3)
                android.graphics.Matrix r4 = new android.graphics.Matrix
                r4.<init>()
                int r5 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                r6 = 1073741824(0x40000000, float:2.0)
                if (r5 <= 0) goto L4a
                float r0 = r0 / r8
                float r3 = (float) r3
                float r3 = r3 / r6
                float r1 = r1 / r6
                r4.setScale(r0, r2, r3, r1)
                goto L5a
            L4a:
                int r5 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
                if (r5 >= 0) goto L57
                float r0 = r8 / r0
                float r3 = (float) r3
                float r3 = r3 / r6
                float r1 = r1 / r6
                r4.setScale(r2, r0, r3, r1)
                goto L5a
            L57:
                r4.setScale(r2, r2)
            L5a:
                q8.Z4 r0 = r7.f46651d
                q8.V9 r0 = r0.f71690a0
                com.apple.android.music.player.NowPlayingContentView r0 = r0.f71367k0
                android.view.TextureView r0 = r0.getVideoDisplay()
                r0.setTransform(r4)
                q8.Z4 r0 = r7.f46651d
                q8.V9 r0 = r0.f71690a0
                com.apple.android.music.player.NowPlayingContentView r0 = r0.f71367k0
                r0.setVideoAspectRatio(r8)
                q8.Z4 r8 = r7.f46651d
                q8.V9 r8 = r8.f71690a0
                com.apple.android.music.player.NowPlayingContentView r8 = r8.f71367k0
                r0 = 1
                r8.setVideoEnabled(r0)
                q8.Z4 r7 = r7.f46651d
                com.apple.android.music.player.LyricsBackgroundLayerView r7 = r7.f71687X
                android.graphics.Bitmap r8 = r7.f46057b
                android.graphics.Bitmap r0 = com.apple.android.music.player.LyricsBackgroundLayerView.f46046d0
                if (r8 != r0) goto L85
                return
            L85:
                r7.setArtwork(r0)
                return
            L89:
                r1.setVideoAspectRatio(r2)
                q8.Z4 r7 = r7.f46651d
                q8.V9 r7 = r7.f71690a0
                com.apple.android.music.player.NowPlayingContentView r7 = r7.f71367k0
                r8 = 0
                r7.setVideoEnabled(r8)
            L96:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum l extends java.lang.Enum<com.apple.android.music.player.fragment.PlayerMainFragment.l> {
        private static final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment.l[] $VALUES = null;
        public static final com.apple.android.music.player.fragment.PlayerMainFragment.l LYRICS = null;
        public static final com.apple.android.music.player.fragment.PlayerMainFragment.l QUEUE = null;
        public static final com.apple.android.music.player.fragment.PlayerMainFragment.l SONG = null;
        private final java.lang.Class<? extends com.apple.android.music.player.fragment.AbstractC3918m> mClz;
        private final java.lang.String mTag;
        private final java.util.EnumMap<com.apple.android.music.player.fragment.PlayerMainFragment.m, java.lang.Integer> mWidgetToResMap;

        static {
                com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = new com.apple.android.music.player.fragment.PlayerMainFragment$l
                java.lang.String r4 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
                android.util.Pair r1 = new android.util.Pair
                com.apple.android.music.player.fragment.PlayerMainFragment$m r6 = com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_CONTAINER
                r2 = 2132019170(0x7f1407e2, float:1.9676667E38)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1.<init>(r6, r2)
                android.util.Pair r2 = new android.util.Pair
                com.apple.android.music.player.fragment.PlayerMainFragment$m r7 = com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_IMAGE
                r3 = 2132019171(0x7f1407e3, float:1.967667E38)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.<init>(r7, r3)
                android.util.Pair r3 = new android.util.Pair
                com.apple.android.music.player.fragment.PlayerMainFragment$m r8 = com.apple.android.music.player.fragment.PlayerMainFragment.m.VIDEO_SURFACE
                r5 = 2132019181(0x7f1407ed, float:1.967669E38)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r3.<init>(r8, r5)
                android.util.Pair[] r5 = new android.util.Pair[]{r1, r2, r3}
                java.lang.String r1 = "SONG"
                r2 = 0
                java.lang.Class<com.apple.android.music.player.fragment.PlayerSongViewFragment> r3 = com.apple.android.music.player.fragment.PlayerSongViewFragment.class
                r0.<init>(r1, r2, r3, r4, r5)
                com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG = r0
                com.apple.android.music.player.fragment.PlayerMainFragment$l r9 = new com.apple.android.music.player.fragment.PlayerMainFragment$l
                java.lang.String r13 = com.apple.android.music.player.fragment.PlayerMainFragment.f46630h0
                android.util.Pair r1 = new android.util.Pair
                r2 = 2132018763(0x7f14064b, float:1.9675842E38)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1.<init>(r6, r2)
                android.util.Pair r2 = new android.util.Pair
                r3 = 2132018764(0x7f14064c, float:1.9675844E38)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.<init>(r7, r3)
                android.util.Pair r3 = new android.util.Pair
                r4 = 2132018775(0x7f140657, float:1.9675866E38)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r3.<init>(r8, r4)
                android.util.Pair[] r14 = new android.util.Pair[]{r1, r2, r3}
                java.lang.String r10 = "LYRICS"
                r11 = 1
                java.lang.Class<com.apple.android.music.player.fragment.PlayerLyricsViewFragment> r12 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.class
                r9.<init>(r10, r11, r12, r13, r14)
                com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS = r9
                com.apple.android.music.player.fragment.PlayerMainFragment$l r10 = new com.apple.android.music.player.fragment.PlayerMainFragment$l
                java.lang.String r14 = com.apple.android.music.player.fragment.PlayerMainFragment.f46631i0
                android.util.Pair r1 = new android.util.Pair
                r2 = 2132019265(0x7f140841, float:1.967686E38)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1.<init>(r6, r2)
                android.util.Pair r2 = new android.util.Pair
                r3 = 2132019266(0x7f140842, float:1.9676862E38)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r2.<init>(r7, r3)
                android.util.Pair r3 = new android.util.Pair
                r4 = 2132019270(0x7f140846, float:1.967687E38)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r3.<init>(r8, r4)
                android.util.Pair[] r15 = new android.util.Pair[]{r1, r2, r3}
                java.lang.String r11 = "QUEUE"
                r12 = 2
                java.lang.Class<com.apple.android.music.player.fragment.NewPlayerQueueViewFragment> r13 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.class
                r10.<init>(r11, r12, r13, r14, r15)
                com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE = r10
                com.apple.android.music.player.fragment.PlayerMainFragment$l[] r0 = new com.apple.android.music.player.fragment.PlayerMainFragment.l[]{r0, r9, r10}
                com.apple.android.music.player.fragment.PlayerMainFragment.l.$VALUES = r0
                return
        }

        public l(java.lang.String r2, int r3, java.lang.Class r4, java.lang.String r5, android.util.Pair... r6) {
                r1 = this;
                r1.<init>(r2, r3)
                java.util.EnumMap r2 = new java.util.EnumMap
                java.lang.Class<com.apple.android.music.player.fragment.PlayerMainFragment$m> r3 = com.apple.android.music.player.fragment.PlayerMainFragment.m.class
                r2.<init>(r3)
                r1.mWidgetToResMap = r2
                r1.mClz = r4
                r1.mTag = r5
                int r2 = r6.length
                r3 = 0
            L12:
                if (r3 >= r2) goto L26
                r4 = r6[r3]
                java.util.EnumMap<com.apple.android.music.player.fragment.PlayerMainFragment$m, java.lang.Integer> r5 = r1.mWidgetToResMap
                java.lang.Object r0 = r4.first
                com.apple.android.music.player.fragment.PlayerMainFragment$m r0 = (com.apple.android.music.player.fragment.PlayerMainFragment.m) r0
                java.lang.Object r4 = r4.second
                java.lang.Integer r4 = (java.lang.Integer) r4
                r5.put(r0, r4)
                int r3 = r3 + 1
                goto L12
            L26:
                return
        }

        public static com.apple.android.music.player.fragment.PlayerMainFragment.l valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.player.fragment.PlayerMainFragment$l> r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = (com.apple.android.music.player.fragment.PlayerMainFragment.l) r1
                return r1
        }

        public static com.apple.android.music.player.fragment.PlayerMainFragment.l[] values() {
                com.apple.android.music.player.fragment.PlayerMainFragment$l[] r0 = com.apple.android.music.player.fragment.PlayerMainFragment.l.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.player.fragment.PlayerMainFragment$l[] r0 = (com.apple.android.music.player.fragment.PlayerMainFragment.l[]) r0
                return r0
        }

        public final com.apple.android.music.common.fragment.C3464a a() {
                r3 = this;
                java.lang.Class<? extends com.apple.android.music.player.fragment.m> r0 = r3.mClz     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L21 java.lang.NoSuchMethodException -> L23
                java.lang.String r1 = "newInstance"
                java.lang.Class<android.os.Bundle> r2 = android.os.Bundle.class
                java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L21 java.lang.NoSuchMethodException -> L23
                java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L21 java.lang.NoSuchMethodException -> L23
                android.os.Bundle r1 = new android.os.Bundle     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L21 java.lang.NoSuchMethodException -> L23
                r1.<init>()     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L21 java.lang.NoSuchMethodException -> L23
                java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L21 java.lang.NoSuchMethodException -> L23
                r2 = 0
                java.lang.Object r0 = r0.invoke(r2, r1)     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L21 java.lang.NoSuchMethodException -> L23
                com.apple.android.music.common.fragment.a r0 = (com.apple.android.music.common.fragment.C3464a) r0     // Catch: java.lang.reflect.InvocationTargetException -> L1f java.lang.IllegalAccessException -> L21 java.lang.NoSuchMethodException -> L23
                return r0
            L1f:
                r0 = move-exception
                goto L25
            L21:
                r0 = move-exception
                goto L35
            L23:
                r0 = move-exception
                goto L42
            L25:
                java.lang.String r1 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
                java.lang.Class<? extends com.apple.android.music.player.fragment.m> r3 = r3.mClz
                r3.getSimpleName()
                r0.getMessage()
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                r3.<init>(r0)
                throw r3
            L35:
                java.lang.String r1 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
                java.lang.Class<? extends com.apple.android.music.player.fragment.m> r3 = r3.mClz
                r3.getSimpleName()
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                r3.<init>(r0)
                throw r3
            L42:
                java.lang.String r1 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
                java.lang.Class<? extends com.apple.android.music.player.fragment.m> r3 = r3.mClz
                r3.getSimpleName()
                java.lang.RuntimeException r3 = new java.lang.RuntimeException
                r3.<init>(r0)
                throw r3
        }

        public final java.lang.String e() {
                r0 = this;
                java.lang.String r0 = r0.mTag
                return r0
        }

        public final java.lang.String g(com.apple.android.music.player.fragment.PlayerMainFragment.m r2) {
                r1 = this;
                java.util.EnumMap<com.apple.android.music.player.fragment.PlayerMainFragment$m, java.lang.Integer> r0 = r1.mWidgetToResMap
                boolean r0 = r0.containsKey(r2)
                if (r0 == 0) goto L1f
                java.util.EnumMap<com.apple.android.music.player.fragment.PlayerMainFragment$m, java.lang.Integer> r1 = r1.mWidgetToResMap
                java.lang.Object r1 = r1.get(r2)
                java.lang.Integer r1 = (java.lang.Integer) r1
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
                int r1 = r1.intValue()
                java.lang.String r1 = r2.getString(r1)
                return r1
            L1f:
                r1 = 0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum m extends java.lang.Enum<com.apple.android.music.player.fragment.PlayerMainFragment.m> {
        private static final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment.m[] $VALUES = null;
        public static final com.apple.android.music.player.fragment.PlayerMainFragment.m COVER_ART_CONTAINER = null;
        public static final com.apple.android.music.player.fragment.PlayerMainFragment.m COVER_ART_IMAGE = null;
        public static final com.apple.android.music.player.fragment.PlayerMainFragment.m VIDEO_SURFACE = null;

        static {
                com.apple.android.music.player.fragment.PlayerMainFragment$m r0 = new com.apple.android.music.player.fragment.PlayerMainFragment$m
                java.lang.String r1 = "COVER_ART_CONTAINER"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_CONTAINER = r0
                com.apple.android.music.player.fragment.PlayerMainFragment$m r1 = new com.apple.android.music.player.fragment.PlayerMainFragment$m
                java.lang.String r2 = "COVER_ART_IMAGE"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_IMAGE = r1
                com.apple.android.music.player.fragment.PlayerMainFragment$m r2 = new com.apple.android.music.player.fragment.PlayerMainFragment$m
                java.lang.String r3 = "VIDEO_SURFACE"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.player.fragment.PlayerMainFragment.m.VIDEO_SURFACE = r2
                com.apple.android.music.player.fragment.PlayerMainFragment$m[] r0 = new com.apple.android.music.player.fragment.PlayerMainFragment.m[]{r0, r1, r2}
                com.apple.android.music.player.fragment.PlayerMainFragment.m.$VALUES = r0
                return
        }

        public m() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.player.fragment.PlayerMainFragment.m valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.player.fragment.PlayerMainFragment$m> r0 = com.apple.android.music.player.fragment.PlayerMainFragment.m.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.player.fragment.PlayerMainFragment$m r1 = (com.apple.android.music.player.fragment.PlayerMainFragment.m) r1
                return r1
        }

        public static com.apple.android.music.player.fragment.PlayerMainFragment.m[] values() {
                com.apple.android.music.player.fragment.PlayerMainFragment$m[] r0 = com.apple.android.music.player.fragment.PlayerMainFragment.m.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.player.fragment.PlayerMainFragment$m[] r0 = (com.apple.android.music.player.fragment.PlayerMainFragment.m[]) r0
                return r0
        }
    }

    static {
            java.lang.Class<com.apple.android.music.player.fragment.PlayerMainFragment> r0 = com.apple.android.music.player.fragment.PlayerMainFragment.class
            java.lang.String r1 = r0.getName()
            java.lang.String r2 = ".PLAYER_SONG_FRAGMENT_TAG"
            java.lang.String r1 = r1.concat(r2)
            com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0 = r1
            java.lang.String r1 = r0.getName()
            java.lang.String r2 = ".PLAYER_LYRICS_FRAGMENT_TAG"
            java.lang.String r1 = r1.concat(r2)
            com.apple.android.music.player.fragment.PlayerMainFragment.f46630h0 = r1
            java.lang.String r1 = r0.getName()
            java.lang.String r2 = ".PLAYER_QUEUE_FRAGMENT_TAG"
            java.lang.String r1 = r1.concat(r2)
            com.apple.android.music.player.fragment.PlayerMainFragment.f46631i0 = r1
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = ".MINI_PLAYER_VISIBILITY"
            java.lang.String r0 = r0.concat(r1)
            com.apple.android.music.player.fragment.PlayerMainFragment.f46632j0 = r0
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            com.apple.android.music.player.fragment.PlayerMainFragment.f46633k0 = r0
            return
    }

    public PlayerMainFragment() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f46655f = r0
            r1.f46657g = r0
            r1.f46658h = r0
            com.apple.android.music.player.fragment.PlayerMainFragment$k r0 = new com.apple.android.music.player.fragment.PlayerMainFragment$k
            r0.<init>(r1)
            r1.f46638T = r0
            com.apple.android.music.player.fragment.PlayerMainFragment$h r0 = new com.apple.android.music.player.fragment.PlayerMainFragment$h
            r0.<init>(r1)
            r1.f46639U = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r1.f46642X = r0
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            r1.f46648b0 = r0
            com.apple.android.music.player.fragment.PlayerMainFragment$a r0 = new com.apple.android.music.player.fragment.PlayerMainFragment$a
            r0.<init>(r1)
            r1.f46650c0 = r0
            com.apple.android.music.player.fragment.PlayerMainFragment$c r0 = new com.apple.android.music.player.fragment.PlayerMainFragment$c
            r0.<init>(r1)
            r1.f46652d0 = r0
            return
    }

    public static android.view.View f1(com.apple.android.music.player.fragment.PlayerMainFragment r5) {
            androidx.fragment.app.o r0 = r5.m1()
            if (r0 == 0) goto L41
            boolean r1 = r0 instanceof p161ha.e
            if (r1 == 0) goto L41
            ha.e r0 = (p161ha.e) r0
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r5.f46645a
            java.util.Map r0 = r0.O(r1)
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L41
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = r5.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$m r4 = com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_CONTAINER
            java.lang.String r3 = r3.g(r4)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L1a
            java.lang.Object r5 = r1.getKey()
            android.view.View r5 = (android.view.View) r5
            return r5
        L41:
            r5 = 0
            return r5
    }

    public static android.view.TextureView g1(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
            androidx.fragment.app.o r1 = r1.m1()
            if (r1 == 0) goto L11
            boolean r0 = r1 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            if (r0 == 0) goto L11
            com.apple.android.music.player.fragment.m r1 = (com.apple.android.music.player.fragment.AbstractC3918m) r1
            android.view.TextureView r1 = r1.u1()
            return r1
        L11:
            r1 = 0
            return r1
    }

    public static void h1(com.apple.android.music.player.fragment.PlayerMainFragment r15, boolean r16, p433v5.p r17) {
            r0 = r17
            q8.Z4 r1 = r15.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            float r5 = r1.getX()
            q8.Z4 r1 = r15.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            float r7 = r1.getY()
            q8.Z4 r1 = r15.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            int r8 = r1.getWidth()
            q8.Z4 r1 = r15.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            int r9 = r1.getHeight()
            q8.Z4 r1 = r15.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            float r13 = r1.getAlpha()
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            if (r16 == 0) goto L56
            int r3 = r15.f46655f
            int r4 = r15.f46657g
            com.apple.android.music.model.BaseContentItem r6 = r15.f46636M
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r10 = r15.f46640V
            float r10 = r10.getPlayerAspectRatio()
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r11 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r11 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r11}
            java.lang.String r6 = com.apple.android.music.player.g1.d(r6, r10, r11)
            if (r6 == 0) goto L4f
            boolean r6 = r15.canLoadContent()
            if (r6 == 0) goto L4f
            r6 = r1
            goto L50
        L4f:
            r6 = r2
        L50:
            r10 = r3
            r12 = r4
            r14 = r6
            r4 = r2
            r6 = r4
            goto L8c
        L56:
            q8.Z4 r3 = r15.f46651d
            androidx.constraintlayout.widget.Guideline r3 = r3.f71688Y
            float r3 = r3.getX()
            q8.Z4 r4 = r15.f46651d
            androidx.constraintlayout.widget.Guideline r4 = r4.f71689Z
            float r4 = r4.getY()
            q8.Z4 r6 = r15.f46651d
            android.view.View r6 = r6.f30564d
            android.content.res.Resources r6 = r6.getResources()
            r10 = 2131166494(0x7f07051e, float:1.7947235E38)
            int r6 = r6.getDimensionPixelSize(r10)
            q8.Z4 r10 = r15.f46651d
            android.view.View r10 = r10.f30564d
            android.content.res.Resources r10 = r10.getResources()
            r11 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r10 = r10.getBoolean(r11)
            if (r10 == 0) goto L88
            float r10 = (float) r6
            float r3 = r3 - r10
        L88:
            r14 = r2
            r10 = r6
            r12 = r10
            r6 = r3
        L8c:
            if (r0 == 0) goto Lc0
            r1 = 2
            float[] r1 = new float[r1]
            r1 = {x0100: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofFloat(r1)
            long r2 = r0.f77346c
            r1.setDuration(r2)
            android.animation.TimeInterpolator r2 = r0.f77347d
            r1.setInterpolator(r2)
            com.apple.android.music.player.fragment.n0 r2 = new com.apple.android.music.player.fragment.n0
            r3 = r15
            r11 = r9
            r9 = r8
            r8 = r4
            r4 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r8 = r9
            r9 = r11
            r1.addUpdateListener(r2)
            com.apple.android.music.player.fragment.o0 r2 = new com.apple.android.music.player.fragment.o0
            r4 = r1
            r6 = r5
            r10 = r13
            r5 = r16
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r0.a(r2)
            return
        Lc0:
            r8 = r4
            q8.Z4 r0 = r15.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            android.view.ViewOutlineProvider r0 = r0.getOutlineProvider()
            com.apple.android.music.player.fragment.PlayerMainFragment$j r0 = (com.apple.android.music.player.fragment.PlayerMainFragment.j) r0
            if (r16 == 0) goto Lce
            r1 = r2
        Lce:
            r0.f46685a = r1
            q8.Z4 r0 = r15.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            r0.invalidateOutline()
            q8.Z4 r0 = r15.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            r0.setX(r6)
            q8.Z4 r0 = r15.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            r0.setY(r8)
            q8.Z4 r0 = r15.f46651d
            android.widget.ViewSwitcher r0 = r0.f71693d0
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r0.width = r10
            r0.height = r12
            q8.Z4 r1 = r15.f46651d
            android.widget.ViewSwitcher r1 = r1.f71693d0
            r1.setLayoutParams(r0)
            q8.Z4 r15 = r15.f46651d
            android.widget.ViewSwitcher r15 = r15.f71693d0
            r15.setAlpha(r14)
            return
    }

    public final void i1() {
            r5 = this;
            com.apple.android.music.storeapi.model.BagConfig r0 = H.C1151a.b()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r5.f46645a
            if (r1 != 0) goto L3c
            if (r0 != 0) goto L3c
            gc.d r1 = p144gc.d.d()
            android.content.Context r2 = r5.getContext()
            r1.getClass()
            boolean r1 = p144gc.d.f(r2)
            if (r1 != 0) goto L1c
            goto L3c
        L1c:
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r0 = r0.d()
            androidx.lifecycle.C r1 = r5.getViewLifecycleOwner()
            androidx.lifecycle.x r1 = E.a.g(r1)
            R4.j r2 = new R4.j
            r3 = 5
            r2.<init>(r5, r3)
            Sb.m0 r3 = new Sb.m0
            r4 = 1
            r3.<init>(r5, r4)
            r0.awaitBagConfigWithTimeout(r1, r2, r3)
            return
        L3c:
            r5.j1(r0)
            return
    }

    public final void j1(com.apple.android.music.storeapi.model.BagConfig r7) {
            r6 = this;
            r0 = 1
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r6.f46645a
            if (r1 != 0) goto L16
            if (r7 == 0) goto L12
            boolean r7 = r7.isDefaultLyricsOn()
            if (r7 == 0) goto L12
            com.apple.android.music.player.fragment.PlayerMainFragment$l r7 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            r6.f46645a = r7
            goto L16
        L12:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r7 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
            r6.f46645a = r7
        L16:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r7 = r6.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            r2 = 0
            if (r7 != r1) goto L1f
            r7 = r0
            goto L20
        L1f:
            r7 = r2
        L20:
            r6.p1(r7)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.fragment.PlayerMainFragment$l> r7 = r6.f46642X
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = r6.f46645a
            r7.setValue(r3)
            androidx.fragment.app.G r7 = r6.getChildFragmentManager()
            r7.getClass()
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r7)
            com.apple.android.music.player.fragment.PlayerMainFragment$l r7 = r6.f46645a
            com.apple.android.music.common.fragment.a r7 = r7.a()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r4 = r6.f46645a
            java.lang.String r4 = r4.e()
            r5 = 2131364031(0x7f0a08bf, float:1.8347888E38)
            r3.e(r5, r7, r4)
            com.apple.android.music.player.fragment.PlayerMainFragment$g r4 = new com.apple.android.music.player.fragment.PlayerMainFragment$g
            r4.<init>(r6, r7)
            r3.f(r4)
            androidx.fragment.app.G r7 = r6.getChildFragmentManager()
            boolean r7 = r7.Q()
            if (r7 != 0) goto L5d
            r3.h(r2)
        L5d:
            r6.f46647b = r2
            lh.b r7 = p248lh.b.b()
            r7.j(r2, r6, r2)
            q8.Z4 r7 = r6.f46651d
            android.view.View r7 = r7.f30564d
            com.apple.android.music.player.fragment.r0 r3 = new com.apple.android.music.player.fragment.r0
            r3.<init>(r6)
            r7.post(r3)
            q8.Z4 r7 = r6.f46651d
            q8.V9 r7 = r7.f71690a0
            com.apple.android.music.player.NowPlayingContentView r7 = r7.f71367k0
            android.view.TextureView r7 = r7.getVideoDisplay()
            com.apple.android.music.player.fragment.s0 r3 = new com.apple.android.music.player.fragment.s0
            r3.<init>(r6)
            r7.setSurfaceTextureListener(r3)
            q8.Z4 r7 = r6.f46651d
            q8.V9 r7 = r7.f71690a0
            com.apple.android.music.player.NowPlayingContentView r7 = r7.f71367k0
            com.apple.android.music.player.PlayerTransitionImageView r7 = r7.getArtworkView()
            com.apple.android.music.player.fragment.i0 r3 = new com.apple.android.music.player.fragment.i0
            r3.<init>(r6)
            r7.setOnResourceAction(r3)
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r7 = r6.f46640V
            androidx.lifecycle.H r7 = r7.getCoverArtLiveResult()
            androidx.lifecycle.C r3 = r6.getViewLifecycleOwner()
            com.apple.android.music.player.fragment.PlayerMainFragment$11 r4 = new com.apple.android.music.player.fragment.PlayerMainFragment$11
            r4.<init>(r6)
            r7.observe(r3, r4)
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r7 = r6.f46640V
            androidx.lifecycle.H r7 = r7.getPlayerBackgroundEnabledResult()
            androidx.lifecycle.C r3 = r6.getViewLifecycleOwner()
            com.apple.android.music.player.fragment.PlayerMainFragment$12 r4 = new com.apple.android.music.player.fragment.PlayerMainFragment$12
            r4.<init>(r6)
            r7.observe(r3, r4)
            com.apple.android.music.player.fragment.j0 r7 = new com.apple.android.music.player.fragment.j0
            r7.<init>(r6)
            r6.f46656f0 = r7
            q8.Z4 r7 = r6.f46651d
            android.view.View r7 = r7.f30564d
            android.view.ViewTreeObserver r7 = r7.getViewTreeObserver()
            com.apple.android.music.player.fragment.j0 r3 = r6.f46656f0
            r7.addOnWindowFocusChangeListener(r3)
            q8.Z4 r7 = r6.f46651d
            android.view.View r7 = r7.f30564d
            Vi.J r3 = new Vi.J
            r3.<init>(r6, r0)
            p468x2.N.a(r7, r3)
            q8.Z4 r7 = r6.f46651d
            android.widget.ViewSwitcher r7 = r7.f71693d0
            android.view.View r7 = r7.getCurrentView()
            androidx.databinding.DataBinderMapperImpl r3 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r7 = androidx.databinding.ViewDataBinding.o(r7)
            q8.Xf r7 = (p338q8.Xf) r7
            android.view.TextureView r7 = r7.f71592b0
            Vi.K r3 = new Vi.K
            r3.<init>(r6, r0)
            p468x2.N.a(r7, r3)
            lh.b r7 = p248lh.b.b()
            com.apple.android.music.player.fragment.PlayerMainFragment$a r3 = r6.f46650c0
            r7.j(r2, r3, r2)
            q8.Z4 r7 = r6.f46651d
            com.apple.android.music.player.LyricsBackgroundLayerView r7 = r7.f71687X
            com.apple.android.music.player.fragment.PlayerMainFragment$l r6 = r6.f46645a
            if (r6 == r1) goto L106
            goto L107
        L106:
            r0 = r2
        L107:
            r7.setReducedEffects(r0)
            return
    }

    public final android.view.Surface k1() {
            r2 = this;
            androidx.fragment.app.o r2 = r2.m1()
            boolean r0 = r2 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            r1 = 0
            if (r0 == 0) goto L25
            com.apple.android.music.player.fragment.m r2 = (com.apple.android.music.player.fragment.AbstractC3918m) r2
            android.view.TextureView r0 = r2.u1()
            if (r0 == 0) goto L16
            android.graphics.SurfaceTexture r0 = r0.getSurfaceTexture()
            goto L17
        L16:
            r0 = r1
        L17:
            if (r0 == 0) goto L25
            android.view.Surface r1 = new android.view.Surface
            r1.<init>(r0)
            boolean r0 = r2.f46808L
            if (r0 != 0) goto L25
            r2.D1()
        L25:
            return r1
    }

    public final N8.q l1() {
            r1 = this;
            androidx.fragment.app.t r0 = r1.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r0 == 0) goto L1b
            androidx.fragment.app.t r1 = r1.getActivity()
            com.apple.android.music.common.activity.TopNavigationActivity r1 = (com.apple.android.music.common.activity.TopNavigationActivity) r1
            com.apple.android.music.common.BaseActivityFragment r1 = r1.Y0()
            if (r1 == 0) goto L15
            return r1
        L15:
            N8.b r1 = new N8.b
            r1.<init>()
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public final androidx.fragment.app.ComponentCallbacksC2867o m1() {
            r1 = this;
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L15
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r1.f46645a
            java.lang.String r1 = r1.e()
            androidx.fragment.app.o r1 = r0.E(r1)
            return r1
        L15:
            r1 = 0
            return r1
    }

    public final boolean n1() {
            r1 = this;
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r1.f46649c
            if (r1 == 0) goto L7
            int r1 = r1.f54409n0
            goto L8
        L7:
            r1 = -1
        L8:
            r0 = 3
            if (r1 != r0) goto Ld
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public final void o1() {
            r4 = this;
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = r4.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            if (r0 == r1) goto L36
            J4.x r0 = r4.getMediaBrowser()
            boolean r1 = r4.n1()
            r2 = 0
            if (r1 == 0) goto L2f
            if (r0 == 0) goto L2f
            z3.W r1 = r0.O()
            androidx.fragment.app.t r4 = r4.getActivity()
            int r3 = r1.f86692a
            if (r3 == 0) goto L2b
            int r1 = r1.f86693b
            if (r1 == 0) goto L2b
            int r0 = r0.getPlaybackState()
            r1 = 1
            if (r0 == r1) goto L2b
            r2 = r1
        L2b:
            com.apple.android.music.player.L0.R(r4, r2)
            return
        L2f:
            androidx.fragment.app.t r4 = r4.getActivity()
            com.apple.android.music.player.L0.R(r4, r2)
        L36:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r7) {
            r6 = this;
            super.onCreate(r7)
            androidx.fragment.app.t r7 = r6.requireActivity()
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.l.g(r7, r0)
            androidx.lifecycle.f0 r1 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r7.getDefaultViewModelProviderFactory()
            s3.a r7 = r7.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r7 = C3.C0993k.c(r2, r3, r1, r2, r7)
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel> r1 = com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            java.lang.String r4 = "Local and anonymous classes can not be ViewModels"
            if (r2 == 0) goto L7e
            java.lang.String r5 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r5.concat(r2)
            androidx.lifecycle.b0 r7 = r7.a(r2, r1)
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r7 = (com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel) r7
            r6.f46640V = r7
            androidx.fragment.app.t r7 = r6.requireActivity()
            kotlin.jvm.internal.l.g(r7, r0)
            androidx.lifecycle.f0 r0 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r7.getDefaultViewModelProviderFactory()
            s3.a r7 = r7.getDefaultViewModelCreationExtras()
            u3.d r7 = C3.C0993k.c(r1, r3, r0, r1, r7)
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r0 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r0 = p287ni.a.k(r0)
            java.lang.String r1 = r0.h()
            if (r1 == 0) goto L78
            java.lang.String r1 = r5.concat(r1)
            androidx.lifecycle.b0 r7 = r7.a(r1, r0)
            com.apple.android.music.common.MainActivityViewModel r7 = (com.apple.android.music.common.MainActivityViewModel) r7
            r6.f46641W = r7
            android.os.Handler r7 = new android.os.Handler
            r7.<init>()
            r6.f46643Y = r7
            com.apple.android.music.player.fragment.PlayerMainFragment$d r7 = new com.apple.android.music.player.fragment.PlayerMainFragment$d
            r7.<init>(r6)
            r6.f46644Z = r7
            return
        L78:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r4)
            throw r6
        L7e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r4)
            throw r6
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) {
            r6 = this;
            r0 = 1
            com.apple.android.music.player.fragment.PlayerMainFragment$i r1 = new com.apple.android.music.player.fragment.PlayerMainFragment$i
            r1.<init>(r6)
            r6.f46646a0 = r1
            com.apple.android.music.player.Y0 r1 = new com.apple.android.music.player.Y0
            r1.<init>()
            r6.f46634H = r1
            com.apple.android.music.player.e1 r1 = new com.apple.android.music.player.e1
            android.content.Context r2 = r6.getContext()
            com.apple.android.music.player.Y0 r3 = r6.f46634H
            r1.<init>(r2, r3)
            r6.f46662y = r1
            com.apple.android.music.player.E0 r1 = new com.apple.android.music.player.E0
            com.apple.android.music.player.e1 r2 = r6.f46662y
            r3 = 0
            r1.<init>(r3, r2)
            r6.f46661x = r1
            com.google.android.material.bottomsheet.BottomSheetBehavior r1 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r8)
            r6.f46649c = r1
            com.apple.android.music.player.E0 r1 = r6.f46661x
            r2 = 2131558993(0x7f0d0251, float:1.8743317E38)
            r4 = 0
            androidx.databinding.ViewDataBinding r7 = androidx.databinding.g.d(r7, r2, r8, r4, r1)
            q8.Z4 r7 = (p338q8.Z4) r7
            r6.f46651d = r7
            com.apple.android.music.player.e1 r8 = r6.f46662y
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r6.f46649c
            r8.f46399T = r1
            android.widget.ViewSwitcher r7 = r7.f71693d0
            r7.setClipToOutline(r0)
            q8.Z4 r7 = r6.f46651d
            android.widget.ViewSwitcher r7 = r7.f71693d0
            com.apple.android.music.player.fragment.PlayerMainFragment$e r8 = new com.apple.android.music.player.fragment.PlayerMainFragment$e
            r8.<init>(r6)
            r7.setOutlineProvider(r8)
            com.apple.android.music.player.fragment.PlayerMainFragment$f r7 = new com.apple.android.music.player.fragment.PlayerMainFragment$f
            r7.<init>(r6)
            q8.Z4 r8 = r6.f46651d
            q8.Xf r1 = r8.f71691b0
            android.view.View r1 = r1.f71590Z
            q8.Xf r8 = r8.f71692c0
            android.view.View r8 = r8.f71590Z
            android.view.View[] r8 = new android.view.View[]{r1, r8}
        L64:
            r1 = 2
            if (r4 >= r1) goto L88
            r1 = r8[r4]
            android.graphics.drawable.PaintDrawable r2 = new android.graphics.drawable.PaintDrawable
            r2.<init>()
            android.graphics.Paint r5 = r2.getPaint()
            r5.setAntiAlias(r0)
            r5.setDither(r0)
            android.graphics.drawable.shapes.RectShape r5 = new android.graphics.drawable.shapes.RectShape
            r5.<init>()
            r2.setShape(r5)
            r2.setShaderFactory(r7)
            r1.setBackground(r2)
            int r4 = r4 + r0
            goto L64
        L88:
            android.os.Handler r7 = r6.f46643Y
            com.apple.android.music.player.fragment.PlayerMainFragment$d r8 = r6.f46644Z
            r0 = 42
            r7.postDelayed(r8, r0)
            q8.Z4 r7 = r6.f46651d
            com.apple.android.music.player.Y0 r8 = r6.f46634H
            r7.s0(r8)
            q8.Z4 r7 = r6.f46651d
            com.apple.android.music.player.e1 r8 = r6.f46662y
            r7.q0(r8)
            q8.Z4 r7 = r6.f46651d
            com.apple.android.music.player.LyricsBackgroundLayerView r7 = r7.f71687X
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            r7.setViewLifecycleOwner(r8)
            android.content.res.Resources r7 = r6.getResources()
            r8 = 2131034119(0x7f050007, float:1.7678747E38)
            boolean r8 = r7.getBoolean(r8)
            if (r8 == 0) goto L13c
            q8.Z4 r8 = r6.f46651d
            androidx.lifecycle.C r0 = r6.getViewLifecycleOwner()
            r8.g0(r0)
            androidx.fragment.app.t r8 = r6.getActivity()
            boolean r8 = r8 instanceof com.apple.android.music.common.activity.PlayerActivity
            if (r8 == 0) goto Le6
            androidx.fragment.app.t r8 = r6.getActivity()
            com.apple.android.music.common.activity.PlayerActivity r8 = (com.apple.android.music.common.activity.PlayerActivity) r8
            r0 = 2131034139(0x7f05001b, float:1.7678787E38)
            boolean r7 = r7.getBoolean(r0)
            if (r7 == 0) goto Lde
            q8.Z4 r7 = r6.f46651d
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r8.f41240W0
            r7.t0(r0)
        Lde:
            q8.Z4 r7 = r6.f46651d
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r8 = r8.f41241X0
            r7.r0(r8)
            goto L13c
        Le6:
            androidx.fragment.app.t r7 = r6.getActivity()
            boolean r7 = r7 instanceof com.apple.android.music.common.MainActivity
            if (r7 == 0) goto L13c
            androidx.fragment.app.t r7 = r6.requireActivity()
            java.lang.String r8 = "owner"
            kotlin.jvm.internal.l.g(r7, r8)
            androidx.lifecycle.f0 r8 = r7.getViewModelStore()
            androidx.lifecycle.e0$c r0 = r7.getDefaultViewModelProviderFactory()
            s3.a r7 = r7.getDefaultViewModelCreationExtras()
            java.lang.String r1 = "factory"
            u3.d r7 = C3.C0993k.c(r0, r1, r8, r0, r7)
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r8 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r8 = p287ni.a.k(r8)
            java.lang.String r0 = r8.h()
            if (r0 == 0) goto L134
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.b0 r7 = r7.a(r0, r8)
            com.apple.android.music.common.MainActivityViewModel r7 = (com.apple.android.music.common.MainActivityViewModel) r7
            q8.Z4 r8 = r6.f46651d
            androidx.lifecycle.MutableLiveData r0 = r7.getLiveStatusBarHeight()
            r8.t0(r0)
            q8.Z4 r8 = r6.f46651d
            androidx.lifecycle.MutableLiveData r7 = r7.getLiveNavBarHeight()
            r8.r0(r7)
            goto L13c
        L134:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Local and anonymous classes can not be ViewModels"
            r6.<init>(r7)
            throw r6
        L13c:
            java.lang.Class<com.apple.android.music.player.fragment.PlayerMainFragment$l> r7 = com.apple.android.music.player.fragment.PlayerMainFragment.l.class
            ja.u0 r8 = p202ja.C5143u0.f60961a
            ja.I0 r8 = p202ja.I0.f60480a
            O2.e$a<java.lang.String> r8 = p202ja.C5143u0.f60969i
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r8 = p202ja.I0.b(r8)
            if (r8 == 0) goto L15a
            int r0 = r8.length()
            if (r0 != 0) goto L156
            goto L15a
        L156:
            java.lang.Enum r3 = java.lang.Enum.valueOf(r7, r8)     // Catch: java.lang.IllegalArgumentException -> L15a
        L15a:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = (com.apple.android.music.player.fragment.PlayerMainFragment.l) r3
            r6.f46645a = r3
            r6.i1()
            if (r9 == 0) goto L178
            java.lang.String r7 = com.apple.android.music.player.fragment.PlayerMainFragment.f46632j0
            boolean r8 = r9.containsKey(r7)
            if (r8 == 0) goto L178
            int r7 = r9.getInt(r7)
            q8.Z4 r8 = r6.f46651d
            q8.V9 r8 = r8.f71690a0
            androidx.constraintlayout.widget.ConstraintLayout r8 = r8.f71359c0
            r8.setVisibility(r7)
        L178:
            q8.Z4 r7 = r6.f46651d
            q8.V9 r7 = r7.f71690a0
            androidx.constraintlayout.widget.ConstraintLayout r7 = r7.f71359c0
            android.graphics.drawable.Drawable r7 = r7.getBackground()
            boolean r8 = r7 instanceof android.graphics.drawable.LayerDrawable
            if (r8 == 0) goto L18e
            android.graphics.drawable.Drawable r7 = r7.mutate()
            android.graphics.drawable.LayerDrawable r7 = (android.graphics.drawable.LayerDrawable) r7
            r6.f46653e = r7
        L18e:
            android.graphics.drawable.LayerDrawable r7 = r6.f46653e
            if (r7 == 0) goto L1a4
            com.apple.android.music.common.MainActivityViewModel r7 = r6.f46641W
            androidx.lifecycle.MutableLiveData r7 = r7.getFloatingElementColorScheme()
            androidx.lifecycle.C r8 = r6.getViewLifecycleOwner()
            com.apple.android.music.player.fragment.PlayerMainFragment$6 r9 = new com.apple.android.music.player.fragment.PlayerMainFragment$6
            r9.<init>(r6)
            r7.observe(r8, r9)
        L1a4:
            q8.Z4 r6 = r6.f46651d
            android.view.View r6 = r6.f30564d
            return r6
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            r0 = 0
            r1.f46643Y = r0
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r3 = this;
            super.onDestroyView()
            r0 = 0
            r3.f46636M = r0
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r3.f46649c
            if (r1 == 0) goto Lf
            com.apple.android.music.player.fragment.PlayerMainFragment$i r2 = r3.f46646a0
            r1.I(r2)
        Lf:
            com.apple.android.music.player.fragment.j0 r1 = r3.f46656f0
            if (r1 == 0) goto L24
            q8.Z4 r1 = r3.f46651d
            if (r1 == 0) goto L24
            android.view.View r1 = r1.f30564d
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            com.apple.android.music.player.fragment.j0 r2 = r3.f46656f0
            r1.removeOnWindowFocusChangeListener(r2)
            r3.f46656f0 = r0
        L24:
            android.os.Handler r1 = r3.f46643Y
            r1.removeCallbacksAndMessages(r0)
            q8.Z4 r1 = r3.f46651d
            q8.Xf r1 = r1.f71691b0
            android.view.TextureView r1 = r1.f71592b0
            com.apple.android.music.player.g1.b(r1)
            q8.Z4 r1 = r3.f46651d
            q8.Xf r1 = r1.f71692c0
            android.view.TextureView r1 = r1.f71592b0
            com.apple.android.music.player.g1.b(r1)
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r1 = r3.f46640V
            r1.resetPlayerSize()
            lh.b r1 = p248lh.b.b()
            r1.l(r3)
            lh.b r1 = p248lh.b.b()
            com.apple.android.music.player.fragment.PlayerMainFragment$a r2 = r3.f46650c0
            r1.l(r2)
            r1 = 0
            r3.f46647b = r1
            com.apple.android.music.player.fragment.PlayerMainFragment$b r1 = r3.f46654e0
            if (r1 == 0) goto L68
            com.apple.android.music.player.X r1 = com.apple.android.music.player.X.a()
            Z9.a r1 = r1.b()
            if (r1 == 0) goto L68
            com.apple.android.music.player.fragment.PlayerMainFragment$b r2 = r3.f46654e0
            r1.f(r2)
            r3.f46654e0 = r0
        L68:
            return
    }

    public void onEventMainThread(com.apple.android.music.eventbus.PlayerImageUpdate r2) {
            r1 = this;
            com.apple.android.music.model.BaseContentItem r2 = r1.f46636M
            if (r2 == 0) goto L15
            q8.Z4 r0 = r1.f46651d
            r0.p0(r2)
            q8.Z4 r2 = r1.f46651d
            com.apple.android.music.model.BaseContentItem r0 = r1.f46635L
            r2.o0(r0)
            q8.Z4 r1 = r1.f46651d
            r1.n()
        L15:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r3 = this;
            super.onPause()
            androidx.fragment.app.t r0 = r3.getActivity()
            r1 = 0
            com.apple.android.music.player.L0.R(r0, r1)
            boolean r0 = r3.l
            if (r0 == 0) goto L23
            r3.l = r1
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r3.f46649c
            if (r0 == 0) goto L18
            int r0 = r0.f54409n0
            goto L19
        L18:
            r0 = -1
        L19:
            r2 = 4
            if (r0 != r2) goto L1d
            r1 = 1
        L1d:
            if (r1 == 0) goto L23
            r0 = 0
            r3.u1(r0)
        L23:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r4 = this;
            q8.Z4 r0 = r4.f46651d
            if (r0 != 0) goto L6
            java.lang.String r0 = "null"
        L6:
            java.util.Objects.toString(r0)
            super.onResume()
        Lc:
            java.util.LinkedList r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f46633k0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1e
            java.lang.Object r0 = r0.remove()
            android.graphics.SurfaceTexture r0 = (android.graphics.SurfaceTexture) r0
            r0.release()
            goto Lc
        L1e:
            boolean r0 = r4.l
            if (r0 != 0) goto L4c
            q8.Z4 r0 = r4.f46651d
            q8.V9 r0 = r0.f71690a0
            com.apple.android.music.player.NowPlayingContentView r0 = r0.f71367k0
            android.view.TextureView r0 = r0.getVideoDisplay()
            android.graphics.SurfaceTexture r0 = r0.getSurfaceTexture()
            if (r0 == 0) goto L4c
            r1 = 1
            r4.l = r1
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r2 = r4.f46649c
            if (r2 == 0) goto L3c
            int r2 = r2.f54409n0
            goto L3d
        L3c:
            r2 = -1
        L3d:
            r3 = 4
            if (r2 != r3) goto L41
            goto L42
        L41:
            r1 = 0
        L42:
            if (r1 == 0) goto L4c
            android.view.Surface r1 = new android.view.Surface
            r1.<init>(r0)
            r4.u1(r1)
        L4c:
            q8.Z4 r0 = r4.f46651d
            if (r0 == 0) goto L53
            r4.t1()
        L53:
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            Z9.a r0 = r0.b()
            boolean r0 = r0.k()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            com.apple.android.music.player.X r1 = com.apple.android.music.player.X.a()
            Z9.a r1 = r1.b()
            java.lang.String r1 = r1.c()
            r4.v1(r1, r0)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            super.onSaveInstanceState(r2)
            q8.Z4 r1 = r1.f46651d
            if (r1 == 0) goto L14
            q8.V9 r1 = r1.f71690a0
            androidx.constraintlayout.widget.ConstraintLayout r1 = r1.f71359c0
            int r1 = r1.getVisibility()
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f46632j0
            r2.putInt(r0, r1)
        L14:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r1 = this;
            super.onStart()
            com.apple.android.music.player.fragment.PlayerMainFragment$k r0 = r1.f46638T
            com.apple.android.music.player.C3890e.E(r0)
            com.apple.android.music.player.fragment.PlayerMainFragment$h r0 = r1.f46639U
            com.apple.android.music.player.C3890e.F(r0)
            r1.r1()
            boolean r0 = r1.f46647b
            if (r0 == 0) goto L17
            r1.i1()
        L17:
            boolean r0 = r1.n1()
            if (r0 == 0) goto L2a
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.ADD
            q8.Z4 r1 = r1.f46651d
            android.view.View r1 = r1.f71694e0
            android.view.View[] r1 = new android.view.View[]{r1}
            com.apple.android.music.player.f1.k(r1)
        L2a:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r3 = this;
            super.onStop()
            com.apple.android.music.player.fragment.PlayerMainFragment$k r0 = r3.f46638T
            com.apple.android.music.player.C3890e.G(r0)
            com.apple.android.music.player.fragment.PlayerMainFragment$h r0 = r3.f46639U
            com.apple.android.music.player.C3890e.H(r0)
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = r3.f46645a
            if (r0 == 0) goto L32
            ja.u0 r1 = p202ja.C5143u0.f60961a
            ja.I0 r1 = p202ja.I0.f60480a
            O2.e$a<java.lang.String> r1 = p202ja.C5143u0.f60969i
            java.lang.String r2 = "key"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r0 = r0.name()
            ja.I0 r2 = p202ja.I0.f60480a
            r2.getClass()
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r2 = r2.e()
            r2.h(r1, r0)
        L32:
            q8.Z4 r3 = r3.f46651d
            android.view.View r3 = r3.f71694e0
            android.view.View[] r3 = new android.view.View[]{r3}
            com.apple.android.music.player.f1.e(r3)
            return
    }

    public final void p1(boolean r4) {
            r3 = this;
            J4.x r3 = r3.getMediaBrowser()
            if (r3 == 0) goto L1c
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_ARGUMENT_LYRICS_DISPLAYED"
            r0.putBoolean(r1, r4)
            J4.r4 r4 = new J4.r4
            java.lang.String r1 = "com.apple.android.music.playback.command.COMMAND_LYRICS_DISPLAYED"
            android.os.Bundle r2 = android.os.Bundle.EMPTY
            r4.<init>(r1, r2)
            r3.q0(r4, r0)
        L1c:
            return
    }

    public final void q1(androidx.fragment.app.ComponentCallbacksC2867o r6, java.util.ArrayList r7) {
            r5 = this;
            ha.f r0 = new ha.f
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L9:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L2e
            java.lang.Object r1 = r7.next()
            java.lang.String r1 = (java.lang.String) r1
            v5.e r2 = r0.f59118k0
            java.util.ArrayList<java.lang.String> r3 = r2.f77350g
            if (r1 == 0) goto L2b
            if (r3 != 0) goto L22
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L22:
            boolean r4 = r3.contains(r1)
            if (r4 != 0) goto L2b
            r3.add(r1)
        L2b:
            r2.f77350g = r3
            goto L9
        L2e:
            com.apple.android.music.player.fragment.p0 r7 = new com.apple.android.music.player.fragment.p0
            r7.<init>(r5)
            r0.K(r7)
            r6.setSharedElementEnterTransition(r0)
            v5.f r7 = new v5.f
            r7.<init>()
            r0 = 500(0x1f4, double:2.47E-321)
            r7.f77346c = r0
            android.view.animation.PathInterpolator r0 = com.apple.android.music.utils.G.f51111h
            r7.f77347d = r0
            com.apple.android.music.player.fragment.q0 r0 = new com.apple.android.music.player.fragment.q0
            r0.<init>(r5)
            r7.a(r0)
            r6.setEnterTransition(r7)
            return
    }

    public final void r1() {
            r9 = this;
            J4.x r0 = r9.getMediaBrowser()
            if (r0 == 0) goto Lb4
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r1 = r9.f46649c
            int r1 = r1.f54409n0
            r2 = 1
            if (r1 == r2) goto Lb4
            r3 = 2
            if (r1 == r3) goto Lb4
            com.apple.android.music.player.fragment.PlayerMainFragment$l[] r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.values()
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L17:
            if (r5 >= r3) goto L39
            r6 = r1[r5]
            androidx.fragment.app.G r7 = r9.getChildFragmentManager()
            java.lang.String r6 = r6.e()
            androidx.fragment.app.o r6 = r7.E(r6)
            boolean r7 = r6 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            if (r7 == 0) goto L36
            com.apple.android.music.player.fragment.m r6 = (com.apple.android.music.player.fragment.AbstractC3918m) r6
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r7 = r9.f46649c
            com.apple.android.music.player.e1 r8 = r6.f46816a
            r8.f46399T = r7
            r6.D1()
        L36:
            int r5 = r5 + 1
            goto L17
        L39:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r9.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            if (r1 != r3) goto L41
            r1 = r2
            goto L42
        L41:
            r1 = r4
        L42:
            r9.p1(r1)
            com.apple.android.music.player.fragment.PlayerMainFragment$k r1 = r9.f46638T
            com.apple.android.music.player.C3890e.G(r1)
            com.apple.android.music.player.C3890e.E(r1)
            com.apple.android.music.player.fragment.PlayerMainFragment$h r3 = r9.f46639U
            com.apple.android.music.player.C3890e.H(r3)
            com.apple.android.music.player.C3890e.F(r3)
            z3.y r3 = r0.i0()
            r1.onMediaMetadataChanged(r3)
            r3 = 9
            r5 = 4
            r6 = 8
            int[] r3 = new int[]{r5, r4, r6, r3}
            z3.F$b r3 = com.apple.android.music.player.f1.c(r3)
            r1.onEvents(r0, r3)
            z3.W r0 = r0.O()
            r1.onVideoSizeChanged(r0)
            r9.o1()
            boolean r0 = r9.n1()
            if (r0 != 0) goto L9f
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r9.f46649c
            if (r0 == 0) goto L83
            int r0 = r0.f54409n0
            goto L84
        L83:
            r0 = -1
        L84:
            if (r0 != r2) goto L87
            goto L9f
        L87:
            q8.Z4 r0 = r9.f46651d
            q8.V9 r0 = r0.f71690a0
            com.apple.android.music.player.NowPlayingContentView r0 = r0.f71367k0
            android.view.TextureView r0 = r0.getVideoDisplay()
            android.graphics.SurfaceTexture r0 = r0.getSurfaceTexture()
            if (r0 == 0) goto L9d
            android.view.Surface r1 = new android.view.Surface
            r1.<init>(r0)
            goto La3
        L9d:
            r1 = 0
            goto La3
        L9f:
            android.view.Surface r1 = r9.k1()
        La3:
            if (r1 == 0) goto Lb4
            boolean r0 = r1.isValid()
            if (r0 == 0) goto Lb4
            boolean r0 = r9.isResumed()
            if (r0 == 0) goto Lb4
            r9.u1(r1)
        Lb4:
            return
    }

    public final void s1(com.apple.android.music.player.fragment.PlayerMainFragment.l r35, android.os.Bundle r36) {
            r34 = this;
            r0 = r34
            r1 = r35
            r2 = r36
            java.lang.String r3 = "LyricsStatic"
            java.lang.String r4 = "LyricsSyllable"
            boolean r5 = r0.f46659j
            if (r5 != 0) goto L12
            boolean r5 = r0.f46660k
            if (r5 == 0) goto L15
        L12:
            r7 = r2
            goto L3f2
        L15:
            r5 = 1
            r0.f46660k = r5
            r0.f46659j = r5
            com.apple.android.music.player.fragment.PlayerMainFragment$i r8 = r0.f46646a0
            r8.e()
            androidx.fragment.app.G r8 = r0.getChildFragmentManager()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r9 = r0.f46645a
            java.lang.String r9 = r9.e()
            androidx.fragment.app.o r9 = r8.E(r9)
            com.apple.android.music.player.fragment.PlayerMainFragment$l r10 = r0.f46645a
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r12 = r0.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$m r13 = com.apple.android.music.player.fragment.PlayerMainFragment.m.COVER_ART_IMAGE
            java.lang.String r12 = r12.g(r13)
            r11.add(r12)
            com.apple.android.music.player.fragment.PlayerMainFragment$l r12 = r0.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$m r14 = com.apple.android.music.player.fragment.PlayerMainFragment.m.VIDEO_SURFACE
            java.lang.String r12 = r12.g(r14)
            r11.add(r12)
            com.apple.android.music.player.fragment.PlayerMainFragment$l r12 = r0.f46645a
            r15 = 0
            if (r12 != r1) goto L5e
            java.util.Objects.toString(r12)
            com.apple.android.music.player.fragment.PlayerMainFragment$l r12 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
            r0.f46645a = r12
            com.apple.android.music.player.fragment.PlayerMainFragment$l r12 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            if (r1 != r12) goto L71
            r0.p1(r15)
            goto L71
        L5e:
            java.util.Objects.toString(r1)
            r0.f46645a = r1
            com.apple.android.music.player.fragment.PlayerMainFragment$l r12 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            if (r10 == r12) goto L69
            if (r1 != r12) goto L71
        L69:
            if (r1 != r12) goto L6d
            r1 = r5
            goto L6e
        L6d:
            r1 = r15
        L6e:
            r0.p1(r1)
        L71:
            androidx.lifecycle.MutableLiveData<com.apple.android.music.player.fragment.PlayerMainFragment$l> r1 = r0.f46642X
            com.apple.android.music.player.fragment.PlayerMainFragment$l r12 = r0.f46645a
            r1.setValue(r12)
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r0.f46645a
            java.lang.String r1 = r1.e()
            androidx.fragment.app.o r1 = r8.E(r1)
            if (r2 == 0) goto L260
            java.lang.String r12 = com.apple.android.music.utils.G.f51115m
            boolean r12 = r2.getBoolean(r12, r15)
            if (r12 != 0) goto L94
            java.lang.String r12 = com.apple.android.music.utils.G.f51116n
            boolean r12 = r2.getBoolean(r12, r15)
            if (r12 == 0) goto L260
        L94:
            N8.q r12 = r0.l1()
            if (r12 == 0) goto L260
            com.apple.android.music.model.BaseContentItem r12 = r0.f46636M
            if (r12 == 0) goto L260
            com.apple.android.music.player.fragment.PlayerMainFragment$l r12 = r0.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$l r15 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            java.lang.String r16 = "static"
            java.lang.String r17 = "syllable"
            java.lang.String r18 = "timeSync"
            java.lang.String r6 = "NowPlaying"
            java.lang.String r5 = "song"
            java.lang.String r7 = "kind"
            r19 = r1
            java.lang.String r1 = "lyricsType"
            java.lang.String r20 = "LyricsTimeSync"
            r21 = 0
            if (r12 != r15) goto L17f
            if (r19 == 0) goto L178
            r12 = r19
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r12 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r12
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r12 = r12.f46560f1
            if (r12 == 0) goto Lc7
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r12 = r12.get()
            goto Lc9
        Lc7:
            r12 = r21
        Lc9:
            if (r12 == 0) goto L178
            long r22 = r12.getAdamId()
            java.lang.String r15 = java.lang.Long.toString(r22)
            com.apple.android.music.model.BaseContentItem r2 = r0.f46636M
            java.lang.String r2 = r2.getId()
            boolean r2 = r15.equals(r2)
            if (r2 == 0) goto L178
            com.apple.android.music.player.Y0 r2 = r0.f46634H
            com.apple.android.music.model.BaseContentItem r15 = r0.f46635L
            boolean r2 = com.apple.android.music.player.f1.l(r2, r12, r15)
            int r15 = p202ja.C5120i0.b()
            r22 = r2
            r2 = 2
            if (r15 == r2) goto Lfc
            r2 = 1
            if (r15 != r2) goto Lfa
            boolean r2 = p202ja.C5143u0.g()
            if (r2 == 0) goto Lfa
            goto Lfc
        Lfa:
            r2 = 0
            goto Lfd
        Lfc:
            r2 = 1
        Lfd:
            if (r22 == 0) goto L101
            r2 = r3
            goto L111
        L101:
            Dk.a r15 = r12.getAvailableTiming()
            r35 = r2
            Dk.a r2 = Dk.a.Word
            if (r15 != r2) goto L10f
            if (r35 == 0) goto L10f
            r2 = r4
            goto L111
        L10f:
            r2 = r20
        L111:
            N8.e r15 = new N8.e
            java.lang.String r12 = r12.getLanguage()
            r33 = r9
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r22)
            r22 = r8
            N8.q r8 = r0.l1()
            r15.<init>(r2, r12, r9, r8)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r8 = r15.f13258d
            r8.getClass()
            boolean r3 = r8.equals(r3)
            if (r3 != 0) goto L142
            boolean r3 = r8.equals(r4)
            if (r3 != 0) goto L13f
            r3 = r18
            goto L144
        L13f:
            r3 = r17
            goto L144
        L142:
            r3 = r16
        L144:
            r2.put(r1, r3)
            r2.put(r7, r5)
            if (r33 == 0) goto L157
            r9 = r33
            com.apple.android.music.player.fragment.m r9 = (com.apple.android.music.player.fragment.AbstractC3918m) r9
            N8.e r1 = r9.q1()
            java.lang.String r1 = r1.f13258d
            goto L159
        L157:
            r1 = r21
        L159:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r24 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r25 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.player.Y0 r3 = r0.f46634H
            boolean r3 = r3.f46303Z
            java.util.HashMap r32 = N8.e.a(r6, r1)
            r30 = 0
            java.lang.String r31 = "button"
            java.lang.String r26 = "showLyrics"
            r27 = 0
            r28 = 0
            r29 = r2
            r23 = r15
            com.apple.android.music.metrics.c.g(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            goto L266
        L178:
            r22 = r8
            r33 = r9
            r1 = 1
            goto L267
        L17f:
            r22 = r8
            r33 = r9
            com.apple.android.music.player.fragment.PlayerMainFragment$l r2 = com.apple.android.music.player.fragment.PlayerMainFragment.l.QUEUE
            if (r12 != r2) goto L1a6
            r9 = r33
            com.apple.android.music.player.fragment.m r9 = (com.apple.android.music.player.fragment.AbstractC3918m) r9
            N8.e r1 = r9.q1()
            java.lang.String r1 = r1.f13258d
            r0.l1()
            android.content.Context r2 = r0.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r5 = "showUpNext"
            r6 = 0
            r7 = 0
            r8 = 0
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
            goto L266
        L1a6:
            if (r10 != r15) goto L246
            com.apple.android.music.player.fragment.PlayerMainFragment$l r8 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
            if (r12 != r8) goto L246
            r9 = r33
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r9 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r9
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r2 = r9.f46560f1
            if (r2 == 0) goto L1b8
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r21 = r2.get()
        L1b8:
            r2 = r21
            if (r2 == 0) goto L1c5
            com.apple.android.music.player.Y0 r8 = r0.f46634H
            com.apple.android.music.model.BaseContentItem r9 = r0.f46635L
            boolean r8 = com.apple.android.music.player.f1.l(r8, r2, r9)
            goto L1c6
        L1c5:
            r8 = 1
        L1c6:
            int r9 = p202ja.C5120i0.b()
            r12 = 2
            if (r9 == r12) goto L1d9
            r12 = 1
            if (r9 != r12) goto L1d7
            boolean r9 = p202ja.C5143u0.g()
            if (r9 == 0) goto L1d7
            goto L1d9
        L1d7:
            r9 = 0
            goto L1da
        L1d9:
            r9 = 1
        L1da:
            if (r8 == 0) goto L1de
            r9 = r3
            goto L1ec
        L1de:
            Dk.a r12 = r2.getAvailableTiming()
            Dk.a r15 = Dk.a.Word
            if (r12 != r15) goto L1ea
            if (r9 == 0) goto L1ea
            r9 = r4
            goto L1ec
        L1ea:
            r9 = r20
        L1ec:
            N8.e r12 = new N8.e
            if (r2 == 0) goto L1f5
            java.lang.String r2 = r2.getLanguage()
            goto L1f9
        L1f5:
            java.lang.String r2 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsLanguage()
        L1f9:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            N8.q r15 = r0.l1()
            r12.<init>(r9, r2, r8, r15)
            java.lang.String r2 = r12.f13258d
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            r2.getClass()
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L220
            boolean r3 = r2.equals(r4)
            if (r3 != 0) goto L21d
            r3 = r18
            goto L222
        L21d:
            r3 = r17
            goto L222
        L220:
            r3 = r16
        L222:
            r8.put(r1, r3)
            r8.put(r7, r5)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r24 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r25 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.player.Y0 r1 = r0.f46634H
            boolean r1 = r1.f46303Z
            java.util.HashMap r32 = N8.e.a(r6, r2)
            r30 = 0
            java.lang.String r31 = "button"
            java.lang.String r26 = "hideLyrics"
            r27 = 0
            r28 = 0
            r29 = r8
            r23 = r12
            com.apple.android.music.metrics.c.g(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            goto L266
        L246:
            if (r10 != r2) goto L266
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.SONG
            if (r12 != r1) goto L266
            r0.l1()
            android.content.Context r2 = r0.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r5 = "hideUpNext"
            r6 = 0
            r7 = 0
            r8 = 0
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
            goto L266
        L260:
            r19 = r1
            r22 = r8
            r33 = r9
        L266:
            r1 = 0
        L267:
            com.apple.android.music.player.fragment.PlayerMainFragment$l r2 = r0.f46645a
            java.lang.String r2 = r2.g(r13)
            r11.add(r2)
            com.apple.android.music.player.fragment.PlayerMainFragment$l r2 = r0.f46645a
            java.lang.String r2 = r2.g(r14)
            r11.add(r2)
            androidx.fragment.app.a r2 = new androidx.fragment.app.a
            r3 = r22
            r2.<init>(r3)
            r12 = 1
            r2.f30993p = r12
            if (r33 == 0) goto L32e
            boolean r4 = r0.n1()
            if (r4 == 0) goto L32e
            r4 = r33
            boolean r5 = r4 instanceof p161ha.e
            if (r5 == 0) goto L32a
            r9 = r4
            ha.e r9 = (p161ha.e) r9
            com.apple.android.music.player.fragment.PlayerMainFragment$l r5 = r0.f46645a
            java.util.Map r5 = r9.O(r5)
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L2a2:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L31a
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            android.view.View r7 = (android.view.View) r7
            java.lang.Object r6 = r6.getValue()
            java.lang.String r6 = (java.lang.String) r6
            androidx.fragment.app.U r8 = androidx.fragment.app.T.f31004a
            if (r8 != 0) goto L2c2
            androidx.fragment.app.Y r8 = androidx.fragment.app.T.f31005b
            if (r8 == 0) goto L2a2
        L2c2:
            java.util.WeakHashMap<android.view.View, x2.Q> r8 = p468x2.E.f82782a
            java.lang.String r7 = x2.E.d.e(r7)
            if (r7 == 0) goto L312
            java.util.ArrayList<java.lang.String> r8 = r2.f30991n
            if (r8 != 0) goto L2dd
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r2.f30991n = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r2.f30992o = r8
            goto L2ef
        L2dd:
            java.util.ArrayList<java.lang.String> r8 = r2.f30992o
            boolean r8 = r8.contains(r6)
            java.lang.String r9 = "' has already been added to the transaction."
            if (r8 != 0) goto L306
            java.util.ArrayList<java.lang.String> r8 = r2.f30991n
            boolean r8 = r8.contains(r7)
            if (r8 != 0) goto L2fa
        L2ef:
            java.util.ArrayList<java.lang.String> r8 = r2.f30991n
            r8.add(r7)
            java.util.ArrayList<java.lang.String> r7 = r2.f30992o
            r7.add(r6)
            goto L2a2
        L2fa:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "A shared element with the source name '"
            java.lang.String r1 = F9.j.c(r1, r7, r9)
            r0.<init>(r1)
            throw r0
        L306:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "A shared element with the target name '"
            java.lang.String r1 = F9.j.c(r1, r6, r9)
            r0.<init>(r1)
            throw r0
        L312:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unique transitionNames are required for all sharedElements"
            r0.<init>(r1)
            throw r0
        L31a:
            v5.f r5 = new v5.f
            r5.<init>()
            r6 = 500(0x1f4, double:2.47E-321)
            r5.f77346c = r6
            android.view.animation.PathInterpolator r6 = com.apple.android.music.utils.G.f51111h
            r5.f77347d = r6
            r4.setExitTransition(r5)
        L32a:
            r2.l(r4)
            goto L330
        L32e:
            r4 = r33
        L330:
            java.lang.String r5 = "ARGS_METRICS_METRICS_PAGE_ID"
            if (r19 == 0) goto L374
            boolean r6 = r0.n1()
            if (r6 == 0) goto L374
            if (r36 == 0) goto L345
            android.os.Bundle r6 = r19.getArguments()
            r7 = r36
            r6.putAll(r7)
        L345:
            if (r1 == 0) goto L35f
            android.os.Bundle r1 = r19.getArguments()
            java.lang.String r6 = com.apple.android.music.utils.G.f51117o
            r12 = 1
            r1.putBoolean(r6, r12)
            if (r4 == 0) goto L35f
            r9 = r4
            com.apple.android.music.player.fragment.m r9 = (com.apple.android.music.player.fragment.AbstractC3918m) r9
            N8.e r6 = r9.q1()
            java.lang.String r6 = r6.f13258d
            r1.putString(r5, r6)
        L35f:
            r1 = r19
            if (r4 == 0) goto L366
            r0.q1(r1, r11)
        L366:
            r2.p(r1)
            com.apple.android.music.player.fragment.l0 r4 = new com.apple.android.music.player.fragment.l0
            r4.<init>(r0, r1, r10)
            r2.f(r4)
            r1 = 0
            r12 = 1
            goto L3d8
        L374:
            r7 = r36
            com.apple.android.music.player.fragment.PlayerMainFragment$l r6 = r0.f46645a
            com.apple.android.music.common.fragment.a r6 = r6.a()
            if (r7 == 0) goto L385
            android.os.Bundle r8 = r6.getArguments()
            r8.putAll(r7)
        L385:
            if (r1 == 0) goto L39f
            android.os.Bundle r1 = r6.getArguments()
            java.lang.String r7 = com.apple.android.music.utils.G.f51117o
            r12 = 1
            r1.putBoolean(r7, r12)
            if (r4 == 0) goto L39f
            r9 = r4
            com.apple.android.music.player.fragment.m r9 = (com.apple.android.music.player.fragment.AbstractC3918m) r9
            N8.e r7 = r9.q1()
            java.lang.String r7 = r7.f13258d
            r1.putString(r5, r7)
        L39f:
            if (r4 == 0) goto L3aa
            boolean r1 = r0.n1()
            if (r1 == 0) goto L3aa
            r0.q1(r6, r11)
        L3aa:
            boolean r1 = r0.n1()
            r4 = 2131364031(0x7f0a08bf, float:1.8347888E38)
            if (r1 == 0) goto L3bf
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = r0.f46645a
            java.lang.String r1 = r1.e()
            r12 = 1
            r2.d(r4, r6, r1, r12)
            r1 = 0
            goto L3d0
        L3bf:
            r1 = 0
            r12 = 1
            r2.f30993p = r1
            com.apple.android.music.player.fragment.PlayerMainFragment$l r5 = r0.f46645a
            java.lang.String r5 = r5.e()
            r2.e(r4, r6, r5)
            r0.f46659j = r1
            r0.f46660k = r1
        L3d0:
            com.apple.android.music.player.fragment.m0 r4 = new com.apple.android.music.player.fragment.m0
            r4.<init>(r0, r6, r10)
            r2.f(r4)
        L3d8:
            boolean r3 = r3.Q()
            if (r3 != 0) goto L3e1
            r2.h(r1)
        L3e1:
            q8.Z4 r2 = r0.f46651d
            com.apple.android.music.player.LyricsBackgroundLayerView r2 = r2.f71687X
            com.apple.android.music.player.fragment.PlayerMainFragment$l r0 = r0.f46645a
            com.apple.android.music.player.fragment.PlayerMainFragment$l r3 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            if (r0 == r3) goto L3ed
            r5 = r12
            goto L3ee
        L3ed:
            r5 = r1
        L3ee:
            r2.setReducedEffects(r5)
            return
        L3f2:
            if (r7 == 0) goto L413
            java.lang.String r2 = com.apple.android.music.utils.G.f51114k
            boolean r3 = r7.containsKey(r2)
            if (r3 == 0) goto L413
            r3 = 2132019086(0x7f14078e, float:1.9676497E38)
            int r2 = r7.getInt(r2)
            if (r3 != r2) goto L413
            android.os.Handler r2 = r0.f46643Y
            if (r2 == 0) goto L413
            com.apple.android.music.player.fragment.k0 r3 = new com.apple.android.music.player.fragment.k0
            r3.<init>(r0, r1, r7)
            r6 = 500(0x1f4, double:2.47E-321)
            r2.postDelayed(r3, r6)
        L413:
            return
    }

    public final void t1() {
            r7 = this;
            androidx.fragment.app.t r0 = r7.getActivity()
            java.lang.String r1 = "owner"
            kotlin.jvm.internal.l.g(r0, r1)
            androidx.lifecycle.f0 r1 = r0.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r0.getDefaultViewModelProviderFactory()
            s3.a r0 = r0.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r0 = C3.C0993k.c(r2, r3, r1, r2, r0)
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r1 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto La2
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
            boolean r1 = r0.getSharePlayConnected()
            if (r1 == 0) goto La1
            com.apple.android.music.player.X r1 = com.apple.android.music.player.X.a()
            Z9.a r1 = r1.b()
            wc.a[] r1 = r1.d()
            int r2 = r1.length
            int r2 = r1.length
            if (r2 <= 0) goto La1
            int r2 = r1.length
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r3 = r1.length
            r4 = 0
        L50:
            if (r4 >= r3) goto La1
            r5 = r1[r4]
            boolean r6 = r5.f82302e
            if (r6 == 0) goto L9e
            android.content.Context r3 = r7.getContext()
            java.lang.String r0 = r0.getRouteTypeString(r3)
            boolean r3 = r0.isEmpty()
            java.lang.String r4 = r5.f82301d
            if (r3 != 0) goto L74
            r3 = 2132019651(0x7f1409c3, float:1.9677643E38)
            java.lang.Object[] r0 = new java.lang.Object[]{r2, r4, r0}
            java.lang.String r0 = r7.getString(r3, r0)
            goto L7f
        L74:
            r0 = 2132019652(0x7f1409c4, float:1.9677645E38)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r4}
            java.lang.String r0 = r7.getString(r0, r2)
        L7f:
            q8.Z4 r2 = r7.f46651d
            q8.V9 r2 = r2.f71690a0
            r2.s0(r0)
            q8.Z4 r0 = r7.f46651d
            q8.V9 r0 = r0.f71690a0
            int r1 = r1.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r2 = 2132019103(0x7f14079f, float:1.9676531E38)
            java.lang.String r7 = r7.getString(r2, r1)
            r0.t0(r7)
            return
        L9e:
            int r4 = r4 + 1
            goto L50
        La1:
            return
        La2:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r7.<init>(r0)
            throw r7
    }

    public final void u1(android.view.Surface r1) {
            r0 = this;
            J4.x r0 = r0.getMediaBrowser()
            if (r0 == 0) goto L11
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46290b
            if (r0 == 0) goto L11
            r0.setVideoOutputSurface(r1)
        L11:
            return
    }

    public final void v1(java.lang.String r5, java.lang.Boolean r6) {
            r4 = this;
            androidx.fragment.app.t r0 = r4.getActivity()
            if (r0 == 0) goto L12b
            boolean r1 = r0.isFinishing()
            if (r1 != 0) goto L12b
            androidx.fragment.app.H r0 = r0.M()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L18
            goto L12b
        L18:
            androidx.fragment.app.t r0 = r4.requireActivity()
            java.lang.String r1 = "owner"
            kotlin.jvm.internal.l.g(r0, r1)
            androidx.lifecycle.f0 r1 = r0.getViewModelStore()
            androidx.lifecycle.e0$c r2 = r0.getDefaultViewModelProviderFactory()
            s3.a r0 = r0.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r0 = C3.C0993k.c(r2, r3, r1, r2, r0)
            java.lang.Class<com.apple.android.music.viewmodel.PlayerActivityViewModel> r1 = com.apple.android.music.viewmodel.PlayerActivityViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L123
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.viewmodel.PlayerActivityViewModel r0 = (com.apple.android.music.viewmodel.PlayerActivityViewModel) r0
            boolean r1 = r6.booleanValue()
            r0.setIsSharePlayConnected(r1)
            r0.setRouteType(r5)
            boolean r5 = r6.booleanValue()
            r6 = 0
            if (r5 == 0) goto Lc9
            com.apple.android.music.player.fragment.PlayerMainFragment$l[] r5 = com.apple.android.music.player.fragment.PlayerMainFragment.l.values()
            int r1 = r5.length
        L61:
            if (r6 >= r1) goto L94
            r2 = r5[r6]
            androidx.fragment.app.G r3 = r4.getChildFragmentManager()
            java.lang.String r2 = r2.e()
            androidx.fragment.app.o r2 = r3.E(r2)
            if (r2 != 0) goto L74
            goto L77
        L74:
            r2.toString()
        L77:
            boolean r3 = r2 instanceof com.apple.android.music.player.fragment.PlayerSongViewFragment
            if (r3 == 0) goto L84
            r2.toString()
            com.apple.android.music.player.fragment.PlayerSongViewFragment r2 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r2
            r2.j1()
            goto L94
        L84:
            boolean r3 = r2 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            if (r3 == 0) goto L91
            r2.toString()
            com.apple.android.music.player.fragment.m r2 = (com.apple.android.music.player.fragment.AbstractC3918m) r2
            r2.j1()
            goto L94
        L91:
            int r6 = r6 + 1
            goto L61
        L94:
            com.apple.android.music.player.X r5 = com.apple.android.music.player.X.a()
            Z9.a r5 = r5.b()
            com.apple.android.music.player.fragment.PlayerMainFragment$b r6 = r4.f46654e0
            if (r6 != 0) goto La2
            java.lang.String r6 = "null"
        La2:
            java.util.Objects.toString(r6)
            if (r5 != 0) goto La8
            goto Lab
        La8:
            r5.toString()
        Lab:
            com.apple.android.music.player.fragment.PlayerMainFragment$b r6 = r4.f46654e0
            if (r6 != 0) goto Lbf
            com.apple.android.music.player.fragment.PlayerMainFragment$b r6 = new com.apple.android.music.player.fragment.PlayerMainFragment$b
            r6.<init>(r4, r0)
            r4.f46654e0 = r6
            r5.a(r6)
            com.apple.android.music.player.fragment.PlayerMainFragment$b r5 = r4.f46654e0
            java.util.Objects.toString(r5)
            goto Lc5
        Lbf:
            java.util.Objects.toString(r6)
            java.util.Objects.toString(r5)
        Lc5:
            r4.t1()
            return
        Lc9:
            q8.Z4 r5 = r4.f46651d
            q8.V9 r5 = r5.f71690a0
            r0 = 0
            r5.s0(r0)
            com.apple.android.music.player.fragment.PlayerMainFragment$b r5 = r4.f46654e0
            if (r5 == 0) goto Lee
            com.apple.android.music.player.X r5 = com.apple.android.music.player.X.a()
            Z9.a r5 = r5.b()
            if (r5 == 0) goto Lee
            com.apple.android.music.player.fragment.PlayerMainFragment$b r1 = r4.f46654e0
            java.util.Objects.toString(r1)
            r5.toString()
            com.apple.android.music.player.fragment.PlayerMainFragment$b r1 = r4.f46654e0
            r5.f(r1)
            r4.f46654e0 = r0
        Lee:
            com.apple.android.music.player.fragment.PlayerMainFragment$l[] r5 = com.apple.android.music.player.fragment.PlayerMainFragment.l.values()
            int r0 = r5.length
        Lf3:
            if (r6 >= r0) goto L12b
            r1 = r5[r6]
            androidx.fragment.app.G r2 = r4.getChildFragmentManager()
            java.lang.String r1 = r1.e()
            androidx.fragment.app.o r1 = r2.E(r1)
            if (r1 != 0) goto L106
            goto L109
        L106:
            r1.toString()
        L109:
            boolean r2 = r1 instanceof com.apple.android.music.player.fragment.PlayerSongViewFragment
            if (r2 == 0) goto L113
            com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r1
            r1.B1()
            return
        L113:
            boolean r2 = r1 instanceof com.apple.android.music.player.fragment.AbstractC3918m
            if (r2 == 0) goto L120
            java.util.Objects.toString(r1)
            com.apple.android.music.player.fragment.m r1 = (com.apple.android.music.player.fragment.AbstractC3918m) r1
            r1.B1()
            return
        L120:
            int r6 = r6 + 1
            goto Lf3
        L123:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Local and anonymous classes can not be ViewModels"
            r4.<init>(r5)
            throw r4
        L12b:
            return
    }
}
