package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0004£\u0001¤\u0001B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B?\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0004\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018RH\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u001a0\u00192\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u001a0\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010(\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R(\u0010+\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%R(\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R(\u00104\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u00107\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010#\"\u0004\b6\u0010%R(\u0010:\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u0010#\"\u0004\b9\u0010%R(\u0010=\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010#\"\u0004\b<\u0010%R(\u0010@\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u00101\"\u0004\b?\u00103R(\u0010F\u001a\u0004\u0018\u00010A2\b\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010I\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u00101\"\u0004\bH\u00103R(\u0010L\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u00101\"\u0004\bK\u00103R4\u0010O\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010\u001e\"\u0004\bN\u0010 R(\u0010T\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010W\u001a\u0004\u0018\u00010A2\b\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010C\"\u0004\bV\u0010ER(\u0010Z\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010#\"\u0004\bY\u0010%R(\u0010]\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010#\"\u0004\b\\\u0010%R(\u0010`\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010#\"\u0004\b_\u0010%R(\u0010c\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010#\"\u0004\bb\u0010%R(\u0010f\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010#\"\u0004\be\u0010%R(\u0010i\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010#\"\u0004\bh\u0010%R(\u0010l\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010#\"\u0004\bk\u0010%R(\u0010o\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010Q\"\u0004\bn\u0010SR4\u0010r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u0010\u001e\"\u0004\bq\u0010 R(\u0010x\u001a\u0004\u0018\u00010s2\b\u0010\u001c\u001a\u0004\u0018\u00010s8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR(\u0010~\u001a\u0004\u0018\u00010y2\b\u0010\u001c\u001a\u0004\u0018\u00010y8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R*\u0010\u0081\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010#\"\u0005\b\u0080\u0001\u0010%R*\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010#\"\u0005\b\u0083\u0001\u0010%R+\u0010\u0086\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u00101\"\u0005\b\u0085\u0001\u00103R+\u0010\u0089\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u0010#\"\u0005\b\u0088\u0001\u0010%R+\u0010\u008c\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008a\u0001\u0010#\"\u0005\b\u008b\u0001\u0010%R+\u0010\u008f\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008d\u0001\u0010#\"\u0005\b\u008e\u0001\u0010%R+\u0010\u0092\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0090\u0001\u00101\"\u0005\b\u0091\u0001\u00103R+\u0010\u0095\u0001\u001a\u0004\u0018\u00010A2\b\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0093\u0001\u0010C\"\u0005\b\u0094\u0001\u0010ER+\u0010\u0098\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0096\u0001\u00101\"\u0005\b\u0097\u0001\u00103R+\u0010\u009b\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0099\u0001\u00101\"\u0005\b\u009a\u0001\u00103R+\u0010\u009e\u0001\u001a\u0004\u0018\u00010y2\b\u0010\u001c\u001a\u0004\u0018\u00010y8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009c\u0001\u0010{\"\u0005\b\u009d\u0001\u0010}R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001¨\u0006¥\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;", "ptr", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "", "subsystem", "category", "Lkotlin/Function1;", "", "block", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Ljava/lang/String;Loi/l;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "jsVersions", "withJSVersions", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "", "throwable", "withError", "(Ljava/lang/Throwable;)V", "", "Lkotlin/Pair;", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "value", "getBreadcrumbs", "()Ljava/util/List;", "setBreadcrumbs", "(Ljava/util/List;)V", "breadcrumbs", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getClientApp", "setClientApp", "clientApp", "getCurrentProcess", "setCurrentProcess", "currentProcess", "getEngagementEventType", "setEngagementEventType", "engagementEventType", "", "getErrorCode", "()Ljava/lang/Long;", "setErrorCode", "(Ljava/lang/Long;)V", "errorCode", "getErrorDomain", "setErrorDomain", "errorDomain", "getErrorMessage", "setErrorMessage", "errorMessage", "getErrorTitle", "setErrorTitle", "errorTitle", "getErrorUserInfoCryptoCode", "setErrorUserInfoCryptoCode", "errorUserInfoCryptoCode", "", "getErrorUserInfoEngagementPresented", "()Ljava/lang/Boolean;", "setErrorUserInfoEngagementPresented", "(Ljava/lang/Boolean;)V", "errorUserInfoEngagementPresented", "getErrorUserInfoServerErrorCode", "setErrorUserInfoServerErrorCode", "errorUserInfoServerErrorCode", "getErrorUserInfoStatusCode", "setErrorUserInfoStatusCode", "errorUserInfoStatusCode", "getEventDestinations", "setEventDestinations", "eventDestinations", "getEventEndTime", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "setEventEndTime", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "eventEndTime", "getEventInlineInterruption", "setEventInlineInterruption", "eventInlineInterruption", "getEventParamEventType", "setEventParamEventType", "eventParamEventType", "getEventParamItemId", "setEventParamItemId", "eventParamItemId", "getEventParamProductType", "setEventParamProductType", "eventParamProductType", "getEventParamSource", "setEventParamSource", "eventParamSource", "getEventParamSuccess", "setEventParamSuccess", "eventParamSuccess", "getEventPlacement", "setEventPlacement", "eventPlacement", "getEventServiceType", "setEventServiceType", "eventServiceType", "getEventStartTime", "setEventStartTime", "eventStartTime", "getJsVersionMap", "setJsVersionMap", "jsVersionMap", "Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;", "getLogLevel", "()Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;", "setLogLevel", "(Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;)V", "logLevel", "Ljava/net/URL;", "getOriginatingURL", "()Ljava/net/URL;", "setOriginatingURL", "(Ljava/net/URL;)V", "originatingURL", "getReleaseVersion", "setReleaseVersion", "releaseVersion", "getSubsystem", "setSubsystem", "getUnderlyingErrorCode", "setUnderlyingErrorCode", "underlyingErrorCode", "getUnderlyingErrorDomain", "setUnderlyingErrorDomain", "underlyingErrorDomain", "getUnderlyingErrorMessage", "setUnderlyingErrorMessage", "underlyingErrorMessage", "getUnderlyingErrorTitle", "setUnderlyingErrorTitle", "underlyingErrorTitle", "getUnderlyingErrorUserInfoCryptoCode", "setUnderlyingErrorUserInfoCryptoCode", "underlyingErrorUserInfoCryptoCode", "getUnderlyingErrorUserInfoEngagementPresented", "setUnderlyingErrorUserInfoEngagementPresented", "underlyingErrorUserInfoEngagementPresented", "getUnderlyingErrorUserInfoServerErrorCode", "setUnderlyingErrorUserInfoServerErrorCode", "underlyingErrorUserInfoServerErrorCode", "getUnderlyingErrorUserInfoStatusCode", "setUnderlyingErrorUserInfoStatusCode", "underlyingErrorUserInfoStatusCode", "getUrl", "setUrl", "url", "Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;", "getLoggingEvent", "()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;", "loggingEvent", "MetricsLogLevel", "Subsystems", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsLoggingEvent extends com.apple.mediaservices.amskit.metrics.MetricsProvider.Event {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;", "", "nativeValue", "", "<init>", "(Ljava/lang/String;IB)V", "getNativeValue$AMSKit_fullRelease", "()B", "Debug", "Error", "Info", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum MetricsLogLevel extends java.lang.Enum<com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel Debug = null;
        public static final com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel Error = null;
        public static final com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel Info = null;
        private final byte nativeValue;

        private static final /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel[] $values() {
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel r0 = com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.Debug
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel r1 = com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.Error
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel r2 = com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.Info
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel[] r0 = new com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel r0 = new com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel
                java.lang.String r1 = "Debug"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.Debug = r0
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel r0 = new com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel
                java.lang.String r1 = "Error"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.Error = r0
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel r0 = new com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel
                java.lang.String r1 = "Info"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.Info = r0
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel[] r0 = $values()
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.$ENTRIES = r0
                return
        }

        private MetricsLogLevel(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.nativeValue = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel> r0 = com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel r1 = (com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel[] values() {
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel[] r0 = com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$MetricsLogLevel[] r0 = (com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel[]) r0
                return r0
        }

        public final byte getNativeValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.nativeValue
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;", "", "<init>", "()V", "DynamicUI", "", "Engagement", "WebContainer", "FPDI", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Subsystems {
        public static final java.lang.String DynamicUI = "DynamicUI";
        public static final java.lang.String Engagement = "Engagement";
        public static final java.lang.String FPDI = "FPDI";
        public static final com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.Subsystems INSTANCE = null;
        public static final java.lang.String WebContainer = "WebContainer";

        static {
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$Subsystems r0 = new com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent$Subsystems
                r0.<init>()
                com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.Subsystems.INSTANCE = r0
                return
        }

        private Subsystems() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public MetricsLoggingEvent(com.apple.mediaservices.amskit.AMSKit r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, java.lang.String r4, java.lang.String r5, p308oi.l<? super com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent, kotlin.Unit> r6) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "bundleInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "subsystem"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "category"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.mediaservices.amskit.bindings.EventUPtr$MetricsLoggingEventUPtr$Companion r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr.Companion
            com.apple.mediaservices.amskit.bindings.EventUPtr$MetricsLoggingEventUPtr r2 = r0.make(r2, r3, r4, r5)
            r1.<init>(r2)
            r6.invoke(r1)
            return
    }

    public /* synthetic */ MetricsLoggingEvent(com.apple.mediaservices.amskit.AMSKit r7, com.apple.mediaservices.amskit.AndroidBundleInfo r8, java.lang.String r9, java.lang.String r10, p308oi.l r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r12 = r12 & 16
            if (r12 == 0) goto La
            I.c1 r11 = new I.c1
            r12 = 6
            r11.<init>(r12)
        La:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private MetricsLoggingEvent(com.apple.mediaservices.amskit.bindings.EventUPtr.MetricsLoggingEventUPtr r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.EventUPtr<*>"
            kotlin.jvm.internal.l.e(r2, r0)
            r1.<init>(r2)
            return
    }

    private static final kotlin.Unit _init_$lambda$0(com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent r0) {
            kotlin.Unit r0 = _init_$lambda$0(r0)
            return r0
    }

    private final com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent getLoggingEvent() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
            java.lang.String r0 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent"
            kotlin.jvm.internal.l.e(r1, r0)
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r1 = (com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent) r1
            return r1
    }

    @p020ai.InterfaceC2824d
    public final java.util.List<kotlin.Pair<com.apple.mediaservices.amskit.bindings.Chrono.TimePoint, com.apple.mediaservices.amskit.datastorage.AMSAnyMap>> getBreadcrumbs() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getCategory() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getClientApp() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getCurrentProcess() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEngagementEventType() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getErrorCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getErrorDomain() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getErrorMessage() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getErrorTitle() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getErrorUserInfoCryptoCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Boolean getErrorUserInfoEngagementPresented() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getErrorUserInfoServerErrorCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getErrorUserInfoStatusCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.util.List<java.lang.String> getEventDestinations() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getEventEndTime() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Boolean getEventInlineInterruption() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEventParamEventType() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEventParamItemId() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEventParamProductType() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEventParamSource() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEventParamSuccess() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEventPlacement() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getEventServiceType() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getEventStartTime() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.util.List<java.lang.String> getJsVersionMap() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel getLogLevel() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.net.URL getOriginatingURL() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getReleaseVersion() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getSubsystem() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getUnderlyingErrorCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getUnderlyingErrorDomain() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getUnderlyingErrorMessage() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.String getUnderlyingErrorTitle() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getUnderlyingErrorUserInfoCryptoCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Boolean getUnderlyingErrorUserInfoEngagementPresented() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getUnderlyingErrorUserInfoServerErrorCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.lang.Long getUnderlyingErrorUserInfoStatusCode() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public final java.net.URL getUrl() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    public final void setBreadcrumbs(java.util.List<kotlin.Pair<com.apple.mediaservices.amskit.bindings.Chrono.TimePoint, com.apple.mediaservices.amskit.datastorage.AMSAnyMap>> r5) {
            r4 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.TimePointAnyMapPairVector r0 = new com.apple.mediaservices.amskit.bindings.TimePointAnyMapPairVector
            r0.<init>()
            boolean r1 = r5.isEmpty()
            if (r1 == 0) goto L18
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r4 = r4.getLoggingEvent()
            r4.withBreadcrumbs(r0)
            return
        L18:
            int r1 = r5.size()
            long r1 = (long) r1
            r0.reserve(r1)
            java.util.Iterator r5 = r5.iterator()
        L24:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r5.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair r2 = new com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair
            java.lang.Object r3 = r1.getFirst()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r3 = (com.apple.mediaservices.amskit.bindings.Chrono.TimePoint) r3
            java.lang.Object r1 = r1.getSecond()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = (com.apple.mediaservices.amskit.datastorage.AMSAnyMap) r1
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = r1.getInternal$AMSKit_fullRelease()
            r2.<init>(r3, r1)
            r0.pushBack2(r2)
            goto L24
        L49:
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r4 = r4.getLoggingEvent()
            r4.withBreadcrumbs(r0)
            return
    }

    public final void setCategory(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withCategory(r1)
            return
    }

    public final void setClientApp(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withClientApp(r1)
            return
    }

    public final void setCurrentProcess(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withCurrentProcess(r1)
            return
    }

    public final void setEngagementEventType(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withEngagementEventType(r1)
            return
    }

    public final void setErrorCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r3 = r3.getLoggingEvent()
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
            r3.withErrorCode(r4)
            return
    }

    public final void setErrorDomain(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withErrorDomain(r1)
            return
    }

    public final void setErrorMessage(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withErrorMessage(r1)
            return
    }

    public final void setErrorTitle(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withErrorTitle(r1)
            return
    }

    public final void setErrorUserInfoCryptoCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r3 = r3.getLoggingEvent()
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
            r3.withErrorUserInfoCryptoCode(r4)
            return
    }

    public final void setErrorUserInfoEngagementPresented(java.lang.Boolean r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r2 = r2.getLoggingEvent()
            if (r3 == 0) goto L11
            boolean r3 = r3.booleanValue()
            r0 = 1
            boolean[] r0 = new boolean[r0]
            r1 = 0
            r0[r1] = r3
            goto L12
        L11:
            r0 = 0
        L12:
            r2.withErrorUserInfoEngagementPresented(r0)
            return
    }

    public final void setErrorUserInfoServerErrorCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r3 = r3.getLoggingEvent()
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
            r3.withErrorUserInfoServerErrorCode(r4)
            return
    }

    public final void setErrorUserInfoStatusCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r3 = r3.getLoggingEvent()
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
            r3.withErrorUserInfoStatusCode(r4)
            return
    }

    public final void setEventDestinations(java.util.List<java.lang.String> r3) {
            r2 = this;
            if (r3 == 0) goto L1b
            com.apple.mediaservices.amskit.bindings.StringVector r0 = new com.apple.mediaservices.amskit.bindings.StringVector
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.push_back(r1)
            goto Lb
        L1b:
            r0 = 0
        L1c:
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r2 = r2.getLoggingEvent()
            r2.withEventDestinations(r0)
            return
    }

    public final void setEventEndTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r1 = r1.getLoggingEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withEventEndTime(r2)
            return
    }

    public final void setEventInlineInterruption(java.lang.Boolean r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r2 = r2.getLoggingEvent()
            if (r3 == 0) goto L11
            boolean r3 = r3.booleanValue()
            r0 = 1
            boolean[] r0 = new boolean[r0]
            r1 = 0
            r0[r1] = r3
            goto L12
        L11:
            r0 = 0
        L12:
            r2.withEventInlineInterruption(r0)
            return
    }

    public final void setEventParamEventType(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withEventParamEventType(r1)
            return
    }

    public final void setEventParamItemId(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withEventParamItemId(r1)
            return
    }

    public final void setEventParamProductType(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withEventParamProductType(r1)
            return
    }

    public final void setEventParamSource(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withEventParamSource(r1)
            return
    }

    public final void setEventParamSuccess(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withEventParamSuccess(r1)
            return
    }

    public final void setEventPlacement(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withEventPlacement(r1)
            return
    }

    public final void setEventServiceType(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withEventServiceType(r1)
            return
    }

    public final void setEventStartTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r1 = r1.getLoggingEvent()
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Companion r0 = com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Companion
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint$Optional r2 = r0.toOptional$AMSKit_fullRelease(r2)
            r1.withEventStartTime(r2)
            return
    }

    public final void setJsVersionMap(java.util.List<java.lang.String> r3) {
            r2 = this;
            if (r3 == 0) goto L1b
            com.apple.mediaservices.amskit.bindings.StringVector r0 = new com.apple.mediaservices.amskit.bindings.StringVector
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        Lb:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            r0.push_back(r1)
            goto Lb
        L1b:
            r0 = 0
        L1c:
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r2 = r2.getLoggingEvent()
            r2.withJSVersionMap(r0)
            return
    }

    public final void setLogLevel(com.apple.mediaservices.amskit.metrics.MetricsLoggingEvent.MetricsLogLevel r1) {
            r0 = this;
            if (r1 == 0) goto Ld
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            byte r1 = r1.getNativeValue$AMSKit_fullRelease()
            r0.withLogLevel(r1)
        Ld:
            return
    }

    public final void setOriginatingURL(java.net.URL r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            if (r1 == 0) goto Lb
            com.apple.mediaservices.amskit.bindings.AMSURL r1 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r1)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0.withOriginatingURL(r1)
            return
    }

    public final void setReleaseVersion(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withReleaseVersion(r1)
            return
    }

    public final void setSubsystem(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withSubsystem(r1)
            return
    }

    public final void setUnderlyingErrorCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r3 = r3.getLoggingEvent()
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
            r3.withUnderlyingErrorCode(r4)
            return
    }

    public final void setUnderlyingErrorDomain(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withUnderlyingErrorDomain(r1)
            return
    }

    public final void setUnderlyingErrorMessage(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withUnderlyingErrorMessage(r1)
            return
    }

    public final void setUnderlyingErrorTitle(java.lang.String r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            r0.withUnderlyingErrorTitle(r1)
            return
    }

    public final void setUnderlyingErrorUserInfoCryptoCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r3 = r3.getLoggingEvent()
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
            r3.withUnderlyingErrorUserInfoCryptoCode(r4)
            return
    }

    public final void setUnderlyingErrorUserInfoEngagementPresented(java.lang.Boolean r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r2 = r2.getLoggingEvent()
            if (r3 == 0) goto L11
            boolean r3 = r3.booleanValue()
            r0 = 1
            boolean[] r0 = new boolean[r0]
            r1 = 0
            r0[r1] = r3
            goto L12
        L11:
            r0 = 0
        L12:
            r2.withUnderlyingErrorUserInfoEngagementPresented(r0)
            return
    }

    public final void setUnderlyingErrorUserInfoServerErrorCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r3 = r3.getLoggingEvent()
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
            r3.withUnderlyingErrorUserInfoServerErrorCode(r4)
            return
    }

    public final void setUnderlyingErrorUserInfoStatusCode(java.lang.Long r4) {
            r3 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r3 = r3.getLoggingEvent()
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
            r3.withUnderlyingErrorUserInfoStatusCode(r4)
            return
    }

    public final void setUrl(java.net.URL r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r0 = r0.getLoggingEvent()
            if (r1 == 0) goto Lb
            com.apple.mediaservices.amskit.bindings.AMSURL r1 = com.apple.mediaservices.amskit.bindings.AMSURLKt.toAMSURL(r1)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0.withURL(r1)
            return
    }

    public final void withError(java.lang.Throwable r2) {
            r1 = this;
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.Error$Companion r0 = com.apple.mediaservices.amskit.bindings.Error.Companion
            com.apple.mediaservices.amskit.bindings.Error r2 = r0.exceptionToError(r2)
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r1 = r1.getLoggingEvent()
            r1.withError(r2)
            return
    }

    public final void withJSVersions(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
            r1 = this;
            java.lang.String r0 = "jsVersions"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent r1 = r1.getLoggingEvent()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
            r1.withJSVersions(r2)
            return
    }
}
