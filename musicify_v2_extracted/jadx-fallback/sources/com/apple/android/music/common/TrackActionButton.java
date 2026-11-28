package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TrackActionButton extends com.apple.android.music.common.AbstractC3407a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f40705x = 0;
    public com.apple.android.music.common.views.TintableImageView l;

    public TrackActionButton(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public TrackActionButton(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public TrackActionButton(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public static java.lang.String i(float r1, android.content.Context r2) {
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            r1 = 2132019916(0x7f140acc, float:1.967818E38)
            java.lang.String r1 = r2.getString(r1)
            return r1
        Le:
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r0
            int r1 = (int) r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            r0 = 2132019130(0x7f1407ba, float:1.9676586E38)
            java.lang.String r1 = r2.getString(r0, r1)
            return r1
    }

    public static boolean j(com.apple.android.music.model.BaseContentItem r1, boolean r2, boolean r3, float r4) {
            r0 = 0
            if (r1 == 0) goto L1d
            if (r2 != 0) goto L1d
            if (r3 == 0) goto L8
            goto L1d
        L8:
            boolean r2 = r1.isLoading()
            r3 = 1
            if (r2 == 0) goto L10
            return r3
        L10:
            boolean r1 = r1.isDownloaded()
            if (r1 == 0) goto L17
            return r0
        L17:
            r1 = 0
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 <= 0) goto L1d
            return r3
        L1d:
            return r0
    }

    public static boolean k(com.apple.android.music.model.BaseContentItem r2, boolean r3, boolean r4, float r5) {
            boolean r0 = com.apple.android.music.download.controller.a.m()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            if (r2 == 0) goto L43
            if (r3 != 0) goto L43
            if (r4 != 0) goto L43
            r3 = 0
            int r4 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r4 <= 0) goto L14
            goto L43
        L14:
            boolean r4 = r2.isLoading()
            if (r4 == 0) goto L1b
            return r1
        L1b:
            boolean r4 = r2.isDownloaded()
            if (r4 == 0) goto L22
            return r1
        L22:
            float r4 = r2.getProgress()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 > 0) goto L32
            boolean r3 = r2.isDownloading()
            if (r3 == 0) goto L32
            r2 = 1
            return r2
        L32:
            t8.e r3 = p398t8.e.a()
            long r4 = r2.getPersistentId()
            java.lang.String r2 = java.lang.Long.toString(r4)
            boolean r2 = r3.b(r2)
            return r2
        L43:
            return r1
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void c() {
            r3 = this;
            com.apple.android.music.common.views.TintableImageView r0 = r3.l
            if (r0 != 0) goto Lf
            r0 = 2131361890(0x7f0a0062, float:1.8343545E38)
            android.view.View r0 = r3.findViewById(r0)
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r3.l = r0
        Lf:
            com.apple.android.music.common.views.TintableImageView r0 = r3.l
            if (r0 == 0) goto L2b
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131099780(0x7f060084, float:1.7811923E38)
            int r1 = r1.getColor(r2)
            r0.setTintColor(r1)
            com.apple.android.music.common.views.TintableImageView r3 = r3.l
            r0 = 0
            r3.setEnabled(r0)
        L2b:
            return
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public final void e() {
            r3 = this;
            com.apple.android.music.common.views.TintableImageView r0 = r3.l
            if (r0 != 0) goto Lf
            r0 = 2131361890(0x7f0a0062, float:1.8343545E38)
            android.view.View r0 = r3.findViewById(r0)
            com.apple.android.music.common.views.TintableImageView r0 = (com.apple.android.music.common.views.TintableImageView) r0
            r3.l = r0
        Lf:
            com.apple.android.music.common.views.TintableImageView r0 = r3.l
            if (r0 == 0) goto L2b
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r2)
            r0.setTintColor(r1)
            com.apple.android.music.common.views.TintableImageView r3 = r3.l
            r0 = 1
            r3.setEnabled(r0)
        L2b:
            return
    }

    @Override // com.apple.android.music.common.AbstractC3407a
    public int getBindingLayoutId() {
            r0 = this;
            r0 = 2131560370(0x7f0d07b2, float:1.874611E38)
            return r0
    }
}
