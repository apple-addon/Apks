package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001?B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u00107\u001a\u00020\u0014J\u000e\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\u0014J\b\u0010;\u001a\u00020\u0005H\u0016J\u0006\u0010<\u001a\u00020\u0014J\u0006\u0010=\u001a\u00020\u0014J\u0006\u0010>\u001a\u00020\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\u001a\u0010.\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u001a\u00101\u001a\u00020&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\u0012\u00104\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u00105R\u0012\u00106\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0004\n\u0002\u00105¨\u0006@"}, d2 = {"Lcom/apple/android/music/model/Collaborator;", "Lcom/apple/android/music/model/BaseCollectionItemView;", "<init>", "()V", "role", "", "getRole", "()I", "setRole", "(I)V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "handle", "getHandle", "setHandle", "joinedCollab", "", "getJoinedCollab", "()Z", "setJoinedCollab", "(Z)V", "socialProfileId", "getSocialProfileId", "setSocialProfileId", "socialProfileUrl", "getSocialProfileUrl", "setSocialProfileUrl", "artwork", "Lcom/apple/android/music/model/Artwork;", "getArtwork", "()Lcom/apple/android/music/model/Artwork;", "setArtwork", "(Lcom/apple/android/music/model/Artwork;)V", "persistentID", "", "getPersistentID", "()J", "setPersistentID", "(J)V", "playlistPersistentID", "getPlaylistPersistentID", "setPlaylistPersistentID", "playlistStoreCloudID", "getPlaylistStoreCloudID", "setPlaylistStoreCloudID", "personPersistentID", "getPersonPersistentID", "setPersonPersistentID", "isLightProfile", "Ljava/lang/Boolean;", "isOnboarded", "isLightSocialProfile", "setDaapLightProfile", "", "light", "getContentType", "isHost", "isCollaborator", "isPendingCollaborator", "Role", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Collaborator extends com.apple.android.music.model.BaseCollectionItemView {
    private com.apple.android.music.model.Artwork artwork;
    private java.lang.String handle;
    private java.lang.Boolean isLightProfile;
    private java.lang.Boolean isOnboarded;
    private boolean joinedCollab;
    private java.lang.String name;
    private long persistentID;
    private long personPersistentID;
    private long playlistPersistentID;
    private long playlistStoreCloudID;
    private int role;
    private java.lang.String socialProfileId;
    private java.lang.String socialProfileUrl;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/model/Collaborator$Role;", "", "role", "", "<init>", "(Ljava/lang/String;II)V", "getRole", "()I", "Undefined", "Host", "Collaborator", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Role extends java.lang.Enum<com.apple.android.music.model.Collaborator.Role> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.model.Collaborator.Role[] $VALUES = null;
        public static final com.apple.android.music.model.Collaborator.Role Collaborator = null;
        public static final com.apple.android.music.model.Collaborator.Role Host = null;
        public static final com.apple.android.music.model.Collaborator.Role Undefined = null;
        private final int role;

        private static final /* synthetic */ com.apple.android.music.model.Collaborator.Role[] $values() {
                com.apple.android.music.model.Collaborator$Role r0 = com.apple.android.music.model.Collaborator.Role.Undefined
                com.apple.android.music.model.Collaborator$Role r1 = com.apple.android.music.model.Collaborator.Role.Host
                com.apple.android.music.model.Collaborator$Role r2 = com.apple.android.music.model.Collaborator.Role.Collaborator
                com.apple.android.music.model.Collaborator$Role[] r0 = new com.apple.android.music.model.Collaborator.Role[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.model.Collaborator$Role r0 = new com.apple.android.music.model.Collaborator$Role
                java.lang.String r1 = "Undefined"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.model.Collaborator.Role.Undefined = r0
                com.apple.android.music.model.Collaborator$Role r0 = new com.apple.android.music.model.Collaborator$Role
                java.lang.String r1 = "Host"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.model.Collaborator.Role.Host = r0
                com.apple.android.music.model.Collaborator$Role r0 = new com.apple.android.music.model.Collaborator$Role
                java.lang.String r1 = "Collaborator"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.model.Collaborator.Role.Collaborator = r0
                com.apple.android.music.model.Collaborator$Role[] r0 = $values()
                com.apple.android.music.model.Collaborator.Role.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.model.Collaborator.Role.$ENTRIES = r0
                return
        }

        private Role(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.role = r3
                return
        }

        public static p169hi.a<com.apple.android.music.model.Collaborator.Role> getEntries() {
                hi.a r0 = com.apple.android.music.model.Collaborator.Role.$ENTRIES
                return r0
        }

        public static com.apple.android.music.model.Collaborator.Role valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.Collaborator$Role> r0 = com.apple.android.music.model.Collaborator.Role.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.Collaborator$Role r1 = (com.apple.android.music.model.Collaborator.Role) r1
                return r1
        }

        public static com.apple.android.music.model.Collaborator.Role[] values() {
                com.apple.android.music.model.Collaborator$Role[] r0 = com.apple.android.music.model.Collaborator.Role.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.Collaborator$Role[] r0 = (com.apple.android.music.model.Collaborator.Role[]) r0
                return r0
        }

        public final int getRole() {
                r0 = this;
                int r0 = r0.role
                return r0
        }
    }

    public Collaborator() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.model.Collaborator$Role r0 = com.apple.android.music.model.Collaborator.Role.Undefined
            int r0 = r0.getRole()
            r1.role = r0
            return
    }

    public final com.apple.android.music.model.Artwork getArtwork() {
            r0 = this;
            com.apple.android.music.model.Artwork r0 = r0.artwork
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 52
            return r0
    }

    public final java.lang.String getHandle() {
            r0 = this;
            java.lang.String r0 = r0.handle
            return r0
    }

    public final boolean getJoinedCollab() {
            r0 = this;
            boolean r0 = r0.joinedCollab
            return r0
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final long getPersistentID() {
            r2 = this;
            long r0 = r2.persistentID
            return r0
    }

    public final long getPersonPersistentID() {
            r2 = this;
            long r0 = r2.personPersistentID
            return r0
    }

    public final long getPlaylistPersistentID() {
            r2 = this;
            long r0 = r2.playlistPersistentID
            return r0
    }

    public final long getPlaylistStoreCloudID() {
            r2 = this;
            long r0 = r2.playlistStoreCloudID
            return r0
    }

    public final int getRole() {
            r0 = this;
            int r0 = r0.role
            return r0
    }

    public final java.lang.String getSocialProfileId() {
            r0 = this;
            java.lang.String r0 = r0.socialProfileId
            return r0
    }

    public final java.lang.String getSocialProfileUrl() {
            r0 = this;
            java.lang.String r0 = r0.socialProfileUrl
            return r0
    }

    public final boolean isCollaborator() {
            r1 = this;
            int r1 = r1.role
            com.apple.android.music.model.Collaborator$Role r0 = com.apple.android.music.model.Collaborator.Role.Collaborator
            int r0 = r0.getRole()
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public final boolean isHost() {
            r1 = this;
            int r1 = r1.role
            com.apple.android.music.model.Collaborator$Role r0 = com.apple.android.music.model.Collaborator.Role.Host
            int r0 = r0.getRole()
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public final boolean isLightSocialProfile() {
            r2 = this;
            java.lang.Boolean r0 = r2.isLightProfile
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L17
            java.lang.Boolean r2 = r2.isOnboarded
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.l.c(r2, r0)
            if (r2 == 0) goto L15
            goto L17
        L15:
            r2 = 0
            return r2
        L17:
            r2 = 1
            return r2
    }

    public final boolean isPendingCollaborator() {
            r1 = this;
            int r1 = r1.role
            com.apple.android.music.model.Collaborator$Role r0 = com.apple.android.music.model.Collaborator.Role.Undefined
            int r0 = r0.getRole()
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    public final void setArtwork(com.apple.android.music.model.Artwork r1) {
            r0 = this;
            r0.artwork = r1
            return
    }

    public final void setDaapLightProfile(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.isLightProfile = r1
            return
    }

    public final void setHandle(java.lang.String r1) {
            r0 = this;
            r0.handle = r1
            return
    }

    public final void setJoinedCollab(boolean r1) {
            r0 = this;
            r0.joinedCollab = r1
            return
    }

    public final void setName(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    public final void setPersistentID(long r1) {
            r0 = this;
            r0.persistentID = r1
            return
    }

    public final void setPersonPersistentID(long r1) {
            r0 = this;
            r0.personPersistentID = r1
            return
    }

    public final void setPlaylistPersistentID(long r1) {
            r0 = this;
            r0.playlistPersistentID = r1
            return
    }

    public final void setPlaylistStoreCloudID(long r1) {
            r0 = this;
            r0.playlistStoreCloudID = r1
            return
    }

    public final void setRole(int r1) {
            r0 = this;
            r0.role = r1
            return
    }

    public final void setSocialProfileId(java.lang.String r1) {
            r0 = this;
            r0.socialProfileId = r1
            return
    }

    public final void setSocialProfileUrl(java.lang.String r1) {
            r0 = this;
            r0.socialProfileUrl = r1
            return
    }
}
