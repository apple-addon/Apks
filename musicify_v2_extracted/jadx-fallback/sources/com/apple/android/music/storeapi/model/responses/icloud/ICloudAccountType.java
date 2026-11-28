package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;", "", "<init>", "(Ljava/lang/String;I)V", "ADULT", "EDU_U13", "FAMILY_U13", "EDU_FAMILY_U13", "EDU_18", "U18", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ICloudAccountType extends java.lang.Enum<com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[] $VALUES = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType ADULT = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType EDU_18 = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType EDU_FAMILY_U13 = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType EDU_U13 = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType FAMILY_U13 = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType U18 = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[] $values() {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.ADULT
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.EDU_U13
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r2 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.FAMILY_U13
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r3 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.EDU_FAMILY_U13
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r4 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.EDU_18
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r5 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.U18
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[] r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType
            java.lang.String r1 = "ADULT"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.ADULT = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType
            java.lang.String r1 = "EDU_U13"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.EDU_U13 = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType
            java.lang.String r1 = "FAMILY_U13"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.FAMILY_U13 = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType
            java.lang.String r1 = "EDU_FAMILY_U13"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.EDU_FAMILY_U13 = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType
            java.lang.String r1 = "EDU_18"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.EDU_18 = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType
            java.lang.String r1 = "U18"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.U18 = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[] r0 = $values()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.$ENTRIES = r0
            return
    }

    private ICloudAccountType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType> r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType r1 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType) r1
            return r1
    }

    public static com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[] values() {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[] r0 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudAccountType[]) r0
            return r0
    }
}
