package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/common/SwipingPageHeaderActionButton;", "Lcom/apple/android/music/common/SwipingAddDownloadStateButton;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getBindingLayoutId", "()I", "", "isDownloading", "", "setDownloading", "(Z)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SwipingPageHeaderActionButton extends com.apple.android.music.common.SwipingAddDownloadStateButton {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.view.View f40697M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public com.apple.android.music.common.views.TintableImageView f40698Q;

    public SwipingPageHeaderActionButton(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public SwipingPageHeaderActionButton(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public SwipingPageHeaderActionButton(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            return
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public final void e() {
            r3 = this;
            r3.r()
            android.view.View r0 = r3.f40697M
            if (r0 == 0) goto L17
            if (r0 == 0) goto L17
            android.content.Context r1 = r3.getContext()
            r2 = 2131232755(0x7f0807f3, float:1.8081628E38)
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            r0.setBackground(r1)
        L17:
            com.apple.android.music.common.views.TintableImageView r0 = r3.f40698Q
            if (r0 == 0) goto L2b
            if (r0 == 0) goto L2b
            android.content.Context r3 = r3.getContext()
            r1 = 2131100724(0x7f060434, float:1.7813838E38)
            int r3 = r3.getColor(r1)
            r0.setTintColor(r3)
        L2b:
            return
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public final void f() {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.getItem()
            r1 = 1
            if (r0 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L14
            boolean r0 = r0.isDownloaded()
            if (r0 != r1) goto L14
            return
        L14:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.getItem()
            if (r0 == 0) goto L2a
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L2a
            boolean r0 = r0.getInMyLibrary()
            if (r0 != r1) goto L2a
            r0 = 2
            r2.setNewState(r0)
        L2a:
            return
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public final void g() {
            r3 = this;
            r3.r()
            android.view.View r0 = r3.f40697M
            if (r0 == 0) goto L17
            if (r0 == 0) goto L17
            android.content.Context r1 = r3.getContext()
            r2 = 2131232754(0x7f0807f2, float:1.8081626E38)
            android.graphics.drawable.Drawable r1 = r1.getDrawable(r2)
            r0.setBackground(r1)
        L17:
            com.apple.android.music.common.views.TintableImageView r0 = r3.f40698Q
            if (r0 == 0) goto L2b
            if (r0 == 0) goto L2b
            android.content.Context r3 = r3.getContext()
            r1 = 2131099777(0x7f060081, float:1.7811917E38)
            int r3 = r3.getColor(r1)
            r0.setTintColor(r3)
        L2b:
            return
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public int getBindingLayoutId() {
            r0 = this;
            r0 = 2131560319(0x7f0d077f, float:1.8746007E38)
            return r0
    }

    public final void r() {
            r2 = this;
            android.view.View r0 = r2.f40697M
            if (r0 != 0) goto Ld
            r0 = 2131363419(0x7f0a065b, float:1.8346646E38)
            android.view.View r0 = r2.findViewById(r0)
            r2.f40697M = r0
        Ld:
            com.apple.android.music.common.views.TintableImageView r0 = r2.f40698Q
            if (r0 != 0) goto L21
            r0 = 2131364424(0x7f0a0a48, float:1.8348685E38)
            android.view.View r0 = r2.findViewById(r0)
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.common.views.TintableImageView"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r2.f40698Q = r0
        L21:
            return
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public void setDownloading(boolean r3) {
            r2 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.getItem()
            if (r0 == 0) goto L16
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L16
            boolean r0 = r0.getInMyLibrary()
            r1 = 1
            if (r0 != r1) goto L16
            super.setDownloading(r3)
        L16:
            return
    }
}
