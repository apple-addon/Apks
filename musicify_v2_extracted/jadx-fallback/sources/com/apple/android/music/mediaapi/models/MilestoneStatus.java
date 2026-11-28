package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/models/MilestoneStatus;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "IN_PROGRESS", "ACHIEVED", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum MilestoneStatus extends java.lang.Enum<com.apple.android.music.mediaapi.models.MilestoneStatus> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.models.MilestoneStatus[] $VALUES = null;
    public static final com.apple.android.music.mediaapi.models.MilestoneStatus ACHIEVED = null;
    public static final com.apple.android.music.mediaapi.models.MilestoneStatus IN_PROGRESS = null;
    private final java.lang.String key;

    private static final /* synthetic */ com.apple.android.music.mediaapi.models.MilestoneStatus[] $values() {
            com.apple.android.music.mediaapi.models.MilestoneStatus r0 = com.apple.android.music.mediaapi.models.MilestoneStatus.IN_PROGRESS
            com.apple.android.music.mediaapi.models.MilestoneStatus r1 = com.apple.android.music.mediaapi.models.MilestoneStatus.ACHIEVED
            com.apple.android.music.mediaapi.models.MilestoneStatus[] r0 = new com.apple.android.music.mediaapi.models.MilestoneStatus[]{r0, r1}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.models.MilestoneStatus r0 = new com.apple.android.music.mediaapi.models.MilestoneStatus
            java.lang.String r1 = "in-progress"
            java.lang.String r2 = "IN_PROGRESS"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.MilestoneStatus.IN_PROGRESS = r0
            com.apple.android.music.mediaapi.models.MilestoneStatus r0 = new com.apple.android.music.mediaapi.models.MilestoneStatus
            java.lang.String r1 = "achieved"
            java.lang.String r2 = "ACHIEVED"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.MilestoneStatus.ACHIEVED = r0
            com.apple.android.music.mediaapi.models.MilestoneStatus[] r0 = $values()
            com.apple.android.music.mediaapi.models.MilestoneStatus.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.models.MilestoneStatus.$ENTRIES = r0
            return
    }

    private MilestoneStatus(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.key = r3
            return
    }

    public static p169hi.a<com.apple.android.music.mediaapi.models.MilestoneStatus> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.models.MilestoneStatus.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.models.MilestoneStatus valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.models.MilestoneStatus> r0 = com.apple.android.music.mediaapi.models.MilestoneStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.models.MilestoneStatus r1 = (com.apple.android.music.mediaapi.models.MilestoneStatus) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.models.MilestoneStatus[] values() {
            com.apple.android.music.mediaapi.models.MilestoneStatus[] r0 = com.apple.android.music.mediaapi.models.MilestoneStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.models.MilestoneStatus[] r0 = (com.apple.android.music.mediaapi.models.MilestoneStatus[]) r0
            return r0
    }

    public final java.lang.String getKey() {
            r0 = this;
            java.lang.String r0 = r0.key
            return r0
    }
}
