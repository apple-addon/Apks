package com.apple.android.music.collection.mediaapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;", "Lcom/apple/android/music/common/views/i0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getLayoutResource", "()I", "getProgressIconResource", "getPauseIconResource", "getTintColor", "getPressedColor", "visibility", "", "setVisibility", "(I)V", "", "progress", "setPreviewProgress", "(F)V", "Landroid/view/ViewGroup;", "e", "Landroid/view/ViewGroup;", "getRootView", "()Landroid/view/ViewGroup;", "setRootView", "(Landroid/view/ViewGroup;)V", "rootView", "Lcom/apple/android/music/common/views/TintableImageView;", "f", "Lcom/apple/android/music/common/views/TintableImageView;", "getCenterImage", "()Lcom/apple/android/music/common/views/TintableImageView;", "setCenterImage", "(Lcom/apple/android/music/common/views/TintableImageView;)V", "centerImage", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreviewProgressView extends com.apple.android.music.common.views.AbstractC3545i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.view.ViewGroup f39342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.common.views.TintableImageView f39343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f39344g;

    public PreviewProgressView(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r2 = r2.getResources()
            r0 = 17170444(0x106000c, float:2.4611947E-38)
            int r2 = r2.getColor(r0)
            r1.f39344g = r2
            r2 = 2131364186(0x7f0a095a, float:1.8348202E38)
            android.view.View r2 = r1.findViewById(r2)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r1.f39342e = r2
            r2 = 2131363455(0x7f0a067f, float:1.834672E38)
            android.view.View r2 = r1.findViewById(r2)
            com.apple.android.music.common.views.TintableImageView r2 = (com.apple.android.music.common.views.TintableImageView) r2
            r1.f39343f = r2
            r1.a()
            return
    }

    public PreviewProgressView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 17170444(0x106000c, float:2.4611947E-38)
            int r1 = r1.getColor(r2)
            r0.f39344g = r1
            r1 = 2131364186(0x7f0a095a, float:1.8348202E38)
            android.view.View r1 = r0.findViewById(r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0.f39342e = r1
            r1 = 2131363455(0x7f0a067f, float:1.834672E38)
            android.view.View r1 = r0.findViewById(r1)
            com.apple.android.music.common.views.TintableImageView r1 = (com.apple.android.music.common.views.TintableImageView) r1
            r0.f39343f = r1
            r0.a()
            return
    }

    public PreviewProgressView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 17170444(0x106000c, float:2.4611947E-38)
            int r1 = r1.getColor(r2)
            r0.f39344g = r1
            r1 = 2131364186(0x7f0a095a, float:1.8348202E38)
            android.view.View r1 = r0.findViewById(r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r0.f39342e = r1
            r1 = 2131363455(0x7f0a067f, float:1.834672E38)
            android.view.View r1 = r0.findViewById(r1)
            com.apple.android.music.common.views.TintableImageView r1 = (com.apple.android.music.common.views.TintableImageView) r1
            r0.f39343f = r1
            r0.a()
            return
    }

    public final void a() {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            r1 = 2131231603(0x7f080373, float:1.8079292E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            boolean r1 = r0 instanceof android.graphics.drawable.GradientDrawable
            if (r1 == 0) goto L29
            r1 = r0
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            android.graphics.drawable.Drawable r1 = r1.mutate()
            java.lang.String r2 = "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable"
            kotlin.jvm.internal.l.e(r1, r2)
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            int r2 = r4.f39344g
            r3 = 1050924810(0x3ea3d70a, float:0.32)
            int r2 = com.apple.android.music.utils.F.e(r3, r2)
            r1.setColor(r2)
        L29:
            android.view.ViewGroup r4 = r4.f39342e
            if (r4 == 0) goto L30
            r4.setBackground(r0)
        L30:
            return
    }

    public final com.apple.android.music.common.views.TintableImageView getCenterImage() {
            r0 = this;
            com.apple.android.music.common.views.TintableImageView r0 = r0.f39343f
            return r0
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getLayoutResource() {
            r0 = this;
            r0 = 2131558530(0x7f0d0082, float:1.8742378E38)
            return r0
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getPauseIconResource() {
            r0 = this;
            r0 = 2131231792(0x7f080430, float:1.8079675E38)
            return r0
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getPressedColor() {
            r1 = this;
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131100772(0x7f060464, float:1.7813935E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getProgressIconResource() {
            r0 = this;
            r0 = 2131231793(0x7f080431, float:1.8079677E38)
            return r0
    }

    @Override // android.view.View
    public final android.view.ViewGroup getRootView() {
            r0 = this;
            android.view.ViewGroup r0 = r0.f39342e
            return r0
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getTintColor() {
            r1 = this;
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131100754(0x7f060452, float:1.7813898E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    public final void setCenterImage(com.apple.android.music.common.views.TintableImageView r1) {
            r0 = this;
            r0.f39343f = r1
            return
    }

    public final void setPreviewProgress(float r2) {
            r1 = this;
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8
            r1.setProgress(r2)
        L8:
            return
    }

    public final void setRootView(android.view.ViewGroup r1) {
            r0 = this;
            r0.f39342e = r1
            return
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
            r0 = this;
            super.setVisibility(r1)
            com.apple.android.music.common.views.CircleView r0 = r0.f42597b
            if (r0 == 0) goto La
            r0.setVisibility(r1)
        La:
            return
    }
}
