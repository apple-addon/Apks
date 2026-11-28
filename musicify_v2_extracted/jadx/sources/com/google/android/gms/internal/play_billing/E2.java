package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E2 implements InterfaceC4813s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E2 f53947a = new E2();

    @Override // com.google.android.gms.internal.play_billing.InterfaceC4813s1
    public final boolean l(int i10) {
        F2 f10;
        if (i10 == 0) {
            f10 = F2.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i10 == 1) {
            f10 = F2.PURCHASES_UPDATED_ACTION;
        } else if (i10 == 2) {
            f10 = F2.LOCAL_PURCHASES_UPDATED_ACTION;
        } else if (i10 == 3) {
            f10 = F2.ALTERNATIVE_BILLING_ACTION;
        } else if (i10 != 4) {
            f10 = i10 != 5 ? null : F2.PLAY_BILLING_ACTIVITY_CREATED_ACTION;
        } else {
            f10 = F2.IN_APP_BILLING_RESULT_UPDATE_ACTION;
        }
        return f10 != null;
    }
}
