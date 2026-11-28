package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"CloudEntityChangeResult.hpp"}, link = {"medialibrarycore"})
public class MediaCloudEntityChangeResult {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mlcore::CloudEntityChangeResult"})
    public class CloudEntityChangeResult extends Pointer {
        public CloudEntityChangeResult() {
        }

        @Const
        public native long getCloudCommandID();

        @Const
        public native int getEventType();
    }

    static {
        Loader.load();
    }
}
