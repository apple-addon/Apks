package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.player.g1 f46926a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[] f46927b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final android.graphics.Paint f46928c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final android.graphics.Paint f46929d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final android.graphics.Canvas f46930e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final android.graphics.Matrix f46931f = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46932a = null;

        static {
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.player.g1.a.f46932a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.graphics.drawable.ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f46933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.view.View f46934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ android.view.TextureView f46935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.graphics.Bitmap f46936d;

        public b(android.view.View r1, android.view.TextureView r2, android.graphics.Bitmap r3) {
                r0 = this;
                r0.f46934b = r1
                r0.f46935c = r2
                r0.f46936d = r3
                r0.<init>()
                r1 = 0
                r2 = -1
                int[] r1 = new int[]{r1, r1, r2}
                r0.f46933a = r1
                return
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final android.graphics.Shader resize(int r14, int r15) {
                r13 = this;
                android.view.View r0 = r13.f46934b
                float r1 = r0.getY()
                android.view.TextureView r2 = r13.f46935c
                float r3 = r2.getY()
                int r2 = r2.getHeight()
                float r2 = (float) r2
                float r3 = r3 + r2
                float r3 = r3 - r1
                r1 = 1056964608(0x3f000000, float:0.5)
                float r1 = r1 * r3
                r2 = 1073741824(0x40000000, float:2.0)
                float r4 = r1 / r2
                int r0 = r0.getWidth()
                float r0 = (float) r0
                double r5 = (double) r0
                r0 = 2
                double r7 = (double) r0
                double r5 = java.lang.Math.pow(r5, r7)
                float r5 = (float) r5
                r6 = 8
                float r6 = (float) r6
                float r5 = r5 / r6
                float r5 = r5 / r1
                float r5 = r5 + r4
                float r4 = r3 - r1
                float r9 = r4 + r5
                float r4 = r5 / r9
                r6 = 3
                float[] r11 = new float[r6]
                r6 = 0
                r7 = 0
                r11[r7] = r6
                r6 = 1
                r11[r6] = r4
                r4 = 1065353216(0x3f800000, float:1.0)
                r11[r0] = r4
                android.graphics.BitmapShader r4 = new android.graphics.BitmapShader
                android.graphics.Shader$TileMode r12 = android.graphics.Shader.TileMode.CLAMP
                android.graphics.Shader$TileMode r6 = android.graphics.Shader.TileMode.MIRROR
                android.graphics.Bitmap r7 = r13.f46936d
                r4.<init>(r7, r12, r6)
                int r6 = android.os.Build.VERSION.SDK_INT
                r8 = 33
                if (r6 < r8) goto L55
                Kf.m.b(r4)
            L55:
                android.graphics.Matrix r6 = com.apple.android.music.player.g1.f46931f
                r6.reset()
                float r14 = (float) r14
                r8 = 1067450368(0x3fa00000, float:1.25)
                float r8 = r8 * r14
                int r10 = r7.getWidth()
                float r10 = (float) r10
                float r8 = r8 / r10
                float r15 = (float) r15
                int r7 = r7.getHeight()
                float r7 = (float) r7
                float r7 = r15 / r7
                r6.setScale(r8, r7)
                r7 = -1098907648(0xffffffffbe800000, float:-0.25)
                float r7 = r7 * r14
                float r0 = (float) r0
                float r7 = r7 / r0
                float r0 = -r3
                r6.postTranslate(r7, r0)
                r4.setLocalMatrix(r6)
                android.graphics.RadialGradient r6 = new android.graphics.RadialGradient
                float r7 = r14 / r2
                float r15 = r15 - r1
                float r8 = r15 + r5
                int[] r10 = r13.f46933a
                r6.<init>(r7, r8, r9, r10, r11, r12)
                android.graphics.ComposeShader r13 = new android.graphics.ComposeShader
                android.graphics.PorterDuff$Mode r14 = android.graphics.PorterDuff.Mode.SRC_IN
                r13.<init>(r6, r4, r14)
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends android.graphics.drawable.ShapeDrawable.ShaderFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f46937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f46938b;

        public c(int r7) {
                r6 = this;
                r6.<init>()
                r0 = 4
                int[] r1 = new int[r0]
                r2 = 0
                r1[r2] = r2
                r3 = 1129054208(0x434c0000, float:204.0)
                int r3 = p347qi.a.b(r3)
                int r3 = p272n2.a.i(r7, r3)
                r4 = 1
                r1[r4] = r3
                r3 = 1131560960(0x43724000, float:242.25)
                int r3 = p347qi.a.b(r3)
                int r3 = p272n2.a.i(r7, r3)
                r5 = 2
                r1[r5] = r3
                r3 = 3
                r1[r3] = r7
                r6.f46937a = r1
                float[] r7 = new float[r0]
                r0 = 0
                r7[r2] = r0
                r0 = 1060320051(0x3f333333, float:0.7)
                r7[r4] = r0
                r0 = 1063675494(0x3f666666, float:0.9)
                r7[r5] = r0
                r0 = 1065353216(0x3f800000, float:1.0)
                r7[r3] = r0
                r6.f46938b = r7
                return
        }

        @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
        public final android.graphics.Shader resize(int r9, int r10) {
                r8 = this;
                android.graphics.LinearGradient r0 = new android.graphics.LinearGradient
                float r9 = (float) r10
                r10 = 1053609165(0x3ecccccd, float:0.4)
                float r4 = r9 * r10
                float[] r6 = r8.f46938b
                android.graphics.Shader$TileMode r7 = android.graphics.Shader.TileMode.CLAMP
                r1 = 0
                r2 = 0
                r3 = 0
                int[] r5 = r8.f46937a
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }
    }

    static {
            com.apple.android.music.player.g1 r0 = new com.apple.android.music.player.g1
            r0.<init>()
            com.apple.android.music.player.g1.f46926a = r0
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_TALL
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor r1 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor.DETAIL_SQUARE
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r0 = new com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]{r0, r1}
            com.apple.android.music.player.g1.f46927b = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1 = 1
            r0.setAntiAlias(r1)
            r0.setDither(r1)
            r0.setFilterBitmap(r1)
            android.graphics.ColorMatrix r2 = new android.graphics.ColorMatrix
            r2.<init>()
            r3 = 1068708659(0x3fb33333, float:1.4)
            r2.setSaturation(r3)
            android.graphics.ColorMatrixColorFilter r3 = new android.graphics.ColorMatrixColorFilter
            r3.<init>(r2)
            r0.setColorFilter(r3)
            com.apple.android.music.player.g1.f46928c = r0
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r0.setAntiAlias(r1)
            r0.setDither(r1)
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r0.setStyle(r1)
            com.apple.android.music.player.g1.f46929d = r0
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>()
            com.apple.android.music.player.g1.f46930e = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            com.apple.android.music.player.g1.f46931f = r0
            return
    }

    public static final void a(android.view.TextureView r10, android.view.View r11, android.view.View r12, android.graphics.Bitmap r13) {
            r0 = 1
            if (r10 == 0) goto L16a
            if (r11 != 0) goto L7
            goto L16a
        L7:
            java.lang.System.currentTimeMillis()
            r1 = 2
            r2 = 1098907648(0x41800000, float:16.0)
            r3 = 1090519040(0x41000000, float:8.0)
            r4 = 10
            if (r13 == 0) goto L3c
            com.google.android.renderscript.Toolkit r5 = com.google.android.renderscript.Toolkit.f55374a
            int r5 = r10.getWidth()
            float r5 = (float) r5
            float r5 = r5 / r3
            float r6 = (float) r4
            float r5 = r5 / r6
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            float r5 = (float) r5
            int r5 = (int) r5
            int r5 = r5 * r4
            int r4 = java.lang.Math.max(r5, r1)
            int r5 = r10.getHeight()
            float r5 = (float) r5
            float r5 = r5 / r2
            int r2 = p347qi.a.b(r5)
            int r2 = java.lang.Math.max(r2, r1)
            android.graphics.Bitmap r13 = com.google.android.renderscript.Toolkit.b(r13, r4, r2)
            goto L62
        L3c:
            int r13 = r10.getWidth()
            float r13 = (float) r13
            float r13 = r13 / r3
            float r5 = (float) r4
            float r13 = r13 / r5
            double r5 = (double) r13
            double r5 = java.lang.Math.ceil(r5)
            float r13 = (float) r5
            int r13 = (int) r13
            int r13 = r13 * r4
            int r13 = java.lang.Math.max(r13, r1)
            int r4 = r10.getHeight()
            float r4 = (float) r4
            float r4 = r4 / r2
            int r2 = p347qi.a.b(r4)
            int r2 = java.lang.Math.max(r2, r1)
            android.graphics.Bitmap r13 = r10.getBitmap(r13, r2)
        L62:
            if (r13 == 0) goto L16a
            int r2 = r13.getHeight()
            float r2 = (float) r2
            float r2 = r2 / r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = java.lang.Math.max(r2, r3)
            int r3 = r13.getWidth()
            int r2 = (int) r2
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            r5 = 0
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r5, r3, r2, r4)
            java.lang.String r4 = "createBitmap(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            android.graphics.Canvas r4 = com.apple.android.music.player.g1.f46930e
            r4.setBitmap(r3)
            android.graphics.Rect r6 = new android.graphics.Rect
            int r7 = r13.getHeight()
            int r7 = r7 - r2
            int r2 = r13.getWidth()
            int r8 = r13.getHeight()
            r9 = 0
            r6.<init>(r9, r7, r2, r8)
            android.graphics.Rect r2 = new android.graphics.Rect
            int r7 = r3.getWidth()
            int r8 = r3.getHeight()
            r2.<init>(r9, r9, r7, r8)
            android.graphics.Paint r7 = com.apple.android.music.player.g1.f46928c
            r4.drawBitmap(r13, r6, r2, r7)
            r4.setBitmap(r5)
            com.google.android.renderscript.Toolkit r13 = com.google.android.renderscript.Toolkit.f55374a
            r2 = 25
            android.graphics.Bitmap r13 = com.google.android.renderscript.Toolkit.a(r13, r3, r2)
            r4.setBitmap(r13)
            android.content.Context r2 = r10.getContext()
            r3 = 2131100614(0x7f0603c6, float:1.7813614E38)
            int r2 = r2.getColor(r3)
            android.content.Context r3 = r10.getContext()
            r6 = 2131100615(0x7f0603c7, float:1.7813616E38)
            int r3 = r3.getColor(r6)
            int[] r2 = new int[]{r2, r3}
            r3 = r9
        Ld4:
            if (r3 >= r1) goto Le2
            r6 = r2[r3]
            android.graphics.Paint r7 = com.apple.android.music.player.g1.f46929d
            r7.setColor(r6)
            r4.drawPaint(r7)
            int r3 = r3 + r0
            goto Ld4
        Le2:
            r4.setBitmap(r5)
            com.apple.android.music.player.g1$b r2 = new com.apple.android.music.player.g1$b
            r2.<init>(r11, r10, r13)
            android.graphics.drawable.PaintDrawable r10 = new android.graphics.drawable.PaintDrawable
            r10.<init>()
            android.graphics.Paint r3 = r10.getPaint()
            r3.setAntiAlias(r0)
            r3.setDither(r0)
            r3.setFilterBitmap(r0)
            android.graphics.drawable.shapes.RectShape r3 = new android.graphics.drawable.shapes.RectShape
            r3.<init>()
            r10.setShape(r3)
            r10.setShaderFactory(r2)
            r11.setBackground(r10)
            float r10 = (float) r1
            float r10 = r10 * r10
            android.graphics.Bitmap r11 = com.google.android.renderscript.Toolkit.b(r13, r1, r1)
            r13 = r9
            r2 = r13
            r3 = r2
            r4 = r3
        L114:
            if (r13 >= r1) goto L130
            r5 = r9
        L117:
            if (r5 >= r1) goto L12e
            int r6 = r11.getPixel(r13, r5)
            int r7 = android.graphics.Color.red(r6)
            int r2 = r2 + r7
            int r7 = android.graphics.Color.green(r6)
            int r3 = r3 + r7
            int r6 = android.graphics.Color.blue(r6)
            int r4 = r4 + r6
            int r5 = r5 + r0
            goto L117
        L12e:
            int r13 = r13 + r0
            goto L114
        L130:
            float r11 = (float) r2
            float r11 = r11 / r10
            int r11 = p347qi.a.b(r11)
            float r13 = (float) r3
            float r13 = r13 / r10
            int r13 = p347qi.a.b(r13)
            float r1 = (float) r4
            float r1 = r1 / r10
            int r10 = p347qi.a.b(r1)
            int r10 = android.graphics.Color.rgb(r11, r13, r10)
            com.apple.android.music.player.g1$c r11 = new com.apple.android.music.player.g1$c
            r11.<init>(r10)
            if (r12 == 0) goto L16a
            android.graphics.drawable.PaintDrawable r10 = new android.graphics.drawable.PaintDrawable
            r10.<init>()
            android.graphics.Paint r13 = r10.getPaint()
            r13.setAntiAlias(r0)
            r13.setDither(r0)
            android.graphics.drawable.shapes.RectShape r13 = new android.graphics.drawable.shapes.RectShape
            r13.<init>()
            r10.setShape(r13)
            r10.setShaderFactory(r11)
            r12.setBackground(r10)
        L16a:
            return
    }

    public static final void b(android.view.TextureView r3) {
            r0 = 0
            if (r3 == 0) goto L8
            android.view.TextureView$SurfaceTextureListener r1 = r3.getSurfaceTextureListener()
            goto L9
        L8:
            r1 = r0
        L9:
            boolean r2 = r1 instanceof Y7.d
            if (r2 == 0) goto L10
            Y7.d r1 = (Y7.d) r1
            goto L11
        L10:
            r1 = r0
        L11:
            if (r1 == 0) goto L19
            r1.e()
            r3.setSurfaceTextureListener(r0)
        L19:
            return
    }

    public static final java.lang.String c(com.apple.android.music.model.PlaybackItem r3, float r4, com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor r5) {
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r5, r0)
            int[] r0 = com.apple.android.music.player.g1.a.f46932a
            int r1 = r5.ordinal()
            r0 = r0[r1]
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L17
            r4 = 2
            if (r0 == r4) goto L15
            goto L25
        L15:
            r1 = r2
            goto L25
        L17:
            r0 = 1053609165(0x3ecccccd, float:0.4)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 > 0) goto L25
            r0 = 1061158912(0x3f400000, float:0.75)
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L25
            goto L15
        L25:
            boolean r4 = r3 instanceof com.apple.android.music.model.Song
            r0 = 0
            if (r4 == 0) goto L53
            if (r1 == 0) goto L53
            com.apple.android.music.model.Song r3 = (com.apple.android.music.model.Song) r3
            java.util.Map r3 = r3.getEditorialVideos()
            if (r3 == 0) goto L3d
            java.lang.String r4 = r5.getTitle()
            java.lang.Object r3 = r3.get(r4)
            goto L3e
        L3d:
            r3 = r0
        L3e:
            boolean r4 = r3 instanceof com.apple.android.music.mediaapi.models.internals.EditorialVideo
            if (r4 == 0) goto L45
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r3 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo) r3
            goto L46
        L45:
            r3 = r0
        L46:
            if (r3 == 0) goto L53
            com.apple.android.music.mediaapi.models.internals.Artwork r3 = r3.getPreviewFrame()
            if (r3 == 0) goto L53
            java.lang.String r3 = r3.getUrl()
            return r3
        L53:
            return r0
    }

    public static final java.lang.String d(com.apple.android.music.model.PlaybackItem r2, float r3, com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor... r4) {
            java.lang.String r0 = "flavors"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r2 instanceof com.apple.android.music.model.Song
            r1 = 0
            if (r0 == 0) goto Ld
            com.apple.android.music.model.Song r2 = (com.apple.android.music.model.Song) r2
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 == 0) goto L1c
            int r0 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r4 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]) r4
            java.lang.String r2 = e(r2, r3, r4)
            return r2
        L1c:
            return r1
    }

    public static final java.lang.String e(com.apple.android.music.model.Song r6, float r7, com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor... r8) {
            java.lang.String r0 = "song"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "flavors"
            kotlin.jvm.internal.l.g(r8, r0)
            int r0 = r8.length
            r1 = 0
        Lc:
            r2 = 0
            if (r1 >= r0) goto L50
            r3 = r8[r1]
            int[] r4 = com.apple.android.music.player.g1.a.f46932a
            int r5 = r3.ordinal()
            r4 = r4[r5]
            r5 = 1
            if (r4 == r5) goto L20
            r5 = 2
            if (r4 == r5) goto L2d
            goto L4b
        L20:
            r4 = 1053609165(0x3ecccccd, float:0.4)
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 > 0) goto L4b
            r4 = 1061158912(0x3f400000, float:0.75)
            int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r4 > 0) goto L4b
        L2d:
            java.util.Map r4 = r6.getEditorialVideos()
            if (r4 == 0) goto L3c
            java.lang.String r3 = r3.getTitle()
            java.lang.Object r3 = r4.get(r3)
            goto L3d
        L3c:
            r3 = r2
        L3d:
            boolean r4 = r3 instanceof com.apple.android.music.mediaapi.models.internals.EditorialVideo
            if (r4 == 0) goto L44
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r3 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo) r3
            goto L45
        L44:
            r3 = r2
        L45:
            if (r3 == 0) goto L4b
            java.lang.String r2 = r3.getVideo()
        L4b:
            if (r2 != 0) goto L50
            int r1 = r1 + 1
            goto Lc
        L50:
            return r2
    }

    public static final boolean f(com.apple.android.music.model.PlaybackItem r2, float r3, com.apple.android.music.model.PlaybackItem r4) {
            if (r4 != 0) goto L3
            goto L3b
        L3:
            boolean r0 = r2 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto L3d
            boolean r0 = r4 instanceof com.apple.android.music.model.Song
            if (r0 == 0) goto L3d
            com.apple.android.music.model.Song r2 = (com.apple.android.music.model.Song) r2
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r0 = com.apple.android.music.player.g1.f46927b
            int r1 = r0.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r1)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r1 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]) r1
            java.lang.String r2 = e(r2, r3, r1)
            com.apple.android.music.model.Song r4 = (com.apple.android.music.model.Song) r4
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Flavor[] r0 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo.Flavor[]) r0
            java.lang.String r3 = e(r4, r3, r0)
            if (r2 == 0) goto L2f
            int r4 = r2.length()
            if (r4 != 0) goto L35
        L2f:
            boolean r4 = p202ja.C5143u0.c()
            if (r4 != 0) goto L3d
        L35:
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L3d
        L3b:
            r2 = 1
            return r2
        L3d:
            r2 = 0
            return r2
    }

    public static final boolean g(android.view.TextureView r2, java.lang.String r3, java.lang.String r4) {
            if (r4 == 0) goto L8
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L1f
        L8:
            if (r2 == 0) goto Lf
            android.view.TextureView$SurfaceTextureListener r4 = r2.getSurfaceTextureListener()
            goto L10
        Lf:
            r4 = 0
        L10:
            boolean r0 = r4 instanceof Y7.d
            r1 = 1
            if (r0 == 0) goto L2e
            Y7.d r4 = (Y7.d) r4
            java.lang.String r0 = r4.f26792a
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            android.graphics.SurfaceTexture r3 = r2.getSurfaceTexture()
            if (r3 == 0) goto L2a
            r4.onSurfaceTextureDestroyed(r3)
        L2a:
            b(r2)
            return r1
        L2e:
            java.util.Objects.toString(r4)
            return r1
    }

    public static final void h(java.lang.String r8, android.view.TextureView r9, Y7.a r10, java.lang.String r11, android.util.Size r12, p308oi.a r13, Rb.C1878g r14) {
            java.lang.String r0 = "motionMgrRegistry"
            kotlin.jvm.internal.l.g(r10, r0)
            if (r9 == 0) goto L6d
            Y7.d r1 = new Y7.d
            r4 = 0
            r2 = r8
            r3 = r10
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            W.n r8 = new W.n
            r10 = 8
            r8.<init>(r1, r10)
            if (r12 == 0) goto L39
            int r8 = r12.getWidth()
            int r10 = r12.getHeight()
            r1.f(r8, r10)
            int r8 = r12.getWidth()
            if (r8 == 0) goto L32
            int r8 = r12.getHeight()
            if (r8 != 0) goto L61
        L32:
            r12.getWidth()
            r12.getHeight()
            goto L61
        L39:
            int r10 = r9.getWidth()
            if (r10 <= 0) goto L49
            int r10 = r9.getHeight()
            if (r10 <= 0) goto L49
            r8.invoke(r9)
            goto L61
        L49:
            boolean r10 = r9.isLaidOut()
            if (r10 == 0) goto L59
            boolean r10 = r9.isLayoutRequested()
            if (r10 != 0) goto L59
            r8.invoke(r9)
            goto L61
        L59:
            com.apple.android.music.player.h1 r10 = new com.apple.android.music.player.h1
            r10.<init>(r8)
            r9.addOnLayoutChangeListener(r10)
        L61:
            r9.setSurfaceTextureListener(r1)
            android.graphics.SurfaceTexture r8 = r9.getSurfaceTexture()
            if (r8 == 0) goto L6d
            r1.d(r8)
        L6d:
            return
    }

    public static final void i(java.lang.String r4, p338q8.InterfaceC6171w0 r5, com.apple.android.music.player.PlayerTransitionImageView r6, com.apple.android.music.model.PlaybackItem r7, boolean r8, com.apple.android.music.player.fragment.I0 r9) {
            if (r6 != 0) goto L4
            goto L158
        L4:
            android.content.Context r0 = r6.getContext()
            r1 = 0
            r6.setImageDrawable(r1)
            if (r7 == 0) goto L15
            if (r5 == 0) goto L15
            int r5 = r5.b(r7)
            goto L16
        L15:
            r5 = 0
        L16:
            boolean r2 = com.apple.android.music.common.G.d(r7)
            if (r2 == 0) goto L29
            android.widget.ImageView$ScaleType r4 = android.widget.ImageView.ScaleType.FIT_XY
            r6.setScaleType(r4)
            android.graphics.drawable.Drawable r4 = r0.getDrawable(r5)
            r6.setImageDrawable(r4)
            return
        L29:
            if (r4 == 0) goto L142
            int r2 = r4.length()
            if (r2 != 0) goto L33
            goto L142
        L33:
            if (r8 == 0) goto L45
            if (r7 == 0) goto L45
            long r7 = r7.getCollectionPersistentId()
            boolean r0 = p179i7.a.i(r7)
            if (r0 == 0) goto L45
            java.lang.String r4 = p179i7.a.f(r7)
        L45:
            com.apple.android.music.player.g1 r7 = com.apple.android.music.player.g1.f46926a
            r7.getClass()
            ad.h r7 = new ad.h
            r7.<init>()
            android.content.Context r8 = r6.getContext()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            r7.B(r8)
            if (r5 == 0) goto L6b
            android.content.Context r8 = r6.getContext()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            android.graphics.drawable.Drawable r5 = r8.getDrawable(r5)
            r7.j(r5)
        L6b:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r5 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r5 = r5.getUseCellularData(r8)
            if (r5 != 0) goto L9b
            gc.d r5 = p144gc.d.d()
            android.content.Context r8 = r6.getContext()
            r5.getClass()
            boolean r5 = p144gc.d.e(r8)
            if (r5 == 0) goto L9b
            java.io.File r5 = p179i7.a.f59678a
            if (r4 == 0) goto L9b
            java.lang.String r5 = "https:"
            boolean r5 = r4.contains(r5)
            if (r5 == 0) goto L9b
            r7.o()
        L9b:
            boolean r5 = p179i7.a.k(r4)
            if (r5 == 0) goto La5
            r6.h(r7, r1, r4)
            return
        La5:
            android.content.res.Resources r5 = r6.getResources()
            r8 = 2131166625(0x7f0705a1, float:1.79475E38)
            int r5 = r5.getDimensionPixelSize(r8)
            int r8 = r6.getWidth()
            float r8 = (float) r8
            int r0 = r6.getHeight()
            float r0 = (float) r0
            float r8 = r8 / r0
            float r0 = java.lang.Math.abs(r8)
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto Ld2
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto Ld2
            float r0 = (float) r5
            float r0 = r0 * r8
            int r8 = p347qi.a.b(r0)
            goto Ld3
        Ld2:
            r8 = r5
        Ld3:
            r0 = 1
            java.lang.String r0 = p179i7.e.b(r4, r0)
            j7.a r2 = p199j7.a.BOUNDED_BOX
            java.lang.String r5 = p179i7.e.k(r0, r2, r8, r5)
            V8.e r8 = new V8.e
            r8.<init>()
            r8.f23519a = r5
            r8.f23520b = r0
            r8.f23521c = r2
            com.bumptech.glide.l r5 = com.bumptech.glide.c.e(r6)
            com.bumptech.glide.k r5 = r5.j()
            Ic.b r0 = Ic.b.PREFER_ARGB_8888
            r5.k(r0)
            r5.S(r8)
            r5.J(r7)
            if (r9 == 0) goto L101
            r5.Q(r9)
        L101:
            boolean r8 = p179i7.e.e(r4)
            if (r8 == 0) goto L11f
            int r8 = r6.getWidth()
            if (r8 <= 0) goto L11f
            int r8 = r6.getHeight()
            if (r8 <= 0) goto L11f
            int r8 = r6.getWidth()
            int r3 = r6.getHeight()
            java.lang.String r4 = p179i7.e.k(r4, r2, r8, r3)
        L11f:
            com.bumptech.glide.l r8 = com.bumptech.glide.c.e(r6)
            com.bumptech.glide.k r8 = r8.j()
            r8.k(r0)
            r8.V(r5)
            r8.T(r4)
            r8.J(r7)
            if (r9 == 0) goto L138
            r8.Q(r9)
        L138:
            com.apple.android.music.common.CustomImageView$c r4 = r6.getImageViewTarget()
            ed.e$a r5 = p103ed.e.f57228a
            r8.P(r4, r1, r8, r5)
            return
        L142:
            if (r7 == 0) goto L158
            boolean r4 = r7.isInLibrary()
            if (r4 != 0) goto L158
            if (r5 == 0) goto L158
            android.widget.ImageView$ScaleType r4 = android.widget.ImageView.ScaleType.FIT_XY
            r6.setScaleType(r4)
            android.graphics.drawable.Drawable r4 = r0.getDrawable(r5)
            r6.setImageDrawable(r4)
        L158:
            return
    }
}
