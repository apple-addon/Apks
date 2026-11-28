package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"RequestContextKotlin.h"}, link = {"c++_shared", "androidappmusic", "mlcore"})
@Namespace("mlcore")
public class RequestContextKotlin {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"RequestContextKotlin"})
    public static class RequestContextKotlinNative extends Pointer {
        @Name({"setDeviceFPGUID"})
        public native void setDeviceFPGUID(@StdString String str);

        @Name({"setPreferredAccountDSID"})
        public native void setPreferredAccountDSID(long j10);

        @Name({"setShowDuplicatesDialog"})
        public native void setShowDuplicatesDialog(PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlin);

        @Name({"setStoreFrontIdentifier"})
        public native void setStoreFrontIdentifier(@StdString String str);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<RequestContextKotlin>"})
    @Namespace("")
    public static class RequestContextKotlinPtr extends Pointer {
        public static RequestContextKotlinPtr create() {
            return createSharedPtr();
        }

        @ByVal
        @Name({"std::make_shared<RequestContextKotlin>"})
        @Namespace("")
        private static native RequestContextKotlinPtr createSharedPtr();

        public native RequestContextKotlinNative get();
    }

    static {
        Loader.load();
    }
}
