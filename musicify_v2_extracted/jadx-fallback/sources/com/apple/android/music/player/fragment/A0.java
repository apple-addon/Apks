package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A0 implements android.content.DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerSongViewFragment f46427a;

    public /* synthetic */ A0(com.apple.android.music.player.fragment.PlayerSongViewFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46427a = r1
            return
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(android.content.DialogInterface r2) {
            r1 = this;
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.util.Objects.toString(r2)
            r2 = 0
            com.apple.android.music.player.fragment.PlayerSongViewFragment r1 = r1.f46427a
            r1.f46706r0 = r2
            return
    }
}
