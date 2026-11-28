package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020\u00068$X¤\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010*\u001a\u00020\u00068$X¤\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u0014\u0010,\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0014\u0010.\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b-\u0010'R\u0014\u00100\u001a\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b/\u0010'¨\u00061"}, d2 = {"Lcom/apple/android/music/common/views/s0;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isPaused", "", "setPaused", "(Z)V", "", "progress", "setProgress", "(F)V", "tint", "setTint", "(I)V", "Lcom/apple/android/music/common/views/CircleProgressView;", "b", "Lcom/apple/android/music/common/views/CircleProgressView;", "getCircleProgress", "()Lcom/apple/android/music/common/views/CircleProgressView;", "setCircleProgress", "(Lcom/apple/android/music/common/views/CircleProgressView;)V", "circleProgress", "Landroid/widget/ProgressBar;", "c", "Landroid/widget/ProgressBar;", "getBufferingLoader", "()Landroid/widget/ProgressBar;", "setBufferingLoader", "(Landroid/widget/ProgressBar;)V", "bufferingLoader", "getProgressIconResource", "()I", "progressIconResource", "getPauseIconResource", "pauseIconResource", "getLayoutResource", "layoutResource", "getTintColor", "tintColor", "getPressedColor", "pressedColor", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class s0 extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.views.CircleView f42663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.views.CircleProgressView f42664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.widget.ProgressBar f42665c;

    public s0(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public s0(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public s0(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3, r4, r5)
            int[] r0 = com.apple.android.music.P0.f38150o
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r5, r1)
            java.lang.String r4 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r4 = 0
            float r5 = r3.getDimension(r1, r4)
            int r5 = (int) r5
            r3.recycle()
            android.content.Context r3 = r2.getContext()
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r0 = r2.getLayoutResource()
            r1 = 1
            r3.inflate(r0, r2, r1)
            if (r5 == 0) goto L32
            r2.setPadding(r5, r5, r5, r5)
        L32:
            r3 = 2131364026(0x7f0a08ba, float:1.8347877E38)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.android.music.common.views.CircleView"
            kotlin.jvm.internal.l.e(r3, r5)
            com.apple.android.music.common.views.CircleView r3 = (com.apple.android.music.common.views.CircleView) r3
            r2.f42663a = r3
            r3 = 2131364096(0x7f0a0900, float:1.834802E38)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.String r5 = "null cannot be cast to non-null type com.apple.android.music.common.views.CircleProgressView"
            kotlin.jvm.internal.l.e(r3, r5)
            com.apple.android.music.common.views.CircleProgressView r3 = (com.apple.android.music.common.views.CircleProgressView) r3
            r2.f42664b = r3
            r3.setProgress(r4)
            r3 = 2131362194(0x7f0a0192, float:1.8344162E38)
            android.view.View r3 = r2.findViewById(r3)
            java.lang.String r4 = "null cannot be cast to non-null type android.widget.ProgressBar"
            kotlin.jvm.internal.l.e(r3, r4)
            android.widget.ProgressBar r3 = (android.widget.ProgressBar) r3
            r2.f42665c = r3
            android.content.Context r3 = r2.getContext()
            r4 = 2131099777(0x7f060081, float:1.7811917E38)
            int r3 = r3.getColor(r4)
            android.widget.ProgressBar r2 = r2.f42665c
            if (r2 == 0) goto L7f
            android.graphics.drawable.Drawable r2 = r2.getIndeterminateDrawable()
            if (r2 == 0) goto L7f
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r2.setColorFilter(r3, r4)
        L7f:
            return
    }

    public /* synthetic */ s0(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    private final void setPaused(boolean r1) {
            r0 = this;
            return
    }

    public final android.widget.ProgressBar getBufferingLoader() {
            r0 = this;
            android.widget.ProgressBar r0 = r0.f42665c
            return r0
    }

    public final com.apple.android.music.common.views.CircleProgressView getCircleProgress() {
            r0 = this;
            com.apple.android.music.common.views.CircleProgressView r0 = r0.f42664b
            return r0
    }

    public int getLayoutResource() {
            r0 = this;
            r0 = 2131560320(0x7f0d0780, float:1.8746009E38)
            return r0
    }

    public abstract int getPauseIconResource();

    public int getPressedColor() {
            r0 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            return r0
    }

    public abstract int getProgressIconResource();

    public int getTintColor() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            r0 = 2131099722(0x7f06004a, float:1.7811805E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onInitializeAccessibilityEvent(r2)
            return
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent r5) {
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onPopulateAccessibilityEvent(r5)
            com.apple.android.music.common.views.CircleProgressView r0 = r4.f42664b
            if (r0 == 0) goto L5b
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L5b
            com.apple.android.music.common.views.CircleProgressView r0 = r4.f42664b
            if (r0 == 0) goto L1c
            float r0 = r0.getProgress()
            int r0 = (int) r0
            goto L1d
        L1c:
            r0 = 0
        L1d:
            android.content.res.Resources r1 = r4.getResources()     // Catch: java.lang.Exception -> L36
            int r2 = r0 * 100
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L36
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L36
            r3 = 2132019154(0x7f1407d2, float:1.9676635E38)
            java.lang.String r1 = r1.getString(r3, r2)     // Catch: java.lang.Exception -> L36
            kotlin.jvm.internal.l.d(r1)     // Catch: java.lang.Exception -> L36
            goto L4e
        L36:
            android.content.res.Resources r4 = r4.getResources()
            int r0 = r0 * 100
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2132017732(0x7f140244, float:1.967375E38)
            java.lang.String r1 = r4.getString(r1, r0)
            kotlin.jvm.internal.l.d(r1)
        L4e:
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 != 0) goto L5b
            java.util.List r4 = r5.getText()
            r4.add(r1)
        L5b:
            return
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 16
            if (r2 != r0) goto L2a
            boolean r0 = r1.isClickable()
            if (r0 != 0) goto L16
            boolean r0 = r1.isLongClickable()
            if (r0 == 0) goto L11
            goto L16
        L11:
            boolean r1 = super.performAccessibilityAction(r2, r3)
            return r1
        L16:
            boolean r2 = r1.isFocusable()
            if (r2 == 0) goto L25
            boolean r2 = r1.isFocused()
            if (r2 != 0) goto L25
            r1.requestFocus()
        L25:
            r1.performClick()
            r1 = 1
            return r1
        L2a:
            boolean r1 = super.performAccessibilityAction(r2, r3)
            return r1
    }

    public final void setBufferingLoader(android.widget.ProgressBar r1) {
            r0 = this;
            r0.f42665c = r1
            return
    }

    public final void setCircleProgress(com.apple.android.music.common.views.CircleProgressView r1) {
            r0 = this;
            r0.f42664b = r1
            return
    }

    public final void setProgress(float r4) {
            r3 = this;
            com.apple.android.music.common.views.CircleProgressView r0 = r3.f42664b
            if (r0 == 0) goto L21
            r1 = 0
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 <= 0) goto L1a
            android.widget.ProgressBar r0 = r3.f42665c
            if (r0 == 0) goto L12
            r1 = 8
            r0.setVisibility(r1)
        L12:
            com.apple.android.music.common.views.CircleProgressView r3 = r3.f42664b
            if (r3 == 0) goto L21
            r3.setProgress(r4)
            return
        L1a:
            int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r3 != 0) goto L21
            r0.setProgress(r1)
        L21:
            return
    }

    public final void setTint(int r2) {
            r1 = this;
            r0 = 3
            float[] r0 = new float[r0]
            r0 = {x0016: FILL_ARRAY_DATA , data: [1065353216, 1065353216, 1056964608} // fill-array
            android.graphics.Color.colorToHSV(r2, r0)
            int r2 = android.graphics.Color.HSVToColor(r0)
            com.apple.android.music.common.views.CircleView r1 = r1.f42663a
            if (r1 == 0) goto L14
            r1.setColor(r2)
        L14:
            return
    }
}
