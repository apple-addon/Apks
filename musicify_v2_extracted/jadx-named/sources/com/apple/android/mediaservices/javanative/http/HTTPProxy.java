package com.apple.android.mediaservices.javanative.http;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"HTTPProxy.h"}, link = {"mediaplatform"})
@Namespace("mediaplatform")
public class HTTPProxy {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"HTTPProxy"})
    public static class HTTPProxyNative extends Pointer {
        public HTTPProxyNative() {
            allocate();
        }

        private native void allocate();

        private native void allocate(@Cast({"mediaplatform::HTTPProxy::Type"}) int i10, @StdString String str, int i11);

        public HTTPProxyNative(String str, int i10) {
            allocate(str == null ? 0 : 1, str, i10);
        }
    }
}
