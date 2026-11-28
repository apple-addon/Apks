package com.apple.mediaservices.amskit.metrics;

import ai.C8537n;
import ai.C8538o;
import ai.C8549z;
import ai.InterfaceC8527d;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.EventUPtr;
import com.apple.mediaservices.amskit.bindings.HTTPConstants;
import com.apple.mediaservices.amskit.bindings.IMetricsProvider;
import com.apple.mediaservices.amskit.bindings.MetricsProviderExtension;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.network.HTTPMetrics;
import com.apple.mediaservices.amskit.network.IAndroidNetworkProvider;
import com.apple.mediaservices.amskit.network.LoadURLMetricsEventConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p170I.C2094a1;
import p170I.C2097b1;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005BG\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0004\u0010\u0011BC\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0004\u0010\u0014J)\u0010\u0016\u001a\u00020\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000eH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000f2\b\u0010%\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b&\u0010\u001dR(\u0010'\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u001dR(\u0010-\u001a\u0004\u0018\u00010\n2\b\u0010'\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010)\"\u0004\b,\u0010\u001dR(\u00104\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010;\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010>\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R(\u0010B\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010)\"\u0004\bA\u0010\u001dR(\u0010E\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010)\"\u0004\bD\u0010\u001dR(\u0010H\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bF\u0010)\"\u0004\bG\u0010\u001dR(\u0010K\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u00108\"\u0004\bJ\u0010:R(\u0010N\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u00108\"\u0004\bM\u0010:R0\u0010T\u001a\b\u0012\u0004\u0012\u00020\n0O2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0O8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010W\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010)\"\u0004\bV\u0010\u001dR(\u0010Z\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u00108\"\u0004\bY\u0010:R(\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R(\u0010`\u001a\u0004\u0018\u00010[2\b\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b`\u0010]\"\u0004\ba\u0010_R(\u0010d\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010)\"\u0004\bc\u0010\u001dR(\u0010g\u001a\u0004\u0018\u00010.2\b\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u00101\"\u0004\bf\u00103R(\u0010j\u001a\u0004\u0018\u00010[2\b\u0010?\u001a\u0004\u0018\u00010[8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010]\"\u0004\bi\u0010_R(\u0010m\u001a\u0004\u0018\u00010.2\b\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u00101\"\u0004\bl\u00103R(\u0010p\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u00108\"\u0004\bo\u0010:R(\u0010s\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u00108\"\u0004\br\u0010:R(\u0010v\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010)\"\u0004\bu\u0010\u001dR(\u0010y\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010)\"\u0004\bx\u0010\u001dR(\u0010|\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u00108\"\u0004\b{\u0010:R+\u0010\u0082\u0001\u001a\u0004\u0018\u00010}2\b\u0010%\u001a\u0004\u0018\u00010}8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R+\u0010\u0085\u0001\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0083\u0001\u0010)\"\u0005\b\u0084\u0001\u0010\u001dR+\u0010\u0088\u0001\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0086\u0001\u00108\"\u0005\b\u0087\u0001\u0010:R+\u0010\u008b\u0001\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0089\u0001\u00108\"\u0005\b\u008a\u0001\u0010:R+\u0010\u008e\u0001\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008c\u0001\u00108\"\u0005\b\u008d\u0001\u0010:R+\u0010\u0091\u0001\u001a\u0004\u0018\u0001052\b\u0010?\u001a\u0004\u0018\u0001058G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008f\u0001\u00108\"\u0005\b\u0090\u0001\u0010:R/\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0092\u00012\t\u0010?\u001a\u0005\u0018\u00010\u0092\u00018G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R+\u0010\u009a\u0001\u001a\u0004\u0018\u00010.2\b\u0010?\u001a\u0004\u0018\u00010.8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0098\u0001\u00101\"\u0005\b\u0099\u0001\u00103R+\u0010\u009d\u0001\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009b\u0001\u0010)\"\u0005\b\u009c\u0001\u0010\u001dR/\u0010£\u0001\u001a\u0005\u0018\u00010\u009e\u00012\t\u0010?\u001a\u0005\u0018\u00010\u009e\u00018G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R/\u0010¦\u0001\u001a\u0005\u0018\u00010\u009e\u00012\t\u0010?\u001a\u0005\u0018\u00010\u009e\u00018G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b¤\u0001\u0010 \u0001\"\u0006\b¥\u0001\u0010¢\u0001R/\u0010©\u0001\u001a\u0005\u0018\u00010\u0092\u00012\t\u0010?\u001a\u0005\u0018\u00010\u0092\u00018G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b§\u0001\u0010\u0094\u0001\"\u0006\b¨\u0001\u0010\u0096\u0001R+\u0010¬\u0001\u001a\u0004\u0018\u00010\n2\b\u0010?\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bª\u0001\u0010)\"\u0005\b«\u0001\u0010\u001dR\u0018\u0010°\u0001\u001a\u00030\u00ad\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006±\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/LoadURLMetricsEvent;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;", "ptr", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$LoadUrlMetricsEventUPtr;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "", Event.TOPIC, "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "httpMetrics", "Lkotlin/Function1;", "", "block", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V", "Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;", "config", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;Lcom/apple/mediaservices/amskit/network/HTTPMetrics;Loi/l;)V", "getHeader", "withHeaderValues", "(Loi/l;)V", "loadURLMetricsEventConfig", "withConfig", "(Lcom/apple/mediaservices/amskit/network/LoadURLMetricsEventConfig;)V", "timeString", "withResponseTimePoint", "(Ljava/lang/String;)V", "transactionMetrics", "withTransactionMetrics", "(Lcom/apple/mediaservices/amskit/network/HTTPMetrics;)V", "", "throwable", "withError", "(Ljava/lang/Throwable;)V", "method", "withRequestMethod", "appleTimingApp", "getAppleTimingApp", "()Ljava/lang/String;", "setAppleTimingApp", "getCellularDataBearerTechnology", "setCellularDataBearerTechnology", "cellularDataBearerTechnology", "Lai/z;", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "getCompressedResponseMessageSize-6VbMDqA", "()Lai/z;", "setCompressedResponseMessageSize-ADd3fzo", "(Lai/z;)V", "compressedResponseMessageSize", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "time", "getConnectionEndTimePoint", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "setConnectionEndTimePoint", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "connectionEndTimePoint", "getConnectionStartTimePoint", "setConnectionStartTimePoint", "connectionStartTimePoint", "value", "getConnectionType", "setConnectionType", "connectionType", "getCorrelationKey", "setCorrelationKey", "correlationKey", "getDataCenterEnvironment", "setDataCenterEnvironment", "dataCenterEnvironment", "getDomainLookupEndTimePoint", "setDomainLookupEndTimePoint", "domainLookupEndTimePoint", "getDomainLookupStartTimePoint", "setDomainLookupStartTimePoint", "domainLookupStartTimePoint", "", "getDnsServers", "()Ljava/util/List;", "setDnsServers", "(Ljava/util/List;)V", "dnsServers", "getEdgeNodeCacheStatus", "setEdgeNodeCacheStatus", "edgeNodeCacheStatus", "getFetchStartTimePoint", "setFetchStartTimePoint", "fetchStartTimePoint", "", "isCachedResponse", "()Ljava/lang/Boolean;", "setCachedResponse", "(Ljava/lang/Boolean;)V", "isReusedConnection", "setReusedConnection", "getOriginatingBundleIdentifier", "setOriginatingBundleIdentifier", "originatingBundleIdentifier", "getRedirectCount-6VbMDqA", "setRedirectCount-ADd3fzo", "redirectCount", "getTcpFastOpenEnabled", "setTcpFastOpenEnabled", "tcpFastOpenEnabled", "getRequestMessageSize-6VbMDqA", "setRequestMessageSize-ADd3fzo", "requestMessageSize", "getRequestStartTimePoint", "setRequestStartTimePoint", "requestStartTimePoint", "getRequestEndTimePoint", "setRequestEndTimePoint", "requestEndTimePoint", "getRequestURL", "setRequestURL", "requestURL", "getResolvedIPAddress", "setResolvedIPAddress", "resolvedIPAddress", "getResponseTimePoint", "setResponseTimePoint", "responseTimePoint", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "getRequestMethod", "()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;", "setRequestMethod", "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider$HTTPMethod;)V", "requestMethod", "getNetworkProtocolName", "setNetworkProtocolName", "networkProtocolName", "getResponseEndTimePoint", "setResponseEndTimePoint", "responseEndTimePoint", "getResponseStartTimePoint", "setResponseStartTimePoint", "responseStartTimePoint", "getSecureConnectionEndTimePoint", "setSecureConnectionEndTimePoint", "secureConnectionEndTimePoint", "getSecureConnectionStartTimePoint", "setSecureConnectionStartTimePoint", "secureConnectionStartTimePoint", "", "getStatusCode", "()Ljava/lang/Long;", "setStatusCode", "(Ljava/lang/Long;)V", AMSException.ErrorStatusCode, "getUncompressedResponseMessageSize-6VbMDqA", "setUncompressedResponseMessageSize-ADd3fzo", "uncompressedResponseMessageSize", "getWtResponseHeader", "setWtResponseHeader", "wtResponseHeader", "", "getXpSamplingPercentageCachedResponse", "()Ljava/lang/Double;", "setXpSamplingPercentageCachedResponse", "(Ljava/lang/Double;)V", "xpSamplingPercentageCachedResponse", "getXpSamplingPercentageUsers", "setXpSamplingPercentageUsers", "xpSamplingPercentageUsers", "getXpSessionDuration", "setXpSessionDuration", "xpSessionDuration", "getXxdcResponseHeader", "setXxdcResponseHeader", "xxdcResponseHeader", "Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;", "getLoadUrlEvent", "()Lcom/apple/mediaservices/amskit/bindings/LoadURLMetricsEvent;", "loadUrlEvent", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LoadURLMetricsEvent extends MetricsProvider.Event {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IAndroidNetworkProvider.HTTPMethod.values().length];
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Connect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Delete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Get.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Head.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Options.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Patch.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Post.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Put.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[IAndroidNetworkProvider.HTTPMethod.Trace.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LoadURLMetricsEvent(EventUPtr.LoadUrlMetricsEventUPtr loadUrlMetricsEventUPtr) {
        super(loadUrlMetricsEventUPtr);
        C19981l.m26523e(loadUrlMetricsEventUPtr, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.EventUPtr<*>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(LoadURLMetricsEvent loadURLMetricsEvent) {
        C19981l.m26525g(loadURLMetricsEvent, "<this>");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(LoadURLMetricsEvent loadURLMetricsEvent) {
        C19981l.m26525g(loadURLMetricsEvent, "<this>");
        return Unit.f64582a;
    }

    private final com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent getLoadUrlEvent() {
        IMetricsProvider.Event event = get$AMSKit_fullRelease();
        C19981l.m26523e(event, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent");
        return (com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent) event;
    }

    @InterfaceC8527d
    public final String getAppleTimingApp() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getCellularDataBearerTechnology() {
        throw new C8538o();
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: getCompressedResponseMessageSize-6VbMDqA, reason: not valid java name */
    public final C8549z m32568getCompressedResponseMessageSize6VbMDqA() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getConnectionEndTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getConnectionStartTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getConnectionType() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getCorrelationKey() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getDataCenterEnvironment() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final List<String> getDnsServers() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getDomainLookupEndTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getDomainLookupStartTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEdgeNodeCacheStatus() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getFetchStartTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getNetworkProtocolName() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getOriginatingBundleIdentifier() {
        throw new C8538o();
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: getRedirectCount-6VbMDqA, reason: not valid java name */
    public final C8549z m32569getRedirectCount6VbMDqA() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getRequestEndTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: getRequestMessageSize-6VbMDqA, reason: not valid java name */
    public final C8549z m32570getRequestMessageSize6VbMDqA() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final IAndroidNetworkProvider.HTTPMethod getRequestMethod() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getRequestStartTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getRequestURL() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getResolvedIPAddress() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getResponseEndTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getResponseStartTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getResponseTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getSecureConnectionEndTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getSecureConnectionStartTimePoint() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getStatusCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Boolean getTcpFastOpenEnabled() {
        throw new C8538o();
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: getUncompressedResponseMessageSize-6VbMDqA, reason: not valid java name */
    public final C8549z m32571getUncompressedResponseMessageSize6VbMDqA() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getWtResponseHeader() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Double getXpSamplingPercentageCachedResponse() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Double getXpSamplingPercentageUsers() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getXpSessionDuration() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getXxdcResponseHeader() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Boolean isCachedResponse() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Boolean isReusedConnection() {
        throw new C8538o();
    }

    public final void setAppleTimingApp(String str) {
        getLoadUrlEvent().withAppleTimingApp(str);
    }

    public final void setCachedResponse(Boolean bool) {
        getLoadUrlEvent().withIsCachedResponse(bool != null ? new boolean[]{bool.booleanValue()} : null);
    }

    public final void setCellularDataBearerTechnology(String str) {
        getLoadUrlEvent().withCellularDataBearerTechnology(str);
    }

    /* JADX INFO: renamed from: setCompressedResponseMessageSize-ADd3fzo, reason: not valid java name */
    public final void m32572setCompressedResponseMessageSizeADd3fzo(C8549z c8549z) {
        getLoadUrlEvent().withCompressedResponseMessageSize(c8549z != null ? new long[]{c8549z.f29544a} : null);
    }

    public final void setConnectionEndTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withConnectionEndTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setConnectionStartTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withConnectionStartTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setConnectionType(String str) {
        getLoadUrlEvent().withConnectionType(str);
    }

    public final void setCorrelationKey(String str) {
        getLoadUrlEvent().withCorrelationKey(str);
    }

    public final void setDataCenterEnvironment(String str) {
        getLoadUrlEvent().withDataCenterEnvironment(str);
    }

    public final void setDnsServers(List<String> value) {
        C19981l.m26525g(value, "value");
        StringVector stringVector = new StringVector();
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            stringVector.push_back((String) it.next());
        }
        getLoadUrlEvent().withDNSServers(stringVector);
    }

    public final void setDomainLookupEndTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withDomainLookupEndTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setDomainLookupStartTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withDomainLookupStartTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setEdgeNodeCacheStatus(String str) {
        getLoadUrlEvent().withEdgeNodeCacheStatus(str);
    }

    public final void setFetchStartTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withFetchStartTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setNetworkProtocolName(String str) {
        getLoadUrlEvent().withNetworkProtocolName(str);
    }

    public final void setOriginatingBundleIdentifier(String str) {
        getLoadUrlEvent().withOriginatingBundleIdentifier(str);
    }

    /* JADX INFO: renamed from: setRedirectCount-ADd3fzo, reason: not valid java name */
    public final void m32573setRedirectCountADd3fzo(C8549z c8549z) {
        getLoadUrlEvent().withRedirectCount(c8549z != null ? new long[]{c8549z.f29544a} : null);
    }

    public final void setRequestEndTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withRequestEndTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    /* JADX INFO: renamed from: setRequestMessageSize-ADd3fzo, reason: not valid java name */
    public final void m32574setRequestMessageSizeADd3fzo(C8549z c8549z) {
        getLoadUrlEvent().withRequestMessageSize(c8549z != null ? new long[]{c8549z.f29544a} : null);
    }

    public final void setRequestMethod(IAndroidNetworkProvider.HTTPMethod hTTPMethod) {
        int i10;
        if (hTTPMethod == null) {
            getLoadUrlEvent().withRequestMethod(null);
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[hTTPMethod.ordinal()]) {
            case 1:
                i10 = 0;
                break;
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 4;
                break;
            case 6:
                i10 = 5;
                break;
            case 7:
                i10 = 6;
                break;
            case 8:
                i10 = 7;
                break;
            case 9:
                i10 = 8;
                break;
            default:
                throw new C8537n();
        }
        getLoadUrlEvent().withRequestMethod(HTTPConstants.toString(i10));
    }

    public final void setRequestStartTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withRequestStartTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setRequestURL(String str) {
        getLoadUrlEvent().withRequestURL(str);
    }

    public final void setResolvedIPAddress(String str) {
        getLoadUrlEvent().withResolvedIPAddress(str);
    }

    public final void setResponseEndTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withResponseEndTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setResponseStartTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withResponseStartTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setResponseTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withResponseTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setReusedConnection(Boolean bool) {
        getLoadUrlEvent().withIsReusedConnection(bool != null ? new boolean[]{bool.booleanValue()} : null);
    }

    public final void setSecureConnectionEndTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withSecureConnectionEndTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setSecureConnectionStartTimePoint(Chrono.TimePoint timePoint) {
        getLoadUrlEvent().withSecureConnectionStartTimePoint(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setStatusCode(Long l) {
        getLoadUrlEvent().withStatusCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setTcpFastOpenEnabled(Boolean bool) {
        getLoadUrlEvent().withTCPFastOpenEnabled(bool != null ? new boolean[]{bool.booleanValue()} : null);
    }

    /* JADX INFO: renamed from: setUncompressedResponseMessageSize-ADd3fzo, reason: not valid java name */
    public final void m32575setUncompressedResponseMessageSizeADd3fzo(C8549z c8549z) {
        getLoadUrlEvent().withUncompressedResponseMessageSize(c8549z != null ? new long[]{c8549z.f29544a} : null);
    }

    public final void setWtResponseHeader(String str) {
        getLoadUrlEvent().withWTResponseHeader(str);
    }

    public final void setXpSamplingPercentageCachedResponse(Double d10) {
        getLoadUrlEvent().withXPSamplingPercentageCachedResponse(d10 != null ? new double[]{d10.doubleValue()} : null);
    }

    public final void setXpSamplingPercentageUsers(Double d10) {
        getLoadUrlEvent().withXPSamplingPercentageUsers(d10 != null ? new double[]{d10.doubleValue()} : null);
    }

    public final void setXpSessionDuration(Long l) {
        getLoadUrlEvent().withXPSessionDuration(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setXxdcResponseHeader(String str) {
        getLoadUrlEvent().withXXDCResponseHeader(str);
    }

    public final void withConfig(LoadURLMetricsEventConfig loadURLMetricsEventConfig) {
        C19981l.m26525g(loadURLMetricsEventConfig, "loadURLMetricsEventConfig");
        getLoadUrlEvent().withConfig(loadURLMetricsEventConfig.getConfig());
    }

    public final void withError(Throwable throwable) {
        C19981l.m26525g(throwable, "throwable");
        getLoadUrlEvent().withError(Error.INSTANCE.exceptionToError(throwable));
    }

    public final void withHeaderValues(InterfaceC21233l<? super String, String> getHeader) {
        C19981l.m26525g(getHeader, "getHeader");
        String string = AppleMediaServicesCore.AppleTimingApp().getString();
        C19981l.m26524f(string, "getString(...)");
        setAppleTimingApp(getHeader.invoke(string));
        String string2 = AppleMediaServicesCore.ClientCorrelationKey().getString();
        C19981l.m26524f(string2, "getString(...)");
        setCorrelationKey(getHeader.invoke(string2));
        String string3 = AppleMediaServicesCore.XAppleApplicationSite().getString();
        C19981l.m26524f(string3, "getString(...)");
        setDataCenterEnvironment(getHeader.invoke(string3));
        String string4 = AppleMediaServicesCore.XCache().getString();
        C19981l.m26524f(string4, "getString(...)");
        setEdgeNodeCacheStatus(getHeader.invoke(string4));
        String string5 = AppleMediaServicesCore.m19694WT().getString();
        C19981l.m26524f(string5, "getString(...)");
        setWtResponseHeader(getHeader.invoke(string5));
        String string6 = AppleMediaServicesCore.XXDC().getString();
        C19981l.m26524f(string6, "getString(...)");
        setXxdcResponseHeader(getHeader.invoke(string6));
        String string7 = AppleMediaServicesCore.HeaderDate().getString();
        C19981l.m26524f(string7, "getString(...)");
        String strInvoke = getHeader.invoke(string7);
        if (strInvoke != null) {
            withResponseTimePoint(strInvoke);
        }
    }

    public final void withRequestMethod(String method) {
        getLoadUrlEvent().withRequestMethod(method);
    }

    public final void withResponseTimePoint(String timeString) {
        C19981l.m26525g(timeString, "timeString");
        getLoadUrlEvent().withResponseTimePoint(timeString);
    }

    public final void withTransactionMetrics(HTTPMetrics transactionMetrics) {
        C19981l.m26525g(transactionMetrics, "transactionMetrics");
        getLoadUrlEvent().withHTTPTransactionMetrics(MetricsProviderExtension.toNativeHttpMetricsExtern$default(transactionMetrics.internal, null, 2, null).toExpected().getOrThrow());
    }

    public /* synthetic */ LoadURLMetricsEvent(AMSKit aMSKit, AndroidBundleInfo androidBundleInfo, String str, HTTPMetrics hTTPMetrics, InterfaceC21233l interfaceC21233l, int i10, C19976g c19976g) {
        this(aMSKit, androidBundleInfo, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : hTTPMetrics, (InterfaceC21233l<? super LoadURLMetricsEvent, Unit>) ((i10 & 16) != 0 ? new C2094a1(6) : interfaceC21233l));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadURLMetricsEvent(AMSKit amsKit, AndroidBundleInfo bundleInfo, String str, HTTPMetrics hTTPMetrics, InterfaceC21233l<? super LoadURLMetricsEvent, Unit> block) {
        this(EventUPtr.LoadUrlMetricsEventUPtr.INSTANCE.make(amsKit, bundleInfo, str));
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(block, "block");
        if (hTTPMetrics != null) {
            withTransactionMetrics(hTTPMetrics);
        }
        block.invoke(this);
    }

    public /* synthetic */ LoadURLMetricsEvent(AMSKit aMSKit, AndroidBundleInfo androidBundleInfo, LoadURLMetricsEventConfig loadURLMetricsEventConfig, HTTPMetrics hTTPMetrics, InterfaceC21233l interfaceC21233l, int i10, C19976g c19976g) {
        this(aMSKit, androidBundleInfo, loadURLMetricsEventConfig, (i10 & 8) != 0 ? null : hTTPMetrics, (InterfaceC21233l<? super LoadURLMetricsEvent, Unit>) ((i10 & 16) != 0 ? new C2097b1(6) : interfaceC21233l));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadURLMetricsEvent(AMSKit amsKit, AndroidBundleInfo bundleInfo, LoadURLMetricsEventConfig config, HTTPMetrics hTTPMetrics, InterfaceC21233l<? super LoadURLMetricsEvent, Unit> block) {
        this(EventUPtr.LoadUrlMetricsEventUPtr.INSTANCE.make(amsKit, bundleInfo, config));
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(config, "config");
        C19981l.m26525g(block, "block");
        if (hTTPMetrics != null) {
            withTransactionMetrics(hTTPMetrics);
        }
        block.invoke(this);
    }
}
