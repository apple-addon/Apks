package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class NowPlayingContentView extends android.widget.FrameLayout implements com.apple.android.music.common.InterfaceC3450b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f46083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f46084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.player.PlayerTransitionImageView f46085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.view.TextureView f46086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f46087e;

    public NowPlayingContentView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public NowPlayingContentView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public NowPlayingContentView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            r2.<init>(r3, r4, r5)
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.f46083a = r0
            r2.f46084b = r0
            r0 = 0
            r2.f46087e = r0
            com.apple.android.music.player.PlayerTransitionImageView r0 = new com.apple.android.music.player.PlayerTransitionImageView
            r0.<init>(r3, r4, r5)
            r2.f46085c = r0
            android.view.TextureView r1 = new android.view.TextureView
            r1.<init>(r3, r4, r5)
            r2.f46086d = r1
            r2.addView(r1)
            r2.addView(r0)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void e() {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.e()
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void f(p015ad.h r1, p199j7.a r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.f(r1, r2, r3, r4)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void g(p015ad.h r1, java.lang.String... r2) {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.g(r1, r2)
            return
    }

    public com.apple.android.music.player.PlayerTransitionImageView getArtworkView() {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            return r0
    }

    public float getCornerRadius() {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            float r0 = r0.getRadius()
            return r0
    }

    public float getVideoAspectRatio() {
            r0 = this;
            float r0 = r0.f46083a
            return r0
    }

    public android.view.TextureView getVideoDisplay() {
            r0 = this;
            android.view.TextureView r0 = r0.f46086d
            return r0
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void h(p015ad.h r1, p199j7.a r2, java.lang.String r3) {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.h(r1, r2, r3)
            return
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            android.view.TextureView r1 = r0.f46086d
            int r2 = r1.getMeasuredWidth()
            int r3 = r1.getMeasuredHeight()
            r4 = 0
            r1.layout(r4, r4, r2, r3)
            boolean r1 = r0.f46087e
            if (r1 != 0) goto L28
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            int r1 = r0.getMeasuredWidth()
            int r2 = r0.getMeasuredHeight()
            r0.layout(r4, r4, r1, r2)
            int r1 = r0.getMeasuredWidth()
            if (r1 <= 0) goto L28
            r0.getMeasuredHeight()
        L28:
            return
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int r9, int r10) {
            r8 = this;
            float r1 = r8.f46084b
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r6 = -2
            r7 = 1073741824(0x40000000, float:2.0)
            if (r1 < 0) goto L2a
            android.view.ViewGroup$LayoutParams r1 = r8.getLayoutParams()
            int r1 = r1.width
            if (r1 == r6) goto L2a
            int r1 = android.view.View.MeasureSpec.getSize(r9)
            float r1 = (float) r1
            float r2 = r8.f46084b
            float r1 = r1 / r2
            int r1 = (int) r1
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r7)
            r3 = 0
            r5 = 0
            com.apple.android.music.player.PlayerTransitionImageView r1 = r8.f46085c
            r0 = r8
            r2 = r9
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            goto L40
        L2a:
            int r1 = android.view.View.MeasureSpec.getSize(r10)
            float r1 = (float) r1
            float r2 = r8.f46084b
            float r1 = r1 * r2
            int r1 = (int) r1
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r7)
            r3 = 0
            r5 = 0
            com.apple.android.music.player.PlayerTransitionImageView r1 = r8.f46085c
            r0 = r8
            r4 = r10
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
        L40:
            android.view.ViewGroup$LayoutParams r1 = r8.getLayoutParams()
            int r1 = r1.width
            android.view.TextureView r2 = r8.f46086d
            if (r1 != r6) goto L62
            int r1 = android.view.View.MeasureSpec.getSize(r10)
            float r1 = (float) r1
            float r3 = r8.f46083a
            float r1 = r1 * r3
            int r1 = (int) r1
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r7)
            r3 = 0
            r5 = 0
            r0 = r2
            r2 = r1
            r1 = r0
            r0 = r8
            r4 = r10
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            goto L77
        L62:
            r1 = r2
            int r2 = android.view.View.MeasureSpec.getSize(r9)
            float r2 = (float) r2
            float r3 = r8.f46083a
            float r2 = r2 / r3
            int r2 = (int) r2
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r7)
            r3 = 0
            r5 = 0
            r0 = r8
            r2 = r9
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
        L77:
            boolean r2 = r8.f46087e
            if (r2 == 0) goto L87
            int r2 = r1.getMeasuredWidth()
            int r1 = r1.getMeasuredHeight()
            r8.setMeasuredDimension(r2, r1)
            return
        L87:
            com.apple.android.music.player.PlayerTransitionImageView r1 = r8.f46085c
            int r2 = r1.getMeasuredWidth()
            int r1 = r1.getMeasuredHeight()
            r8.setMeasuredDimension(r2, r1)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setBackgroundColor(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.setBackgroundColor(r1)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setCircularImage(boolean r1) {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.setCircularImage(r1)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setImageDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.setImageDrawable(r1)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setPlaceholderId(int r1) {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.setPlaceholderId(r1)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setScaleType(android.widget.ImageView.ScaleType r1) {
            r0 = this;
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.setScaleType(r1)
            return
    }

    public void setVideoAspectRatio(float r2) {
            r1 = this;
            float r0 = r1.f46083a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb
            r1.f46083a = r2
            r1.requestLayout()
        Lb:
            return
    }

    public void setVideoEnabled(boolean r2) {
            r1 = this;
            boolean r0 = r1.f46087e
            if (r0 == r2) goto L11
            com.apple.android.music.player.PlayerTransitionImageView r0 = r1.f46085c
            if (r2 == 0) goto Lc
            r1.removeView(r0)
            goto Lf
        Lc:
            r1.addView(r0)
        Lf:
            r1.f46087e = r2
        L11:
            return
    }

    public void setVideoThumbnailAspectRatio(float r1) {
            r0 = this;
            r0.f46084b = r1
            com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46085c
            r0.setAspectRatio(r1)
            r0.requestLayout()
            return
    }
}
