package com.apple.mediaservices.amskit.bindings;

import java.nio.DoubleBuffer;
import java.nio.LongBuffer;
import org.bytedeco.javacpp.BoolPointer;
import org.bytedeco.javacpp.DoublePointer;
import org.bytedeco.javacpp.LongPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class LoadURLMetricsEvent extends IMetricsProvider.Event {
    static {
        Loader.load();
    }

    public LoadURLMetricsEvent(Pointer pointer) {
        super(pointer);
    }

    @ByRef
    @MemberGetter
    @Const
    @StdString
    public static native String DefaultTopic();

    @ByRef
    public native LoadURLMetricsEvent withAppleTimingApp(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withCellularDataBearerTechnology(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withCompressedResponseMessageSize(@Cast({"std::uint64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native LoadURLMetricsEvent withCompressedResponseMessageSize(@Cast({"std::uint64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native LoadURLMetricsEvent withCompressedResponseMessageSize(@Cast({"std::uint64_t*"}) @Optional long[] jArr);

    @ByRef
    public native LoadURLMetricsEvent withConfig(@ByRef @Const LoadURLMetricsEventConfig loadURLMetricsEventConfig);

    @ByRef
    public native LoadURLMetricsEvent withConnectionEndTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withConnectionStartTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withConnectionType(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withCorrelationKey(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withDNSServers(@ByRef @Const StringVector stringVector);

    @ByRef
    public native LoadURLMetricsEvent withDNSServers(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withDataCenterEnvironment(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withDomainLookupEndTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withDomainLookupStartTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withEdgeNodeCacheStatus(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withError(@Optional Error error);

    @ByRef
    public native LoadURLMetricsEvent withFetchStartTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    public native void withHTTPTransactionMetrics(@ByRef @Const HTTPTransactionMetrics hTTPTransactionMetrics);

    @ByRef
    public native LoadURLMetricsEvent withIsCachedResponse(@Cast({"bool*"}) @Optional BoolPointer boolPointer);

    @ByRef
    public native LoadURLMetricsEvent withIsCachedResponse(@Cast({"bool*"}) @Optional boolean[] zArr);

    @ByRef
    public native LoadURLMetricsEvent withIsReusedConnection(@Cast({"bool*"}) @Optional BoolPointer boolPointer);

    @ByRef
    public native LoadURLMetricsEvent withIsReusedConnection(@Cast({"bool*"}) @Optional boolean[] zArr);

    @ByRef
    public native LoadURLMetricsEvent withNetworkProtocolName(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withOriginatingBundleIdentifier(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withRedirectCount(@Cast({"std::uint64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native LoadURLMetricsEvent withRedirectCount(@Cast({"std::uint64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native LoadURLMetricsEvent withRedirectCount(@Cast({"std::uint64_t*"}) @Optional long[] jArr);

    @ByRef
    public native LoadURLMetricsEvent withRequestEndTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withRequestMessageSize(@Cast({"std::uint64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native LoadURLMetricsEvent withRequestMessageSize(@Cast({"std::uint64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native LoadURLMetricsEvent withRequestMessageSize(@Cast({"std::uint64_t*"}) @Optional long[] jArr);

    @ByRef
    public native LoadURLMetricsEvent withRequestMethod(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withRequestStartTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withRequestURL(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withResolvedIPAddress(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withResponseEndTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withResponseStartTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withResponseTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withResponseTimePoint(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withSecureConnectionEndTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withSecureConnectionStartTimePoint(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native LoadURLMetricsEvent withStatusCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native LoadURLMetricsEvent withStatusCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native LoadURLMetricsEvent withStatusCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native LoadURLMetricsEvent withTCPFastOpenEnabled(@Cast({"bool*"}) @Optional BoolPointer boolPointer);

    @ByRef
    public native LoadURLMetricsEvent withTCPFastOpenEnabled(@Cast({"bool*"}) @Optional boolean[] zArr);

    @ByRef
    public native LoadURLMetricsEvent withUncompressedResponseMessageSize(@Cast({"std::uint64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native LoadURLMetricsEvent withUncompressedResponseMessageSize(@Cast({"std::uint64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native LoadURLMetricsEvent withUncompressedResponseMessageSize(@Cast({"std::uint64_t*"}) @Optional long[] jArr);

    @ByRef
    public native LoadURLMetricsEvent withWTResponseHeader(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native LoadURLMetricsEvent withXPSamplingPercentageCachedResponse(@Optional DoubleBuffer doubleBuffer);

    @ByRef
    public native LoadURLMetricsEvent withXPSamplingPercentageCachedResponse(@Optional DoublePointer doublePointer);

    @ByRef
    public native LoadURLMetricsEvent withXPSamplingPercentageCachedResponse(@Optional double[] dArr);

    @ByRef
    public native LoadURLMetricsEvent withXPSamplingPercentageUsers(@Optional DoubleBuffer doubleBuffer);

    @ByRef
    public native LoadURLMetricsEvent withXPSamplingPercentageUsers(@Optional DoublePointer doublePointer);

    @ByRef
    public native LoadURLMetricsEvent withXPSamplingPercentageUsers(@Optional double[] dArr);

    @ByRef
    public native LoadURLMetricsEvent withXPSessionDuration(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native LoadURLMetricsEvent withXPSessionDuration(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native LoadURLMetricsEvent withXPSessionDuration(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native LoadURLMetricsEvent withXXDCResponseHeader(@ByVal @OptionalStringAdapter String str);
}
