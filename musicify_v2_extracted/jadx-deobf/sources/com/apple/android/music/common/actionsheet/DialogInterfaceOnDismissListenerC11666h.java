package com.apple.android.music.common.actionsheet;

import android.content.DialogInterface;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.common.C11931r;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnDismissListenerC11666h implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11663e f42154a;

    public DialogInterfaceOnDismissListenerC11666h(C11663e c11663e) {
        this.f42154a = c11663e;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        C11663e c11663e = this.f42154a;
        c11663e.m16067K();
        C11663e.m15922w0(c11663e, MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToPlaylistOnly);
        C11931r.m16054P(c11663e.m16067K());
    }
}
