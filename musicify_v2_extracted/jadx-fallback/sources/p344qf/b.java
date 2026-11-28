package p344qf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends android.graphics.drawable.Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bf.k f74302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Paint f74303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Path f74304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.Rect f74305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.RectF f74306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.RectF f74307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qf.b.a f74308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f74309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f74310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f74311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f74312k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f74313m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f74314n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bf.j f74315o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public android.content.res.ColorStateList f74316p;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends android.graphics.drawable.Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p344qf.b f74317a;

        public a(p344qf.b r1) {
                r0 = this;
                r0.f74317a = r1
                r0.<init>()
                return
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable() {
                r0 = this;
                qf.b r0 = r0.f74317a
                return r0
        }
    }

    public b(Bf.j r2) {
            r1 = this;
            r1.<init>()
            Bf.k r0 = Bf.k.a.f1381a
            r1.f74302a = r0
            android.graphics.Path r0 = new android.graphics.Path
            r0.<init>()
            r1.f74304c = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f74305d = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r1.f74306e = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r1.f74307f = r0
            qf.b$a r0 = new qf.b$a
            r0.<init>(r1)
            r1.f74308g = r0
            r0 = 1
            r1.f74314n = r0
            r1.f74315o = r2
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>(r0)
            r1.f74303b = r2
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.STROKE
            r2.setStyle(r1)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r24) {
            r23 = this;
            r0 = r23
            r1 = 1056964608(0x3f000000, float:0.5)
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            boolean r4 = r0.f74314n
            android.graphics.Paint r5 = r0.f74303b
            android.graphics.Rect r6 = r0.f74305d
            if (r4 == 0) goto L89
            r0.copyBounds(r6)
            float r4 = r0.f74309h
            int r7 = r6.height()
            float r7 = (float) r7
            float r4 = r4 / r7
            int r7 = r0.f74310i
            int r8 = r0.f74313m
            int r9 = p272n2.a.g(r7, r8)
            int r7 = r0.f74311j
            int r8 = r0.f74313m
            int r10 = p272n2.a.g(r7, r8)
            int r7 = r0.f74311j
            int r7 = p272n2.a.i(r7, r3)
            int r8 = r0.f74313m
            int r11 = p272n2.a.g(r7, r8)
            int r7 = r0.l
            int r7 = p272n2.a.i(r7, r3)
            int r8 = r0.f74313m
            int r12 = p272n2.a.g(r7, r8)
            int r7 = r0.l
            int r8 = r0.f74313m
            int r13 = p272n2.a.g(r7, r8)
            int r7 = r0.f74312k
            int r8 = r0.f74313m
            int r14 = p272n2.a.g(r7, r8)
            int[] r20 = new int[]{r9, r10, r11, r12, r13, r14}
            float r7 = r2 - r4
            r8 = 6
            float[] r8 = new float[r8]
            r9 = 0
            r8[r3] = r9
            r9 = 1
            r8[r9] = r4
            r4 = 2
            r8[r4] = r1
            r4 = 3
            r8[r4] = r1
            r1 = 4
            r8[r1] = r7
            r1 = 5
            r8[r1] = r2
            android.graphics.LinearGradient r15 = new android.graphics.LinearGradient
            int r1 = r6.top
            float r1 = (float) r1
            int r2 = r6.bottom
            float r2 = (float) r2
            android.graphics.Shader$TileMode r22 = android.graphics.Shader.TileMode.CLAMP
            r16 = 0
            r18 = 0
            r17 = r1
            r19 = r2
            r21 = r8
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r5.setShader(r15)
            r0.f74314n = r3
        L89:
            float r1 = r5.getStrokeWidth()
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            r0.copyBounds(r6)
            android.graphics.RectF r3 = r0.f74306e
            r3.set(r6)
            Bf.j r4 = r0.f74315o
            Bf.c r4 = r4.f1352e
            android.graphics.RectF r6 = r0.f74307f
            android.graphics.Rect r7 = r0.getBounds()
            r6.set(r7)
            float r4 = r4.a(r6)
            float r7 = r3.width()
            float r7 = r7 / r2
            float r2 = java.lang.Math.min(r4, r7)
            Bf.j r4 = r0.f74315o
            android.graphics.Rect r0 = r0.getBounds()
            r6.set(r0)
            boolean r0 = r4.f(r6)
            if (r0 == 0) goto Lc9
            r3.inset(r1, r1)
            r0 = r24
            r0.drawRoundRect(r3, r2, r2, r5)
        Lc9:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable.ConstantState getConstantState() {
            r0 = this;
            qf.b$a r0 = r0.f74308g
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r1 = this;
            float r1 = r1.f74309h
            r0 = 0
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 <= 0) goto L9
            r1 = -3
            return r1
        L9:
            r1 = -2
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    @android.annotation.TargetApi(21)
    public final void getOutline(android.graphics.Outline r8) {
            r7 = this;
            Bf.j r0 = r7.f74315o
            android.graphics.RectF r1 = r7.f74307f
            android.graphics.Rect r2 = r7.getBounds()
            r1.set(r2)
            boolean r0 = r0.f(r1)
            if (r0 == 0) goto L28
            Bf.j r0 = r7.f74315o
            Bf.c r0 = r0.f1352e
            android.graphics.Rect r2 = r7.getBounds()
            r1.set(r2)
            float r0 = r0.a(r1)
            android.graphics.Rect r7 = r7.getBounds()
            r8.setRoundRect(r7, r0)
            return
        L28:
            android.graphics.Rect r0 = r7.f74305d
            r7.copyBounds(r0)
            android.graphics.RectF r4 = r7.f74306e
            r4.set(r0)
            Bf.j r2 = r7.f74315o
            android.graphics.Path r6 = r7.f74304c
            Bf.k r1 = r7.f74302a
            r3 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r1.a(r2, r3, r4, r5, r6)
            p284nf.a.C0780a.a(r8, r6)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(android.graphics.Rect r4) {
            r3 = this;
            Bf.j r0 = r3.f74315o
            android.graphics.RectF r1 = r3.f74307f
            android.graphics.Rect r2 = r3.getBounds()
            r1.set(r2)
            boolean r0 = r0.f(r1)
            if (r0 == 0) goto L1a
            float r3 = r3.f74309h
            int r3 = java.lang.Math.round(r3)
            r4.set(r3, r3, r3, r3)
        L1a:
            r3 = 1
            return r3
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f74316p
            if (r0 == 0) goto La
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L10
        La:
            boolean r1 = super.isStateful()
            if (r1 == 0) goto L12
        L10:
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r1) {
            r0 = this;
            r1 = 1
            r0.f74314n = r1
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r3) {
            r2 = this;
            android.content.res.ColorStateList r0 = r2.f74316p
            if (r0 == 0) goto L13
            int r1 = r2.f74313m
            int r3 = r0.getColorForState(r3, r1)
            int r0 = r2.f74313m
            if (r3 == r0) goto L13
            r0 = 1
            r2.f74314n = r0
            r2.f74313m = r3
        L13:
            boolean r3 = r2.f74314n
            if (r3 == 0) goto L1a
            r2.invalidateSelf()
        L1a:
            boolean r2 = r2.f74314n
            return r2
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.f74303b
            r0.setAlpha(r2)
            r1.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.f74303b
            r0.setColorFilter(r2)
            r1.invalidateSelf()
            return
    }
}
