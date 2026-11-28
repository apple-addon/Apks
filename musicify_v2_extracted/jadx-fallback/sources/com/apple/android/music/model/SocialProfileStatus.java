package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final enum SocialProfileStatus extends java.lang.Enum<com.apple.android.music.model.SocialProfileStatus> {
    private static final /* synthetic */ com.apple.android.music.model.SocialProfileStatus[] $VALUES = null;
    public static final com.apple.android.music.model.SocialProfileStatus PROFILE_BLOCKED = null;
    public static final com.apple.android.music.model.SocialProfileStatus PROFILE_FOLLOWING = null;
    public static final com.apple.android.music.model.SocialProfileStatus PROFILE_FOLLOW_REQUESTED = null;
    public static final com.apple.android.music.model.SocialProfileStatus PROFILE_NONE = null;
    public static final com.apple.android.music.model.SocialProfileStatus PROFILE_NOT_FOLLOWING = null;
    public static final com.apple.android.music.model.SocialProfileStatus PROFILE_SELF = null;
    private final java.lang.String status;

    private static /* synthetic */ com.apple.android.music.model.SocialProfileStatus[] $values() {
            com.apple.android.music.model.SocialProfileStatus r0 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            com.apple.android.music.model.SocialProfileStatus r2 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING
            com.apple.android.music.model.SocialProfileStatus r3 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
            com.apple.android.music.model.SocialProfileStatus r4 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            com.apple.android.music.model.SocialProfileStatus r5 = com.apple.android.music.model.SocialProfileStatus.PROFILE_BLOCKED
            com.apple.android.music.model.SocialProfileStatus[] r0 = new com.apple.android.music.model.SocialProfileStatus[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.android.music.model.SocialProfileStatus r0 = new com.apple.android.music.model.SocialProfileStatus
            r1 = 0
            java.lang.String r2 = "none"
            java.lang.String r3 = "PROFILE_NONE"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE = r0
            com.apple.android.music.model.SocialProfileStatus r0 = new com.apple.android.music.model.SocialProfileStatus
            r1 = 1
            java.lang.String r2 = "self"
            java.lang.String r3 = "PROFILE_SELF"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF = r0
            com.apple.android.music.model.SocialProfileStatus r0 = new com.apple.android.music.model.SocialProfileStatus
            r1 = 2
            java.lang.String r2 = "notFollowing"
            java.lang.String r3 = "PROFILE_NOT_FOLLOWING"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING = r0
            com.apple.android.music.model.SocialProfileStatus r0 = new com.apple.android.music.model.SocialProfileStatus
            r1 = 3
            java.lang.String r2 = "following"
            java.lang.String r3 = "PROFILE_FOLLOWING"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING = r0
            com.apple.android.music.model.SocialProfileStatus r0 = new com.apple.android.music.model.SocialProfileStatus
            r1 = 4
            java.lang.String r2 = "requested"
            java.lang.String r3 = "PROFILE_FOLLOW_REQUESTED"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED = r0
            com.apple.android.music.model.SocialProfileStatus r0 = new com.apple.android.music.model.SocialProfileStatus
            r1 = 5
            java.lang.String r2 = "blocked"
            java.lang.String r3 = "PROFILE_BLOCKED"
            r0.<init>(r3, r1, r2)
            com.apple.android.music.model.SocialProfileStatus.PROFILE_BLOCKED = r0
            com.apple.android.music.model.SocialProfileStatus[] r0 = $values()
            com.apple.android.music.model.SocialProfileStatus.$VALUES = r0
            return
    }

    private SocialProfileStatus(java.lang.String r1, int r2, java.lang.String r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.status = r3
            return
    }

    public static com.apple.android.music.model.SocialProfileStatus fromString(java.lang.String r5) {
            com.apple.android.music.model.SocialProfileStatus[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L16
            r3 = r0[r2]
            java.lang.String r4 = r3.status
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L13
            return r3
        L13:
            int r2 = r2 + 1
            goto L6
        L16:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No profile status with code "
            java.lang.String r2 = "found"
            java.lang.String r5 = F9.j.c(r1, r5, r2)
            r0.<init>(r5)
            throw r0
    }

    public static com.apple.android.music.model.SocialProfileStatus valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.model.SocialProfileStatus> r0 = com.apple.android.music.model.SocialProfileStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.model.SocialProfileStatus r1 = (com.apple.android.music.model.SocialProfileStatus) r1
            return r1
    }

    public static com.apple.android.music.model.SocialProfileStatus[] values() {
            com.apple.android.music.model.SocialProfileStatus[] r0 = com.apple.android.music.model.SocialProfileStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.model.SocialProfileStatus[] r0 = (com.apple.android.music.model.SocialProfileStatus[]) r0
            return r0
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.status
            return r0
    }
}
