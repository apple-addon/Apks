package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/JoinCollaborationResponse;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "type", "getType", "setType", "tempStatus", "getTempStatus", "setTempStatus", "openInvitation", "", "getOpenInvitation", "()Z", "setOpenInvitation", "(Z)V", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JoinCollaborationResponse {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45369id;
    private boolean openInvitation;
    private java.lang.String tempStatus;
    private java.lang.String type;

    public JoinCollaborationResponse() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.openInvitation = r0
            return
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45369id
            return r0
    }

    public final boolean getOpenInvitation() {
            r0 = this;
            boolean r0 = r0.openInvitation
            return r0
    }

    public final java.lang.String getTempStatus() {
            r0 = this;
            java.lang.String r0 = r0.tempStatus
            return r0
    }

    public final java.lang.String getType() {
            r0 = this;
            java.lang.String r0 = r0.type
            return r0
    }

    public final void setId(java.lang.String r1) {
            r0 = this;
            r0.f45369id = r1
            return
    }

    public final void setOpenInvitation(boolean r1) {
            r0 = this;
            r0.openInvitation = r1
            return
    }

    public final void setTempStatus(java.lang.String r1) {
            r0 = this;
            r0.tempStatus = r1
            return
    }

    public final void setType(java.lang.String r1) {
            r0 = this;
            r0.type = r1
            return
    }
}
