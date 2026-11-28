package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I implements androidx.recyclerview.widget.RecyclerView.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f46452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f46453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f46454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f f46455d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.I f46456a;

        public a(com.apple.android.music.player.fragment.I r1) {
                r0 = this;
                r0.<init>()
                r0.f46456a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r9 = this;
                com.apple.android.music.player.fragment.I r9 = r9.f46456a
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment$f r0 = r9.f46455d
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46591a
                com.apple.android.music.player.i1 r0 = r0.f46570n0
                java.util.ArrayList r1 = r9.f46452a
                java.lang.Long r2 = r9.f46453b
                int r2 = r2.intValue()
                android.util.Pair r3 = new android.util.Pair
                com.apple.android.music.player.i1$a r4 = com.apple.android.music.player.i1.a.PLAYBACK_POSITION
                java.lang.Long r5 = r9.f46454c
                long r5 = r5.longValue()
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment$f r9 = r9.f46455d
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r9 = r9.f46591a
                com.apple.android.music.ttml.f r9 = r9.f46554Z0
                com.apple.android.music.ttml.SongInfoTimeProcessor r9 = r9.a()
                int r9 = r9.getSuggestedLineOffset()
                long r7 = (long) r9
                long r5 = r5 - r7
                java.lang.Long r9 = java.lang.Long.valueOf(r5)
                r3.<init>(r4, r9)
                android.util.Pair[] r9 = new android.util.Pair[]{r3}
                r0.P(r1, r2, r9)
                return
        }
    }

    public I(com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f r1, java.util.ArrayList r2, java.lang.Long r3, java.lang.Long r4) {
            r0 = this;
            r0.<init>()
            r0.f46455d = r1
            r0.f46452a = r2
            r0.f46453b = r3
            r0.f46454c = r4
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k.a
    public final void a() {
            r3 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$f r0 = r3.f46455d
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r0.f46591a
            com.apple.android.music.player.Y0 r1 = r0.f46817b
            if (r1 == 0) goto L17
            int r1 = r1.f46307d
            r2 = 1
            if (r1 != r2) goto L17
            android.os.Handler r0 = r0.f46813V
            com.apple.android.music.player.fragment.I$a r1 = new com.apple.android.music.player.fragment.I$a
            r1.<init>(r3)
            r0.post(r1)
        L17:
            return
    }
}
