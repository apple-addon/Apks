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

        public MediaErr.EnumC10490a getMediaErrorCode() {
            int iErrorCode = getMediaError().errorCode();
            for (MediaErr.EnumC10490a enumC10490a : MediaErr.EnumC10490a.values()) {
                if (enumC10490a.m15053e() == iErrorCode) {
                    return enumC10490a;
                }
            }
            return MediaErr.EnumC10490a.Unknown;
        }

        @Const
        public native boolean hasCloudCommandID();
    }

    static {
        Loader.load();
    }
}
