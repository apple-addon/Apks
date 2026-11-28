package p377s6;

import com.google.android.gms.internal.play_billing.C4835y;
import com.google.android.gms.internal.play_billing.F2;
import com.google.android.gms.internal.play_billing.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f75263a = 0;

    static {
        F2 f10 = F2.PURCHASES_UPDATED_ACTION;
        F2 f11 = F2.LOCAL_PURCHASES_UPDATED_ACTION;
        F2 f12 = F2.ALTERNATIVE_BILLING_ACTION;
        C4835y.a("com.android.vending.billing.PURCHASES_UPDATED", f10);
        C4835y.a("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", f11);
        C4835y.a("com.android.vending.billing.ALTERNATIVE_BILLING", f12);
        O.a(3, new Object[]{"com.android.vending.billing.PURCHASES_UPDATED", f10, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", f11, "com.android.vending.billing.ALTERNATIVE_BILLING", f12}, null);
    }
}
