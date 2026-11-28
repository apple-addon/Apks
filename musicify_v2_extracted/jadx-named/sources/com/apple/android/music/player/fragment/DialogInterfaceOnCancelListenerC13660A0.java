package com.apple.android.music.player.fragment;

import android.content.DialogInterface;
import java.util.Objects;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DialogInterfaceOnCancelListenerC13660A0 implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerSongViewFragment f47698a;

    public /* synthetic */ DialogInterfaceOnCancelListenerC13660A0(PlayerSongViewFragment playerSongViewFragment) {
        this.f47698a = playerSongViewFragment;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        String str = PlayerSongViewFragment.f47959t0;
        Objects.toString(dialogInterface);
        this.f47698a.f47978r0 = null;
    }
}
