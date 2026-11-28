package com.apple.android.music.download.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadProgressButton extends com.apple.android.music.common.views.AbstractC3545i0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43060e = 0;

    public DownloadProgressButton(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public DownloadProgressButton(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public DownloadProgressButton(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getLayoutResource() {
            r0 = this;
            r0 = 2131560348(0x7f0d079c, float:1.8746066E38)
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
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getProgressIconResource() {
            r0 = this;
            r0 = 2131231793(0x7f080431, float:1.8079677E38)
            return r0
    }

    @Override // com.apple.android.music.common.views.AbstractC3545i0
    public int getTintColor() {
            r1 = this;
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r0)
            return r1
    }

    public void setDownloadProgress(float r3) {
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L21
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Mh.k r0 = p522zh.m.g(r0)
            zh.l r1 = p502yh.a.a()
            Mh.o r0 = r0.l(r1)
            K8.a r1 = new K8.a
            r1.<init>(r2, r3)
            Fh.a$j r2 = Fh.a.f4432e
            r0.j(r1, r2)
            return
        L21:
            r2.setProgress(r0)
            com.apple.android.music.common.views.CircleView r2 = r2.f42597b
            com.apple.android.music.utils.f1.m(r2)
            return
    }

    public void setLoading(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L9
            android.widget.ProgressBar r0 = r0.f42599d
            r1 = 0
            r0.setVisibility(r1)
            return
        L9:
            android.widget.ProgressBar r0 = r0.f42599d
            r1 = 8
            r0.setVisibility(r1)
            return
    }
}
