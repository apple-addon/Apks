package com.apple.android.music.player.fragment;

import p910v5.AbstractC23659p;
import p910v5.C23662s;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13699O extends C23662s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerLyricsViewFragment f47795a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment playerLyricsViewFragment = C13699O.this.f47795a;
            String str = PlayerLyricsViewFragment.f47798o1;
            playerLyricsViewFragment.m17374m2();
        }
    }

    public C13699O(PlayerLyricsViewFragment playerLyricsViewFragment) {
        this.f47795a = playerLyricsViewFragment;
    }

    @Override // p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: e */
    public final void mo17323e(AbstractC23659p abstractC23659p) {
        String str = PlayerLyricsViewFragment.f47798o1;
        PlayerLyricsViewFragment playerLyricsViewFragment = this.f47795a;
        playerLyricsViewFragment.f47816Q0 = false;
        if (!playerLyricsViewFragment.f47817R0 || playerLyricsViewFragment.f47815P0) {
            return;
        }
        playerLyricsViewFragment.f48085V.post(new a());
    }

    @Override // p910v5.C23662s, p910v5.AbstractC23659p.d
    /* JADX INFO: renamed from: f */
    public final void mo17324f(AbstractC23659p abstractC23659p) {
        String str = PlayerLyricsViewFragment.f47798o1;
        this.f47795a.f47816Q0 = true;
    }
}
