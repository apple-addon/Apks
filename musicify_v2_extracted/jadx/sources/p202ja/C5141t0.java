package p202ja;

import O2.e;
import O2.h;
import Qj.C1824b0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.c;

/* JADX INFO: renamed from: ja.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5141t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5141t0 f60939a = new C5141t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<Long> f60940b = h.c("key_notifications_latest_erial_number");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<Boolean> f60941c = h.a("key_notifications_channel_created");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Boolean> f60942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<Boolean> f60943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<String> f60944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f60945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e.a<Boolean> f60946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e.a<Boolean> f60947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e.a<Boolean> f60948j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f60949k;
    public static final e.a<Boolean> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f60950m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e.a<Integer> f60951n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e.a<String> f60952o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f60953p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile Integer f60954q;

    static {
        h.a("is_offboard_notification_settings_updated");
        f60942d = h.a("key_notifications_enabled");
        f60943e = h.a("key_notifications_allow_explicit_sync");
        f60944f = h.d("key_notifications_daily_sync_check");
        f60945g = "0";
        f60946h = h.a("key_notifications_music_enabled");
        f60947i = h.a("key_notifications_music_enabled_sync");
        String value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS.getValue();
        l.f(value, "getValue(...)");
        f60948j = h.a(value);
        f60949k = true;
        String value2 = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS.getValue();
        l.f(value2, "getValue(...)");
        l = h.a(value2);
        f60950m = true;
        f60951n = h.b("key_onboarding_artistshows_notification_enabled");
        h.b("key_onboarding_social_notification_enabled");
        f60952o = h.d("key_notifications_token");
        f60953p = "";
    }

    public static E0 a() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(c cVar) {
        C5139s0 c5139s0;
        if (cVar instanceof C5139s0) {
            c5139s0 = (C5139s0) cVar;
            int i10 = c5139s0.f60937b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c5139s0.f60937b = i10 - Integer.MIN_VALUE;
            } else {
                c5139s0 = new C5139s0(cVar);
            }
        } else {
            c5139s0 = new C5139s0(cVar);
        }
        Object objV = c5139s0.f60936a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c5139s0.f60937b;
        if (i11 == 0) {
            r.b(objV);
            if (f60954q != null) {
                return Unit.f62964a;
            }
            C1824b0 c1824b0 = new C1824b0(a().c(f60951n, 0), new C5137r0(2, null));
            c5139s0.f60937b = 1;
            objV = Q0.v(c1824b0, c5139s0);
            if (objV == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objV);
        }
        int iIntValue = ((Number) objV).intValue();
        synchronized (f60939a) {
            if (f60954q == null) {
                f60954q = new Integer(iIntValue);
            }
        }
        return Unit.f62964a;
    }
}
