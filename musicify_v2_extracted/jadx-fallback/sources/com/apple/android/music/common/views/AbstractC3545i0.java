package com.apple.android.music.common.views;

/* JADX INFO: renamed from: com.apple.android.music.common.views.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3545i0 extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.common.views.CircleView f42597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.common.views.CircleProgressView f42598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.widget.ProgressBar f42599d;

    public AbstractC3545i0(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public AbstractC3545i0(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public AbstractC3545i0(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            int[] r0 = com.apple.android.music.P0.f38150o
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r5, r1)
            r4 = 0
            float r4 = r3.getDimension(r1, r4)
            int r4 = (int) r4
            r2.f42596a = r4
            r3.recycle()
            android.content.Context r3 = r2.getContext()
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            int r4 = r2.getLayoutResource()
            r5 = 1
            r3.inflate(r4, r2, r5)
            int r3 = r2.f42596a
            if (r3 == 0) goto L2c
            r2.setPadding(r3, r3, r3, r3)
        L2c:
            r3 = 2131364026(0x7f0a08ba, float:1.8347877E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CircleView r3 = (com.apple.android.music.common.views.CircleView) r3
            r2.f42597b = r3
            r3 = 2131364096(0x7f0a0900, float:1.834802E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CircleProgressView r3 = (com.apple.android.music.common.views.CircleProgressView) r3
            r2.f42598c = r3
            r4 = 0
            r3.setProgress(r4)
            r3 = 2131362194(0x7f0a0192, float:1.8344162E38)
            android.view.View r3 = r2.findViewById(r3)
            android.widget.ProgressBar r3 = (android.widget.ProgressBar) r3
            r2.f42599d = r3
            android.graphics.drawable.Drawable r3 = r3.getIndeterminateDrawable()
            android.content.Context r2 = r2.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r4 = 2131099777(0x7f060081, float:1.7811917E38)
            int r2 = r2.getColor(r4)
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_ATOP
            r3.setColorFilter(r2, r4)
            return
    }

    public int getLayoutResource() {
            r0 = this;
            r0 = 2131560364(0x7f0d07ac, float:1.8746098E38)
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
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131099722(0x7f06004a, float:1.7811805E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent r5) {
            r4 = this;
            super.onPopulateAccessibilityEvent(r5)
            com.apple.android.music.common.views.CircleProgressView r0 = r4.f42598c
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L4a
            com.apple.android.music.common.views.CircleProgressView r0 = r4.f42598c
            float r0 = r0.getProgress()
            int r0 = (int) r0
            android.content.res.Resources r1 = r4.getResources()     // Catch: java.lang.Exception -> L28
            int r2 = r0 * 100
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L28
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L28
            r3 = 2132019154(0x7f1407d2, float:1.9676635E38)
            java.lang.String r4 = r1.getString(r3, r2)     // Catch: java.lang.Exception -> L28
            goto L3d
        L28:
            android.content.res.Resources r4 = r4.getResources()
            int r0 = r0 * 100
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            r1 = 2132017732(0x7f140244, float:1.967375E38)
            java.lang.String r4 = r4.getString(r1, r0)
        L3d:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L4a
            java.util.List r5 = r5.getText()
            r5.add(r4)
        L4a:
            return
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int r2, android.os.Bundle r3) {
            r1 = this;
            r0 = 16
            if (r2 == r0) goto L5
            goto L12
        L5:
            boolean r0 = r1.isClickable()
            if (r0 != 0) goto L17
            boolean r0 = r1.isLongClickable()
            if (r0 == 0) goto L12
            goto L17
        L12:
            boolean r1 = super.performAccessibilityAction(r2, r3)
            return r1
        L17:
            boolean r2 = r1.isFocusable()
            if (r2 == 0) goto L26
            boolean r2 = r1.isFocused()
            if (r2 != 0) goto L26
            r1.requestFocus()
        L26:
            r1.performClick()
            r1 = 1
            return r1
    }

    public void setPaused(boolean r1) {
            r0 = this;
            return
    }

    public void setProgress(float r4) {
            r3 = this;
            com.apple.android.music.common.views.CircleProgressView r0 = r3.f42598c
            if (r0 == 0) goto L1b
            r1 = 0
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 <= 0) goto L16
            android.widget.ProgressBar r0 = r3.f42599d
            r1 = 8
            r0.setVisibility(r1)
            com.apple.android.music.common.views.CircleProgressView r3 = r3.f42598c
            r3.setProgress(r4)
            return
        L16:
            if (r2 != 0) goto L1b
            r0.setProgress(r1)
        L1b:
            return
    }

    public void setTint(int r2) {
            r1 = this;
            r0 = 3
            float[] r0 = new float[r0]
            r0 = {x0016: FILL_ARRAY_DATA , data: [1065353216, 1065353216, 1056964608} // fill-array
            android.graphics.Color.colorToHSV(r2, r0)
            int r2 = android.graphics.Color.HSVToColor(r0)
            com.apple.android.music.common.views.CircleView r1 = r1.f42597b
            if (r1 == 0) goto L14
            r1.setColor(r2)
        L14:
            return
    }
}
