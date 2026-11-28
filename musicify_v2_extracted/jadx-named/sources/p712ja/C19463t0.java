package p712ja;

import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p355Qj.C4855b0;

/* JADX INFO: renamed from: ja.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19463t0 {

    /* JADX INFO: renamed from: a */
    public static final C19463t0 f62524a = new C19463t0();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<Long> f62525b = C4313h.m6544c("key_notifications_latest_erial_number");

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<Boolean> f62526c = C4313h.m6542a("key_notifications_channel_created");

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Boolean> f62527d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<Boolean> f62528e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f62529f;

    /* JADX INFO: renamed from: g */
    public static final String f62530g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<Boolean> f62531h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<Boolean> f62532i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<Boolean> f62533j;

    /* JADX INFO: renamed from: k */
    public static final boolean f62534k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<Boolean> f62535l;

    /* JADX INFO: renamed from: m */
    public static final boolean f62536m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<Integer> f62537n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC4310e.a<String> f62538o;

    /* JADX INFO: renamed from: p */
    public static final String f62539p;

    /* JADX INFO: renamed from: q */
    public static volatile Integer f62540q;

    static {
        C4313h.m6542a("is_offboard_notification_settings_updated");
        f62527d = C4313h.m6542a("key_notifications_enabled");
        f62528e = C4313h.m6542a("key_notifications_allow_explicit_sync");
        f62529f = C4313h.m6545d("key_notifications_daily_sync_check");
        f62530g = "0";
        f62531h = C4313h.m6542a("key_notifications_music_enabled");
        f62532i = C4313h.m6542a("key_notifications_music_enabled_sync");
        String value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue();
        C19981l.m26524f(value, "getValue(...)");
        f62533j = C4313h.m6542a(value);
        f62534k = true;
        String value2 = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS.getValue();
        C19981l.m26524f(value2, "getValue(...)");
        f62535l = C4313h.m6542a(value2);
        f62536m = true;
        f62537n = C4313h.m6543b("key_onboarding_artistshows_notification_enabled");
        C4313h.m6543b("key_onboarding_social_notification_enabled");
        f62538o = C4313h.m6545d("key_notifications_token");
        f62539p = "";
    }

    /* JADX INFO: renamed from: a */
    public static C19374E0 m25817a() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m25818b(AbstractC18775c abstractC18775c) {
        C19461s0 c19461s0;
        if (abstractC18775c instanceof C19461s0) {
            c19461s0 = (C19461s0) abstractC18775c;
            int i10 = c19461s0.f62522b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c19461s0.f62522b = i10 - Integer.MIN_VALUE;
            } else {
                c19461s0 = new C19461s0(abstractC18775c);
            }
        } else {
            c19461s0 = new C19461s0(abstractC18775c);
        }
        Object objM16692v = c19461s0.f62521a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c19461s0.f62522b;
        if (i11 == 0) {
            C8541r.m11034b(objM16692v);
            if (f62540q != null) {
                return Unit.f64582a;
            }
            C4855b0 c4855b0 = new C4855b0(m25817a().m25678c(f62537n, 0), new C19459r0(2, null));
            c19461s0.f62522b = 1;
            objM16692v = C12947Q0.m16692v(c4855b0, c19461s0);
            if (objM16692v == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM16692v);
        }
        int iIntValue = ((Number) objM16692v).intValue();
        synchronized (f62524a) {
            if (f62540q == null) {
                f62540q = new Integer(iIntValue);
            }
        }
        return Unit.f64582a;
    }
}
