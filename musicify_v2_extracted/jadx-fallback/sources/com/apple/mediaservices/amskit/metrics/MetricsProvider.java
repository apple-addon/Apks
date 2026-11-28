package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0087@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0087@¢\u0006\u0002\u0010\u000fJ\"\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0087@¢\u0006\u0002\u0010\u0013J \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087@¢\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087@¢\u0006\u0002\u0010\u0019J\u0006\u0010\u001b\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider;", "", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "nativeMetricsProvider", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;", "getNativeMetricsProvider", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider;", "postEvent", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "event", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "(Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "postEvents", "events", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueueEvent", "enqueueEvents", "flushQueuedEvents", "topic", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dropQueuedEvents", "cancel", "Event", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsProvider {
    private final com.apple.mediaservices.amskit.AMSKit amsKit;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 \u0087\u00012\u00020\u0001:\u0006\u0088\u0001\u0089\u0001\u0087\u0001B\u0017\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B7\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0004\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0014H\u0011¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020%¢\u0006\u0004\b#\u0010&J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020'¢\u0006\u0004\b#\u0010(J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010)J\u001d\u0010#\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\"\u001a\u00020*¢\u0006\u0004\b#\u0010+J\u001d\u0010-\u001a\n ,*\u0004\u0018\u00010\u00100\u00102\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b-\u0010.J\u000f\u00102\u001a\u00020/H\u0000¢\u0006\u0004\b0\u00101R\u001c\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0011\u0010\t\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b4\u00105R(\u0010:\u001a\u0004\u0018\u00010\b2\b\u00106\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b7\u00105\"\u0004\b8\u00109R$\u0010@\u001a\u00020;2\u0006\u00106\u001a\u00020;8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010A\u001a\u00020!2\u0006\u00106\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010G\u001a\u00020!2\u0006\u00106\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010B\"\u0004\bF\u0010DR(\u0010M\u001a\u0004\u0018\u00010H2\b\u00106\u001a\u0004\u0018\u00010H8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010T\u001a\u00020N2\u0006\u0010O\u001a\u00020N8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010W\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bU\u00105\"\u0004\bV\u00109R$\u0010Z\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u00105\"\u0004\bY\u00109R$\u0010]\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u00105\"\u0004\b\\\u00109R$\u0010`\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u00105\"\u0004\b_\u00109R$\u0010d\u001a\u00020/2\u0006\u00106\u001a\u00020/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u00101\"\u0004\bb\u0010cR$\u0010g\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\be\u00105\"\u0004\bf\u00109R$\u0010j\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u00105\"\u0004\bi\u00109R$\u0010m\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u00105\"\u0004\bl\u00109R$\u0010p\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bn\u00105\"\u0004\bo\u00109R$\u0010s\u001a\u00020/2\u0006\u00106\u001a\u00020/8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bq\u00101\"\u0004\br\u0010cR$\u0010v\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bt\u00105\"\u0004\bu\u00109R$\u0010y\u001a\u00020\b2\u0006\u00106\u001a\u00020\b8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u00105\"\u0004\bx\u00109R$\u0010~\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u00198G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R)\u0010\u0084\u0001\u001a\u00020\u007f2\u0006\u00106\u001a\u00020\u007f8G@FX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R&\u0010O\u001a\u00020N2\u0006\u00106\u001a\u00020N8G@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0085\u0001\u0010Q\"\u0005\b\u0086\u0001\u0010S¨\u0006\u008a\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event;", "", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "event", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EventUPtr;)V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "", "topic", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lkotlin/Function1;", "", "block", "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)V", "Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "get$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "get", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "takeValue$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/Expected;", "takeValue", "key", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "time", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;", "format", "Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;", "clampOption", "withTimePoint", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;)V", "", "obj", "withValue", "(Ljava/lang/String;Z)V", "", "(Ljava/lang/String;D)V", "", "(Ljava/lang/String;J)V", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAny;)V", "kotlin.jvm.PlatformType", "withoutValue", "(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IMetricsProvider$Event;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getProperties$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getProperties", "Lcom/apple/mediaservices/amskit/bindings/EventUPtr;", "getTopic", "()Ljava/lang/String;", "value", "getType", "setType", "(Ljava/lang/String;)V", "type", "Ljava/util/UUID;", "getIdentifier", "()Ljava/util/UUID;", "setIdentifier", "(Ljava/util/UUID;)V", "identifier", "isAnonymous", "()Z", "setAnonymous", "(Z)V", "getPreventSampling", "setPreventSampling", "preventSampling", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "getAccountIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "setAccountIdentity", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V", "accountIdentity", "", "version", "getBaseVersion", "()S", "setBaseVersion", "(S)V", "baseVersion", "getBundleIdentifier", "setBundleIdentifier", "bundleIdentifier", "getBundleVersion", "setBundleVersion", "bundleVersion", "getOperatingSystemBuildNumber", "setOperatingSystemBuildNumber", "operatingSystemBuildNumber", "getOperatingSystemName", "setOperatingSystemName", "operatingSystemName", "getPageDetails", "setPageDetails", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "pageDetails", "getPageIdentifier", "setPageIdentifier", "pageIdentifier", "getPageType", "setPageType", "pageType", "getCanaryIdentifier", "setCanaryIdentifier", "canaryIdentifier", "getClientIdentifier", "setClientIdentifier", "clientIdentifier", "getEngagementMetrics", "setEngagementMetrics", "engagementMetrics", "getPlatform", "setPlatform", "platform", "getPlatformVersion", "setPlatformVersion", "platformVersion", "getTimePoint", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "setTimePoint", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;)V", "timePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;", "getTimezoneOffset", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;", "setTimezoneOffset", "(Lcom/apple/mediaservices/amskit/bindings/Chrono$Minutes;)V", "timezoneOffset", "getVersion", "setVersion", "Companion", "MetricsTimeFormat", "ClampOption", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class Event {
        public static final com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.Companion Companion = null;
        private com.apple.mediaservices.amskit.bindings.EventUPtr<?> event;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$ClampOption;", "", "<init>", "(Ljava/lang/String;I)V", "DontClamp", "Clamp", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final enum ClampOption extends java.lang.Enum<com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption[] $VALUES = null;
            public static final com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption Clamp = null;
            public static final com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption DontClamp = null;

            private static final /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption[] $values() {
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.DontClamp
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption r1 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.Clamp
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption[] r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption[]{r0, r1}
                    return r0
            }

            static {
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption
                    java.lang.String r1 = "DontClamp"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.DontClamp = r0
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption
                    java.lang.String r1 = "Clamp"
                    r2 = 1
                    r0.<init>(r1, r2)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.Clamp = r0
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption[] r0 = $values()
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.$ENTRIES = r0
                    return
            }

            private ClampOption(java.lang.String r1, int r2) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    return
            }

            public static p169hi.a<com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption> getEntries() {
                    hi.a r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.$ENTRIES
                    return r0
            }

            public static com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption> r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption r1 = (com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption) r1
                    return r1
            }

            public static com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption[] values() {
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption[] r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption[] r0 = (com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption[]) r0
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$Companion;", "", "<init>", "()V", "TypeAccount", "", "getTypeAccount", "()Ljava/lang/String;", "TypeAppInstall", "getTypeAppInstall", "TypeClick", "getTypeClick", "TypeDialog", "getTypeDialog", "TypeEnter", "getTypeEnter", "TypeExit", "getTypeExit", "TypeImpressions", "getTypeImpressions", "TypeLoadURL", "getTypeLoadURL", "TypeLog", "getTypeLog", "TypeMedia", "getTypeMedia", "TypePage", "getTypePage", "TypePurchase", "getTypePurchase", "TypeSearch", "getTypeSearch", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final java.lang.String getTypeAccount() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeAccount()
                    java.lang.String r0 = "TypeAccount(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeAppInstall() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeAppInstall()
                    java.lang.String r0 = "TypeAppInstall(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeClick() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeClick()
                    java.lang.String r0 = "TypeClick(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeDialog() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeDialog()
                    java.lang.String r0 = "TypeDialog(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeEnter() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeEnter()
                    java.lang.String r0 = "TypeEnter(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeExit() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeExit()
                    java.lang.String r0 = "TypeExit(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeImpressions() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeImpressions()
                    java.lang.String r0 = "TypeImpressions(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeLoadURL() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeLoadURL()
                    java.lang.String r0 = "TypeLoadURL(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeLog() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeLog()
                    java.lang.String r0 = "TypeLog(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeMedia() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeMedia()
                    java.lang.String r0 = "TypeMedia(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypePage() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypePage()
                    java.lang.String r0 = "TypePage(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypePurchase() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypePurchase()
                    java.lang.String r0 = "TypePurchase(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }

            public final java.lang.String getTypeSearch() {
                    r1 = this;
                    java.lang.String r1 = com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event.TypeSearch()
                    java.lang.String r0 = "TypeSearch(...)"
                    kotlin.jvm.internal.l.f(r1, r0)
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsProvider$Event$MetricsTimeFormat;", "", "<init>", "(Ljava/lang/String;I)V", "EpochMilliseconds", "EpochSeconds", "ISO8601String", "RFC5322String", "RFC7231String", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final enum MetricsTimeFormat extends java.lang.Enum<com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat[] $VALUES = null;
            public static final com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat EpochMilliseconds = null;
            public static final com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat EpochSeconds = null;
            public static final com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat ISO8601String = null;
            public static final com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat RFC5322String = null;
            public static final com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat RFC7231String = null;

            private static final /* synthetic */ com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat[] $values() {
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.EpochMilliseconds
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r1 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.EpochSeconds
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r2 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.ISO8601String
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r3 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.RFC5322String
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r4 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.RFC7231String
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat[] r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat[]{r0, r1, r2, r3, r4}
                    return r0
            }

            static {
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat
                    java.lang.String r1 = "EpochMilliseconds"
                    r2 = 0
                    r0.<init>(r1, r2)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.EpochMilliseconds = r0
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat
                    java.lang.String r1 = "EpochSeconds"
                    r2 = 1
                    r0.<init>(r1, r2)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.EpochSeconds = r0
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat
                    java.lang.String r1 = "ISO8601String"
                    r2 = 2
                    r0.<init>(r1, r2)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.ISO8601String = r0
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat
                    java.lang.String r1 = "RFC5322String"
                    r2 = 3
                    r0.<init>(r1, r2)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.RFC5322String = r0
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat
                    java.lang.String r1 = "RFC7231String"
                    r2 = 4
                    r0.<init>(r1, r2)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.RFC7231String = r0
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat[] r0 = $values()
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.$ENTRIES = r0
                    return
            }

            private MetricsTimeFormat(java.lang.String r1, int r2) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    return
            }

            public static p169hi.a<com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat> getEntries() {
                    hi.a r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.$ENTRIES
                    return r0
            }

            public static com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat> r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r1 = (com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat) r1
                    return r1
            }

            public static com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat[] values() {
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat[] r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat[] r0 = (com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat[]) r0
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

            static {
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat[] r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    r1 = 1
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r2 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.EpochMilliseconds     // Catch: java.lang.NoSuchFieldError -> L10
                    int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    r2 = 2
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r3 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.EpochSeconds     // Catch: java.lang.NoSuchFieldError -> L19
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r3 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.ISO8601String     // Catch: java.lang.NoSuchFieldError -> L22
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r4 = 3
                    r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r3 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.RFC5322String     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r4 = 4
                    r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r3 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.RFC7231String     // Catch: java.lang.NoSuchFieldError -> L34
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r4 = 5
                    r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.WhenMappings.$EnumSwitchMapping$0 = r0
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption[] r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption r3 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.DontClamp     // Catch: java.lang.NoSuchFieldError -> L45
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L45
                    r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L45
                L45:
                    com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption r1 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.Clamp     // Catch: java.lang.NoSuchFieldError -> L4d
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4d
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4d
                L4d:
                    com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.WhenMappings.$EnumSwitchMapping$1 = r0
                    return
            }
        }

        static {
                com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$Companion r0 = new com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.Companion = r0
                return
        }

        public Event(com.apple.mediaservices.amskit.AMSKit r3, java.lang.String r4, com.apple.mediaservices.amskit.AndroidBundleInfo r5, p308oi.l<? super com.apple.mediaservices.amskit.metrics.MetricsProvider.Event, kotlin.Unit> r6) {
                r2 = this;
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "topic"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "bundleInfo"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "block"
                kotlin.jvm.internal.l.g(r6, r0)
                com.apple.mediaservices.amskit.bindings.EventUPtr$GenericEventUPtr$Companion r0 = com.apple.mediaservices.amskit.bindings.EventUPtr.GenericEventUPtr.Companion
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5 = r1.invoke(r5)
                com.apple.mediaservices.amskit.bindings.EventUPtr r3 = r0.make$AMSKit_fullRelease(r3, r4, r5)
                r2.<init>(r3)
                r6.invoke(r2)
                return
        }

        public /* synthetic */ Event(com.apple.mediaservices.amskit.AMSKit r1, java.lang.String r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, p308oi.l r4, int r5, kotlin.jvm.internal.C5263g r6) {
                r0 = this;
                r5 = r5 & 8
                if (r5 == 0) goto La
                E1.K r4 = new E1.K
                r5 = 7
                r4.<init>(r5)
            La:
                r0.<init>(r1, r2, r3, r4)
                return
        }

        public Event(com.apple.mediaservices.amskit.bindings.EventUPtr<?> r1) {
                r0 = this;
                r0.<init>()
                r0.event = r1
                return
        }

        private static final kotlin.Unit _init_$lambda$0(com.apple.mediaservices.amskit.metrics.MetricsProvider.Event r1) {
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.l.g(r1, r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }

        public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amskit.metrics.MetricsProvider.Event r0) {
                kotlin.Unit r0 = _init_$lambda$0(r0)
                return r0
        }

        public static /* synthetic */ void withTimePoint$default(com.apple.mediaservices.amskit.metrics.MetricsProvider.Event r0, java.lang.String r1, com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2, com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat r3, com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption r4, int r5, java.lang.Object r6) {
                if (r6 != 0) goto L12
                r6 = r5 & 4
                if (r6 == 0) goto L8
                com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$MetricsTimeFormat r3 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat.EpochMilliseconds
            L8:
                r5 = r5 & 8
                if (r5 == 0) goto Le
                com.apple.mediaservices.amskit.metrics.MetricsProvider$Event$ClampOption r4 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption.DontClamp
            Le:
                r0.withTimePoint(r1, r2, r3, r4)
                return
            L12:
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Super calls with default arguments not supported in this target, function: withTimePoint"
                r0.<init>(r1)
                throw r0
        }

        public final com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event get$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EventUPtr<?> r0 = r0.event
                if (r0 == 0) goto Lb
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get()
                if (r0 == 0) goto Lb
                return r0
            Lb:
                com.apple.mediaservices.amskit.metrics.MetricAlreadyUsedException r0 = new com.apple.mediaservices.amskit.metrics.MetricAlreadyUsedException
                r0.<init>()
                throw r0
        }

        public final com.apple.mediaservices.amskit.accounts.AccountIdentity getAccountIdentity() {
                r3 = this;
                com.apple.mediaservices.amskit.accounts.AccountIdentity r0 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1 = new com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r3 = r3.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3 = r3.getAccountIdentity()
                java.lang.String r2 = "getAccountIdentity(...)"
                kotlin.jvm.internal.l.f(r3, r2)
                r1.<init>(r3)
                r0.<init>(r1)
                return r0
        }

        @p020ai.InterfaceC2824d
        public final short getBaseVersion() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getBundleIdentifier() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getBundleVersion() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getCanaryIdentifier() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getClientIdentifier() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getEngagementMetrics() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final java.util.UUID getIdentifier() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                org.bytedeco.javacpp.BytePointer r1 = r1.getIdentifier()
                java.lang.String r1 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r1)
                java.util.UUID r1 = java.util.UUID.fromString(r1)
                java.lang.String r0 = "let(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getOperatingSystemBuildNumber() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getOperatingSystemName() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getPageDetails() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getPageIdentifier() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getPageType() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getPlatform() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getPlatformVersion() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final boolean getPreventSampling() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                boolean r0 = r0.getPreventSampling()
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getProperties$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.getProperties()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
                return r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getTimePoint() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.bindings.Chrono.Minutes getTimezoneOffset() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final java.lang.String getTopic() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                org.bytedeco.javacpp.BytePointer r0 = r0.getTopic()
                java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
                return r0
        }

        public final java.lang.String getType() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                org.bytedeco.javacpp.BytePointer r0 = r0.getType()
                if (r0 == 0) goto Lf
                java.lang.String r0 = r0.getString()
                return r0
            Lf:
                r0 = 0
                return r0
        }

        @p020ai.InterfaceC2824d
        public final short getVersion() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final boolean isAnonymous() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                boolean r0 = r0.isAnonymous()
                return r0
        }

        public final void setAccountIdentity(com.apple.mediaservices.amskit.accounts.AccountIdentity r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                if (r1 == 0) goto Lb
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1 = r1.getNative$AMSKit_fullRelease()
                goto Lc
            Lb:
                r1 = 0
            Lc:
                r0.withAccountIdentity(r1)
                return
        }

        public final void setAnonymous(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                r0.withIsAnonymous(r1)
                return
        }

        public final void setBaseVersion(short r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                r0.withBaseVersion(r1)
                return
        }

        public final void setBundleIdentifier(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withBundleIdentifier(r2)
                return
        }

        public final void setBundleVersion(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withBundleVersion(r2)
                return
        }

        public final void setCanaryIdentifier(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withCanaryIdentifier(r2)
                return
        }

        public final void setClientIdentifier(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withClientIdentifier(r2)
                return
        }

        public final void setEngagementMetrics(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withEngagementMetrics(r2)
                return
        }

        public final void setIdentifier(java.util.UUID r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.UUID r0 = new com.apple.mediaservices.amskit.bindings.UUID
                r0.<init>(r2)
                r1.withIdentifier(r0)
                return
        }

        public final void setOperatingSystemBuildNumber(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withOperatingSystemBuildNumber(r2)
                return
        }

        public final void setOperatingSystemName(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withOperatingSystemName(r2)
                return
        }

        public final void setPageDetails(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2 = r2.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withPageDetails(r2)
                return
        }

        public final void setPageIdentifier(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withPageIdentifier(r2)
                return
        }

        public final void setPageType(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withPageType(r2)
                return
        }

        public final void setPlatform(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withPlatform(r2)
                return
        }

        public final void setPlatformVersion(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withPlatformVersion(r2)
                return
        }

        public final void setPreventSampling(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                r0.withPreventSampling(r1)
                return
        }

        public final void setTimePoint(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withTimePoint(r2)
                return
        }

        public final void setTimezoneOffset(com.apple.mediaservices.amskit.bindings.Chrono.Minutes r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                r1.withTimezoneOffset(r2)
                return
        }

        public final void setType(java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                r0.withType(r1)
                return
        }

        public final void setVersion(short r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r0 = r0.get$AMSKit_fullRelease()
                r0.withVersion(r1)
                return
        }

        public com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.EventUPtr<?>> takeValue$AMSKit_fullRelease() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.EventUPtr<?> r0 = r2.event
                if (r0 != 0) goto L10
                com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.metrics.MetricAlreadyUsedException r0 = new com.apple.mediaservices.amskit.metrics.MetricAlreadyUsedException
                r0.<init>()
                com.apple.mediaservices.amskit.bindings.Expected r2 = r2.failure(r0)
                return r2
            L10:
                r1 = 0
                r2.event = r1
                com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                com.apple.mediaservices.amskit.bindings.Expected r2 = r2.success(r0)
                return r2
        }

        public final void withTimePoint(java.lang.String r6, com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r7, com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.MetricsTimeFormat r8, com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.ClampOption r9) {
                r5 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "time"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "format"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "clampOption"
                kotlin.jvm.internal.l.g(r9, r0)
                int[] r0 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.WhenMappings.$EnumSwitchMapping$0
                int r8 = r8.ordinal()
                r8 = r0[r8]
                r0 = 0
                r1 = 2
                r2 = 1
                if (r8 == r2) goto L38
                if (r8 == r1) goto L36
                r3 = 3
                if (r8 == r3) goto L34
                r4 = 4
                if (r8 == r4) goto L39
                r3 = 5
                if (r8 != r3) goto L2e
                r3 = r4
                goto L39
            L2e:
                ai.n r5 = new ai.n
                r5.<init>()
                throw r5
            L34:
                r3 = r1
                goto L39
            L36:
                r3 = r2
                goto L39
            L38:
                r3 = r0
            L39:
                int[] r8 = com.apple.mediaservices.amskit.metrics.MetricsProvider.Event.WhenMappings.$EnumSwitchMapping$1
                int r9 = r9.ordinal()
                r8 = r8[r9]
                if (r8 == r2) goto L4d
                if (r8 != r1) goto L47
                r0 = r2
                goto L4d
            L47:
                ai.n r5 = new ai.n
                r5.<init>()
                throw r5
            L4d:
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r5 = r5.get$AMSKit_fullRelease()
                r5.withTimePoint(r6, r7, r3, r0)
                return
        }

        public final void withValue(java.lang.String r2, double r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.MetricsProviderExtension.withValue(r1, r2, r3)
                return
        }

        public final void withValue(java.lang.String r2, long r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.MetricsProviderExtension.withValue(r1, r2, r3)
                return
        }

        public final void withValue(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAny r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "obj"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r3 = r3.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.MetricsProviderExtension.withValue(r1, r2, r3)
                return
        }

        public final void withValue(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "obj"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.MetricsProviderExtension.withValue(r1, r2, r3)
                return
        }

        public final void withValue(java.lang.String r2, boolean r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.MetricsProviderExtension.withValue(r1, r2, r3)
                return
        }

        public final com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withoutValue(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.get$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.bindings.IMetricsProvider$Event r1 = r1.withoutValue(r2)
                return r1
        }
    }

    public MetricsProvider(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.amsKit = r2
            return
    }

    public static /* synthetic */ java.lang.Object dropQueuedEvents$default(com.apple.mediaservices.amskit.metrics.MetricsProvider r0, java.lang.String r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            java.lang.Object r0 = r0.dropQueuedEvents(r1, r2)
            return r0
    }

    public static /* synthetic */ java.lang.Object flushQueuedEvents$default(com.apple.mediaservices.amskit.metrics.MetricsProvider r0, java.lang.String r1, kotlin.coroutines.Continuation r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            java.lang.Object r0 = r0.flushQueuedEvents(r1, r2)
            return r0
    }

    private final com.apple.mediaservices.amskit.bindings.IMetricsProvider getNativeMetricsProvider() {
            r1 = this;
            com.apple.mediaservices.amskit.AMSKit r1 = r1.amsKit
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider$AMSKit_fullRelease()
            java.lang.String r0 = "<get-nativeMetricsProvider>(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final void cancel() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r0 = r0.getNativeMetricsProvider()
            r0.cancel()
            return
    }

    public final java.lang.Object dropQueuedEvents(java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            if (r2 != 0) goto L1a
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r2 = r1.getNativeMetricsProvider()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r2.dropQueuedEvents()
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider()
            java.lang.Object r1 = r2.await(r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L17
            return r1
        L17:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
            return r1
        L1a:
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r0 = r1.getNativeMetricsProvider()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.dropQueuedEvents(r2)
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider()
            java.lang.Object r1 = r2.await(r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L2f
            return r1
        L2f:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
            return r1
    }

    public final java.lang.Object enqueueEvent(com.apple.mediaservices.amskit.metrics.MetricsProvider.Event r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.takeValue$AMSKit_fullRelease()
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L21
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amskit.bindings.EventUPtr r2 = (com.apple.mediaservices.amskit.bindings.EventUPtr) r2
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r0 = r1.getNativeMetricsProvider()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.enqueueEvent(r2)
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider()
            java.lang.Object r1 = r2.await(r1, r3)
            return r1
        L21:
            boolean r1 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L32
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
            com.apple.mediaservices.amskit.AMSException r1 = r2.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
            return r1
        L32:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public final java.lang.Object enqueueEvents(java.util.List<? extends com.apple.mediaservices.amskit.metrics.MetricsProvider.Event> r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Expected r2 = com.apple.mediaservices.amskit.metrics.MetricsProviderKt.access$toCppVector(r2)
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L21
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amskit.bindings.MetricsVector r2 = (com.apple.mediaservices.amskit.bindings.MetricsVector) r2
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r0 = r1.getNativeMetricsProvider()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.enqueueEvents(r2)
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider()
            java.lang.Object r1 = r2.await(r1, r3)
            return r1
        L21:
            boolean r1 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L32
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
            com.apple.mediaservices.amskit.AMSException r1 = r2.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
            return r1
        L32:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public final java.lang.Object flushQueuedEvents(java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            if (r2 != 0) goto L1a
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r2 = r1.getNativeMetricsProvider()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r2.flushQueuedEvents()
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider()
            java.lang.Object r1 = r2.await(r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L17
            return r1
        L17:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
            return r1
        L1a:
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r0 = r1.getNativeMetricsProvider()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.flushQueuedEvents(r2)
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider()
            java.lang.Object r1 = r2.await(r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L2f
            return r1
        L2f:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
            return r1
    }

    public final java.lang.Object postEvent(com.apple.mediaservices.amskit.metrics.MetricsProvider.Event r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Expected r2 = r2.takeValue$AMSKit_fullRelease()
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L24
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amskit.bindings.EventUPtr r2 = (com.apple.mediaservices.amskit.bindings.EventUPtr) r2
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r1.postEvent(r2)
            java.lang.Object r1 = r2.await(r1, r3)
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L21
            return r1
        L21:
            com.apple.mediaservices.amskit.bindings.Expected r1 = (com.apple.mediaservices.amskit.bindings.Expected) r1
            return r1
        L24:
            boolean r1 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L35
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
            com.apple.mediaservices.amskit.AMSException r1 = r2.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
            return r1
        L35:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }

    public final java.lang.Object postEvents(java.util.List<? extends com.apple.mediaservices.amskit.metrics.MetricsProvider.Event> r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit>> r3) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.Expected r2 = com.apple.mediaservices.amskit.metrics.MetricsProviderKt.access$toCppVector(r2)
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r0 == 0) goto L21
            com.apple.mediaservices.amskit.bindings.Expected$Success r2 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r2
            java.lang.Object r2 = r2.getValue()
            com.apple.mediaservices.amskit.bindings.MetricsVector r2 = (com.apple.mediaservices.amskit.bindings.MetricsVector) r2
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r0 = r1.getNativeMetricsProvider()
            com.apple.mediaservices.amskit.bindings.UnitTask r2 = r0.postEvents(r2)
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = r1.getNativeMetricsProvider()
            java.lang.Object r1 = r2.await(r1, r3)
            return r1
        L21:
            boolean r1 = r2 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r1 == 0) goto L32
            com.apple.mediaservices.amskit.bindings.Expected$Failure r2 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r2
            com.apple.mediaservices.amskit.AMSException r1 = r2.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r2 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r1 = r2.failure(r1)
            return r1
        L32:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
    }
}
