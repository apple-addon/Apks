package com.google.android.gms.measurement;

import B3.h;
import Re.InterfaceC1978s2;
import Re.R0;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C4720x0;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile AppMeasurement f54204b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f54205a;

    /* JADX INFO: compiled from: MusicApp */
    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @Keep
        public String mExpiredEventName;

        @Keep
        public Bundle mExpiredEventParams;

        @Keep
        public String mName;

        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @Keep
        public String mTimedOutEventName;

        @Keep
        public Bundle mTimedOutEventParams;

        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @Keep
        public String mTriggeredEventName;

        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @Keep
        public Object mValue;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements InterfaceC1978s2 {
    }

    public AppMeasurement(R0 r10) {
        this.f54205a = new b(r10);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (f54204b == null) {
            synchronized (AppMeasurement.class) {
                try {
                    if (f54204b == null) {
                        InterfaceC1978s2 interfaceC1978s2 = (InterfaceC1978s2) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                        if (interfaceC1978s2 != null) {
                            f54204b = new AppMeasurement(interfaceC1978s2);
                        } else {
                            f54204b = new AppMeasurement(R0.c(context, new C4720x0(0L, 0L, true, null, null, null, null, null), null));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f54204b;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        this.f54205a.s(str);
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f54205a.p(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(String str) {
        this.f54205a.q(str);
    }

    @Keep
    public long generateEventId() {
        return this.f54205a.e();
    }

    @Keep
    public String getAppInstanceId() {
        return this.f54205a.h();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List<Bundle> listU = this.f54205a.u(str, str2);
        ArrayList arrayList = new ArrayList(listU == null ? 0 : listU.size());
        for (Bundle bundle : listU) {
            ConditionalUserProperty conditionalUserProperty = new ConditionalUserProperty();
            C5538m.h(bundle);
            conditionalUserProperty.mAppId = (String) h.s(bundle, "app_id", String.class, null);
            conditionalUserProperty.mOrigin = (String) h.s(bundle, TtmlNode.ATTR_TTS_ORIGIN, String.class, null);
            conditionalUserProperty.mName = (String) h.s(bundle, "name", String.class, null);
            conditionalUserProperty.mValue = h.s(bundle, "value", Object.class, null);
            conditionalUserProperty.mTriggerEventName = (String) h.s(bundle, "trigger_event_name", String.class, null);
            conditionalUserProperty.mTriggerTimeout = ((Long) h.s(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            conditionalUserProperty.mTimedOutEventName = (String) h.s(bundle, "timed_out_event_name", String.class, null);
            conditionalUserProperty.mTimedOutEventParams = (Bundle) h.s(bundle, "timed_out_event_params", Bundle.class, null);
            conditionalUserProperty.mTriggeredEventName = (String) h.s(bundle, "triggered_event_name", String.class, null);
            conditionalUserProperty.mTriggeredEventParams = (Bundle) h.s(bundle, "triggered_event_params", Bundle.class, null);
            conditionalUserProperty.mTimeToLive = ((Long) h.s(bundle, "time_to_live", Long.class, 0L)).longValue();
            conditionalUserProperty.mExpiredEventName = (String) h.s(bundle, "expired_event_name", String.class, null);
            conditionalUserProperty.mExpiredEventParams = (Bundle) h.s(bundle, "expired_event_params", Bundle.class, null);
            conditionalUserProperty.mActive = ((Boolean) h.s(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            conditionalUserProperty.mCreationTimestamp = ((Long) h.s(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            conditionalUserProperty.mTriggeredTimestamp = ((Long) h.s(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(conditionalUserProperty);
        }
        return arrayList;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.f54205a.g();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.f54205a.i();
    }

    @Keep
    public String getGmpAppId() {
        return this.f54205a.j();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        return this.f54205a.n(str);
    }

    @Keep
    public Map<String, Object> getUserProperties(String str, String str2, boolean z10) {
        return this.f54205a.t(str, str2, z10);
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f54205a.r(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        C5538m.h(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString(TtmlNode.ATTR_TTS_ORIGIN, str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            h.t(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        this.f54205a.o(bundle);
    }

    public AppMeasurement(InterfaceC1978s2 interfaceC1978s2) {
        this.f54205a = new com.google.android.gms.measurement.a(interfaceC1978s2);
    }
}
