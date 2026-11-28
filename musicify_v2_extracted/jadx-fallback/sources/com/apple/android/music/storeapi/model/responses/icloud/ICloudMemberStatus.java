package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;", "", "<init>", "(Ljava/lang/String;I)V", "ADDED", "ACCEPTED", "INVITE_SENT", "INVITE_EXPIRED", "INVITE_REJECTED", "CHILD_TRANSFER_SENT", "CHILD_TRANSFER_EXPIRED", "CHILD_TRANSFER_REJECTED", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum ICloudMemberStatus extends java.lang.Enum<com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[] $VALUES = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus ACCEPTED = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus ADDED = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus CHILD_TRANSFER_EXPIRED = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus CHILD_TRANSFER_REJECTED = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus CHILD_TRANSFER_SENT = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus INVITE_EXPIRED = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus INVITE_REJECTED = null;
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus INVITE_SENT = null;

    private static final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[] $values() {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.ADDED
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r1 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.ACCEPTED
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r2 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.INVITE_SENT
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r3 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.INVITE_EXPIRED
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r4 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.INVITE_REJECTED
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r5 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.CHILD_TRANSFER_SENT
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r6 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.CHILD_TRANSFER_EXPIRED
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r7 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.CHILD_TRANSFER_REJECTED
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[] r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[]{r0, r1, r2, r3, r4, r5, r6, r7}
            return r0
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus
            java.lang.String r1 = "ADDED"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.ADDED = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus
            java.lang.String r1 = "ACCEPTED"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.ACCEPTED = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus
            java.lang.String r1 = "INVITE_SENT"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.INVITE_SENT = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus
            java.lang.String r1 = "INVITE_EXPIRED"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.INVITE_EXPIRED = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus
            java.lang.String r1 = "INVITE_REJECTED"
            r2 = 4
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.INVITE_REJECTED = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus
            java.lang.String r1 = "CHILD_TRANSFER_SENT"
            r2 = 5
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.CHILD_TRANSFER_SENT = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus
            java.lang.String r1 = "CHILD_TRANSFER_EXPIRED"
            r2 = 6
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.CHILD_TRANSFER_EXPIRED = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus
            java.lang.String r1 = "CHILD_TRANSFER_REJECTED"
            r2 = 7
            r0.<init>(r1, r2)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.CHILD_TRANSFER_REJECTED = r0
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[] r0 = $values()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.$ENTRIES = r0
            return
    }

    private ICloudMemberStatus(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus> getEntries() {
            hi.a r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.$ENTRIES
            return r0
    }

    public static com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus> r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus r1 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus) r1
            return r1
    }

    public static com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[] values() {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[] r0 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus[]) r0
            return r0
    }
}
