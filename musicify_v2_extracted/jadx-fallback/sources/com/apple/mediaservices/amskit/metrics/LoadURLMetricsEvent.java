package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005BG\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0004\u0010\u0011BC\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0004\u0010\u0014J)\u0010\u0016\u001a\u00020\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b&\u0010\u001dR(\u0010'\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u001dR(\u0010-\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010)\"\u0004\b,\u0010\u001dR(\u00104\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010;\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010>\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R(\u0010B\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010)\"\u0004\bA\u0010\u001dR(\u0010E\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010)\"\u0004\bD\u0010\u001dR(\u0010H\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010)\"\u0004\bG\u0010\u001dR(\u0010K\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u00108\"\u0004\bJ\u0010:R(\u0010N\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u00108\"\u0004\bM\u0010:R0\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0O2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0O8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010W\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010)\"\u0004\bV\u0010\u001dR(\u0010Z\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u00108\"\u0004\bY\u0010:R(\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R(\u0010`\u001a\u0004\u0018\u00010[2\b\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010]\"\u0004\ba\u0010_R(\u0010d\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010)\"\u0004\bc\u0010\u001dR(\u0010g\u001a\u0004\u0018\u00010.2\b\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u00101\"\u0004\bf\u00103R(\u0010j\u001a\u0004\u0018\u00010[2\b\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010]\"\u0004\bi\u0010_R(\u0010m\u001a\u0004\u0018\u00010.2\b\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u00101\"\u0004\bl\u00103R(\u0010p\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u00108\"\u0004\bo\u0010:R(\u0010s\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u00108\"\u0004\br\u0010:R(\u0010v\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010)\"\u0004\bu\u0010\u001dR(\u0010y\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010)\"\u0004\bx\u0010\u001dR(\u0010|\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u00108\"\u0004\b{\u0010:R+\u0010\u0082\u0001\u001a\u0004\u0018\u00010}2\b\u0010%\u001a\u0004\u0018\u00010}8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R+\u0010\u0085\u0001\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010)\"\u0005\b\u0084\u0001\u0010\u001dR+\u0010\u0088\u0001\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0086\u0001\u00108\"\u0005\b\u0087\u0001\u0010:R+\u0010\u008b\u0001\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0001\u00108\"\u0005\b\u008a\u0001\u0010:R+\u0010\u008e\u0001\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008c\u0001\u00108\"\u0005\b\u008d\u0001\u0010:R+\u0010\u0091\u0001\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008f\u0001\u00108\"\u0005\b\u0090\u0001\u0010:R/\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0092\u00012\t\u0010?\u001a\u0005\u0018\u00010\u0092\u00018G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R+\u0010\u009a\u0001\u001a\u0004\u0018\u00010.2\b\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0098\u0001\u00101\"\u0005\b\u0099\u0001\u00103R+\u0010\u009d\u0001\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009b\u0001\u0010)\"\u0005\b\u009c\u0001\u0010\u001dR/\u0010£\u0001\u001a\u0005\u0018\u00010\u009e\u00012\t\u0010?\u001a\u0005\u0018\u00010\u009e\u00018G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R/\u0010¦\u0001\u001a\u0005\u0018\u00010\u009e\u00012\t\u0010?\u001a\u0005\u0018\u00010\u009e\u00018G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¤\u0001\u0010 \u0001\"\u0006\b¥\u0001\u0010¢\u0001R/\u0010©\u0001\u001a\u0005\u0018\u00010\u0092\u00012\t\u0010?\u001a\u0005\u0018\u00010\u0092\u00018G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b§\u0001\u0010\u0094\u0001\"\u0006\b¨\u0001\u0010\u0096\u0001R+\u0010¬\u0001\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bª\u0001\u0010)\"\u0005\b«\u0001\u0010\u001dR\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006±\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;", "ptr", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "", "topic", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "httpMetrics", "Lkotlin/Function1;", "", "block", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V", "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "config", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V", "getHeader", "withHeaderValues", "(Loi/l;)V", "loadURLMetricsEventConfig", "withConfig", "(Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;)V", "timeString", "withResponseTimePoint", "(Ljava/lang/String;)V", "transactionMetrics", "withTransactionMetrics", "(Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V", "", "throwable", "withError", "(Ljava/lang/Throwable;)V", "method", "withRequestMethod", "appleTimingApp", "getAppleTimingApp", "()Ljava/lang/String;", "setAppleTimingApp", "getCellularDataBearerTechnology", "setCellularDataBearerTechnology", "cellularDataBearerTechnology", "Lai/z;", "size", "getCompressedResponseMessageSize-6VbMDqA", "()Lai/z;", "setCompressedResponseMessageSize-ADd3fzo", "(Lai/z;)V", "compressedResponseMessageSize", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "time", "getConnectionEndTimePoint", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "setConnectionEndTimePoint", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "connectionEndTimePoint", "getConnectionStartTimePoint", "setConnectionStartTimePoint", "connectionStartTimePoint", "value", "getConnectionType", "setConnectionType", "connectionType", "getCorrelationKey", "setCorrelationKey", "correlationKey", "getDataCenterEnvironment", "setDataCenterEnvironment", "dataCenterEnvironment", "getDomainLookupEndTimePoint", "setDomainLookupEndTimePoint", "domainLookupEndTimePoint", "getDomainLookupStartTimePoint", "setDomainLookupStartTimePoint", "domainLookupStartTimePoint", "", "getDnsServers", "()Ljava/util/List;", "setDnsServers", "(Ljava/util/List;)V", "dnsServers", "getEdgeNodeCacheStatus", "setEdgeNodeCacheStatus", "edgeNodeCacheStatus", "getFetchStartTimePoint", "setFetchStartTimePoint", "fetchStartTimePoint", "", "isCachedResponse", "()Ljava/lang/Boolean;", "setCachedResponse", "(Ljava/lang/Boolean;)V", "isReusedConnection", "setReusedConnection", "getOriginatingBundleIdentifier", "setOriginatingBundleIdentifier", "originatingBundleIdentifier", "getRedirectCount-6VbMDqA", "setRedirectCount-ADd3fzo", "redirectCount", "getTcpFastOpenEnabled", "setTcpFastOpenEnabled", "tcpFastOpenEnabled", "getRequestMessageSize-6VbMDqA", "setRequestMessageSize-ADd3fzo", "requestMessageSize", "getRequestStartTimePoint", "setRequestStartTimePoint", "requestStartTimePoint", "getRequestEndTimePoint", "setRequestEndTimePoint", "requestEndTimePoint", "getRequestURL", "setRequestURL", "requestURL", "getResolvedIPAddress", "setResolvedIPAddress", "resolvedIPAddress", "getResponseTimePoint", "setResponseTimePoint", "responseTimePoint", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "getRequestMethod", "()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "setRequestMethod", "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;)V", "requestMethod", "getNetworkProtocolName", "setNetworkProtocolName", "networkProtocolName", "getResponseEndTimePoint", "setResponseEndTimePoint", "responseEndTimePoint", "getResponseStartTimePoint", "setResponseStartTimePoint", "responseStartTimePoint", "getSecureConnectionEndTimePoint", "setSecureConnectionEndTimePoint", "secureConnectionEndTimePoint", "getSecureConnectionStartTimePoint", "setSecureConnectionStartTimePoint", "secureConnectionStartTimePoint", "", "getStatusCode", "()Ljava/lang/Long;", "setStatusCode", "(Ljava/lang/Long;)V", "statusCode", "getUncompressedResponseMessageSize-6VbMDqA", "setUncompressedResponseMessageSize-ADd3fzo", "uncompressedResponseMessageSize", "getWtResponseHeader", "setWtResponseHeader", "wtResponseHeader", "", "getXpSamplingPercentageCachedResponse", "()Ljava/lang/Double;", "setXpSamplingPercentageCachedResponse", "(Ljava/lang/Double;)V", "xpSamplingPercentageCachedResponse", "getXpSamplingPercentageUsers", "setXpSamplingPercentageUsers", "xpSamplingPercentageUsers", "getXpSessionDuration", "setXpSessionDuration", "xpSessionDuration", "getXxdcResponseHeader", "setXxdcResponseHeader", "xxdcResponseHeader", "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;", "getLoadUrlEvent", "()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;", "loadUrlEvent", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoadURLMetricsEvent extends com.apple.mediaservices.amskit.metrics.MetricsProvider.Event {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod[] r0 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Connect     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Delete     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Get     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Head     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Options     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Patch     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Post     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Put     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.mediaservices.amskit.network.IAndroidNetworkProvider$HTTPMethod r1 = com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod.Trace     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public LoadURLMetricsEvent(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig r4, com.apple.mediaservices.amskit.network.HTTPMetrics r5, p308oi.l<? super com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent, kotlin.Unit> r6) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr$Companion r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.Companion
            com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r2 = r0.make(r2, r3, r4)
            r1.<init>(r2)
            if (r5 == 0) goto L22
            r1.withTransactionMetrics(r5)
        L22:
            r6.invoke(r1)
            return
    }

    public /* synthetic */ LoadURLMetricsEvent(com.apple.mediaservices.amskit.AMSKit r7, com.apple.mediaservices.amskit.AndroidBundleInfo r8, com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig r9, com.apple.mediaservices.amskit.network.HTTPMetrics r10, p308oi.l r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r13 = r12 & 8
            if (r13 == 0) goto L5
            r10 = 0
        L5:
            r4 = r10
            r10 = r12 & 16
            if (r10 == 0) goto L10
            I.b1 r11 = new I.b1
            r10 = 6
            r11.<init>(r10)
        L10:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public LoadURLMetricsEvent(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, java.lang.String r4, com.apple.mediaservices.amskit.network.HTTPMetrics r5, p308oi.l<? super com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent, kotlin.Unit> r6) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr$Companion r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr.Companion
            com.apple.mediaservices.amskit.bindings.EventUPtr$LoadUrlMetricsEventUPtr r2 = r0.make(r2, r3, r4)
            r1.<init>(r2)
            if (r5 == 0) goto L1d
            r1.withTransactionMetrics(r5)
        L1d:
            r6.invoke(r1)
            return
    }

    public /* synthetic */ LoadURLMetricsEvent(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, java.lang.String r4, com.apple.mediaservices.amskit.network.HTTPMetrics r5, p308oi.l r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r1 = this;
            r8 = r7 & 4
            r0 = 0
            if (r8 == 0) goto L6
            r4 = r0
        L6:
            r8 = r7 & 8
            if (r8 == 0) goto Lb
            r5 = r0
        Lb:
            r7 = r7 & 16
            if (r7 == 0) goto L15
            I.a1 r6 = new I.a1
            r7 = 6
            r6.<init>(r7)
        L15:
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    private LoadURLMetricsEvent(com.apple.mediaservices.amskit.bindings.EventUPtr.LoadUrlMetricsEventUPtr r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.EventUPtr<*>"
            kotlin.jvm.internal.l.e(r2, r0)
            r1.<init>(r2)
            return
    }

    private static final kotlin.Unit _init_$lambda$0(com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final kotlin.Unit _init_$lambda$2(com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r0) {
            kotlin.Unit r0 = _init_$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent r0) {
            kotlin.Unit r0 = _init_$lambda$2(r0)
            return r0
    }

    private final com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent getLoadUrlEvent() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent"
            kotlin.jvm.internal.l.e(r1, r0)
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = (com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent) r1
            return r1
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getAppleTimingApp() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getCellularDataBearerTechnology() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    /* JADX INFO: renamed from: getCompressedResponseMessageSize-6VbMDqA, reason: not valid java name */
    public final p020ai.z m263getCompressedResponseMessageSize6VbMDqA() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getConnectionEndTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getConnectionStartTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getConnectionType() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getCorrelationKey() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getDataCenterEnvironment() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.util.List<java.lang.String> getDnsServers() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getDomainLookupEndTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getDomainLookupStartTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEdgeNodeCacheStatus() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getFetchStartTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getNetworkProtocolName() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getOriginatingBundleIdentifier() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    /* JADX INFO: renamed from: getRedirectCount-6VbMDqA, reason: not valid java name */
    public final p020ai.z m264getRedirectCount6VbMDqA() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getRequestEndTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    /* JADX INFO: renamed from: getRequestMessageSize-6VbMDqA, reason: not valid java name */
    public final p020ai.z m265getRequestMessageSize6VbMDqA() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod getRequestMethod() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getRequestStartTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getRequestURL() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getResolvedIPAddress() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getResponseEndTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getResponseStartTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getResponseTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getSecureConnectionEndTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getSecureConnectionStartTimePoint() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getStatusCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Boolean getTcpFastOpenEnabled() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    /* JADX INFO: renamed from: getUncompressedResponseMessageSize-6VbMDqA, reason: not valid java name */
    public final p020ai.z m266getUncompressedResponseMessageSize6VbMDqA() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getWtResponseHeader() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Double getXpSamplingPercentageCachedResponse() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Double getXpSamplingPercentageUsers() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getXpSessionDuration() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getXxdcResponseHeader() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Boolean isCachedResponse() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Boolean isReusedConnection() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    public final void setAppleTimingApp(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withAppleTimingApp(r1)
            return
    }

    public final void setCachedResponse(java.lang.Boolean r3) {
            r2 = this;
            if (r3 == 0) goto Ld
            r0 = 1
            boolean[] r0 = new boolean[r0]
            boolean r3 = r3.booleanValue()
            r1 = 0
            r0[r1] = r3
            goto Le
        Ld:
            r0 = 0
        Le:
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r2 = r2.getLoadUrlEvent()
            r2.withIsCachedResponse(r0)
            return
    }

    public final void setCellularDataBearerTechnology(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withCellularDataBearerTechnology(r1)
            return
    }

    /* JADX INFO: renamed from: setCompressedResponseMessageSize-ADd3fzo, reason: not valid java name */
    public final void m267setCompressedResponseMessageSizeADd3fzo(p020ai.z r5) {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r4 = r4.getLoadUrlEvent()
            if (r5 == 0) goto Lf
            r0 = 1
            long[] r0 = new long[r0]
            r1 = 0
            long r2 = r5.f29130a
            r0[r1] = r2
            goto L10
        Lf:
            r0 = 0
        L10:
            r4.withCompressedResponseMessageSize(r0)
            return
    }

    public final void setConnectionEndTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withConnectionEndTimePoint(r2)
            return
    }

    public final void setConnectionStartTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withConnectionStartTimePoint(r2)
            return
    }

    public final void setConnectionType(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withConnectionType(r1)
            return
    }

    public final void setCorrelationKey(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withCorrelationKey(r1)
            return
    }

    public final void setDataCenterEnvironment(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withDataCenterEnvironment(r1)
            return
    }

    public final void setDnsServers(java.util.List<java.lang.String> r3) {
            r2 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.bindings.StringVector r0 = new com.apple.mediaservices.amskit.bindings.StringVector
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        Le:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.push_back(r1)
            goto Le
        L1e:
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r2 = r2.getLoadUrlEvent()
            r2.withDNSServers(r0)
            return
    }

    public final void setDomainLookupEndTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withDomainLookupEndTimePoint(r2)
            return
    }

    public final void setDomainLookupStartTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withDomainLookupStartTimePoint(r2)
            return
    }

    public final void setEdgeNodeCacheStatus(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withEdgeNodeCacheStatus(r1)
            return
    }

    public final void setFetchStartTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withFetchStartTimePoint(r2)
            return
    }

    public final void setNetworkProtocolName(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withNetworkProtocolName(r1)
            return
    }

    public final void setOriginatingBundleIdentifier(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withOriginatingBundleIdentifier(r1)
            return
    }

    /* JADX INFO: renamed from: setRedirectCount-ADd3fzo, reason: not valid java name */
    public final void m268setRedirectCountADd3fzo(p020ai.z r5) {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r4 = r4.getLoadUrlEvent()
            if (r5 == 0) goto Lf
            r0 = 1
            long[] r0 = new long[r0]
            r1 = 0
            long r2 = r5.f29130a
            r0[r1] = r2
            goto L10
        Lf:
            r0 = 0
        L10:
            r4.withRedirectCount(r0)
            return
    }

    public final void setRequestEndTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withRequestEndTimePoint(r2)
            return
    }

    /* JADX INFO: renamed from: setRequestMessageSize-ADd3fzo, reason: not valid java name */
    public final void m269setRequestMessageSizeADd3fzo(p020ai.z r5) {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r4 = r4.getLoadUrlEvent()
            if (r5 == 0) goto Lf
            r0 = 1
            long[] r0 = new long[r0]
            r1 = 0
            long r2 = r5.f29130a
            r0[r1] = r2
            goto L10
        Lf:
            r0 = 0
        L10:
            r4.withRequestMessageSize(r0)
            return
    }

    public final void setRequestMethod(com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod r2) {
            r1 = this;
            if (r2 != 0) goto Lb
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            r2 = 0
            r1.withRequestMethod(r2)
            return
        Lb:
            int[] r0 = com.apple.mediaservices.amskit.metrics.LoadURLMetricsEvent.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            switch(r2) {
                case 1: goto L2d;
                case 2: goto L2b;
                case 3: goto L29;
                case 4: goto L27;
                case 5: goto L25;
                case 6: goto L23;
                case 7: goto L21;
                case 8: goto L1f;
                case 9: goto L1c;
                default: goto L16;
            }
        L16:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L1c:
            r2 = 8
            goto L2e
        L1f:
            r2 = 7
            goto L2e
        L21:
            r2 = 6
            goto L2e
        L23:
            r2 = 5
            goto L2e
        L25:
            r2 = 4
            goto L2e
        L27:
            r2 = 3
            goto L2e
        L29:
            r2 = 2
            goto L2e
        L2b:
            r2 = 1
            goto L2e
        L2d:
            r2 = 0
        L2e:
            java.lang.String r2 = com.apple.mediaservices.amskit.bindings.HTTPConstants.toString(r2)
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            r1.withRequestMethod(r2)
            return
    }

    public final void setRequestStartTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withRequestStartTimePoint(r2)
            return
    }

    public final void setRequestURL(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withRequestURL(r1)
            return
    }

    public final void setResolvedIPAddress(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withResolvedIPAddress(r1)
            return
    }

    public final void setResponseEndTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withResponseEndTimePoint(r2)
            return
    }

    public final void setResponseStartTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withResponseStartTimePoint(r2)
            return
    }

    public final void setResponseTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withResponseTimePoint(r2)
            return
    }

    public final void setReusedConnection(java.lang.Boolean r3) {
            r2 = this;
            if (r3 == 0) goto Ld
            r0 = 1
            boolean[] r0 = new boolean[r0]
            boolean r3 = r3.booleanValue()
            r1 = 0
            r0[r1] = r3
            goto Le
        Ld:
            r0 = 0
        Le:
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r2 = r2.getLoadUrlEvent()
            r2.withIsReusedConnection(r0)
            return
    }

    public final void setSecureConnectionEndTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withSecureConnectionEndTimePoint(r2)
            return
    }

    public final void setSecureConnectionStartTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withSecureConnectionStartTimePoint(r2)
            return
    }

    public final void setStatusCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r3 = r3.getLoadUrlEvent()
            if (r4 == 0) goto L11
            long r0 = r4.longValue()
            r4 = 1
            long[] r4 = new long[r4]
            r2 = 0
            r4[r2] = r0
            goto L12
        L11:
            r4 = 0
        L12:
            r3.withStatusCode(r4)
            return
    }

    public final void setTcpFastOpenEnabled(java.lang.Boolean r3) {
            r2 = this;
            if (r3 == 0) goto Ld
            r0 = 1
            boolean[] r0 = new boolean[r0]
            boolean r3 = r3.booleanValue()
            r1 = 0
            r0[r1] = r3
            goto Le
        Ld:
            r0 = 0
        Le:
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r2 = r2.getLoadUrlEvent()
            r2.withTCPFastOpenEnabled(r0)
            return
    }

    /* JADX INFO: renamed from: setUncompressedResponseMessageSize-ADd3fzo, reason: not valid java name */
    public final void m270setUncompressedResponseMessageSizeADd3fzo(p020ai.z r5) {
            r4 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r4 = r4.getLoadUrlEvent()
            if (r5 == 0) goto Lf
            r0 = 1
            long[] r0 = new long[r0]
            r1 = 0
            long r2 = r5.f29130a
            r0[r1] = r2
            goto L10
        Lf:
            r0 = 0
        L10:
            r4.withUncompressedResponseMessageSize(r0)
            return
    }

    public final void setWtResponseHeader(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withWTResponseHeader(r1)
            return
    }

    public final void setXpSamplingPercentageCachedResponse(java.lang.Double r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r3 = r3.getLoadUrlEvent()
            if (r4 == 0) goto L11
            double r0 = r4.doubleValue()
            r4 = 1
            double[] r4 = new double[r4]
            r2 = 0
            r4[r2] = r0
            goto L12
        L11:
            r4 = 0
        L12:
            r3.withXPSamplingPercentageCachedResponse(r4)
            return
    }

    public final void setXpSamplingPercentageUsers(java.lang.Double r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r3 = r3.getLoadUrlEvent()
            if (r4 == 0) goto L11
            double r0 = r4.doubleValue()
            r4 = 1
            double[] r4 = new double[r4]
            r2 = 0
            r4[r2] = r0
            goto L12
        L11:
            r4 = 0
        L12:
            r3.withXPSamplingPercentageUsers(r4)
            return
    }

    public final void setXpSessionDuration(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r3 = r3.getLoadUrlEvent()
            if (r4 == 0) goto L11
            long r0 = r4.longValue()
            r4 = 1
            long[] r4 = new long[r4]
            r2 = 0
            r4[r2] = r0
            goto L12
        L11:
            r4 = 0
        L12:
            r3.withXPSessionDuration(r4)
            return
    }

    public final void setXxdcResponseHeader(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withXXDCResponseHeader(r1)
            return
    }

    public final void withConfig(com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig r2) {
            r1 = this;
            java.lang.String r0 = "loadURLMetricsEventConfig"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r2 = r2.getConfig$AMSKit_fullRelease()
            r1.withConfig(r2)
            return
    }

    public final void withError(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r2 = r0.exceptionToError(r2)
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            r1.withError(r2)
            return
    }

    public final void withHeaderValues(p308oi.l<? super java.lang.String, java.lang.String> r3) {
            r2 = this;
            java.lang.String r0 = "getHeader"
            kotlin.jvm.internal.l.g(r3, r0)
            org.bytedeco.javacpp.BytePointer r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.AppleTimingApp()
            java.lang.String r0 = r0.getString()
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.setAppleTimingApp(r0)
            org.bytedeco.javacpp.BytePointer r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.ClientCorrelationKey()
            java.lang.String r0 = r0.getString()
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.setCorrelationKey(r0)
            org.bytedeco.javacpp.BytePointer r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.XAppleApplicationSite()
            java.lang.String r0 = r0.getString()
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.setDataCenterEnvironment(r0)
            org.bytedeco.javacpp.BytePointer r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.XCache()
            java.lang.String r0 = r0.getString()
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.setEdgeNodeCacheStatus(r0)
            org.bytedeco.javacpp.BytePointer r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.WT()
            java.lang.String r0 = r0.getString()
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.setWtResponseHeader(r0)
            org.bytedeco.javacpp.BytePointer r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.XXDC()
            java.lang.String r0 = r0.getString()
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = r3.invoke(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.setXxdcResponseHeader(r0)
            org.bytedeco.javacpp.BytePointer r0 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.HeaderDate()
            java.lang.String r0 = r0.getString()
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r3 = r3.invoke(r0)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L95
            r2.withResponseTimePoint(r3)
        L95:
            return
    }

    public final void withRequestMethod(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r0 = r0.getLoadUrlEvent()
            r0.withRequestMethod(r1)
            return
    }

    public final void withResponseTimePoint(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "timeString"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r1 = r1.getLoadUrlEvent()
            r1.withResponseTimePoint(r2)
            return
    }

    public final void withTransactionMetrics(com.apple.mediaservices.amskit.network.HTTPMetrics r3) {
            r2 = this;
            java.lang.String r0 = "transactionMetrics"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.mediaservices.amskit.network.HTTPMetrics$Internal r3 = r3.internal
            r0 = 0
            r1 = 2
            com.apple.mediaservices.amskit.bindings.ExpectedHTTPTransactionMetrics r3 = com.apple.mediaservices.amskit.bindings.MetricsProviderExtension.toNativeHttpMetricsExtern$default(r3, r0, r1, r0)
            com.apple.mediaservices.amskit.bindings.Expected r3 = r3.toExpected()
            java.lang.Object r3 = r3.getOrThrow()
            com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r3 = (com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics) r3
            com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent r2 = r2.getLoadUrlEvent()
            r2.withHTTPTransactionMetrics(r3)
            return
    }
}
