package com.apple.android.mediaservices.javanative.http;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"HTTPRequest.h"}, link = {"mediaplatform"})
@Namespace("mediaplatform")
public class HTTPErrorCondition {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"HTTPErrorCondition"})
    @Opaque
    public static class HTTPErrorConditionNative extends Pointer {
        @MemberGetter
        public native int statusCode();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mediaplatform::HTTPErrorCondition>"})
    @Namespace("")
    public static class HTTPErrorConditionPtr extends Pointer {
        public HTTPErrorConditionPtr() {
            allocate();
        }

        public native void allocate();

        public native HTTPErrorConditionNative get();
    }

    static {
        Loader.load();
    }
}
