package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements androidx.recyclerview.widget.RecyclerView.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46443a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.E f46444a;

        public a(com.apple.android.music.player.fragment.E r1) {
                r0 = this;
                r0.<init>()
                r0.f46444a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r7 = this;
                com.apple.android.music.player.fragment.E r7 = r7.f46444a
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r7.f46443a
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = r0.f46569m1
                int r0 = r0.getCurrentHighlightedLine()
                r1 = -1
                if (r0 == r1) goto L51
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r7 = r7.f46443a
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w r2 = r7.f46574q0
                int r3 = r2.J()
                r4 = 0
                r5 = 1
                android.view.View r2 = r2.h1(r4, r3, r5, r4)
                if (r2 != 0) goto L1f
                r2 = r1
                goto L23
            L1f:
                int r2 = androidx.recyclerview.widget.RecyclerView.n.V(r2)
            L23:
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w r3 = r7.f46574q0
                int r6 = r3.J()
                int r6 = r6 - r5
                android.view.View r3 = r3.h1(r6, r1, r5, r4)
                if (r3 != 0) goto L31
                goto L35
            L31:
                int r1 = androidx.recyclerview.widget.RecyclerView.n.V(r3)
            L35:
                if (r2 > r0) goto L51
                if (r0 > r1) goto L51
                java.lang.String r1 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w r1 = r7.f46574q0
                android.view.View r0 = r1.E(r0)
                android.os.Bundle r1 = com.apple.android.music.player.f1.f(r0)
                android.os.Bundle r0 = r7.p2(r0)
                r1.putAll(r0)
                com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r7 = r7.f46569m1
                r7.describeHighlightedLine(r1)
            L51:
                return
        }
    }

    public E(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46443a = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k.a
    public final void a() {
            r2 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r2.f46443a
            android.os.Handler r0 = r0.f46813V
            com.apple.android.music.player.fragment.E$a r1 = new com.apple.android.music.player.fragment.E$a
            r1.<init>(r2)
            r0.post(r1)
            return
    }
}
