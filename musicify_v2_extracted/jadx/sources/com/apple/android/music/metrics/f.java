package com.apple.android.music.metrics;

import Dh.g;
import Kh.t;
import Kh.z;
import N8.j;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiInfo;
import android.os.BatteryManager;
import android.telephony.CellInfo;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import p202ja.C5107c;
import p522zh.i;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static f f45423s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f45424q = new AtomicBoolean(false);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f45425r = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.c<Map<String, Object>, Map<String, Object>, Map<String, Object>> {
        @Override // Dh.c
        public final Map<String, Object> apply(Map<String, Object> map, Map<String, Object> map2) throws Throwable {
            Map<String, Object> map3 = map;
            map3.putAll(map2);
            return map3;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements g<Map<String, Object>, m<Map<String, Object>>> {
        public b() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final m<Map<String, Object>> mo3apply(Map<String, Object> map) throws Throwable {
            Map<String, Object> map2 = map;
            if (map2.containsKey(CarPlaybackEvent.KEY_DSID)) {
                map2.remove(CarPlaybackEvent.KEY_DSID);
            }
            f fVar = f.this;
            fVar.getClass();
            HashMap map3 = new HashMap();
            Map map4 = fVar.f13279c.f13298d;
            map3.put("xpSamplingPercentageUsers", map4.get("samplingPercentageUsers"));
            map3.put("xpSessionDuration", map4.get("sessionDuration"));
            map3.put("xpSamplingForced", Boolean.valueOf(O8.a.C0148a.a((Context) Oc.c.h().a().f2301a).getBoolean("key_force_performance_metrics", false)));
            map2.putAll(map3);
            return m.g(map2);
        }
    }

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

        public final String a() {
            return this.name;
        }
    }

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

        public final String a() {
            return this.value;
        }
    }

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

        public static e a(String str) {
            return map.get(str);
        }
    }

    public static synchronized f f() {
        try {
            if (f45423s == null) {
                f45423s = new f();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f45423s;
    }

    public static HashMap g(SignalStrength signalStrength) {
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
    @Override // N8.j
    public final m<Map<String, Object>> b(Event.EventType eventType) {
        c cVar;
        m mVarG;
        String simOperator;
        String simOperatorName;
        String networkOperatorName;
        Mh.m mVarI = super.b(eventType).f(new b()).i(Wh.a.f25062c);
        if (eventType.equals(Event.EventType.loadUrl)) {
            mVarG = m.g(Collections.EMPTY_MAP);
        } else {
            eventType.toString();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            if (p262mb.a.c(contextA) != null) {
                String string = p262mb.a.c(contextA).toString();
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
            map.put("battery_level", Integer.valueOf(((BatteryManager) contextA.getSystemService("batterymanager")).getIntProperty(4)));
            Intent intentRegisterReceiver = contextA.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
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
            map.put("battery_status", cVar.a());
            Intent intentRegisterReceiver2 = contextA.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra2 = intentRegisterReceiver2 == null ? -1 : intentRegisterReceiver2.getIntExtra("temperature", -1);
            if (intExtra2 > -1) {
                map.put("battery_temperature", Integer.valueOf(intExtra2));
            }
            p144gc.d.d().getClass();
            if (((p262mb.b) p262mb.a.f()).a(contextA)) {
                WifiInfo wifiInfoB = p144gc.d.b(contextA);
                map.put("wifi_frequency", Integer.valueOf(wifiInfoB != null ? wifiInfoB.getFrequency() : 0));
                WifiInfo wifiInfoB2 = p144gc.d.b(contextA);
                map.put("wifi_rssi", Integer.valueOf(wifiInfoB2 != null ? wifiInfoB2.getRssi() : 0));
                WifiInfo wifiInfoB3 = p144gc.d.b(contextA);
                map.put("wifi_link_speed", Integer.valueOf(wifiInfoB3 != null ? wifiInfoB3.getLinkSpeed() : -1));
                WifiInfo wifiInfoB4 = p144gc.d.b(contextA);
                map.put("wifi_rx_link_speed", Integer.valueOf(wifiInfoB4 != null ? wifiInfoB4.getRxLinkSpeedMbps() : -1));
                WifiInfo wifiInfoB5 = p144gc.d.b(contextA);
                map.put("wifi_tx_link_speed", Integer.valueOf(wifiInfoB5 != null ? wifiInfoB5.getTxLinkSpeedMbps() : -1));
                WifiInfo wifiInfoB6 = p144gc.d.b(contextA);
                map.put("wifi_standard", Integer.valueOf(wifiInfoB6 != null ? wifiInfoB6.getWifiStandard() : 0));
                mVarG = m.g(map);
            } else {
                String simOperator2 = ((TelephonyManager) contextA.getSystemService("phone")).getSimOperator();
                if (simOperator2 == null || simOperator2.isEmpty()) {
                    mVarG = m.g(map);
                } else {
                    p144gc.d.d().getClass();
                    if (((p262mb.b) p262mb.a.f()).e(contextA)) {
                        map.put("mcc", p144gc.d.a(contextA) != null ? p144gc.d.a(contextA).substring(0, 3) : null);
                        map.put("mnc", p144gc.d.a(contextA) != null ? p144gc.d.a(contextA).substring(3) : null);
                        if (p262mb.a.c(contextA) == null || p262mb.a.c(contextA).getSimOperator() == null || p262mb.a.c(contextA).getSimOperator().isEmpty()) {
                            simOperator = null;
                        } else {
                            p262mb.a.c(contextA).getSimOperator();
                            simOperator = p262mb.a.c(contextA).getSimOperator();
                        }
                        map.put("sim_mcc_mnc", simOperator);
                        if (p262mb.a.c(contextA) == null || p262mb.a.c(contextA).getSimOperatorName() == null || p262mb.a.c(contextA).getSimOperatorName().isEmpty()) {
                            simOperatorName = null;
                        } else {
                            p262mb.a.c(contextA).getSimOperatorName();
                            simOperatorName = p262mb.a.c(contextA).getSimOperatorName();
                        }
                        map.put("sim_operatorname", simOperatorName);
                        if (p262mb.a.c(contextA) == null || p262mb.a.c(contextA).getNetworkOperatorName() == null || p262mb.a.c(contextA).getNetworkOperatorName().isEmpty()) {
                            networkOperatorName = null;
                        } else {
                            p262mb.a.c(contextA).getNetworkOperatorName();
                            networkOperatorName = p262mb.a.c(contextA).getNetworkOperatorName();
                        }
                        map.put("network_operatorname", networkOperatorName);
                        map.put("is_roaming", Boolean.valueOf(p262mb.a.c(contextA).isNetworkRoaming()));
                        p102ec.b bVar = p102ec.b.INSTANCE;
                        if (!bVar.p()) {
                            bVar.s();
                        }
                        i<d> iVarQ = bVar.q();
                        i<List<CellInfo>> iVarO = bVar.o();
                        i<SignalStrength> iVarR = bVar.r();
                        com.apple.android.music.metrics.e eVar = new com.apple.android.music.metrics.e(this, map);
                        Objects.requireNonNull(iVarR, "source3 is null");
                        Fh.a.b bVar2 = new Fh.a.b(eVar);
                        int i12 = p522zh.c.f87519a;
                        com.apple.android.music.library3.librarypin.j.i(i12, "bufferSize");
                        z zVar = new z(new p522zh.j[]{iVarQ, iVarO, iVarR}, bVar2, i12);
                        Objects.requireNonNull(zVar, "observable is null");
                        mVarG = new t(zVar, null);
                    } else {
                        mVarG = m.g(map);
                    }
                }
            }
        }
        return m.m(mVarI, mVarG, new a());
    }

    @Override // N8.j
    public final boolean e(Event event) {
        if (super.e(event) && C5107c.g()) {
            boolean zEquals = event.getEventType().equals(Event.EventType.pageRender);
            Map map = this.f13279c.f13298d;
            long jLongValue = ((Double) map.get(zEquals ? "sessionDurationPageRender" : "sessionDuration")).longValue();
            Context context = (Context) Oc.c.h().a().f2301a;
            float fCurrentTimeMillis = System.currentTimeMillis();
            Float fValueOf = Float.valueOf(O8.a.C0148a.a(context).getString("key_performance_metrics_session_start_time", String.valueOf(0.0f)));
            l.f(fValueOf, "valueOf(...)");
            if (fCurrentTimeMillis < fValueOf.floatValue() + jLongValue) {
                return true;
            }
            if (O8.a.C0148a.a(context).getBoolean("key_force_performance_metrics", false)) {
                O8.a.c(System.currentTimeMillis(), context);
                return true;
            }
            if (new Random().nextFloat() < ((Double) map.get(zEquals ? "samplingPercentageUsersPageRender" : "samplingPercentageUsers")).doubleValue()) {
                O8.a.c(System.currentTimeMillis(), context);
                return true;
            }
        }
        return false;
    }
}
