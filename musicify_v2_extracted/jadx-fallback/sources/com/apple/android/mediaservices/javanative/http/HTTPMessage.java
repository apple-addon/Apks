package com.apple.android.mediaservices.javanative.http;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"HTTPMessage.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class HTTPMessage {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"HTTPMessage"})
    public static class HTTPMessageNative extends org.bytedeco.javacpp.Pointer {
        public HTTPMessageNative() {
                r0 = this;
                r0.<init>()
                return
        }

        public java.lang.String getBody() {
                r4 = this;
                com.apple.android.mediaservices.javanative.common.Data$DataPtr r4 = r4.getBodyPtr()
                if (r4 == 0) goto L23
                com.apple.android.mediaservices.javanative.common.Data$DataNative r0 = r4.get()
                if (r0 == 0) goto L23
                com.apple.android.mediaservices.javanative.common.Data$DataNative r0 = r4.get()
                long r0 = r0.getLength()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L23
                com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r4.get()
                java.lang.String r4 = r4.toString()
                return r4
            L23:
                java.lang.String r4 = ""
                return r4
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"bodyCFData"})
        public native com.apple.android.mediaservices.javanative.common.CFTypes.CFDataRPtr getBodyCFData();

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"bodyData"})
        public native org.bytedeco.javacpp.BytePointer getBodyData();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"body"})
        public native com.apple.android.mediaservices.javanative.common.Data.DataPtr getBodyPtr();

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"bodySize"})
        public native long getBodySize();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"headers"})
        public native com.apple.android.mediaservices.javanative.http.HTTPMessage.Headers getHeaders();

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"method"})
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getMethod();

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"URL"})
        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String getURL();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.mediaservices.javanative.http.HTTPResponse.HTTPResponsePtr responseWithStatus(int r1);

        public native void setBody(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native void setBodyData(@org.bytedeco.javacpp.annotation.Cast({" char*"}) org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r2);

        public native void setHeader(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

        public native void setHeaders(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.http.HTTPMessage.Headers r1);

        public native void setMethod(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native void setURL(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mediaplatform::HTTPMessage>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class HTTPMessagePtr extends org.bytedeco.javacpp.Pointer {
        public HTTPMessagePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.mediaservices.javanative.http.HTTPMessage.HTTPMessagePtr create(java.lang.String r0, java.lang.String r1) {
                com.apple.android.mediaservices.javanative.http.HTTPMessage$HTTPMessagePtr r0 = createSharedPtr(r0, r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<mediaplatform::HTTPMessage>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.mediaservices.javanative.http.HTTPMessage.HTTPMessagePtr createSharedPtr(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native com.apple.android.mediaservices.javanative.http.HTTPMessage.HTTPMessageNative get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Headers"})
    @org.bytedeco.javacpp.annotation.Namespace("HTTPMessage")
    public static class Headers extends org.bytedeco.javacpp.Pointer {
        public Headers() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private native void allocate();

        public java.util.List<android.util.Pair<java.lang.String, java.lang.String>> getEntries() {
                r0 = this;
                java.util.List r0 = com.apple.android.mediaservices.javanative.common.AndroidMediaServices.HeaderUtil.headersToPairs(r0)
                return r0
        }

        public int intForHeader(java.lang.String r1, int r2) {
                r0 = this;
                java.lang.String r2 = java.lang.Integer.toString(r2)
                java.lang.String r0 = r0.stringForHeader(r1, r2)
                java.lang.String r0 = r0.trim()
                java.lang.String r1 = "\n"
                java.lang.String r2 = ""
                java.lang.String r0 = r0.replace(r1, r2)
                java.lang.String r1 = "\r"
                java.lang.String r0 = r0.replace(r1, r2)
                int r0 = java.lang.Integer.parseInt(r0)
                return r0
        }

        public java.lang.String stringForHeader(java.lang.String r3, java.lang.String r4) {
                r2 = this;
                java.util.List r2 = r2.getEntries()
                java.util.Iterator r2 = r2.iterator()
            L8:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L23
                java.lang.Object r0 = r2.next()
                android.util.Pair r0 = (android.util.Pair) r0
                java.lang.Object r1 = r0.first
                java.lang.String r1 = (java.lang.String) r1
                int r1 = r1.compareToIgnoreCase(r3)
                if (r1 != 0) goto L8
                java.lang.Object r2 = r0.second
                java.lang.String r2 = (java.lang.String) r2
                return r2
            L23:
                return r4
        }
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public HTTPMessage() {
            r0 = this;
            r0.<init>()
            return
    }
}
