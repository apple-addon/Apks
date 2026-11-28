package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class LoadURLMetricsEvent extends com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public LoadURLMetricsEvent(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.StdString
    public static native java.lang.String DefaultTopic();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withAppleTimingApp(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withCellularDataBearerTechnology(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withCompressedResponseMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withCompressedResponseMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withCompressedResponseMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withConfig(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withConnectionEndTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withConnectionStartTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withConnectionType(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withCorrelationKey(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withDNSServers(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.StringVector r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withDNSServers(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withDataCenterEnvironment(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withDomainLookupEndTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withDomainLookupStartTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withEdgeNodeCacheStatus(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withError(@org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withFetchStartTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    public native void withHTTPTransactionMetrics(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withIsCachedResponse(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withIsCachedResponse(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional boolean[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withIsReusedConnection(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withIsReusedConnection(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional boolean[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withNetworkProtocolName(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withOriginatingBundleIdentifier(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRedirectCount(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRedirectCount(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRedirectCount(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRequestEndTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRequestMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRequestMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRequestMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRequestMethod(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRequestStartTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withRequestURL(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withResolvedIPAddress(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withResponseEndTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withResponseStartTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withResponseTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withResponseTimePoint(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withSecureConnectionEndTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withSecureConnectionStartTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withTCPFastOpenEnabled(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withTCPFastOpenEnabled(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional boolean[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withUncompressedResponseMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withUncompressedResponseMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withUncompressedResponseMessageSize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withWTResponseHeader(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSamplingPercentageCachedResponse(@org.bytedeco.javacpp.annotation.Optional java.nio.DoubleBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSamplingPercentageCachedResponse(@org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.DoublePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSamplingPercentageCachedResponse(@org.bytedeco.javacpp.annotation.Optional double[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSamplingPercentageUsers(@org.bytedeco.javacpp.annotation.Optional java.nio.DoubleBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSamplingPercentageUsers(@org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.DoublePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSamplingPercentageUsers(@org.bytedeco.javacpp.annotation.Optional double[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSessionDuration(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSessionDuration(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXPSessionDuration(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEvent withXXDCResponseHeader(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);
}
