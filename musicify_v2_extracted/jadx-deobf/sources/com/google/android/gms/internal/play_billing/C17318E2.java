package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.E2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17318E2 implements InterfaceC17494s1 {

    /* JADX INFO: renamed from: a */
    public static final C17318E2 f55392a = new C17318E2();

    @Override // com.google.android.gms.internal.play_billing.InterfaceC17494s1
    /* JADX INFO: renamed from: l */
    public final boolean mo21815l(int i10) {
        EnumC17322F2 enumC17322F2;
        if (i10 == 0) {
            enumC17322F2 = EnumC17322F2.BROADCAST_ACTION_UNSPECIFIED;
        } else if (i10 == 1) {
            enumC17322F2 = EnumC17322F2.PURCHASES_UPDATED_ACTION;
        } else if (i10 == 2) {
            enumC17322F2 = EnumC17322F2.LOCAL_PURCHASES_UPDATED_ACTION;
        } else if (i10 == 3) {
            enumC17322F2 = EnumC17322F2.ALTERNATIVE_BILLING_ACTION;
        } else if (i10 != 4) {
            enumC17322F2 = i10 != 5 ? null : EnumC17322F2.PLAY_BILLING_ACTIVITY_CREATED_ACTION;
        } else {
            enumC17322F2 = EnumC17322F2.IN_APP_BILLING_RESULT_UPDATE_ACTION;
        }
        return enumC17322F2 != null;
    }
}
