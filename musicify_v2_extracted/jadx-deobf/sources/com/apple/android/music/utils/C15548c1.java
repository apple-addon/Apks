package com.apple.android.music.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.connect.activity.ConnectPostDetailPageActivity;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import java.util.Objects;
import p000A.C0001b;
import p067D1.C0767v;
import p138G8.C1592m;
import p150H.C1787a;
import p262M9.C3674s;
import p347Qb.C4777a;
import p487Xa.C7754c;
import p710j8.C19360w;
import p712ja.C19403T0;
import p712ja.C19418a1;

/* JADX INFO: renamed from: com.apple.android.music.utils.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C15548c1 {

    /* JADX INFO: renamed from: a */
    public static final C15551d1 f52620a = new C15551d1();

    /* JADX WARN: Code duplicated, block: B:104:0x028d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0291  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:112:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:115:0x0301  */
    /* JADX WARN: Code duplicated, block: B:116:0x0315  */
    /* JADX WARN: Code duplicated, block: B:117:0x032f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0342  */
    /* JADX WARN: Code duplicated, block: B:119:0x035e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0374  */
    /* JADX WARN: Code duplicated, block: B:122:0x0388 A[PHI: r7
      0x0388: PHI (r7v38 android.content.Intent) = 
      (r7v3 android.content.Intent)
      (r7v5 android.content.Intent)
      (r7v9 android.content.Intent)
      (r7v9 android.content.Intent)
      (r7v9 android.content.Intent)
      (r7v14 android.content.Intent)
      (r7v15 android.content.Intent)
      (r7v15 android.content.Intent)
      (r7v17 android.content.Intent)
      (r7v17 android.content.Intent)
      (r7v17 android.content.Intent)
      (r7v18 android.content.Intent)
      (r7v18 android.content.Intent)
      (r7v20 android.content.Intent)
      (r7v24 android.content.Intent)
      (r7v26 android.content.Intent)
      (r7v27 android.content.Intent)
      (r7v28 android.content.Intent)
      (r7v28 android.content.Intent)
      (r7v28 android.content.Intent)
      (r7v29 android.content.Intent)
      (r7v33 android.content.Intent)
      (r7v36 android.content.Intent)
      (r7v39 android.content.Intent)
     binds: [B:224:0x07ee, B:220:0x0795, B:200:0x06d4, B:201:0x06d6, B:204:0x06de, B:195:0x0647, B:183:0x05b1, B:185:0x05b7, B:176:0x0585, B:178:0x0590, B:180:0x0596, B:171:0x055d, B:173:0x0563, B:168:0x053d, B:154:0x04af, B:140:0x041a, B:131:0x03e9, B:129:0x03c7, B:128:0x03b4, B:125:0x0397, B:121:0x0374, B:241:?, B:240:?, B:104:0x028d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:123:0x038b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0397  */
    /* JADX WARN: Code duplicated, block: B:126:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:128:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:129:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:130:0x03df  */
    /* JADX WARN: Code duplicated, block: B:132:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:137:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:139:0x0410  */
    /* JADX WARN: Code duplicated, block: B:141:0x041c  */
    /* JADX WARN: Code duplicated, block: B:146:0x042d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0440  */
    /* JADX WARN: Code duplicated, block: B:150:0x044f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0475  */
    /* JADX WARN: Code duplicated, block: B:152:0x048f  */
    /* JADX WARN: Code duplicated, block: B:153:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:155:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:160:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:163:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:164:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:165:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:166:0x051d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0537  */
    /* JADX WARN: Code duplicated, block: B:169:0x053f  */
    /* JADX WARN: Code duplicated, block: B:170:0x0553  */
    /* JADX WARN: Code duplicated, block: B:175:0x057b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0587  */
    /* JADX WARN: Code duplicated, block: B:182:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:192:0x0604  */
    /* JADX WARN: Code duplicated, block: B:193:0x061e  */
    /* JADX WARN: Code duplicated, block: B:194:0x0634  */
    /* JADX WARN: Code duplicated, block: B:195:0x0647  */
    /* JADX WARN: Code duplicated, block: B:196:0x0659  */
    /* JADX WARN: Code duplicated, block: B:197:0x0678  */
    /* JADX WARN: Code duplicated, block: B:198:0x069d  */
    /* JADX WARN: Code duplicated, block: B:199:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:215:0x071f  */
    /* JADX WARN: Code duplicated, block: B:216:0x072a  */
    /* JADX WARN: Code duplicated, block: B:217:0x0744  */
    /* JADX WARN: Code duplicated, block: B:218:0x0767  */
    /* JADX WARN: Code duplicated, block: B:219:0x0781  */
    /* JADX WARN: Code duplicated, block: B:220:0x0795  */
    /* JADX WARN: Code duplicated, block: B:221:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:222:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:223:0x07df  */
    /* JADX WARN: Code duplicated, block: B:225:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:226:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:227:0x0810  */
    /* JADX WARN: Code duplicated, block: B:228:0x0826  */
    /* JADX WARN: Code duplicated, block: B:229:0x083c  */
    /* JADX WARN: Code duplicated, block: B:230:0x0852  */
    /* JADX WARN: Code duplicated, block: B:231:0x086c  */
    /* JADX WARN: Code duplicated, block: B:232:0x088a  */
    /* JADX WARN: Code duplicated, block: B:234:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:240:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0131  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d8  */
    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x00fe. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    public static C3674s.a m19391a(Context context, Uri uri, boolean z10) {
        Class<?> cls;
        Bundle bundle;
        Intent intentM2676a;
        Intent intent;
        Intent intent2;
        boolean zM19439v;
        Intent intentM2676a2;
        Class<?> cls2;
        String string;
        String lastPathSegment;
        Class<?> cls3;
        String string2;
        String lastPathSegment2;
        Class<?> cls4;
        String string3;
        String lastPathSegment3;
        Class<?> cls5;
        SubscriptionStatusFamily subscriptionStatusFamilyM25764e;
        Class<?> cls6;
        String string4;
        Class<?> cls7;
        int i10;
        String queryParameter;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b != null) {
            if (uri.toString().contains(bagConfigM3016b.getFinanceAppBaseUrl())) {
                int iMatch = new C15551d1().f52626a.match(uri);
                Objects.toString(uri);
                String str = iMatch != 21 ? iMatch != 72 ? null : "subscriptionoffers" : "subscribe";
                C15502J0.m19364h(context, str);
                if (!C15502J0.m19364h(context, str)) {
                    Bundle bundleM19362f = C15502J0.m19362f(uri.toString(), null);
                    bundleM19362f.putInt("intent_destination_id", R.id.store_page_fragment_dialog);
                    return new C3674s.a(bundleM19362f);
                }
                int iM19358b = C15502J0.m19358b(str);
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                AppleMusicApplication.C10541a.m15193a().getResources().getResourceName(iM19358b);
                if (iM19358b == R.id.destination_none) {
                    return null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("intent_destination_id", iM19358b);
                bundle2.putString(Event.PAGE_TYPE, str);
                return new C3674s.a(bundle2);
            }
        }
        Bundle bundle3 = new Bundle();
        f52620a.m19393b(uri, bundle3);
        int i11 = bundle3.getInt("page_code", -1);
        Intent intent3 = new Intent(context, (Class<?>) MainContentActivity.class);
        intent3.putExtra("intent_destination_id", R.id.top_level_home_page);
        intent3.setFlags(131072);
        String str2 = "intent_key_parse_response_for_link";
        if (i11 == 15) {
            cls = MainContentActivity.class;
            str2 = "intent_key_parse_response_for_link";
            bundle3.putInt("intent_destination_id", R.id.top_level_home_page);
        } else if (i11 != 33) {
            cls = MainContentActivity.class;
            if (i11 != 46 && i11 != 48) {
                if (i11 != 60) {
                    if (i11 == 62) {
                        bundle3.putInt("intent_destination_id", R.id.action_account_settings);
                    } else if (i11 == 19) {
                        bundle3.putInt("intent_destination_id", R.id.top_level_radio_page);
                    } else if (i11 == 20) {
                        bundle3.putInt("intent_start_navigation_tab", R.id.top_level_radio_page);
                        bundle3.putBoolean("intent_key_parse_response_for_link", true);
                        bundle3.putInt("intent_destination_id", R.id.action_grouping_fragment);
                        bundle3.putString("url", bundle3.getString("content_uri"));
                    } else if (i11 == 37) {
                        bundle3.putInt("intent_start_navigation_tab", R.id.top_level_new_page);
                        bundle3.putInt("intent_destination_id", R.id.action_top_chart);
                        bundle3.putString("url", bundle3.getString("content_uri"));
                    } else if (i11 == 38) {
                        bundle3.putInt("intent_destination_id", R.id.top_level_new_page);
                    } else if (i11 == 51) {
                        bundle3.putInt("intent_destination_id", R.id.action_account_settings);
                    } else if (i11 == 52) {
                        bundle3.putInt("intent_destination_id", R.id.settings_notifications);
                    } else if (i11 == 64) {
                        bundle3.putInt("intent_start_navigation_tab", R.id.top_level_new_page);
                        bundle3.putInt("intent_destination_id", R.id.curator_label_fragment);
                        bundle3.putString("url", bundle3.getString("content_uri"));
                    } else if (i11 == 65) {
                        bundle3.putInt("intent_start_navigation_tab", R.id.top_level_new_page);
                        bundle3.putInt("intent_destination_id", R.id.action_multi_room);
                        bundle3.putString("url", bundle3.getString("content_uri"));
                    } else if (i11 == 69) {
                        bundle3.putInt("fragment_requestcode", 1001);
                    } else if (i11 != 70) {
                        switch (i11) {
                            case 26:
                                bundle3.putInt("intent_start_navigation_tab", R.id.top_level_new_page);
                                bundle3.putInt("intent_destination_id", R.id.action_multi_room);
                                bundle3.putString("url", bundle3.getString("content_uri"));
                                break;
                            case 27:
                                bundle3.putInt("intent_start_navigation_tab", R.id.top_level_new_page);
                                bundle3.putInt("intent_destination_id", R.id.action_grouping_fragment);
                                bundle3.putString("url", bundle3.getString("content_uri"));
                                break;
                            case 28:
                                bundle3.putInt("intent_start_navigation_tab", R.id.top_level_new_page);
                                bundle3.putInt("intent_destination_id", R.id.action_room);
                                bundle3.putString("url", bundle3.getString("content_uri"));
                                break;
                            default:
                                str2 = "intent_key_parse_response_for_link";
                                break;
                        }
                    } else {
                        String string5 = bundle3.getString("content_uri");
                        if (string5 == null || (queryParameter = Uri.parse(string5).getQueryParameter("p")) == null || queryParameter.isEmpty()) {
                            str2 = "intent_key_parse_response_for_link";
                        } else {
                            bundle3.putInt("intent_destination_id", R.id.top_level_home_page);
                            bundle3.putString("intent_key_open_share_play_dialog_path", queryParameter);
                            bundle3.putString("intent_key_open_share_entry_url", bundle3.getString("content_uri"));
                        }
                    }
                    bundle = bundle3;
                    str2 = "intent_key_parse_response_for_link";
                } else {
                    str2 = "intent_key_parse_response_for_link";
                    bundle = null;
                }
                if (bundle == null && i11 != 68) {
                    Intent intent4 = z10 ? null : intent3;
                    C3674s.a aVar = new C3674s.a();
                    aVar.f12520b = intent4;
                    aVar.f12519a = bundle;
                    if (intent4 != null) {
                        intent4.putExtras(bundle);
                    }
                    return aVar;
                }
                switch (i11) {
                    case 12:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.action_album_legacy);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intentM2676a.putExtra("highlightItemId", bundle3.getString("item_id"));
                        if ("*/lyrics/*".equals(bundle3.getString("page_type"))) {
                            intentM2676a.putExtra("metrics_page_url", bundle3.getString("metrics_content_uri"));
                            intentM2676a.putExtra("com.android.apple.music.INTENT_KEY_INSTALL_REFERRER_URI", "*/lyrics/*");
                        }
                        intent = intentM2676a;
                        break;
                    case 13:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.artist_fragment);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intentM2676a.putExtra("intent_key_content_type", 6);
                        intent = intentM2676a;
                        break;
                    case 14:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.action_playlist);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 15:
                        intent = new Intent(context, cls);
                        intent.putExtra("intent_destination_id", R.id.top_level_home_page);
                        intent.setFlags(131072);
                        break;
                    case 16:
                    case 17:
                    case 29:
                    case 34:
                    case 39:
                    case 41:
                    case 42:
                    case 47:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 62:
                    case 65:
                    case 70:
                    case 72:
                    case 75:
                    default:
                        intent2 = intent3;
                        intent = intent2;
                        break;
                    case 18:
                        intent = new Intent(context, cls);
                        intent.putExtra("intent_destination_id", R.id.top_level_library_page);
                        intent.setFlags(131072);
                        break;
                    case 19:
                        intent = new Intent(context, cls);
                        intent.setFlags(131072);
                        intent.putExtra("intent_destination_id", R.id.top_level_radio_page);
                        break;
                    case 20:
                        intent = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_radio_page);
                        intent.putExtra(str2, true);
                        intent.putExtra("intent_destination_id", R.id.action_grouping_fragment);
                        break;
                    case 21:
                        intent2 = intent3;
                        C4777a.f15977a.getClass();
                        if (C4777a.m7054h()) {
                            intent = intent2;
                        } else {
                            intent = new Intent(context, (Class<?>) AccountSettingsSubscriptionActivity.class);
                        }
                        break;
                    case 22:
                        intentM2676a = C1592m.m2676a(context, ConnectPostDetailPageActivity.class, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 23:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.curator_label_fragment);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intentM2676a.putExtra("intent_key_content_type", 11);
                        intent = intentM2676a;
                        break;
                    case 24:
                        intent2 = intent3;
                        bundle3.putString("url", bundle3.getString("content_uri"));
                        intent2.putExtra("intent_destination_id", R.id.family_invite_fragment);
                        intent2.putExtra("intent_start_navigation_tab", R.id.top_level_home_page);
                        intent = intent2;
                        break;
                    case 25:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_home_page);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 26:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.action_multi_room);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 27:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.action_grouping_fragment);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intentM2676a.putExtra("intent_key_view_grouping_id", bundle3.getString("item_id"));
                        intent = intentM2676a;
                        break;
                    case 28:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_radio_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.action_room);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 30:
                        intent = new Intent(context, (Class<?>) AccountSettingsSubscriptionActivity.class);
                        break;
                    case 31:
                        Class<?> cls8 = cls;
                        intent2 = intent3;
                        zM19439v = C15564i.m19439v(context);
                        boolean zM19438u = C15564i.m19438u();
                        C0767v.m1394e().m26791a().isLoggedIn();
                        String string6 = bundle3.getString("content_uri");
                        if (zM19439v && zM19438u && C0001b.m7g()) {
                            Uri uri2 = Uri.parse(string6);
                            String queryParameter2 = uri2.getQueryParameter("code");
                            String queryParameter3 = uri2.getQueryParameter("returnPath");
                            if (queryParameter2 == null && queryParameter3 != null) {
                                queryParameter2 = Uri.parse(queryParameter3).getQueryParameter("code");
                            }
                            bundle3.getString("content_uri");
                            intent = new Intent(context, cls8);
                            intent.putExtra("intent_destination_id", R.id.top_level_home_page);
                            if (queryParameter2 != null && !queryParameter2.isEmpty()) {
                                bundle3.putString("intent_fragment_redeem_code", queryParameter2);
                            }
                            bundle3.putInt("dialog_destination_id", R.id.amplify_redeem_code_fragment);
                        } else {
                            intent = intent2;
                        }
                        break;
                    case 32:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.video_detail_fragment);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 33:
                        Intent intent5 = new Intent(context, cls);
                        intent5.setFlags(131072);
                        intent5.putExtra("intent_destination_id", R.id.top_level_radio_page);
                        intent5.putExtra("url", bundle3.getString("content_uri"));
                        intent5.putExtra("intent_key_play_content_url", bundle3.getString("content_uri"));
                        intent = intent5;
                        break;
                    case 35:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.curator_label_fragment);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intentM2676a.putExtra("intent_key_content_type", 10);
                        intent = intentM2676a;
                        break;
                    case 36:
                        intent2 = intent3;
                        intent2.putExtra("page_code", 36);
                        intent2.putExtra("url", bundle3.getString("content_uri"));
                        intent = intent2;
                        break;
                    case 37:
                        intent = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intent.putExtra("intent_destination_id", R.id.action_top_chart);
                        break;
                    case 38:
                    case 40:
                        intent = new Intent(context, cls);
                        intent.putExtra("intent_destination_id", R.id.top_level_new_page);
                        intent.setFlags(131072);
                        break;
                    case 43:
                    case 44:
                    case 45:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.shows_fragment);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 46:
                        Class<?> cls9 = cls;
                        intent2 = intent3;
                        if (C19403T0.m25714b() || !C7754c.m10237e()) {
                            intent = intent2;
                        } else {
                            String string7 = bundle3.getString("item_id");
                            String string8 = bundle3.getString("actionType");
                            String string9 = bundle3.getString("moduleType");
                            if ("seeAll".equals(string8)) {
                                intentM2676a2 = C1592m.m2676a(context, cls9, "intent_start_navigation_tab", R.id.top_level_home_page);
                                intentM2676a2.putExtra("intent_destination_id", R.id.action_social_profile_room);
                                intentM2676a2.putExtra("KEY_SOCIAL_PROFILE_MODULE_TYPE", string9);
                                intentM2676a2.putExtra("url", bundle3.getString("content_uri"));
                            } else {
                                intentM2676a2 = C1592m.m2676a(context, cls9, "intent_start_navigation_tab", R.id.top_level_home_page);
                                intentM2676a2.putExtra("intent_destination_id", R.id.action_social_profile);
                                intentM2676a2.putExtra("url", bundle3.getString("content_uri"));
                            }
                            intent = intentM2676a2;
                            intent.putExtra("key_profile_id", string7);
                        }
                        break;
                    case 48:
                        Class<?> cls10 = cls;
                        intent2 = intent3;
                        if (C19403T0.m25714b()) {
                            C4777a.f15977a.getClass();
                            if (C4777a.m7054h() && !C19418a1.m25765f()) {
                                intent = C1592m.m2676a(context, cls10, "intent_start_navigation_tab", R.id.top_level_home_page);
                                intent.putExtra("intent_destination_id", R.id.social_profile_follow_fragment);
                            } else {
                                intent = intent2;
                            }
                        } else {
                            intent = intent2;
                        }
                        break;
                    case 49:
                        Class<?> cls11 = cls;
                        intent2 = intent3;
                        if (C19403T0.m25714b() && C7754c.m10237e()) {
                            intentM2676a = C1592m.m2676a(context, cls11, "intent_start_navigation_tab", R.id.top_level_home_page);
                            intentM2676a.putExtra("intent_destination_id", R.id.action_social_profile);
                            intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                            intent = intentM2676a;
                        } else {
                            intent = intent2;
                        }
                        break;
                    case 50:
                    case 60:
                        intent2 = intent3;
                        if (context instanceof StoreBaseActivity) {
                            intent = intent2;
                        } else {
                            new C15502J0();
                            intent = C15502J0.m19360d(null, bundle3.getString("content_uri"), null, null, null, null);
                        }
                        break;
                    case 55:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_home_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.action_playlist);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 56:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.curator_label_fragment);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intentM2676a.putExtra("intent_key_content_type", 45);
                        intent = intentM2676a;
                        break;
                    case 57:
                    case 58:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_destination_id", R.id.top_level_radio_page);
                        intentM2676a.putExtra("page_code", i11);
                        intentM2676a.putExtra("intent_key_play_content_url", bundle3.getString("content_uri"));
                        intentM2676a.putExtra("intent_key_is_url_from_user_tap", bundle3.getBoolean("intent_key_is_url_from_user_tap"));
                        intent = intentM2676a;
                        break;
                    case 59:
                        cls2 = cls;
                        intent2 = intent3;
                        string = bundle3.getString("content_uri");
                        if (string != null) {
                            intent = intent2;
                        } else {
                            lastPathSegment = Uri.parse(string).getLastPathSegment();
                            if (lastPathSegment != null || lastPathSegment.isEmpty()) {
                                lastPathSegment = null;
                            }
                            intent = C1592m.m2676a(context, cls2, "intent_start_navigation_tab", R.id.top_level_library_page);
                            if (lastPathSegment != null) {
                                intent.putExtra("intent_destination_id", R.id.action_playlist);
                                intent.putExtra("cloudUId", lastPathSegment);
                                intent.putExtra("launchMode", 1);
                            }
                        }
                        break;
                    case 61:
                        intent = new Intent(context, cls);
                        intent.putExtra("intent_destination_id", R.id.top_level_search_page);
                        intent.setFlags(131072);
                        break;
                    case 63:
                        intent = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intent.putExtra("intent_destination_id", R.id.action_song);
                        intent.putExtra("highlightItemId", bundle3.getString("item_id"));
                        break;
                    case 64:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.curator_label_fragment);
                        intentM2676a.putExtra("adamId", bundle3.getString("item_id"));
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intentM2676a.putExtra("intent_key_content_type", 12);
                        intent = intentM2676a;
                        break;
                    case 66:
                        cls3 = cls;
                        intent2 = intent3;
                        string2 = bundle3.getString("content_uri");
                        if (string2 != null) {
                            intent = intent2;
                        } else {
                            lastPathSegment2 = Uri.parse(string2).getLastPathSegment();
                            if (lastPathSegment2 != null || lastPathSegment2.isEmpty()) {
                                lastPathSegment2 = null;
                            }
                            intent = new Intent(context, cls3);
                            intent.addFlags(536870912);
                            intent.putExtra("intent_start_navigation_tab", R.id.top_level_library_page);
                            if (lastPathSegment2 != null) {
                                intent.putExtra("intent_destination_id", R.id.action_album_legacy);
                                intent.putExtra("launchMode", 1);
                                intent.putExtra("cloudUId", lastPathSegment2);
                            }
                        }
                        break;
                    case 67:
                        cls4 = cls;
                        intent2 = intent3;
                        string3 = bundle3.getString("content_uri");
                        if (string3 != null) {
                            intent = intent2;
                        } else {
                            lastPathSegment3 = Uri.parse(string3).getLastPathSegment();
                            if (lastPathSegment3 != null || lastPathSegment3.isEmpty()) {
                                lastPathSegment3 = null;
                            }
                            intent = C1592m.m2676a(context, cls4, "intent_start_navigation_tab", R.id.top_level_new_page);
                            intent.putExtra("intent_destination_id", R.id.action_id_room);
                            intent.putExtra("item_id", lastPathSegment3);
                        }
                        break;
                    case 68:
                        cls5 = cls;
                        MusicReason musicReasonM25767h = C19418a1.m25767h();
                        subscriptionStatusFamilyM25764e = C19418a1.m25764e();
                        Objects.toString(musicReasonM25767h);
                        Objects.toString(subscriptionStatusFamilyM25764e);
                        if (subscriptionStatusFamilyM25764e == null) {
                            intent2 = intent3;
                            intent2.setClass(context, cls5);
                            intent2.putExtra("intent_destination_id", R.id.top_level_home_page);
                            intent2.putExtra("intent_close_offers_if_subscribed", true);
                            intent2.setFlags(131072);
                        } else {
                            intent2 = intent3;
                            subscriptionStatusFamilyM25764e.toString();
                            if (!subscriptionStatusFamilyM25764e.getHasFamily()) {
                                Bundle bundle4 = new Bundle();
                                bundle4.putBoolean("intent_close_offers_if_subscribed", true);
                                bundle4.putInt("intent_destination_id", R.id.family_setup_fragment);
                                C3674s.m5701a(context, new C3674s.a(bundle4));
                            } else if (subscriptionStatusFamilyM25764e.getHasFamilyGreaterThanOneMember()) {
                                intent2.setClass(context, cls5);
                                intent2.putExtra("intent_destination_id", R.id.top_level_home_page);
                                intent2.putExtra("intent_close_offers_if_subscribed", true);
                                intent2.setFlags(131072);
                            } else {
                                Bundle bundle5 = new Bundle();
                                bundle5.putBoolean("intent_close_offers_if_subscribed", true);
                                bundle5.putInt("intent_destination_id", R.id.family_info_fragment);
                                C3674s.m5701a(context, new C3674s.a(bundle5));
                            }
                        }
                        intent = intent2;
                        break;
                    case 69:
                        bundle3.getString("content_uri");
                        new C15502J0();
                        intent = C15502J0.m19360d(null, bundle3.getString("content_uri"), null, null, null, null);
                        break;
                    case 71:
                        intent = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_library_page);
                        intent.putExtra("intent_key_start_mli", true);
                        break;
                    case 73:
                        intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_home_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.replay_in_app_fragment);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intent = intentM2676a;
                        break;
                    case 74:
                        cls6 = cls;
                        if (C19360w.m25663c()) {
                            intent2 = intent3;
                            intent = intent2;
                        } else {
                            intentM2676a = new Intent(context, cls6);
                            string4 = bundle3.getString("item_id");
                            if (string4 != null) {
                                intentM2676a.putExtra("adamId", string4);
                                intentM2676a.putExtra("intent_start_navigation_tab", R.id.top_level_home_page);
                                intentM2676a.putExtra("intent_destination_id", R.id.concert_details);
                                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                            } else {
                                intentM2676a.putExtra("intent_start_navigation_tab", R.id.top_level_home_page);
                                intentM2676a.putExtra("intent_destination_id", R.id.concert_hub);
                                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                            }
                            intent = intentM2676a;
                        }
                        break;
                    case 76:
                        cls7 = cls;
                        if (C19360w.m25663c()) {
                            intent2 = intent3;
                            intent = intent2;
                        } else {
                            intentM2676a = new Intent(context, cls7);
                            intentM2676a.putExtra("adamId", bundle3.getString("item_id"));
                            intentM2676a.putExtra("intent_start_navigation_tab", R.id.top_level_home_page);
                            intentM2676a.putExtra("intent_destination_id", R.id.artist_concert_path_room);
                            intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                            intent = intentM2676a;
                        }
                        break;
                    case 77:
                        intentM2676a = C1592m.m2676a(context, cls, "dialog_destination_id", R.id.sonos_page_upsell);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                        intentM2676a.addFlags(33554432);
                        intent = intentM2676a;
                        break;
                }
                C3674s.a aVar2 = new C3674s.a();
                aVar2.f12520b = intent;
                return aVar2;
            }
            bundle3.putInt("intent_start_navigation_tab", R.id.top_level_home_page);
            bundle3.putInt("intent_destination_id", R.id.action_social_profile);
            if (C19403T0.m25714b() || !C7754c.m10237e()) {
                i10 = 48;
            } else {
                String string10 = bundle3.getString("item_id");
                String string11 = bundle3.getString("actionType");
                String string12 = bundle3.getString("moduleType");
                if ("seeAll".equals(string11)) {
                    bundle3.putString("KEY_SOCIAL_PROFILE_MODULE_TYPE", string12);
                    bundle3.putString("url", bundle3.getString("content_uri"));
                } else {
                    bundle3.putString("url", bundle3.getString("content_uri"));
                    bundle3.putInt("intent_destination_id", R.id.action_social_profile);
                }
                bundle3.putString("key_profile_id", string10);
                i10 = 48;
            }
            if (i11 == i10) {
                bundle3.putInt("intent_destination_id", R.id.social_profile_follow_fragment);
            }
        } else {
            cls = MainContentActivity.class;
            str2 = "intent_key_parse_response_for_link";
            bundle3.putInt("intent_destination_id", R.id.top_level_radio_page);
            bundle3.putString("intent_key_play_content_url", bundle3.getString("content_uri"));
        }
        bundle = bundle3;
        if (bundle == null) {
        }
        switch (i11) {
            case 12:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.action_album_legacy);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intentM2676a.putExtra("highlightItemId", bundle3.getString("item_id"));
                if ("*/lyrics/*".equals(bundle3.getString("page_type"))) {
                    intentM2676a.putExtra("metrics_page_url", bundle3.getString("metrics_content_uri"));
                    intentM2676a.putExtra("com.android.apple.music.INTENT_KEY_INSTALL_REFERRER_URI", "*/lyrics/*");
                }
                intent = intentM2676a;
                break;
            case 13:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.artist_fragment);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intentM2676a.putExtra("intent_key_content_type", 6);
                intent = intentM2676a;
                break;
            case 14:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.action_playlist);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 15:
                intent = new Intent(context, cls);
                intent.putExtra("intent_destination_id", R.id.top_level_home_page);
                intent.setFlags(131072);
                break;
            case 16:
            case 17:
            case 29:
            case 34:
            case 39:
            case 41:
            case 42:
            case 47:
            case 51:
            case 52:
            case 53:
            case 54:
            case 62:
            case 65:
            case 70:
            case 72:
            case 75:
            default:
                intent2 = intent3;
                intent = intent2;
                break;
            case 18:
                intent = new Intent(context, cls);
                intent.putExtra("intent_destination_id", R.id.top_level_library_page);
                intent.setFlags(131072);
                break;
            case 19:
                intent = new Intent(context, cls);
                intent.setFlags(131072);
                intent.putExtra("intent_destination_id", R.id.top_level_radio_page);
                break;
            case 20:
                intent = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_radio_page);
                intent.putExtra(str2, true);
                intent.putExtra("intent_destination_id", R.id.action_grouping_fragment);
                break;
            case 21:
                intent2 = intent3;
                C4777a.f15977a.getClass();
                if (C4777a.m7054h()) {
                    intent = intent2;
                } else {
                    intent = new Intent(context, (Class<?>) AccountSettingsSubscriptionActivity.class);
                }
                break;
            case 22:
                intentM2676a = C1592m.m2676a(context, ConnectPostDetailPageActivity.class, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 23:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.curator_label_fragment);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intentM2676a.putExtra("intent_key_content_type", 11);
                intent = intentM2676a;
                break;
            case 24:
                intent2 = intent3;
                bundle3.putString("url", bundle3.getString("content_uri"));
                intent2.putExtra("intent_destination_id", R.id.family_invite_fragment);
                intent2.putExtra("intent_start_navigation_tab", R.id.top_level_home_page);
                intent = intent2;
                break;
            case 25:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_home_page);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 26:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.action_multi_room);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 27:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.action_grouping_fragment);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intentM2676a.putExtra("intent_key_view_grouping_id", bundle3.getString("item_id"));
                intent = intentM2676a;
                break;
            case 28:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_radio_page);
                intentM2676a.putExtra("intent_destination_id", R.id.action_room);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 30:
                intent = new Intent(context, (Class<?>) AccountSettingsSubscriptionActivity.class);
                break;
            case 31:
                Class<?> cls12 = cls;
                intent2 = intent3;
                zM19439v = C15564i.m19439v(context);
                boolean zM19438u2 = C15564i.m19438u();
                C0767v.m1394e().m26791a().isLoggedIn();
                String string13 = bundle3.getString("content_uri");
                if (zM19439v) {
                    intent = intent2;
                } else {
                    intent = intent2;
                }
                break;
            case 32:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.video_detail_fragment);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 33:
                Intent intent6 = new Intent(context, cls);
                intent6.setFlags(131072);
                intent6.putExtra("intent_destination_id", R.id.top_level_radio_page);
                intent6.putExtra("url", bundle3.getString("content_uri"));
                intent6.putExtra("intent_key_play_content_url", bundle3.getString("content_uri"));
                intent = intent6;
                break;
            case 35:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.curator_label_fragment);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intentM2676a.putExtra("intent_key_content_type", 10);
                intent = intentM2676a;
                break;
            case 36:
                intent2 = intent3;
                intent2.putExtra("page_code", 36);
                intent2.putExtra("url", bundle3.getString("content_uri"));
                intent = intent2;
                break;
            case 37:
                intent = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intent.putExtra("intent_destination_id", R.id.action_top_chart);
                break;
            case 38:
            case 40:
                intent = new Intent(context, cls);
                intent.putExtra("intent_destination_id", R.id.top_level_new_page);
                intent.setFlags(131072);
                break;
            case 43:
            case 44:
            case 45:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.shows_fragment);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 46:
                Class<?> cls13 = cls;
                intent2 = intent3;
                if (C19403T0.m25714b()) {
                    intent = intent2;
                } else {
                    intent = intent2;
                }
                break;
            case 48:
                Class<?> cls14 = cls;
                intent2 = intent3;
                if (C19403T0.m25714b()) {
                    intent = intent2;
                } else {
                    C4777a.f15977a.getClass();
                    if (C4777a.m7054h()) {
                        intent = intent2;
                    } else {
                        intent = intent2;
                    }
                }
                break;
            case 49:
                Class<?> cls15 = cls;
                intent2 = intent3;
                if (C19403T0.m25714b()) {
                }
                intent = intent2;
                break;
            case 50:
            case 60:
                intent2 = intent3;
                if (context instanceof StoreBaseActivity) {
                    intent = intent2;
                } else {
                    new C15502J0();
                    intent = C15502J0.m19360d(null, bundle3.getString("content_uri"), null, null, null, null);
                }
                break;
            case 55:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_home_page);
                intentM2676a.putExtra("intent_destination_id", R.id.action_playlist);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 56:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.curator_label_fragment);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intentM2676a.putExtra("intent_key_content_type", 45);
                intent = intentM2676a;
                break;
            case 57:
            case 58:
                intentM2676a = C1592m.m2676a(context, cls, "intent_destination_id", R.id.top_level_radio_page);
                intentM2676a.putExtra("page_code", i11);
                intentM2676a.putExtra("intent_key_play_content_url", bundle3.getString("content_uri"));
                intentM2676a.putExtra("intent_key_is_url_from_user_tap", bundle3.getBoolean("intent_key_is_url_from_user_tap"));
                intent = intentM2676a;
                break;
            case 59:
                cls2 = cls;
                intent2 = intent3;
                string = bundle3.getString("content_uri");
                if (string != null) {
                    intent = intent2;
                } else {
                    lastPathSegment = Uri.parse(string).getLastPathSegment();
                    if (lastPathSegment != null) {
                        lastPathSegment = null;
                    } else {
                        lastPathSegment = null;
                    }
                    intent = C1592m.m2676a(context, cls2, "intent_start_navigation_tab", R.id.top_level_library_page);
                    if (lastPathSegment != null) {
                        intent.putExtra("intent_destination_id", R.id.action_playlist);
                        intent.putExtra("cloudUId", lastPathSegment);
                        intent.putExtra("launchMode", 1);
                    }
                }
                break;
            case 61:
                intent = new Intent(context, cls);
                intent.putExtra("intent_destination_id", R.id.top_level_search_page);
                intent.setFlags(131072);
                break;
            case 63:
                intent = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intent.putExtra("intent_destination_id", R.id.action_song);
                intent.putExtra("highlightItemId", bundle3.getString("item_id"));
                break;
            case 64:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_new_page);
                intentM2676a.putExtra("intent_destination_id", R.id.curator_label_fragment);
                intentM2676a.putExtra("adamId", bundle3.getString("item_id"));
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intentM2676a.putExtra("intent_key_content_type", 12);
                intent = intentM2676a;
                break;
            case 66:
                cls3 = cls;
                intent2 = intent3;
                string2 = bundle3.getString("content_uri");
                if (string2 != null) {
                    intent = intent2;
                } else {
                    lastPathSegment2 = Uri.parse(string2).getLastPathSegment();
                    if (lastPathSegment2 != null) {
                        lastPathSegment2 = null;
                    } else {
                        lastPathSegment2 = null;
                    }
                    intent = new Intent(context, cls3);
                    intent.addFlags(536870912);
                    intent.putExtra("intent_start_navigation_tab", R.id.top_level_library_page);
                    if (lastPathSegment2 != null) {
                        intent.putExtra("intent_destination_id", R.id.action_album_legacy);
                        intent.putExtra("launchMode", 1);
                        intent.putExtra("cloudUId", lastPathSegment2);
                    }
                }
                break;
            case 67:
                cls4 = cls;
                intent2 = intent3;
                string3 = bundle3.getString("content_uri");
                if (string3 != null) {
                    intent = intent2;
                } else {
                    lastPathSegment3 = Uri.parse(string3).getLastPathSegment();
                    if (lastPathSegment3 != null) {
                        lastPathSegment3 = null;
                    } else {
                        lastPathSegment3 = null;
                    }
                    intent = C1592m.m2676a(context, cls4, "intent_start_navigation_tab", R.id.top_level_new_page);
                    intent.putExtra("intent_destination_id", R.id.action_id_room);
                    intent.putExtra("item_id", lastPathSegment3);
                }
                break;
            case 68:
                cls5 = cls;
                MusicReason musicReasonM25767h2 = C19418a1.m25767h();
                subscriptionStatusFamilyM25764e = C19418a1.m25764e();
                Objects.toString(musicReasonM25767h2);
                Objects.toString(subscriptionStatusFamilyM25764e);
                if (subscriptionStatusFamilyM25764e == null) {
                    intent2 = intent3;
                    intent2.setClass(context, cls5);
                    intent2.putExtra("intent_destination_id", R.id.top_level_home_page);
                    intent2.putExtra("intent_close_offers_if_subscribed", true);
                    intent2.setFlags(131072);
                } else {
                    intent2 = intent3;
                    subscriptionStatusFamilyM25764e.toString();
                    if (!subscriptionStatusFamilyM25764e.getHasFamily()) {
                        Bundle bundle6 = new Bundle();
                        bundle6.putBoolean("intent_close_offers_if_subscribed", true);
                        bundle6.putInt("intent_destination_id", R.id.family_setup_fragment);
                        C3674s.m5701a(context, new C3674s.a(bundle6));
                    } else if (subscriptionStatusFamilyM25764e.getHasFamilyGreaterThanOneMember()) {
                        intent2.setClass(context, cls5);
                        intent2.putExtra("intent_destination_id", R.id.top_level_home_page);
                        intent2.putExtra("intent_close_offers_if_subscribed", true);
                        intent2.setFlags(131072);
                    } else {
                        Bundle bundle7 = new Bundle();
                        bundle7.putBoolean("intent_close_offers_if_subscribed", true);
                        bundle7.putInt("intent_destination_id", R.id.family_info_fragment);
                        C3674s.m5701a(context, new C3674s.a(bundle7));
                    }
                }
                intent = intent2;
                break;
            case 69:
                bundle3.getString("content_uri");
                new C15502J0();
                intent = C15502J0.m19360d(null, bundle3.getString("content_uri"), null, null, null, null);
                break;
            case 71:
                intent = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_library_page);
                intent.putExtra("intent_key_start_mli", true);
                break;
            case 73:
                intentM2676a = C1592m.m2676a(context, cls, "intent_start_navigation_tab", R.id.top_level_home_page);
                intentM2676a.putExtra("intent_destination_id", R.id.replay_in_app_fragment);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intent = intentM2676a;
                break;
            case 74:
                cls6 = cls;
                if (C19360w.m25663c()) {
                    intent2 = intent3;
                    intent = intent2;
                } else {
                    intentM2676a = new Intent(context, cls6);
                    string4 = bundle3.getString("item_id");
                    if (string4 != null) {
                        intentM2676a.putExtra("adamId", string4);
                        intentM2676a.putExtra("intent_start_navigation_tab", R.id.top_level_home_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.concert_details);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                    } else {
                        intentM2676a.putExtra("intent_start_navigation_tab", R.id.top_level_home_page);
                        intentM2676a.putExtra("intent_destination_id", R.id.concert_hub);
                        intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                    }
                    intent = intentM2676a;
                }
                break;
            case 76:
                cls7 = cls;
                if (C19360w.m25663c()) {
                    intent2 = intent3;
                    intent = intent2;
                } else {
                    intentM2676a = new Intent(context, cls7);
                    intentM2676a.putExtra("adamId", bundle3.getString("item_id"));
                    intentM2676a.putExtra("intent_start_navigation_tab", R.id.top_level_home_page);
                    intentM2676a.putExtra("intent_destination_id", R.id.artist_concert_path_room);
                    intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                    intent = intentM2676a;
                }
                break;
            case 77:
                intentM2676a = C1592m.m2676a(context, cls, "dialog_destination_id", R.id.sonos_page_upsell);
                intentM2676a.putExtra("url", bundle3.getString("content_uri"));
                intentM2676a.addFlags(33554432);
                intent = intentM2676a;
                break;
        }
        C3674s.a aVar3 = new C3674s.a();
        aVar3.f12520b = intent;
        return aVar3;
    }
}
