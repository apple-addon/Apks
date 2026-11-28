package com.apple.android.music.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010%\u001a\u00020&H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001b¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/model/Reaction;", "Lcom/apple/android/music/model/BaseCollectionItemView;", "<init>", "()V", "persistentID", "", "getPersistentID", "()J", "setPersistentID", "(J)V", "playlistItemPersistentID", "getPlaylistItemPersistentID", "setPlaylistItemPersistentID", "personPersistentID", "getPersonPersistentID", "setPersonPersistentID", "reactionDate", "getReactionDate", "setReactionDate", "playlistPersistentID", "getPlaylistPersistentID", "setPlaylistPersistentID", "reaction", "", "getReaction", "()Ljava/lang/String;", "setReaction", "(Ljava/lang/String;)V", "personName", "getPersonName", "setPersonName", "personCloudIdentifier", "getPersonCloudIdentifier", "setPersonCloudIdentifier", "personArtworkURL", "getPersonArtworkURL", "setPersonArtworkURL", "getContentType", "", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Reaction extends BaseCollectionItemView {
    private long persistentID;
    private String personArtworkURL;
    private String personCloudIdentifier;
    private String personName;
    private long personPersistentID;
    private long playlistItemPersistentID;
    private long playlistPersistentID;
    private String reaction;
    private long reactionDate;

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 53;
    }

    public final long getPersistentID() {
        return this.persistentID;
    }

    public final String getPersonArtworkURL() {
        return this.personArtworkURL;
    }

    public final String getPersonCloudIdentifier() {
        return this.personCloudIdentifier;
    }

    public final String getPersonName() {
        return this.personName;
    }

    public final long getPersonPersistentID() {
        return this.personPersistentID;
    }

    public final long getPlaylistItemPersistentID() {
        return this.playlistItemPersistentID;
    }

    public final long getPlaylistPersistentID() {
        return this.playlistPersistentID;
    }

    public final String getReaction() {
        return this.reaction;
    }

    public final long getReactionDate() {
        return this.reactionDate;
    }

    public final void setPersistentID(long j10) {
        this.persistentID = j10;
    }

    public final void setPersonArtworkURL(String str) {
        this.personArtworkURL = str;
    }

    public final void setPersonCloudIdentifier(String str) {
        this.personCloudIdentifier = str;
    }

    public final void setPersonName(String str) {
        this.personName = str;
    }

    public final void setPersonPersistentID(long j10) {
        this.personPersistentID = j10;
    }

    public final void setPlaylistItemPersistentID(long j10) {
        this.playlistItemPersistentID = j10;
    }

    public final void setPlaylistPersistentID(long j10) {
        this.playlistPersistentID = j10;
    }

    public final void setReaction(String str) {
        this.reaction = str;
    }

    public final void setReactionDate(long j10) {
        this.reactionDate = j10;
    }
}
