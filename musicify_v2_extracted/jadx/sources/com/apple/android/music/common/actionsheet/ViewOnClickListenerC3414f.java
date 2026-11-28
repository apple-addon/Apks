package com.apple.android.music.common.actionsheet;

import android.view.View;
import com.apple.android.medialibrary.library.MediaLibrary;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC3414f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f40959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3413e f40960b;

    public ViewOnClickListenerC3414f(C3413e c3413e, View view) {
        this.f40960b = c3413e;
        this.f40959a = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C3413e c3413e = this.f40960b;
        c3413e.K();
        C3413e.w0(c3413e, MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary);
        c3413e.z0(this.f40959a);
        com.apple.android.music.common.r.P(c3413e.K());
    }
}
