package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding;
import com.apple.android.music.mediaapi.models.internals.AiTrait;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ClipAsset;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.MovieLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentRating;
import com.apple.android.music.model.Trailer;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import fk.C18558k0;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 >2\u00020\u0001:\u0002?>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0002\u0010\tBµ\u0001\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u0002\u0010 J\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J'\u0010-\u001a\u00020*2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0001¢\u0006\u0004\b+\u0010,J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b0\u0010/J\u000f\u00101\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0019H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J#\u0010<\u001a\u0004\u0018\u00010;2\b\u00109\u001a\u0004\u0018\u0001082\u0006\u0010:\u001a\u00020\u0019H\u0016¢\u0006\u0004\b<\u0010=¨\u0006@"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Movie;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "Lcom/apple/android/music/model/Movie;", "movie", "(Lcom/apple/android/music/model/Movie;)V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "createAttributes", "(Lcom/apple/android/music/model/Movie;)Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "createLibraryAttributes", "(Lcom/apple/android/music/model/Movie;)Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Movie;Lek/b;Ldk/e;)V", "write$Self", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "isVideo", "()Z", "", "getImageAspectRatio", "()F", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Movie extends MediaEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Movie$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Movie;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<Movie> serializer() {
            return Movie$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ Movie(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    private final Attributes createAttributes(com.apple.android.music.model.Movie movie) {
        Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
        attributes.setArtistName(movie.getArtistName());
        attributes.setUrl(movie.getUrl());
        attributes.setName(movie.getTitle());
        attributes.setDiscNumber(Integer.valueOf(movie.discNumber));
        attributes.setDurationInMillis(Long.valueOf(movie.getPlaybackDuration()));
        attributes.setDescription(new Description(movie.getDescription(), movie.getShortDescription()));
        attributes.setHasLyrics(Boolean.valueOf(movie.hasLyrics()));
        if (movie.getCollectionName() != null) {
            attributes.setAlbumName(movie.getCollectionName());
        }
        attributes.setTrackNumber(Integer.valueOf(movie.trackNumber));
        return attributes;
    }

    private final LibraryAttributes createLibraryAttributes(com.apple.android.music.model.Movie movie) {
        return new MovieLibraryAttributes(movie);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 30;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        Description description;
        Attributes attributes = getAttributes();
        if (attributes == null || (description = attributes.getDescription()) == null) {
            return null;
        }
        return description.getShort();
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public float getImageAspectRatio() {
        return 0.6666667f;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        EditorialNotes editorialNotes;
        Attributes attributes = getAttributes();
        if (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) {
            return null;
        }
        return editorialNotes.getShort();
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isVideo() {
        return false;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        MovieClip[] movieClips;
        Integer height;
        Integer width;
        Integer height2;
        Integer width2;
        Map<String, Offer> offers;
        Offer offer;
        Long durationInMilliseconds;
        com.apple.android.music.model.Movie movie = new com.apple.android.music.model.Movie();
        movie.setId(getId());
        movie.setTitle(getTitle());
        movie.setUrl(getUrl());
        movie.setImageUrl(getImageUrl());
        movie.setRecommendationId(extras != null ? extras.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
        movie.setExplicit(isExplicit());
        ContentRating contentRating = new ContentRating();
        contentRating.setExplicit(isExplicit());
        movie.setContentRating(contentRating);
        LibraryAttributes libraryAttributes = getLibraryAttributes();
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        movie.setDownloadParams(itemLibraryAttributes != null ? itemLibraryAttributes.getDownloadParams() : null);
        Attributes attributes = getAttributes();
        movie.setPlaybackDuration(((attributes == null || (offers = attributes.getOffers()) == null || (offer = offers.get(OfferKt.SUBSCRIPTION_OFFER)) == null || (durationInMilliseconds = offer.getDurationInMilliseconds()) == null) ? 0L : durationInMilliseconds.longValue()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
        LibraryAttributes libraryAttributes2 = getLibraryAttributes();
        movie.setDownloaded(libraryAttributes2 != null ? libraryAttributes2.getIsDownloaded() : false);
        LibraryAttributes libraryAttributes3 = getLibraryAttributes();
        movie.setInLibrary(libraryAttributes3 != null ? libraryAttributes3.getInMyLibrary() : false);
        LibraryAttributes libraryAttributes4 = getLibraryAttributes();
        movie.setPersistentId(libraryAttributes4 != null ? libraryAttributes4.getPersistentId() : 0L);
        Attributes attributes2 = getAttributes();
        if (attributes2 != null && (movieClips = attributes2.getMovieClips()) != null) {
            for (MovieClip movieClip : movieClips) {
                ArrayList arrayList = new ArrayList();
                ClipAsset[] clipAssets = movieClip.getClipAssets();
                if (clipAssets != null) {
                    for (ClipAsset clipAsset : clipAssets) {
                        Trailer trailer = new Trailer();
                        trailer.setAssetUrl(clipAsset.getUrl());
                        trailer.flavor = clipAsset.getFlavor();
                        Integer durationInMilliseconds2 = clipAsset.getDurationInMilliseconds();
                        trailer.setPlaybackDuration(durationInMilliseconds2 != null ? durationInMilliseconds2.intValue() : 0L);
                        trailer.setTitle(movieClip.getTitle());
                        com.apple.android.music.model.Artwork artwork = new com.apple.android.music.model.Artwork();
                        Artwork previewArtwork = movieClip.getPreviewArtwork();
                        artwork.width = (previewArtwork == null || (width2 = previewArtwork.getWidth()) == null) ? 0 : width2.intValue();
                        Artwork previewArtwork2 = movieClip.getPreviewArtwork();
                        artwork.height = (previewArtwork2 == null || (height2 = previewArtwork2.getHeight()) == null) ? 0 : height2.intValue();
                        Artwork previewArtwork3 = movieClip.getPreviewArtwork();
                        artwork.url = previewArtwork3 != null ? previewArtwork3.getUrl() : null;
                        Artwork previewArtwork4 = movieClip.getPreviewArtwork();
                        artwork.bgColor = previewArtwork4 != null ? previewArtwork4.getBgColor() : null;
                        trailer.artwork = artwork;
                        arrayList.add(trailer);
                    }
                } else {
                    Trailer trailer2 = new Trailer();
                    trailer2.setTitle(movieClip.getTitle());
                    Integer durationInMilliseconds3 = movieClip.getDurationInMilliseconds();
                    trailer2.setPlaybackDuration(durationInMilliseconds3 != null ? durationInMilliseconds3.intValue() : 0L);
                    trailer2.setAssetUrl(movieClip.getHlsUrl());
                    com.apple.android.music.model.Artwork artwork2 = new com.apple.android.music.model.Artwork();
                    Artwork previewArtwork5 = movieClip.getPreviewArtwork();
                    artwork2.width = (previewArtwork5 == null || (width = previewArtwork5.getWidth()) == null) ? 0 : width.intValue();
                    Artwork previewArtwork6 = movieClip.getPreviewArtwork();
                    artwork2.height = (previewArtwork6 == null || (height = previewArtwork6.getHeight()) == null) ? 0 : height.intValue();
                    Artwork previewArtwork7 = movieClip.getPreviewArtwork();
                    artwork2.url = previewArtwork7 != null ? previewArtwork7.getUrl() : null;
                    Artwork previewArtwork8 = movieClip.getPreviewArtwork();
                    artwork2.bgColor = previewArtwork8 != null ? previewArtwork8.getBgColor() : null;
                    trailer2.artwork = artwork2;
                    arrayList.add(trailer2);
                }
                movie.addMovieClip(arrayList);
            }
        }
        return movie;
    }

    public Movie() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Movie(com.apple.android.music.model.Movie movie) {
        this();
        C19981l.m26525g(movie, "movie");
        setId(movie.getId());
        setType(Type.MOVIES.getType());
        setAttributes(createAttributes(movie));
        setLibraryAttributes(createLibraryAttributes(movie));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Movie(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.MOVIES.getType());
    }
}
