package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.RadioShow;
import fk.C18558k0;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p993z9.C25763a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 :2\u00020\u0001:\u0002:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bµ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010*J#\u0010/\u001a\u0004\u0018\u00010.2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u0015H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b1\u0010'J\u000f\u00102\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b2\u0010'J\u000f\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u000103¢\u0006\u0004\b6\u00105J\u000f\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109¨\u0006<"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/StationEvent;", "Lcom/apple/android/music/mediaapi/models/EditorialElement;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/StationEvent;Lek/b;Ldk/e;)V", "write$Self", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getHeroArtworkBGColor", "getHeroImageUrl", "Ljava/util/Date;", "getStartTime", "()Ljava/util/Date;", "getEndTime", "Lcom/apple/android/music/mediaapi/models/Curator;", "getCurator", "()Lcom/apple/android/music/mediaapi/models/Curator;", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class StationEvent extends EditorialElement {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String RELATIONSHIP_CURATOR = "curator";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/StationEvent$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/StationEvent;", "serializer", "()Lbk/c;", "", "RELATIONSHIP_CURATOR", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<StationEvent> serializer() {
            return StationEvent$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ StationEvent(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    @Override // com.apple.android.music.mediaapi.models.EditorialElement, com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 9;
    }

    public final Curator getCurator() {
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = getRelationships();
        MediaEntity mediaEntity = (relationships == null || (relationship = relationships.get("curator")) == null || (entities = relationship.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
        if (mediaEntity instanceof Curator) {
            return (Curator) mediaEntity;
        }
        return null;
    }

    public final Date getEndTime() {
        String endTime;
        Attributes attributes = getAttributes();
        if (attributes == null || (endTime = attributes.getEndTime()) == null) {
            return null;
        }
        return C25763a.m32186a(endTime);
    }

    public final String getHeroArtworkBGColor() {
        Artwork heroArtwork;
        String bgColor;
        Attributes attributes = getAttributes();
        return (attributes == null || (heroArtwork = attributes.getHeroArtwork()) == null || (bgColor = heroArtwork.getBgColor()) == null) ? getArtworkBGColor() : bgColor;
    }

    public final String getHeroImageUrl() {
        Artwork heroArtwork;
        String url;
        Attributes attributes = getAttributes();
        return (attributes == null || (heroArtwork = attributes.getHeroArtwork()) == null || (url = heroArtwork.getUrl()) == null) ? getImageUrl() : url;
    }

    public final Date getStartTime() {
        String startTime;
        Attributes attributes = getAttributes();
        if (attributes == null || (startTime = attributes.getStartTime()) == null) {
            return null;
        }
        return C25763a.m32186a(startTime);
    }

    @Override // com.apple.android.music.mediaapi.models.EditorialElement, com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        Description description;
        Attributes attributes = getAttributes();
        if (attributes == null || (description = attributes.getDescription()) == null) {
            return null;
        }
        return description.getStandard();
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getTitle() {
        Title title;
        String stringForDisplay;
        Attributes attributes = getAttributes();
        return (attributes == null || (title = attributes.getTitle()) == null || (stringForDisplay = title.getStringForDisplay()) == null) ? super.getTitle() : stringForDisplay;
    }

    @Override // com.apple.android.music.mediaapi.models.EditorialElement, com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        RadioShow radioShow = new RadioShow();
        radioShow.setId(getId());
        radioShow.setTitle(getTitle());
        radioShow.setDescription(getSubtitle());
        radioShow.setImageUrl(getImageUrl());
        radioShow.setSubTitle(getSubtitle());
        radioShow.setStartTime(getStartTime());
        radioShow.setEndTime(getEndTime());
        Curator curator = getCurator();
        radioShow.setCuratorId(curator != null ? curator.getId() : null);
        return radioShow;
    }

    public StationEvent() {
    }
}
