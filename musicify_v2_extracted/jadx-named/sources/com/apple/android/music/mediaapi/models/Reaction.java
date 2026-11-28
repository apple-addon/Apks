package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.internals.AiTrait;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.ReactionsLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.model.CollectionItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p196J4.C2802w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Reaction;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "id", "", "(Ljava/lang/String;)V", "reaction", "Lcom/apple/android/music/model/Reaction;", "(Lcom/apple/android/music/model/Reaction;)V", "getContentType", "", "toCollectionItemView", "Lcom/apple/android/music/model/CollectionItemView;", "extras", "Landroid/os/Bundle;", "shouldMapRelationship", "", "getSubtitle", "getDescription", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Reaction extends MediaEntity {
    public Reaction() {
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 53;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        Attributes attributes = getAttributes();
        String reaction = attributes != null ? attributes.getReaction() : null;
        Attributes attributes2 = getAttributes();
        return C2802w1.m4655d("Reaction: ", reaction, " from ", attributes2 != null ? attributes2.getName() : null);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        ReactionsLibraryAttributes reactionsLibraryAttributes = libraryAttributes instanceof ReactionsLibraryAttributes ? (ReactionsLibraryAttributes) libraryAttributes : null;
        com.apple.android.music.model.Reaction reaction = new com.apple.android.music.model.Reaction();
        Attributes attributes = getAttributes();
        reaction.setReaction(attributes != null ? attributes.getReaction() : null);
        Attributes attributes2 = getAttributes();
        reaction.setPersonName(attributes2 != null ? attributes2.getName() : null);
        reaction.setPersonCloudIdentifier(reactionsLibraryAttributes != null ? reactionsLibraryAttributes.getPersonCloudIdentifier() : null);
        reaction.setReactionDate(reactionsLibraryAttributes != null ? reactionsLibraryAttributes.getReactionDate() : 0L);
        reaction.setPersonPersistentID(reactionsLibraryAttributes != null ? reactionsLibraryAttributes.getPersonPersistentId() : 0L);
        reaction.setPlaylistItemPersistentID(reactionsLibraryAttributes != null ? reactionsLibraryAttributes.getPlaylistItemPersistentId() : 0L);
        reaction.setPlaylistPersistentID(reactionsLibraryAttributes != null ? reactionsLibraryAttributes.getPlaylistPersistentId() : 0L);
        reaction.setPersistentID(reactionsLibraryAttributes != null ? reactionsLibraryAttributes.getPersistentId() : 0L);
        return reaction;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Reaction(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.REACTIONS.getType());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Reaction(com.apple.android.music.model.Reaction reaction) {
        this();
        C19981l.m26525g(reaction, "reaction");
        setId(reaction.getPersonPersistentID() + "_" + reaction.getPlaylistItemPersistentID());
        setType(Type.REACTIONS.getType());
        setAttributes(new Attributes(null, null, null, reaction.getPersonName(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, reaction.getReaction(), (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -9, -1, -1, -1, -131073, 16777215, (C19976g) null));
        setLibraryAttributes(new ReactionsLibraryAttributes(reaction));
    }
}
