package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements androidx.recyclerview.widget.RecyclerView.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46467a;

    public M(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46467a = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void a(androidx.recyclerview.widget.RecyclerView r1, android.view.MotionEvent r2) {
            r0 = this;
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final boolean c(androidx.recyclerview.widget.RecyclerView r3, android.view.MotionEvent r4) {
            r2 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r2 = r2.f46467a
            androidx.databinding.j<com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x> r3 = r2.f46533E0
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x r3 = r3.f30587a
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x r0 = r2.f46532D0
            r1 = 0
            if (r3 != r0) goto Lc
            goto L18
        Lc:
            int r3 = r4.getAction()
            if (r3 == 0) goto L23
            r4 = 1
            if (r3 == r4) goto L19
            r4 = 3
            if (r3 == r4) goto L19
        L18:
            return r1
        L19:
            boolean r3 = r2.f46565k1
            if (r3 != 0) goto L20
            r2.s2()
        L20:
            r2.f46565k1 = r1
            return r1
        L23:
            android.os.Handler r2 = r2.f46813V
            r3 = 2131363703(0x7f0a0777, float:1.8347222E38)
            android.os.Message r3 = r2.obtainMessage(r3)
            r2.sendMessage(r3)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.r
    public final void e(boolean r1) {
            r0 = this;
            return
    }
}
