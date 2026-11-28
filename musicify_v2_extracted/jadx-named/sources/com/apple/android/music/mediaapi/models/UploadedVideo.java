package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import fk.C18558k0;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002<;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006Bµ\u0001\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0002\u0010\u001fJ'\u0010(\u001a\u00020%2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0001¢\u0006\u0004\b&\u0010'J\u0011\u0010)\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0018H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0018H\u0016¢\u0006\u0004\b3\u0010/J\u0011\u00104\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b4\u0010*J#\u00109\u001a\u0004\u0018\u0001082\b\u00106\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u00020\u0018H\u0016¢\u0006\u0004\b9\u0010:¨\u0006="}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/UploadedVideo;", "Lcom/apple/android/music/mediaapi/models/MusicVideo;", "<init>", "()V", "Lcom/apple/android/music/model/UploadedVideo;", "uploadedVideo", "(Lcom/apple/android/music/model/UploadedVideo;)V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/UploadedVideo;Lek/b;Ldk/e;)V", "write$Self", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getContentType", "()I", "isVideo", "()Z", "", "getImageAspectRatio", "()F", "isExplicit", "getUrl", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class UploadedVideo extends MusicVideo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/UploadedVideo$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/UploadedVideo;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<UploadedVideo> serializer() {
            return UploadedVideo$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ UploadedVideo(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    @Override // com.apple.android.music.mediaapi.models.MusicVideo, com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 14;
    }

    @Override // com.apple.android.music.mediaapi.models.MusicVideo, com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MusicVideo, com.apple.android.music.mediaapi.models.MediaEntity
    public float getImageAspectRatio() {
        return 1.7777778f;
    }

    @Override // com.apple.android.music.mediaapi.models.MusicVideo, com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        EditorialNotes editorialNotes;
        String str;
        Attributes attributes = getAttributes();
        if (attributes != null && (editorialNotes = attributes.getEditorialNotes()) != null && (str = editorialNotes.getShort()) != null) {
            return str;
        }
        Attributes attributes2 = getAttributes();
        String uploadingArtistName = attributes2 != null ? attributes2.getUploadingArtistName() : null;
        if (uploadingArtistName != null) {
            return uploadingArtistName;
        }
        Attributes attributes3 = getAttributes();
        if (attributes3 != null) {
            return attributes3.getArtistName();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getUrl() {
        String url = super.getUrl();
        if (url != null) {
            return url;
        }
        Attributes attributes = getAttributes();
        if (attributes != null) {
            return attributes.getPostUrl();
        }
        return null;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isExplicit() {
        Map<String, ContentRating> contentRatingsBySystem;
        Collection<ContentRating> collectionValues;
        ContentRating contentRating;
        String name;
        Map<String, ContentRating> contentRatingsBySystem2;
        ContentRating contentRating2;
        String name2;
        Attributes attributes = getAttributes();
        if (attributes != null && (contentRatingsBySystem2 = attributes.getContentRatingsBySystem()) != null && (contentRating2 = contentRatingsBySystem2.get(ContentRating.RIAA_SYSTEM)) != null && (name2 = contentRating2.getName()) != null) {
            return name2.equalsIgnoreCase(ContentRating.EXPLICIT_VALUE);
        }
        Attributes attributes2 = getAttributes();
        if (attributes2 == null || (contentRatingsBySystem = attributes2.getContentRatingsBySystem()) == null || (collectionValues = contentRatingsBySystem.values()) == null || (contentRating = (ContentRating) C10083v.m14447c0(collectionValues)) == null || (name = contentRating.getName()) == null) {
            return false;
        }
        return name.equalsIgnoreCase(ContentRating.EXPLICIT_VALUE);
    }

    @Override // com.apple.android.music.mediaapi.models.MusicVideo, com.apple.android.music.mediaapi.models.MediaEntity
    public boolean isVideo() {
        return true;
    }

    @Override // com.apple.android.music.mediaapi.models.MusicVideo, com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        Long durationInMilliseconds;
        Long durationInMilliseconds2;
        com.apple.android.music.model.UploadedVideo uploadedVideo = new com.apple.android.music.model.UploadedVideo();
        uploadedVideo.setId(getId());
        uploadedVideo.setTitle(getTitle());
        uploadedVideo.setUrl(getUrl());
        uploadedVideo.setImageUrl(getImageUrl());
        uploadedVideo.setRecommendationId(extras != null ? extras.getString(MediaEntity.KEY_RECOMMENDATION_ID) : null);
        uploadedVideo.setExplicitContent(isExplicit());
        com.apple.android.music.model.ContentRating contentRating = new com.apple.android.music.model.ContentRating();
        contentRating.setExplicit(isExplicit());
        uploadedVideo.setContentRating(contentRating);
        Attributes attributes = getAttributes();
        long jLongValue = 0;
        long jLongValue2 = (attributes == null || (durationInMilliseconds2 = attributes.getDurationInMilliseconds()) == null) ? 0L : durationInMilliseconds2.longValue();
        long j10 = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        uploadedVideo.setPlaybackDuration(jLongValue2 / j10);
        Attributes attributes2 = getAttributes();
        if (attributes2 != null && (durationInMilliseconds = attributes2.getDurationInMilliseconds()) != null) {
            jLongValue = durationInMilliseconds.longValue();
        }
        uploadedVideo.duration = jLongValue / j10;
        return uploadedVideo;
    }

    public UploadedVideo() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UploadedVideo(com.apple.android.music.model.UploadedVideo uploadedVideo) {
        this();
        C19981l.m26525g(uploadedVideo, "uploadedVideo");
        setId(uploadedVideo.getId());
        setType(Type.UPLOADED_VIDEOS.getType());
        setAttributes(createAttributes(uploadedVideo));
        setLibraryAttributes(createLibraryAttributes(uploadedVideo));
    }
}
