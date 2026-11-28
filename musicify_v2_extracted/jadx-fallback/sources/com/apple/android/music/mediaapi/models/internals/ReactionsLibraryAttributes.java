package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "reaction", "Lcom/apple/android/music/model/Reaction;", "<init>", "(Lcom/apple/android/music/model/Reaction;)V", "personPersistentId", "", "getPersonPersistentId", "()J", "personCloudIdentifier", "", "getPersonCloudIdentifier", "()Ljava/lang/String;", "personArtworkURL", "getPersonArtworkURL", "playlistItemPersistentId", "getPlaylistItemPersistentId", "playlistPersistentId", "getPlaylistPersistentId", "reactionDate", "getReactionDate", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactionsLibraryAttributes extends com.apple.android.music.mediaapi.models.internals.LibraryAttributes {
    private final java.lang.String personArtworkURL;
    private final java.lang.String personCloudIdentifier;
    private final long personPersistentId;
    private final long playlistItemPersistentId;
    private final long playlistPersistentId;
    private final long reactionDate;

    public ReactionsLibraryAttributes(com.apple.android.music.model.Reaction r3) {
            r2 = this;
            java.lang.String r0 = "reaction"
            kotlin.jvm.internal.l.g(r3, r0)
            long r0 = r3.getPersistentId()
            r2.<init>(r0)
            long r0 = r3.getPersonPersistentID()
            r2.personPersistentId = r0
            java.lang.String r0 = r3.getPersonCloudIdentifier()
            r2.personCloudIdentifier = r0
            java.lang.String r0 = r3.getPersonArtworkURL()
            r2.personArtworkURL = r0
            long r0 = r3.getPlaylistItemPersistentID()
            r2.playlistItemPersistentId = r0
            long r0 = r3.getPlaylistPersistentID()
            r2.playlistPersistentId = r0
            long r0 = r3.getReactionDate()
            r2.reactionDate = r0
            return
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

    public final long getPersonPersistentId() {
            r2 = this;
            long r0 = r2.personPersistentId
            return r0
    }

    public final long getPlaylistItemPersistentId() {
            r2 = this;
            long r0 = r2.playlistItemPersistentId
            return r0
    }

    public final long getPlaylistPersistentId() {
            r2 = this;
            long r0 = r2.playlistPersistentId
            return r0
    }

    public final long getReactionDate() {
            r2 = this;
            long r0 = r2.reactionDate
            return r0
    }
}
