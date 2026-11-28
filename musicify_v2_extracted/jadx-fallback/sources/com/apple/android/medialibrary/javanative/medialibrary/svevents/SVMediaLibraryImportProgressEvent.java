package com.apple.android.medialibrary.javanative.medialibrary.svevents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibraryImportProgressEvent.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVMediaLibraryImportProgressEvent"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVMediaLibraryImportProgressEvent extends com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent {
    public SVMediaLibraryImportProgressEvent() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"static_cast<SVMediaLibraryImportProgressEvent*>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryImportProgressEvent castToImportProgressEvent(com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent r0);

    public native long imported();

    public native long total();
}
