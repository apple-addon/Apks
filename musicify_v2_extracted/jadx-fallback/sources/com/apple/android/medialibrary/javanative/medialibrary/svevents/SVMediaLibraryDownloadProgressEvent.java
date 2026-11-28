package com.apple.android.medialibrary.javanative.medialibrary.svevents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibraryDownloadProgressEvent.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVMediaLibraryDownloadProgressEvent"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVMediaLibraryDownloadProgressEvent extends com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent {
    public SVMediaLibraryDownloadProgressEvent() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"static_cast<SVMediaLibraryDownloadProgressEvent*>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDownloadProgressEvent castToDownloadingEvent(com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent r0);

    public native double downloadProgress();
}
