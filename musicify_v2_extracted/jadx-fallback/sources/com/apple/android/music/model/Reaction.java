package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010%\u001a\u00020&H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001b¨\u0006'"}, d2 = {"Lcom/apple/android/music/model/Reaction;", "Lcom/apple/android/music/model/BaseCollectionItemView;", "<init>", "()V", "persistentID", "", "getPersistentID", "()J", "setPersistentID", "(J)V", "playlistItemPersistentID", "getPlaylistItemPersistentID", "setPlaylistItemPersistentID", "personPersistentID", "getPersonPersistentID", "setPersonPersistentID", "reactionDate", "getReactionDate", "setReactionDate", "playlistPersistentID", "getPlaylistPersistentID", "setPlaylistPersistentID", "reaction", "", "getReaction", "()Ljava/lang/String;", "setReaction", "(Ljava/lang/String;)V", "personName", "getPersonName", "setPersonName", "personCloudIdentifier", "getPersonCloudIdentifier", "setPersonCloudIdentifier", "personArtworkURL", "getPersonArtworkURL", "setPersonArtworkURL", "getContentType", "", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Reaction extends com.apple.android.music.model.BaseCollectionItemView {
    private long persistentID;
    private java.lang.String personArtworkURL;
    private java.lang.String personCloudIdentifier;
    private java.lang.String personName;
    private long personPersistentID;
    private long playlistItemPersistentID;
    private long playlistPersistentID;
    private java.lang.String reaction;
    private long reactionDate;

    public Reaction() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 53
            return r0
    }

    public final long getPersistentID() {
            r2 = this;
            long r0 = r2.persistentID
            return r0
    }

    public final java.lang.String getPersonArtworkURL() {
            r0 = this;
            java.lang.String r0 = r0.personArtworkURL
            return r0
    }

    public final java.lang.String getPersonCloudIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.personCloudIdentifier
            return r0
    }

    public final java.lang.String getPersonName() {
            r0 = this;
            java.lang.String r0 = r0.personName
            return r0
    }

    public final long getPersonPersistentID() {
            r2 = this;
            long r0 = r2.personPersistentID
            return r0
    }

    public final long getPlaylistItemPersistentID() {
            r2 = this;
            long r0 = r2.playlistItemPersistentID
            return r0
    }

    public final long getPlaylistPersistentID() {
            r2 = this;
            long r0 = r2.playlistPersistentID
            return r0
    }

    public final java.lang.String getReaction() {
            r0 = this;
            java.lang.String r0 = r0.reaction
            return r0
    }

    public final long getReactionDate() {
            r2 = this;
            long r0 = r2.reactionDate
            return r0
    }

    public final void setPersistentID(long r1) {
            r0 = this;
            r0.persistentID = r1
            return
    }

    public final void setPersonArtworkURL(java.lang.String r1) {
            r0 = this;
            r0.personArtworkURL = r1
            return
    }

    public final void setPersonCloudIdentifier(java.lang.String r1) {
            r0 = this;
            r0.personCloudIdentifier = r1
            return
    }

    public final void setPersonName(java.lang.String r1) {
            r0 = this;
            r0.personName = r1
            return
    }

    public final void setPersonPersistentID(long r1) {
            r0 = this;
            r0.personPersistentID = r1
            return
    }

    public final void setPlaylistItemPersistentID(long r1) {
            r0 = this;
            r0.playlistItemPersistentID = r1
            return
    }

    public final void setPlaylistPersistentID(long r1) {
            r0 = this;
            r0.playlistPersistentID = r1
            return
    }

    public final void setReaction(java.lang.String r1) {
            r0 = this;
            r0.reaction = r1
            return
    }

    public final void setReactionDate(long r1) {
            r0 = this;
            r0.reactionDate = r1
            return
    }
}
