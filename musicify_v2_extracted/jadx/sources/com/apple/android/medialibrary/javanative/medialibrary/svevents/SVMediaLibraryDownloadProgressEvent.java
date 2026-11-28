package com.apple.android.medialibrary.javanative.medialibrary.svevents;

import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVMediaLibraryDownloadProgressEvent.hpp"}, link = {"androidappmusic"})
@Name({"SVMediaLibraryDownloadProgressEvent"})
@Namespace("")
public class SVMediaLibraryDownloadProgressEvent extends SVMediaLibraryEvent {
    @Name({"static_cast<SVMediaLibraryDownloadProgressEvent*>"})
    @Namespace("")
    public static native SVMediaLibraryDownloadProgressEvent castToDownloadingEvent(SVMediaLibraryEvent sVMediaLibraryEvent);

    public native double downloadProgress();
}
