package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Z6.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y9.f.a f26809a;

    public a(Y9.f.a r2) {
            r1 = this;
            r1.<init>()
            r1.f26809a = r2
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r2.f26832a
            r1.getContentItemCount()
            java.util.List r1 = r1.getContentItemList()
            java.lang.String r2 = "getContentItemList(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L19:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L37
            java.lang.Object r2 = r1.next()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r2
            r2.getIdentifier()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r2.getMetadata()
            r0.getTitle()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r2 = r2.getMetadata()
            r2.getSubtitle()
            goto L19
        L37:
            return
    }

    @Override // Z6.f
    public final void addObserver(Z6.f.a r1) {
            r0 = this;
            return
    }

    @Override // Z6.f
    public final com.apple.android.music.model.CollectionItemView clone() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not implemented"
            r1.<init>(r0)
            throw r1
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final /* bridge */ /* synthetic */ java.lang.Object m9clone() {
            r0 = this;
            r0.clone()
            r0 = 0
            throw r0
    }

    @Override // Z6.f
    public final java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r10) {
            r9 = this;
            Y9.f$a r9 = r9.f26809a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r9.f26832a
            int r1 = r0.getContentItemCount()
            r2 = 0
            if (r10 >= r1) goto L283
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r10 = r0.getContentItem(r10)
            kotlin.jvm.internal.l.d(r10)
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r10.getMetadata()
            java.lang.String r1 = "getMetadata(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            int r0 = p034ba.a.a(r0)
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r3 = r10.getMetadata()
            kotlin.jvm.internal.l.f(r3, r1)
            com.google.protobuf.h r3 = r3.getCollectionInfoData()     // Catch: java.lang.Exception -> L59
            java.nio.charset.Charset r4 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Exception -> L59
            java.lang.String r3 = r3.B(r4)     // Catch: java.lang.Exception -> L59
            java.util.LinkedHashMap r3 = com.apple.android.music.utils.B0.q(r3)     // Catch: java.lang.Exception -> L59
            if (r3 == 0) goto L3f
            java.lang.String r4 = "kMRMediaRemoteNowPlayingCollectionInfoKeyIdentifiers"
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Exception -> L59
            goto L40
        L3f:
            r3 = r2
        L40:
            boolean r4 = r3 instanceof java.util.Map     // Catch: java.lang.Exception -> L59
            if (r4 == 0) goto L47
            java.util.Map r3 = (java.util.Map) r3     // Catch: java.lang.Exception -> L59
            goto L48
        L47:
            r3 = r2
        L48:
            if (r3 == 0) goto L51
            java.lang.String r4 = "kMRMediaRemoteNowPlayingInfoRadioStationStringIdentifier"
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Exception -> L59
            goto L52
        L51:
            r3 = r2
        L52:
            boolean r4 = r3 instanceof java.lang.String     // Catch: java.lang.Exception -> L59
            if (r4 == 0) goto L59
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Exception -> L59
            goto L5a
        L59:
            r3 = r2
        L5a:
            r4 = 9
            if (r0 != r4) goto L5f
            r0 = 1
        L5f:
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r4 = r10.getMetadata()
            r4.getMediaType()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r4 = r10.getMetadata()
            r4.getIsAlwaysLive()
            com.apple.android.music.model.Song r4 = new com.apple.android.music.model.Song
            r4.<init>(r0)
            boolean r0 = r10.hasMetadata()
            if (r0 == 0) goto L1bf
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r10.getMetadata()
            kotlin.jvm.internal.l.f(r0, r1)
            long r5 = r0.getITunesStoreIdentifier()
            java.lang.String r1 = java.lang.String.valueOf(r5)
            r4.setId(r1)
            java.lang.String r1 = r0.getTitle()
            r4.setTitle(r1)
            java.lang.String r1 = r0.getSubtitle()
            r4.setSubTitle(r1)
            java.lang.String r1 = r0.getComposer()
            r4.setDescription(r1)
            java.lang.String r1 = r0.getTrackArtistName()
            r4.setArtistName(r1)
            java.lang.String r1 = r0.getArtworkURL()
            r4.setArtworkToken(r1)
            double r5 = r0.getDuration()
            long r5 = (long) r5
            r4.setPlaybackDuration(r5)
            java.lang.String r1 = r0.getContentIdentifier()
            r4.setContainerId(r1)
            java.lang.String r1 = r0.getArtworkIdentifier()
            r4.setImageUrl(r1)
            com.apple.android.music.model.ContentRating r1 = new com.apple.android.music.model.ContentRating
            r1.<init>()
            boolean r5 = r0.getIsExplicitItem()
            r1.setExplicit(r5)
            r4.setContentRating(r1)
            java.lang.String r1 = r0.getRadioStationName()
            r4.setStationProviderName(r1)
            boolean r1 = r0.getIsAlwaysLive()
            r4.setIsLiveRadio(r1)
            r0.getIsAlwaysLive()
            r4.getTitle()
            r0.getRadioStationName()
            r4.getId()
            r4.getSubscriptionStoreId()
            r0.getMediaType()
            r4.getContentType()
            boolean r0 = r0.getLyricsAvailable()
            r4.setHasLyrics(r0)
            r4.isLiveRadio()
            java.util.List r0 = r10.getRemoteArtworksList()
            java.lang.String r1 = "getRemoteArtworksList(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p042bi.v.d0(r0)
            com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r0 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf) r0
            if (r0 == 0) goto L123
            com.google.protobuf.h r0 = r0.getArtworkURLTemplateData()
            if (r0 == 0) goto L123
            java.nio.charset.Charset r1 = java.nio.charset.Charset.defaultCharset()
            java.lang.String r0 = r0.B(r1)
            java.util.LinkedHashMap r0 = com.apple.android.music.utils.B0.q(r0)
            goto L124
        L123:
            r0 = r2
        L124:
            if (r0 == 0) goto L196
            com.apple.android.music.model.Artwork r1 = new com.apple.android.music.model.Artwork
            r1.<init>()
            java.lang.String r5 = "url"
            java.lang.Object r5 = r0.getOrDefault(r5, r2)
            boolean r6 = r5 instanceof java.lang.String
            if (r6 == 0) goto L138
            java.lang.String r5 = (java.lang.String) r5
            goto L139
        L138:
            r5 = r2
        L139:
            r1.url = r5
            java.lang.String r5 = "width"
            java.lang.Object r5 = r0.get(r5)
            r6 = 0
            if (r5 != 0) goto L148
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
        L148:
            boolean r7 = r5 instanceof java.lang.Double
            if (r7 == 0) goto L14f
            java.lang.Double r5 = (java.lang.Double) r5
            goto L150
        L14f:
            r5 = r2
        L150:
            if (r5 == 0) goto L158
            double r7 = r5.doubleValue()
            int r5 = (int) r7
            goto L159
        L158:
            r5 = r6
        L159:
            r1.width = r5
            java.lang.String r5 = "height"
            java.lang.Object r5 = r0.get(r5)
            if (r5 != 0) goto L167
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
        L167:
            boolean r7 = r5 instanceof java.lang.Double
            if (r7 == 0) goto L16e
            java.lang.Double r5 = (java.lang.Double) r5
            goto L16f
        L16e:
            r5 = r2
        L16f:
            if (r5 == 0) goto L176
            double r5 = r5.doubleValue()
            int r6 = (int) r5
        L176:
            r1.height = r6
            java.lang.String r5 = "bgColor"
            java.lang.Object r0 = r0.get(r5)
            java.lang.String r5 = ""
            if (r0 != 0) goto L183
            r0 = r5
        L183:
            boolean r6 = r0 instanceof java.lang.String
            if (r6 == 0) goto L18a
            java.lang.String r0 = (java.lang.String) r0
            goto L18b
        L18a:
            r0 = r2
        L18b:
            if (r0 != 0) goto L18e
            goto L18f
        L18e:
            r5 = r0
        L18f:
            r1.bgColor = r5
            r4.artwork = r1
            r4.toString()
        L196:
            com.apple.android.music.model.SocialProfile r0 = new com.apple.android.music.model.SocialProfile
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = r10.getMetadata()
            java.lang.String r1 = r1.getParticipantName()
            r0.setHandle(r1)
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = r10.getMetadata()
            java.lang.String r1 = r1.getParticipantName()
            r0.setTitle(r1)
            java.lang.String r10 = r10.getAssociatedParticipantIdentifier()
            r0.socialProfileId = r10
            r4.addSocialProfile(r0)
            if (r3 == 0) goto L1bf
            r4.setRadioStationId(r3)
        L1bf:
            java.util.Collection r10 = r4.getSocialProfiles()
            java.lang.String r0 = "getSocialProfiles(...)"
            kotlin.jvm.internal.l.f(r10, r0)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.lang.Object r10 = p042bi.v.a0(r10)
            com.apple.android.music.model.CollectionItemView r10 = (com.apple.android.music.model.CollectionItemView) r10
            if (r10 == 0) goto L212
            java.util.Collection r1 = r4.getSocialProfiles()
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.Object r0 = p042bi.v.a0(r1)
            boolean r1 = r0 instanceof com.apple.android.music.model.SocialProfile
            if (r1 == 0) goto L1e6
            com.apple.android.music.model.SocialProfile r0 = (com.apple.android.music.model.SocialProfile) r0
            goto L1e7
        L1e6:
            r0 = r2
        L1e7:
            java.lang.Object r1 = r9.f26835d
            if (r0 == 0) goto L1ee
            java.lang.String r3 = r0.socialProfileId
            goto L1ef
        L1ee:
            r3 = r2
        L1ef:
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L1fb
            if (r0 == 0) goto L1fb
            r0.socialProfileId = r1
        L1fb:
            if (r0 == 0) goto L20f
            java.lang.String r0 = r0.socialProfileId
            if (r0 == 0) goto L20f
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Artwork> r1 = r9.f26833b
            java.lang.Object r0 = r1.get(r0)
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = (com.apple.android.music.mediaapi.models.internals.Artwork) r0
            if (r0 == 0) goto L20f
            java.lang.String r2 = r0.getUrl()
        L20f:
            r10.setImageUrl(r2)
        L212:
            java.util.LinkedHashMap r9 = r9.f26834c
            java.lang.String r10 = r4.getId()
            java.lang.Object r9 = r9.get(r10)
            com.apple.android.music.mediaapi.models.internals.Artwork r9 = (com.apple.android.music.mediaapi.models.internals.Artwork) r9
            if (r9 == 0) goto L282
            r4.getId()
            r9.getUrl()
            com.apple.android.music.model.Artwork r10 = r4.artwork
            if (r10 == 0) goto L230
            java.lang.String r0 = r9.getBgColor()
            r10.bgColor = r0
        L230:
            java.lang.Integer r10 = r9.getHeight()
            if (r10 == 0) goto L240
            int r10 = r10.intValue()
            com.apple.android.music.model.Artwork r0 = r4.artwork
            if (r0 == 0) goto L240
            r0.height = r10
        L240:
            com.apple.android.music.model.Artwork r10 = r4.artwork
            if (r10 == 0) goto L24a
            java.lang.String r0 = r9.getUrl()
            r10.url = r0
        L24a:
            com.apple.android.music.model.Artwork r10 = r4.artwork
            if (r10 == 0) goto L254
            java.lang.String r0 = r9.getTextColor1()
            r10.textColor1 = r0
        L254:
            com.apple.android.music.model.Artwork r10 = r4.artwork
            if (r10 == 0) goto L25e
            java.lang.String r0 = r9.getTextColor2()
            r10.textColor2 = r0
        L25e:
            com.apple.android.music.model.Artwork r10 = r4.artwork
            if (r10 == 0) goto L268
            java.lang.String r0 = r9.getTextColor3()
            r10.textColor3 = r0
        L268:
            com.apple.android.music.model.Artwork r10 = r4.artwork
            if (r10 == 0) goto L272
            java.lang.String r0 = r9.getTextColor4()
            r10.textColor4 = r0
        L272:
            java.lang.Integer r9 = r9.getWidth()
            if (r9 == 0) goto L282
            int r9 = r9.intValue()
            com.apple.android.music.model.Artwork r10 = r4.artwork
            if (r10 == 0) goto L282
            r10.width = r9
        L282:
            return r4
        L283:
            return r2
    }

    @Override // Z6.f
    public final int getItemCount() {
            r0 = this;
            Y9.f$a r0 = r0.f26809a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.f26832a
            int r0 = r0.getContentItemCount()
            return r0
    }

    @Override // Z6.f
    public final int getItemPosition(com.apple.android.music.model.CollectionItemView r6) {
            r5 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r6, r0)
            Y9.f$a r5 = r5.f26809a
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r5 = r5.f26832a
            int r0 = r5.getContentItemCount()
            r1 = 0
        Le:
            if (r1 >= r0) goto L30
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = r5.getContentItem(r1)
            java.lang.String r2 = r2.getIdentifier()
            java.lang.String r3 = "getIdentifier(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r3 = r6.getId()
            java.lang.String r4 = "getId(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            int r2 = Gj.w.t(r2, r3)
            if (r2 != 0) goto L2d
            return r1
        L2d:
            int r1 = r1 + 1
            goto Le
        L30:
            r5 = -1
            return r5
    }

    @Override // Z6.f
    public final boolean isGroupedCollectionItemDataSource() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z6.f
    public final void removeItemAt(int r1) {
            r0 = this;
            return
    }

    @Override // Z6.f
    public final void removeObserver(Z6.f.a r1) {
            r0 = this;
            return
    }
}
