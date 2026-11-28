package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PageHeaderActionButton extends com.apple.android.music.common.AbstractC3407a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f40611y = 0;
    public android.view.View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.apple.android.music.common.views.TintableImageView f40612x;

    public PageHeaderActionButton(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public PageHeaderActionButton(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public PageHeaderActionButton(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void c() {
            r3 = this;
            android.view.View r0 = r3.l
            if (r0 != 0) goto Ld
            r0 = 2131363419(0x7f0a065b, float:1.8346646E38)
            android.view.View r0 = r3.findViewById(r0)
            r3.l = r0
        Ld:
            com.apple.android.music.common.views.TintableImageView r0 = r3.f40612x
            if (r0 != 0) goto L1c
            r0 = 2131364424(0x7f0a0a48, float:1.8348685E38)
            android.view.View r0 = r3.findViewById(r0)
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r3.f40612x = r0
        L1c:
            android.view.View r0 = r3.l
            if (r0 == 0) goto L32
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131232755(0x7f0807f3, float:1.8081628E38)
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            r0.setBackground(r1)
        L32:
            com.apple.android.music.common.views.TintableImageView r0 = r3.f40612x
            if (r0 == 0) goto L48
            android.content.Context r3 = r3.getContext()
            android.content.res.Resources r3 = r3.getResources()
            r1 = 2131100724(0x7f060434, float:1.7813838E38)
            int r3 = r3.getColor(r1)
            r0.setTintColor(r3)
        L48:
            return
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void d() {
            r2 = this;
            com.apple.android.music.model.BaseContentItem r0 = r2.f40724a
            boolean r0 = r0.isDownloaded()
            if (r0 != 0) goto L20
            com.apple.android.music.model.BaseContentItem r0 = r2.f40724a
            boolean r0 = r0.isInLibrary()
            if (r0 == 0) goto L20
            com.apple.android.music.model.BaseContentItem r0 = r2.f40724a
            r1 = 1
            r0.setDownloading(r1)
            com.apple.android.music.model.BaseContentItem r0 = r2.f40724a
            r1 = 0
            r0.setLoading(r1)
            r0 = 2
            r2.setState(r0)
        L20:
            return
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void e() {
            r3 = this;
            android.view.View r0 = r3.l
            if (r0 != 0) goto Ld
            r0 = 2131363419(0x7f0a065b, float:1.8346646E38)
            android.view.View r0 = r3.findViewById(r0)
            r3.l = r0
        Ld:
            com.apple.android.music.common.views.TintableImageView r0 = r3.f40612x
            if (r0 != 0) goto L1c
            r0 = 2131364424(0x7f0a0a48, float:1.8348685E38)
            android.view.View r0 = r3.findViewById(r0)
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r3.f40612x = r0
        L1c:
            android.view.View r0 = r3.l
            if (r0 == 0) goto L32
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131232754(0x7f0807f2, float:1.8081626E38)
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            r0.setBackground(r1)
        L32:
            com.apple.android.music.common.views.TintableImageView r0 = r3.f40612x
            if (r0 == 0) goto L48
            android.content.Context r3 = r3.getContext()
            android.content.res.Resources r3 = r3.getResources()
            r1 = 2131099777(0x7f060081, float:1.7811917E38)
            int r3 = r3.getColor(r1)
            r0.setTintColor(r3)
        L48:
            return
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public int getBindingLayoutId() {
            r0 = this;
            r0 = 2131560363(0x7f0d07ab, float:1.8746096E38)
            return r0
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public void setDownloading(boolean r2) {
            r1 = this;
            com.apple.android.music.model.BaseContentItem r0 = r1.f40724a
            boolean r0 = r0.isInLibrary()
            if (r0 == 0) goto Lb
            super.setDownloading(r2)
        Lb:
            return
    }
}
