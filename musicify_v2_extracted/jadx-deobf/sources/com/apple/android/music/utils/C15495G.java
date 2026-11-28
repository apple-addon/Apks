package com.apple.android.music.utils;

import android.provider.Telephony;
import android.view.animation.PathInterpolator;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;

/* JADX INFO: renamed from: com.apple.android.music.utils.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15495G {

    /* JADX INFO: renamed from: a */
    public static final String f52482a;

    /* JADX INFO: renamed from: b */
    public static final String f52483b;

    /* JADX INFO: renamed from: c */
    public static final String f52484c;

    /* JADX INFO: renamed from: d */
    public static final String f52485d;

    /* JADX INFO: renamed from: e */
    public static final String f52486e;

    /* JADX INFO: renamed from: f */
    public static final String f52487f;

    /* JADX INFO: renamed from: g */
    public static final PathInterpolator f52488g;

    /* JADX INFO: renamed from: h */
    public static final PathInterpolator f52489h;

    /* JADX INFO: renamed from: i */
    public static final PathInterpolator f52490i;

    /* JADX INFO: renamed from: j */
    public static final PathInterpolator f52491j;

    /* JADX INFO: renamed from: k */
    public static final String f52492k;

    /* JADX INFO: renamed from: l */
    public static final String f52493l;

    /* JADX INFO: renamed from: m */
    public static final String f52494m;

    /* JADX INFO: renamed from: n */
    public static final String f52495n;

    /* JADX INFO: renamed from: o */
    public static final String f52496o;

    /* JADX INFO: renamed from: p */
    public static final String f52497p;

    /* JADX INFO: renamed from: q */
    public static final String f52498q;

    /* JADX INFO: renamed from: r */
    public static final String f52499r;

    /* JADX INFO: renamed from: s */
    public static final String f52500s;

    /* JADX INFO: renamed from: t */
    public static final String f52501t;

    /* JADX INFO: renamed from: u */
    public static final String f52502u;

    /* JADX INFO: renamed from: v */
    public static final String f52503v;

    /* JADX INFO: renamed from: w */
    public static final String f52504w;

    /* JADX INFO: renamed from: x */
    public static final String f52505x;

    static {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.unknown_album);
        f52482a = Telephony.Sms.getDefaultSmsPackage(AppleMusicApplication.C10541a.m15195c());
        f52483b = C15495G.class.getName().concat(".SHARE_TITLE_ID");
        f52484c = "key_cvv_token";
        f52485d = "key_is_restricted_account";
        f52486e = "intent_key_show_done_btn";
        f52487f = C15495G.class.getName().concat(".INTENT_KEY_PLAY_ITEM");
        f52488g = new PathInterpolator(0.2f, 0.06f, 0.0f, 1.0f);
        f52489h = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);
        f52490i = new PathInterpolator(0.4f, 0.1f, 0.0f, 1.0f);
        f52491j = new PathInterpolator(0.39f, 0.575f, 0.565f, 1.0f);
        f52492k = C15495G.class.getName().concat(".KEY_PLAYER_MESSAGE_RES_ID");
        f52493l = C15495G.class.getName().concat(".KEY_PLAYER_SUB_MESSAGE_RES_ID");
        f52494m = C15495G.class.getName().concat(".KEY_IS_USER_PRESS_LYRICS_BUTTON");
        f52495n = C15495G.class.getName().concat(".KEY_IS_USER_PRESS_QUEUE_BUTTON");
        f52496o = C15495G.class.getName().concat(".KEY_SEND_FIGARO_EVENT_ON_LYRICS_RESPONSE");
        f52497p = C15495G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_TRANSITIONED");
        f52498q = C15495G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_X");
        f52499r = C15495G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_Y");
        f52500s = C15495G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_WIDTH");
        f52501t = C15495G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_HEIGHT");
        f52502u = C15495G.class.getName().concat(".KEY_SHARED_LYRICS_VIEW_BITMAP_BYTE_ARRAY");
        f52503v = C15495G.class.getName().concat(".KEY_SHARED_LYRICS_BACKGROUND_BITMAP_BYTE_ARRAY");
        f52504w = C15495G.class.getName().concat(".INTENT_KEY_LYRICS_START_TIME");
        f52505x = C15495G.class.getName().concat(".INTENT_KEY_EXPAND_PLAYER_LYRICS");
    }
}
