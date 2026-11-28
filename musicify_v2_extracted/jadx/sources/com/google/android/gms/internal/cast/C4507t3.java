package com.google.android.gms.internal.cast;

import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p146ge.C4993b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4507t3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C4993b f53309i = new C4993b("FeatureUsageAnalytics", null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f53310j = "22.2.0";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static C4507t3 f53311k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4521v1 f53312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f53313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f53314c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f53319h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f53317f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f53318g = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HandlerC4496s0 f53316e = new HandlerC4496s0(Looper.getMainLooper());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W2 f53315d = new Runnable() { // from class: com.google.android.gms.internal.cast.W2
        @Override // java.lang.Runnable
        public final void run() {
            C4507t3 c4507t3 = this.f53024a;
            HashSet hashSet = c4507t3.f53317f;
            if (hashSet.isEmpty()) {
                return;
            }
            HashSet hashSet2 = c4507t3.f53318g;
            long j10 = true != hashSet2.equals(hashSet) ? 86400000L : 172800000L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = c4507t3.f53319h;
            if (j11 == 0 || jCurrentTimeMillis - j11 >= j10) {
                C4507t3.f53309i.a("Upload the feature usage report.", new Object[0]);
                Y2 y2P = Z2.p();
                String str = C4507t3.f53310j;
                y2P.e();
                ((Z2) y2P.f52922b).r(str);
                y2P.e();
                ((Z2) y2P.f52922b).q(c4507t3.f53314c);
                Z2 z10 = (Z2) y2P.g();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(hashSet);
                R2 r2P = S2.p();
                r2P.e();
                ((S2) r2P.f52922b).r(arrayList);
                r2P.e();
                ((S2) r2P.f52922b).q(z10);
                S2 s10 = (S2) r2P.g();
                C4428j3 c4428j3Q = C4436k3.q();
                c4428j3Q.e();
                ((C4436k3) c4428j3Q.f52922b).C(s10);
                c4507t3.f53312a.a((C4436k3) c4428j3Q.g(), BR.isPlayerVisible);
                SharedPreferences sharedPreferences = c4507t3.f53313b;
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (!hashSet2.equals(hashSet)) {
                    hashSet2.clear();
                    hashSet2.addAll(hashSet);
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        String string = Integer.toString(((N2) it.next()).a());
                        String strE = A.b.e("feature_usage_timestamp_reported_feature_", string);
                        if (!sharedPreferences.contains(strE)) {
                            strE = A.b.e("feature_usage_timestamp_detected_feature_", string);
                        }
                        String strE2 = A.b.e("feature_usage_timestamp_reported_feature_", string);
                        if (!TextUtils.equals(strE, strE2)) {
                            long j12 = sharedPreferences.getLong(strE, 0L);
                            editorEdit.remove(strE);
                            if (j12 != 0) {
                                editorEdit.putLong(strE2, j12);
                            }
                        }
                    }
                }
                c4507t3.f53319h = jCurrentTimeMillis;
                editorEdit.putLong("feature_usage_last_report_time", jCurrentTimeMillis).apply();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.gms.internal.cast.W2] */
    public C4507t3(SharedPreferences sharedPreferences, C4521v1 c4521v1, String str) {
        this.f53313b = sharedPreferences;
        this.f53312a = c4521v1;
        this.f53314c = str;
    }

    public static void a(N2 n10) {
        C4507t3 c4507t3;
        if (!C4521v1.f53335k || (c4507t3 = f53311k) == null) {
            return;
        }
        String string = Integer.toString(n10.a());
        SharedPreferences sharedPreferences = c4507t3.f53313b;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        String strE = A.b.e("feature_usage_timestamp_reported_feature_", string);
        if (!sharedPreferences.contains(strE)) {
            strE = A.b.e("feature_usage_timestamp_detected_feature_", string);
        }
        editorEdit.putLong(strE, System.currentTimeMillis()).apply();
        c4507t3.f53317f.add(n10);
        c4507t3.f53316e.post(c4507t3.f53315d);
    }

    public static N2 c(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    return N2.DEVELOPER_FEATURE_FLAG_UNKNOWN;
                case 1:
                    return N2.CAF_CAST_BUTTON;
                case 2:
                    return N2.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return N2.CAF_MINI_CONTROLLER;
                case 4:
                    return N2.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return N2.CAST_CONTEXT;
                case 6:
                    return N2.IMAGE_CACHE;
                case 7:
                    return N2.IMAGE_PICKER;
                case 8:
                    return N2.AD_BREAK_PARSER;
                case 9:
                    return N2.UI_STYLE;
                case 10:
                    return N2.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return N2.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return N2.PAUSE_CONTROLLER;
                case 13:
                    return N2.SEEK_CONTROLLER;
                case 14:
                    return N2.STREAM_VOLUME;
                case 15:
                    return N2.UI_MEDIA_CONTROLLER;
                case 16:
                    return N2.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return N2.PRECACHE;
                case 18:
                    return N2.INSTRUCTIONS_VIEW;
                case 19:
                    return N2.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return N2.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return N2.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return N2.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return N2.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return N2.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return N2.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return N2.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return N2.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return N2.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return N2.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return N2.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return N2.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return N2.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return N2.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return N2.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return N2.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return N2.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return N2.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return N2.CAST_BUTTON_DELEGATE;
                case 39:
                    return N2.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return N2.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return N2.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return N2.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return N2.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return N2.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return N2.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return N2.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return N2.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return N2.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return N2.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return N2.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return N2.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return N2.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return N2.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return N2.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return N2.CAF_MEDIA_NOTIFICATION_PROXY;
                case 56:
                    return N2.REMOTE_CONNECTION_MANAGER_ACQUIRED;
                case 57:
                    return N2.REMOTE_CONNECTION_CALLBACK_SET;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
            return N2.DEVELOPER_FEATURE_FLAG_UNKNOWN;
        }
    }

    public final void b(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f53313b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }
}
