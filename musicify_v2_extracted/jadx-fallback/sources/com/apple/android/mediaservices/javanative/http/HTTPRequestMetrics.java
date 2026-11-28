package com.apple.android.mediaservices.javanative.http;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"HTTPRequestMetrics.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class HTTPRequestMetrics {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"HTTPRequestMetrics"})
    public static class HTTPRequestMetricsNative extends org.bytedeco.javacpp.Pointer {
        public HTTPRequestMetricsNative() {
                r0 = this;
                r0.<init>()
                return
        }

        public native long appConnectedInUsec();

        public native long dnsLookupInUsec();

        public native long preTransferInUsec();

        public native long serverConnectedInUsec();

        public native long serviceTimingApp();

        public native long startInUsec();

        public native long startTransferInUsec();

        @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "url: "
                r0.<init>(r1)
                java.lang.String r1 = r3.url()
                r0.append(r1)
                java.lang.String r1 = " start: "
                r0.append(r1)
                long r1 = r3.startInUsec()
                r0.append(r1)
                java.lang.String r1 = " dnsLookup: "
                r0.append(r1)
                long r1 = r3.dnsLookupInUsec()
                r0.append(r1)
                java.lang.String r1 = " serverConnected: "
                r0.append(r1)
                long r1 = r3.serverConnectedInUsec()
                r0.append(r1)
                java.lang.String r1 = " appConnected: "
                r0.append(r1)
                long r1 = r3.appConnectedInUsec()
                r0.append(r1)
                java.lang.String r1 = " preTransfer: "
                r0.append(r1)
                long r1 = r3.preTransferInUsec()
                r0.append(r1)
                java.lang.String r1 = " startTransfer: "
                r0.append(r1)
                long r1 = r3.startTransferInUsec()
                r0.append(r1)
                java.lang.String r1 = " totalDuration: "
                r0.append(r1)
                long r1 = r3.totalDurationInUsec()
                r0.append(r1)
                java.lang.String r1 = " serviceTimingApp: "
                r0.append(r1)
                long r1 = r3.serviceTimingApp()
                r0.append(r1)
                java.lang.String r3 = r0.toString()
                return r3
        }

        public native long totalDurationInUsec();

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String url();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mediaplatform::HTTPRequestMetrics>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class HTTPRequestMetricsPtr extends org.bytedeco.javacpp.Pointer {
        public HTTPRequestMetricsPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.mediaservices.javanative.http.HTTPRequestMetrics.HTTPRequestMetricsNative get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::vector<std::shared_ptr<mediaplatform::HTTPRequestMetrics>>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class HTTPRequestMetricsVector extends org.bytedeco.javacpp.Pointer {
        public HTTPRequestMetricsVector() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator[]"})
        public native com.apple.android.mediaservices.javanative.http.HTTPRequestMetrics.HTTPRequestMetricsPtr get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

        @org.bytedeco.javacpp.annotation.Name({"empty"})
        public native boolean isEmpty();

        public native long size();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public HTTPRequestMetrics() {
            r0 = this;
            r0.<init>()
            return
    }
}
