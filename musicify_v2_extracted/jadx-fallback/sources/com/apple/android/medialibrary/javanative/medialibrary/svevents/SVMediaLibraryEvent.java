package com.apple.android.medialibrary.javanative.medialibrary.svevents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibraryEvent.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVMediaLibraryEvent"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVMediaLibraryEvent extends org.bytedeco.javacpp.Pointer {
    public SVMediaLibraryEvent() {
            r0 = this;
            r0.<init>()
            return
    }

    public native int endingVersion();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError error();

    public native int eventType();

    public native int failedReason();
}
