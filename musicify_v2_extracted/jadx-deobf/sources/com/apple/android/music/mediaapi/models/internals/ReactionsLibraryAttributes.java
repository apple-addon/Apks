package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.model.Reaction;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0014\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ReactionsLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "reaction", "Lcom/apple/android/music/model/Reaction;", "<init>", "(Lcom/apple/android/music/model/Reaction;)V", "personPersistentId", "", "getPersonPersistentId", "()J", "personCloudIdentifier", "", "getPersonCloudIdentifier", "()Ljava/lang/String;", "personArtworkURL", "getPersonArtworkURL", "playlistItemPersistentId", "getPlaylistItemPersistentId", "playlistPersistentId", "getPlaylistPersistentId", "reactionDate", "getReactionDate", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReactionsLibraryAttributes extends LibraryAttributes {
    private final String personArtworkURL;
    private final String personCloudIdentifier;
    private final long personPersistentId;
    private final long playlistItemPersistentId;
    private final long playlistPersistentId;
    private final long reactionDate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactionsLibraryAttributes(Reaction reaction) {
        super(reaction.getPersistentId());
        C19981l.m26525g(reaction, "reaction");
        this.personPersistentId = reaction.getPersonPersistentID();
        this.personCloudIdentifier = reaction.getPersonCloudIdentifier();
        this.personArtworkURL = reaction.getPersonArtworkURL();
        this.playlistItemPersistentId = reaction.getPlaylistItemPersistentID();
        this.playlistPersistentId = reaction.getPlaylistPersistentID();
        this.reactionDate = reaction.getReactionDate();
    }

    public final String getPersonArtworkURL() {
        return this.personArtworkURL;
    }

    public final String getPersonCloudIdentifier() {
        return this.personCloudIdentifier;
    }

    public final long getPersonPersistentId() {
        return this.personPersistentId;
    }

    public final long getPlaylistItemPersistentId() {
        return this.playlistItemPersistentId;
    }

    public final long getPlaylistPersistentId() {
        return this.playlistPersistentId;
    }

    public final long getReactionDate() {
        return this.reactionDate;
    }
}
