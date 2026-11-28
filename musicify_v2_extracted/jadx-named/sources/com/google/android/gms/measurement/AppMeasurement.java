package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17279x0;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ne.C20856m;
import p025B3.C0236h;
import p371Re.C5198R0;
import p371Re.InterfaceC5353s2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b */
    public static volatile AppMeasurement f55649b;

    /* JADX INFO: renamed from: a */
    public final AbstractC17524a f55650a;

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

    /* JADX INFO: renamed from: com.google.android.gms.measurement.AppMeasurement$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC17524a implements InterfaceC5353s2 {
    }

    public AppMeasurement(C5198R0 c5198r0) {
        this.f55650a = new C17526b(c5198r0);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Keep
    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        if (f55649b == null) {
            synchronized (AppMeasurement.class) {
                try {
                    if (f55649b == null) {
                        InterfaceC5353s2 interfaceC5353s2 = (InterfaceC5353s2) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                        if (interfaceC5353s2 != null) {
                            f55649b = new AppMeasurement(interfaceC5353s2);
                        } else {
                            f55649b = new AppMeasurement(C5198R0.m7580c(context, new C17279x0(0L, 0L, true, null, null, null, null, null), null));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f55649b;
    }

    @Keep
    public void beginAdUnitExposure(String str) {
        this.f55650a.mo7953s(str);
    }

    @Keep
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f55650a.mo7950p(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(String str) {
        this.f55650a.mo7951q(str);
    }

    @Keep
    public long generateEventId() {
        return this.f55650a.mo7943e();
    }

    @Keep
    public String getAppInstanceId() {
        return this.f55650a.mo7945h();
    }

    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List<Bundle> listMo7955u = this.f55650a.mo7955u(str, str2);
        ArrayList arrayList = new ArrayList(listMo7955u == null ? 0 : listMo7955u.size());
        for (Bundle bundle : listMo7955u) {
            ConditionalUserProperty conditionalUserProperty = new ConditionalUserProperty();
            C20856m.m27427h(bundle);
            conditionalUserProperty.mAppId = (String) C0236h.m498s(bundle, "app_id", String.class, null);
            conditionalUserProperty.mOrigin = (String) C0236h.m498s(bundle, TtmlNode.ATTR_TTS_ORIGIN, String.class, null);
            conditionalUserProperty.mName = (String) C0236h.m498s(bundle, "name", String.class, null);
            conditionalUserProperty.mValue = C0236h.m498s(bundle, "value", Object.class, null);
            conditionalUserProperty.mTriggerEventName = (String) C0236h.m498s(bundle, "trigger_event_name", String.class, null);
            conditionalUserProperty.mTriggerTimeout = ((Long) C0236h.m498s(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            conditionalUserProperty.mTimedOutEventName = (String) C0236h.m498s(bundle, "timed_out_event_name", String.class, null);
            conditionalUserProperty.mTimedOutEventParams = (Bundle) C0236h.m498s(bundle, "timed_out_event_params", Bundle.class, null);
            conditionalUserProperty.mTriggeredEventName = (String) C0236h.m498s(bundle, "triggered_event_name", String.class, null);
            conditionalUserProperty.mTriggeredEventParams = (Bundle) C0236h.m498s(bundle, "triggered_event_params", Bundle.class, null);
            conditionalUserProperty.mTimeToLive = ((Long) C0236h.m498s(bundle, "time_to_live", Long.class, 0L)).longValue();
            conditionalUserProperty.mExpiredEventName = (String) C0236h.m498s(bundle, "expired_event_name", String.class, null);
            conditionalUserProperty.mExpiredEventParams = (Bundle) C0236h.m498s(bundle, "expired_event_params", Bundle.class, null);
            conditionalUserProperty.mActive = ((Boolean) C0236h.m498s(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            conditionalUserProperty.mCreationTimestamp = ((Long) C0236h.m498s(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            conditionalUserProperty.mTriggeredTimestamp = ((Long) C0236h.m498s(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
            arrayList.add(conditionalUserProperty);
        }
        return arrayList;
    }

    @Keep
    public String getCurrentScreenClass() {
        return this.f55650a.mo7944g();
    }

    @Keep
    public String getCurrentScreenName() {
        return this.f55650a.mo7946i();
    }

    @Keep
    public String getGmpAppId() {
        return this.f55650a.mo7947j();
    }

    @Keep
    public int getMaxUserProperties(String str) {
        return this.f55650a.mo7948n(str);
    }

    @Keep
    public Map<String, Object> getUserProperties(String str, String str2, boolean z10) {
        return this.f55650a.mo7954t(str, str2, z10);
    }

    @Keep
    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f55650a.mo7952r(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        C20856m.m27427h(conditionalUserProperty);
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
            C0236h.m499t(bundle, obj);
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
        this.f55650a.mo7949o(bundle);
    }

    public AppMeasurement(InterfaceC5353s2 interfaceC5353s2) {
        this.f55650a = new C17525a(interfaceC5353s2);
    }
}
