package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import com.apple.android.music.playback.C13449BR;
import ge.C18732b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p000A.C0001b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16873t3 {

    /* JADX INFO: renamed from: i */
    public static final C18732b f54750i = new C18732b("FeatureUsageAnalytics", null);

    /* JADX INFO: renamed from: j */
    public static final String f54751j = "22.2.0";

    /* JADX INFO: renamed from: k */
    public static C16873t3 f54752k;

    /* JADX INFO: renamed from: a */
    public final C16889v1 f54753a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f54754b;

    /* JADX INFO: renamed from: c */
    public final String f54755c;

    /* JADX INFO: renamed from: h */
    public long f54760h;

    /* JADX INFO: renamed from: f */
    public final HashSet f54758f = new HashSet();

    /* JADX INFO: renamed from: g */
    public final HashSet f54759g = new HashSet();

    /* JADX INFO: renamed from: e */
    public final HandlerC16861s0 f54757e = new HandlerC16861s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: d */
    public final RunnableC16669W2 f54756d = new Runnable() { // from class: com.google.android.gms.internal.cast.W2
        @Override // java.lang.Runnable
        public final void run() {
            C16873t3 c16873t3 = this.f54460a;
            HashSet hashSet = c16873t3.f54758f;
            if (hashSet.isEmpty()) {
                return;
            }
            HashSet hashSet2 = c16873t3.f54759g;
            long j10 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = c16873t3.f54760h;
            if (j11 == 0 || jCurrentTimeMillis - j11 >= j10) {
                C16873t3.f54750i.m24856a("Upload the feature usage report.", new Object[0]);
                C16685Y2 c16685y2M20478p = C16693Z2.m20478p();
                String str = C16873t3.f54751j;
                c16685y2M20478p.m20396e();
                ((C16693Z2) c16685y2M20478p.f54358b).m20480r(str);
                c16685y2M20478p.m20396e();
                ((C16693Z2) c16685y2M20478p.f54358b).m20479q(c16873t3.f54755c);
                C16693Z2 c16693z2 = (C16693Z2) c16685y2M20478p.m20398g();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(hashSet);
                C16629R2 c16629r2M20454p = C16637S2.m20454p();
                c16629r2M20454p.m20396e();
                ((C16637S2) c16629r2M20454p.f54358b).m20456r(arrayList);
                c16629r2M20454p.m20396e();
                ((C16637S2) c16629r2M20454p.f54358b).m20455q(c16693z2);
                C16637S2 c16637s2 = (C16637S2) c16629r2M20454p.m20398g();
                C16783j3 c16783j3M20577q = C16792k3.m20577q();
                c16783j3M20577q.m20396e();
                ((C16792k3) c16783j3M20577q.f54358b).m20581C(c16637s2);
                c16873t3.f54753a.m20706a((C16792k3) c16783j3M20577q.m20398g(), C13449BR.isPlayerVisible);
                SharedPreferences sharedPreferences = c16873t3.f54754b;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (!hashSet2.equals(hashSet)) {
                    hashSet2.clear();
                    hashSet2.addAll(hashSet);
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        String string = Integer.toString(((EnumC16598N2) it.next()).m20447a());
                        String strM5e = C0001b.m5e("feature_usage_timestamp_reported_feature_", string);
                        if (!sharedPreferences.contains(strM5e)) {
                            strM5e = C0001b.m5e("feature_usage_timestamp_detected_feature_", string);
                        }
                        String strM5e2 = C0001b.m5e("feature_usage_timestamp_reported_feature_", string);
                        if (!TextUtils.equals(strM5e, strM5e2)) {
                            long j12 = sharedPreferences.getLong(strM5e, 0L);
                            editorEdit.remove(strM5e);
                            if (j12 != 0) {
                                editorEdit.putLong(strM5e2, j12);
                            }
                        }
                    }
                }
                c16873t3.f54760h = jCurrentTimeMillis;
                editorEdit.putLong("feature_usage_last_report_time", jCurrentTimeMillis).apply();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.gms.internal.cast.W2] */
    public C16873t3(SharedPreferences sharedPreferences, C16889v1 c16889v1, String str) {
        this.f54754b = sharedPreferences;
        this.f54753a = c16889v1;
        this.f54755c = str;
    }

    /* JADX INFO: renamed from: a */
    public static void m20686a(EnumC16598N2 enumC16598N2) {
        C16873t3 c16873t3;
        if (!C16889v1.f54776k || (c16873t3 = f54752k) == null) {
            return;
        }
        String string = Integer.toString(enumC16598N2.m20447a());
        SharedPreferences sharedPreferences = c16873t3.f54754b;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strM5e = C0001b.m5e("feature_usage_timestamp_reported_feature_", string);
        if (!sharedPreferences.contains(strM5e)) {
            strM5e = C0001b.m5e("feature_usage_timestamp_detected_feature_", string);
        }
        editorEdit.putLong(strM5e, System.currentTimeMillis()).apply();
        c16873t3.f54758f.add(enumC16598N2);
        c16873t3.f54757e.post(c16873t3.f54756d);
    }

    /* JADX INFO: renamed from: c */
    public static EnumC16598N2 m20687c(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    return EnumC16598N2.DEVELOPER_FEATURE_FLAG_UNKNOWN;
                case 1:
                    return EnumC16598N2.CAF_CAST_BUTTON;
                case 2:
                    return EnumC16598N2.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return EnumC16598N2.CAF_MINI_CONTROLLER;
                case 4:
                    return EnumC16598N2.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return EnumC16598N2.CAST_CONTEXT;
                case 6:
                    return EnumC16598N2.IMAGE_CACHE;
                case 7:
                    return EnumC16598N2.IMAGE_PICKER;
                case 8:
                    return EnumC16598N2.AD_BREAK_PARSER;
                case 9:
                    return EnumC16598N2.UI_STYLE;
                case 10:
                    return EnumC16598N2.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return EnumC16598N2.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return EnumC16598N2.PAUSE_CONTROLLER;
                case 13:
                    return EnumC16598N2.SEEK_CONTROLLER;
                case 14:
                    return EnumC16598N2.STREAM_VOLUME;
                case 15:
                    return EnumC16598N2.UI_MEDIA_CONTROLLER;
                case 16:
                    return EnumC16598N2.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return EnumC16598N2.PRECACHE;
                case 18:
                    return EnumC16598N2.INSTRUCTIONS_VIEW;
                case 19:
                    return EnumC16598N2.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return EnumC16598N2.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return EnumC16598N2.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return EnumC16598N2.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return EnumC16598N2.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return EnumC16598N2.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return EnumC16598N2.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return EnumC16598N2.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return EnumC16598N2.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return EnumC16598N2.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return EnumC16598N2.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return EnumC16598N2.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return EnumC16598N2.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return EnumC16598N2.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return EnumC16598N2.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return EnumC16598N2.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return EnumC16598N2.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return EnumC16598N2.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return EnumC16598N2.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return EnumC16598N2.CAST_BUTTON_DELEGATE;
                case 39:
                    return EnumC16598N2.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return EnumC16598N2.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return EnumC16598N2.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return EnumC16598N2.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return EnumC16598N2.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return EnumC16598N2.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return EnumC16598N2.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return EnumC16598N2.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return EnumC16598N2.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return EnumC16598N2.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return EnumC16598N2.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return EnumC16598N2.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return EnumC16598N2.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return EnumC16598N2.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return EnumC16598N2.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return EnumC16598N2.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return EnumC16598N2.CAF_MEDIA_NOTIFICATION_PROXY;
                case 56:
                    return EnumC16598N2.REMOTE_CONNECTION_MANAGER_ACQUIRED;
                case 57:
                    return EnumC16598N2.REMOTE_CONNECTION_CALLBACK_SET;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
            return EnumC16598N2.DEVELOPER_FEATURE_FLAG_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m20688b(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f54754b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }
}
