package Vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends android.graphics.drawable.Drawable implements Vc.f.b, android.graphics.drawable.Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vc.c.a f24119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f24120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f24122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f24125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24126h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.graphics.Paint f24127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.graphics.Rect f24128k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.graphics.drawable.Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Vc.f f24129a;

        public a(Vc.f r1) {
                r0 = this;
                r0.<init>()
                r0.f24129a = r1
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
                r1 = this;
                Vc.c r0 = new Vc.c
                r0.<init>(r1)
                return r0
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final android.graphics.drawable.Drawable newDrawable(android.content.res.Resources r1) {
                r0 = this;
                Vc.c r1 = new Vc.c
                r1.<init>(r0)
                return r1
        }
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public c(Vc.c.a r2) {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.f24123e = r0
            r0 = -1
            r1.f24125g = r0
            r1.f24119a = r2
            return
    }

    @Override // Vc.f.b
    public final void a() {
            r3 = this;
            android.graphics.drawable.Drawable$Callback r0 = r3.getCallback()
        L4:
            boolean r1 = r0 instanceof android.graphics.drawable.Drawable
            if (r1 == 0) goto Lf
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            android.graphics.drawable.Drawable$Callback r0 = r0.getCallback()
            goto L4
        Lf:
            if (r0 != 0) goto L18
            r3.stop()
            r3.invalidateSelf()
            return
        L18:
            r3.invalidateSelf()
            Vc.c$a r0 = r3.f24119a
            Vc.f r0 = r0.f24129a
            Vc.f$a r1 = r0.f24139i
            r2 = -1
            if (r1 == 0) goto L27
            int r1 = r1.f24148e
            goto L28
        L27:
            r1 = r2
        L28:
            Gc.e r0 = r0.f24131a
            Gc.c r0 = r0.l
            int r0 = r0.f5267c
            int r0 = r0 + (-1)
            if (r1 != r0) goto L38
            int r0 = r3.f24124f
            int r0 = r0 + 1
            r3.f24124f = r0
        L38:
            int r0 = r3.f24125g
            if (r0 == r2) goto L43
            int r1 = r3.f24124f
            if (r1 < r0) goto L43
            r3.stop()
        L43:
            return
    }

    public final void b() {
            r4 = this;
            boolean r0 = r4.f24122d
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request."
            P0.o.f(r2, r0)
            Vc.c$a r0 = r4.f24119a
            Vc.f r0 = r0.f24129a
            Gc.e r2 = r0.f24131a
            Gc.c r2 = r2.l
            int r2 = r2.f5267c
            if (r2 != r1) goto L19
            r4.invalidateSelf()
            return
        L19:
            boolean r2 = r4.f24120b
            if (r2 != 0) goto L55
            r4.f24120b = r1
            boolean r2 = r0.f24140j
            if (r2 != 0) goto L4d
            java.util.ArrayList r2 = r0.f24133c
            boolean r3 = r2.contains(r4)
            if (r3 != 0) goto L45
            boolean r3 = r2.isEmpty()
            r2.add(r4)
            if (r3 == 0) goto L41
            boolean r2 = r0.f24136f
            if (r2 == 0) goto L39
            goto L41
        L39:
            r0.f24136f = r1
            r1 = 0
            r0.f24140j = r1
            r0.a()
        L41:
            r4.invalidateSelf()
            return
        L45:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot subscribe twice in a row"
            r4.<init>(r0)
            throw r4
        L4d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot subscribe to a cleared frame loader"
            r4.<init>(r0)
            throw r4
        L55:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r6) {
            r5 = this;
            boolean r0 = r5.f24122d
            if (r0 == 0) goto L5
            return
        L5:
            boolean r0 = r5.f24126h
            if (r0 == 0) goto L2a
            int r0 = r5.getIntrinsicWidth()
            int r1 = r5.getIntrinsicHeight()
            android.graphics.Rect r2 = r5.getBounds()
            android.graphics.Rect r3 = r5.f24128k
            if (r3 != 0) goto L20
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r5.f24128k = r3
        L20:
            android.graphics.Rect r3 = r5.f24128k
            r4 = 119(0x77, float:1.67E-43)
            android.view.Gravity.apply(r4, r0, r1, r2, r3)
            r0 = 0
            r5.f24126h = r0
        L2a:
            Vc.c$a r0 = r5.f24119a
            Vc.f r0 = r0.f24129a
            Vc.f$a r1 = r0.f24139i
            if (r1 == 0) goto L35
            android.graphics.Bitmap r0 = r1.f24150g
            goto L37
        L35:
            android.graphics.Bitmap r0 = r0.l
        L37:
            android.graphics.Rect r1 = r5.f24128k
            if (r1 != 0) goto L42
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r5.f24128k = r1
        L42:
            android.graphics.Rect r1 = r5.f24128k
            android.graphics.Paint r2 = r5.f24127j
            if (r2 != 0) goto L50
            android.graphics.Paint r2 = new android.graphics.Paint
            r3 = 2
            r2.<init>(r3)
            r5.f24127j = r2
        L50:
            android.graphics.Paint r5 = r5.f24127j
            r2 = 0
            r6.drawBitmap(r0, r2, r1, r5)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final android.graphics.drawable.Drawable.ConstantState getConstantState() {
            r0 = this;
            Vc.c$a r0 = r0.f24119a
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            Vc.c$a r0 = r0.f24119a
            Vc.f r0 = r0.f24129a
            int r0 = r0.f24146q
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r0 = this;
            Vc.c$a r0 = r0.f24119a
            Vc.f r0 = r0.f24129a
            int r0 = r0.f24145p
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
            r0 = this;
            r0 = -2
            return r0
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
            r0 = this;
            boolean r0 = r0.f24120b
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(android.graphics.Rect r1) {
            r0 = this;
            super.onBoundsChange(r1)
            r1 = 1
            r0.f24126h = r1
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
            r2 = this;
            android.graphics.Paint r0 = r2.f24127j
            if (r0 != 0) goto Lc
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 2
            r0.<init>(r1)
            r2.f24127j = r0
        Lc:
            android.graphics.Paint r2 = r2.f24127j
            r2.setAlpha(r3)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(android.graphics.ColorFilter r3) {
            r2 = this;
            android.graphics.Paint r0 = r2.f24127j
            if (r0 != 0) goto Lc
            android.graphics.Paint r0 = new android.graphics.Paint
            r1 = 2
            r0.<init>(r1)
            r2.f24127j = r0
        Lc:
            android.graphics.Paint r2 = r2.f24127j
            r2.setColorFilter(r3)
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean r4, boolean r5) {
            r3 = this;
            boolean r0 = r3.f24122d
            r0 = r0 ^ 1
            java.lang.String r1 = "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility."
            P0.o.f(r1, r0)
            r3.f24123e = r4
            if (r4 != 0) goto L22
            r0 = 0
            r3.f24120b = r0
            Vc.c$a r1 = r3.f24119a
            Vc.f r1 = r1.f24129a
            java.util.ArrayList r2 = r1.f24133c
            r2.remove(r3)
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L29
            r1.f24136f = r0
            goto L29
        L22:
            boolean r0 = r3.f24121c
            if (r0 == 0) goto L29
            r3.b()
        L29:
            boolean r3 = super.setVisible(r4, r5)
            return r3
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
            r1 = this;
            r0 = 1
            r1.f24121c = r0
            r0 = 0
            r1.f24124f = r0
            boolean r0 = r1.f24123e
            if (r0 == 0) goto Ld
            r1.b()
        Ld:
            return
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
            r3 = this;
            r0 = 0
            r3.f24121c = r0
            r3.f24120b = r0
            Vc.c$a r1 = r3.f24119a
            Vc.f r1 = r1.f24129a
            java.util.ArrayList r2 = r1.f24133c
            r2.remove(r3)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L16
            r1.f24136f = r0
        L16:
            return
    }
}
