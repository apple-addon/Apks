package p053C9;

import android.os.Bundle;
import bi.C10055G;
import bi.C10075n;
import bi.C10077p;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentRating;
import com.apple.android.music.model.Song;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: C9.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0583F {
    /* JADX INFO: renamed from: a */
    public static Map m1141a(BasePlaybackItem item) {
        MediaEntity[] mediaEntityArr;
        C19981l.m26525g(item, "item");
        Collection<CollectionItemView> socialProfiles = item.getSocialProfiles();
        if (socialProfiles != null) {
            Collection<CollectionItemView> collection = socialProfiles;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(collection, 10));
            for (CollectionItemView collectionItemView : collection) {
                C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.SocialProfile");
                arrayList.add(new SocialProfile((com.apple.android.music.model.SocialProfile) collectionItemView, "collaborator"));
            }
            mediaEntityArr = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
        } else {
            mediaEntityArr = null;
        }
        if (mediaEntityArr != null) {
            return C10055G.m14318o(new Pair("collaborators", new Association(mediaEntityArr, (Map) null, 2, (C19976g) null)));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Song m1142b(com.apple.android.music.mediaapi.models.Song song, Bundle bundle) {
        String id2;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Attributes attributes;
        String string;
        Attributes attributes2;
        Boolean isCompilation;
        Relationship relationship2;
        MediaEntity[] entities2;
        MediaEntity mediaEntity2;
        Attributes attributes3;
        Map<String, EditorialVideo> editorialVideo;
        Boolean hasCredits;
        Integer movementNumber;
        Integer movementCount;
        Boolean isMasteredForItunes;
        Integer audioTraits;
        Float downloadProgress;
        Integer endPointType;
        Map<ArtworkVariantType, String> allArtworkTokens;
        Long albumPersistentId;
        Long durationInMillis;
        Relationship relationship3;
        MediaEntity[] entities3;
        MediaEntity mediaEntity3;
        Long persistentId;
        Relationship relationship4;
        MediaEntity[] entities4;
        MediaEntity mediaEntity4;
        Integer trackNumber;
        Integer trackNumber2;
        Integer discNumber;
        Song song2 = new Song(song.getContentType());
        song2.setId(song.getId());
        song2.setTitle(song.getTitle());
        song2.setUrl(song.getUrl());
        song2.setImageUrl(song.getImageUrl());
        song2.setArtworkBGColor(song.getArtworkBGColor());
        song2.setArtworkJoeColors(song.getArtworkJoeColors());
        song2.setExplicit(song.isExplicit());
        ContentRating contentRating = new ContentRating();
        contentRating.setExplicit(song.isExplicit());
        song2.setContentRating(contentRating);
        LibraryAttributes libraryAttributes = song.getLibraryAttributes();
        song2.setLikeState(libraryAttributes != null ? libraryAttributes.getLikeState() : 0);
        LibraryAttributes libraryAttributes2 = song.getLibraryAttributes();
        song2.setPinAction(libraryAttributes2 != null ? libraryAttributes2.getPinAction() : 0);
        song2.setAvailable(song.isAvailable());
        song2.setRecommendationId(bundle != null ? bundle.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
        if (bundle == null || (id2 = bundle.getString(MediaEntity.KEY_COLLECTION_ID)) == null) {
            Map<String, Relationship> relationships = song.getRelationships();
            id2 = (relationships == null || (relationship = relationships.get(Relationship.ALBUMS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null) ? null : mediaEntity.getId();
            if (id2 == null) {
                LibraryAttributes libraryAttributes3 = song.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes3 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes3 : null;
                id2 = itemLibraryAttributes != null ? itemLibraryAttributes.getAlbumStoreId() : null;
                if (id2 == null) {
                    MediaEntity parentEntity = song.getParentEntity();
                    id2 = parentEntity != null ? parentEntity.getId() : null;
                }
            }
        }
        song2.setCollectionId(id2);
        song2.setContainerId(bundle != null ? bundle.getString(MediaEntity.KEY_CONTAINER_ID) : null);
        Boolean continuousPlayback = song.getContinuousPlayback();
        song2.isContinuousPlayback = continuousPlayback != null ? continuousPlayback.booleanValue() : false;
        song2.getTitle();
        song2.getId();
        song2.getCollectionId();
        song2.getContainerId();
        song2.getComposerName();
        Attributes attributes4 = song.getAttributes();
        song2.isVocalAttenuationAllowed = ((attributes4 != null ? attributes4.getIsVocalAttenuationAllowed() : null) == null || (attributes = song.getAttributes()) == null) ? false : C19981l.m26521c(attributes.getIsVocalAttenuationAllowed(), Boolean.TRUE);
        Attributes attributes5 = song.getAttributes();
        song2.discNumber = (attributes5 == null || (discNumber = attributes5.getDiscNumber()) == null) ? 0 : discNumber.intValue();
        Attributes attributes6 = song.getAttributes();
        song2.trackNumber = (attributes6 == null || (trackNumber2 = attributes6.getTrackNumber()) == null) ? 0 : trackNumber2.intValue();
        Attributes attributes7 = song.getAttributes();
        song2.setPosition((attributes7 == null || (trackNumber = attributes7.getTrackNumber()) == null) ? 0 : trackNumber.intValue());
        Attributes attributes8 = song.getAttributes();
        song2.setCollectionName(attributes8 != null ? attributes8.getAlbumName() : null);
        Attributes attributes9 = song.getAttributes();
        song2.setArtistName(attributes9 != null ? attributes9.getArtistName() : null);
        Map<String, Relationship> relationships2 = song.getRelationships();
        if (relationships2 == null || (relationship4 = relationships2.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) == null || (entities4 = relationship4.getEntities()) == null || (mediaEntity4 = (MediaEntity) C10075n.m14359S(entities4)) == null || (string = mediaEntity4.getId()) == null) {
            string = bundle != null ? bundle.getString(MediaEntity.KEY_ARTIST_ID) : null;
            if (string == null) {
                LibraryAttributes libraryAttributes4 = song.getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes2 = libraryAttributes4 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes4 : null;
                string = itemLibraryAttributes2 != null ? itemLibraryAttributes2.getArtistId() : null;
            }
        }
        song2.setArtistId(string);
        Map<String, Relationship> relationships3 = song.getRelationships();
        if (relationships3 != null && (relationship3 = relationships3.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) != null && (entities3 = relationship3.getEntities()) != null && (mediaEntity3 = (MediaEntity) C10075n.m14359S(entities3)) != null && (persistentId = mediaEntity3.getPersistentId()) != null) {
            song2.setArtistPersistentId(persistentId.longValue());
        }
        Attributes attributes10 = song.getAttributes();
        song2.setPlaybackDuration(((attributes10 == null || (durationInMillis = attributes10.getDurationInMillis()) == null) ? 0L : durationInMillis.longValue()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
        Attributes attributes11 = song.getAttributes();
        song2.setHasLyrics(attributes11 != null ? C19981l.m26521c(attributes11.getHasLyrics(), Boolean.TRUE) : false);
        Attributes attributes12 = song.getAttributes();
        song2.setHasTimeSyncedLyrics(attributes12 != null ? C19981l.m26521c(attributes12.getHasTimeSyncedLyrics(), Boolean.TRUE) : false);
        LibraryAttributes libraryAttributes5 = song.getLibraryAttributes();
        song2.setPersistentId(libraryAttributes5 != null ? libraryAttributes5.getPersistentId() : 0L);
        LibraryAttributes libraryAttributes6 = song.getLibraryAttributes();
        song2.setDownloaded(libraryAttributes6 != null ? libraryAttributes6.getIsDownloaded() : false);
        LibraryAttributes libraryAttributes7 = song.getLibraryAttributes();
        song2.setInLibrary(libraryAttributes7 != null ? libraryAttributes7.getInMyLibrary() : false);
        Meta meta = song.getMeta();
        song2.setFormerIds(meta != null ? meta.getFormerIds() : null);
        LibraryAttributes libraryAttributes8 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes3 = libraryAttributes8 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes8 : null;
        song2.setCollectionPersistentId((itemLibraryAttributes3 == null || (albumPersistentId = itemLibraryAttributes3.getAlbumPersistentId()) == null) ? 0L : albumPersistentId.longValue());
        LibraryAttributes libraryAttributes9 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes4 = libraryAttributes9 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes9 : null;
        int iIntValue = -1;
        song2.setPositionInPlaylist(itemLibraryAttributes4 != null ? itemLibraryAttributes4.getPositionInPlaylist() : -1);
        LibraryAttributes libraryAttributes10 = song.getLibraryAttributes();
        song2.setArtworkToken(libraryAttributes10 != null ? libraryAttributes10.getFetchableArtworkToken() : null);
        LibraryAttributes libraryAttributes11 = song.getLibraryAttributes();
        if (libraryAttributes11 != null && (allArtworkTokens = libraryAttributes11.getAllArtworkTokens()) != null) {
            for (Map.Entry<ArtworkVariantType, String> entry : allArtworkTokens.entrySet()) {
                song2.setArtworkToken(entry.getKey(), entry.getValue());
            }
        }
        LibraryAttributes libraryAttributes12 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes5 = libraryAttributes12 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes12 : null;
        song2.setPlaybackEndpointType((itemLibraryAttributes5 == null || (endPointType = itemLibraryAttributes5.getEndPointType()) == null) ? 3 : endPointType.intValue());
        song2.setPlaylistItemPersistentId(song.playlistItemPersistentId());
        LibraryAttributes libraryAttributes13 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes6 = libraryAttributes13 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes13 : null;
        song2.setDownloadLocation(itemLibraryAttributes6 != null ? itemLibraryAttributes6.getDownloadLocation() : null);
        LibraryAttributes libraryAttributes14 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes7 = libraryAttributes14 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes14 : null;
        song2.setDownloadParams(itemLibraryAttributes7 != null ? itemLibraryAttributes7.getDownloadParams() : null);
        Attributes attributes13 = song.getAttributes();
        song2.setProgress((attributes13 == null || (downloadProgress = attributes13.getDownloadProgress()) == null) ? 0.0f : downloadProgress.floatValue());
        Attributes attributes14 = song.getAttributes();
        song2.setAudioTraits((attributes14 == null || (audioTraits = attributes14.getAudioTraits()) == null) ? 0 : audioTraits.intValue());
        if (!song2.getIsMasteredForItunes()) {
            Attributes attributes15 = song.getAttributes();
            song2.setIsMasteredForItunes((attributes15 == null || (isMasteredForItunes = attributes15.getIsMasteredForItunes()) == null) ? false : isMasteredForItunes.booleanValue());
        }
        LibraryAttributes libraryAttributes15 = song.getLibraryAttributes();
        song2.setCloudLibraryUniversalId(libraryAttributes15 != null ? libraryAttributes15.getUniversalCloudId() : null);
        Attributes attributes16 = song.getAttributes();
        song2.setDescription(attributes16 != null ? attributes16.getComposerName() : null);
        Attributes attributes17 = song.getAttributes();
        song2.movementName = attributes17 != null ? attributes17.getMovementName() : null;
        Attributes attributes18 = song.getAttributes();
        song2.setMovementCount((attributes18 == null || (movementCount = attributes18.getMovementCount()) == null) ? -1 : movementCount.intValue());
        Attributes attributes19 = song.getAttributes();
        if (attributes19 != null && (movementNumber = attributes19.getMovementNumber()) != null) {
            iIntValue = movementNumber.intValue();
        }
        song2.setMovementNumber(iIntValue);
        Attributes attributes20 = song.getAttributes();
        song2.workName = attributes20 != null ? attributes20.getWorkName() : null;
        Attributes attributes21 = song.getAttributes();
        song2.attribution = attributes21 != null ? attributes21.getAttribution() : null;
        Attributes attributes22 = song.getAttributes();
        song2.hasCredits = (attributes22 == null || (hasCredits = attributes22.getHasCredits()) == null) ? false : hasCredits.booleanValue();
        Attributes attributes23 = song.getAttributes();
        song2.setSparkle(attributes23 != null ? attributes23.getHasSparkle() : false);
        LibraryAttributes libraryAttributes16 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes8 = libraryAttributes16 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes16 : null;
        song2.setIsFromCollaborativeContainer(itemLibraryAttributes8 != null ? itemLibraryAttributes8.getIsFromCollaborativeContainer() : false);
        LibraryAttributes libraryAttributes17 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes9 = libraryAttributes17 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes17 : null;
        song2.setContainerCollaboratorStatus(itemLibraryAttributes9 != null ? itemLibraryAttributes9.getContainerCollaboratorStatus() : 0);
        int playbackEndpointType = song2.getPlaybackEndpointType();
        if (playbackEndpointType == 0 || playbackEndpointType == 1 || playbackEndpointType == 2) {
            song2.getPlaybackEndpointType();
        } else if (playbackEndpointType == 3) {
            song2.setSubscriptionStoreId(song.getId());
        }
        Map<String, Relationship> relationships4 = song.getRelationships();
        if (relationships4 != null && (relationship2 = relationships4.get(Relationship.ALBUMS_RELATIONSHIP_KEY)) != null && (entities2 = relationship2.getEntities()) != null && (mediaEntity2 = (MediaEntity) C10075n.m14359S(entities2)) != null && (attributes3 = mediaEntity2.getAttributes()) != null && (editorialVideo = attributes3.getEditorialVideo()) != null) {
            song2.setEditorialVideos(editorialVideo);
        }
        LibraryAttributes libraryAttributes18 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes10 = libraryAttributes18 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes18 : null;
        song2.setAssetAdamId(itemLibraryAttributes10 != null ? itemLibraryAttributes10.getAssetAdamId() : 0L);
        LibraryAttributes libraryAttributes19 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes11 = libraryAttributes19 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes19 : null;
        song2.setPositionUUID(itemLibraryAttributes11 != null ? itemLibraryAttributes11.getPositionUUID() : null);
        LibraryAttributes libraryAttributes20 = song.getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes12 = libraryAttributes20 instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes20 : null;
        song2.setItemUUID(itemLibraryAttributes12 != null ? itemLibraryAttributes12.getItemUUID() : null);
        Attributes attributes24 = song.getAttributes();
        song2.setSparkle(attributes24 != null ? attributes24.getHasSparkle() : false);
        MediaEntity parentEntity2 = song.getParentEntity();
        if (parentEntity2 != null && (attributes2 = parentEntity2.getAttributes()) != null && (isCompilation = attributes2.getIsCompilation()) != null) {
            song2.setIsParentCompilation(isCompilation.booleanValue());
        }
        song2.getTitle();
        song2.getId();
        song2.getCollectionId();
        song2.getContainerId();
        song2.getComposerName();
        song2.getMovementNumber();
        song2.getCloudLibraryUniversalId();
        return song2;
    }
}
