package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/apple/android/music/mediaapi/repository/CollaboratorsResponse;", "", "<init>", "()V", "collaborators", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCollaborators", "()Ljava/util/List;", "setCollaborators", "(Ljava/util/List;)V", "pendingInvitees", "getPendingInvitees", "setPendingInvitees", "collabUrl", "", "getCollabUrl", "()Ljava/lang/String;", "setCollabUrl", "(Ljava/lang/String;)V", "playlistPid", "", "getPlaylistPid", "()Ljava/lang/Long;", "setPlaylistPid", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "isWaitingToJoin", "", "()Z", "setWaitingToJoin", "(Z)V", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CollaboratorsResponse {
    private java.lang.String collabUrl;
    private java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> collaborators;
    private boolean isWaitingToJoin;
    private java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> pendingInvitees;
    private java.lang.Long playlistPid;

    public CollaboratorsResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getCollabUrl() {
            r0 = this;
            java.lang.String r0 = r0.collabUrl
            return r0
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getCollaborators() {
            r0 = this;
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.collaborators
            return r0
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getPendingInvitees() {
            r0 = this;
            java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.pendingInvitees
            return r0
    }

    public final java.lang.Long getPlaylistPid() {
            r0 = this;
            java.lang.Long r0 = r0.playlistPid
            return r0
    }

    public final boolean isWaitingToJoin() {
            r0 = this;
            boolean r0 = r0.isWaitingToJoin
            return r0
    }

    public final void setCollabUrl(java.lang.String r1) {
            r0 = this;
            r0.collabUrl = r1
            return
    }

    public final void setCollaborators(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
            r0 = this;
            r0.collaborators = r1
            return
    }

    public final void setPendingInvitees(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1) {
            r0 = this;
            r0.pendingInvitees = r1
            return
    }

    public final void setPlaylistPid(java.lang.Long r1) {
            r0 = this;
            r0.playlistPid = r1
            return
    }

    public final void setWaitingToJoin(boolean r1) {
            r0 = this;
            r0.isWaitingToJoin = r1
            return
    }
}
