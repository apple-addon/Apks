.class public final Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;
.super Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0003\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0019\n\u0002\u0010 \n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008!\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0010\t\n\u0002\u0008\u000b\n\u0002\u0010\u0006\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0011\u0008\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005BG\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0014\u0008\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\u0004\u0008\u0004\u0010\u0011BC\u0008\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0014\u0008\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e\u00a2\u0006\u0004\u0008\u0004\u0010\u0014J)\u0010\u0016\u001a\u00020\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020\u000f2\u0008\u0010%\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0004\u0008&\u0010\u001dR(\u0010\'\u001a\u0004\u0018\u00010\n2\u0008\u0010\'\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008(\u0010)\"\u0004\u0008*\u0010\u001dR(\u0010-\u001a\u0004\u0018\u00010\n2\u0008\u0010\'\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008+\u0010)\"\u0004\u0008,\u0010\u001dR(\u00104\u001a\u0004\u0018\u00010.2\u0008\u0010/\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00080\u00101\"\u0004\u00082\u00103R(\u0010;\u001a\u0004\u0018\u0001052\u0008\u00106\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:R(\u0010>\u001a\u0004\u0018\u0001052\u0008\u00106\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008<\u00108\"\u0004\u0008=\u0010:R(\u0010B\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008@\u0010)\"\u0004\u0008A\u0010\u001dR(\u0010E\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008C\u0010)\"\u0004\u0008D\u0010\u001dR(\u0010H\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008F\u0010)\"\u0004\u0008G\u0010\u001dR(\u0010K\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008I\u00108\"\u0004\u0008J\u0010:R(\u0010N\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008L\u00108\"\u0004\u0008M\u0010:R0\u0010T\u001a\u0008\u0012\u0004\u0012\u00020\n0O2\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\n0O8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008P\u0010Q\"\u0004\u0008R\u0010SR(\u0010W\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008U\u0010)\"\u0004\u0008V\u0010\u001dR(\u0010Z\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008X\u00108\"\u0004\u0008Y\u0010:R(\u0010\\\u001a\u0004\u0018\u00010[2\u0008\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\\\u0010]\"\u0004\u0008^\u0010_R(\u0010`\u001a\u0004\u0018\u00010[2\u0008\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008`\u0010]\"\u0004\u0008a\u0010_R(\u0010d\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008b\u0010)\"\u0004\u0008c\u0010\u001dR(\u0010g\u001a\u0004\u0018\u00010.2\u0008\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008e\u00101\"\u0004\u0008f\u00103R(\u0010j\u001a\u0004\u0018\u00010[2\u0008\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008h\u0010]\"\u0004\u0008i\u0010_R(\u0010m\u001a\u0004\u0018\u00010.2\u0008\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008k\u00101\"\u0004\u0008l\u00103R(\u0010p\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008n\u00108\"\u0004\u0008o\u0010:R(\u0010s\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008q\u00108\"\u0004\u0008r\u0010:R(\u0010v\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008t\u0010)\"\u0004\u0008u\u0010\u001dR(\u0010y\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008w\u0010)\"\u0004\u0008x\u0010\u001dR(\u0010|\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008z\u00108\"\u0004\u0008{\u0010:R+\u0010\u0082\u0001\u001a\u0004\u0018\u00010}2\u0008\u0010%\u001a\u0004\u0018\u00010}8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0004\u0008~\u0010\u007f\"\u0006\u0008\u0080\u0001\u0010\u0081\u0001R+\u0010\u0085\u0001\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0083\u0001\u0010)\"\u0005\u0008\u0084\u0001\u0010\u001dR+\u0010\u0088\u0001\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0086\u0001\u00108\"\u0005\u0008\u0087\u0001\u0010:R+\u0010\u008b\u0001\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0089\u0001\u00108\"\u0005\u0008\u008a\u0001\u0010:R+\u0010\u008e\u0001\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008c\u0001\u00108\"\u0005\u0008\u008d\u0001\u0010:R+\u0010\u0091\u0001\u001a\u0004\u0018\u0001052\u0008\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u008f\u0001\u00108\"\u0005\u0008\u0090\u0001\u0010:R/\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0092\u00012\t\u0010?\u001a\u0005\u0018\u00010\u0092\u00018G@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u0093\u0001\u0010\u0094\u0001\"\u0006\u0008\u0095\u0001\u0010\u0096\u0001R+\u0010\u009a\u0001\u001a\u0004\u0018\u00010.2\u0008\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u0098\u0001\u00101\"\u0005\u0008\u0099\u0001\u00103R+\u0010\u009d\u0001\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u009b\u0001\u0010)\"\u0005\u0008\u009c\u0001\u0010\u001dR/\u0010\u00a3\u0001\u001a\u0005\u0018\u00010\u009e\u00012\t\u0010?\u001a\u0005\u0018\u00010\u009e\u00018G@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u009f\u0001\u0010\u00a0\u0001\"\u0006\u0008\u00a1\u0001\u0010\u00a2\u0001R/\u0010\u00a6\u0001\u001a\u0005\u0018\u00010\u009e\u00012\t\u0010?\u001a\u0005\u0018\u00010\u009e\u00018G@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a4\u0001\u0010\u00a0\u0001\"\u0006\u0008\u00a5\u0001\u0010\u00a2\u0001R/\u0010\u00a9\u0001\u001a\u0005\u0018\u00010\u0092\u00012\t\u0010?\u001a\u0005\u0018\u00010\u0092\u00018G@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00a7\u0001\u0010\u0094\u0001\"\u0006\u0008\u00a8\u0001\u0010\u0096\u0001R+\u0010\u00ac\u0001\u001a\u0004\u0018\u00010\n2\u0008\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0005\u0008\u00aa\u0001\u0010)\"\u0005\u0008\u00ab\u0001\u0010\u001dR\u0018\u0010\u00b0\u0001\u001a\u00030\u00ad\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00ae\u0001\u0010\u00af\u0001\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u00b1\u0001"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;",
        "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;",
        "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;",
        "ptr",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;)V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "",
        "topic",
        "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
        "httpMetrics",
        "Lkotlin/Function1;",
        "",
        "block",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V",
        "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;",
        "config",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V",
        "getHeader",
        "withHeaderValues",
        "(Loi/l;)V",
        "loadURLMetricsEventConfig",
        "withConfig",
        "(Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;)V",
        "timeString",
        "withResponseTimePoint",
        "(Ljava/lang/String;)V",
        "transactionMetrics",
        "withTransactionMetrics",
        "(Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V",
        "",
        "throwable",
        "withError",
        "(Ljava/lang/Throwable;)V",
        "method",
        "withRequestMethod",
        "appleTimingApp",
        "getAppleTimingApp",
        "()Ljava/lang/String;",
        "setAppleTimingApp",
        "getCellularDataBearerTechnology",
        "setCellularDataBearerTechnology",
        "cellularDataBearerTechnology",
        "Lai/z;",
        "size",
        "getCompressedResponseMessageSize-6VbMDqA",
        "()Lai/z;",
        "setCompressedResponseMessageSize-ADd3fzo",
        "(Lai/z;)V",
        "compressedResponseMessageSize",
        "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "time",
        "getConnectionEndTimePoint",
        "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;",
        "setConnectionEndTimePoint",
        "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V",
        "connectionEndTimePoint",
        "getConnectionStartTimePoint",
        "setConnectionStartTimePoint",
        "connectionStartTimePoint",
        "value",
        "getConnectionType",
        "setConnectionType",
        "connectionType",
        "getCorrelationKey",
        "setCorrelationKey",
        "correlationKey",
        "getDataCenterEnvironment",
        "setDataCenterEnvironment",
        "dataCenterEnvironment",
        "getDomainLookupEndTimePoint",
        "setDomainLookupEndTimePoint",
        "domainLookupEndTimePoint",
        "getDomainLookupStartTimePoint",
        "setDomainLookupStartTimePoint",
        "domainLookupStartTimePoint",
        "",
        "getDnsServers",
        "()Ljava/util/List;",
        "setDnsServers",
        "(Ljava/util/List;)V",
        "dnsServers",
        "getEdgeNodeCacheStatus",
        "setEdgeNodeCacheStatus",
        "edgeNodeCacheStatus",
        "getFetchStartTimePoint",
        "setFetchStartTimePoint",
        "fetchStartTimePoint",
        "",
        "isCachedResponse",
        "()Ljava/lang/Boolean;",
        "setCachedResponse",
        "(Ljava/lang/Boolean;)V",
        "isReusedConnection",
        "setReusedConnection",
        "getOriginatingBundleIdentifier",
        "setOriginatingBundleIdentifier",
        "originatingBundleIdentifier",
        "getRedirectCount-6VbMDqA",
        "setRedirectCount-ADd3fzo",
        "redirectCount",
        "getTcpFastOpenEnabled",
        "setTcpFastOpenEnabled",
        "tcpFastOpenEnabled",
        "getRequestMessageSize-6VbMDqA",
        "setRequestMessageSize-ADd3fzo",
        "requestMessageSize",
        "getRequestStartTimePoint",
        "setRequestStartTimePoint",
        "requestStartTimePoint",
        "getRequestEndTimePoint",
        "setRequestEndTimePoint",
        "requestEndTimePoint",
        "getRequestURL",
        "setRequestURL",
        "requestURL",
        "getResolvedIPAddress",
        "setResolvedIPAddress",
        "resolvedIPAddress",
        "getResponseTimePoint",
        "setResponseTimePoint",
        "responseTimePoint",
        "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;",
        "getRequestMethod",
        "()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;",
        "setRequestMethod",
        "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;)V",
        "requestMethod",
        "getNetworkProtocolName",
        "setNetworkProtocolName",
        "networkProtocolName",
        "getResponseEndTimePoint",
        "setResponseEndTimePoint",
        "responseEndTimePoint",
        "getResponseStartTimePoint",
        "setResponseStartTimePoint",
        "responseStartTimePoint",
        "getSecureConnectionEndTimePoint",
        "setSecureConnectionEndTimePoint",
        "secureConnectionEndTimePoint",
        "getSecureConnectionStartTimePoint",
        "setSecureConnectionStartTimePoint",
        "secureConnectionStartTimePoint",
        "",
        "getStatusCode",
        "()Ljava/lang/Long;",
        "setStatusCode",
        "(Ljava/lang/Long;)V",
        "statusCode",
        "getUncompressedResponseMessageSize-6VbMDqA",
        "setUncompressedResponseMessageSize-ADd3fzo",
        "uncompressedResponseMessageSize",
        "getWtResponseHeader",
        "setWtResponseHeader",
        "wtResponseHeader",
        "",
        "getXpSamplingPercentageCachedResponse",
        "()Ljava/lang/Double;",
        "setXpSamplingPercentageCachedResponse",
        "(Ljava/lang/Double;)V",
        "xpSamplingPercentageCachedResponse",
        "getXpSamplingPercentageUsers",
        "setXpSamplingPercentageUsers",
        "xpSamplingPercentageUsers",
        "getXpSessionDuration",
        "setXpSessionDuration",
        "xpSessionDuration",
        "getXxdcResponseHeader",
        "setXxdcResponseHeader",
        "xxdcResponseHeader",
        "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;",
        "getLoadUrlEvent",
        "()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;",
        "loadUrlEvent",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;",
            "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->Companion:Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;

    invoke-virtual {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;->make(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;-><init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;)V

    if-eqz p4, :cond_0

    .line 10
    invoke-virtual {p0, p4}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->withTransactionMetrics(Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V

    .line 11
    :cond_0
    invoke-interface {p5, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;ILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_0

    const/4 p4, 0x0

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x10

    if-eqz p4, :cond_1

    .line 7
    new-instance p5, LI/b1;

    const/4 p4, 0x6

    invoke-direct {p5, p4}, LI/b1;-><init>(I)V

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bundleInfo"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "block"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;->Companion:Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;

    invoke-virtual {v0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr$Companion;->make(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;-><init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;)V

    if-eqz p4, :cond_0

    .line 5
    invoke-virtual {p0, p4}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->withTransactionMetrics(Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V

    .line 6
    :cond_0
    invoke-interface {p5, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p7, p6, 0x4

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_1

    move-object p4, v0

    :cond_1
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_2

    .line 2
    new-instance p5, LI/a1;

    const/4 p6, 0x6

    invoke-direct {p5, p6}, LI/a1;-><init>(I)V

    .line 3
    :cond_2
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.EventUPtr<*>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;-><init>(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V

    return-void
.end method

.method private static final _init_$lambda$0(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final _init_$lambda$2(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->_init_$lambda$0(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->_init_$lambda$2(Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;->get$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent"

    .line 6
    .line 7
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public final getAppleTimingApp()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getCellularDataBearerTechnology()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getCompressedResponseMessageSize-6VbMDqA()Lai/z;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getConnectionEndTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getConnectionStartTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getConnectionType()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getCorrelationKey()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getDataCenterEnvironment()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getDnsServers()Ljava/util/List;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getDomainLookupEndTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getDomainLookupStartTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getEdgeNodeCacheStatus()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getFetchStartTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getNetworkProtocolName()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getOriginatingBundleIdentifier()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getRedirectCount-6VbMDqA()Lai/z;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getRequestEndTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getRequestMessageSize-6VbMDqA()Lai/z;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getRequestMethod()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getRequestStartTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getRequestURL()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getResolvedIPAddress()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getResponseEndTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getResponseStartTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getResponseTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getSecureConnectionEndTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getSecureConnectionStartTimePoint()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getStatusCode()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getTcpFastOpenEnabled()Ljava/lang/Boolean;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getUncompressedResponseMessageSize-6VbMDqA()Lai/z;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getWtResponseHeader()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getXpSamplingPercentageCachedResponse()Ljava/lang/Double;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getXpSamplingPercentageUsers()Ljava/lang/Double;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getXpSessionDuration()Ljava/lang/Long;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getXxdcResponseHeader()Ljava/lang/String;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final isCachedResponse()Ljava/lang/Boolean;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final isReusedConnection()Ljava/lang/Boolean;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final setAppleTimingApp(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withAppleTimingApp(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setCachedResponse(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    new-array v0, v0, [Z

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x0

    .line 11
    aput-boolean p1, v0, v1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withIsCachedResponse([Z)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setCellularDataBearerTechnology(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withCellularDataBearerTechnology(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setCompressedResponseMessageSize-ADd3fzo(Lai/z;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    new-array v0, v0, [J

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget-wide v2, p1, Lai/z;->a:J

    .line 12
    .line 13
    aput-wide v2, v0, v1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withCompressedResponseMessageSize([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final setConnectionEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withConnectionEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setConnectionStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withConnectionStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setConnectionType(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withConnectionType(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setCorrelationKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withCorrelationKey(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setDataCenterEnvironment(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withDataCenterEnvironment(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setDnsServers(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 7
    .line 8
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/StringVector;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/StringVector;->push_back(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/StringVector;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withDNSServers(Lcom/apple/mediaservices/amskit/bindings/StringVector;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final setDomainLookupEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withDomainLookupEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setDomainLookupStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withDomainLookupStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setEdgeNodeCacheStatus(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withEdgeNodeCacheStatus(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setFetchStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withFetchStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setNetworkProtocolName(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withNetworkProtocolName(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setOriginatingBundleIdentifier(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withOriginatingBundleIdentifier(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setRedirectCount-ADd3fzo(Lai/z;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    new-array v0, v0, [J

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget-wide v2, p1, Lai/z;->a:J

    .line 12
    .line 13
    aput-wide v2, v0, v1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withRedirectCount([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final setRequestEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withRequestEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setRequestMessageSize-ADd3fzo(Lai/z;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    new-array v0, v0, [J

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget-wide v2, p1, Lai/z;->a:J

    .line 12
    .line 13
    aput-wide v2, v0, v1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withRequestMessageSize([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final setRequestMethod(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withRequestMethod(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    sget-object v0, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    aget p1, v0, p1

    .line 19
    .line 20
    packed-switch p1, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    new-instance p0, Lai/n;

    .line 24
    .line 25
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :pswitch_0
    const/16 p1, 0x8

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :pswitch_1
    const/4 p1, 0x7

    .line 33
    goto :goto_0

    .line 34
    :pswitch_2
    const/4 p1, 0x6

    .line 35
    goto :goto_0

    .line 36
    :pswitch_3
    const/4 p1, 0x5

    .line 37
    goto :goto_0

    .line 38
    :pswitch_4
    const/4 p1, 0x4

    .line 39
    goto :goto_0

    .line 40
    :pswitch_5
    const/4 p1, 0x3

    .line 41
    goto :goto_0

    .line 42
    :pswitch_6
    const/4 p1, 0x2

    .line 43
    goto :goto_0

    .line 44
    :pswitch_7
    const/4 p1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :pswitch_8
    const/4 p1, 0x0

    .line 47
    :goto_0
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/HTTPConstants;->toString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withRequestMethod(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final setRequestStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withRequestStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setRequestURL(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withRequestURL(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setResolvedIPAddress(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withResolvedIPAddress(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setResponseEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withResponseEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setResponseStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withResponseStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setResponseTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withResponseTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setReusedConnection(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    new-array v0, v0, [Z

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x0

    .line 11
    aput-boolean p1, v0, v1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withIsReusedConnection([Z)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setSecureConnectionEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withSecureConnectionEndTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setSecureConnectionStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;->Companion:Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Companion;->toOptional$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withSecureConnectionStartTimePoint(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint$Optional;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final setStatusCode(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withStatusCode([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setTcpFastOpenEnabled(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    new-array v0, v0, [Z

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, 0x0

    .line 11
    aput-boolean p1, v0, v1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withTCPFastOpenEnabled([Z)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setUncompressedResponseMessageSize-ADd3fzo(Lai/z;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    new-array v0, v0, [J

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iget-wide v2, p1, Lai/z;->a:J

    .line 12
    .line 13
    aput-wide v2, v0, v1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withUncompressedResponseMessageSize([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final setWtResponseHeader(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withWTResponseHeader(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setXpSamplingPercentageCachedResponse(Ljava/lang/Double;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [D

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withXPSamplingPercentageCachedResponse([D)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setXpSamplingPercentageUsers(Ljava/lang/Double;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [D

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withXPSamplingPercentageUsers([D)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setXpSessionDuration(Ljava/lang/Long;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    const/4 p1, 0x1

    .line 12
    new-array p1, p1, [J

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    aput-wide v0, p1, v2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withXPSessionDuration([J)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final setXxdcResponseHeader(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withXXDCResponseHeader(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final withConfig(Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;)V
    .locals 1

    .line 1
    const-string v0, "loadURLMetricsEventConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;->getConfig$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withConfig(Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEventConfig;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final withError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "throwable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withError(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final withHeaderValues(Loi/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "getHeader"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->AppleTimingApp()Lorg/bytedeco/javacpp/BytePointer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "getString(...)"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setAppleTimingApp(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->ClientCorrelationKey()Lorg/bytedeco/javacpp/BytePointer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setCorrelationKey(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->XAppleApplicationSite()Lorg/bytedeco/javacpp/BytePointer;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setDataCenterEnvironment(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->XCache()Lorg/bytedeco/javacpp/BytePointer;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Ljava/lang/String;

    .line 84
    .line 85
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setEdgeNodeCacheStatus(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->WT()Lorg/bytedeco/javacpp/BytePointer;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    check-cast v0, Ljava/lang/String;

    .line 104
    .line 105
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setWtResponseHeader(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->XXDC()Lorg/bytedeco/javacpp/BytePointer;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    check-cast v0, Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->setXxdcResponseHeader(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->HeaderDate()Lorg/bytedeco/javacpp/BytePointer;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-interface {p1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    check-cast p1, Ljava/lang/String;

    .line 144
    .line 145
    if-eqz p1, :cond_0

    .line 146
    .line 147
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->withResponseTimePoint(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_0
    return-void
.end method

.method public final withRequestMethod(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withRequestMethod(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final withResponseTimePoint(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "timeString"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withResponseTimePoint(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final withTransactionMetrics(Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V
    .locals 2

    .line 1
    const-string v0, "transactionMetrics"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/network/HTTPMetrics;->internal:Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-static {p1, v0, v1, v0}, Lcom/apple/mediaservices/amskit/bindings/MetricsProviderExtension;->toNativeHttpMetricsExtern$default(Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;Ljava/lang/Class;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/ExpectedHTTPTransactionMetrics;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;

    .line 23
    .line 24
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;->getLoadUrlEvent()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;->withHTTPTransactionMetrics(Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
