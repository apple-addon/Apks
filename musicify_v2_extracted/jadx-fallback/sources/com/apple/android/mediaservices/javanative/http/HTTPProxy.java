package com.apple.android.mediaservices.javanative.http;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"HTTPProxy.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class HTTPProxy {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"HTTPProxy"})
    public static class HTTPProxyNative extends org.bytedeco.javacpp.Pointer {
        public HTTPProxyNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public HTTPProxyNative(java.lang.String r2, int r3) {
                r1 = this;
                r1.<init>()
                if (r2 != 0) goto L7
                r0 = 0
                goto L8
            L7:
                r0 = 1
            L8:
                r1.allocate(r0, r2, r3)
                return
        }

        private native void allocate();

        private native void allocate(@org.bytedeco.javacpp.annotation.Cast({"mediaplatform::HTTPProxy::Type"}) int r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, int r3);
    }

    public HTTPProxy() {
            r0 = this;
            r0.<init>()
            return
    }
}
