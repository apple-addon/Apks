package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u00102\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u00103\u001a\u00020\u001aH\u0016J\b\u00104\u001a\u00020\u0003H\u0016J\u0012\u00105\u001a\u0002062\b\u00101\u001a\u0004\u0018\u00010\u001aH\u0016R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0016\n\u0002\u0010\u000f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/apple/android/music/model/Concert;", "Lcom/apple/android/music/model/BaseContentItem;", "contentType", "", "<init>", "(I)V", "tickets", "", "Lcom/apple/android/music/model/Ticket;", "getTickets$annotations", "()V", "getTickets", "()[Lcom/apple/android/music/model/Ticket;", "setTickets", "([Lcom/apple/android/music/model/Ticket;)V", "[Lcom/apple/android/music/model/Ticket;", "artist", "Lcom/apple/android/music/model/CollectionItemView;", "getArtist", "()Lcom/apple/android/music/model/CollectionItemView;", "setArtist", "(Lcom/apple/android/music/model/CollectionItemView;)V", "artistStation", "getArtistStation", "setArtistStation", "shareUrl", "", "getShareUrl", "()Ljava/lang/String;", "setShareUrl", "(Ljava/lang/String;)V", "venueName", "getVenueName", "setVenueName", "startDateTime", "Ljava/time/LocalDateTime;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "setStartDateTime", "(Ljava/time/LocalDateTime;)V", "endDateTime", "getEndDateTime", "setEndDateTime", "zoneId", "Ljava/time/ZoneId;", "getZoneId", "()Ljava/time/ZoneId;", "setZoneId", "(Ljava/time/ZoneId;)V", "subTitle", "getSubTitle", "toString", "getContentType", "setSubTitle", "", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Concert extends com.apple.android.music.model.BaseContentItem {
    private com.apple.android.music.model.CollectionItemView artist;
    private com.apple.android.music.model.CollectionItemView artistStation;
    private java.time.LocalDateTime endDateTime;
    private java.lang.String shareUrl;
    private java.time.LocalDateTime startDateTime;
    private java.lang.String subTitle;
    private com.apple.android.music.model.Ticket[] tickets;
    private java.lang.String venueName;
    private java.time.ZoneId zoneId;

    public Concert() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public Concert(int r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public /* synthetic */ Concert(int r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 57
        L6:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void getTickets$annotations() {
            return
    }

    public final com.apple.android.music.model.CollectionItemView getArtist() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.artist
            return r0
    }

    public final com.apple.android.music.model.CollectionItemView getArtistStation() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.artistStation
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            int r0 = super.getContentType()
            return r0
    }

    public final java.time.LocalDateTime getEndDateTime() {
            r0 = this;
            java.time.LocalDateTime r0 = r0.endDateTime
            return r0
    }

    public final java.lang.String getShareUrl() {
            r0 = this;
            java.lang.String r0 = r0.shareUrl
            return r0
    }

    public final java.time.LocalDateTime getStartDateTime() {
            r0 = this;
            java.time.LocalDateTime r0 = r0.startDateTime
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.subTitle
            return r0
    }

    public final com.apple.android.music.model.Ticket[] getTickets() {
            r0 = this;
            com.apple.android.music.model.Ticket[] r0 = r0.tickets
            return r0
    }

    public final java.lang.String getVenueName() {
            r0 = this;
            java.lang.String r0 = r0.venueName
            return r0
    }

    public final java.time.ZoneId getZoneId() {
            r0 = this;
            java.time.ZoneId r0 = r0.zoneId
            return r0
    }

    public final void setArtist(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.artist = r1
            return
    }

    public final void setArtistStation(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.artistStation = r1
            return
    }

    public final void setEndDateTime(java.time.LocalDateTime r1) {
            r0 = this;
            r0.endDateTime = r1
            return
    }

    public final void setShareUrl(java.lang.String r1) {
            r0 = this;
            r0.shareUrl = r1
            return
    }

    public final void setStartDateTime(java.time.LocalDateTime r1) {
            r0 = this;
            r0.startDateTime = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            return
    }

    public final void setTickets(com.apple.android.music.model.Ticket[] r1) {
            r0 = this;
            r0.tickets = r1
            return
    }

    public final void setVenueName(java.lang.String r1) {
            r0 = this;
            r0.venueName = r1
            return
    }

    public final void setZoneId(java.time.ZoneId r1) {
            r0 = this;
            r0.zoneId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = super.toString()
            java.lang.String r3 = r3.subTitle
            java.lang.String r1 = "Concert... {, subTitle="
            java.lang.String r2 = "}"
            java.lang.String r3 = I3.C1283d.d(r0, r1, r3, r2)
            return r3
    }
}
