package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import java.nio.LongBuffer;
import org.bytedeco.javacpp.BoolPointer;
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
public class MetricsLoggingEvent extends IMetricsProvider.Event {
    static {
        Loader.load();
    }

    public MetricsLoggingEvent(Pointer pointer) {
        super(pointer);
    }

    @ByRef
    @MemberGetter
    @Const
    @StdString
    public static native String DefaultTopic();

    @ByRef
    @MemberGetter
    @Const
    @StdString
    public static native String SentryTopic();

    @ByRef
    public native MetricsLoggingEvent withBreadcrumbs(@ByVal TimePointAnyMapPairVector timePointAnyMapPairVector);

    @ByRef
    public native MetricsLoggingEvent withCategory(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withClientApp(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withCurrentProcess(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withEngagementEventType(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withError(@ByRef @Const Error error);

    @ByRef
    public native MetricsLoggingEvent withErrorCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native MetricsLoggingEvent withErrorCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native MetricsLoggingEvent withErrorCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native MetricsLoggingEvent withErrorDomain(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withErrorMessage(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withErrorTitle(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoCryptoCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoCryptoCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoCryptoCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoEngagementPresented(@Cast({"bool*"}) @Optional BoolPointer boolPointer);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoEngagementPresented(@Cast({"bool*"}) @Optional boolean[] zArr);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoServerErrorCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoServerErrorCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoServerErrorCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoStatusCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoStatusCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native MetricsLoggingEvent withErrorUserInfoStatusCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native MetricsLoggingEvent withEventDestinations(@Optional StringVector stringVector);

    @ByRef
    public native MetricsLoggingEvent withEventEndTime(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native MetricsLoggingEvent withEventInlineInterruption(@Cast({"bool*"}) @Optional BoolPointer boolPointer);

    @ByRef
    public native MetricsLoggingEvent withEventInlineInterruption(@Cast({"bool*"}) @Optional boolean[] zArr);

    @ByRef
    public native MetricsLoggingEvent withEventParamEventType(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withEventParamItemId(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withEventParamProductType(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withEventParamSource(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withEventParamSuccess(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withEventPlacement(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withEventServiceType(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withEventStartTime(@ByVal Chrono.TimePoint.Optional optional);

    @ByRef
    public native MetricsLoggingEvent withJSVersionMap(@Optional StringVector stringVector);

    @ByRef
    public native MetricsLoggingEvent withJSVersions(@ByRef @Const AMSAnyMapImpl aMSAnyMapImpl);

    @ByRef
    public native MetricsLoggingEvent withLogLevel(@Cast({"AMSCore::MetricsLogLevel"}) byte b10);

    @ByRef
    public native MetricsLoggingEvent withMessage(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withOriginatingURL(@Optional AMSURL amsurl);

    @ByRef
    public native MetricsLoggingEvent withOriginatingURLParamBagProfile(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withOriginatingURLParamBagProfileVersion(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withReleaseVersion(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withSubsystem(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withURL(@Optional AMSURL amsurl);

    @ByRef
    public native MetricsLoggingEvent withURLParamBagProfile(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withURLParamBagProfileVersion(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorDomain(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorMessage(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorTitle(@ByVal @OptionalStringAdapter String str);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoCryptoCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoCryptoCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoCryptoCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoEngagementPresented(@Cast({"bool*"}) @Optional BoolPointer boolPointer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoEngagementPresented(@Cast({"bool*"}) @Optional boolean[] zArr);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoServerErrorCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoServerErrorCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoServerErrorCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoStatusCode(@Cast({"std::int64_t*"}) @Optional LongBuffer longBuffer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoStatusCode(@Cast({"std::int64_t*"}) @Optional LongPointer longPointer);

    @ByRef
    public native MetricsLoggingEvent withUnderlyingErrorUserInfoStatusCode(@Cast({"std::int64_t*"}) @Optional long[] jArr);
}
