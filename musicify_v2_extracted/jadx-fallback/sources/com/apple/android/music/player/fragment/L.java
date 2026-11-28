package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L extends androidx.recyclerview.widget.RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46465a;

    public L(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.f46465a = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(androidx.recyclerview.widget.RecyclerView r4, int r5) {
            r3 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r3 = r3.f46465a
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L14
            if (r5 == r1) goto L9
            return
        L9:
            r4.setVerticalScrollBarEnabled(r1)
            com.apple.android.music.player.i1 r4 = r3.f46570n0
            r4.Q(r0)
            r3.f46548T0 = r0
            return
        L14:
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r4 = r3.f46560f1
            if (r4 == 0) goto L2d
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r4 = r4.get()
            if (r4 == 0) goto L2d
            com.apple.android.music.player.Y0 r4 = r3.f46817b
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r5 = r3.f46560f1
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r5 = r5.get()
            com.apple.android.music.model.BaseContentItem r2 = r3.f46746Z
            boolean r4 = com.apple.android.music.player.f1.l(r4, r5, r2)
            goto L2e
        L2d:
            r4 = r1
        L2e:
            if (r4 != 0) goto L47
            int r4 = r3.f46535G0
            boolean r4 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.e2(r3, r4)
            if (r4 != 0) goto L47
            int r4 = r3.f46536H0
            boolean r4 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.e2(r3, r4)
            if (r4 != 0) goto L47
            boolean r4 = r3.i2()
            if (r4 != 0) goto L47
            r0 = r1
        L47:
            r3.A2(r0)
            return
    }
}
