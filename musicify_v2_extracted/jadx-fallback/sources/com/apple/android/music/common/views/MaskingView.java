package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR.\u0010\"\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010&\u001a\u0004\u0018\u00010\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001f\"\u0004\b%\u0010!¨\u0006'"}, d2 = {"Lcom/apple/android/music/common/views/MaskingView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "drawableRes", "", "setMask", "(I)V", "Landroid/graphics/drawable/Drawable;", "input", "(Landroid/graphics/drawable/Drawable;)V", "Landroid/graphics/PorterDuff$Mode;", "mode", "setPorterDuffXferMode", "(Landroid/graphics/PorterDuff$Mode;)V", "value", "a", "Landroid/graphics/drawable/Drawable;", "getDrawableMask", "()Landroid/graphics/drawable/Drawable;", "drawableMask", "b", "Ljava/lang/Integer;", "getMaskWidth", "()Ljava/lang/Integer;", "setMaskWidth", "(Ljava/lang/Integer;)V", "maskWidth", "c", "getMaskHeight", "setMaskHeight", "maskHeight", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MaskingView extends android.view.View {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f42381h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.graphics.drawable.Drawable f42382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Integer f42383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Integer f42384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.graphics.Bitmap f42386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Paint f42387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.graphics.PorterDuffXfermode f42388g;

    public MaskingView(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r2 = 119(0x77, float:1.67E-43)
            r1.f42385d = r2
            return
    }

    public MaskingView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public MaskingView(android.content.Context r7, android.util.AttributeSet r8, int r9) {
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "attrs"
            kotlin.jvm.internal.l.g(r8, r0)
            r6.<init>(r7, r8, r9)
            r9 = 119(0x77, float:1.67E-43)
            r6.f42385d = r9
            r0 = 2
            r1 = 0
            r6.setLayerType(r0, r1)
            android.graphics.Paint r2 = new android.graphics.Paint
            r3 = 7
            r2.<init>(r3)
            r4 = 0
            r2.setAntiAlias(r4)
            android.graphics.PorterDuffXfermode r5 = r6.f42388g
            r2.setXfermode(r5)
            r6.f42387f = r2
            android.content.res.Resources$Theme r7 = r7.getTheme()
            if (r7 == 0) goto L92
            int[] r2 = com.apple.android.music.P0.f38146j
            android.content.res.TypedArray r7 = r7.obtainStyledAttributes(r8, r2, r4, r4)
            java.lang.String r8 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            r8 = 1
            r2 = -1
            int r5 = r7.getResourceId(r8, r2)     // Catch: java.lang.Throwable -> L82
            if (r5 != r2) goto L41
            goto L49
        L41:
            android.content.Context r1 = r6.getContext()     // Catch: java.lang.Throwable -> L82
            android.graphics.drawable.Drawable r1 = Bj.a.f(r1, r5)     // Catch: java.lang.Throwable -> L82
        L49:
            if (r1 == 0) goto L54
            r6.f42382a = r1     // Catch: java.lang.Throwable -> L82
            boolean r2 = r1 instanceof android.graphics.drawable.AnimationDrawable     // Catch: java.lang.Throwable -> L82
            if (r2 == 0) goto L54
            r1.setCallback(r6)     // Catch: java.lang.Throwable -> L82
        L54:
            r1 = 3
            int r1 = r7.getInteger(r1, r4)     // Catch: java.lang.Throwable -> L82
            android.graphics.PorterDuffXfermode r1 = a(r1)     // Catch: java.lang.Throwable -> L82
            r6.f42388g = r1     // Catch: java.lang.Throwable -> L82
            android.graphics.drawable.Drawable r1 = r6.f42382a     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L6c
            r6.f42382a = r1     // Catch: java.lang.Throwable -> L82
            boolean r2 = r1 instanceof android.graphics.drawable.AnimationDrawable     // Catch: java.lang.Throwable -> L82
            if (r2 == 0) goto L6c
            r1.setCallback(r6)     // Catch: java.lang.Throwable -> L82
        L6c:
            boolean r1 = r7.getBoolean(r4, r4)     // Catch: java.lang.Throwable -> L82
            if (r1 == 0) goto L84
            android.graphics.Paint r1 = new android.graphics.Paint     // Catch: java.lang.Throwable -> L82
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L82
            r1.setAntiAlias(r8)     // Catch: java.lang.Throwable -> L82
            android.graphics.PorterDuffXfermode r8 = r6.f42388g     // Catch: java.lang.Throwable -> L82
            r1.setXfermode(r8)     // Catch: java.lang.Throwable -> L82
            r6.f42387f = r1     // Catch: java.lang.Throwable -> L82
            goto L84
        L82:
            r6 = move-exception
            goto L8e
        L84:
            int r8 = r7.getInteger(r0, r9)     // Catch: java.lang.Throwable -> L82
            r6.f42385d = r8     // Catch: java.lang.Throwable -> L82
            r7.recycle()
            goto L92
        L8e:
            r7.recycle()
            throw r6
        L92:
            android.view.ViewTreeObserver r7 = r6.getViewTreeObserver()
            if (r7 == 0) goto La6
            boolean r8 = r7.isAlive()
            if (r8 == 0) goto La6
            com.apple.android.music.common.views.g0 r8 = new com.apple.android.music.common.views.g0
            r8.<init>(r7, r6)
            r7.addOnGlobalLayoutListener(r8)
        La6:
            return
    }

    public static android.graphics.PorterDuffXfermode a(int r1) {
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.DST_IN
            switch(r1) {
                case 0: goto L36;
                case 1: goto L33;
                case 2: goto L30;
                case 3: goto L2d;
                case 4: goto L2a;
                case 5: goto L5;
                case 6: goto L27;
                case 7: goto L24;
                case 8: goto L21;
                case 9: goto L1e;
                case 10: goto L1b;
                case 11: goto L18;
                case 12: goto L15;
                case 13: goto L12;
                case 14: goto Lf;
                case 15: goto Lc;
                case 16: goto L9;
                case 17: goto L6;
                default: goto L5;
            }
        L5:
            goto L38
        L6:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.XOR
            goto L38
        L9:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_OVER
            goto L38
        Lc:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_OUT
            goto L38
        Lf:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_IN
            goto L38
        L12:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_ATOP
            goto L38
        L15:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC
            goto L38
        L18:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SCREEN
            goto L38
        L1b:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.OVERLAY
            goto L38
        L1e:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L38
        L21:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.LIGHTEN
            goto L38
        L24:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.DST_OVER
            goto L38
        L27:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.DST_OUT
            goto L38
        L2a:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.DST_ATOP
            goto L38
        L2d:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.DST
            goto L38
        L30:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.DARKEN
            goto L38
        L33:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.CLEAR
            goto L38
        L36:
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.ADD
        L38:
            java.util.Objects.toString(r0)
            android.graphics.PorterDuffXfermode r1 = new android.graphics.PorterDuffXfermode
            r1.<init>(r0)
            return r1
    }

    public final android.graphics.Bitmap b(android.graphics.drawable.Drawable r9) {
            r8 = this;
            r0 = 0
            if (r9 == 0) goto Leb
            int r1 = r8.getMeasuredWidth()
            if (r1 <= 0) goto Leb
            int r1 = r8.getMeasuredHeight()
            if (r1 <= 0) goto Leb
            int r0 = r8.getMeasuredWidth()
            int r1 = r8.getMeasuredHeight()
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
            java.lang.String r1 = "createBitmap(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r0)
            int r2 = r8.f42385d
            r3 = 119(0x77, float:1.67E-43)
            if (r2 != r3) goto L4c
            int r2 = r8.getPaddingLeft()
            int r3 = r8.getPaddingTop()
            int r4 = r8.getMeasuredWidth()
            int r5 = r8.getPaddingRight()
            int r4 = r4 - r5
            int r5 = r8.getMeasuredHeight()
            int r8 = r8.getPaddingBottom()
            int r5 = r5 - r8
            r9.setBounds(r2, r3, r4, r5)
            goto Le8
        L4c:
            java.lang.Integer r2 = r8.getMaskWidth()
            r3 = 0
            if (r2 == 0) goto L58
            int r2 = r2.intValue()
            goto L59
        L58:
            r2 = r3
        L59:
            java.lang.Integer r4 = r8.getMaskHeight()
            if (r4 == 0) goto L63
            int r3 = r4.intValue()
        L63:
            int r4 = r8.f42385d
            r4 = r4 & 7
            r5 = 1
            if (r4 == r5) goto L93
            r5 = 3
            if (r4 == r5) goto L8a
            r5 = 5
            if (r4 == r5) goto L7e
            int r2 = r8.getPaddingLeft()
            int r4 = r8.getMeasuredWidth()
            int r5 = r8.getPaddingRight()
            int r4 = r4 - r5
            goto La3
        L7e:
            int r4 = r8.getMeasuredWidth()
            int r5 = r8.getPaddingRight()
            int r4 = r4 - r5
            int r2 = r4 - r2
            goto La3
        L8a:
            int r4 = r8.getPaddingLeft()
        L8e:
            int r2 = r2 + r4
            r7 = r4
            r4 = r2
            r2 = r7
            goto La3
        L93:
            int r4 = r8.getPaddingLeft()
            int r5 = r8.getMeasuredWidth()
            int r5 = r5 - r2
            int r5 = r5 / 2
            int r4 = java.lang.Integer.max(r4, r5)
            goto L8e
        La3:
            int r5 = r8.f42385d
            r5 = r5 & 112(0x70, float:1.57E-43)
            r6 = 16
            if (r5 == r6) goto Ld5
            r6 = 48
            if (r5 == r6) goto Lcd
            r6 = 80
            if (r5 == r6) goto Lc1
            int r3 = r8.getPaddingTop()
            int r5 = r8.getMeasuredHeight()
            int r8 = r8.getPaddingBottom()
            int r5 = r5 - r8
            goto Le5
        Lc1:
            int r5 = r8.getMeasuredHeight()
            int r8 = r8.getPaddingBottom()
            int r5 = r5 - r8
            int r3 = r5 - r3
            goto Le5
        Lcd:
            int r8 = r8.getPaddingTop()
        Ld1:
            int r5 = r8 + r3
            r3 = r8
            goto Le5
        Ld5:
            int r5 = r8.getPaddingTop()
            int r8 = r8.getMeasuredHeight()
            int r8 = r8 - r3
            int r8 = r8 / 2
            int r8 = java.lang.Integer.max(r5, r8)
            goto Ld1
        Le5:
            r9.setBounds(r2, r3, r4, r5)
        Le8:
            r9.draw(r1)
        Leb:
            return r0
    }

    public final void c(android.graphics.Bitmap r3) {
            r2 = this;
            if (r3 == 0) goto L11
            android.graphics.Bitmap r0 = r2.f42386e
            if (r0 == 0) goto Lf
            boolean r1 = r0.isRecycled()
            if (r1 != 0) goto Lf
            r0.recycle()
        Lf:
            r2.f42386e = r3
        L11:
            return
    }

    public final android.graphics.drawable.Drawable getDrawableMask() {
            r0 = this;
            android.graphics.drawable.Drawable r0 = r0.f42382a
            return r0
    }

    public final java.lang.Integer getMaskHeight() {
            r1 = this;
            java.lang.Integer r0 = r1.f42384c
            if (r0 != 0) goto L13
            android.graphics.drawable.Drawable r1 = r1.f42382a
            if (r1 == 0) goto L11
            int r1 = r1.getIntrinsicHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L11:
            r1 = 0
            return r1
        L13:
            return r0
    }

    public final java.lang.Integer getMaskWidth() {
            r1 = this;
            java.lang.Integer r0 = r1.f42383b
            if (r0 != 0) goto L13
            android.graphics.drawable.Drawable r1 = r1.f42382a
            if (r1 == 0) goto L11
            int r1 = r1.getIntrinsicWidth()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L11:
            r1 = 0
            return r1
        L13:
            return r0
    }

    @Override // android.view.View
    public final void onDraw(android.graphics.Canvas r4) {
            r3 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onDraw(r4)
            android.graphics.Bitmap r0 = r3.f42386e
            if (r0 == 0) goto L2a
            android.graphics.Paint r0 = r3.f42387f
            if (r0 == 0) goto L2a
            if (r0 == 0) goto L17
            android.graphics.PorterDuffXfermode r1 = r3.f42388g
            r0.setXfermode(r1)
        L17:
            android.graphics.Bitmap r0 = r3.f42386e
            kotlin.jvm.internal.l.d(r0)
            android.graphics.Paint r1 = r3.f42387f
            r2 = 0
            r4.drawBitmap(r0, r2, r2, r1)
            android.graphics.Paint r3 = r3.f42387f
            if (r3 == 0) goto L2a
            r4 = 0
            r3.setXfermode(r4)
        L2a:
            return
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            if (r1 <= 0) goto L12
            if (r2 <= 0) goto L12
            android.graphics.drawable.Drawable r1 = r0.f42382a
            if (r1 == 0) goto L12
            android.graphics.Bitmap r1 = r0.b(r1)
            r0.c(r1)
        L12:
            return
    }

    public final void setMask(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            if (r0 == 0) goto L11
            android.content.Context r0 = r1.getContext()
            android.graphics.drawable.Drawable r2 = r0.getDrawable(r2)
            r1.setMask(r2)
        L11:
            return
    }

    public final void setMask(android.graphics.drawable.Drawable r2) {
            r1 = this;
            if (r2 == 0) goto Lb
            r1.f42382a = r2
            boolean r0 = r2 instanceof android.graphics.drawable.AnimationDrawable
            if (r0 == 0) goto Lb
            r2.setCallback(r1)
        Lb:
            android.graphics.drawable.Drawable r2 = r1.f42382a
            android.graphics.Bitmap r2 = r1.b(r2)
            r1.c(r2)
            r1.invalidate()
            return
    }

    public final void setMaskHeight(java.lang.Integer r2) {
            r1 = this;
            java.lang.Integer r0 = r1.f42384c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto Lf
            r1.f42384c = r2
            android.graphics.drawable.Drawable r2 = r1.f42382a
            r1.setMask(r2)
        Lf:
            return
    }

    public final void setMaskWidth(java.lang.Integer r2) {
            r1 = this;
            java.lang.Integer r0 = r1.f42383b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto Lf
            r1.f42383b = r2
            android.graphics.drawable.Drawable r2 = r1.f42382a
            r1.setMask(r2)
        Lf:
            return
    }

    public final void setPorterDuffXferMode(android.graphics.PorterDuff.Mode r2) {
            r1 = this;
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r2, r0)
            android.graphics.PorterDuffXfermode r0 = new android.graphics.PorterDuffXfermode
            r0.<init>(r2)
            r1.f42388g = r0
            return
    }
}
