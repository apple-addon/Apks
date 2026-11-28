package com.apple.mediaservices.amskit.network;

import Fj.t;
import Gj.C1149a;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0011\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0016\u0018\u0000 X2\u00020\u0001:\u0002YXB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R(\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R(\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R(\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R(\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u0012R(\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R(\u0010\"\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\u0012R4\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010+\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u0010\"\u0004\b*\u0010\u0012R(\u0010.\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0010\"\u0004\b-\u0010\u0012R(\u00101\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u0012R(\u00107\u001a\u0004\u0018\u0001022\b\u0010\b\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R(\u0010:\u001a\u0004\u0018\u0001022\b\u0010\b\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00104\"\u0004\b9\u00106R(\u0010=\u001a\u0004\u0018\u0001022\b\u0010\b\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u00104\"\u0004\b<\u00106R(\u0010@\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R(\u0010C\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000e8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010\u0010\"\u0004\bB\u0010\u0012R(\u0010I\u001a\u0004\u0018\u00010D2\b\u0010\b\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010L\u001a\u0004\u0018\u00010D2\b\u0010\b\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010HR(\u0010O\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010\n\"\u0004\bN\u0010\fR(\u0010R\u001a\u0004\u0018\u0001022\b\u0010\b\u001a\u0004\u0018\u0001028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u00104\"\u0004\bQ\u00106R(\u0010S\u001a\u0004\u0018\u00010D2\b\u0010\b\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010F\"\u0004\bT\u0010HR(\u0010W\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010\n\"\u0004\bV\u0010\f¨\u0006Z"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;", "internal", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;", "", "value", "getCellularDataBearerTechnology", "()Ljava/lang/String;", "setCellularDataBearerTechnology", "(Ljava/lang/String;)V", "cellularDataBearerTechnology", "LHj/a;", "getConnectionStartTime-FghU774", "()LHj/a;", "setConnectionStartTime-BwNAW2A", "(LHj/a;)V", "connectionStartTime", "getConnectionEndTime-FghU774", "setConnectionEndTime-BwNAW2A", "connectionEndTime", "getSecureConnectionStartTime-FghU774", "setSecureConnectionStartTime-BwNAW2A", "secureConnectionStartTime", "getSecureConnectionEndTime-FghU774", "setSecureConnectionEndTime-BwNAW2A", "secureConnectionEndTime", "getDomainLookupStartTime-FghU774", "setDomainLookupStartTime-BwNAW2A", "domainLookupStartTime", "getDomainLookupEndTime-FghU774", "setDomainLookupEndTime-BwNAW2A", "domainLookupEndTime", "", "getFormattedDNSAddresses", "()[Ljava/lang/String;", "setFormattedDNSAddresses", "([Ljava/lang/String;)V", "formattedDNSAddresses", "getFetchStartTime-FghU774", "setFetchStartTime-BwNAW2A", "fetchStartTime", "getRequestStartTime-FghU774", "setRequestStartTime-BwNAW2A", "requestStartTime", "getRequestEndTime-FghU774", "setRequestEndTime-BwNAW2A", "requestEndTime", "Lai/z;", "getRequestMessageSize-6VbMDqA", "()Lai/z;", "setRequestMessageSize-ADd3fzo", "(Lai/z;)V", "requestMessageSize", "getCompressedResponseMessageSize-6VbMDqA", "setCompressedResponseMessageSize-ADd3fzo", "compressedResponseMessageSize", "getUncompressedResponseMessageSize-6VbMDqA", "setUncompressedResponseMessageSize-ADd3fzo", "uncompressedResponseMessageSize", "getResponseStartTime-FghU774", "setResponseStartTime-BwNAW2A", "responseStartTime", "getResponseEndTime-FghU774", "setResponseEndTime-BwNAW2A", "responseEndTime", "", "getResponseLoadedFromCache", "()Ljava/lang/Boolean;", "setResponseLoadedFromCache", "(Ljava/lang/Boolean;)V", "responseLoadedFromCache", "getConnectionReused", "setConnectionReused", "connectionReused", "getResolvedIPAddress", "setResolvedIPAddress", "resolvedIPAddress", "getRedirectCount-6VbMDqA", "setRedirectCount-ADd3fzo", "redirectCount", "isTCPFastOpenEnabled", "setTCPFastOpenEnabled", "getNetworkProtocolName", "setNetworkProtocolName", "networkProtocolName", "Companion", "Internal", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HTTPMetrics {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public final Internal internal = new Internal();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Companion;", "", "<init>", "()V", "fromNative", "Lcom/apple/mediaservices/amskit/network/HTTPMetrics;", "native", "Lcom/apple/mediaservices/amskit/bindings/HTTPTransactionMetrics;", "fromNative$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final HTTPMetrics fromNative$AMSKit_fullRelease(HTTPTransactionMetrics hTTPTransactionMetrics) {
            l.g(hTTPTransactionMetrics, "native");
            HTTPMetrics hTTPMetrics = new HTTPMetrics();
            hTTPMetrics.internal.cellularDataBearerTechnology = hTTPTransactionMetrics.cellularDataBearerTechnology();
            Internal internal = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalConnectionStartTime = hTTPTransactionMetrics.connectionStartTime();
            l.f(optionalConnectionStartTime, "connectionStartTime(...)");
            internal.connectionStartTime = HTTPMetricsKt.toMsOrNull(optionalConnectionStartTime);
            Internal internal2 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalConnectionEndTime = hTTPTransactionMetrics.connectionEndTime();
            l.f(optionalConnectionEndTime, "connectionEndTime(...)");
            internal2.connectionEndTime = HTTPMetricsKt.toMsOrNull(optionalConnectionEndTime);
            Internal internal3 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalSecureConnectionStartTime = hTTPTransactionMetrics.secureConnectionStartTime();
            l.f(optionalSecureConnectionStartTime, "secureConnectionStartTime(...)");
            internal3.secureConnectionStartTime = HTTPMetricsKt.toMsOrNull(optionalSecureConnectionStartTime);
            Internal internal4 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalSecureConnectionEndTime = hTTPTransactionMetrics.secureConnectionEndTime();
            l.f(optionalSecureConnectionEndTime, "secureConnectionEndTime(...)");
            internal4.secureConnectionEndTime = HTTPMetricsKt.toMsOrNull(optionalSecureConnectionEndTime);
            Internal internal5 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalDomainLookupStartTime = hTTPTransactionMetrics.domainLookupStartTime();
            l.f(optionalDomainLookupStartTime, "domainLookupStartTime(...)");
            internal5.domainLookupStartTime = HTTPMetricsKt.toMsOrNull(optionalDomainLookupStartTime);
            Internal internal6 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalDomainLookupEndTime = hTTPTransactionMetrics.domainLookupEndTime();
            l.f(optionalDomainLookupEndTime, "domainLookupEndTime(...)");
            internal6.domainLookupEndTime = HTTPMetricsKt.toMsOrNull(optionalDomainLookupEndTime);
            Internal internal7 = hTTPMetrics.internal;
            StringVector stringVector = hTTPTransactionMetrics.formattedDNSAddresses();
            l.f(stringVector, "formattedDNSAddresses(...)");
            internal7.formattedDNSAddresses = (String[]) t.M(StringVectorUtilsKt.asSequence(stringVector)).toArray(new String[0]);
            Internal internal8 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalFetchStartTime = hTTPTransactionMetrics.fetchStartTime();
            l.f(optionalFetchStartTime, "fetchStartTime(...)");
            internal8.fetchStartTime = HTTPMetricsKt.toMsOrNull(optionalFetchStartTime);
            Internal internal9 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalRequestStartTime = hTTPTransactionMetrics.requestStartTime();
            l.f(optionalRequestStartTime, "requestStartTime(...)");
            internal9.requestStartTime = HTTPMetricsKt.toMsOrNull(optionalRequestStartTime);
            Internal internal10 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalRequestEndTime = hTTPTransactionMetrics.requestEndTime();
            l.f(optionalRequestEndTime, "requestEndTime(...)");
            internal10.requestEndTime = HTTPMetricsKt.toMsOrNull(optionalRequestEndTime);
            hTTPMetrics.internal.requestMessageSize = HTTPMetricsKt.valueOrNull(hTTPTransactionMetrics.requestMessageSize());
            hTTPMetrics.internal.compressedResponseMessageSize = HTTPMetricsKt.valueOrNull(hTTPTransactionMetrics.compressedResponseMessageSize());
            hTTPMetrics.internal.uncompressedResponseMessageSize = HTTPMetricsKt.valueOrNull(hTTPTransactionMetrics.uncompressedResponseMessageSize());
            Internal internal11 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalResponseStartTime = hTTPTransactionMetrics.responseStartTime();
            l.f(optionalResponseStartTime, "responseStartTime(...)");
            internal11.responseStartTime = HTTPMetricsKt.toMsOrNull(optionalResponseStartTime);
            Internal internal12 = hTTPMetrics.internal;
            Chrono.TimePoint.Optional optionalResponseEndTime = hTTPTransactionMetrics.responseEndTime();
            l.f(optionalResponseEndTime, "responseEndTime(...)");
            internal12.responseEndTime = HTTPMetricsKt.toMsOrNull(optionalResponseEndTime);
            hTTPMetrics.internal.responseLoadedFromCache = HTTPMetricsKt.valueOrNull(hTTPTransactionMetrics.responseLoadedFromCache());
            hTTPMetrics.internal.connectionReused = HTTPMetricsKt.valueOrNull(hTTPTransactionMetrics.connectionReused());
            hTTPMetrics.internal.resolvedIPAddress = hTTPTransactionMetrics.resolvedIPAddress();
            hTTPMetrics.internal.redirectCount = HTTPMetricsKt.valueOrNull(hTTPTransactionMetrics.redirectCount());
            hTTPMetrics.internal.isTCPFastOpenEnabled = HTTPMetricsKt.valueOrNull(hTTPTransactionMetrics.isTCPFastOpenEnabled());
            hTTPMetrics.internal.networkProtocolName = hTTPTransactionMetrics.networkProtocolName();
            return hTTPMetrics;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/apple/mediaservices/amskit/network/HTTPMetrics$Internal;", "", "<init>", "()V", "cellularDataBearerTechnology", "", "connectionStartTime", "", "Ljava/lang/Long;", "connectionEndTime", "secureConnectionStartTime", "secureConnectionEndTime", "domainLookupStartTime", "domainLookupEndTime", "formattedDNSAddresses", "", "[Ljava/lang/String;", "fetchStartTime", "requestStartTime", "requestEndTime", "requestMessageSize", "compressedResponseMessageSize", "uncompressedResponseMessageSize", "responseStartTime", "responseEndTime", "responseLoadedFromCache", "", "Ljava/lang/Boolean;", "connectionReused", "resolvedIPAddress", "redirectCount", "isTCPFastOpenEnabled", "networkProtocolName", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Internal {
        public String cellularDataBearerTechnology;
        public Long compressedResponseMessageSize;
        public Long connectionEndTime;
        public Boolean connectionReused;
        public Long connectionStartTime;
        public Long domainLookupEndTime;
        public Long domainLookupStartTime;
        public Long fetchStartTime;
        public String[] formattedDNSAddresses;
        public Boolean isTCPFastOpenEnabled;
        public String networkProtocolName;
        public Long redirectCount;
        public Long requestEndTime;
        public Long requestMessageSize;
        public Long requestStartTime;
        public String resolvedIPAddress;
        public Long responseEndTime;
        public Boolean responseLoadedFromCache;
        public Long responseStartTime;
        public Long secureConnectionEndTime;
        public Long secureConnectionStartTime;
        public Long uncompressedResponseMessageSize;
    }

    public final String getCellularDataBearerTechnology() {
        return this.internal.cellularDataBearerTechnology;
    }

    /* JADX INFO: renamed from: getCompressedResponseMessageSize-6VbMDqA, reason: not valid java name */
    public final z m276getCompressedResponseMessageSize6VbMDqA() {
        Long l = this.internal.compressedResponseMessageSize;
        if (l != null) {
            return new z(l.longValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: getConnectionEndTime-FghU774, reason: not valid java name */
    public final Hj.a m277getConnectionEndTimeFghU774() {
        Long l = this.internal.connectionEndTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    public final Boolean getConnectionReused() {
        return this.internal.connectionReused;
    }

    /* JADX INFO: renamed from: getConnectionStartTime-FghU774, reason: not valid java name */
    public final Hj.a m278getConnectionStartTimeFghU774() {
        Long l = this.internal.connectionStartTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    /* JADX INFO: renamed from: getDomainLookupEndTime-FghU774, reason: not valid java name */
    public final Hj.a m279getDomainLookupEndTimeFghU774() {
        Long l = this.internal.domainLookupEndTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    /* JADX INFO: renamed from: getDomainLookupStartTime-FghU774, reason: not valid java name */
    public final Hj.a m280getDomainLookupStartTimeFghU774() {
        Long l = this.internal.domainLookupStartTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    /* JADX INFO: renamed from: getFetchStartTime-FghU774, reason: not valid java name */
    public final Hj.a m281getFetchStartTimeFghU774() {
        Long l = this.internal.fetchStartTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    public final String[] getFormattedDNSAddresses() {
        return this.internal.formattedDNSAddresses;
    }

    public final String getNetworkProtocolName() {
        return this.internal.networkProtocolName;
    }

    /* JADX INFO: renamed from: getRedirectCount-6VbMDqA, reason: not valid java name */
    public final z m282getRedirectCount6VbMDqA() {
        Long l = this.internal.redirectCount;
        if (l != null) {
            return new z(l.longValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: getRequestEndTime-FghU774, reason: not valid java name */
    public final Hj.a m283getRequestEndTimeFghU774() {
        Long l = this.internal.requestEndTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    /* JADX INFO: renamed from: getRequestMessageSize-6VbMDqA, reason: not valid java name */
    public final z m284getRequestMessageSize6VbMDqA() {
        Long l = this.internal.requestMessageSize;
        if (l != null) {
            return new z(l.longValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: getRequestStartTime-FghU774, reason: not valid java name */
    public final Hj.a m285getRequestStartTimeFghU774() {
        Long l = this.internal.requestStartTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    public final String getResolvedIPAddress() {
        return this.internal.resolvedIPAddress;
    }

    /* JADX INFO: renamed from: getResponseEndTime-FghU774, reason: not valid java name */
    public final Hj.a m286getResponseEndTimeFghU774() {
        Long l = this.internal.responseEndTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    public final Boolean getResponseLoadedFromCache() {
        return this.internal.responseLoadedFromCache;
    }

    /* JADX INFO: renamed from: getResponseStartTime-FghU774, reason: not valid java name */
    public final Hj.a m287getResponseStartTimeFghU774() {
        Long l = this.internal.responseStartTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    /* JADX INFO: renamed from: getSecureConnectionEndTime-FghU774, reason: not valid java name */
    public final Hj.a m288getSecureConnectionEndTimeFghU774() {
        Long l = this.internal.secureConnectionEndTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    /* JADX INFO: renamed from: getSecureConnectionStartTime-FghU774, reason: not valid java name */
    public final Hj.a m289getSecureConnectionStartTimeFghU774() {
        Long l = this.internal.secureConnectionStartTime;
        if (l != null) {
            return new Hj.a(C1149a.v(l.longValue(), Hj.c.MILLISECONDS));
        }
        return null;
    }

    /* JADX INFO: renamed from: getUncompressedResponseMessageSize-6VbMDqA, reason: not valid java name */
    public final z m290getUncompressedResponseMessageSize6VbMDqA() {
        Long l = this.internal.uncompressedResponseMessageSize;
        if (l != null) {
            return new z(l.longValue());
        }
        return null;
    }

    public final Boolean isTCPFastOpenEnabled() {
        return this.internal.isTCPFastOpenEnabled;
    }

    public final void setCellularDataBearerTechnology(String str) {
        this.internal.cellularDataBearerTechnology = str;
    }

    /* JADX INFO: renamed from: setCompressedResponseMessageSize-ADd3fzo, reason: not valid java name */
    public final void m291setCompressedResponseMessageSizeADd3fzo(z zVar) {
        this.internal.compressedResponseMessageSize = zVar != null ? Long.valueOf(zVar.f29130a) : null;
    }

    /* JADX INFO: renamed from: setConnectionEndTime-BwNAW2A, reason: not valid java name */
    public final void m292setConnectionEndTimeBwNAW2A(Hj.a aVar) {
        Internal internal = this.internal;
        Long lValueOf = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
        l.d(lValueOf);
        internal.connectionEndTime = lValueOf;
    }

    public final void setConnectionReused(Boolean bool) {
        this.internal.connectionReused = bool;
    }

    /* JADX INFO: renamed from: setConnectionStartTime-BwNAW2A, reason: not valid java name */
    public final void m293setConnectionStartTimeBwNAW2A(Hj.a aVar) {
        Internal internal = this.internal;
        Long lValueOf = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
        l.d(lValueOf);
        internal.connectionStartTime = lValueOf;
    }

    /* JADX INFO: renamed from: setDomainLookupEndTime-BwNAW2A, reason: not valid java name */
    public final void m294setDomainLookupEndTimeBwNAW2A(Hj.a aVar) {
        this.internal.domainLookupEndTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    /* JADX INFO: renamed from: setDomainLookupStartTime-BwNAW2A, reason: not valid java name */
    public final void m295setDomainLookupStartTimeBwNAW2A(Hj.a aVar) {
        this.internal.domainLookupStartTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    /* JADX INFO: renamed from: setFetchStartTime-BwNAW2A, reason: not valid java name */
    public final void m296setFetchStartTimeBwNAW2A(Hj.a aVar) {
        this.internal.fetchStartTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    public final void setFormattedDNSAddresses(String[] strArr) {
        this.internal.formattedDNSAddresses = strArr;
    }

    public final void setNetworkProtocolName(String str) {
        this.internal.networkProtocolName = str;
    }

    /* JADX INFO: renamed from: setRedirectCount-ADd3fzo, reason: not valid java name */
    public final void m297setRedirectCountADd3fzo(z zVar) {
        this.internal.redirectCount = zVar != null ? Long.valueOf(zVar.f29130a) : null;
    }

    /* JADX INFO: renamed from: setRequestEndTime-BwNAW2A, reason: not valid java name */
    public final void m298setRequestEndTimeBwNAW2A(Hj.a aVar) {
        this.internal.requestEndTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    /* JADX INFO: renamed from: setRequestMessageSize-ADd3fzo, reason: not valid java name */
    public final void m299setRequestMessageSizeADd3fzo(z zVar) {
        this.internal.requestMessageSize = zVar != null ? Long.valueOf(zVar.f29130a) : null;
    }

    /* JADX INFO: renamed from: setRequestStartTime-BwNAW2A, reason: not valid java name */
    public final void m300setRequestStartTimeBwNAW2A(Hj.a aVar) {
        this.internal.requestStartTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    public final void setResolvedIPAddress(String str) {
        this.internal.resolvedIPAddress = str;
    }

    /* JADX INFO: renamed from: setResponseEndTime-BwNAW2A, reason: not valid java name */
    public final void m301setResponseEndTimeBwNAW2A(Hj.a aVar) {
        this.internal.responseEndTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    public final void setResponseLoadedFromCache(Boolean bool) {
        this.internal.responseLoadedFromCache = bool;
    }

    /* JADX INFO: renamed from: setResponseStartTime-BwNAW2A, reason: not valid java name */
    public final void m302setResponseStartTimeBwNAW2A(Hj.a aVar) {
        this.internal.responseStartTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    /* JADX INFO: renamed from: setSecureConnectionEndTime-BwNAW2A, reason: not valid java name */
    public final void m303setSecureConnectionEndTimeBwNAW2A(Hj.a aVar) {
        this.internal.secureConnectionEndTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    /* JADX INFO: renamed from: setSecureConnectionStartTime-BwNAW2A, reason: not valid java name */
    public final void m304setSecureConnectionStartTimeBwNAW2A(Hj.a aVar) {
        this.internal.secureConnectionStartTime = aVar != null ? Long.valueOf(Hj.a.n(aVar.f6552a)) : null;
    }

    public final void setTCPFastOpenEnabled(Boolean bool) {
        this.internal.isTCPFastOpenEnabled = bool;
    }

    /* JADX INFO: renamed from: setUncompressedResponseMessageSize-ADd3fzo, reason: not valid java name */
    public final void m305setUncompressedResponseMessageSizeADd3fzo(z zVar) {
        this.internal.uncompressedResponseMessageSize = zVar != null ? Long.valueOf(zVar.f29130a) : null;
    }
}
