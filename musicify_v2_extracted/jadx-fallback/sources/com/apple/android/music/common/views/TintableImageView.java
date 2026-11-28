package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class TintableImageView extends p330q.C5736o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f42476f = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.content.res.ColorStateList f42477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f42478e;

    static {
            r0 = 2130969906(0x7f040532, float:1.7548507E38)
            int[] r0 = new int[]{r0}
            com.apple.android.music.common.views.TintableImageView.f42476f = r0
            return
    }

    public TintableImageView(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public TintableImageView(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            r2.<init>(r3, r4)
            int[] r0 = com.apple.android.music.P0.f38153r
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r1, r1)
            android.content.res.ColorStateList r4 = r3.getColorStateList(r1)
            r2.f42477d = r4
            r3.recycle()
            android.content.res.ColorStateList r3 = r2.f42477d
            if (r3 == 0) goto L22
            int[] r4 = r2.getDrawableState()
            int r3 = r3.getColorForState(r4, r1)
            r2.setColorFilter(r3)
        L22:
            return
    }

    public TintableImageView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            int[] r0 = com.apple.android.music.P0.f38153r
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r5, r1)
            android.content.res.ColorStateList r4 = r3.getColorStateList(r1)
            r2.f42477d = r4
            r3.recycle()
            android.content.res.ColorStateList r3 = r2.f42477d
            if (r3 == 0) goto L22
            int[] r4 = r2.getDrawableState()
            int r3 = r3.getColorForState(r4, r1)
            r2.setColorFilter(r3)
        L22:
            return
    }

    @Override // p330q.C5736o, android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
            r3 = this;
            super.drawableStateChanged()
            android.content.res.ColorStateList r0 = r3.f42477d
            if (r0 == 0) goto L1b
            boolean r0 = r0.isStateful()
            if (r0 == 0) goto L1b
            android.content.res.ColorStateList r0 = r3.f42477d
            int[] r1 = r3.getDrawableState()
            r2 = 0
            int r0 = r0.getColorForState(r1, r2)
            r3.setColorFilter(r0)
        L1b:
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int r1) {
            r0 = this;
            int r1 = r1 + 1
            int[] r1 = super.onCreateDrawableState(r1)
            boolean r0 = r0.f42478e
            if (r0 == 0) goto Lf
            int[] r0 = com.apple.android.music.common.views.TintableImageView.f42476f
            android.view.View.mergeDrawableStates(r1, r0)
        Lf:
            return r1
    }

    public void setColorFilter(android.content.res.ColorStateList r3) {
            r2 = this;
            r2.f42477d = r3
            int[] r0 = r2.getDrawableState()
            r1 = 0
            int r3 = r3.getColorForState(r0, r1)
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.SRC_ATOP
            super.setColorFilter(r3, r0)
            return
    }

    public void setDarkColorState(boolean r2) {
            r1 = this;
            boolean r0 = r1.f42478e
            if (r0 == r2) goto L6
            r1.f42478e = r2
        L6:
            r1.refreshDrawableState()
            return
    }

    public void setTintColor(int r4) {
            r3 = this;
            android.content.res.Resources r0 = r3.getResources()
            r1 = 2131099903(0x7f0600ff, float:1.7812172E38)
            int r0 = r0.getColor(r1)
            r1 = -16842919(0xfffffffffefeff59, float:-1.6947488E38)
            int[] r1 = new int[]{r1}
            r2 = 16842919(0x10100a7, float:2.3694026E-38)
            int[] r2 = new int[]{r2}
            int[][] r1 = new int[][]{r1, r2}
            int[] r4 = new int[]{r4, r0}
            android.content.res.ColorStateList r0 = new android.content.res.ColorStateList
            r0.<init>(r1, r4)
            r3.setColorFilter(r0)
            return
    }
}
