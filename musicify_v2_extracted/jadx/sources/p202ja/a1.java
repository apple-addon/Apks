package p202ja;

import F9.j;
import O2.e;
import O2.h;
import Qj.InterfaceC1832g;
import Qj.y0;
import Qj.z0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.model.subscription.MusicSource;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus;
import com.google.gson.Gson;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import p020ai.q;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final e.a<String> f60650A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final e.a<Long> f60651B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final e.a<String> f60652C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final e.a<String> f60653D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final String f60654E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final e.a<Boolean> f60655F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final e.a<String> f60656G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final y0 f60657H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final AtomicBoolean f60658I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a1 f60659a = new a1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e.a<String> f60660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e.a<String> f60661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<Integer> f60662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<String> f60663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f60664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<String> f60665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e.a<Boolean> f60666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e.a<String> f60667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e.a<Boolean> f60668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e.a<Boolean> f60669k;
    public static final e.a<Boolean> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e.a<String> f60670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e.a<Integer> f60671n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e.a<String> f60672o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e.a<String> f60673p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e.a<String> f60674q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e.a<String> f60675r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e.a<Long> f60676s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e.a<String> f60677t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e.a<Boolean> f60678u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e.a<Boolean> f60679v;
    public static final e.a<Boolean> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final e.a<Boolean> f60680x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final e.a<String> f60681y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final e.a<String> f60682z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MusicStatus f60683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MusicReason f60684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final MusicSource f60685c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f60686d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f60687e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f60688f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f60689g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Boolean f60690h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Boolean f60691i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final SubscriptionStatusFamily f60692j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Boolean f60693k;

        public a(MusicStatus status, MusicReason musicReason, MusicSource musicSource, boolean z10, String str, boolean z11, boolean z12, Boolean bool, Boolean bool2, SubscriptionStatusFamily subscriptionStatusFamily, Boolean bool3) {
            l.g(status, "status");
            this.f60683a = status;
            this.f60684b = musicReason;
            this.f60685c = musicSource;
            this.f60686d = z10;
            this.f60687e = str;
            this.f60688f = z11;
            this.f60689g = z12;
            this.f60690h = bool;
            this.f60691i = bool2;
            this.f60692j = subscriptionStatusFamily;
            this.f60693k = bool3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f60683a == aVar.f60683a && this.f60684b == aVar.f60684b && this.f60685c == aVar.f60685c && this.f60686d == aVar.f60686d && l.c(this.f60687e, aVar.f60687e) && this.f60688f == aVar.f60688f && this.f60689g == aVar.f60689g && l.c(this.f60690h, aVar.f60690h) && l.c(this.f60691i, aVar.f60691i) && l.c(this.f60692j, aVar.f60692j) && l.c(this.f60693k, aVar.f60693k);
        }

        public final int hashCode() {
            int iHashCode = this.f60683a.hashCode() * 31;
            MusicReason musicReason = this.f60684b;
            int iHashCode2 = (iHashCode + (musicReason == null ? 0 : musicReason.hashCode())) * 31;
            MusicSource musicSource = this.f60685c;
            int iB = j.b((iHashCode2 + (musicSource == null ? 0 : musicSource.hashCode())) * 31, 31, this.f60686d);
            String str = this.f60687e;
            int iB2 = j.b(j.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f60688f), 31, this.f60689g);
            Boolean bool = this.f60690h;
            int iHashCode3 = (iB2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.f60691i;
            int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            SubscriptionStatusFamily subscriptionStatusFamily = this.f60692j;
            int iHashCode5 = (iHashCode4 + (subscriptionStatusFamily == null ? 0 : subscriptionStatusFamily.hashCode())) * 31;
            Boolean bool3 = this.f60693k;
            return iHashCode5 + (bool3 != null ? bool3.hashCode() : 0);
        }

        public final String toString() {
            return "MusicStatusUpdate(status=" + this.f60683a + ", reason=" + this.f60684b + ", source=" + this.f60685c + ", carrierUnlinked=" + this.f60686d + ", subscriptionPartner=" + this.f60687e + ", isFamilySubscription=" + this.f60688f + ", isPurchaser=" + this.f60689g + ", isInFreeTrial=" + this.f60690h + ", eligibleForFreeTrial=" + this.f60691i + ", family=" + this.f60692j + ", isMinor=" + this.f60693k + ")";
        }
    }

    static {
        h.a("key_phone_permissions_denied");
        f60660b = h.d("key_carrier_code_name");
        f60661c = h.d("key_carrier_display_name");
        f60662d = h.b("key_carrier_offer_months");
        f60663e = h.d("key_carrier_partner_status_name");
        f60664f = "UNDEFINED";
        f60665g = h.d("key_carrier_phone_number");
        f60666h = h.a("key_carrier_unlinked");
        f60667i = h.d("key_cip_offer_product_code");
        f60668j = h.a("key_has_cip_linked_referrer_indicator");
        h.a("carrier_eligibility_check");
        f60669k = h.a("subscription_is_family");
        l = h.a("key_is_pricehcnage_onappstart");
        f60670m = h.d("key_price_change_pending");
        f60671n = h.b("key_last_price_change_shown");
        f60672o = h.d("key_string_cta_no_trial");
        f60673p = h.d("key_string_cta_offer");
        f60674q = h.d("key_string_upsell_desc");
        f60675r = h.d("key_string_upsell_desc_no_trial");
        f60676s = h.c("key_student_revocation_check");
        f60677t = h.d("subscription_family");
        f60678u = h.a("subscription_free_trial");
        f60679v = h.a("userIsInFreeTrial");
        w = h.a("subscription_is_minor");
        f60680x = h.a("subscription_is_purchaser");
        f60681y = h.d("key_subscription_offers");
        f60682z = h.d("subscription_partner");
        f60650A = h.d("subscription_reason");
        f60651B = h.c("subscription_refresh");
        f60652C = h.d("subscription_source");
        f60653D = h.d("subscription_status");
        f60654E = "DISABLED";
        f60655F = h.a("user_has_used_app_before");
        f60656G = h.d("family_price_subtext");
        f60657H = z0.a(null);
        f60658I = new AtomicBoolean(false);
    }

    public static InterfaceC1832g a() {
        return j().c(f60667i, "");
    }

    public static final int b() {
        Integer num;
        e eVar = (e) f60657H.getValue();
        if (eVar == null || (num = (Integer) eVar.c(f60662d)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static final CarrierStatus c() {
        String str;
        Object objA;
        e eVar = (e) f60657H.getValue();
        if (eVar == null || (str = (String) eVar.c(f60663e)) == null) {
            str = f60664f;
        }
        try {
            objA = CarrierStatus.valueOf(str);
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        Object obj = CarrierStatus.UNDEFINED;
        if (objA instanceof q.a) {
            objA = obj;
        }
        return (CarrierStatus) objA;
    }

    public static final boolean d() {
        Boolean bool;
        e eVar = (e) f60657H.getValue();
        if (eVar == null || (bool = (Boolean) eVar.c(f60678u)) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static final SubscriptionStatusFamily e() {
        Object objA;
        e eVar = (e) f60657H.getValue();
        String str = eVar != null ? (String) eVar.c(f60677t) : null;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            objA = (SubscriptionStatusFamily) new Gson().fromJson(str, SubscriptionStatusFamily.class);
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        return (SubscriptionStatusFamily) (objA instanceof q.a ? null : objA);
    }

    public static final boolean f() {
        Boolean bool;
        e eVar = (e) f60657H.getValue();
        if (eVar == null || (bool = (Boolean) eVar.c(w)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static String g() {
        String str;
        e eVar = (e) f60657H.getValue();
        return (eVar == null || (str = (String) eVar.c(f60681y)) == null) ? "" : str;
    }

    public static final MusicReason h() {
        String str;
        Object objA;
        e eVar = (e) f60657H.getValue();
        if (eVar == null || (str = (String) eVar.c(f60650A)) == null) {
            return MusicReason.NOT_LOGGED_IN;
        }
        try {
            objA = MusicReason.valueOf(str);
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        Object obj = MusicReason.NOT_LOGGED_IN;
        if (objA instanceof q.a) {
            objA = obj;
        }
        return (MusicReason) objA;
    }

    public static final MusicStatus i() {
        String str;
        Object objA;
        e eVar = (e) f60657H.getValue();
        if (eVar == null || (str = (String) eVar.c(f60653D)) == null) {
            return MusicStatus.DISABLED;
        }
        f60659a.getClass();
        if (str.length() == 0) {
            return MusicStatus.DISABLED;
        }
        try {
            objA = MusicStatus.valueOf(str);
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        Object obj = MusicStatus.DISABLED;
        if (objA instanceof q.a) {
            objA = obj;
        }
        return (MusicStatus) objA;
    }

    public static E0 j() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.c().e();
    }

    public static final boolean k() {
        f60659a.getClass();
        return ((Boolean) j().d(w, Boolean.FALSE)).booleanValue();
    }

    public static final void l(String str) {
        f60659a.getClass();
        j().h(f60667i, str);
    }

    public static final void m() {
        f60659a.getClass();
        j().h(f60655F, Boolean.TRUE);
    }
}
