package com.apple.android.music.utils;

import android.provider.Telephony;
import android.view.animation.PathInterpolator;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f51104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f51105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f51106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f51107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f51108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f51109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final PathInterpolator f51110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PathInterpolator f51111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final PathInterpolator f51112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PathInterpolator f51113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f51114k;
    public static final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f51115m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f51116n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f51117o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f51118p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f51119q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f51120r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f51121s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f51122t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f51123u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f51124v;
    public static final String w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f51125x;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a().getResources().getString(R.string.unknown_album);
        f51104a = Telephony.Sms.getDefaultSmsPackage(AppleMusicApplication.a.c());
        f51105b = G.class.getName().concat(".SHARE_TITLE_ID");
        f51106c = "key_cvv_token";
        f51107d = "key_is_restricted_account";
        f51108e = "intent_key_show_done_btn";
        f51109f = G.class.getName().concat(".INTENT_KEY_PLAY_ITEM");
        f51110g = new PathInterpolator(0.2f, 0.06f, 0.0f, 1.0f);
        f51111h = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        f51112i = new PathInterpolator(0.4f, 0.1f, 0.0f, 1.0f);
        f51113j = new PathInterpolator(0.39f, 0.575f, 0.565f, 1.0f);
        f51114k = G.class.getName().concat(".KEY_PLAYER_MESSAGE_RES_ID");
        l = G.class.getName().concat(".KEY_PLAYER_SUB_MESSAGE_RES_ID");
        f51115m = G.class.getName().concat(".KEY_IS_USER_PRESS_LYRICS_BUTTON");
        f51116n = G.class.getName().concat(".KEY_IS_USER_PRESS_QUEUE_BUTTON");
        f51117o = G.class.getName().concat(".KEY_SEND_FIGARO_EVENT_ON_LYRICS_RESPONSE");
        f51118p = G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_TRANSITIONED");
        f51119q = G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_X");
        f51120r = G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_Y");
        f51121s = G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_WIDTH");
        f51122t = G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_HEIGHT");
        f51123u = G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_BITMAP_BYTE_ARRAY");
        f51124v = G.class.getName().concat(".KEY_SHARED_LYRICS_BACKGROUND_BITMAP_BYTE_ARRAY");
        w = G.class.getName().concat(".INTENT_KEY_LYRICS_START_TIME");
        f51125x = G.class.getName().concat(".INTENT_KEY_EXPAND_PLAYER_LYRICS");
    }
}
