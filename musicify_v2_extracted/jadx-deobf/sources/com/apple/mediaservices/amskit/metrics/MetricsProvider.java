package com.apple.mediaservices.amskit.metrics;

import ai.C8537n;
import ai.C8538o;
import ai.InterfaceC8527d;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.Chrono;
import com.apple.mediaservices.amskit.bindings.EventUPtr;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.IMetricsProvider;
import com.apple.mediaservices.amskit.bindings.MetricsProviderExtension;
import com.apple.mediaservices.amskit.bindings.MetricsVector;
import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import p089E1.C0951K;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0087@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000fJ\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0087@¢\u0006\u0002\u0010\u0013J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087@¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087@¢\u0006\u0002\u0010\u0019J\u0006\u0010\u001b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "nativeMetricsProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;", "getNativeMetricsProvider", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;", "postEvent", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "event", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postEvents", RadioStation.Relationship.EVENTS, "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueueEvent", "enqueueEvents", "flushQueuedEvents", com.apple.android.music.figarometrics.events.Event.TOPIC, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dropQueuedEvents", "cancel", "Event", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MetricsProvider {
    private final AMSKit amsKit;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 \u0087\u00012\u00020\u0001:\u0006\u0088\u0001\u0089\u0001\u0087\u0001B\u0017\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B7\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0004\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0014H\u0011¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020%¢\u0006\u0004\b#\u0010&J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020'¢\u0006\u0004\b#\u0010(J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010)J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020*¢\u0006\u0004\b#\u0010+J\u001d\u0010-\u001a\n ,*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b-\u0010.J\u000f\u00102\u001a\u00020/H\u0000¢\u0006\u0004\b0\u00101R\u001c\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b4\u00105R(\u0010:\u001a\u0004\u0018\u00010\b2\b\u00106\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00105\"\u0004\b8\u00109R$\u0010@\u001a\u00020;2\u0006\u00106\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010A\u001a\u00020!2\u0006\u00106\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010G\u001a\u00020!2\u0006\u00106\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010B\"\u0004\bF\u0010DR(\u0010M\u001a\u0004\u0018\u00010H2\b\u00106\u001a\u0004\u0018\u00010H8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010T\u001a\u00020N2\u0006\u0010O\u001a\u00020N8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010W\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u00105\"\u0004\bV\u00109R$\u0010Z\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u00105\"\u0004\bY\u00109R$\u0010]\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u00105\"\u0004\b\\\u00109R$\u0010`\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u00105\"\u0004\b_\u00109R$\u0010d\u001a\u00020/2\u0006\u00106\u001a\u00020/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u00101\"\u0004\bb\u0010cR$\u0010g\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u00105\"\u0004\bf\u00109R$\u0010j\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u00105\"\u0004\bi\u00109R$\u0010m\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u00105\"\u0004\bl\u00109R$\u0010p\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u00105\"\u0004\bo\u00109R$\u0010s\u001a\u00020/2\u0006\u00106\u001a\u00020/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u00101\"\u0004\br\u0010cR$\u0010v\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u00105\"\u0004\bu\u00109R$\u0010y\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u00105\"\u0004\bx\u00109R$\u0010~\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R)\u0010\u0084\u0001\u001a\u00020\u007f2\u0006\u00106\u001a\u00020\u007f8G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R&\u0010O\u001a\u00020N2\u0006\u00106\u001a\u00020N8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0085\u0001\u0010Q\"\u0005\b\u0086\u0001\u0010S¨\u0006\u008a\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "event", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "", com.apple.android.music.figarometrics.events.Event.TOPIC, "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lkotlin/Function1;", "", "block", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)V", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "get$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "get", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "takeValue$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "takeValue", "key", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "time", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;", "format", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;", "clampOption", "withTimePoint", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;)V", "", "obj", "withValue", "(Ljava/lang/String;Z)V", "", "(Ljava/lang/String;D)V", "", "(Ljava/lang/String;J)V", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V", "kotlin.jvm.PlatformType", "withoutValue", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getProperties$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getProperties", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "getTopic", "()Ljava/lang/String;", "value", "getType", "setType", "(Ljava/lang/String;)V", "type", "Ljava/util/UUID;", "getIdentifier", "()Ljava/util/UUID;", "setIdentifier", "(Ljava/util/UUID;)V", AMSStableIdentifier.COLUMN_IDENTIFIER, "isAnonymous", "()Z", "setAnonymous", "(Z)V", "getPreventSampling", "setPreventSampling", "preventSampling", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "getAccountIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "setAccountIdentity", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V", "accountIdentity", "", "version", "getBaseVersion", "()S", "setBaseVersion", "(S)V", "baseVersion", "getBundleIdentifier", "setBundleIdentifier", "bundleIdentifier", "getBundleVersion", "setBundleVersion", "bundleVersion", "getOperatingSystemBuildNumber", "setOperatingSystemBuildNumber", "operatingSystemBuildNumber", "getOperatingSystemName", "setOperatingSystemName", "operatingSystemName", "getPageDetails", "setPageDetails", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", com.apple.android.music.figarometrics.events.Event.PAGE_DETAILS, "getPageIdentifier", "setPageIdentifier", "pageIdentifier", "getPageType", "setPageType", com.apple.android.music.figarometrics.events.Event.PAGE_TYPE, "getCanaryIdentifier", "setCanaryIdentifier", "canaryIdentifier", "getClientIdentifier", "setClientIdentifier", "clientIdentifier", "getEngagementMetrics", "setEngagementMetrics", "engagementMetrics", "getPlatform", "setPlatform", "platform", "getPlatformVersion", "setPlatformVersion", "platformVersion", "getTimePoint", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "setTimePoint", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "timePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;", "getTimezoneOffset", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;", "setTimezoneOffset", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;)V", CarPlaybackEvent.KEY_TIMEZONE_OFFSET, "getVersion", "setVersion", "Companion", "MetricsTimeFormat", "ClampOption", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static class Event {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private EventUPtr<?> event;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;", "", "<init>", "(Ljava/lang/String;I)V", "DontClamp", "Clamp", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public enum ClampOption {
            DontClamp,
            Clamp;

            private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

            public static InterfaceC18961a<ClampOption> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;", "", "<init>", "()V", "TypeAccount", "", "getTypeAccount", "()Ljava/lang/String;", "TypeAppInstall", "getTypeAppInstall", "TypeClick", "getTypeClick", "TypeDialog", "getTypeDialog", "TypeEnter", "getTypeEnter", "TypeExit", "getTypeExit", "TypeImpressions", "getTypeImpressions", "TypeLoadURL", "getTypeLoadURL", "TypeLog", "getTypeLog", "TypeMedia", "getTypeMedia", "TypePage", "getTypePage", "TypePurchase", "getTypePurchase", "TypeSearch", "getTypeSearch", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final String getTypeAccount() {
                String strTypeAccount = IMetricsProvider.Event.TypeAccount();
                C19981l.m26524f(strTypeAccount, "TypeAccount(...)");
                return strTypeAccount;
            }

            public final String getTypeAppInstall() {
                String strTypeAppInstall = IMetricsProvider.Event.TypeAppInstall();
                C19981l.m26524f(strTypeAppInstall, "TypeAppInstall(...)");
                return strTypeAppInstall;
            }

            public final String getTypeClick() {
                String strTypeClick = IMetricsProvider.Event.TypeClick();
                C19981l.m26524f(strTypeClick, "TypeClick(...)");
                return strTypeClick;
            }

            public final String getTypeDialog() {
                String strTypeDialog = IMetricsProvider.Event.TypeDialog();
                C19981l.m26524f(strTypeDialog, "TypeDialog(...)");
                return strTypeDialog;
            }

            public final String getTypeEnter() {
                String strTypeEnter = IMetricsProvider.Event.TypeEnter();
                C19981l.m26524f(strTypeEnter, "TypeEnter(...)");
                return strTypeEnter;
            }

            public final String getTypeExit() {
                String strTypeExit = IMetricsProvider.Event.TypeExit();
                C19981l.m26524f(strTypeExit, "TypeExit(...)");
                return strTypeExit;
            }

            public final String getTypeImpressions() {
                String strTypeImpressions = IMetricsProvider.Event.TypeImpressions();
                C19981l.m26524f(strTypeImpressions, "TypeImpressions(...)");
                return strTypeImpressions;
            }

            public final String getTypeLoadURL() {
                String strTypeLoadURL = IMetricsProvider.Event.TypeLoadURL();
                C19981l.m26524f(strTypeLoadURL, "TypeLoadURL(...)");
                return strTypeLoadURL;
            }

            public final String getTypeLog() {
                String strTypeLog = IMetricsProvider.Event.TypeLog();
                C19981l.m26524f(strTypeLog, "TypeLog(...)");
                return strTypeLog;
            }

            public final String getTypeMedia() {
                String strTypeMedia = IMetricsProvider.Event.TypeMedia();
                C19981l.m26524f(strTypeMedia, "TypeMedia(...)");
                return strTypeMedia;
            }

            public final String getTypePage() {
                String strTypePage = IMetricsProvider.Event.TypePage();
                C19981l.m26524f(strTypePage, "TypePage(...)");
                return strTypePage;
            }

            public final String getTypePurchase() {
                String strTypePurchase = IMetricsProvider.Event.TypePurchase();
                C19981l.m26524f(strTypePurchase, "TypePurchase(...)");
                return strTypePurchase;
            }

            public final String getTypeSearch() {
                String strTypeSearch = IMetricsProvider.Event.TypeSearch();
                C19981l.m26524f(strTypeSearch, "TypeSearch(...)");
                return strTypeSearch;
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;", "", "<init>", "(Ljava/lang/String;I)V", "EpochMilliseconds", "EpochSeconds", "ISO8601String", "RFC5322String", "RFC7231String", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public enum MetricsTimeFormat {
            EpochMilliseconds,
            EpochSeconds,
            ISO8601String,
            RFC5322String,
            RFC7231String;

            private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

            public static InterfaceC18961a<MetricsTimeFormat> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[MetricsTimeFormat.values().length];
                try {
                    iArr[MetricsTimeFormat.EpochMilliseconds.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MetricsTimeFormat.EpochSeconds.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MetricsTimeFormat.ISO8601String.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MetricsTimeFormat.RFC5322String.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[MetricsTimeFormat.RFC7231String.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[ClampOption.values().length];
                try {
                    iArr2[ClampOption.DontClamp.ordinal()] = 1;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[ClampOption.Clamp.ordinal()] = 2;
                } catch (NoSuchFieldError unused7) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public Event(EventUPtr<?> eventUPtr) {
            this.event = eventUPtr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(Event event) {
            C19981l.m26525g(event, "<this>");
            return Unit.f64582a;
        }

        public static /* synthetic */ void withTimePoint$default(Event event, String str, Chrono.TimePoint timePoint, MetricsTimeFormat metricsTimeFormat, ClampOption clampOption, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withTimePoint");
            }
            if ((i10 & 4) != 0) {
                metricsTimeFormat = MetricsTimeFormat.EpochMilliseconds;
            }
            if ((i10 & 8) != 0) {
                clampOption = ClampOption.DontClamp;
            }
            event.withTimePoint(str, timePoint, metricsTimeFormat, clampOption);
        }

        public final IMetricsProvider.Event get$AMSKit_fullRelease() {
            IMetricsProvider.Event event;
            EventUPtr<?> eventUPtr = this.event;
            if (eventUPtr == null || (event = eventUPtr.getInternal()) == null) {
                throw new MetricAlreadyUsedException();
            }
            return event;
        }

        public final AccountIdentity getAccountIdentity() {
            AccountIdentityImpl accountIdentity = get$AMSKit_fullRelease().getAccountIdentity();
            C19981l.m26524f(accountIdentity, "getAccountIdentity(...)");
            return new AccountIdentity(new AccountIdentityImpl(accountIdentity));
        }

        @InterfaceC8527d
        public final short getBaseVersion() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getBundleIdentifier() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getBundleVersion() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getCanaryIdentifier() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getClientIdentifier() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final AMSAnyMap getEngagementMetrics() {
            throw new C8538o();
        }

        public final UUID getIdentifier() {
            UUID uuidFromString = UUID.fromString(BytePointerUtilsKt.stringOrEmpty(get$AMSKit_fullRelease().getIdentifier()));
            C19981l.m26524f(uuidFromString, "let(...)");
            return uuidFromString;
        }

        @InterfaceC8527d
        public final String getOperatingSystemBuildNumber() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getOperatingSystemName() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final AMSAnyMap getPageDetails() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getPageIdentifier() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getPageType() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getPlatform() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final String getPlatformVersion() {
            throw new C8538o();
        }

        public final boolean getPreventSampling() {
            return get$AMSKit_fullRelease().getPreventSampling();
        }

        public final AMSAnyMap getProperties$AMSKit_fullRelease() {
            return get$AMSKit_fullRelease().getProperties().wrap();
        }

        @InterfaceC8527d
        public final Chrono.TimePoint getTimePoint() {
            throw new C8538o();
        }

        @InterfaceC8527d
        public final Chrono.Minutes getTimezoneOffset() {
            throw new C8538o();
        }

        public final String getTopic() {
            return BytePointerUtilsKt.stringOrEmpty(get$AMSKit_fullRelease().getTopic());
        }

        public final String getType() {
            BytePointer type = get$AMSKit_fullRelease().getType();
            if (type != null) {
                return type.getString();
            }
            return null;
        }

        @InterfaceC8527d
        public final short getVersion() {
            throw new C8538o();
        }

        public final boolean isAnonymous() {
            return get$AMSKit_fullRelease().isAnonymous();
        }

        public final void setAccountIdentity(AccountIdentity accountIdentity) {
            get$AMSKit_fullRelease().withAccountIdentity(accountIdentity != null ? accountIdentity.getNative() : null);
        }

        public final void setAnonymous(boolean z10) {
            get$AMSKit_fullRelease().withIsAnonymous(z10);
        }

        public final void setBaseVersion(short s10) {
            get$AMSKit_fullRelease().withBaseVersion(s10);
        }

        public final void setBundleIdentifier(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withBundleIdentifier(value);
        }

        public final void setBundleVersion(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withBundleVersion(value);
        }

        public final void setCanaryIdentifier(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withCanaryIdentifier(value);
        }

        public final void setClientIdentifier(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withClientIdentifier(value);
        }

        public final void setEngagementMetrics(AMSAnyMap value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withEngagementMetrics(value.getInternal());
        }

        public final void setIdentifier(UUID value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withIdentifier(new com.apple.mediaservices.amskit.bindings.UUID(value));
        }

        public final void setOperatingSystemBuildNumber(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withOperatingSystemBuildNumber(value);
        }

        public final void setOperatingSystemName(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withOperatingSystemName(value);
        }

        public final void setPageDetails(AMSAnyMap value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withPageDetails(value.getInternal());
        }

        public final void setPageIdentifier(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withPageIdentifier(value);
        }

        public final void setPageType(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withPageType(value);
        }

        public final void setPlatform(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withPlatform(value);
        }

        public final void setPlatformVersion(String value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withPlatformVersion(value);
        }

        public final void setPreventSampling(boolean z10) {
            get$AMSKit_fullRelease().withPreventSampling(z10);
        }

        public final void setTimePoint(Chrono.TimePoint value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withTimePoint(value);
        }

        public final void setTimezoneOffset(Chrono.Minutes value) {
            C19981l.m26525g(value, "value");
            get$AMSKit_fullRelease().withTimezoneOffset(value);
        }

        public final void setType(String str) {
            get$AMSKit_fullRelease().withType(str);
        }

        public final void setVersion(short s10) {
            get$AMSKit_fullRelease().withVersion(s10);
        }

        public Expected<EventUPtr<?>> takeValue$AMSKit_fullRelease() {
            EventUPtr<?> eventUPtr = this.event;
            if (eventUPtr == null) {
                return Expected.INSTANCE.failure(new MetricAlreadyUsedException());
            }
            this.event = null;
            return Expected.INSTANCE.success(eventUPtr);
        }

        public final void withTimePoint(String key, Chrono.TimePoint time, MetricsTimeFormat format, ClampOption clampOption) {
            byte b10;
            C19981l.m26525g(key, "key");
            C19981l.m26525g(time, "time");
            C19981l.m26525g(format, "format");
            C19981l.m26525g(clampOption, "clampOption");
            int i10 = WhenMappings.$EnumSwitchMapping$0[format.ordinal()];
            byte b11 = 0;
            if (i10 == 1) {
                b10 = 0;
            } else if (i10 != 2) {
                b10 = 3;
                if (i10 == 3) {
                    b10 = 2;
                } else if (i10 != 4) {
                    if (i10 != 5) {
                        throw new C8537n();
                    }
                    b10 = 4;
                }
            } else {
                b10 = 1;
            }
            int i11 = WhenMappings.$EnumSwitchMapping$1[clampOption.ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new C8537n();
                }
                b11 = 1;
            }
            get$AMSKit_fullRelease().withTimePoint(key, time, b10, b11);
        }

        public final void withValue(String key, boolean obj) {
            C19981l.m26525g(key, "key");
            MetricsProviderExtension.withValue(get$AMSKit_fullRelease(), key, obj);
        }

        public final IMetricsProvider.Event withoutValue(String key) {
            C19981l.m26525g(key, "key");
            return get$AMSKit_fullRelease().withoutValue(key);
        }

        public /* synthetic */ Event(AMSKit aMSKit, String str, AndroidBundleInfo androidBundleInfo, InterfaceC21233l interfaceC21233l, int i10, C19976g c19976g) {
            this(aMSKit, str, androidBundleInfo, (i10 & 8) != 0 ? new C0951K(7) : interfaceC21233l);
        }

        public final void withValue(String key, double obj) {
            C19981l.m26525g(key, "key");
            MetricsProviderExtension.withValue(get$AMSKit_fullRelease(), key, obj);
        }

        public final void withValue(String key, long obj) {
            C19981l.m26525g(key, "key");
            MetricsProviderExtension.withValue(get$AMSKit_fullRelease(), key, obj);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Event(AMSKit amsKit, String topic, AndroidBundleInfo bundleInfo, InterfaceC21233l<? super Event, Unit> block) {
            this(EventUPtr.GenericEventUPtr.INSTANCE.make$AMSKit_fullRelease(amsKit, topic, BundleInfoWrapper.INSTANCE.invoke(bundleInfo)));
            C19981l.m26525g(amsKit, "amsKit");
            C19981l.m26525g(topic, "topic");
            C19981l.m26525g(bundleInfo, "bundleInfo");
            C19981l.m26525g(block, "block");
            block.invoke(this);
        }

        public final void withValue(String key, String obj) {
            C19981l.m26525g(key, "key");
            C19981l.m26525g(obj, "obj");
            MetricsProviderExtension.withValue(get$AMSKit_fullRelease(), key, obj);
        }

        public final void withValue(String key, AMSAny obj) {
            C19981l.m26525g(key, "key");
            C19981l.m26525g(obj, "obj");
            MetricsProviderExtension.withValue(get$AMSKit_fullRelease(), key, obj.getInternal());
        }
    }

    public MetricsProvider(AMSKit amsKit) {
        C19981l.m26525g(amsKit, "amsKit");
        this.amsKit = amsKit;
    }

    public static /* synthetic */ Object dropQueuedEvents$default(MetricsProvider metricsProvider, String str, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return metricsProvider.dropQueuedEvents(str, continuation);
    }

    public static /* synthetic */ Object flushQueuedEvents$default(MetricsProvider metricsProvider, String str, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        return metricsProvider.flushQueuedEvents(str, continuation);
    }

    private final IMetricsProvider getNativeMetricsProvider() {
        IMetricsProvider nativeMetricsProvider$AMSKit_fullRelease = this.amsKit.getNativeMetricsProvider$AMSKit_fullRelease();
        C19981l.m26524f(nativeMetricsProvider$AMSKit_fullRelease, "<get-nativeMetricsProvider>(...)");
        return nativeMetricsProvider$AMSKit_fullRelease;
    }

    public final void cancel() {
        getNativeMetricsProvider().cancel();
    }

    public final Object dropQueuedEvents(String str, Continuation<? super Expected<Unit>> continuation) {
        if (str == null) {
            Object objAwait = getNativeMetricsProvider().dropQueuedEvents().await(getNativeMetricsProvider(), continuation);
            return objAwait == EnumC18475a.COROUTINE_SUSPENDED ? objAwait : (Expected) objAwait;
        }
        Object objAwait2 = getNativeMetricsProvider().dropQueuedEvents(str).await(getNativeMetricsProvider(), continuation);
        return objAwait2 == EnumC18475a.COROUTINE_SUSPENDED ? objAwait2 : (Expected) objAwait2;
    }

    public final Object enqueueEvent(Event event, Continuation<? super Expected<Unit>> continuation) {
        Expected<EventUPtr<?>> expectedTakeValue$AMSKit_fullRelease = event.takeValue$AMSKit_fullRelease();
        if (expectedTakeValue$AMSKit_fullRelease instanceof Expected.Success) {
            return getNativeMetricsProvider().enqueueEvent((EventUPtr) ((Expected.Success) expectedTakeValue$AMSKit_fullRelease).getValue()).await(getNativeMetricsProvider(), continuation);
        }
        if (!(expectedTakeValue$AMSKit_fullRelease instanceof Expected.Failure)) {
            throw new C8537n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) expectedTakeValue$AMSKit_fullRelease).getException());
    }

    public final Object enqueueEvents(List<? extends Event> list, Continuation<? super Expected<Unit>> continuation) {
        Expected cppVector = MetricsProviderKt.toCppVector(list);
        if (cppVector instanceof Expected.Success) {
            return getNativeMetricsProvider().enqueueEvents((MetricsVector) ((Expected.Success) cppVector).getValue()).await(getNativeMetricsProvider(), continuation);
        }
        if (!(cppVector instanceof Expected.Failure)) {
            throw new C8537n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) cppVector).getException());
    }

    public final Object flushQueuedEvents(String str, Continuation<? super Expected<Unit>> continuation) {
        if (str == null) {
            Object objAwait = getNativeMetricsProvider().flushQueuedEvents().await(getNativeMetricsProvider(), continuation);
            return objAwait == EnumC18475a.COROUTINE_SUSPENDED ? objAwait : (Expected) objAwait;
        }
        Object objAwait2 = getNativeMetricsProvider().flushQueuedEvents(str).await(getNativeMetricsProvider(), continuation);
        return objAwait2 == EnumC18475a.COROUTINE_SUSPENDED ? objAwait2 : (Expected) objAwait2;
    }

    public final Object postEvent(Event event, Continuation<? super Expected<Unit>> continuation) {
        Expected<EventUPtr<?>> expectedTakeValue$AMSKit_fullRelease = event.takeValue$AMSKit_fullRelease();
        if (!(expectedTakeValue$AMSKit_fullRelease instanceof Expected.Success)) {
            if (expectedTakeValue$AMSKit_fullRelease instanceof Expected.Failure) {
                return Expected.INSTANCE.failure(((Expected.Failure) expectedTakeValue$AMSKit_fullRelease).getException());
            }
            throw new C8537n();
        }
        EventUPtr eventUPtr = (EventUPtr) ((Expected.Success) expectedTakeValue$AMSKit_fullRelease).getValue();
        IMetricsProvider nativeMetricsProvider = getNativeMetricsProvider();
        Object objAwait = nativeMetricsProvider.postEvent(eventUPtr).await(nativeMetricsProvider, continuation);
        return objAwait == EnumC18475a.COROUTINE_SUSPENDED ? objAwait : (Expected) objAwait;
    }

    public final Object postEvents(List<? extends Event> list, Continuation<? super Expected<Unit>> continuation) {
        Expected cppVector = MetricsProviderKt.toCppVector(list);
        if (cppVector instanceof Expected.Success) {
            return getNativeMetricsProvider().postEvents((MetricsVector) ((Expected.Success) cppVector).getValue()).await(getNativeMetricsProvider(), continuation);
        }
        if (!(cppVector instanceof Expected.Failure)) {
            throw new C8537n();
        }
        return Expected.INSTANCE.failure(((Expected.Failure) cppVector).getException());
    }
}
