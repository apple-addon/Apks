package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class N extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.views.DancingProgressBar f42406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f42407b;

    public N(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public N(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public N(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            int r2 = r0.getLayoutResource()
            r3 = 1
            r1.inflate(r2, r0, r3)
            r1 = 2131362522(0x7f0a02da, float:1.8344827E38)
            android.view.View r1 = r0.findViewById(r1)
            com.apple.android.music.common.views.DancingProgressBar r1 = (com.apple.android.music.common.views.DancingProgressBar) r1
            r0.f42406a = r1
            return
    }

    public void a() {
            r0 = this;
            return
    }

    public void b() {
            r0 = this;
            return
    }

    public abstract int getLayoutResource();

    public java.lang.String getPlaybackId() {
            r0 = this;
            java.lang.String r0 = r0.f42407b
            return r0
    }

    public void setPlaying(boolean r2) {
            r1 = this;
            com.apple.android.music.common.views.DancingProgressBar r0 = r1.f42406a
            if (r2 == 0) goto Lb
            r1.b()
            r0.b()
            return
        Lb:
            r0.a()
            r1.a()
            return
    }

    public void setPosition(int r1) {
            r0 = this;
            return
    }
}
