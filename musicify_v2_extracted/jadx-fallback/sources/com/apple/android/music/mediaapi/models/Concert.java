package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0002?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006Bµ\u0001\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0002\u0010\u001dJ\u001b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!J'\u0010*\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010,J#\u00101\u001a\u0004\u0018\u0001002\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u0016H\u0016¢\u0006\u0004\b1\u00102J\u0011\u00103\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b5\u00104J\u000f\u00106\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b8\u00107J\u000f\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b>\u0010=¨\u0006A"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Concert;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "<init>", "()V", "", "id", "(Ljava/lang/String;)V", "", "seen0", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "dateTime", "Ljava/time/LocalDateTime;", "getParsedDate", "(Ljava/lang/String;)Ljava/time/LocalDateTime;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/Concert;Lek/b;Ldk/e;)V", "write$Self", "getContentType", "()I", "Landroid/os/Bundle;", "extras", "shouldMapRelationship", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "()Ljava/lang/String;", "getDescription", "getStartLocalDateTime", "()Ljava/time/LocalDateTime;", "getEndLocalDateTime", "Ljava/time/ZoneId;", "getZoneId", "()Ljava/time/ZoneId;", "getVenue", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getArtist", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Concert extends com.apple.android.music.mediaapi.models.MediaEntity {
    public static final com.apple.android.music.mediaapi.models.Concert.Companion Companion = null;
    private static final java.lang.String ZONE_ID_UTC = "UTC";
    private static final java.time.format.DateTimeFormatter dateTimeFormatter = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/Concert$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/Concert;", "serializer", "()Lbk/c;", "", "ZONE_ID_UTC", "Ljava/lang/String;", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "dateTimeFormatter", "Ljava/time/format/DateTimeFormatter;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.Concert> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.Concert$$serializer r0 = com.apple.android.music.mediaapi.models.Concert$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.Concert$Companion r0 = new com.apple.android.music.mediaapi.models.Concert$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.Concert.Companion = r0
            java.lang.String r0 = "yyyy-MM-dd'T'HH:mm:ss'Z'"
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.ofPattern(r0)
            com.apple.android.music.mediaapi.models.Concert.dateTimeFormatter = r0
            return
    }

    public Concert() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Concert(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.mediaapi.models.internals.Attributes r6, java.util.Map r7, java.util.Map r8, com.apple.android.music.mediaapi.models.internals.Meta r9, com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10, java.lang.Boolean r11, java.lang.Boolean r12, java.lang.String r13, java.lang.Integer r14, fk.k0 r15) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public Concert(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.setId(r2)
            com.apple.android.music.mediaapi.models.Type r2 = com.apple.android.music.mediaapi.models.Type.CONCERTS
            java.lang.String r2 = r2.getType()
            r1.setType(r2)
            return
    }

    private final java.time.LocalDateTime getParsedDate(java.lang.String r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L25
            java.time.format.DateTimeFormatter r1 = com.apple.android.music.mediaapi.models.Concert.dateTimeFormatter     // Catch: java.lang.Exception -> L25
            java.time.LocalDateTime r3 = java.time.LocalDateTime.parse(r3, r1)     // Catch: java.lang.Exception -> L25
            java.time.ZoneId r2 = r2.getZoneId()     // Catch: java.lang.Exception -> L25
            if (r3 == 0) goto L25
            if (r2 != 0) goto L12
            goto L25
        L12:
            java.lang.String r1 = "UTC"
            java.time.ZoneId r1 = java.time.ZoneId.of(r1)     // Catch: java.lang.Exception -> L25
            java.time.ZonedDateTime r3 = r3.atZone(r1)     // Catch: java.lang.Exception -> L25
            java.time.ZonedDateTime r2 = r3.withZoneSameInstant(r2)     // Catch: java.lang.Exception -> L25
            java.time.LocalDateTime r2 = r2.toLocalDateTime()     // Catch: java.lang.Exception -> L25
            return r2
        L25:
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.Concert r0, ek.b r1, p088dk.e r2) {
            com.apple.android.music.mediaapi.models.MediaEntity.write$Self(r0, r1, r2)
            return
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getArtist() {
            r1 = this;
            java.util.Map r1 = r1.getRelationships()
            if (r1 == 0) goto L1d
            java.lang.String r0 = "artists"
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L1d
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L1d
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            return r1
        L1d:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 57
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.time.LocalDateTime getEndLocalDateTime() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getEndISODateTime()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.time.LocalDateTime r1 = r1.getParsedDate(r0)
            return r1
    }

    public final java.time.LocalDateTime getStartLocalDateTime() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.getStartISODateTime()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.time.LocalDateTime r1 = r1.getParsedDate(r0)
            return r1
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public java.lang.String getSubtitle() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getVenue() {
            r1 = this;
            java.util.Map r1 = r1.getRelationships()
            if (r1 == 0) goto L1d
            java.lang.String r0 = "venues"
            java.lang.Object r1 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L1d
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L1d
            java.lang.Object r1 = p042bi.n.S(r1)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            return r1
        L1d:
            r1 = 0
            return r1
    }

    public final java.time.ZoneId getZoneId() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L12
            java.lang.String r0 = r0.getZoneId()
            if (r0 != 0) goto Ld
            goto L12
        Ld:
            java.time.ZoneId r0 = java.time.ZoneId.of(r0)
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.mediaapi.models.MediaEntity
    public com.apple.android.music.model.CollectionItemView toCollectionItemView(android.os.Bundle r12, boolean r13) {
            r11 = this;
            com.apple.android.music.model.Concert r13 = new com.apple.android.music.model.Concert
            int r0 = r11.getContentType()
            r13.<init>(r0)
            java.lang.String r0 = r11.getId()
            r13.setId(r0)
            java.lang.String r0 = r11.getTitle()
            r13.setTitle(r0)
            java.lang.String r0 = r11.getUrl()
            r13.setUrl(r0)
            java.lang.String r0 = r11.getImageUrl()
            r13.setImageUrl(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.getArtist()
            r1 = 0
            if (r0 == 0) goto L31
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r1)
            goto L32
        L31:
            r0 = r1
        L32:
            r13.setArtist(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.getArtist()
            if (r0 == 0) goto L5e
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L5e
            java.lang.String r2 = "default-playable-content"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L5e
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 == 0) goto L5e
            com.apple.android.music.model.CollectionItemView r0 = r0.toCollectionItemView(r1)
            goto L5f
        L5e:
            r0 = r1
        L5f:
            r13.setArtistStation(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.getArtist()
            if (r0 == 0) goto L6d
            java.lang.String r0 = r0.getTitle()
            goto L6e
        L6d:
            r0 = r1
        L6e:
            r13.setArtistName(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.getArtist()
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getId()
            if (r0 != 0) goto L9e
        L7d:
            if (r12 == 0) goto L87
            java.lang.String r0 = "KEY_ARTIST_ID"
            java.lang.String r12 = r12.getString(r0)
            r0 = r12
            goto L88
        L87:
            r0 = r1
        L88:
            if (r0 != 0) goto L9e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r11.getLibraryAttributes()
            boolean r0 = r12 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r0 == 0) goto L95
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r12 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r12
            goto L96
        L95:
            r12 = r1
        L96:
            if (r12 == 0) goto L9d
            java.lang.String r0 = r12.getArtistId()
            goto L9e
        L9d:
            r0 = r1
        L9e:
            r13.setArtistId(r0)
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r11.getAttributes()
            if (r12 == 0) goto Lac
            com.apple.android.music.mediaapi.models.Ticket[] r12 = r12.getTickets()
            goto Lad
        Lac:
            r12 = r1
        Lad:
            if (r12 == 0) goto L106
            int r12 = r12.length
            if (r12 != 0) goto Lb3
            goto L106
        Lb3:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r11.getAttributes()
            r2 = 0
            if (r0 == 0) goto Lfb
            com.apple.android.music.mediaapi.models.Ticket[] r0 = r0.getTickets()
            if (r0 == 0) goto Lfb
            int r3 = r0.length
            r4 = r2
        Lc7:
            if (r4 >= r3) goto Lfb
            r5 = r0[r4]
            com.apple.android.music.model.Ticket r6 = new com.apple.android.music.model.Ticket
            java.lang.String r7 = r5.getVendor()
            java.lang.String r8 = r5.getUrl()
            com.apple.android.music.model.DataProvider r9 = new com.apple.android.music.model.DataProvider
            com.apple.android.music.mediaapi.models.DataProvider r10 = r5.getDataProvider()
            if (r10 == 0) goto Le2
            java.lang.String r10 = r10.getName()
            goto Le3
        Le2:
            r10 = r1
        Le3:
            com.apple.android.music.mediaapi.models.DataProvider r5 = r5.getDataProvider()
            if (r5 == 0) goto Lee
            java.lang.String r5 = r5.getUrl()
            goto Lef
        Lee:
            r5 = r1
        Lef:
            r9.<init>(r10, r5)
            r6.<init>(r7, r8, r9)
            r12.add(r6)
            int r4 = r4 + 1
            goto Lc7
        Lfb:
            com.apple.android.music.model.Ticket[] r0 = new com.apple.android.music.model.Ticket[r2]
            java.lang.Object[] r12 = r12.toArray(r0)
            com.apple.android.music.model.Ticket[] r12 = (com.apple.android.music.model.Ticket[]) r12
            r13.setTickets(r12)
        L106:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r11.getAttributes()
            if (r12 == 0) goto L111
            java.lang.String r12 = r12.getUrl()
            goto L112
        L111:
            r12 = r1
        L112:
            r13.setShareUrl(r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r11.getVenue()
            if (r12 == 0) goto L11f
            java.lang.String r1 = r12.getTitle()
        L11f:
            r13.setVenueName(r1)
            java.time.ZoneId r12 = r11.getZoneId()
            r13.setZoneId(r12)
            java.time.LocalDateTime r12 = r11.getStartLocalDateTime()
            r13.setStartDateTime(r12)
            java.time.LocalDateTime r11 = r11.getEndLocalDateTime()
            r13.setEndDateTime(r11)
            return r13
    }
}
