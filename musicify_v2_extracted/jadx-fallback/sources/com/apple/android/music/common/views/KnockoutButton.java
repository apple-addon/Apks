package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/common/views/KnockoutButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KnockoutButton extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f42355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.graphics.Paint f42356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.Bitmap f42357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.Bitmap f42358d;

    public KnockoutButton(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public KnockoutButton(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public KnockoutButton(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            android.graphics.Paint r2 = new android.graphics.Paint
            r3 = 1
            r2.<init>(r3)
            android.graphics.PorterDuffXfermode r4 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.DST_OUT
            r4.<init>(r0)
            r2.setXfermode(r4)
            r1.f42355a = r2
            android.graphics.Paint r2 = new android.graphics.Paint
            r4 = 3
            r2.<init>(r4)
            r1.f42356b = r2
            r2 = 0
            r1.setLayerType(r3, r2)
            r2 = 0
            r1.setWillNotDraw(r2)
            return
    }

    public /* synthetic */ KnockoutButton(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r1) {
            r0 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.view.View
    @android.annotation.SuppressLint({"MissingSuperCall"})
    public final void draw(android.graphics.Canvas r9) {
            r8 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.l.g(r9, r0)
            int r0 = r8.getWidth()
            if (r0 <= 0) goto Lc0
            int r0 = r8.getHeight()
            if (r0 > 0) goto L13
            goto Lc0
        L13:
            android.graphics.Bitmap r0 = r8.f42357c
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2f
            int r3 = r0.getWidth()
            int r4 = r8.getWidth()
            if (r3 != r4) goto L2f
            int r0 = r0.getHeight()
            int r3 = r8.getHeight()
            if (r0 == r3) goto L2e
            goto L2f
        L2e:
            r1 = r2
        L2f:
            if (r1 == 0) goto L49
            android.graphics.Bitmap r0 = r8.f42357c
            if (r0 == 0) goto L38
            r0.recycle()
        L38:
            int r0 = r8.getWidth()
            int r3 = r8.getHeight()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r3, r4)
            r8.f42357c = r0
            goto L5d
        L49:
            android.graphics.Bitmap r0 = r8.f42357c
            if (r0 != 0) goto L5d
            int r0 = r8.getWidth()
            int r3 = r8.getHeight()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r0, r3, r4)
            r8.f42357c = r0
        L5d:
            if (r1 != 0) goto L77
            android.graphics.Bitmap r1 = r8.f42358d
            if (r1 != 0) goto L64
            goto L77
        L64:
            if (r1 != 0) goto L8e
            int r1 = r8.getWidth()
            int r3 = r8.getHeight()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r1, r3, r4)
            r8.f42358d = r1
            goto L8e
        L77:
            android.graphics.Bitmap r1 = r8.f42358d
            if (r1 == 0) goto L7e
            r1.recycle()
        L7e:
            int r1 = r8.getWidth()
            int r3 = r8.getHeight()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r1, r3, r4)
            r8.f42358d = r1
        L8e:
            r0.eraseColor(r2)
            r1.eraseColor(r2)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r0)
            android.graphics.Canvas r4 = new android.graphics.Canvas
            r4.<init>(r1)
            android.graphics.drawable.Drawable r5 = r8.getBackground()
            if (r5 == 0) goto Lb2
            int r6 = r8.getWidth()
            int r7 = r8.getHeight()
            r5.setBounds(r2, r2, r6, r7)
            r5.draw(r3)
        Lb2:
            super.dispatchDraw(r4)
            android.graphics.Paint r2 = r8.f42355a
            r4 = 0
            r3.drawBitmap(r1, r4, r4, r2)
            android.graphics.Paint r8 = r8.f42356b
            r9.drawBitmap(r0, r4, r4, r8)
        Lc0:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            android.graphics.Bitmap r0 = r1.f42357c
            if (r0 == 0) goto La
            r0.recycle()
        La:
            android.graphics.Bitmap r0 = r1.f42358d
            if (r0 == 0) goto L11
            r0.recycle()
        L11:
            r0 = 0
            r1.f42357c = r0
            r1.f42358d = r0
            return
    }

    @Override // android.view.View
    public final void onSizeChanged(int r1, int r2, int r3, int r4) {
            r0 = this;
            super.onSizeChanged(r1, r2, r3, r4)
            if (r1 <= 0) goto L23
            if (r2 <= 0) goto L23
            android.graphics.Bitmap r3 = r0.f42357c
            if (r3 == 0) goto Le
            r3.recycle()
        Le:
            android.graphics.Bitmap r3 = r0.f42358d
            if (r3 == 0) goto L15
            r3.recycle()
        L15:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r1, r2, r3)
            r0.f42357c = r4
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r1, r2, r3)
            r0.f42358d = r1
        L23:
            return
    }
}
