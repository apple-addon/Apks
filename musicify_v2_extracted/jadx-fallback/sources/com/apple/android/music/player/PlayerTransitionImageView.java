package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerTransitionImageView extends com.apple.android.music.common.CustomImageView {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public com.apple.android.music.player.PlayerTransitionImageView.b f46099f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public com.apple.android.music.player.PlayerTransitionImageView.a f46100g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> f46101h0;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void run();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void f(android.graphics.Bitmap r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends com.apple.android.music.common.CustomImageView.c {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.PlayerTransitionImageView f46102x;

        public c(com.apple.android.music.player.PlayerTransitionImageView r1, com.apple.android.music.player.PlayerTransitionImageView r2) {
                r0 = this;
                r0.f46102x = r1
                r0.<init>(r1, r2)
                return
        }

        @Override // com.apple.android.music.common.CustomImageView.c, p037bd.f, p037bd.a, p037bd.i
        public final void i(android.graphics.drawable.Drawable r1) {
                r0 = this;
                super.i(r1)
                com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46102x
                com.apple.android.music.player.PlayerTransitionImageView$a r0 = r0.f46100g0
                if (r0 == 0) goto Lc
                r0.run()
            Lc:
                return
        }

        @Override // com.apple.android.music.common.CustomImageView.c, p037bd.b, p037bd.f
        public final /* bridge */ /* synthetic */ void j(android.graphics.Bitmap r1) {
                r0 = this;
                android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
                r0.l(r1)
                return
        }

        @Override // com.apple.android.music.common.CustomImageView.c, p037bd.b
        public final void l(android.graphics.Bitmap r1) {
                r0 = this;
                super.l(r1)
                com.apple.android.music.player.PlayerTransitionImageView r0 = r0.f46102x
                com.apple.android.music.player.PlayerTransitionImageView$b r0 = r0.f46099f0
                if (r0 == 0) goto Lc
                r0.f(r1)
            Lc:
                return
        }
    }

    public PlayerTransitionImageView(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.f46101h0 = r1
            return
    }

    public PlayerTransitionImageView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.f46101h0 = r1
            return
    }

    public PlayerTransitionImageView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            r0.f46101h0 = r1
            return
    }

    @Override // com.apple.android.music.common.CustomImageView
    public com.apple.android.music.common.CustomImageView.c getImageViewTarget() {
            r1 = this;
            com.apple.android.music.player.PlayerTransitionImageView$c r0 = new com.apple.android.music.player.PlayerTransitionImageView$c
            r0.<init>(r1, r1)
            return r0
    }

    public void setOnLoadFailedAction(com.apple.android.music.player.PlayerTransitionImageView.a r1) {
            r0 = this;
            r0.f46100g0 = r1
            return
    }

    public void setOnResourceAction(com.apple.android.music.player.PlayerTransitionImageView.b r1) {
            r0 = this;
            r0.f46099f0 = r1
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int r1) {
            r0 = this;
            super.setVisibility(r1)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.f46101h0
            if (r1 != 0) goto L9
            r1 = 1
            goto La
        L9:
            r1 = 0
        La:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }
}
