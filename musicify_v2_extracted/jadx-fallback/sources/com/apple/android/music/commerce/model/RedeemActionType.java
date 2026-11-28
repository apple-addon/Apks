package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemActionType;", "", "<init>", "(Ljava/lang/String;I)V", "REDEEM_CODE_SRV", "BUY_PRODUCT", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum RedeemActionType extends java.lang.Enum<com.apple.android.music.commerce.model.RedeemActionType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.commerce.model.RedeemActionType[] $VALUES = null;
    public static final com.apple.android.music.commerce.model.RedeemActionType BUY_PRODUCT = null;
    public static final com.apple.android.music.commerce.model.RedeemActionType REDEEM_CODE_SRV = null;

    private static final /* synthetic */ com.apple.android.music.commerce.model.RedeemActionType[] $values() {
            com.apple.android.music.commerce.model.RedeemActionType r0 = com.apple.android.music.commerce.model.RedeemActionType.REDEEM_CODE_SRV
            com.apple.android.music.commerce.model.RedeemActionType r1 = com.apple.android.music.commerce.model.RedeemActionType.BUY_PRODUCT
            com.apple.android.music.commerce.model.RedeemActionType[] r0 = new com.apple.android.music.commerce.model.RedeemActionType[]{r0, r1}
            return r0
    }

    static {
            com.apple.android.music.commerce.model.RedeemActionType r0 = new com.apple.android.music.commerce.model.RedeemActionType
            java.lang.String r1 = "REDEEM_CODE_SRV"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.commerce.model.RedeemActionType.REDEEM_CODE_SRV = r0
            com.apple.android.music.commerce.model.RedeemActionType r0 = new com.apple.android.music.commerce.model.RedeemActionType
            java.lang.String r1 = "BUY_PRODUCT"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.commerce.model.RedeemActionType.BUY_PRODUCT = r0
            com.apple.android.music.commerce.model.RedeemActionType[] r0 = $values()
            com.apple.android.music.commerce.model.RedeemActionType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.commerce.model.RedeemActionType.$ENTRIES = r0
            return
    }

    private RedeemActionType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.commerce.model.RedeemActionType> getEntries() {
            hi.a r0 = com.apple.android.music.commerce.model.RedeemActionType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.commerce.model.RedeemActionType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.commerce.model.RedeemActionType> r0 = com.apple.android.music.commerce.model.RedeemActionType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.commerce.model.RedeemActionType r1 = (com.apple.android.music.commerce.model.RedeemActionType) r1
            return r1
    }

    public static com.apple.android.music.commerce.model.RedeemActionType[] values() {
            com.apple.android.music.commerce.model.RedeemActionType[] r0 = com.apple.android.music.commerce.model.RedeemActionType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.commerce.model.RedeemActionType[] r0 = (com.apple.android.music.commerce.model.RedeemActionType[]) r0
            return r0
    }
}
