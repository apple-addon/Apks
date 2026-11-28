package com.apple.android.music.common.actionsheet;

import android.content.DialogInterface;
import com.apple.android.medialibrary.library.MediaLibrary;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnDismissListenerC3416h implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3413e f40963a;

    public DialogInterfaceOnDismissListenerC3416h(C3413e c3413e) {
        this.f40963a = c3413e;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        C3413e c3413e = this.f40963a;
        c3413e.K();
        C3413e.w0(c3413e, MediaLibrary.b.AddToPlaylistBehaviorAddToPlaylistOnly);
        com.apple.android.music.common.r.P(c3413e.K());
    }
}
