package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MetricsLoggingEvent extends com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MetricsLoggingEvent(org.bytedeco.javacpp.Pointer r1) {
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
    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.StdString
    public static native java.lang.String SentryTopic();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withBreadcrumbs(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.TimePointAnyMapPairVector r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withCategory(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withClientApp(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withCurrentProcess(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEngagementEventType(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withError(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorDomain(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorMessage(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorTitle(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoCryptoCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoCryptoCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoCryptoCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoEngagementPresented(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoEngagementPresented(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional boolean[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoServerErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoServerErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoServerErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withErrorUserInfoStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventDestinations(@org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.bindings.StringVector r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventEndTime(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventInlineInterruption(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventInlineInterruption(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional boolean[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventParamEventType(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventParamItemId(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventParamProductType(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventParamSource(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventParamSuccess(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventPlacement(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventServiceType(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withEventStartTime(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withJSVersionMap(@org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.bindings.StringVector r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withJSVersions(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withLogLevel(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::MetricsLogLevel"}) byte r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withMessage(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withOriginatingURL(@org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.bindings.AMSURL r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withOriginatingURLParamBagProfile(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withOriginatingURLParamBagProfileVersion(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withReleaseVersion(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withSubsystem(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withURL(@org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.bindings.AMSURL r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withURLParamBagProfile(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withURLParamBagProfileVersion(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorDomain(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorMessage(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorTitle(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoCryptoCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoCryptoCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoCryptoCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoEngagementPresented(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoEngagementPresented(@org.bytedeco.javacpp.annotation.Cast({"bool*"}) @org.bytedeco.javacpp.annotation.Optional boolean[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoServerErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoServerErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoServerErrorCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional java.nio.LongBuffer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent withUnderlyingErrorUserInfoStatusCode(@org.bytedeco.javacpp.annotation.Cast({"std::int64_t*"}) @org.bytedeco.javacpp.annotation.Optional long[] r1);
}
