package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnDismissListenerC3416h implements android.content.DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.C3413e f40963a;

    public DialogInterfaceOnDismissListenerC3416h(com.apple.android.music.common.actionsheet.C3413e r1) {
            r0 = this;
            r0.<init>()
            r0.f40963a = r1
            return
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface r1) {
            r0 = this;
            com.apple.android.music.common.actionsheet.e r0 = r0.f40963a
            r0.K()
            com.apple.android.medialibrary.library.MediaLibrary$b r1 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToPlaylistOnly
            com.apple.android.music.common.actionsheet.C3413e.w0(r0, r1)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.common.r.P(r0)
            return
    }
}
