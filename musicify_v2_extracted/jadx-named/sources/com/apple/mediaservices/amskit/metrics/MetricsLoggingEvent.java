package com.apple.mediaservices.amskit.metrics;

import ai.C8538o;
import ai.InterfaceC8527d;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bindings.AMSURLKt;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.Error;
import com.apple.mediaservices.amskit.bindings.EventUPtr;
import com.apple.mediaservices.amskit.bindings.IMetricsProvider;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.bindings.TimePointAnyMapPair;
import com.apple.mediaservices.amskit.bindings.TimePointAnyMapPairVector;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.google.android.gms.internal.measurement.C17167h0;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p170I.C2100c1;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0004£\u0001¤\u0001B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B?\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0004\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018RH\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u001a0\u00192\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00110\u001a0\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010(\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R(\u0010+\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%R(\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R(\u00104\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u00107\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010#\"\u0004\b6\u0010%R(\u0010:\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u0010#\"\u0004\b9\u0010%R(\u0010=\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b;\u0010#\"\u0004\b<\u0010%R(\u0010@\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u00101\"\u0004\b?\u00103R(\u0010F\u001a\u0004\u0018\u00010A2\b\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010I\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u00101\"\u0004\bH\u00103R(\u0010L\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u00101\"\u0004\bK\u00103R4\u0010O\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010\u001e\"\u0004\bN\u0010 R(\u0010T\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010W\u001a\u0004\u0018\u00010A2\b\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u0010C\"\u0004\bV\u0010ER(\u0010Z\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010#\"\u0004\bY\u0010%R(\u0010]\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010#\"\u0004\b\\\u0010%R(\u0010`\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010#\"\u0004\b_\u0010%R(\u0010c\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010#\"\u0004\bb\u0010%R(\u0010f\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bd\u0010#\"\u0004\be\u0010%R(\u0010i\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bg\u0010#\"\u0004\bh\u0010%R(\u0010l\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bj\u0010#\"\u0004\bk\u0010%R(\u0010o\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010Q\"\u0004\bn\u0010SR4\u0010r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00192\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bp\u0010\u001e\"\u0004\bq\u0010 R(\u0010x\u001a\u0004\u0018\u00010s2\b\u0010\u001c\u001a\u0004\u0018\u00010s8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR(\u0010~\u001a\u0004\u0018\u00010y2\b\u0010\u001c\u001a\u0004\u0018\u00010y8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R*\u0010\u0081\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\r\u001a\u0004\b\u007f\u0010#\"\u0005\b\u0080\u0001\u0010%R*\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0082\u0001\u0010#\"\u0005\b\u0083\u0001\u0010%R+\u0010\u0086\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0084\u0001\u00101\"\u0005\b\u0085\u0001\u00103R+\u0010\u0089\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0087\u0001\u0010#\"\u0005\b\u0088\u0001\u0010%R+\u0010\u008c\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008a\u0001\u0010#\"\u0005\b\u008b\u0001\u0010%R+\u0010\u008f\u0001\u001a\u0004\u0018\u00010\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\n8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u008d\u0001\u0010#\"\u0005\b\u008e\u0001\u0010%R+\u0010\u0092\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0090\u0001\u00101\"\u0005\b\u0091\u0001\u00103R+\u0010\u0095\u0001\u001a\u0004\u0018\u00010A2\b\u0010\u001c\u001a\u0004\u0018\u00010A8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0093\u0001\u0010C\"\u0005\b\u0094\u0001\u0010ER+\u0010\u0098\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0096\u0001\u00101\"\u0005\b\u0097\u0001\u00103R+\u0010\u009b\u0001\u001a\u0004\u0018\u00010/2\b\u0010\u001c\u001a\u0004\u0018\u00010/8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0099\u0001\u00101\"\u0005\b\u009a\u0001\u00103R+\u0010\u009e\u0001\u001a\u0004\u0018\u00010y2\b\u0010\u001c\u001a\u0004\u0018\u00010y8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u009c\u0001\u0010{\"\u0005\b\u009d\u0001\u0010}R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b \u0001\u0010¡\u0001¨\u0006¥\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent;", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;", "ptr", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr$MetricsLoggingEventUPtr;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "", "subsystem", "category", "Lkotlin/Function1;", "", "block", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Ljava/lang/String;Ljava/lang/String;Loi/l;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "jsVersions", "withJSVersions", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "", "throwable", "withError", "(Ljava/lang/Throwable;)V", "", "Lkotlin/Pair;", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "value", "getBreadcrumbs", "()Ljava/util/List;", "setBreadcrumbs", "(Ljava/util/List;)V", "breadcrumbs", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getClientApp", "setClientApp", "clientApp", "getCurrentProcess", "setCurrentProcess", "currentProcess", "getEngagementEventType", "setEngagementEventType", "engagementEventType", "", "getErrorCode", "()Ljava/lang/Long;", "setErrorCode", "(Ljava/lang/Long;)V", "errorCode", "getErrorDomain", "setErrorDomain", "errorDomain", "getErrorMessage", "setErrorMessage", "errorMessage", "getErrorTitle", "setErrorTitle", "errorTitle", "getErrorUserInfoCryptoCode", "setErrorUserInfoCryptoCode", "errorUserInfoCryptoCode", "", "getErrorUserInfoEngagementPresented", "()Ljava/lang/Boolean;", "setErrorUserInfoEngagementPresented", "(Ljava/lang/Boolean;)V", "errorUserInfoEngagementPresented", "getErrorUserInfoServerErrorCode", "setErrorUserInfoServerErrorCode", "errorUserInfoServerErrorCode", "getErrorUserInfoStatusCode", "setErrorUserInfoStatusCode", "errorUserInfoStatusCode", "getEventDestinations", "setEventDestinations", "eventDestinations", "getEventEndTime", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "setEventEndTime", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "eventEndTime", "getEventInlineInterruption", "setEventInlineInterruption", "eventInlineInterruption", "getEventParamEventType", "setEventParamEventType", "eventParamEventType", "getEventParamItemId", "setEventParamItemId", "eventParamItemId", "getEventParamProductType", "setEventParamProductType", "eventParamProductType", "getEventParamSource", "setEventParamSource", "eventParamSource", "getEventParamSuccess", "setEventParamSuccess", "eventParamSuccess", "getEventPlacement", "setEventPlacement", "eventPlacement", "getEventServiceType", "setEventServiceType", "eventServiceType", "getEventStartTime", "setEventStartTime", "eventStartTime", "getJsVersionMap", "setJsVersionMap", "jsVersionMap", "Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;", "getLogLevel", "()Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;", "setLogLevel", "(Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;)V", "logLevel", "Ljava/net/URL;", "getOriginatingURL", "()Ljava/net/URL;", "setOriginatingURL", "(Ljava/net/URL;)V", "originatingURL", "getReleaseVersion", "setReleaseVersion", "releaseVersion", "getSubsystem", "setSubsystem", "getUnderlyingErrorCode", "setUnderlyingErrorCode", "underlyingErrorCode", "getUnderlyingErrorDomain", "setUnderlyingErrorDomain", "underlyingErrorDomain", "getUnderlyingErrorMessage", "setUnderlyingErrorMessage", "underlyingErrorMessage", "getUnderlyingErrorTitle", "setUnderlyingErrorTitle", "underlyingErrorTitle", "getUnderlyingErrorUserInfoCryptoCode", "setUnderlyingErrorUserInfoCryptoCode", "underlyingErrorUserInfoCryptoCode", "getUnderlyingErrorUserInfoEngagementPresented", "setUnderlyingErrorUserInfoEngagementPresented", "underlyingErrorUserInfoEngagementPresented", "getUnderlyingErrorUserInfoServerErrorCode", "setUnderlyingErrorUserInfoServerErrorCode", "underlyingErrorUserInfoServerErrorCode", "getUnderlyingErrorUserInfoStatusCode", "setUnderlyingErrorUserInfoStatusCode", "underlyingErrorUserInfoStatusCode", "getUrl", "setUrl", "url", "Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;", "getLoggingEvent", "()Lcom/apple/mediaservices/amskit/bindings/MetricsLoggingEvent;", "loggingEvent", "MetricsLogLevel", "Subsystems", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MetricsLoggingEvent extends MetricsProvider.Event {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$MetricsLogLevel;", "", "nativeValue", "", "<init>", "(Ljava/lang/String;IB)V", "getNativeValue$AMSKit_fullRelease", "()B", "Debug", "Error", "Info", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum MetricsLogLevel {
        Debug((byte) 0),
        Error((byte) 1),
        Info((byte) 2);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final byte nativeValue;

        MetricsLogLevel(byte b10) {
            this.nativeValue = b10;
        }

        public static InterfaceC18961a<MetricsLogLevel> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getNativeValue$AMSKit_fullRelease, reason: from getter */
        public final byte getNativeValue() {
            return this.nativeValue;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsLoggingEvent$Subsystems;", "", "<init>", "()V", Subsystems.DynamicUI, "", Subsystems.Engagement, Subsystems.WebContainer, Subsystems.FPDI, "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Subsystems {
        public static final String DynamicUI = "DynamicUI";
        public static final String Engagement = "Engagement";
        public static final String FPDI = "FPDI";
        public static final Subsystems INSTANCE = new Subsystems();
        public static final String WebContainer = "WebContainer";

        private Subsystems() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MetricsLoggingEvent(EventUPtr.MetricsLoggingEventUPtr metricsLoggingEventUPtr) {
        super(metricsLoggingEventUPtr);
        C19981l.m26523e(metricsLoggingEventUPtr, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.EventUPtr<*>");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(MetricsLoggingEvent metricsLoggingEvent) {
        C19981l.m26525g(metricsLoggingEvent, "<this>");
        return Unit.f64582a;
    }

    private final com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent getLoggingEvent() {
        IMetricsProvider.Event event = get$AMSKit_fullRelease();
        C19981l.m26523e(event, "null cannot be cast to non-null type com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent");
        return (com.apple.mediaservices.amskit.bindings.MetricsLoggingEvent) event;
    }

    @InterfaceC8527d
    public final List<Pair<Chrono.TimePoint, AMSAnyMap>> getBreadcrumbs() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getCategory() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getClientApp() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getCurrentProcess() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEngagementEventType() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getErrorCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getErrorDomain() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getErrorMessage() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getErrorTitle() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getErrorUserInfoCryptoCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Boolean getErrorUserInfoEngagementPresented() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getErrorUserInfoServerErrorCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getErrorUserInfoStatusCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final List<String> getEventDestinations() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getEventEndTime() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Boolean getEventInlineInterruption() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEventParamEventType() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEventParamItemId() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEventParamProductType() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEventParamSource() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEventParamSuccess() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEventPlacement() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getEventServiceType() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Chrono.TimePoint getEventStartTime() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final List<String> getJsVersionMap() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final MetricsLogLevel getLogLevel() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final URL getOriginatingURL() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getReleaseVersion() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getSubsystem() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getUnderlyingErrorCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getUnderlyingErrorDomain() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getUnderlyingErrorMessage() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final String getUnderlyingErrorTitle() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getUnderlyingErrorUserInfoCryptoCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Boolean getUnderlyingErrorUserInfoEngagementPresented() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getUnderlyingErrorUserInfoServerErrorCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final Long getUnderlyingErrorUserInfoStatusCode() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public final URL getUrl() {
        throw new C8538o();
    }

    public final void setBreadcrumbs(List<Pair<Chrono.TimePoint, AMSAnyMap>> value) {
        C19981l.m26525g(value, "value");
        TimePointAnyMapPairVector timePointAnyMapPairVector = new TimePointAnyMapPairVector();
        if (value.isEmpty()) {
            getLoggingEvent().withBreadcrumbs(timePointAnyMapPairVector);
            return;
        }
        timePointAnyMapPairVector.reserve(value.size());
        for (Pair<Chrono.TimePoint, AMSAnyMap> pair : value) {
            timePointAnyMapPairVector.pushBack(new TimePointAnyMapPair(pair.getFirst(), pair.getSecond().getInternal()));
        }
        getLoggingEvent().withBreadcrumbs(timePointAnyMapPairVector);
    }

    public final void setCategory(String str) {
        getLoggingEvent().withCategory(str);
    }

    public final void setClientApp(String str) {
        getLoggingEvent().withClientApp(str);
    }

    public final void setCurrentProcess(String str) {
        getLoggingEvent().withCurrentProcess(str);
    }

    public final void setEngagementEventType(String str) {
        getLoggingEvent().withEngagementEventType(str);
    }

    public final void setErrorCode(Long l) {
        getLoggingEvent().withErrorCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setErrorDomain(String str) {
        getLoggingEvent().withErrorDomain(str);
    }

    public final void setErrorMessage(String str) {
        getLoggingEvent().withErrorMessage(str);
    }

    public final void setErrorTitle(String str) {
        getLoggingEvent().withErrorTitle(str);
    }

    public final void setErrorUserInfoCryptoCode(Long l) {
        getLoggingEvent().withErrorUserInfoCryptoCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setErrorUserInfoEngagementPresented(Boolean bool) {
        getLoggingEvent().withErrorUserInfoEngagementPresented(bool != null ? new boolean[]{bool.booleanValue()} : null);
    }

    public final void setErrorUserInfoServerErrorCode(Long l) {
        getLoggingEvent().withErrorUserInfoServerErrorCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setErrorUserInfoStatusCode(Long l) {
        getLoggingEvent().withErrorUserInfoStatusCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setEventDestinations(List<String> list) {
        StringVector stringVector;
        if (list != null) {
            stringVector = new StringVector();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                stringVector.push_back((String) it.next());
            }
        } else {
            stringVector = null;
        }
        getLoggingEvent().withEventDestinations(stringVector);
    }

    public final void setEventEndTime(Chrono.TimePoint timePoint) {
        getLoggingEvent().withEventEndTime(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setEventInlineInterruption(Boolean bool) {
        getLoggingEvent().withEventInlineInterruption(bool != null ? new boolean[]{bool.booleanValue()} : null);
    }

    public final void setEventParamEventType(String str) {
        getLoggingEvent().withEventParamEventType(str);
    }

    public final void setEventParamItemId(String str) {
        getLoggingEvent().withEventParamItemId(str);
    }

    public final void setEventParamProductType(String str) {
        getLoggingEvent().withEventParamProductType(str);
    }

    public final void setEventParamSource(String str) {
        getLoggingEvent().withEventParamSource(str);
    }

    public final void setEventParamSuccess(String str) {
        getLoggingEvent().withEventParamSuccess(str);
    }

    public final void setEventPlacement(String str) {
        getLoggingEvent().withEventPlacement(str);
    }

    public final void setEventServiceType(String str) {
        getLoggingEvent().withEventServiceType(str);
    }

    public final void setEventStartTime(Chrono.TimePoint timePoint) {
        getLoggingEvent().withEventStartTime(Chrono.TimePoint.INSTANCE.toOptional$AMSKit_fullRelease(timePoint));
    }

    public final void setJsVersionMap(List<String> list) {
        StringVector stringVector;
        if (list != null) {
            stringVector = new StringVector();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                stringVector.push_back((String) it.next());
            }
        } else {
            stringVector = null;
        }
        getLoggingEvent().withJSVersionMap(stringVector);
    }

    public final void setLogLevel(MetricsLogLevel metricsLogLevel) {
        if (metricsLogLevel != null) {
            getLoggingEvent().withLogLevel(metricsLogLevel.getNativeValue());
        }
    }

    public final void setOriginatingURL(URL url) {
        getLoggingEvent().withOriginatingURL(url != null ? AMSURLKt.toAMSURL(url) : null);
    }

    public final void setReleaseVersion(String str) {
        getLoggingEvent().withReleaseVersion(str);
    }

    public final void setSubsystem(String str) {
        getLoggingEvent().withSubsystem(str);
    }

    public final void setUnderlyingErrorCode(Long l) {
        getLoggingEvent().withUnderlyingErrorCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setUnderlyingErrorDomain(String str) {
        getLoggingEvent().withUnderlyingErrorDomain(str);
    }

    public final void setUnderlyingErrorMessage(String str) {
        getLoggingEvent().withUnderlyingErrorMessage(str);
    }

    public final void setUnderlyingErrorTitle(String str) {
        getLoggingEvent().withUnderlyingErrorTitle(str);
    }

    public final void setUnderlyingErrorUserInfoCryptoCode(Long l) {
        getLoggingEvent().withUnderlyingErrorUserInfoCryptoCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setUnderlyingErrorUserInfoEngagementPresented(Boolean bool) {
        getLoggingEvent().withUnderlyingErrorUserInfoEngagementPresented(bool != null ? new boolean[]{bool.booleanValue()} : null);
    }

    public final void setUnderlyingErrorUserInfoServerErrorCode(Long l) {
        getLoggingEvent().withUnderlyingErrorUserInfoServerErrorCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setUnderlyingErrorUserInfoStatusCode(Long l) {
        getLoggingEvent().withUnderlyingErrorUserInfoStatusCode(l != null ? new long[]{l.longValue()} : null);
    }

    public final void setUrl(URL url) {
        getLoggingEvent().withURL(url != null ? AMSURLKt.toAMSURL(url) : null);
    }

    public final void withError(Throwable throwable) {
        C19981l.m26525g(throwable, "throwable");
        getLoggingEvent().withError(Error.INSTANCE.exceptionToError(throwable));
    }

    public final void withJSVersions(AMSAnyMap jsVersions) {
        C19981l.m26525g(jsVersions, "jsVersions");
        getLoggingEvent().withJSVersions(jsVersions.getInternal());
    }

    public /* synthetic */ MetricsLoggingEvent(AMSKit aMSKit, AndroidBundleInfo androidBundleInfo, String str, String str2, InterfaceC21233l interfaceC21233l, int i10, C19976g c19976g) {
        this(aMSKit, androidBundleInfo, str, str2, (i10 & 16) != 0 ? new C2100c1(6) : interfaceC21233l);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MetricsLoggingEvent(AMSKit amsKit, AndroidBundleInfo bundleInfo, String subsystem, String category, InterfaceC21233l<? super MetricsLoggingEvent, Unit> block) {
        this(EventUPtr.MetricsLoggingEventUPtr.INSTANCE.make(amsKit, bundleInfo, subsystem, category));
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(subsystem, "subsystem");
        C19981l.m26525g(category, "category");
        C19981l.m26525g(block, "block");
        block.invoke(this);
    }
}
