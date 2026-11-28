package Re;

import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.firebase.messaging.Constants;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F1 implements Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f17244b = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f17245c = {Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION, "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17246a;

    @Override // Re.Q
    public Object a() {
        switch (this.f17246a) {
            case 1:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).n());
            default:
                return Long.valueOf(((L4) I4.f53457b.get()).J());
        }
    }
}
