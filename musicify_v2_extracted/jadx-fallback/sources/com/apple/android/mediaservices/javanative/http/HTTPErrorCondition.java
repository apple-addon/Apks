package com.apple.android.mediaservices.javanative.http;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"HTTPRequest.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class HTTPErrorCondition {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"HTTPErrorCondition"})
    @org.bytedeco.javacpp.annotation.Opaque
    public static class HTTPErrorConditionNative extends org.bytedeco.javacpp.Pointer {
        public HTTPErrorConditionNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.MemberGetter
        public native int statusCode();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mediaplatform::HTTPErrorCondition>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class HTTPErrorConditionPtr extends org.bytedeco.javacpp.Pointer {
        public HTTPErrorConditionPtr() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public native void allocate();

        public native com.apple.android.mediaservices.javanative.http.HTTPErrorCondition.HTTPErrorConditionNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public HTTPErrorCondition() {
            r0 = this;
            r0.<init>()
            return
    }
}
