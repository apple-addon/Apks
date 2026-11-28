package com.apple.android.music.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.activities.SonosStorePageFragment;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.android.exoplayer2.C16311C;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Pair;

/* JADX INFO: renamed from: com.apple.android.music.utils.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15502J0 {

    /* JADX INFO: renamed from: a */
    public static final String f52519a = "studentVerified".toLowerCase();

    /* JADX INFO: renamed from: b */
    public static final HashSet f52520b = new HashSet(Arrays.asList("age", "cache-control", "cdnuuid", AppleHeaderName.ContentEncoding, "content-length", AppleHeaderName.ContentType, "date", "etag", "last-modified", "server", "strict-transport-security", AppleHeaderName.Vary, "via", "x-cache"));

    /* JADX INFO: renamed from: a */
    public static HashMap m19357a(Response response) {
        HashMap map = new HashMap();
        for (Pair<? extends String, ? extends Object> pair : response.getHeaders()) {
            String first = pair.getFirst();
            String string = pair.getSecond() != null ? pair.getSecond().toString() : null;
            if (string != null && !f52520b.contains(first.toLowerCase())) {
                map.put(first, string);
            }
        }
        map.toString();
        return map;
    }

    /* JADX INFO: renamed from: b */
    public static int m19358b(String str) {
        int i10;
        if ("goslo".equals(str)) {
            i10 = R.id.goslo_dialog_fragment;
        } else if ("subscriptionoffers".equals(str)) {
            i10 = R.id.offers_dialog_fragment;
        } else {
            i10 = ("subscribe".equals(str) || "student".equals(str) || "studentsubscriptionoffers".equals(str) || "upsell".equals(str) || "contextualUpsell".equals(str) || "sonosauth".equals(str) || "studentreverification".equals(str) || f52519a.equalsIgnoreCase(str) || "sdk_upsell".equals(str)) ? R.id.google_welcome_upsell_dialog_fragment : R.id.destination_none;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().getResources().getResourceName(i10);
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m19359c(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        if (!"splash".equals("upsell")) {
            bundle.putInt("startEnterTransition", R.anim.slide_up);
            bundle.putInt("startExitTransition", R.anim.activity_hold);
            bundle.putInt("finishEnterTransition", R.anim.activity_hold);
            bundle.putInt("finishExitTransition", R.anim.slide_down);
        }
        if (str != null) {
            bundle.putString("bag_key", str);
        } else if (str2 != null) {
            bundle.putString("url", str2);
        }
        bundle.putString("page_context", "upsell");
        bundle.putString("page_type", str);
        bundle.putString("current_tab", str3);
        bundle.putString("platform_data", null);
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    public static Intent m19360d(String str, String str2, String str3, String str4, String str5, HashMap map) {
        if (str3 == null) {
            str3 = "splash";
        }
        Bundle bundle = new Bundle();
        if (map != null) {
            if (map.containsKey("reason")) {
                bundle.putString("reason", (String) map.remove("reason"));
            }
            if (!map.isEmpty()) {
                for (String str6 : map.keySet()) {
                    try {
                        map.put(str6, URLEncoder.encode((String) map.get(str6), C16311C.UTF8_NAME));
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
                bundle.putSerializable("request_params", map);
            }
        }
        if (str != null) {
            bundle.putString("bag_key", str);
        } else if (str2 != null) {
            bundle.putString("url", str2);
        }
        Intent intent = new Intent();
        bundle.putString("page_context", str3);
        bundle.putString("page_type", str);
        bundle.putString("current_tab", str5);
        bundle.putString("platform_data", str4);
        bundle.putBoolean("is_store_page_intent", true);
        intent.putExtras(bundle);
        return intent;
    }

    /* JADX INFO: renamed from: e */
    public static Intent m19361e(Activity activity, String str, String str2, String str3, String str4, HashMap<String, String> map) {
        if (!str.equalsIgnoreCase("sonosauth")) {
            return m19360d(str, null, str2, str3, str4, map);
        }
        Intent intent = new Intent(activity, (Class<?>) SonosStorePageFragment.class);
        intent.putExtra("bag_key", "sonosauth");
        intent.putExtra("request_params", map);
        return intent;
    }

    /* JADX INFO: renamed from: f */
    public static Bundle m19362f(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putString("page_context", "upsell");
        bundle.putString("current_tab", str2);
        bundle.putBoolean("is_store_page_intent", true);
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    public static String m19363g(String str, HashMap map) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                builderBuildUpon.appendQueryParameter(str2, (String) map.get(str2));
            }
        }
        return builderBuildUpon.build().toString();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m19364h(Context context, String str) {
        return C15564i.m19439v(context) && m19365i(str);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m19365i(String str) {
        if (str == null) {
            return false;
        }
        if ("subscribe".equals(str) || "subscriptionoffers".equals(str)) {
            return true;
        }
        if ("contextualUpsell".equals(str)) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a();
            if (!C15597y.d.m19496c()) {
                return true;
            }
        }
        if ("upsell".equals(str)) {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a();
            if (!C15597y.d.m19496c()) {
                return true;
            }
        }
        return "student".equals(str) || "studentreverification".equals(str) || f52519a.equalsIgnoreCase(str) || "goslo".equals(str) || "studentsubscriptionoffers".equals(str) || "sdk_upsell".equals(str) || "sonosauth".equals(str);
    }
}
