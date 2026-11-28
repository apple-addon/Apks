package com.apple.android.medialibrary.javanative.medialibrary.svevents;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVMediaLibraryEvent.hpp"}, link = {"androidappmusic"})
@Name({"SVMediaLibraryEvent"})
@Namespace("")
public class SVMediaLibraryEvent extends Pointer {
    public native int endingVersion();

    @ByVal
    public native MediaErr.MediaError error();

    public native int eventType();

    public native int failedReason();
}
