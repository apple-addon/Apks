package com.apple.android.music.player.fragment;

import android.content.DialogInterface;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A0 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerSongViewFragment f46427a;

    public /* synthetic */ A0(PlayerSongViewFragment playerSongViewFragment) {
        this.f46427a = playerSongViewFragment;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        String str = PlayerSongViewFragment.f46687t0;
        Objects.toString(dialogInterface);
        this.f46427a.f46706r0 = null;
    }
}
