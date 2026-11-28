package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0016\u0018\u0000 X2\u00020\u0001:\u0002YXB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R(\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R(\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R(\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R(\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R(\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R4\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010+\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R(\u0010.\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R(\u00101\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u0012R(\u00107\u001a\u0004\u0018\u0001022\b\u0010\b\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u0010:\u001a\u0004\u0018\u0001022\b\u0010\b\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00104\"\u0004\b9\u00106R(\u0010=\u001a\u0004\u0018\u0001022\b\u0010\b\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u00104\"\u0004\b<\u00106R(\u0010@\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R(\u0010C\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010\u0010\"\u0004\bB\u0010\u0012R(\u0010I\u001a\u0004\u0018\u00010D2\b\u0010\b\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010L\u001a\u0004\u0018\u00010D2\b\u0010\b\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR(\u0010O\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010\n\"\u0004\bN\u0010\fR(\u0010R\u001a\u0004\u0018\u0001022\b\u0010\b\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u00104\"\u0004\bQ\u00106R(\u0010S\u001a\u0004\u0018\u00010D2\b\u0010\b\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010F\"\u0004\bT\u0010HR(\u0010W\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010\n\"\u0004\bV\u0010\f¨\u0006Z"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;", "internal", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;", "", "value", "getCellularDataBearerTechnology", "()Ljava/lang/String;", "setCellularDataBearerTechnology", "(Ljava/lang/String;)V", "cellularDataBearerTechnology", "LHj/a;", "getConnectionStartTime-FghU774", "()LHj/a;", "setConnectionStartTime-BwNAW2A", "(LHj/a;)V", "connectionStartTime", "getConnectionEndTime-FghU774", "setConnectionEndTime-BwNAW2A", "connectionEndTime", "getSecureConnectionStartTime-FghU774", "setSecureConnectionStartTime-BwNAW2A", "secureConnectionStartTime", "getSecureConnectionEndTime-FghU774", "setSecureConnectionEndTime-BwNAW2A", "secureConnectionEndTime", "getDomainLookupStartTime-FghU774", "setDomainLookupStartTime-BwNAW2A", "domainLookupStartTime", "getDomainLookupEndTime-FghU774", "setDomainLookupEndTime-BwNAW2A", "domainLookupEndTime", "", "getFormattedDNSAddresses", "()[Ljava/lang/String;", "setFormattedDNSAddresses", "([Ljava/lang/String;)V", "formattedDNSAddresses", "getFetchStartTime-FghU774", "setFetchStartTime-BwNAW2A", "fetchStartTime", "getRequestStartTime-FghU774", "setRequestStartTime-BwNAW2A", "requestStartTime", "getRequestEndTime-FghU774", "setRequestEndTime-BwNAW2A", "requestEndTime", "Lai/z;", "getRequestMessageSize-6VbMDqA", "()Lai/z;", "setRequestMessageSize-ADd3fzo", "(Lai/z;)V", "requestMessageSize", "getCompressedResponseMessageSize-6VbMDqA", "setCompressedResponseMessageSize-ADd3fzo", "compressedResponseMessageSize", "getUncompressedResponseMessageSize-6VbMDqA", "setUncompressedResponseMessageSize-ADd3fzo", "uncompressedResponseMessageSize", "getResponseStartTime-FghU774", "setResponseStartTime-BwNAW2A", "responseStartTime", "getResponseEndTime-FghU774", "setResponseEndTime-BwNAW2A", "responseEndTime", "", "getResponseLoadedFromCache", "()Ljava/lang/Boolean;", "setResponseLoadedFromCache", "(Ljava/lang/Boolean;)V", "responseLoadedFromCache", "getConnectionReused", "setConnectionReused", "connectionReused", "getResolvedIPAddress", "setResolvedIPAddress", "resolvedIPAddress", "getRedirectCount-6VbMDqA", "setRedirectCount-ADd3fzo", "redirectCount", "isTCPFastOpenEnabled", "setTCPFastOpenEnabled", "getNetworkProtocolName", "setNetworkProtocolName", "networkProtocolName", "Companion", "Internal", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPMetrics {
    public static final com.apple.mediaservices.amskit.network.HTTPMetrics.Companion Companion = null;
    public final com.apple.mediaservices.amskit.network.HTTPMetrics.Internal internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;", "", "<init>", "()V", "fromNative", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "native", "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;", "fromNative$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.network.HTTPMetrics fromNative$AMSKit_fullRelease(com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r4) {
                r3 = this;
                java.lang.String r3 = "native"
                kotlin.jvm.internal.l.g(r4, r3)
                com.apple.mediaservices.amskit.network.HTTPMetrics r3 = new com.apple.mediaservices.amskit.network.HTTPMetrics
                r3.<init>()
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                java.lang.String r1 = r4.cellularDataBearerTechnology()
                r0.cellularDataBearerTechnology = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.connectionStartTime()
                java.lang.String r2 = "connectionStartTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.connectionStartTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.connectionEndTime()
                java.lang.String r2 = "connectionEndTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.connectionEndTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.secureConnectionStartTime()
                java.lang.String r2 = "secureConnectionStartTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.secureConnectionStartTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.secureConnectionEndTime()
                java.lang.String r2 = "secureConnectionEndTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.secureConnectionEndTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.domainLookupStartTime()
                java.lang.String r2 = "domainLookupStartTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.domainLookupStartTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.domainLookupEndTime()
                java.lang.String r2 = "domainLookupEndTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.domainLookupEndTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.StringVector r1 = r4.formattedDNSAddresses()
                java.lang.String r2 = "formattedDNSAddresses(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                Fj.i r1 = com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.asSequence(r1)
                java.util.List r1 = Fj.t.M(r1)
                r2 = 0
                java.lang.String[] r2 = new java.lang.String[r2]
                java.lang.Object[] r1 = r1.toArray(r2)
                java.lang.String[] r1 = (java.lang.String[]) r1
                r0.formattedDNSAddresses = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.fetchStartTime()
                java.lang.String r2 = "fetchStartTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.fetchStartTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.requestStartTime()
                java.lang.String r2 = "requestStartTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.requestStartTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.requestEndTime()
                java.lang.String r2 = "requestEndTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.requestEndTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                org.bytedeco.javacpp.LongPointer r1 = r4.requestMessageSize()
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$valueOrNull(r1)
                r0.requestMessageSize = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                org.bytedeco.javacpp.LongPointer r1 = r4.compressedResponseMessageSize()
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$valueOrNull(r1)
                r0.compressedResponseMessageSize = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                org.bytedeco.javacpp.LongPointer r1 = r4.uncompressedResponseMessageSize()
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$valueOrNull(r1)
                r0.uncompressedResponseMessageSize = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.responseStartTime()
                java.lang.String r2 = "responseStartTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.responseStartTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r1 = r4.responseEndTime()
                java.lang.String r2 = "responseEndTime(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$toMsOrNull(r1)
                r0.responseEndTime = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                org.bytedeco.javacpp.BoolPointer r1 = r4.responseLoadedFromCache()
                java.lang.Boolean r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$valueOrNull(r1)
                r0.responseLoadedFromCache = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                org.bytedeco.javacpp.BoolPointer r1 = r4.connectionReused()
                java.lang.Boolean r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$valueOrNull(r1)
                r0.connectionReused = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                java.lang.String r1 = r4.resolvedIPAddress()
                r0.resolvedIPAddress = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                org.bytedeco.javacpp.LongPointer r1 = r4.redirectCount()
                java.lang.Long r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$valueOrNull(r1)
                r0.redirectCount = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                org.bytedeco.javacpp.BoolPointer r1 = r4.isTCPFastOpenEnabled()
                java.lang.Boolean r1 = com.apple.mediaservices.amskit.network.HTTPMetricsKt.access$valueOrNull(r1)
                r0.isTCPFastOpenEnabled = r1
                com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r3.internal
                java.lang.String r4 = r4.networkProtocolName()
                r0.networkProtocolName = r4
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;", "", "<init>", "()V", "cellularDataBearerTechnology", "", "connectionStartTime", "", "Ljava/lang/Long;", "connectionEndTime", "secureConnectionStartTime", "secureConnectionEndTime", "domainLookupStartTime", "domainLookupEndTime", "formattedDNSAddresses", "", "[Ljava/lang/String;", "fetchStartTime", "requestStartTime", "requestEndTime", "requestMessageSize", "compressedResponseMessageSize", "uncompressedResponseMessageSize", "responseStartTime", "responseEndTime", "responseLoadedFromCache", "", "Ljava/lang/Boolean;", "connectionReused", "resolvedIPAddress", "redirectCount", "isTCPFastOpenEnabled", "networkProtocolName", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Internal {
        public java.lang.String cellularDataBearerTechnology;
        public java.lang.Long compressedResponseMessageSize;
        public java.lang.Long connectionEndTime;
        public java.lang.Boolean connectionReused;
        public java.lang.Long connectionStartTime;
        public java.lang.Long domainLookupEndTime;
        public java.lang.Long domainLookupStartTime;
        public java.lang.Long fetchStartTime;
        public java.lang.String[] formattedDNSAddresses;
        public java.lang.Boolean isTCPFastOpenEnabled;
        public java.lang.String networkProtocolName;
        public java.lang.Long redirectCount;
        public java.lang.Long requestEndTime;
        public java.lang.Long requestMessageSize;
        public java.lang.Long requestStartTime;
        public java.lang.String resolvedIPAddress;
        public java.lang.Long responseEndTime;
        public java.lang.Boolean responseLoadedFromCache;
        public java.lang.Long responseStartTime;
        public java.lang.Long secureConnectionEndTime;
        public java.lang.Long secureConnectionStartTime;
        public java.lang.Long uncompressedResponseMessageSize;

        public Internal() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.mediaservices.amskit.network.HTTPMetrics$Companion r0 = new com.apple.mediaservices.amskit.network.HTTPMetrics$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.network.HTTPMetrics.Companion = r0
            return
    }

    public HTTPMetrics() {
            r1 = this;
            r1.<init>()
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = new com.apple.mediaservices.amskit.network.HTTPMetrics$Internal
            r0.<init>()
            r1.internal = r0
            return
    }

    public final java.lang.String getCellularDataBearerTechnology() {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            java.lang.String r0 = r0.cellularDataBearerTechnology
            return r0
    }

    /* JADX INFO: renamed from: getCompressedResponseMessageSize-6VbMDqA, reason: not valid java name */
    public final p020ai.z m276getCompressedResponseMessageSize6VbMDqA() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.compressedResponseMessageSize
            if (r2 == 0) goto L10
            long r0 = r2.longValue()
            ai.z r2 = new ai.z
            r2.<init>(r0)
            return r2
        L10:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getConnectionEndTime-FghU774, reason: not valid java name */
    public final Hj.a m277getConnectionEndTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.connectionEndTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    public final java.lang.Boolean getConnectionReused() {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            java.lang.Boolean r0 = r0.connectionReused
            return r0
    }

    /* JADX INFO: renamed from: getConnectionStartTime-FghU774, reason: not valid java name */
    public final Hj.a m278getConnectionStartTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.connectionStartTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getDomainLookupEndTime-FghU774, reason: not valid java name */
    public final Hj.a m279getDomainLookupEndTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.domainLookupEndTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getDomainLookupStartTime-FghU774, reason: not valid java name */
    public final Hj.a m280getDomainLookupStartTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.domainLookupStartTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getFetchStartTime-FghU774, reason: not valid java name */
    public final Hj.a m281getFetchStartTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.fetchStartTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    public final java.lang.String[] getFormattedDNSAddresses() {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            java.lang.String[] r0 = r0.formattedDNSAddresses
            return r0
    }

    public final java.lang.String getNetworkProtocolName() {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            java.lang.String r0 = r0.networkProtocolName
            return r0
    }

    /* JADX INFO: renamed from: getRedirectCount-6VbMDqA, reason: not valid java name */
    public final p020ai.z m282getRedirectCount6VbMDqA() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.redirectCount
            if (r2 == 0) goto L10
            long r0 = r2.longValue()
            ai.z r2 = new ai.z
            r2.<init>(r0)
            return r2
        L10:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getRequestEndTime-FghU774, reason: not valid java name */
    public final Hj.a m283getRequestEndTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.requestEndTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getRequestMessageSize-6VbMDqA, reason: not valid java name */
    public final p020ai.z m284getRequestMessageSize6VbMDqA() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.requestMessageSize
            if (r2 == 0) goto L10
            long r0 = r2.longValue()
            ai.z r2 = new ai.z
            r2.<init>(r0)
            return r2
        L10:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getRequestStartTime-FghU774, reason: not valid java name */
    public final Hj.a m285getRequestStartTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.requestStartTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    public final java.lang.String getResolvedIPAddress() {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            java.lang.String r0 = r0.resolvedIPAddress
            return r0
    }

    /* JADX INFO: renamed from: getResponseEndTime-FghU774, reason: not valid java name */
    public final Hj.a m286getResponseEndTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.responseEndTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    public final java.lang.Boolean getResponseLoadedFromCache() {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            java.lang.Boolean r0 = r0.responseLoadedFromCache
            return r0
    }

    /* JADX INFO: renamed from: getResponseStartTime-FghU774, reason: not valid java name */
    public final Hj.a m287getResponseStartTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.responseStartTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getSecureConnectionEndTime-FghU774, reason: not valid java name */
    public final Hj.a m288getSecureConnectionEndTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.secureConnectionEndTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getSecureConnectionStartTime-FghU774, reason: not valid java name */
    public final Hj.a m289getSecureConnectionStartTimeFghU774() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.secureConnectionStartTime
            if (r2 == 0) goto L16
            long r0 = r2.longValue()
            Hj.c r2 = Hj.c.MILLISECONDS
            long r0 = Gj.C1149a.v(r0, r2)
            Hj.a r2 = new Hj.a
            r2.<init>(r0)
            return r2
        L16:
            r2 = 0
            return r2
    }

    /* JADX INFO: renamed from: getUncompressedResponseMessageSize-6VbMDqA, reason: not valid java name */
    public final p020ai.z m290getUncompressedResponseMessageSize6VbMDqA() {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            java.lang.Long r2 = r2.uncompressedResponseMessageSize
            if (r2 == 0) goto L10
            long r0 = r2.longValue()
            ai.z r2 = new ai.z
            r2.<init>(r0)
            return r2
        L10:
            r2 = 0
            return r2
    }

    public final java.lang.Boolean isTCPFastOpenEnabled() {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            java.lang.Boolean r0 = r0.isTCPFastOpenEnabled
            return r0
    }

    public final void setCellularDataBearerTechnology(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            r0.cellularDataBearerTechnology = r1
            return
    }

    /* JADX INFO: renamed from: setCompressedResponseMessageSize-ADd3fzo, reason: not valid java name */
    public final void m291setCompressedResponseMessageSizeADd3fzo(p020ai.z r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lb
            long r0 = r3.f29130a
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r2.compressedResponseMessageSize = r3
            return
    }

    /* JADX INFO: renamed from: setConnectionEndTime-BwNAW2A, reason: not valid java name */
    public final void m292setConnectionEndTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            kotlin.jvm.internal.l.d(r3)
            r2.connectionEndTime = r3
            return
    }

    public final void setConnectionReused(java.lang.Boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            r0.connectionReused = r1
            return
    }

    /* JADX INFO: renamed from: setConnectionStartTime-BwNAW2A, reason: not valid java name */
    public final void m293setConnectionStartTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            kotlin.jvm.internal.l.d(r3)
            r2.connectionStartTime = r3
            return
    }

    /* JADX INFO: renamed from: setDomainLookupEndTime-BwNAW2A, reason: not valid java name */
    public final void m294setDomainLookupEndTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.domainLookupEndTime = r3
            return
    }

    /* JADX INFO: renamed from: setDomainLookupStartTime-BwNAW2A, reason: not valid java name */
    public final void m295setDomainLookupStartTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.domainLookupStartTime = r3
            return
    }

    /* JADX INFO: renamed from: setFetchStartTime-BwNAW2A, reason: not valid java name */
    public final void m296setFetchStartTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.fetchStartTime = r3
            return
    }

    public final void setFormattedDNSAddresses(java.lang.String[] r1) {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            r0.formattedDNSAddresses = r1
            return
    }

    public final void setNetworkProtocolName(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            r0.networkProtocolName = r1
            return
    }

    /* JADX INFO: renamed from: setRedirectCount-ADd3fzo, reason: not valid java name */
    public final void m297setRedirectCountADd3fzo(p020ai.z r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lb
            long r0 = r3.f29130a
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r2.redirectCount = r3
            return
    }

    /* JADX INFO: renamed from: setRequestEndTime-BwNAW2A, reason: not valid java name */
    public final void m298setRequestEndTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.requestEndTime = r3
            return
    }

    /* JADX INFO: renamed from: setRequestMessageSize-ADd3fzo, reason: not valid java name */
    public final void m299setRequestMessageSizeADd3fzo(p020ai.z r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lb
            long r0 = r3.f29130a
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r2.requestMessageSize = r3
            return
    }

    /* JADX INFO: renamed from: setRequestStartTime-BwNAW2A, reason: not valid java name */
    public final void m300setRequestStartTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.requestStartTime = r3
            return
    }

    public final void setResolvedIPAddress(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            r0.resolvedIPAddress = r1
            return
    }

    /* JADX INFO: renamed from: setResponseEndTime-BwNAW2A, reason: not valid java name */
    public final void m301setResponseEndTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.responseEndTime = r3
            return
    }

    public final void setResponseLoadedFromCache(java.lang.Boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            r0.responseLoadedFromCache = r1
            return
    }

    /* JADX INFO: renamed from: setResponseStartTime-BwNAW2A, reason: not valid java name */
    public final void m302setResponseStartTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.responseStartTime = r3
            return
    }

    /* JADX INFO: renamed from: setSecureConnectionEndTime-BwNAW2A, reason: not valid java name */
    public final void m303setSecureConnectionEndTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.secureConnectionEndTime = r3
            return
    }

    /* JADX INFO: renamed from: setSecureConnectionStartTime-BwNAW2A, reason: not valid java name */
    public final void m304setSecureConnectionStartTimeBwNAW2A(Hj.a r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lf
            long r0 = r3.f6552a
            long r0 = Hj.a.n(r0)
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto L10
        Lf:
            r3 = 0
        L10:
            r2.secureConnectionStartTime = r3
            return
    }

    public final void setTCPFastOpenEnabled(java.lang.Boolean r1) {
            r0 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r0 = r0.internal
            r0.isTCPFastOpenEnabled = r1
            return
    }

    /* JADX INFO: renamed from: setUncompressedResponseMessageSize-ADd3fzo, reason: not valid java name */
    public final void m305setUncompressedResponseMessageSizeADd3fzo(p020ai.z r3) {
            r2 = this;
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r2 = r2.internal
            if (r3 == 0) goto Lb
            long r0 = r3.f29130a
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            goto Lc
        Lb:
            r3 = 0
        Lc:
            r2.uncompressedResponseMessageSize = r3
            return
    }
}
