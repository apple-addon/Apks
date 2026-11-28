package p371Re;

import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.firebase.messaging.Constants;

/* JADX INFO: renamed from: Re.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5140F1 implements InterfaceC5193Q {

    /* JADX INFO: renamed from: b */
    public static final String[] f17463b = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};

    /* JADX INFO: renamed from: c */
    public static final String[] f17464c = {Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION, "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17465a;

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f17465a) {
            case 1:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20939n());
            default:
                return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20896J());
        }
    }
}
