package com.apple.android.music.storeapi.model.responses.carrier;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierStatus;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "LAUNCHED", "IN_PILOT", "UNDEFINED", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum CarrierStatus extends java.lang.Enum<com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[] $VALUES = null;

    @com.google.gson.annotations.SerializedName("2")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus IN_PILOT = null;

    @com.google.gson.annotations.SerializedName("1")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus LAUNCHED = null;
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus UNDEFINED = null;

    @com.google.gson.annotations.SerializedName("0")
    public static final com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus UNKNOWN = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[] $values() {
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.UNKNOWN
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.LAUNCHED
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r2 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.IN_PILOT
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r3 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.UNDEFINED
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[] r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus
            java.lang.String r1 = "UNKNOWN"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.UNKNOWN = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus
            java.lang.String r1 = "LAUNCHED"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.LAUNCHED = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus
            java.lang.String r1 = "IN_PILOT"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.IN_PILOT = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r0 = new com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus
            java.lang.String r1 = "UNDEFINED"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.UNDEFINED = r0
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[] r0 = $values()
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.$ENTRIES = r0
            return
    }

    private CarrierStatus(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus> r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus r1 = (com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus) r1
            return r1
    }

    public static com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[] values() {
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[] r0 = com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[] r0 = (com.apple.android.music.storeapi.model.responses.carrier.CarrierStatus[]) r0
            return r0
    }
}
