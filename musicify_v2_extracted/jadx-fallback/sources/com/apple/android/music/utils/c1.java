package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.utils.d1 f51239a = null;

    static {
            com.apple.android.music.utils.d1 r0 = new com.apple.android.music.utils.d1
            r0.<init>()
            com.apple.android.music.utils.c1.f51239a = r0
            return
    }

    public static M9.s.a a(android.content.Context r23, android.net.Uri r24, boolean r25) {
            r0 = r23
            r1 = r24
            com.apple.android.music.storeapi.model.BagConfig r2 = H.C1151a.b()
            java.lang.String r3 = "intent_destination_id"
            r4 = 0
            if (r2 == 0) goto L7f
            java.lang.String r2 = r2.getFinanceAppBaseUrl()
            java.lang.String r5 = r1.toString()
            boolean r2 = r5.contains(r2)
            if (r2 == 0) goto L7f
            com.apple.android.music.utils.d1 r2 = new com.apple.android.music.utils.d1
            r2.<init>()
            android.content.UriMatcher r2 = r2.f51245a
            int r2 = r2.match(r1)
            java.util.Objects.toString(r1)
            r5 = 21
            if (r2 == r5) goto L36
            r5 = 72
            if (r2 == r5) goto L33
            r2 = r4
            goto L38
        L33:
            java.lang.String r2 = "subscriptionoffers"
            goto L38
        L36:
            java.lang.String r2 = "subscribe"
        L38:
            com.apple.android.music.utils.J0.h(r0, r2)
            boolean r0 = com.apple.android.music.utils.J0.h(r0, r2)
            if (r0 == 0) goto L6b
            int r0 = com.apple.android.music.utils.J0.b(r2)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r1.getResourceName(r0)
            r1 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            if (r0 == r1) goto L6a
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r1.putInt(r3, r0)
            java.lang.String r0 = "pageType"
            r1.putString(r0, r2)
            M9.s$a r0 = new M9.s$a
            r0.<init>(r1)
            return r0
        L6a:
            return r4
        L6b:
            java.lang.String r0 = r1.toString()
            android.os.Bundle r0 = com.apple.android.music.utils.J0.f(r0, r4)
            r1 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
            r0.putInt(r3, r1)
            M9.s$a r1 = new M9.s$a
            r1.<init>(r0)
            return r1
        L7f:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.utils.d1 r5 = com.apple.android.music.utils.c1.f51239a
            r5.b(r1, r2)
            r1 = -1
            java.lang.String r5 = "page_code"
            int r1 = r2.getInt(r5, r1)
            android.content.Intent r6 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainContentActivity> r7 = com.apple.android.music.common.MainContentActivity.class
            r6.<init>(r0, r7)
            r8 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r6.putExtra(r3, r8)
            r9 = 131072(0x20000, float:1.83671E-40)
            r6.setFlags(r9)
            java.lang.String r12 = "key_profile_id"
            java.lang.String r13 = "KEY_SOCIAL_PROFILE_MODULE_TYPE"
            java.lang.String r14 = "seeAll"
            java.lang.String r15 = "moduleType"
            java.lang.String r4 = "actionType"
            java.lang.String r9 = "intent_key_parse_response_for_link"
            java.lang.String r8 = "intent_key_play_content_url"
            java.lang.String r11 = "item_id"
            java.lang.String r10 = "url"
            r17 = r5
            java.lang.String r5 = "intent_start_navigation_tab"
            r18 = r6
            java.lang.String r6 = "content_uri"
            r0 = 15
            if (r1 == r0) goto L24e
            r0 = 33
            if (r1 == r0) goto L23c
            r0 = 46
            r16 = r7
            r7 = 48
            if (r1 == r0) goto L1e5
            if (r1 == r7) goto L1e5
            r0 = 60
            if (r1 == r0) goto L1e0
            r0 = 62
            if (r1 == r0) goto L1d8
            r0 = 19
            if (r1 == r0) goto L1d0
            r0 = 20
            if (r1 == r0) goto L1b7
            r0 = 37
            if (r1 == r0) goto L1a2
            r0 = 38
            if (r1 == r0) goto L19a
            r0 = 51
            if (r1 == r0) goto L1d8
            r0 = 52
            if (r1 == r0) goto L18f
            r0 = 64
            if (r1 == r0) goto L17b
            r0 = 65
            if (r1 == r0) goto L131
            r0 = 69
            if (r1 == r0) goto L162
            r0 = 70
            if (r1 == r0) goto L135
            switch(r1) {
                case 26: goto L131;
                case 27: goto L11d;
                case 28: goto L105;
                default: goto L101;
            }
        L101:
            r20 = r9
            goto L23a
        L105:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r2.putInt(r5, r0)
            r7 = 2131361929(0x7f0a0089, float:1.8343624E38)
            r2.putInt(r3, r7)
            java.lang.String r7 = r2.getString(r6)
            r2.putString(r10, r7)
        L118:
            r0 = r2
            r20 = r9
            goto L259
        L11d:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r2.putInt(r5, r0)
            r0 = 2131361900(0x7f0a006c, float:1.8343565E38)
            r2.putInt(r3, r0)
            java.lang.String r0 = r2.getString(r6)
            r2.putString(r10, r0)
            goto L118
        L131:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            goto L16a
        L135:
            java.lang.String r0 = r2.getString(r6)
            if (r0 == 0) goto L101
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r7 = "p"
            java.lang.String r0 = r0.getQueryParameter(r7)
            if (r0 == 0) goto L101
            boolean r7 = r0.isEmpty()
            if (r7 != 0) goto L101
            r7 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r2.putInt(r3, r7)
            java.lang.String r7 = "intent_key_open_share_play_dialog_path"
            r2.putString(r7, r0)
            java.lang.String r0 = "intent_key_open_share_entry_url"
            java.lang.String r7 = r2.getString(r6)
            r2.putString(r0, r7)
            goto L118
        L162:
            java.lang.String r0 = "fragment_requestcode"
            r7 = 1001(0x3e9, float:1.403E-42)
            r2.putInt(r0, r7)
            goto L118
        L16a:
            r2.putInt(r5, r0)
            r7 = 2131361918(0x7f0a007e, float:1.8343602E38)
            r2.putInt(r3, r7)
            java.lang.String r7 = r2.getString(r6)
            r2.putString(r10, r7)
            goto L118
        L17b:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r2.putInt(r5, r0)
            r7 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r2.putInt(r3, r7)
            java.lang.String r7 = r2.getString(r6)
            r2.putString(r10, r7)
            goto L118
        L18f:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r7 = 2131364290(0x7f0a09c2, float:1.8348413E38)
            r2.putInt(r3, r7)
            goto L118
        L19a:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r2.putInt(r3, r0)
            goto L118
        L1a2:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r2.putInt(r5, r0)
            r0 = 2131361947(0x7f0a009b, float:1.834366E38)
            r2.putInt(r3, r0)
            java.lang.String r0 = r2.getString(r6)
            r2.putString(r10, r0)
            goto L118
        L1b7:
            r0 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            r2.putInt(r5, r0)
            r7 = 1
            r2.putBoolean(r9, r7)
            r7 = 2131361900(0x7f0a006c, float:1.8343565E38)
            r2.putInt(r3, r7)
            java.lang.String r7 = r2.getString(r6)
            r2.putString(r10, r7)
            goto L118
        L1d0:
            r0 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            r2.putInt(r3, r0)
            goto L118
        L1d8:
            r0 = 2131361878(0x7f0a0056, float:1.834352E38)
            r2.putInt(r3, r0)
            goto L118
        L1e0:
            r20 = r9
            r0 = 0
            goto L259
        L1e5:
            r0 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r2.putInt(r5, r0)
            r0 = 2131361942(0x7f0a0096, float:1.834365E38)
            r2.putInt(r3, r0)
            boolean r0 = p202ja.T0.b()
            if (r0 != 0) goto L22f
            boolean r0 = Xa.c.e()
            if (r0 == 0) goto L22f
            java.lang.String r0 = r2.getString(r11)
            java.lang.String r7 = r2.getString(r4)
            r20 = r9
            java.lang.String r9 = r2.getString(r15)
            boolean r7 = r14.equals(r7)
            if (r7 == 0) goto L21c
            r2.putString(r13, r9)
            java.lang.String r7 = r2.getString(r6)
            r2.putString(r10, r7)
            goto L229
        L21c:
            java.lang.String r7 = r2.getString(r6)
            r2.putString(r10, r7)
            r7 = 2131361942(0x7f0a0096, float:1.834365E38)
            r2.putInt(r3, r7)
        L229:
            r2.putString(r12, r0)
            r0 = 48
            goto L232
        L22f:
            r20 = r9
            r0 = r7
        L232:
            if (r1 != r0) goto L23a
            r0 = 2131364369(0x7f0a0a11, float:1.8348573E38)
            r2.putInt(r3, r0)
        L23a:
            r0 = r2
            goto L259
        L23c:
            r16 = r7
            r20 = r9
            r0 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            r2.putInt(r3, r0)
            java.lang.String r0 = r2.getString(r6)
            r2.putString(r8, r0)
            goto L23a
        L24e:
            r16 = r7
            r20 = r9
            r0 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r2.putInt(r3, r0)
            goto L23a
        L259:
            if (r0 == 0) goto L274
            r7 = 68
            if (r1 == r7) goto L274
            M9.s$a r1 = new M9.s$a
            if (r25 == 0) goto L265
            r4 = 0
            goto L267
        L265:
            r4 = r18
        L267:
            r1.<init>()
            r1.f12368b = r4
            r1.f12367a = r0
            if (r4 == 0) goto L273
            r4.putExtras(r0)
        L273:
            return r1
        L274:
            java.lang.Class<com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity> r0 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.class
            java.lang.String r7 = "highlightItemId"
            java.lang.String r9 = "cloudUId"
            r25 = r0
            java.lang.String r0 = "launchMode"
            r19 = r12
            java.lang.String r12 = "dialog_destination_id"
            r21 = r13
            java.lang.String r13 = "adamId"
            r22 = r14
            java.lang.String r14 = "intent_key_content_type"
            switch(r1) {
                case 12: goto L88a;
                case 13: goto L86c;
                case 14: goto L852;
                case 15: goto L83c;
                case 16: goto L28d;
                case 17: goto L28d;
                case 18: goto L826;
                case 19: goto L810;
                case 20: goto L7f7;
                case 21: goto L7df;
                case 22: goto L7cb;
                case 23: goto L7ac;
                case 24: goto L795;
                case 25: goto L781;
                case 26: goto L767;
                case 27: goto L744;
                case 28: goto L72a;
                case 29: goto L28d;
                case 30: goto L71f;
                case 31: goto L6b7;
                case 32: goto L69d;
                case 33: goto L678;
                case 34: goto L28d;
                case 35: goto L659;
                case 36: goto L647;
                case 37: goto L634;
                case 38: goto L61e;
                case 39: goto L28d;
                case 40: goto L61e;
                case 41: goto L28d;
                case 42: goto L28d;
                case 43: goto L604;
                case 44: goto L604;
                case 45: goto L604;
                case 46: goto L5a7;
                case 47: goto L28d;
                case 48: goto L57b;
                case 49: goto L553;
                case 50: goto L537;
                case 51: goto L28d;
                case 52: goto L28d;
                case 53: goto L28d;
                case 54: goto L28d;
                case 55: goto L51d;
                case 56: goto L4fe;
                case 57: goto L4dc;
                case 58: goto L4dc;
                case 59: goto L4a5;
                case 60: goto L537;
                case 61: goto L48f;
                case 62: goto L28d;
                case 63: goto L475;
                case 64: goto L44f;
                case 65: goto L28d;
                case 66: goto L410;
                case 67: goto L3df;
                case 68: goto L35e;
                case 69: goto L342;
                case 70: goto L28d;
                case 71: goto L32f;
                case 72: goto L28d;
                case 73: goto L315;
                case 74: goto L2d5;
                case 75: goto L28d;
                case 76: goto L2ab;
                case 77: goto L291;
                default: goto L28d;
            }
        L28d:
            r7 = r18
            goto L388
        L291:
            r0 = 2131364381(0x7f0a0a1d, float:1.8348597E38)
            r4 = r23
            r15 = r16
            android.content.Intent r0 = G8.m.a(r4, r15, r12, r0)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            r1 = 33554432(0x2000000, float:9.403955E-38)
            r0.addFlags(r1)
        L2a8:
            r6 = r0
            goto L8c9
        L2ab:
            r4 = r23
            r15 = r16
            boolean r0 = p200j8.w.c()
            if (r0 == 0) goto L28d
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r4, r15)
            java.lang.String r1 = r2.getString(r11)
            r0.putExtra(r13, r1)
            r7 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r0.putExtra(r5, r7)
            r1 = 2131362055(0x7f0a0107, float:1.834388E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L2d5:
            r4 = r23
            r15 = r16
            boolean r0 = p200j8.w.c()
            if (r0 == 0) goto L28d
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r4, r15)
            java.lang.String r1 = r2.getString(r11)
            if (r1 == 0) goto L301
            r0.putExtra(r13, r1)
            r7 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r0.putExtra(r5, r7)
            r1 = 2131362457(0x7f0a0299, float:1.8344695E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L301:
            r7 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r0.putExtra(r5, r7)
            r1 = 2131362458(0x7f0a029a, float:1.8344697E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L315:
            r7 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r4 = r23
            r15 = r16
            android.content.Intent r0 = G8.m.a(r4, r15, r5, r7)
            r1 = 2131364160(0x7f0a0940, float:1.834815E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L32f:
            r0 = 2131364611(0x7f0a0b03, float:1.8349064E38)
            r4 = r23
            r15 = r16
            android.content.Intent r6 = G8.m.a(r4, r15, r5, r0)
            java.lang.String r0 = "intent_key_start_mli"
            r7 = 1
            r6.putExtra(r0, r7)
            goto L8c9
        L342:
            r4 = r23
            r2.getString(r6)
            com.apple.android.music.utils.J0 r0 = new com.apple.android.music.utils.J0
            r0.<init>()
            r0 = r4
            com.apple.android.music.commerce.activities.StoreBaseActivity r0 = (com.apple.android.music.commerce.activities.StoreBaseActivity) r0
            java.lang.String r8 = r2.getString(r6)
            r9 = 0
            r11 = 0
            r7 = 0
            r10 = 0
            r12 = 0
            android.content.Intent r6 = com.apple.android.music.utils.J0.d(r7, r8, r9, r10, r11, r12)
            goto L8c9
        L35e:
            r4 = r23
            r15 = r16
            com.apple.android.music.model.subscription.MusicReason r0 = p202ja.a1.h()
            com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily r1 = p202ja.a1.e()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            java.lang.String r0 = "intent_close_offers_if_subscribed"
            if (r1 != 0) goto L38b
            r7 = r18
            r7.setClass(r4, r15)
            r1 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r7.putExtra(r3, r1)
            r2 = 1
            r7.putExtra(r0, r2)
            r0 = 131072(0x20000, float:1.83671E-40)
            r7.setFlags(r0)
        L388:
            r6 = r7
            goto L8c9
        L38b:
            r7 = r18
            r2 = 1
            r1.toString()
            boolean r5 = r1.getHasFamily()
            if (r5 != 0) goto L3ae
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r1.putBoolean(r0, r2)
            r0 = 2131362769(0x7f0a03d1, float:1.8345328E38)
            r1.putInt(r3, r0)
            M9.s$a r0 = new M9.s$a
            r0.<init>(r1)
            M9.s.a(r4, r0)
            goto L388
        L3ae:
            boolean r1 = r1.getHasFamilyGreaterThanOneMember()
            if (r1 == 0) goto L3c7
            r7.setClass(r4, r15)
            r1 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r7.putExtra(r3, r1)
            r2 = 1
            r7.putExtra(r0, r2)
            r0 = 131072(0x20000, float:1.83671E-40)
            r7.setFlags(r0)
            goto L388
        L3c7:
            r2 = 1
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r1.putBoolean(r0, r2)
            r0 = 2131362764(0x7f0a03cc, float:1.8345318E38)
            r1.putInt(r3, r0)
            M9.s$a r0 = new M9.s$a
            r0.<init>(r1)
            M9.s.a(r4, r0)
            goto L388
        L3df:
            r4 = r23
            r15 = r16
            r7 = r18
            java.lang.String r0 = r2.getString(r6)
            if (r0 == 0) goto L388
            android.net.Uri r0 = android.net.Uri.parse(r0)
            java.lang.String r0 = r0.getLastPathSegment()
            if (r0 == 0) goto L3ff
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L3ff
        L3fb:
            r1 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            goto L401
        L3ff:
            r0 = 0
            goto L3fb
        L401:
            android.content.Intent r6 = G8.m.a(r4, r15, r5, r1)
            r1 = 2131361901(0x7f0a006d, float:1.8343567E38)
            r6.putExtra(r3, r1)
            r6.putExtra(r11, r0)
            goto L8c9
        L410:
            r4 = r23
            r15 = r16
            r7 = r18
            java.lang.String r1 = r2.getString(r6)
            if (r1 == 0) goto L388
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.lang.String r1 = r1.getLastPathSegment()
            if (r1 == 0) goto L42d
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L42d
            goto L42e
        L42d:
            r1 = 0
        L42e:
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r4, r15)
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r6.addFlags(r2)
            r2 = 2131364611(0x7f0a0b03, float:1.8349064E38)
            r6.putExtra(r5, r2)
            if (r1 == 0) goto L8c9
            r2 = 2131361881(0x7f0a0059, float:1.8343527E38)
            r6.putExtra(r3, r2)
            r2 = 1
            r6.putExtra(r0, r2)
            r6.putExtra(r9, r1)
            goto L8c9
        L44f:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r4 = r23
            r15 = r16
            android.content.Intent r0 = G8.m.a(r4, r15, r5, r0)
            r7 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r0.putExtra(r3, r7)
            java.lang.String r1 = r2.getString(r11)
            r0.putExtra(r13, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            r1 = 12
            r0.putExtra(r14, r1)
            goto L2a8
        L475:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r4 = r23
            r15 = r16
            android.content.Intent r6 = G8.m.a(r4, r15, r5, r0)
            r0 = 2131361944(0x7f0a0098, float:1.8343655E38)
            r6.putExtra(r3, r0)
            java.lang.String r0 = r2.getString(r11)
            r6.putExtra(r7, r0)
            goto L8c9
        L48f:
            r4 = r23
            r15 = r16
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r4, r15)
            r0 = 2131364614(0x7f0a0b06, float:1.834907E38)
            r6.putExtra(r3, r0)
            r0 = 131072(0x20000, float:1.83671E-40)
            r6.setFlags(r0)
            goto L8c9
        L4a5:
            r4 = r23
            r15 = r16
            r7 = r18
            java.lang.String r1 = r2.getString(r6)
            if (r1 == 0) goto L388
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.lang.String r1 = r1.getLastPathSegment()
            if (r1 == 0) goto L4c5
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L4c5
        L4c1:
            r2 = 2131364611(0x7f0a0b03, float:1.8349064E38)
            goto L4c7
        L4c5:
            r1 = 0
            goto L4c1
        L4c7:
            android.content.Intent r6 = G8.m.a(r4, r15, r5, r2)
            if (r1 == 0) goto L8c9
            r2 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r6.putExtra(r3, r2)
            r6.putExtra(r9, r1)
            r2 = 1
            r6.putExtra(r0, r2)
            goto L8c9
        L4dc:
            r0 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            r4 = r23
            r15 = r16
            android.content.Intent r0 = G8.m.a(r4, r15, r3, r0)
            r3 = r17
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r8, r1)
            java.lang.String r1 = "intent_key_is_url_from_user_tap"
            boolean r2 = r2.getBoolean(r1)
            r0.putExtra(r1, r2)
            goto L2a8
        L4fe:
            r0 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r4 = r23
            r15 = r16
            android.content.Intent r0 = G8.m.a(r4, r15, r5, r0)
            r7 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r0.putExtra(r3, r7)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            r1 = 45
            r0.putExtra(r14, r1)
            goto L2a8
        L51d:
            r7 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r4 = r23
            r15 = r16
            android.content.Intent r0 = G8.m.a(r4, r15, r5, r7)
            r1 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L537:
            r4 = r23
            r7 = r18
            boolean r0 = r4 instanceof com.apple.android.music.commerce.activities.StoreBaseActivity
            if (r0 == 0) goto L388
            com.apple.android.music.utils.J0 r0 = new com.apple.android.music.utils.J0
            r0.<init>()
            java.lang.String r8 = r2.getString(r6)
            r9 = 0
            r11 = 0
            r7 = 0
            r10 = 0
            r12 = 0
            android.content.Intent r6 = com.apple.android.music.utils.J0.d(r7, r8, r9, r10, r11, r12)
            goto L8c9
        L553:
            r4 = r23
            r15 = r16
            r7 = r18
            boolean r0 = p202ja.T0.b()
            if (r0 != 0) goto L388
            boolean r0 = Xa.c.e()
            if (r0 == 0) goto L388
            r0 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            android.content.Intent r0 = G8.m.a(r4, r15, r5, r0)
            r7 = 2131361942(0x7f0a0096, float:1.834365E38)
            r0.putExtra(r3, r7)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L57b:
            r4 = r23
            r15 = r16
            r7 = r18
            boolean r0 = p202ja.T0.b()
            if (r0 != 0) goto L388
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L388
            boolean r0 = p202ja.a1.f()
            if (r0 != 0) goto L388
            r0 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            android.content.Intent r6 = G8.m.a(r4, r15, r5, r0)
            r0 = 2131364369(0x7f0a0a11, float:1.8348573E38)
            r6.putExtra(r3, r0)
            goto L8c9
        L5a7:
            r0 = r23
            r1 = r16
            r7 = r18
            boolean r8 = p202ja.T0.b()
            if (r8 != 0) goto L388
            boolean r8 = Xa.c.e()
            if (r8 == 0) goto L388
            java.lang.String r7 = r2.getString(r11)
            java.lang.String r4 = r2.getString(r4)
            java.lang.String r8 = r2.getString(r15)
            r9 = r22
            boolean r4 = r9.equals(r4)
            if (r4 == 0) goto L5ea
            r4 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r1 = 2131361943(0x7f0a0097, float:1.8343653E38)
            r0.putExtra(r3, r1)
            r1 = r21
            r0.putExtra(r1, r8)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
        L5e6:
            r6 = r0
            r0 = r19
            goto L5ff
        L5ea:
            r4 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r1 = 2131361942(0x7f0a0096, float:1.834365E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L5e6
        L5ff:
            r6.putExtra(r0, r7)
            goto L8c9
        L604:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r1 = 2131364324(0x7f0a09e4, float:1.8348482E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L61e:
            r0 = r23
            r1 = r16
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r0, r1)
            r6.putExtra(r3, r4)
            r0 = 131072(0x20000, float:1.83671E-40)
            r6.setFlags(r0)
            goto L8c9
        L634:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r6 = G8.m.a(r0, r1, r5, r4)
            r0 = 2131361947(0x7f0a009b, float:1.834366E38)
            r6.putExtra(r3, r0)
            goto L8c9
        L647:
            r3 = r17
            r7 = r18
            r0 = 36
            r7.putExtra(r3, r0)
            java.lang.String r0 = r2.getString(r6)
            r7.putExtra(r10, r0)
            goto L388
        L659:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r7 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r0.putExtra(r3, r7)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            r1 = 10
            r0.putExtra(r14, r1)
            goto L2a8
        L678:
            r0 = r23
            r1 = r16
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r0, r1)
            r0 = 131072(0x20000, float:1.83671E-40)
            r4.setFlags(r0)
            r0 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            r4.putExtra(r3, r0)
            java.lang.String r0 = r2.getString(r6)
            r4.putExtra(r10, r0)
            java.lang.String r0 = r2.getString(r6)
            r4.putExtra(r8, r0)
            r6 = r4
            goto L8c9
        L69d:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r1 = 2131364679(0x7f0a0b47, float:1.8349202E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L6b7:
            r0 = r23
            r1 = r16
            r7 = r18
            boolean r4 = com.apple.android.music.utils.C4153i.v(r0)
            boolean r5 = com.apple.android.music.utils.C4153i.u()
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r8 = r8.a()
            r8.isLoggedIn()
            java.lang.String r8 = r2.getString(r6)
            if (r4 == 0) goto L388
            if (r5 != 0) goto L6da
            goto L388
        L6da:
            boolean r4 = A.b.g()
            if (r4 == 0) goto L388
            android.net.Uri r4 = android.net.Uri.parse(r8)
            java.lang.String r5 = "code"
            java.lang.String r7 = r4.getQueryParameter(r5)
            java.lang.String r8 = "returnPath"
            java.lang.String r4 = r4.getQueryParameter(r8)
            if (r7 != 0) goto L6fc
            if (r4 == 0) goto L6fc
            android.net.Uri r4 = android.net.Uri.parse(r4)
            java.lang.String r7 = r4.getQueryParameter(r5)
        L6fc:
            r2.getString(r6)
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r0, r1)
            r0 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r6.putExtra(r3, r0)
            if (r7 == 0) goto L717
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L717
            java.lang.String r0 = "intent_fragment_redeem_code"
            r2.putString(r0, r7)
        L717:
            r0 = 2131361993(0x7f0a00c9, float:1.8343754E38)
            r2.putInt(r12, r0)
            goto L8c9
        L71f:
            r0 = r23
            android.content.Intent r6 = new android.content.Intent
            r1 = r25
            r6.<init>(r0, r1)
            goto L8c9
        L72a:
            r4 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r7 = 2131361929(0x7f0a0089, float:1.8343624E38)
            r0.putExtra(r3, r7)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L744:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r7 = 2131361900(0x7f0a006c, float:1.8343565E38)
            r0.putExtra(r3, r7)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            java.lang.String r1 = "intent_key_view_grouping_id"
            java.lang.String r2 = r2.getString(r11)
            r0.putExtra(r1, r2)
            goto L2a8
        L767:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r7 = 2131361918(0x7f0a007e, float:1.8343602E38)
            r0.putExtra(r3, r7)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L781:
            r4 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L795:
            r7 = r18
            r4 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            java.lang.String r0 = r2.getString(r6)
            r2.putString(r10, r0)
            r0 = 2131362765(0x7f0a03cd, float:1.834532E38)
            r7.putExtra(r3, r0)
            r7.putExtra(r5, r4)
            goto L388
        L7ac:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r7 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r0.putExtra(r3, r7)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            r1 = 11
            r0.putExtra(r14, r1)
            goto L2a8
        L7cb:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            java.lang.Class<com.apple.android.music.connect.activity.ConnectPostDetailPageActivity> r1 = com.apple.android.music.connect.activity.ConnectPostDetailPageActivity.class
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L7df:
            r0 = r23
            r1 = r25
            r7 = r18
            Qb.a r2 = Qb.a.f15781a
            r2.getClass()
            boolean r2 = Qb.a.h()
            if (r2 == 0) goto L388
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r0, r1)
            goto L8c9
        L7f7:
            r4 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            r0 = r23
            r1 = r16
            android.content.Intent r6 = G8.m.a(r0, r1, r5, r4)
            r0 = r20
            r2 = 1
            r6.putExtra(r0, r2)
            r7 = 2131361900(0x7f0a006c, float:1.8343565E38)
            r6.putExtra(r3, r7)
            goto L8c9
        L810:
            r0 = r23
            r1 = r16
            r4 = 2131364613(0x7f0a0b05, float:1.8349068E38)
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r0, r1)
            r2 = 131072(0x20000, float:1.83671E-40)
            r6.setFlags(r2)
            r6.putExtra(r3, r4)
            goto L8c9
        L826:
            r0 = r23
            r1 = r16
            r2 = 131072(0x20000, float:1.83671E-40)
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r0, r1)
            r0 = 2131364611(0x7f0a0b03, float:1.8349064E38)
            r6.putExtra(r3, r0)
            r6.setFlags(r2)
            goto L8c9
        L83c:
            r0 = r23
            r1 = r16
            r2 = 131072(0x20000, float:1.83671E-40)
            android.content.Intent r6 = new android.content.Intent
            r6.<init>(r0, r1)
            r0 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            r6.putExtra(r3, r0)
            r6.setFlags(r2)
            goto L8c9
        L852:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r1 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            goto L2a8
        L86c:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r1 = 2131362056(0x7f0a0108, float:1.8343882E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            r1 = 6
            r0.putExtra(r14, r1)
            goto L2a8
        L88a:
            r4 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r0 = r23
            r1 = r16
            android.content.Intent r0 = G8.m.a(r0, r1, r5, r4)
            r1 = 2131361881(0x7f0a0059, float:1.8343527E38)
            r0.putExtra(r3, r1)
            java.lang.String r1 = r2.getString(r6)
            r0.putExtra(r10, r1)
            java.lang.String r1 = r2.getString(r11)
            r0.putExtra(r7, r1)
            java.lang.String r1 = "page_type"
            java.lang.String r1 = r2.getString(r1)
            java.lang.String r3 = "*/lyrics/*"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L2a8
            java.lang.String r1 = "metrics_content_uri"
            java.lang.String r1 = r2.getString(r1)
            java.lang.String r2 = "metrics_page_url"
            r0.putExtra(r2, r1)
            java.lang.String r1 = "com.android.apple.music.INTENT_KEY_INSTALL_REFERRER_URI"
            r0.putExtra(r1, r3)
            goto L2a8
        L8c9:
            M9.s$a r0 = new M9.s$a
            r0.<init>()
            r0.f12368b = r6
            return r0
    }
}
