package com.apple.android.music.download.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016¨\u0006 "}, d2 = {"Lcom/apple/android/music/download/views/SwipingDownloadProgressButton;", "Lcom/apple/android/music/common/views/s0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "loading", "", "setLoading", "(Z)V", "", "progress", "setDownloadProgress", "(F)V", "getLayoutResource", "()I", "layoutResource", "getProgressIconResource", "progressIconResource", "getPauseIconResource", "pauseIconResource", "getTintColor", "tintColor", "getPressedColor", "pressedColor", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SwipingDownloadProgressButton extends com.apple.android.music.common.views.s0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f43061d = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Dh.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.download.views.SwipingDownloadProgressButton f43062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f43063b;

        public a(com.apple.android.music.download.views.SwipingDownloadProgressButton r1, float r2) {
                r0 = this;
                r0.<init>()
                r0.f43062a = r1
                r0.f43063b = r2
                return
        }

        @Override // Dh.e
        public final void accept(java.lang.Object r2) {
                r1 = this;
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r2 = com.apple.android.music.download.views.SwipingDownloadProgressButton.f43061d
                com.apple.android.music.download.views.SwipingDownloadProgressButton r2 = r1.f43062a
                com.apple.android.music.common.views.CircleView r0 = r2.f42663a
                com.apple.android.music.utils.f1.n(r0)
                float r1 = r1.f43063b
                r2.setProgress(r1)
                return
        }
    }

    public SwipingDownloadProgressButton(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public SwipingDownloadProgressButton(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public SwipingDownloadProgressButton(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            return
    }

    @Override // com.apple.android.music.common.views.s0
    public int getLayoutResource() {
            r0 = this;
            r0 = 2131560318(0x7f0d077e, float:1.8746005E38)
            return r0
    }

    @Override // com.apple.android.music.common.views.s0
    public int getPauseIconResource() {
            r0 = this;
            r0 = 2131231792(0x7f080430, float:1.8079675E38)
            return r0
    }

    @Override // com.apple.android.music.common.views.s0
    public int getPressedColor() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    @Override // com.apple.android.music.common.views.s0
    public int getProgressIconResource() {
            r0 = this;
            r0 = 2131231793(0x7f080431, float:1.8079677E38)
            return r0
    }

    @Override // com.apple.android.music.common.views.s0
    public int getTintColor() {
            r1 = this;
            android.content.Context r1 = r1.getContext()
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    public final void setDownloadProgress(float r3) {
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L21
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Mh.k r0 = p522zh.m.g(r0)
            zh.l r1 = p502yh.a.a()
            Mh.o r0 = r0.l(r1)
            com.apple.android.music.download.views.SwipingDownloadProgressButton$a r1 = new com.apple.android.music.download.views.SwipingDownloadProgressButton$a
            r1.<init>(r2, r3)
            Fh.a$j r2 = Fh.a.f4432e
            r0.j(r1, r2)
            return
        L21:
            r2.setProgress(r0)
            com.apple.android.music.common.views.CircleView r2 = r2.f42663a
            com.apple.android.music.utils.f1.m(r2)
            return
    }

    public final void setLoading(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L3
            goto Lc
        L3:
            android.widget.ProgressBar r0 = r0.f42665c
            if (r0 == 0) goto Lc
            r1 = 8
            r0.setVisibility(r1)
        Lc:
            return
    }
}
