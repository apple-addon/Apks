package com.apple.android.music.model;

import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p174I3.C2212d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u00102\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u00103\u001a\u00020\u001aH\u0016J\b\u00104\u001a\u00020\u0003H\u0016J\u0012\u00105\u001a\u0002062\b\u00101\u001a\u0004\u0018\u00010\u001aH\u0016R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0016\n\u0002\u0010\u000f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, m26487d2 = {"Lcom/apple/android/music/model/Concert;", "Lcom/apple/android/music/model/BaseContentItem;", "contentType", "", "<init>", "(I)V", "tickets", "", "Lcom/apple/android/music/model/Ticket;", "getTickets$annotations", "()V", "getTickets", "()[Lcom/apple/android/music/model/Ticket;", "setTickets", "([Lcom/apple/android/music/model/Ticket;)V", "[Lcom/apple/android/music/model/Ticket;", "artist", "Lcom/apple/android/music/model/CollectionItemView;", "getArtist", "()Lcom/apple/android/music/model/CollectionItemView;", "setArtist", "(Lcom/apple/android/music/model/CollectionItemView;)V", "artistStation", "getArtistStation", "setArtistStation", "shareUrl", "", "getShareUrl", "()Ljava/lang/String;", "setShareUrl", "(Ljava/lang/String;)V", "venueName", "getVenueName", "setVenueName", "startDateTime", "Ljava/time/LocalDateTime;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "setStartDateTime", "(Ljava/time/LocalDateTime;)V", "endDateTime", "getEndDateTime", "setEndDateTime", "zoneId", "Ljava/time/ZoneId;", "getZoneId", "()Ljava/time/ZoneId;", "setZoneId", "(Ljava/time/ZoneId;)V", "subTitle", "getSubTitle", "toString", "getContentType", "setSubTitle", "", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Concert extends BaseContentItem {
    private CollectionItemView artist;
    private CollectionItemView artistStation;
    private LocalDateTime endDateTime;
    private String shareUrl;
    private LocalDateTime startDateTime;
    private String subTitle;
    private Ticket[] tickets;
    private String venueName;
    private ZoneId zoneId;

    public Concert() {
        this(0, 1, null);
    }

    public final CollectionItemView getArtist() {
        return this.artist;
    }

    public final CollectionItemView getArtistStation() {
        return this.artistStation;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return super.getContentType();
    }

    public final LocalDateTime getEndDateTime() {
        return this.endDateTime;
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }

    public final LocalDateTime getStartDateTime() {
        return this.startDateTime;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        return this.subTitle;
    }

    public final Ticket[] getTickets() {
        return this.tickets;
    }

    public final String getVenueName() {
        return this.venueName;
    }

    public final ZoneId getZoneId() {
        return this.zoneId;
    }

    public final void setArtist(CollectionItemView collectionItemView) {
        this.artist = collectionItemView;
    }

    public final void setArtistStation(CollectionItemView collectionItemView) {
        this.artistStation = collectionItemView;
    }

    public final void setEndDateTime(LocalDateTime localDateTime) {
        this.endDateTime = localDateTime;
    }

    public final void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public final void setStartDateTime(LocalDateTime localDateTime) {
        this.startDateTime = localDateTime;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String subTitle) {
        this.subTitle = subTitle;
    }

    public final void setTickets(Ticket[] ticketArr) {
        this.tickets = ticketArr;
    }

    public final void setVenueName(String str) {
        this.venueName = str;
    }

    public final void setZoneId(ZoneId zoneId) {
        this.zoneId = zoneId;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public String toString() {
        return C2212d.m3577d(super.toString(), "Concert... {, subTitle=", this.subTitle, "}");
    }

    public /* synthetic */ Concert(int i10, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? 57 : i10);
    }

    public Concert(int i10) {
        super(i10);
    }

    public static /* synthetic */ void getTickets$annotations() {
    }
}
