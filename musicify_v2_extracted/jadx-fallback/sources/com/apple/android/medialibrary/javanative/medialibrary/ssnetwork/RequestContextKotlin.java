package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"RequestContextKotlin.h"}, link = {"c++_shared", "androidappmusic", "mlcore"})
@org.bytedeco.javacpp.annotation.Namespace("mlcore")
public class RequestContextKotlin {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"RequestContextKotlin"})
    public static class RequestContextKotlinNative extends org.bytedeco.javacpp.Pointer {
        public RequestContextKotlinNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"setDeviceFPGUID"})
        public native void setDeviceFPGUID(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.Name({"setPreferredAccountDSID"})
        public native void setPreferredAccountDSID(long r1);

        @org.bytedeco.javacpp.annotation.Name({"setShowDuplicatesDialog"})
        public native void setShowDuplicatesDialog(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r1);

        @org.bytedeco.javacpp.annotation.Name({"setStoreFrontIdentifier"})
        public native void setStoreFrontIdentifier(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<RequestContextKotlin>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class RequestContextKotlinPtr extends org.bytedeco.javacpp.Pointer {
        public RequestContextKotlinPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin.RequestContextKotlinPtr create() {
                com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin$RequestContextKotlinPtr r0 = createSharedPtr()
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<RequestContextKotlin>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin.RequestContextKotlinPtr createSharedPtr();

        public native com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.RequestContextKotlin.RequestContextKotlinNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public RequestContextKotlin() {
            r0 = this;
            r0.<init>()
            return
    }
}
