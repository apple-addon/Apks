package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "", "<init>", "(Ljava/lang/String;I)V", "ADULT", "TEEN", "CHILD", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ICloudMemberType extends java.lang.Enum<com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] $VALUES = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType ADULT = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType CHILD = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType TEEN = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] $values() {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.ADULT
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r1 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.TEEN
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r2 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.CHILD
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType
            java.lang.String r1 = "ADULT"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.ADULT = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType
            java.lang.String r1 = "TEEN"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.TEEN = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType
            java.lang.String r1 = "CHILD"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.CHILD = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] r0 = $values()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.$ENTRIES = r0
            return
    }

    private ICloudMemberType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType> r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r1 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType) r1
            return r1
    }

    public static com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] values() {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] r0 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[]) r0
            return r0
    }
}
