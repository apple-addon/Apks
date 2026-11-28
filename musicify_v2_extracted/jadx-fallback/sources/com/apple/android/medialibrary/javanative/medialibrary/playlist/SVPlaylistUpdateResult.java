package com.apple.android.medialibrary.javanative.medialibrary.playlist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"UpdatePlaylistResult.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"UpdatePlaylistResult"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVPlaylistUpdateResult extends org.bytedeco.javacpp.Pointer {
    public SVPlaylistUpdateResult() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError error();

    public native boolean wasPlaylistUpdated();
}
