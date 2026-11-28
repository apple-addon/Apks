package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3895a0 implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerLyricsViewFragment f46727a;

    public ViewOnClickListenerC3895a0(com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46727a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r1 = r1.f46727a
            java.lang.String r2 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            r2 = 0
            r1.C2(r2)
            ja.i0 r1 = p202ja.C5120i0.f60834a
            monitor-enter(r1)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1c
            p202ja.C5120i0.f60847o = r2     // Catch: java.lang.Throwable -> L1c
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)
            ja.E0 r1 = p202ja.C5120i0.h()
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5120i0.f60837d
            r1.h(r0, r2)
            return
        L1c:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
    }
}
