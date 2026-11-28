package com.apple.android.music.figarometrics.events;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p195J3.C2495e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 +2\u00020\u0001:\u0001+B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010%\u001a\u00020&J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\bH\u0002J\u0010\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0003H\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\fR\u001a\u0010\u0018\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\fR\u001a\u0010\u001b\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\fR$\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\fR$\u0010\"\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\n\"\u0004\b$\u0010\f¨\u0006,"}, m26487d2 = {"Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;", "Lcom/apple/android/music/figarometrics/events/NetworkEvent;", "idComponent", "", "typeComponent", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "componentAppearTime", "", "getComponentAppearTime", "()J", "setComponentAppearTime", "(J)V", "componentId", "getComponentId", "()Ljava/lang/String;", "setComponentId", "(Ljava/lang/String;)V", "componentType", "getComponentType", "setComponentType", "componentPlaceholderAppearTime", "getComponentPlaceholderAppearTime", "setComponentPlaceholderAppearTime", "componentMotionActivationTime", "getComponentMotionActivationTime", "setComponentMotionActivationTime", "componentRequestTime", "getComponentRequestTime", "setComponentRequestTime", "value", "componentEndTime", "getComponentEndTime", "setComponentEndTime", "componentInterruptTime", "getComponentInterruptTime", "setComponentInterruptTime", "collectData", "", "getDate", "time", "logEventData", "data", "Companion", "SV_FigaroMetrics_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComponentRenderEvent extends NetworkEvent {
    private long componentAppearTime;
    private long componentEndTime;
    private String componentId;
    private long componentInterruptTime;
    private long componentMotionActivationTime;
    private long componentPlaceholderAppearTime;
    private long componentRequestTime;
    private String componentType;
    private static final String TAG = "ComponentRenderEvent";
    private static final String COMPONENT_APPEAR_TIME = "componentAppearTime";
    private static final String COMPONENT_ID = "componentId";
    private static final String COMPONENT_TYPE = "componentType";
    private static final String COMPONENT_PLACEHOLDER_APPEAR_TIME = "componentPlaceholderAppearTime";
    private static final String COMPONENT_MOTION_ACTIVATION_TIME = "componentMotionActivationTime";
    private static final String COMPONENT_REQUEST_TIME = "componentRequestTime";
    private static final String COMPONENT_END_TIME = "componentEndTime";
    private static final String COMPONENT_INTERRUPT_TIME = "componentInterruptTime";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentRenderEvent(String str, String typeComponent) {
        super(Event.EventType.componentRender);
        C19981l.m26525g(typeComponent, "typeComponent");
        this.componentAppearTime = System.currentTimeMillis();
        this.componentId = str;
        this.componentType = typeComponent;
        this.componentPlaceholderAppearTime = -1L;
        this.componentMotionActivationTime = -1L;
        this.componentRequestTime = -1L;
        this.componentEndTime = -1L;
        this.componentInterruptTime = -1L;
    }

    private final String getDate(long time) {
        String str = new SimpleDateFormat("MMM dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(time));
        C19981l.m26524f(str, "format(...)");
        return str;
    }

    public final void collectData() {
        String str = this.componentId;
        if (str != null && str.length() != 0) {
            HashMap<String, Object> eventData = this.eventData;
            C19981l.m26524f(eventData, "eventData");
            String str2 = COMPONENT_ID;
            eventData.put(str2, this.componentId);
            logEventData(C2495e.m3980a(str2, ": ", this.componentId));
        }
        HashMap<String, Object> eventData2 = this.eventData;
        C19981l.m26524f(eventData2, "eventData");
        String str3 = COMPONENT_TYPE;
        eventData2.put(str3, this.componentType);
        logEventData(C2495e.m3980a(str3, ": ", this.componentType));
        if (this.componentAppearTime != -1) {
            HashMap<String, Object> eventData3 = this.eventData;
            C19981l.m26524f(eventData3, "eventData");
            String str4 = COMPONENT_APPEAR_TIME;
            eventData3.put(str4, Long.valueOf(this.componentAppearTime));
            logEventData(C2495e.m3980a(str4, ": ", getDate(this.componentAppearTime)));
        }
        if (this.componentPlaceholderAppearTime != -1) {
            HashMap<String, Object> eventData4 = this.eventData;
            C19981l.m26524f(eventData4, "eventData");
            String str5 = COMPONENT_PLACEHOLDER_APPEAR_TIME;
            eventData4.put(str5, Long.valueOf(this.componentPlaceholderAppearTime));
            logEventData(C2495e.m3980a(str5, ": ", getDate(this.componentPlaceholderAppearTime)));
        }
        if (this.componentRequestTime != -1) {
            HashMap<String, Object> eventData5 = this.eventData;
            C19981l.m26524f(eventData5, "eventData");
            String str6 = COMPONENT_REQUEST_TIME;
            eventData5.put(str6, Long.valueOf(this.componentRequestTime));
            logEventData(C2495e.m3980a(str6, ": ", getDate(this.componentRequestTime)));
        }
        if (this.componentEndTime != -1) {
            HashMap<String, Object> eventData6 = this.eventData;
            C19981l.m26524f(eventData6, "eventData");
            String str7 = COMPONENT_END_TIME;
            eventData6.put(str7, Long.valueOf(this.componentEndTime));
            logEventData(C2495e.m3980a(str7, ": ", getDate(this.componentEndTime)));
        }
        if (this.componentInterruptTime != -1) {
            HashMap<String, Object> eventData7 = this.eventData;
            C19981l.m26524f(eventData7, "eventData");
            String str8 = COMPONENT_INTERRUPT_TIME;
            eventData7.put(str8, Long.valueOf(this.componentInterruptTime));
            logEventData(C2495e.m3980a(str8, ": ", getDate(this.componentInterruptTime)));
        }
        if (this.componentMotionActivationTime != -1) {
            HashMap<String, Object> eventData8 = this.eventData;
            C19981l.m26524f(eventData8, "eventData");
            String str9 = COMPONENT_MOTION_ACTIVATION_TIME;
            eventData8.put(str9, Long.valueOf(this.componentMotionActivationTime));
            logEventData(C2495e.m3980a(str9, ": ", getDate(this.componentMotionActivationTime)));
        }
    }

    public final long getComponentAppearTime() {
        return this.componentAppearTime;
    }

    public final long getComponentEndTime() {
        return this.componentEndTime;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final long getComponentInterruptTime() {
        return this.componentInterruptTime;
    }

    public final long getComponentMotionActivationTime() {
        return this.componentMotionActivationTime;
    }

    public final long getComponentPlaceholderAppearTime() {
        return this.componentPlaceholderAppearTime;
    }

    public final long getComponentRequestTime() {
        return this.componentRequestTime;
    }

    public final String getComponentType() {
        return this.componentType;
    }

    public final void setComponentAppearTime(long j10) {
        this.componentAppearTime = j10;
    }

    public final void setComponentEndTime(long j10) {
        this.componentEndTime = j10;
        if (j10 != -1) {
            setComponentInterruptTime(-1L);
        }
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }

    public final void setComponentInterruptTime(long j10) {
        this.componentInterruptTime = j10;
        if (j10 != -1) {
            setComponentEndTime(-1L);
        }
    }

    public final void setComponentMotionActivationTime(long j10) {
        this.componentMotionActivationTime = j10;
    }

    public final void setComponentPlaceholderAppearTime(long j10) {
        this.componentPlaceholderAppearTime = j10;
    }

    public final void setComponentRequestTime(long j10) {
        this.componentRequestTime = j10;
    }

    public final void setComponentType(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.componentType = str;
    }

    private final void logEventData(String data) {
    }
}
