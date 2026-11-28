package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/CollaborationRole;", "", "role", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRole", "()Ljava/lang/String;", "Pending", "Host", "Collaborator", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum CollaborationRole extends java.lang.Enum<com.apple.android.music.mediaapi.models.internals.CollaborationRole> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.CollaborationRole[] $VALUES = null;
    public static final com.apple.android.music.mediaapi.models.internals.CollaborationRole Collaborator = null;
    public static final com.apple.android.music.mediaapi.models.internals.CollaborationRole Host = null;
    public static final com.apple.android.music.mediaapi.models.internals.CollaborationRole Pending = null;
    private final java.lang.String role;

    private static final /* synthetic */ com.apple.android.music.mediaapi.models.internals.CollaborationRole[] $values() {
            com.apple.android.music.mediaapi.models.internals.CollaborationRole r0 = com.apple.android.music.mediaapi.models.internals.CollaborationRole.Pending
            com.apple.android.music.mediaapi.models.internals.CollaborationRole r1 = com.apple.android.music.mediaapi.models.internals.CollaborationRole.Host
            com.apple.android.music.mediaapi.models.internals.CollaborationRole r2 = com.apple.android.music.mediaapi.models.internals.CollaborationRole.Collaborator
            com.apple.android.music.mediaapi.models.internals.CollaborationRole[] r0 = new com.apple.android.music.mediaapi.models.internals.CollaborationRole[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.models.internals.CollaborationRole r0 = new com.apple.android.music.mediaapi.models.internals.CollaborationRole
            java.lang.String r1 = "pending"
            java.lang.String r2 = "Pending"
            r3 = 0
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.CollaborationRole.Pending = r0
            com.apple.android.music.mediaapi.models.internals.CollaborationRole r0 = new com.apple.android.music.mediaapi.models.internals.CollaborationRole
            java.lang.String r1 = "host"
            java.lang.String r2 = "Host"
            r3 = 1
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.CollaborationRole.Host = r0
            com.apple.android.music.mediaapi.models.internals.CollaborationRole r0 = new com.apple.android.music.mediaapi.models.internals.CollaborationRole
            java.lang.String r1 = "collaborator"
            java.lang.String r2 = "Collaborator"
            r3 = 2
            r0.<init>(r2, r3, r1)
            com.apple.android.music.mediaapi.models.internals.CollaborationRole.Collaborator = r0
            com.apple.android.music.mediaapi.models.internals.CollaborationRole[] r0 = $values()
            com.apple.android.music.mediaapi.models.internals.CollaborationRole.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.models.internals.CollaborationRole.$ENTRIES = r0
            return
    }

    private CollaborationRole(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.role = r3
            return
    }

    public static p169hi.a<com.apple.android.music.mediaapi.models.internals.CollaborationRole> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.models.internals.CollaborationRole.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.models.internals.CollaborationRole valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.CollaborationRole> r0 = com.apple.android.music.mediaapi.models.internals.CollaborationRole.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.models.internals.CollaborationRole r1 = (com.apple.android.music.mediaapi.models.internals.CollaborationRole) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.models.internals.CollaborationRole[] values() {
            com.apple.android.music.mediaapi.models.internals.CollaborationRole[] r0 = com.apple.android.music.mediaapi.models.internals.CollaborationRole.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.models.internals.CollaborationRole[] r0 = (com.apple.android.music.mediaapi.models.internals.CollaborationRole[]) r0
            return r0
    }

    public final java.lang.String getRole() {
            r0 = this;
            java.lang.String r0 = r0.role
            return r0
    }
}
