package com.apple.android.medialibrary.javanative.medialibrary.svevents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVDeorphaningEvent.hpp"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Name({"SVDeorphaningEvent"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVMediaLibraryDeorphaningEvent extends com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent {
    public SVMediaLibraryDeorphaningEvent() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"static_cast<SVDeorphaningEvent*>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryDeorphaningEvent castToDeorphaningEvent(com.apple.android.medialibrary.javanative.medialibrary.svevents.SVMediaLibraryEvent r0);

    public native int getNumOfDeletedFiles();

    public native int getNumOfItemsWithNoAsset();

    public native int getNumOfNonOrphanFiles();

    public native int getNumOfRepairedFiles();
}
