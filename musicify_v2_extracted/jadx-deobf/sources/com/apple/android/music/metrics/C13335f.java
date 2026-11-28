package com.apple.android.music.metrics;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiInfo;
import android.os.BatteryManager;
import android.telephony.CellInfo;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import ec.EnumC18267b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0871c;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25917c;
import p1000zh.AbstractC25923i;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25924j;
import p126Fh.C1434a;
import p230Kh.C3339t;
import p230Kh.C3345z;
import p270Mh.C3759m;
import p282N8.C3938j;
import p302O8.C4407a;
import p306Oc.C4446c;
import p475Wh.C7482a;
import p658gc.C18715d;
import p712ja.C19422c;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;

/* JADX INFO: renamed from: com.apple.android.music.metrics.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13335f extends C3938j {

    /* JADX INFO: renamed from: s */
    public static C13335f f46665s;

    /* JADX INFO: renamed from: q */
    public final AtomicBoolean f46666q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r */
    public String f46667r = null;

    /* JADX INFO: renamed from: com.apple.android.music.metrics.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0871c<Map<String, Object>, Map<String, Object>, Map<String, Object>> {
        @Override // p083Dh.InterfaceC0871c
        public final Map<String, Object> apply(Map<String, Object> map, Map<String, Object> map2) throws Throwable {
            Map<String, Object> map3 = map;
            map3.putAll(map2);
            return map3;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.metrics.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC0875g<Map<String, Object>, AbstractC25927m<Map<String, Object>>> {
        public b() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final AbstractC25927m<Map<String, Object>> mo32311apply(Map<String, Object> map) throws Throwable {
            Map<String, Object> map2 = map;
            if (map2.containsKey(CarPlaybackEvent.KEY_DSID)) {
                map2.remove(CarPlaybackEvent.KEY_DSID);
            }
            C13335f c13335f = C13335f.this;
            c13335f.getClass();
            HashMap map3 = new HashMap();
            Map map4 = c13335f.f13449c.f13468d;
            map3.put("xpSamplingPercentageUsers", map4.get("samplingPercentageUsers"));
            map3.put("xpSessionDuration", map4.get("sessionDuration"));
            map3.put("xpSamplingForced", Boolean.valueOf(C4407a.a.m6741a((Context) C4446c.m6770h().m26776a().f2300a).getBoolean("key_force_performance_metrics", false)));
            map2.putAll(map3);
            return AbstractC25927m.m32287g(map2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.metrics.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        CHARGING("Charging"),
        DISCHARGING("Discharging"),
        FULL("Full"),
        NOT_CHARGING("Not Charging"),
        UNKNOWN("Unknown");

        private String name;

        c(String str) {
            this.name = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m16942a() {
            return this.name;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.metrics.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public enum d {
        RAT_2G("2G"),
        RAT_3G("3G"),
        LTE("LTE"),
        IWLAN("IWLAN"),
        NR("5G"),
        UNKNOWN("UNKNOWN");

        String value;

        d(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m16943a() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.metrics.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public enum e {
        NONE("0"),
        POOR("1"),
        MODERATE("2"),
        GOOD("3"),
        GREAT("4");

        private static final Map<String, e> map = new HashMap();
        private String value;

        static {
            for (e eVar : values()) {
                map.put(eVar.value, eVar);
            }
        }

        e(String str) {
            this.value = str;
        }

        /* JADX INFO: renamed from: a */
        public static e m16944a(String str) {
            return map.get(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static synchronized C13335f m16940f() {
        try {
            if (f46665s == null) {
                f46665s = new C13335f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f46665s;
    }

    /* JADX INFO: renamed from: g */
    public static HashMap m16941g(SignalStrength signalStrength) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (String str : signalStrength.toString().replaceAll("[{}:]", "").replaceFirst("SignalStrength", "").replace(" = ", "=").split(",")) {
            if (str.contains("SignalBarInfo")) {
                map.put("signalBarInfo", str.replace("SignalBarInfo", ""));
            } else if (str.contains("=") && !str.contains("Invalid")) {
                HashMap map2 = new HashMap();
                for (String str2 : str.split(" ")) {
                    String[] strArrSplit = str2.split("=");
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
                arrayList.add(map2);
            }
        }
        map.put("signalStrength", arrayList);
        map.toString();
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02a1  */
    @Override // p282N8.C3938j
    /* JADX INFO: renamed from: b */
    public final AbstractC25927m<Map<String, Object>> mo6045b(Event.EventType eventType) {
        c cVar;
        AbstractC25927m abstractC25927mM32287g;
        String simOperator;
        String simOperatorName;
        String networkOperatorName;
        C3759m c3759mM32294i = super.mo6045b(eventType).m32292f(new b()).m32294i(C7482a.f25399c);
        if (eventType.equals(Event.EventType.loadUrl)) {
            abstractC25927mM32287g = AbstractC25927m.m32287g(Collections.EMPTY_MAP);
        } else {
            eventType.toString();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            if (InterfaceC20601a.m27158c(contextM15193a) != null) {
                String string = InterfaceC20601a.m27158c(contextM15193a).toString();
                int i10 = 0;
                while (i10 <= string.length() / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) {
                    int i11 = i10 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                    i10++;
                    int length = i10 * ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                    if (length > string.length()) {
                        length = string.length();
                    }
                    string.substring(i11, length);
                }
            }
            HashMap map = new HashMap();
            map.put("battery_level", Integer.valueOf(((BatteryManager) contextM15193a.getSystemService("batterymanager")).getIntProperty(4)));
            Intent intentRegisterReceiver = contextM15193a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                cVar = c.UNKNOWN;
            } else {
                int intExtra = intentRegisterReceiver.getIntExtra(EmojiClass.COLUMN_EMOJI_STATUS, -1);
                if (intExtra == 2) {
                    cVar = c.CHARGING;
                } else if (intExtra == 3) {
                    cVar = c.DISCHARGING;
                } else if (intExtra != 4) {
                    cVar = intExtra != 5 ? c.UNKNOWN : c.FULL;
                } else {
                    cVar = c.NOT_CHARGING;
                }
            }
            map.put("battery_status", cVar.m16942a());
            Intent intentRegisterReceiver2 = contextM15193a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra2 = intentRegisterReceiver2 == null ? -1 : intentRegisterReceiver2.getIntExtra("temperature", -1);
            if (intExtra2 > -1) {
                map.put("battery_temperature", Integer.valueOf(intExtra2));
            }
            C18715d.m24829d().getClass();
            if (((C20602b) InterfaceC20601a.m27159f()).mo27160a(contextM15193a)) {
                WifiInfo wifiInfoM24827b = C18715d.m24827b(contextM15193a);
                map.put("wifi_frequency", Integer.valueOf(wifiInfoM24827b != null ? wifiInfoM24827b.getFrequency() : 0));
                WifiInfo wifiInfoM24827b2 = C18715d.m24827b(contextM15193a);
                map.put("wifi_rssi", Integer.valueOf(wifiInfoM24827b2 != null ? wifiInfoM24827b2.getRssi() : 0));
                WifiInfo wifiInfoM24827b3 = C18715d.m24827b(contextM15193a);
                map.put("wifi_link_speed", Integer.valueOf(wifiInfoM24827b3 != null ? wifiInfoM24827b3.getLinkSpeed() : -1));
                WifiInfo wifiInfoM24827b4 = C18715d.m24827b(contextM15193a);
                map.put("wifi_rx_link_speed", Integer.valueOf(wifiInfoM24827b4 != null ? wifiInfoM24827b4.getRxLinkSpeedMbps() : -1));
                WifiInfo wifiInfoM24827b5 = C18715d.m24827b(contextM15193a);
                map.put("wifi_tx_link_speed", Integer.valueOf(wifiInfoM24827b5 != null ? wifiInfoM24827b5.getTxLinkSpeedMbps() : -1));
                WifiInfo wifiInfoM24827b6 = C18715d.m24827b(contextM15193a);
                map.put("wifi_standard", Integer.valueOf(wifiInfoM24827b6 != null ? wifiInfoM24827b6.getWifiStandard() : 0));
                abstractC25927mM32287g = AbstractC25927m.m32287g(map);
            } else {
                String simOperator2 = ((TelephonyManager) contextM15193a.getSystemService("phone")).getSimOperator();
                if (simOperator2 == null || simOperator2.isEmpty()) {
                    abstractC25927mM32287g = AbstractC25927m.m32287g(map);
                } else {
                    C18715d.m24829d().getClass();
                    if (((C20602b) InterfaceC20601a.m27159f()).mo27163e(contextM15193a)) {
                        map.put("mcc", C18715d.m24826a(contextM15193a) != null ? C18715d.m24826a(contextM15193a).substring(0, 3) : null);
                        map.put("mnc", C18715d.m24826a(contextM15193a) != null ? C18715d.m24826a(contextM15193a).substring(3) : null);
                        if (InterfaceC20601a.m27158c(contextM15193a) == null || InterfaceC20601a.m27158c(contextM15193a).getSimOperator() == null || InterfaceC20601a.m27158c(contextM15193a).getSimOperator().isEmpty()) {
                            simOperator = null;
                        } else {
                            InterfaceC20601a.m27158c(contextM15193a).getSimOperator();
                            simOperator = InterfaceC20601a.m27158c(contextM15193a).getSimOperator();
                        }
                        map.put("sim_mcc_mnc", simOperator);
                        if (InterfaceC20601a.m27158c(contextM15193a) == null || InterfaceC20601a.m27158c(contextM15193a).getSimOperatorName() == null || InterfaceC20601a.m27158c(contextM15193a).getSimOperatorName().isEmpty()) {
                            simOperatorName = null;
                        } else {
                            InterfaceC20601a.m27158c(contextM15193a).getSimOperatorName();
                            simOperatorName = InterfaceC20601a.m27158c(contextM15193a).getSimOperatorName();
                        }
                        map.put("sim_operatorname", simOperatorName);
                        if (InterfaceC20601a.m27158c(contextM15193a) == null || InterfaceC20601a.m27158c(contextM15193a).getNetworkOperatorName() == null || InterfaceC20601a.m27158c(contextM15193a).getNetworkOperatorName().isEmpty()) {
                            networkOperatorName = null;
                        } else {
                            InterfaceC20601a.m27158c(contextM15193a).getNetworkOperatorName();
                            networkOperatorName = InterfaceC20601a.m27158c(contextM15193a).getNetworkOperatorName();
                        }
                        map.put("network_operatorname", networkOperatorName);
                        map.put("is_roaming", Boolean.valueOf(InterfaceC20601a.m27158c(contextM15193a).isNetworkRoaming()));
                        EnumC18267b enumC18267b = EnumC18267b.INSTANCE;
                        if (!enumC18267b.m24273p()) {
                            enumC18267b.m24276s();
                        }
                        AbstractC25923i<d> abstractC25923iM24274q = enumC18267b.m24274q();
                        AbstractC25923i<List<CellInfo>> abstractC25923iM24272o = enumC18267b.m24272o();
                        AbstractC25923i<SignalStrength> abstractC25923iM24275r = enumC18267b.m24275r();
                        C13334e c13334e = new C13334e(this, map);
                        Objects.requireNonNull(abstractC25923iM24275r, "source3 is null");
                        C1434a.b bVar = new C1434a.b(c13334e);
                        int i12 = AbstractC25917c.f89470a;
                        C13012j.m16724i(i12, "bufferSize");
                        C3345z c3345z = new C3345z(new InterfaceC25924j[]{abstractC25923iM24274q, abstractC25923iM24272o, abstractC25923iM24275r}, bVar, i12);
                        Objects.requireNonNull(c3345z, "observable is null");
                        abstractC25927mM32287g = new C3339t(c3345z, null);
                    } else {
                        abstractC25927mM32287g = AbstractC25927m.m32287g(map);
                    }
                }
            }
        }
        return AbstractC25927m.m32288m(c3759mM32294i, abstractC25927mM32287g, new a());
    }

    @Override // p282N8.C3938j
    /* JADX INFO: renamed from: e */
    public final boolean mo6047e(Event event) {
        if (super.mo6047e(event) && C19422c.m25781g()) {
            boolean zEquals = event.getEventType().equals(Event.EventType.pageRender);
            Map map = this.f13449c.f13468d;
            long jLongValue = ((Double) map.get(zEquals ? "sessionDurationPageRender" : "sessionDuration")).longValue();
            Context context = (Context) C4446c.m6770h().m26776a().f2300a;
            float fCurrentTimeMillis = System.currentTimeMillis();
            Float fValueOf = Float.valueOf(C4407a.a.m6741a(context).getString("key_performance_metrics_session_start_time", String.valueOf(0.0f)));
            C19981l.m26524f(fValueOf, "valueOf(...)");
            if (fCurrentTimeMillis < fValueOf.floatValue() + jLongValue) {
                return true;
            }
            if (C4407a.a.m6741a(context).getBoolean("key_force_performance_metrics", false)) {
                C4407a.m6740c(System.currentTimeMillis(), context);
                return true;
            }
            if (new Random().nextFloat() < ((Double) map.get(zEquals ? "samplingPercentageUsersPageRender" : "samplingPercentageUsers")).doubleValue()) {
                C4407a.m6740c(System.currentTimeMillis(), context);
                return true;
            }
        }
        return false;
    }
}
