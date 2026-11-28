package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"ChangeRequestResult.h"}, link = {"medialibrarycore"})
public class MediaChangeRequestResult {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mlcore::ChangeRequestResult"})
    public class ChangeRequestResult extends Pointer {
        public ChangeRequestResult() {
        }

        @Const
        public native long getCloudCommandID();

        @ByRef
        @Const
        public native MediaErr.MediaError getMediaError();

        public MediaErr.a getMediaErrorCode() {
            int iErrorCode = getMediaError().errorCode();
            for (MediaErr.a aVar : MediaErr.a.values()) {
                if (aVar.e() == iErrorCode) {
                    return aVar;
                }
            }
            return MediaErr.a.Unknown;
        }

        @Const
        public native boolean hasCloudCommandID();
    }

    static {
        Loader.load();
    }
}
