package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/common/SwipingTrackActionButton;", "Lcom/apple/android/music/common/SwipingAddDownloadStateButton;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getBindingLayoutId", "()I", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SwipingTrackActionButton extends com.apple.android.music.common.SwipingAddDownloadStateButton {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final /* synthetic */ int f40699Q = 0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public com.apple.android.music.common.views.TintableImageView f40700M;

    public SwipingTrackActionButton(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public SwipingTrackActionButton(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public SwipingTrackActionButton(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            return
    }

    public static final boolean r(long r1, boolean r3, boolean r4, float r5, int r6) {
            boolean r0 = com.apple.android.music.download.controller.a.m()
            if (r0 == 0) goto L7
            goto L30
        L7:
            if (r3 != 0) goto L30
            if (r4 != 0) goto L30
            r3 = 0
            int r4 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r4 <= 0) goto L11
            goto L30
        L11:
            r4 = 4
            if (r6 == r4) goto L30
            r4 = 3
            if (r6 != r4) goto L18
            goto L30
        L18:
            r4 = 2
            if (r6 != r4) goto L21
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 > 0) goto L30
            r1 = 1
            return r1
        L21:
            t8.e$a r3 = p398t8.e.f76164b
            t8.e r3 = r3.a()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            boolean r1 = r3.b(r1)
            return r1
        L30:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public final void e() {
            r2 = this;
            com.apple.android.music.common.views.TintableImageView r0 = r2.f40700M
            if (r0 != 0) goto L14
            r0 = 2131361890(0x7f0a0062, float:1.8343545E38)
            android.view.View r0 = r2.findViewById(r0)
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.common.views.TintableImageView"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r2.f40700M = r0
        L14:
            com.apple.android.music.common.views.TintableImageView r0 = r2.f40700M
            if (r0 == 0) goto L2a
            android.content.Context r2 = r2.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r1 = 2131100731(0x7f06043b, float:1.7813852E38)
            int r2 = r2.getColor(r1)
            r0.setTintColor(r2)
        L2a:
            return
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public final void g() {
            r2 = this;
            com.apple.android.music.common.views.TintableImageView r0 = r2.f40700M
            if (r0 != 0) goto L14
            r0 = 2131361890(0x7f0a0062, float:1.8343545E38)
            android.view.View r0 = r2.findViewById(r0)
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.common.views.TintableImageView"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r2.f40700M = r0
        L14:
            com.apple.android.music.common.views.TintableImageView r0 = r2.f40700M
            if (r0 == 0) goto L2a
            android.content.Context r2 = r2.getContext()
            android.content.res.Resources r2 = r2.getResources()
            r1 = 2131099777(0x7f060081, float:1.7811917E38)
            int r2 = r2.getColor(r1)
            r0.setTintColor(r2)
        L2a:
            return
    }

    @Override // com.apple.android.music.common.SwipingAddDownloadStateButton
    public int getBindingLayoutId() {
            r0 = this;
            r0 = 2131560321(0x7f0d0781, float:1.874601E38)
            return r0
    }
}
