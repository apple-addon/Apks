package p712ja;

import ai.C8540q;
import ai.C8541r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicSource;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import com.google.gson.Gson;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;

/* JADX INFO: renamed from: ja.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19418a1 {

    /* JADX INFO: renamed from: A */
    public static final AbstractC4310e.a<String> f62228A;

    /* JADX INFO: renamed from: B */
    public static final AbstractC4310e.a<Long> f62229B;

    /* JADX INFO: renamed from: C */
    public static final AbstractC4310e.a<String> f62230C;

    /* JADX INFO: renamed from: D */
    public static final AbstractC4310e.a<String> f62231D;

    /* JADX INFO: renamed from: E */
    public static final String f62232E;

    /* JADX INFO: renamed from: F */
    public static final AbstractC4310e.a<Boolean> f62233F;

    /* JADX INFO: renamed from: G */
    public static final AbstractC4310e.a<String> f62234G;

    /* JADX INFO: renamed from: H */
    public static final C4901y0 f62235H;

    /* JADX INFO: renamed from: I */
    public static final AtomicBoolean f62236I;

    /* JADX INFO: renamed from: a */
    public static final C19418a1 f62237a = new C19418a1();

    /* JADX INFO: renamed from: b */
    public static final AbstractC4310e.a<String> f62238b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC4310e.a<String> f62239c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<Integer> f62240d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<String> f62241e;

    /* JADX INFO: renamed from: f */
    public static final String f62242f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<String> f62243g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC4310e.a<Boolean> f62244h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC4310e.a<String> f62245i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC4310e.a<Boolean> f62246j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC4310e.a<Boolean> f62247k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC4310e.a<Boolean> f62248l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC4310e.a<String> f62249m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC4310e.a<Integer> f62250n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC4310e.a<String> f62251o;

    /* JADX INFO: renamed from: p */
    public static final AbstractC4310e.a<String> f62252p;

    /* JADX INFO: renamed from: q */
    public static final AbstractC4310e.a<String> f62253q;

    /* JADX INFO: renamed from: r */
    public static final AbstractC4310e.a<String> f62254r;

    /* JADX INFO: renamed from: s */
    public static final AbstractC4310e.a<Long> f62255s;

    /* JADX INFO: renamed from: t */
    public static final AbstractC4310e.a<String> f62256t;

    /* JADX INFO: renamed from: u */
    public static final AbstractC4310e.a<Boolean> f62257u;

    /* JADX INFO: renamed from: v */
    public static final AbstractC4310e.a<Boolean> f62258v;

    /* JADX INFO: renamed from: w */
    public static final AbstractC4310e.a<Boolean> f62259w;

    /* JADX INFO: renamed from: x */
    public static final AbstractC4310e.a<Boolean> f62260x;

    /* JADX INFO: renamed from: y */
    public static final AbstractC4310e.a<String> f62261y;

    /* JADX INFO: renamed from: z */
    public static final AbstractC4310e.a<String> f62262z;

    /* JADX INFO: renamed from: ja.a1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final MusicStatus f62263a;

        /* JADX INFO: renamed from: b */
        public final MusicReason f62264b;

        /* JADX INFO: renamed from: c */
        public final MusicSource f62265c;

        /* JADX INFO: renamed from: d */
        public final boolean f62266d;

        /* JADX INFO: renamed from: e */
        public final String f62267e;

        /* JADX INFO: renamed from: f */
        public final boolean f62268f;

        /* JADX INFO: renamed from: g */
        public final boolean f62269g;

        /* JADX INFO: renamed from: h */
        public final Boolean f62270h;

        /* JADX INFO: renamed from: i */
        public final Boolean f62271i;

        /* JADX INFO: renamed from: j */
        public final SubscriptionStatusFamily f62272j;

        /* JADX INFO: renamed from: k */
        public final Boolean f62273k;

        public a(MusicStatus status, MusicReason musicReason, MusicSource musicSource, boolean z10, String str, boolean z11, boolean z12, Boolean bool, Boolean bool2, SubscriptionStatusFamily subscriptionStatusFamily, Boolean bool3) {
            C19981l.m26525g(status, "status");
            this.f62263a = status;
            this.f62264b = musicReason;
            this.f62265c = musicSource;
            this.f62266d = z10;
            this.f62267e = str;
            this.f62268f = z11;
            this.f62269g = z12;
            this.f62270h = bool;
            this.f62271i = bool2;
            this.f62272j = subscriptionStatusFamily;
            this.f62273k = bool3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f62263a == aVar.f62263a && this.f62264b == aVar.f62264b && this.f62265c == aVar.f62265c && this.f62266d == aVar.f62266d && C19981l.m26521c(this.f62267e, aVar.f62267e) && this.f62268f == aVar.f62268f && this.f62269g == aVar.f62269g && C19981l.m26521c(this.f62270h, aVar.f62270h) && C19981l.m26521c(this.f62271i, aVar.f62271i) && C19981l.m26521c(this.f62272j, aVar.f62272j) && C19981l.m26521c(this.f62273k, aVar.f62273k);
        }

        public final int hashCode() {
            int iHashCode = this.f62263a.hashCode() * 31;
            MusicReason musicReason = this.f62264b;
            int iHashCode2 = (iHashCode + (musicReason == null ? 0 : musicReason.hashCode())) * 31;
            MusicSource musicSource = this.f62265c;
            int iM2296b = C1364j.m2296b((iHashCode2 + (musicSource == null ? 0 : musicSource.hashCode())) * 31, 31, this.f62266d);
            String str = this.f62267e;
            int iM2296b2 = C1364j.m2296b(C1364j.m2296b((iM2296b + (str == null ? 0 : str.hashCode())) * 31, 31, this.f62268f), 31, this.f62269g);
            Boolean bool = this.f62270h;
            int iHashCode3 = (iM2296b2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.f62271i;
            int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            SubscriptionStatusFamily subscriptionStatusFamily = this.f62272j;
            int iHashCode5 = (iHashCode4 + (subscriptionStatusFamily == null ? 0 : subscriptionStatusFamily.hashCode())) * 31;
            Boolean bool3 = this.f62273k;
            return iHashCode5 + (bool3 != null ? bool3.hashCode() : 0);
        }

        public final String toString() {
            return "MusicStatusUpdate(status=" + this.f62263a + ", reason=" + this.f62264b + ", source=" + this.f62265c + ", carrierUnlinked=" + this.f62266d + ", subscriptionPartner=" + this.f62267e + ", isFamilySubscription=" + this.f62268f + ", isPurchaser=" + this.f62269g + ", isInFreeTrial=" + this.f62270h + ", eligibleForFreeTrial=" + this.f62271i + ", family=" + this.f62272j + ", isMinor=" + this.f62273k + ")";
        }
    }

    static {
        C4313h.m6542a("key_phone_permissions_denied");
        f62238b = C4313h.m6545d("key_carrier_code_name");
        f62239c = C4313h.m6545d("key_carrier_display_name");
        f62240d = C4313h.m6543b("key_carrier_offer_months");
        f62241e = C4313h.m6545d("key_carrier_partner_status_name");
        f62242f = "UNDEFINED";
        f62243g = C4313h.m6545d("key_carrier_phone_number");
        f62244h = C4313h.m6542a("key_carrier_unlinked");
        f62245i = C4313h.m6545d("key_cip_offer_product_code");
        f62246j = C4313h.m6542a("key_has_cip_linked_referrer_indicator");
        C4313h.m6542a("carrier_eligibility_check");
        f62247k = C4313h.m6542a("subscription_is_family");
        f62248l = C4313h.m6542a("key_is_pricehcnage_onappstart");
        f62249m = C4313h.m6545d("key_price_change_pending");
        f62250n = C4313h.m6543b("key_last_price_change_shown");
        f62251o = C4313h.m6545d("key_string_cta_no_trial");
        f62252p = C4313h.m6545d("key_string_cta_offer");
        f62253q = C4313h.m6545d("key_string_upsell_desc");
        f62254r = C4313h.m6545d("key_string_upsell_desc_no_trial");
        f62255s = C4313h.m6544c("key_student_revocation_check");
        f62256t = C4313h.m6545d("subscription_family");
        f62257u = C4313h.m6542a("subscription_free_trial");
        f62258v = C4313h.m6542a("userIsInFreeTrial");
        f62259w = C4313h.m6542a("subscription_is_minor");
        f62260x = C4313h.m6542a("subscription_is_purchaser");
        f62261y = C4313h.m6545d("key_subscription_offers");
        f62262z = C4313h.m6545d("subscription_partner");
        f62228A = C4313h.m6545d("subscription_reason");
        f62229B = C4313h.m6544c("subscription_refresh");
        f62230C = C4313h.m6545d("subscription_source");
        f62231D = C4313h.m6545d("subscription_status");
        f62232E = "DISABLED";
        f62233F = C4313h.m6542a("user_has_used_app_before");
        f62234G = C4313h.m6545d("family_price_subtext");
        f62235H = C4903z0.m7132a(null);
        f62236I = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC4864g m25760a() {
        return m25769j().m25678c(f62245i, "");
    }

    /* JADX INFO: renamed from: b */
    public static final int m25761b() {
        Integer num;
        AbstractC4310e abstractC4310e = (AbstractC4310e) f62235H.getValue();
        if (abstractC4310e == null || (num = (Integer) abstractC4310e.mo6534c(f62240d)) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: c */
    public static final CarrierStatus m25762c() {
        String str;
        Object objM11033a;
        AbstractC4310e abstractC4310e = (AbstractC4310e) f62235H.getValue();
        if (abstractC4310e == null || (str = (String) abstractC4310e.mo6534c(f62241e)) == null) {
            str = f62242f;
        }
        try {
            objM11033a = CarrierStatus.valueOf(str);
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Object obj = CarrierStatus.UNDEFINED;
        if (objM11033a instanceof C8540q.a) {
            objM11033a = obj;
        }
        return (CarrierStatus) objM11033a;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m25763d() {
        Boolean bool;
        AbstractC4310e abstractC4310e = (AbstractC4310e) f62235H.getValue();
        if (abstractC4310e == null || (bool = (Boolean) abstractC4310e.mo6534c(f62257u)) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: e */
    public static final SubscriptionStatusFamily m25764e() {
        Object objM11033a;
        AbstractC4310e abstractC4310e = (AbstractC4310e) f62235H.getValue();
        String str = abstractC4310e != null ? (String) abstractC4310e.mo6534c(f62256t) : null;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            objM11033a = (SubscriptionStatusFamily) new Gson().fromJson(str, SubscriptionStatusFamily.class);
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        return (SubscriptionStatusFamily) (objM11033a instanceof C8540q.a ? null : objM11033a);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m25765f() {
        Boolean bool;
        AbstractC4310e abstractC4310e = (AbstractC4310e) f62235H.getValue();
        if (abstractC4310e == null || (bool = (Boolean) abstractC4310e.mo6534c(f62259w)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public static String m25766g() {
        String str;
        AbstractC4310e abstractC4310e = (AbstractC4310e) f62235H.getValue();
        return (abstractC4310e == null || (str = (String) abstractC4310e.mo6534c(f62261y)) == null) ? "" : str;
    }

    /* JADX INFO: renamed from: h */
    public static final MusicReason m25767h() {
        String str;
        Object objM11033a;
        AbstractC4310e abstractC4310e = (AbstractC4310e) f62235H.getValue();
        if (abstractC4310e == null || (str = (String) abstractC4310e.mo6534c(f62228A)) == null) {
            return MusicReason.NOT_LOGGED_IN;
        }
        try {
            objM11033a = MusicReason.valueOf(str);
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Object obj = MusicReason.NOT_LOGGED_IN;
        if (objM11033a instanceof C8540q.a) {
            objM11033a = obj;
        }
        return (MusicReason) objM11033a;
    }

    /* JADX INFO: renamed from: i */
    public static final MusicStatus m25768i() {
        String str;
        Object objM11033a;
        AbstractC4310e abstractC4310e = (AbstractC4310e) f62235H.getValue();
        if (abstractC4310e == null || (str = (String) abstractC4310e.mo6534c(f62231D)) == null) {
            return MusicStatus.DISABLED;
        }
        f62237a.getClass();
        if (str.length() == 0) {
            return MusicStatus.DISABLED;
        }
        try {
            objM11033a = MusicStatus.valueOf(str);
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Object obj = MusicStatus.DISABLED;
        if (objM11033a instanceof C8540q.a) {
            objM11033a = obj;
        }
        return (MusicStatus) objM11033a;
    }

    /* JADX INFO: renamed from: j */
    public static C19374E0 m25769j() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15195c().m15187e();
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m25770k() {
        f62237a.getClass();
        return ((Boolean) m25769j().m25679d(f62259w, Boolean.FALSE)).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    public static final void m25771l(String str) {
        f62237a.getClass();
        m25769j().m25683h(f62245i, str);
    }

    /* JADX INFO: renamed from: m */
    public static final void m25772m() {
        f62237a.getClass();
        m25769j().m25683h(f62233F, Boolean.TRUE);
    }
}
