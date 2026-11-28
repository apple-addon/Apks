package com.apple.android.music.storeapi.model.responses.carrier;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierBundleStatus;", "", "<init>", "(Ljava/lang/String;I)V", "CONFIRMED", "DENIED", "FAILED", "HEADER_ENRICHEMENT", "MANUAL", "REPEAT", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum CarrierBundleStatus extends java.lang.Enum<com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[] $VALUES = null;

    @com.google.gson.annotations.SerializedName("1")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus CONFIRMED = null;

    @com.google.gson.annotations.SerializedName("2")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus DENIED = null;

    @com.google.gson.annotations.SerializedName("3")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus FAILED = null;

    @com.google.gson.annotations.SerializedName("4")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus HEADER_ENRICHEMENT = null;

    @com.google.gson.annotations.SerializedName("5")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus MANUAL = null;

    @com.google.gson.annotations.SerializedName("6")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus REPEAT = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[] $values() {
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.CONFIRMED
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.DENIED
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r2 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.FAILED
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r3 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.HEADER_ENRICHEMENT
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r4 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.MANUAL
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r5 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.REPEAT
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[] r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus
            java.lang.String r1 = "CONFIRMED"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.CONFIRMED = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus
            java.lang.String r1 = "DENIED"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.DENIED = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus
            java.lang.String r1 = "FAILED"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.FAILED = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus
            java.lang.String r1 = "HEADER_ENRICHEMENT"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.HEADER_ENRICHEMENT = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus
            java.lang.String r1 = "MANUAL"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.MANUAL = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus
            java.lang.String r1 = "REPEAT"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.REPEAT = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[] r0 = $values()
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.$ENTRIES = r0
            return
    }

    private CarrierBundleStatus(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus> r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus r1 = (com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus) r1
            return r1
    }

    public static com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[] values() {
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[] r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[] r0 = (com.apple.android.music.storeapi.model.responses.carrier.CarrierBundleStatus[]) r0
            return r0
    }
}
