package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D implements androidx.recyclerview.widget.RecyclerView.k.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46439a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.D f46440a;

        public a(com.apple.android.music.player.fragment.D r1) {
                r0 = this;
                r0.<init>()
                r0.f46440a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r1 = this;
                com.apple.android.music.player.fragment.D r1 = r1.f46440a
                com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46439a
                r0 = 1
                r1.f46549U0 = r0
                return
        }
    }

    public D(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46439a = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k.a
    public final void a() {
            r2 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r0 = r2.f46439a
            android.os.Handler r0 = r0.f46813V
            com.apple.android.music.player.fragment.D$a r1 = new com.apple.android.music.player.fragment.D$a
            r1.<init>(r2)
            r0.post(r1)
            return
    }
}
