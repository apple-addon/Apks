package com.apple.android.mediaservices.javanative.http;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class HTTPResponse {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"HTTPResponse"})
    public static class HTTPResponseNative extends com.apple.android.mediaservices.javanative.http.HTTPMessage.HTTPMessageNative {
        public HTTPResponseNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"status"})
        public native int getStatus();

        public native void setStatus(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mediaplatform::HTTPResponse>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class HTTPResponsePtr extends org.bytedeco.javacpp.Pointer {
        private com.apple.android.mediaservices.javanative.http.HTTPResponse.HTTPResponseNative context;

        public HTTPResponsePtr(com.apple.android.mediaservices.javanative.http.HTTPResponse.HTTPResponseNative r1) {
                r0 = this;
                r0.<init>()
                r0.context = r1
                r0.allocate(r1)
                return
        }

        private native void allocate(com.apple.android.mediaservices.javanative.http.HTTPResponse.HTTPResponseNative r1);

        public native com.apple.android.mediaservices.javanative.http.HTTPResponse.HTTPResponseNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public HTTPResponse() {
            r0 = this;
            r0.<init>()
            return
    }
}
