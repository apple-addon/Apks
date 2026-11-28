package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3899c0 implements androidx.recyclerview.widget.RecyclerView.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46740a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.C3899c0 f46741a;

        public a(com.apple.android.music.player.fragment.C3899c0 r1) {
                r0 = this;
                r0.<init>()
                r0.f46741a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r5 = this;
                com.apple.android.music.player.fragment.c0 r5 = r5.f46741a
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r5.f46740a
                com.apple.android.music.player.i1 r0 = r0.f46570n0
                r1 = 0
                int r0 = r0.f(r1)
                r2 = 2
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r5 = r5.f46740a
                if (r0 != r2) goto L18
                q8.X4 r5 = r5.f46566l0
                androidx.recyclerview.widget.RecyclerView r5 = r5.f71504d0
                r5.u0(r1)
                return
            L18:
                int r0 = r5.f46561g1
                r2 = 1000(0x3e8, float:1.401E-42)
                if (r0 <= r2) goto L2b
                com.apple.android.music.player.i1 r0 = r5.f46570n0
                java.util.LinkedList r2 = new java.util.LinkedList
                r2.<init>()
                r3 = -1
                android.util.Pair[] r4 = new android.util.Pair[r1]
                r0.P(r2, r3, r4)
            L2b:
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w r0 = r5.f46574q0
                androidx.databinding.j<com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x> r5 = r5.f46533E0
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x r5 = r5.f30587a
                int r5 = r5.f46626a
                r0.u1(r1, r5)
                return
        }
    }

    public C3899c0(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46740a = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k.a
    public final void a() {
            r2 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r2.f46740a
            android.os.Handler r0 = r0.f46813V
            com.apple.android.music.player.fragment.c0$a r1 = new com.apple.android.music.player.fragment.c0$a
            r1.<init>(r2)
            r0.post(r1)
            return
    }
}
