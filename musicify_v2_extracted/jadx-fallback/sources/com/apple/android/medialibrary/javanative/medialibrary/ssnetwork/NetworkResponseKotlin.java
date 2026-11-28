package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"NetworkResponseKotlin.h"}, link = {"medialibrarycore"})
public class NetworkResponseKotlin {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mlcore::NetworkResponseKotlin"})
    public static class NetworkResponseKotlinNative extends org.bytedeco.javacpp.Pointer {
        public NetworkResponseKotlinNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public NetworkResponseKotlinNative(int r2, com.apple.android.mediaservices.javanative.common.Data.DataPtr r3, java.util.Map<java.lang.String, java.lang.Object> r4) {
                r1 = this;
                r1.<init>()
                r1.allocate()
                z6.a r0 = new z6.a
                r0.<init>(r1)
                r4.forEach(r0)
                r1.setHttpStatusCode(r2)
                r1.setBodyResponse(r3)
                return
        }

        private native void allocate();

        private /* synthetic */ void lambda$new$0(java.lang.String r1, java.lang.Object r2) {
                r0 = this;
                if (r2 == 0) goto L9
                java.lang.String r2 = r2.toString()
                r0.setHeader(r1, r2)
            L9:
                return
        }

        public static /* synthetic */ void u(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.NetworkResponseKotlin.NetworkResponseKotlinNative r0, java.lang.String r1, java.lang.Object r2) {
                r0.lambda$new$0(r1, r2)
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.mediaservices.javanative.common.Data.DataPtr getBodyResponse();

        public native int getBodySize();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative getHeadersKeys();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative getHeadersValues();

        public native int getHttpStatusCode();

        public native void setBodyResponse(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.mediaservices.javanative.common.Data.DataPtr r1);

        public native void setHeader(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        public native void setHttpStatusCode(int r1);
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public NetworkResponseKotlin() {
            r0 = this;
            r0.<init>()
            return
    }
}
