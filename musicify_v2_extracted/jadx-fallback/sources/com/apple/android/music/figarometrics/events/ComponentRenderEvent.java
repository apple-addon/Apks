package com.apple.android.music.figarometrics.events;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001+B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\bH\u0002J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0003H\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\fR\u001a\u0010\u0018\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\fR\u001a\u0010\u001b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\fR$\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR$\u0010\"\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\f¨\u0006,"}, d2 = {"Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "Lcom/apple/android/music/figarometrics/events/NetworkEvent;", "idComponent", "", "typeComponent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "componentAppearTime", "", "getComponentAppearTime", "()J", "setComponentAppearTime", "(J)V", "componentId", "getComponentId", "()Ljava/lang/String;", "setComponentId", "(Ljava/lang/String;)V", "componentType", "getComponentType", "setComponentType", "componentPlaceholderAppearTime", "getComponentPlaceholderAppearTime", "setComponentPlaceholderAppearTime", "componentMotionActivationTime", "getComponentMotionActivationTime", "setComponentMotionActivationTime", "componentRequestTime", "getComponentRequestTime", "setComponentRequestTime", "value", "componentEndTime", "getComponentEndTime", "setComponentEndTime", "componentInterruptTime", "getComponentInterruptTime", "setComponentInterruptTime", "collectData", "", "getDate", "time", "logEventData", "data", "Companion", "SV_FigaroMetrics_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ComponentRenderEvent extends com.apple.android.music.figarometrics.events.NetworkEvent {
    private static final java.lang.String COMPONENT_APPEAR_TIME = null;
    private static final java.lang.String COMPONENT_END_TIME = null;
    private static final java.lang.String COMPONENT_ID = null;
    private static final java.lang.String COMPONENT_INTERRUPT_TIME = null;
    private static final java.lang.String COMPONENT_MOTION_ACTIVATION_TIME = null;
    private static final java.lang.String COMPONENT_PLACEHOLDER_APPEAR_TIME = null;
    private static final java.lang.String COMPONENT_REQUEST_TIME = null;
    private static final java.lang.String COMPONENT_TYPE = null;
    public static final com.apple.android.music.figarometrics.events.ComponentRenderEvent.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private long componentAppearTime;
    private long componentEndTime;
    private java.lang.String componentId;
    private long componentInterruptTime;
    private long componentMotionActivationTime;
    private long componentPlaceholderAppearTime;
    private long componentRequestTime;
    private java.lang.String componentType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "COMPONENT_APPEAR_TIME", "COMPONENT_ID", "COMPONENT_TYPE", "COMPONENT_PLACEHOLDER_APPEAR_TIME", "COMPONENT_MOTION_ACTIVATION_TIME", "COMPONENT_REQUEST_TIME", "COMPONENT_END_TIME", "COMPONENT_INTERRUPT_TIME", "SV_FigaroMetrics_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    static {
            com.apple.android.music.figarometrics.events.ComponentRenderEvent$Companion r0 = new com.apple.android.music.figarometrics.events.ComponentRenderEvent$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.Companion = r0
            java.lang.String r0 = "ComponentRenderEvent"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.TAG = r0
            java.lang.String r0 = "componentAppearTime"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_APPEAR_TIME = r0
            java.lang.String r0 = "componentId"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_ID = r0
            java.lang.String r0 = "componentType"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_TYPE = r0
            java.lang.String r0 = "componentPlaceholderAppearTime"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_PLACEHOLDER_APPEAR_TIME = r0
            java.lang.String r0 = "componentMotionActivationTime"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_MOTION_ACTIVATION_TIME = r0
            java.lang.String r0 = "componentRequestTime"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_REQUEST_TIME = r0
            java.lang.String r0 = "componentEndTime"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_END_TIME = r0
            java.lang.String r0 = "componentInterruptTime"
            com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_INTERRUPT_TIME = r0
            return
    }

    public ComponentRenderEvent(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            java.lang.String r0 = "typeComponent"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.componentRender
            r2.<init>(r0)
            long r0 = java.lang.System.currentTimeMillis()
            r2.componentAppearTime = r0
            r2.componentId = r3
            r2.componentType = r4
            r3 = -1
            r2.componentPlaceholderAppearTime = r3
            r2.componentMotionActivationTime = r3
            r2.componentRequestTime = r3
            r2.componentEndTime = r3
            r2.componentInterruptTime = r3
            return
    }

    private final java.lang.String getDate(long r3) {
            r2 = this;
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.lang.String r0 = "MMM dd HH:mm:ss.SSS"
            java.util.Locale r1 = java.util.Locale.getDefault()
            r2.<init>(r0, r1)
            java.util.Date r0 = new java.util.Date
            r0.<init>(r3)
            java.lang.String r2 = r2.format(r0)
            java.lang.String r3 = "format(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    private final void logEventData(java.lang.String r1) {
            r0 = this;
            return
    }

    public final void collectData() {
            r9 = this;
            java.lang.String r0 = r9.componentId
            java.lang.String r1 = ": "
            java.lang.String r2 = "eventData"
            if (r0 == 0) goto L24
            int r0 = r0.length()
            if (r0 != 0) goto Lf
            goto L24
        Lf:
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_ID
            java.lang.String r4 = r9.componentId
            r0.put(r3, r4)
            java.lang.String r0 = r9.componentId
            java.lang.String r0 = J3.C1334e.a(r3, r1, r0)
            r9.logEventData(r0)
        L24:
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_TYPE
            java.lang.String r4 = r9.componentType
            r0.put(r3, r4)
            java.lang.String r0 = r9.componentType
            java.lang.String r0 = J3.C1334e.a(r3, r1, r0)
            r9.logEventData(r0)
            long r3 = r9.componentAppearTime
            r5 = -1
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L5e
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_APPEAR_TIME
            long r7 = r9.componentAppearTime
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            r0.put(r3, r4)
            long r7 = r9.componentAppearTime
            java.lang.String r0 = r9.getDate(r7)
            java.lang.String r0 = J3.C1334e.a(r3, r1, r0)
            r9.logEventData(r0)
        L5e:
            long r3 = r9.componentPlaceholderAppearTime
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L81
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_PLACEHOLDER_APPEAR_TIME
            long r7 = r9.componentPlaceholderAppearTime
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            r0.put(r3, r4)
            long r7 = r9.componentPlaceholderAppearTime
            java.lang.String r0 = r9.getDate(r7)
            java.lang.String r0 = J3.C1334e.a(r3, r1, r0)
            r9.logEventData(r0)
        L81:
            long r3 = r9.componentRequestTime
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto La4
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_REQUEST_TIME
            long r7 = r9.componentRequestTime
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            r0.put(r3, r4)
            long r7 = r9.componentRequestTime
            java.lang.String r0 = r9.getDate(r7)
            java.lang.String r0 = J3.C1334e.a(r3, r1, r0)
            r9.logEventData(r0)
        La4:
            long r3 = r9.componentEndTime
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto Lc7
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_END_TIME
            long r7 = r9.componentEndTime
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            r0.put(r3, r4)
            long r7 = r9.componentEndTime
            java.lang.String r0 = r9.getDate(r7)
            java.lang.String r0 = J3.C1334e.a(r3, r1, r0)
            r9.logEventData(r0)
        Lc7:
            long r3 = r9.componentInterruptTime
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto Lea
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r3 = com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_INTERRUPT_TIME
            long r7 = r9.componentInterruptTime
            java.lang.Long r4 = java.lang.Long.valueOf(r7)
            r0.put(r3, r4)
            long r7 = r9.componentInterruptTime
            java.lang.String r0 = r9.getDate(r7)
            java.lang.String r0 = J3.C1334e.a(r3, r1, r0)
            r9.logEventData(r0)
        Lea:
            long r3 = r9.componentMotionActivationTime
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L10d
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r9.eventData
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r2 = com.apple.android.music.figarometrics.events.ComponentRenderEvent.COMPONENT_MOTION_ACTIVATION_TIME
            long r3 = r9.componentMotionActivationTime
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r0.put(r2, r3)
            long r3 = r9.componentMotionActivationTime
            java.lang.String r0 = r9.getDate(r3)
            java.lang.String r0 = J3.C1334e.a(r2, r1, r0)
            r9.logEventData(r0)
        L10d:
            return
    }

    public final long getComponentAppearTime() {
            r2 = this;
            long r0 = r2.componentAppearTime
            return r0
    }

    public final long getComponentEndTime() {
            r2 = this;
            long r0 = r2.componentEndTime
            return r0
    }

    public final java.lang.String getComponentId() {
            r0 = this;
            java.lang.String r0 = r0.componentId
            return r0
    }

    public final long getComponentInterruptTime() {
            r2 = this;
            long r0 = r2.componentInterruptTime
            return r0
    }

    public final long getComponentMotionActivationTime() {
            r2 = this;
            long r0 = r2.componentMotionActivationTime
            return r0
    }

    public final long getComponentPlaceholderAppearTime() {
            r2 = this;
            long r0 = r2.componentPlaceholderAppearTime
            return r0
    }

    public final long getComponentRequestTime() {
            r2 = this;
            long r0 = r2.componentRequestTime
            return r0
    }

    public final java.lang.String getComponentType() {
            r0 = this;
            java.lang.String r0 = r0.componentType
            return r0
    }

    public final void setComponentAppearTime(long r1) {
            r0 = this;
            r0.componentAppearTime = r1
            return
    }

    public final void setComponentEndTime(long r3) {
            r2 = this;
            r2.componentEndTime = r3
            r0 = -1
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto Lb
            r2.setComponentInterruptTime(r0)
        Lb:
            return
    }

    public final void setComponentId(java.lang.String r1) {
            r0 = this;
            r0.componentId = r1
            return
    }

    public final void setComponentInterruptTime(long r3) {
            r2 = this;
            r2.componentInterruptTime = r3
            r0 = -1
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 == 0) goto Lb
            r2.setComponentEndTime(r0)
        Lb:
            return
    }

    public final void setComponentMotionActivationTime(long r1) {
            r0 = this;
            r0.componentMotionActivationTime = r1
            return
    }

    public final void setComponentPlaceholderAppearTime(long r1) {
            r0 = this;
            r0.componentPlaceholderAppearTime = r1
            return
    }

    public final void setComponentRequestTime(long r1) {
            r0 = this;
            r0.componentRequestTime = r1
            return
    }

    public final void setComponentType(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.componentType = r2
            return
    }
}
