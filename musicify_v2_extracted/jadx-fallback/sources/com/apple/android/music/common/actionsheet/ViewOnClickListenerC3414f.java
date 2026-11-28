package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3414f implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.view.View f40959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.C3413e f40960b;

    public ViewOnClickListenerC3414f(com.apple.android.music.common.actionsheet.C3413e r1, android.view.View r2) {
            r0 = this;
            r0.<init>()
            r0.f40960b = r1
            r0.f40959a = r2
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            com.apple.android.music.common.actionsheet.e r2 = r1.f40960b
            r2.K()
            com.apple.android.medialibrary.library.MediaLibrary$b r0 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary
            com.apple.android.music.common.actionsheet.C3413e.w0(r2, r0)
            android.view.View r1 = r1.f40959a
            r2.z0(r1)
            com.apple.android.music.common.activity.BaseActivity r1 = r2.K()
            com.apple.android.music.common.r.P(r1)
            return
    }
}
