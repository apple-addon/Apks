package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomImageView extends p330q.C5736o implements com.apple.android.music.common.views.InterfaceC3539f0.a, com.apple.android.music.common.InterfaceC3450b {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.common.views.C3533c0 f40405H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p101eb.a f40406L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.common.views.C3537e0 f40407M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public java.util.ArrayList f40408Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f40409T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final int f40410U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f40411V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public L8.a f40412W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f40413a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f40414b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public com.apple.android.music.common.views.InterfaceC3539f0.a f40415c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f40416d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public i7.k.a f40417d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.drawable.Drawable f40418e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public com.apple.android.music.common.CustomImageView.a f40419e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f40420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f40421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public L8.a f40422h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f40423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.common.CustomImageView.c f40424k;
    public final android.graphics.PorterDuffColorFilter l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f40425x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f40426y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.CustomImageView.d f40427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.CustomImageView f40428b;

        public a(com.apple.android.music.common.CustomImageView r1, com.apple.android.music.common.CustomImageView.d r2) {
                r0 = this;
                r0.<init>()
                r0.f40428b = r1
                r0.f40427a = r2
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r3 = this;
                com.apple.android.music.common.CustomImageView r0 = r3.f40428b
                android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
                boolean r2 = r1.isAlive()
                if (r2 == 0) goto Lf
                r1.removeOnGlobalLayoutListener(r3)
            Lf:
                r1 = 0
                r0.f40419e0 = r1
                com.apple.android.music.common.CustomImageView$d r3 = r3.f40427a
                com.apple.android.music.common.CustomImageView.j(r0, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40429a = null;

        static {
                com.apple.android.music.common.CustomImageView$d[] r0 = com.apple.android.music.common.CustomImageView.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.CustomImageView.b.f40429a = r0
                com.apple.android.music.common.CustomImageView$d r1 = com.apple.android.music.common.CustomImageView.d.POSITIVE_Y_BY_VIEW_HEIGHT     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends p037bd.b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f40430k;
        public final /* synthetic */ com.apple.android.music.common.CustomImageView l;

        public c(com.apple.android.music.common.CustomImageView r1, com.apple.android.music.common.CustomImageView r2) {
                r0 = this;
                r0.l = r1
                r0.<init>(r2)
                return
        }

        @Override // p037bd.f, p037bd.i
        public final void d(java.lang.Object r2) {
                r1 = this;
                android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
                r1.j(r2)
                boolean r0 = r2 instanceof android.graphics.drawable.Animatable
                if (r0 == 0) goto L12
                r0 = r2
                android.graphics.drawable.Animatable r0 = (android.graphics.drawable.Animatable) r0
                r1.f35881j = r0
                r0.start()
                goto L15
            L12:
                r0 = 0
                r1.f35881j = r0
            L15:
                com.apple.android.music.common.CustomImageView r1 = r1.l
                com.apple.android.music.common.views.f0$a r1 = r1.f40415c0
                if (r1 == 0) goto L1e
                r1.d(r2)
            L1e:
                return
        }

        @Override // p037bd.f, p037bd.k, p037bd.a, p037bd.i
        public final void g(android.graphics.drawable.Drawable r1) {
                r0 = this;
                super.g(r1)
                com.apple.android.music.common.CustomImageView r0 = r0.l
                com.apple.android.music.common.views.c0 r1 = r0.f40405H
                if (r1 == 0) goto Lc
                r1.e()
            Lc:
                r1 = 0
                com.apple.android.music.common.CustomImageView.i(r0, r1)
                r0.l()
                return
        }

        @Override // p037bd.f, p037bd.a, p037bd.i
        public void i(android.graphics.drawable.Drawable r3) {
                r2 = this;
                com.apple.android.music.common.CustomImageView r0 = r2.l
                if (r3 == 0) goto La
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY
                r0.setScaleType(r1)
                goto L13
            La:
                boolean r1 = r2.f40430k
                if (r1 == 0) goto L13
                r1 = 8
                r0.setVisibility(r1)
            L13:
                r0.e()
                super.i(r3)
                return
        }

        @Override // p037bd.b, p037bd.f
        public /* bridge */ /* synthetic */ void j(android.graphics.Bitmap r1) {
                r0 = this;
                android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                r0.l(r1)
                return
        }

        @Override // p037bd.b
        public void l(android.graphics.Bitmap r1) {
                r0 = this;
                com.apple.android.music.common.CustomImageView r0 = r0.l
                com.apple.android.music.common.CustomImageView.i(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<com.apple.android.music.common.CustomImageView.d> {
        private static final /* synthetic */ com.apple.android.music.common.CustomImageView.d[] $VALUES = null;
        public static final com.apple.android.music.common.CustomImageView.d POSITIVE_Y_BY_VIEW_HEIGHT = null;

        static {
                com.apple.android.music.common.CustomImageView$d r0 = new com.apple.android.music.common.CustomImageView$d
                java.lang.String r1 = "POSITIVE_Y_BY_VIEW_HEIGHT"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.common.CustomImageView.d.POSITIVE_Y_BY_VIEW_HEIGHT = r0
                com.apple.android.music.common.CustomImageView$d[] r0 = new com.apple.android.music.common.CustomImageView.d[]{r0}
                com.apple.android.music.common.CustomImageView.d.$VALUES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.common.CustomImageView.d valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.CustomImageView$d> r0 = com.apple.android.music.common.CustomImageView.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.CustomImageView$d r1 = (com.apple.android.music.common.CustomImageView.d) r1
                return r1
        }

        public static com.apple.android.music.common.CustomImageView.d[] values() {
                com.apple.android.music.common.CustomImageView$d[] r0 = com.apple.android.music.common.CustomImageView.d.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.CustomImageView$d[] r0 = (com.apple.android.music.common.CustomImageView.d[]) r0
                return r0
        }
    }

    public CustomImageView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public CustomImageView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CustomImageView(android.content.Context r6, android.util.AttributeSet r7, int r8) {
            r5 = this;
            r5.<init>(r6, r7, r8)
            r0 = 1065353216(0x3f800000, float:1.0)
            r5.f40416d = r0
            r1 = 1
            r5.f40421g = r1
            r2 = 0
            r5.f40423j = r2
            r5.f40425x = r1
            r5.f40411V = r1
            android.content.res.Resources$Theme r3 = r6.getTheme()
            int[] r4 = com.apple.android.music.P0.f38141e
            android.content.res.TypedArray r7 = r3.obtainStyledAttributes(r7, r4, r8, r2)
            float r8 = r7.getFloat(r2, r0)
            r5.f40416d = r8
            r8 = 5
            boolean r8 = r7.getBoolean(r8, r1)
            r5.f40425x = r8
            r8 = 9
            boolean r8 = r7.getBoolean(r8, r2)
            r5.f40426y = r8
            boolean r8 = r7.getBoolean(r1, r2)
            r5.f40423j = r8
            r8 = 6
            boolean r8 = r7.getBoolean(r8, r1)
            r5.f40421g = r8
            r0 = 7
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r0 = r7.getDimension(r0, r3)
            r5.f40414b0 = r0
            r0 = 2131100653(0x7f0603ed, float:1.7813694E38)
            int r6 = r6.getColor(r0)
            r0 = 8
            int r6 = r7.getColor(r0, r6)
            r5.f40410U = r6
            android.graphics.PorterDuffColorFilter r6 = new android.graphics.PorterDuffColorFilter
            android.content.res.Resources r0 = r5.getResources()
            r3 = 2131100688(0x7f060410, float:1.7813765E38)
            int r0 = r0.getColor(r3)
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r6.<init>(r0, r3)
            r5.l = r6
            r6 = 4
            int r6 = r7.getInteger(r6, r2)
            r5.f40409T = r6
            com.apple.android.music.common.CustomImageView$c r6 = r5.getImageViewTarget()
            r5.f40424k = r6
            r6 = 3
            boolean r6 = r7.getBoolean(r6, r2)
            if (r6 == 0) goto L81
            com.apple.android.music.common.CustomImageView$c r6 = r5.f40424k
            r6.f40430k = r1
        L81:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.f40408Q = r6
            android.content.res.Resources r6 = r5.getResources()
            r0 = 2131099694(0x7f06002e, float:1.7811748E38)
            int r6 = r6.getColor(r0)
            r5.f40413a0 = r6
            r5.f40420f = r1
            r7.recycle()
            android.graphics.drawable.Drawable r6 = r5.getBackground()
            if (r6 != 0) goto La5
            if (r8 == 0) goto La5
            r5.l()
        La5:
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.common.CustomImageView r0, android.graphics.Bitmap r1) {
            r0.setBitmap(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.common.CustomImageView r0, com.apple.android.music.common.CustomImageView.d r1) {
            r0.setTranslationStyleInternal(r1)
            return
    }

    private void setBitmap(android.graphics.Bitmap r4) {
            r3 = this;
            if (r4 != 0) goto L7
            r4 = 0
            super.setImageDrawable(r4)
            return
        L7:
            boolean r0 = r3.f40421g
            if (r0 == 0) goto L64
            L8.a r0 = r3.f40422h
            if (r0 != 0) goto L2d
            L8.a r0 = new L8.a
            android.content.res.Resources r1 = r3.getResources()
            boolean r2 = r3.f40423j
            r0.<init>(r4, r1, r2)
            r3.f40422h = r0
            float r4 = r3.f40414b0
            r1 = 0
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L55
            boolean r1 = r0.f11637k
            if (r1 != 0) goto L55
            r0.f11636j = r4
            r0.invalidateSelf()
            goto L55
        L2d:
            boolean r1 = r3.f40423j
            boolean r2 = r0.f11637k
            if (r2 == r1) goto L4d
            r0.f11637k = r1
            if (r1 == 0) goto L46
            int r1 = r0.f11629c
            int r2 = r0.f11630d
            int r1 = java.lang.Math.min(r1, r2)
            float r1 = (float) r1
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r0.f11636j = r1
            goto L4a
        L46:
            float r1 = r0.f11635i
            r0.f11636j = r1
        L4a:
            r0.invalidateSelf()
        L4d:
            L8.a r0 = r3.f40422h
            r0.getClass()
            r0.a(r4)
        L55:
            L8.a r4 = r3.f40422h
            int r0 = r3.f40410U
            android.graphics.Paint r4 = r4.f11634h
            r4.setColor(r0)
            L8.a r4 = r3.f40422h
            super.setImageDrawable(r4)
            return
        L64:
            android.graphics.drawable.BitmapDrawable r0 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r1 = r3.getResources()
            r0.<init>(r1, r4)
            super.setImageDrawable(r0)
            return
    }

    private void setTranslationStyleInternal(com.apple.android.music.common.CustomImageView.d r2) {
            r1 = this;
            int[] r0 = com.apple.android.music.common.CustomImageView.b.f40429a
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            if (r2 == r0) goto Lc
            return
        Lc:
            int r2 = r1.getHeight()
            float r2 = (float) r2
            r1.setTranslationY(r2)
            return
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void c() {
            r0 = this;
            com.apple.android.music.common.views.f0$a r0 = r0.f40415c0
            if (r0 == 0) goto L7
            r0.c()
        L7:
            return
    }

    @Override // com.apple.android.music.common.views.InterfaceC3539f0.a
    public final void d(android.graphics.Bitmap r1) {
            r0 = this;
            r0.setBitmap(r1)
            com.apple.android.music.common.views.f0$a r0 = r0.f40415c0
            if (r0 == 0) goto La
            r0.d(r1)
        La:
            return
    }

    @Override // p330q.C5736o, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
            r1 = this;
            super.drawableStateChanged()
            android.graphics.drawable.Drawable r0 = r1.getDrawable()
            if (r0 == 0) goto L24
            boolean r0 = r1.isPressed()
            if (r0 == 0) goto L1d
            boolean r0 = r1.f40426y
            if (r0 != 0) goto L1d
            android.graphics.drawable.Drawable r0 = r1.getDrawable()
            android.graphics.PorterDuffColorFilter r1 = r1.l
            r0.setColorFilter(r1)
            return
        L1d:
            android.graphics.drawable.Drawable r1 = r1.getDrawable()
            r1.clearColorFilter()
        L24:
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void e() {
            r4 = this;
            int r0 = r4.f40409T
            if (r0 == 0) goto L69
            boolean r0 = r4.f40411V
            if (r0 == 0) goto L69
            android.content.Context r0 = r4.getContext()
            int r1 = r4.f40409T
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            if (r0 == 0) goto L69
            boolean r1 = r0 instanceof android.graphics.drawable.BitmapDrawable
            if (r1 == 0) goto L63
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r0 = r0.getBitmap()
            boolean r1 = r4.f40421g
            if (r1 == 0) goto L56
            L8.a r1 = r4.f40412W
            if (r1 != 0) goto L44
            L8.a r1 = new L8.a
            android.content.res.Resources r2 = r4.getResources()
            boolean r3 = r4.f40423j
            r1.<init>(r0, r2, r3)
            r4.f40412W = r1
            float r0 = r4.f40414b0
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L47
            boolean r2 = r1.f11637k
            if (r2 != 0) goto L47
            r1.f11636j = r0
            r1.invalidateSelf()
            goto L47
        L44:
            r1.a(r0)
        L47:
            L8.a r0 = r4.f40412W
            int r1 = r4.f40410U
            android.graphics.Paint r0 = r0.f11634h
            r0.setColor(r1)
            L8.a r0 = r4.f40412W
            r4.setBackgroundDrawable(r0)
            goto L66
        L56:
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r2 = r4.getResources()
            r1.<init>(r2, r0)
            r4.setBackgroundDrawable(r1)
            goto L66
        L63:
            r4.setBackgroundDrawable(r0)
        L66:
            r0 = 0
            r4.f40411V = r0
        L69:
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void f(p015ad.h r3, p199j7.a r4, java.lang.String r5, java.lang.String r6) {
            r2 = this;
            i7.e$c r0 = new i7.e$c
            com.apple.android.music.common.CustomImageView$c r1 = r2.f40424k
            r0.<init>(r5, r2, r1)
            r0.f59703d = r3
            r0.f59704e = r4
            r0.f59709j = r6
            p179i7.e.f(r0)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void g(p015ad.h r5, java.lang.String... r6) {
            r4 = this;
            if (r6 == 0) goto L2b
            int r0 = r6.length
            if (r0 != 0) goto L6
            goto L2b
        L6:
            r0 = 0
            r1 = r0
            r2 = r1
        L9:
            int r3 = r6.length
            if (r1 >= r3) goto L15
            r3 = r6[r1]
            if (r3 == 0) goto L12
            int r2 = r2 + 1
        L12:
            int r1 = r1 + 1
            goto L9
        L15:
            r4.l()
            r1 = 4
            if (r2 >= r1) goto L22
            r6 = r6[r0]
            r0 = 0
            r4.h(r5, r0, r6)
            return
        L22:
            com.apple.android.music.common.H r0 = new com.apple.android.music.common.H
            r0.<init>(r4, r5, r6)
            p179i7.e.d(r4, r0)
            return
        L2b:
            r4.e()
            return
    }

    public int getBackgroundColor() {
            r0 = this;
            int r0 = r0.f40413a0
            return r0
    }

    public com.apple.android.music.common.views.InterfaceC3539f0 getFourUpLayer() {
            r1 = this;
            com.apple.android.music.common.views.c0 r0 = r1.f40405H
            if (r0 != 0) goto Lb
            com.apple.android.music.common.views.c0 r0 = new com.apple.android.music.common.views.c0
            r0.<init>(r1)
            r1.f40405H = r0
        Lb:
            com.apple.android.music.common.views.c0 r1 = r1.f40405H
            return r1
    }

    public com.apple.android.music.common.CustomImageView.c getImageViewTarget() {
            r1 = this;
            com.apple.android.music.common.CustomImageView$c r0 = r1.f40424k
            if (r0 != 0) goto Lb
            com.apple.android.music.common.CustomImageView$c r0 = new com.apple.android.music.common.CustomImageView$c
            r0.<init>(r1, r1)
            r1.f40424k = r0
        Lb:
            com.apple.android.music.common.CustomImageView$c r1 = r1.f40424k
            return r1
    }

    public float getRadius() {
            r0 = this;
            L8.a r0 = r0.f40422h
            if (r0 == 0) goto L7
            float r0 = r0.f11636j
            return r0
        L7:
            r0 = 0
            return r0
    }

    public float getRoundedCornerRadius() {
            r0 = this;
            float r0 = r0.f40414b0
            return r0
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void h(p015ad.h r3, p199j7.a r4, java.lang.String r5) {
            r2 = this;
            i7.e$c r0 = new i7.e$c
            com.apple.android.music.common.CustomImageView$c r1 = r2.f40424k
            r0.<init>(r5, r2, r1)
            r0.f59703d = r3
            r0.f59704e = r4
            p179i7.e.f(r0)
            return
    }

    public final void k() {
            r3 = this;
            android.content.Context r0 = r3.getContext()
            if (r0 == 0) goto L2f
            android.content.Context r0 = r3.getContext()
            com.bumptech.glide.l r0 = com.bumptech.glide.c.d(r0)
            com.apple.android.music.common.CustomImageView$c r1 = r3.getImageViewTarget()
            r0.n(r1)
            com.apple.android.music.common.views.f0 r0 = r3.getFourUpLayer()
            com.apple.android.music.common.views.c0 r0 = (com.apple.android.music.common.views.C3533c0) r0
            r0.e()
            com.apple.android.music.common.views.e0 r0 = r3.f40407M
            r1 = 0
            if (r0 == 0) goto L2a
            java.util.ArrayList r2 = r3.f40408Q
            r2.remove(r0)
            r3.f40407M = r1
        L2a:
            p179i7.k.a(r3)
            r3.f40417d0 = r1
        L2f:
            return
    }

    public final void l() {
            r3 = this;
            boolean r0 = r3.f40420f
            if (r0 == 0) goto L37
            boolean r0 = r3.f40423j
            if (r0 == 0) goto Lc
            r0 = 2131231602(0x7f080372, float:1.807929E38)
            goto Lf
        Lc:
            r0 = 2131231603(0x7f080373, float:1.8079292E38)
        Lf:
            android.content.Context r1 = r3.getContext()
            android.graphics.drawable.Drawable r0 = r1.getDrawable(r0)
            android.graphics.drawable.Drawable r0 = r0.mutate()
            r3.f40418e = r0
            boolean r1 = r0 instanceof android.graphics.drawable.GradientDrawable
            if (r1 == 0) goto L32
            android.graphics.drawable.GradientDrawable r0 = (android.graphics.drawable.GradientDrawable) r0
            int r1 = r3.f40413a0
            r0.setColor(r1)
            r1 = 0
            float r2 = r3.f40414b0
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 <= 0) goto L32
            r0.setCornerRadius(r2)
        L32:
            android.graphics.drawable.Drawable r0 = r3.f40418e
            r3.setBackground(r0)
        L37:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            i7.k$a r0 = r2.f40417d0
            if (r0 == 0) goto L20
            r0 = 2131364699(0x7f0a0b5b, float:1.8349242E38)
            java.lang.Object r0 = r2.getTag(r0)
            boolean r1 = r0 instanceof p179i7.k
            if (r1 == 0) goto L1d
            i7.k r0 = (p179i7.k) r0
            i7.k$a r1 = r0.f59720b
            if (r1 == 0) goto L19
            goto L1d
        L19:
            i7.k$a r1 = r2.f40417d0
            r0.f59720b = r1
        L1d:
            r0 = 0
            r2.f40417d0 = r0
        L20:
            java.util.ArrayList r0 = r2.f40408Q
            if (r0 != 0) goto L2b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f40408Q = r0
        L2b:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
            r3 = this;
            super.onDetachedFromWindow()
            com.apple.android.music.common.CustomImageView$c r0 = r3.getImageViewTarget()
            bd.j r1 = r0.f35887d
            if (r1 == 0) goto Lc
            goto L16
        Lc:
            bd.j r1 = new bd.j
            r1.<init>(r0)
            r0.f35887d = r1
            r0.c()
        L16:
            i7.k$a r0 = p179i7.k.a(r3)
            if (r0 == 0) goto L25
            r1 = r0
            i7.e$b r1 = (i7.e.b) r1
            boolean r1 = r1.f59698a
            if (r1 == 0) goto L25
            r3.f40417d0 = r0
        L25:
            com.apple.android.music.common.CustomImageView$a r0 = r3.f40419e0
            r1 = 0
            if (r0 == 0) goto L3b
            android.view.ViewTreeObserver r0 = r3.getViewTreeObserver()
            boolean r2 = r0.isAlive()
            if (r2 == 0) goto L39
            com.apple.android.music.common.CustomImageView$a r2 = r3.f40419e0
            r0.removeOnGlobalLayoutListener(r2)
        L39:
            r3.f40419e0 = r1
        L3b:
            com.apple.android.music.common.views.c0 r0 = r3.f40405H
            if (r0 == 0) goto L44
            r0.e()
            r3.f40405H = r1
        L44:
            eb.a r0 = r3.f40406L
            if (r0 == 0) goto L4a
            r3.f40406L = r1
        L4a:
            com.apple.android.music.common.views.e0 r0 = r3.f40407M
            if (r0 == 0) goto L50
            r3.f40407M = r1
        L50:
            java.util.ArrayList r0 = r3.f40408Q
            if (r0 == 0) goto L57
            r0.clear()
        L57:
            r3.f40415c0 = r1
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(android.graphics.Canvas r3) {
            r2 = this;
            android.graphics.drawable.Drawable r0 = r2.getDrawable()
            boolean r1 = r0 instanceof android.graphics.drawable.BitmapDrawable
            if (r1 == 0) goto L17
            android.graphics.drawable.BitmapDrawable r0 = (android.graphics.drawable.BitmapDrawable) r0
            android.graphics.Bitmap r0 = r0.getBitmap()
            if (r0 == 0) goto L17
            boolean r0 = r0.isRecycled()
            if (r0 == 0) goto L17
            goto L36
        L17:
            super.onDraw(r3)
            java.util.ArrayList r2 = r2.f40408Q
            java.util.Iterator r2 = r2.iterator()
        L20:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r0 = r2.next()
            com.apple.android.music.common.views.f0 r0 = (com.apple.android.music.common.views.InterfaceC3539f0) r0
            boolean r1 = r0.c()
            if (r1 == 0) goto L20
            r0.a(r3)
            goto L20
        L36:
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            java.util.ArrayList r1 = r0.f40408Q
            java.util.Iterator r1 = r1.iterator()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L21
            java.lang.Object r2 = r1.next()
            com.apple.android.music.common.views.f0 r2 = (com.apple.android.music.common.views.InterfaceC3539f0) r2
            int r3 = r0.getWidth()
            int r4 = r0.getHeight()
            r2.d(r3, r4)
            goto L9
        L21:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.f40425x
            if (r0 != 0) goto L8
            super.onMeasure(r2, r3)
            return
        L8:
            float r0 = r1.f40416d
            android.util.Pair r2 = W7.e.a(r0, r2, r3)
            java.lang.Object r3 = r2.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            super.onMeasure(r3, r2)
            return
    }

    public void setAspectRatio(float r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L18
            float r0 = r2.f40416d
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 > 0) goto Lf
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L18
        Lf:
            r2.f40416d = r3
            r3 = 0
            r2.setBottom(r3)
            r2.requestLayout()
        L18:
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setBackgroundColor(java.lang.String r1) {
            r0 = this;
            int r1 = com.apple.android.music.utils.F.o(r1)
            r0.f40413a0 = r1
            android.graphics.drawable.Drawable r1 = r0.f40418e
            if (r1 == 0) goto Ld
            r0.l()
        Ld:
            return
    }

    public void setBadgeContentItem(com.apple.android.music.model.CollectionItemView r4) {
            r3 = this;
            eb.a r0 = r3.f40406L
            if (r0 != 0) goto L10
            eb.a r0 = new eb.a
            r0.<init>(r3)
            r3.f40406L = r0
            java.util.ArrayList r1 = r3.f40408Q
            r1.add(r0)
        L10:
            eb.a r0 = r3.f40406L
            android.content.Context r1 = r3.getContext()
            int r2 = r3.getWidth()
            int r3 = r3.getHeight()
            r0.e(r2, r3, r1, r4)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setCircularImage(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L15
            float r2 = r1.f40416d
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L15
            r2 = 1
            r1.f40423j = r2
            android.graphics.drawable.Drawable r2 = r1.f40418e
            if (r2 == 0) goto L18
            r1.l()
            goto L18
        L15:
            r2 = 0
            r1.f40423j = r2
        L18:
            r1.invalidate()
            return
    }

    public void setDefaultBackgroundVisible(boolean r2) {
            r1 = this;
            r1.f40420f = r2
            android.graphics.drawable.Drawable r0 = r1.getBackground()
            if (r2 == 0) goto L10
            android.graphics.drawable.Drawable r2 = r1.f40418e
            if (r0 == r2) goto L1a
            r1.l()
            return
        L10:
            if (r0 == 0) goto L1a
            android.graphics.drawable.Drawable r2 = r1.f40418e
            if (r0 != r2) goto L1a
            r2 = 0
            r1.setBackground(r2)
        L1a:
            return
    }

    public void setExtraImageLoadCallback(com.apple.android.music.common.views.InterfaceC3539f0.a r1) {
            r0 = this;
            r0.f40415c0 = r1
            return
    }

    public void setGradientMask(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L2c
            com.apple.android.music.common.views.e0 r3 = r2.f40407M
            if (r3 != 0) goto L2c
            com.apple.android.music.common.views.e0 r3 = new com.apple.android.music.common.views.e0
            r3.<init>(r2)
            r2.f40407M = r3
            android.content.Context r0 = r2.getContext()
            r2.getWidth()
            r2.getHeight()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131165285(0x7f070065, float:1.7944783E38)
            int r0 = r0.getDimensionPixelSize(r1)
            r3.f42582f = r0
            java.util.ArrayList r3 = r2.f40408Q
            r0 = 0
            com.apple.android.music.common.views.e0 r2 = r2.f40407M
            r3.add(r0, r2)
        L2c:
            return
    }

    @Override // p330q.C5736o, android.widget.ImageView, com.apple.android.music.common.InterfaceC3450b
    public void setImageDrawable(android.graphics.drawable.Drawable r2) {
            r1 = this;
            boolean r0 = r2 instanceof android.graphics.drawable.BitmapDrawable
            if (r0 == 0) goto Le
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            android.graphics.Bitmap r2 = r2.getBitmap()
            r1.setBitmap(r2)
            return
        Le:
            super.setImageDrawable(r2)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setPlaceholderId(int r2) {
            r1 = this;
            int r0 = r1.f40409T
            if (r0 == r2) goto L9
            r1.f40409T = r2
            r2 = 1
            r1.f40411V = r2
        L9:
            return
    }

    public void setSmallBadgeSize(boolean r2) {
            r1 = this;
            eb.a r1 = r1.f40406L
            if (r1 == 0) goto L3b
            android.content.Context r2 = r1.f57207h
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131166644(0x7f0705b4, float:1.794754E38)
            int r2 = r2.getDimensionPixelSize(r0)
            r1.f57203d = r2
            android.content.Context r2 = r1.f57207h
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131166645(0x7f0705b5, float:1.7947541E38)
            int r2 = r2.getDimensionPixelSize(r0)
            r1.f57205f = r2
            android.content.Context r2 = r1.f57207h
            android.content.res.Resources r2 = r2.getResources()
            r0 = 2131166632(0x7f0705a8, float:1.7947515E38)
            int r2 = r2.getDimensionPixelSize(r0)
            int r0 = r1.f57203d
            int r2 = r2 + r0
            r1.f57204e = r2
            com.apple.android.music.model.CollectionItemView r2 = r1.f57208i
            if (r2 == 0) goto L3b
            r1.f(r2)
        L3b:
            return
    }

    public void setSuppressClickState(boolean r1) {
            r0 = this;
            r0.f40426y = r1
            return
    }

    public void setTranslationStyle(com.apple.android.music.common.CustomImageView.d r3) {
            r2 = this;
            int r0 = r2.getWidth()
            if (r0 == 0) goto L11
            int r0 = r2.getHeight()
            if (r0 != 0) goto Ld
            goto L11
        Ld:
            r2.setTranslationStyleInternal(r3)
            return
        L11:
            com.apple.android.music.common.CustomImageView$a r0 = r2.f40419e0
            if (r0 == 0) goto L27
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            boolean r1 = r0.isAlive()
            if (r1 == 0) goto L24
            com.apple.android.music.common.CustomImageView$a r1 = r2.f40419e0
            r0.removeOnGlobalLayoutListener(r1)
        L24:
            r0 = 0
            r2.f40419e0 = r0
        L27:
            com.apple.android.music.common.CustomImageView$a r0 = new com.apple.android.music.common.CustomImageView$a
            r0.<init>(r2, r3)
            r2.f40419e0 = r0
            android.view.ViewTreeObserver r3 = r2.getViewTreeObserver()
            com.apple.android.music.common.CustomImageView$a r2 = r2.f40419e0
            r3.addOnGlobalLayoutListener(r2)
            return
    }
}
