package p868s6;

import com.google.android.gms.internal.play_billing.C17355O;
import com.google.android.gms.internal.play_billing.C17516y;
import com.google.android.gms.internal.play_billing.EnumC17322F2;

/* JADX INFO: renamed from: s6.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC23046P {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f76991a = 0;

    static {
        EnumC17322F2 enumC17322F2 = EnumC17322F2.PURCHASES_UPDATED_ACTION;
        EnumC17322F2 enumC17322F3 = EnumC17322F2.LOCAL_PURCHASES_UPDATED_ACTION;
        EnumC17322F2 enumC17322F4 = EnumC17322F2.ALTERNATIVE_BILLING_ACTION;
        C17516y.m22178a("com.android.vending.billing.PURCHASES_UPDATED", enumC17322F2);
        C17516y.m22178a("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", enumC17322F3);
        C17516y.m22178a("com.android.vending.billing.ALTERNATIVE_BILLING", enumC17322F4);
        C17355O.m21870a(3, new Object[]{"com.android.vending.billing.PURCHASES_UPDATED", enumC17322F2, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", enumC17322F3, "com.android.vending.billing.ALTERNATIVE_BILLING", enumC17322F4}, null);
    }
}
