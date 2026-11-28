package com.apple.android.music.mediaapi.models;

import android.os.Bundle;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.CollectionItemView;
import fk.C18558k0;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0002?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006Bµ\u0001\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0002\u0010\u001dJ\u001b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!J'\u0010*\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010,J#\u00101\u001a\u0004\u0018\u0001002\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u0016H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b8\u00107J\u000f\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b>\u0010=¨\u0006A"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Concert;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "dateTime", "Ljava/time/LocalDateTime;", "getParsedDate", "(Ljava/lang/String;)Ljava/time/LocalDateTime;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Concert;Lek/b;Ldk/e;)V", "write$Self", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getStartLocalDateTime", "()Ljava/time/LocalDateTime;", "getEndLocalDateTime", "Ljava/time/ZoneId;", "getZoneId", "()Ljava/time/ZoneId;", "getVenue", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getArtist", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class Concert extends MediaEntity {
    private static final String ZONE_ID_UTC = "UTC";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/Concert$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Concert;", "serializer", "()Lbk/c;", "", "ZONE_ID_UTC", "Ljava/lang/String;", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "dateTimeFormatter", "Ljava/time/format/DateTimeFormatter;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<Concert> serializer() {
            return Concert$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Concert(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        super(i10, str, str2, str3, str4, attributes, map, map2, meta, libraryAttributes, bool, bool2, str5, num, c18558k0);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.time.LocalDateTime] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.time.ZonedDateTime] */
    private final LocalDateTime getParsedDate(String dateTime) {
        if (dateTime != null) {
            try {
                LocalDateTime localDateTime = LocalDateTime.parse(dateTime, dateTimeFormatter);
                ZoneId zoneId = getZoneId();
                if (localDateTime != null && zoneId != null) {
                    return localDateTime.atZone(ZoneId.of(ZONE_ID_UTC)).withZoneSameInstant(zoneId).toLocalDateTime();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final MediaEntity getArtist() {
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = getRelationships();
        if (relationships == null || (relationship = relationships.get(Relationship.ARTISTS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return (MediaEntity) C10075n.m14359S(entities);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 57;
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getDescription() {
        return null;
    }

    public final LocalDateTime getEndLocalDateTime() {
        Attributes attributes = getAttributes();
        return getParsedDate(attributes != null ? attributes.getEndISODateTime() : null);
    }

    public final LocalDateTime getStartLocalDateTime() {
        Attributes attributes = getAttributes();
        return getParsedDate(attributes != null ? attributes.getStartISODateTime() : null);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public String getSubtitle() {
        return null;
    }

    public final MediaEntity getVenue() {
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = getRelationships();
        if (relationships == null || (relationship = relationships.get(Relationship.VENUES_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return (MediaEntity) C10075n.m14359S(entities);
    }

    public final ZoneId getZoneId() {
        String zoneId;
        Attributes attributes = getAttributes();
        if (attributes == null || (zoneId = attributes.getZoneId()) == null) {
            return null;
        }
        return ZoneId.of(zoneId);
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship) {
        String string;
        Ticket[] tickets;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        com.apple.android.music.model.Concert concert = new com.apple.android.music.model.Concert(getContentType());
        concert.setId(getId());
        concert.setTitle(getTitle());
        concert.setUrl(getUrl());
        concert.setImageUrl(getImageUrl());
        MediaEntity artist = getArtist();
        concert.setArtist(artist != null ? artist.toCollectionItemView(null) : null);
        MediaEntity artist2 = getArtist();
        concert.setArtistStation((artist2 == null || (relationships = artist2.getRelationships()) == null || (relationship = relationships.get(Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null) ? null : mediaEntity.toCollectionItemView(null));
        MediaEntity artist3 = getArtist();
        concert.setArtistName(artist3 != null ? artist3.getTitle() : null);
        MediaEntity artist4 = getArtist();
        if (artist4 == null || (string = artist4.getId()) == null) {
            string = extras != null ? extras.getString(MediaEntity.KEY_ARTIST_ID) : null;
            if (string == null) {
                LibraryAttributes libraryAttributes = getLibraryAttributes();
                ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
                string = itemLibraryAttributes != null ? itemLibraryAttributes.getArtistId() : null;
            }
        }
        concert.setArtistId(string);
        Attributes attributes = getAttributes();
        Ticket[] tickets2 = attributes != null ? attributes.getTickets() : null;
        if (tickets2 != null && tickets2.length != 0) {
            ArrayList arrayList = new ArrayList();
            Attributes attributes2 = getAttributes();
            if (attributes2 != null && (tickets = attributes2.getTickets()) != null) {
                for (Ticket ticket : tickets) {
                    String vendor = ticket.getVendor();
                    String url = ticket.getUrl();
                    DataProvider dataProvider = ticket.getDataProvider();
                    String name = dataProvider != null ? dataProvider.getName() : null;
                    DataProvider dataProvider2 = ticket.getDataProvider();
                    arrayList.add(new com.apple.android.music.model.Ticket(vendor, url, new com.apple.android.music.model.DataProvider(name, dataProvider2 != null ? dataProvider2.getUrl() : null)));
                }
            }
            concert.setTickets((com.apple.android.music.model.Ticket[]) arrayList.toArray(new com.apple.android.music.model.Ticket[0]));
        }
        Attributes attributes3 = getAttributes();
        concert.setShareUrl(attributes3 != null ? attributes3.getUrl() : null);
        MediaEntity venue = getVenue();
        concert.setVenueName(venue != null ? venue.getTitle() : null);
        concert.setZoneId(getZoneId());
        concert.setStartDateTime(getStartLocalDateTime());
        concert.setEndDateTime(getEndLocalDateTime());
        return concert;
    }

    public Concert() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Concert(String id2) {
        this();
        C19981l.m26525g(id2, "id");
        setId(id2);
        setType(Type.CONCERTS.getType());
    }
}
