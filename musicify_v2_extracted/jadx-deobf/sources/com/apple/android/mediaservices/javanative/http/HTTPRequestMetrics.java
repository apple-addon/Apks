package com.apple.android.mediaservices.javanative.http;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"HTTPRequestMetrics.h"}, link = {"mediaplatform"})
@Namespace("mediaplatform")
public class HTTPRequestMetrics {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"HTTPRequestMetrics"})
    public static class HTTPRequestMetricsNative extends Pointer {
        public native long appConnectedInUsec();

        public native long dnsLookupInUsec();

        public native long preTransferInUsec();

        public native long serverConnectedInUsec();

        public native long serviceTimingApp();

        public native long startInUsec();

        public native long startTransferInUsec();

        @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
        public String toString() {
            return "url: " + url() + " start: " + startInUsec() + " dnsLookup: " + dnsLookupInUsec() + " serverConnected: " + serverConnectedInUsec() + " appConnected: " + appConnectedInUsec() + " preTransfer: " + preTransferInUsec() + " startTransfer: " + startTransferInUsec() + " totalDuration: " + totalDurationInUsec() + " serviceTimingApp: " + serviceTimingApp();
        }

        public native long totalDurationInUsec();

        @StdString
        public native String url();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mediaplatform::HTTPRequestMetrics>"})
    @Namespace("")
    public static class HTTPRequestMetricsPtr extends Pointer {
        public native HTTPRequestMetricsNative get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::vector<std::shared_ptr<mediaplatform::HTTPRequestMetrics>>"})
    @Namespace("")
    public static class HTTPRequestMetricsVector extends Pointer {
        @ByRef
        @Name({"operator[]"})
        public native HTTPRequestMetricsPtr get(@Cast({"size_t"}) long j10);

        @Name({"empty"})
        public native boolean isEmpty();

        public native long size();
    }

    static {
        Loader.load();
    }
}
