package C9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F {
    public static java.util.Map a(com.apple.android.music.model.BasePlaybackItem r5) {
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.Collection r5 = r5.getSocialProfiles()
            r0 = 0
            if (r5 == 0) goto L45
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r5, r2)
            r1.<init>(r2)
            java.util.Iterator r5 = r5.iterator()
        L1d:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r5.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            com.apple.android.music.mediaapi.models.SocialProfile r3 = new com.apple.android.music.mediaapi.models.SocialProfile
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.model.SocialProfile"
            kotlin.jvm.internal.l.e(r2, r4)
            com.apple.android.music.model.SocialProfile r2 = (com.apple.android.music.model.SocialProfile) r2
            java.lang.String r4 = "collaborator"
            r3.<init>(r2, r4)
            r1.add(r3)
            goto L1d
        L3b:
            r5 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = new com.apple.android.music.mediaapi.models.MediaEntity[r5]
            java.lang.Object[] r5 = r1.toArray(r5)
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r5
            goto L46
        L45:
            r5 = r0
        L46:
            if (r5 == 0) goto L5a
            com.apple.android.music.mediaapi.models.internals.Association r1 = new com.apple.android.music.mediaapi.models.internals.Association
            r2 = 2
            r1.<init>(r5, r0, r2, r0)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r0 = "collaborators"
            r5.<init>(r0, r1)
            java.util.Map r5 = p042bi.G.o(r5)
            return r5
        L5a:
            return r0
    }

    public static com.apple.android.music.model.Song b(com.apple.android.music.mediaapi.models.Song r10, android.os.Bundle r11) {
            com.apple.android.music.model.Song r0 = new com.apple.android.music.model.Song
            int r1 = r10.getContentType()
            r0.<init>(r1)
            java.lang.String r1 = r10.getId()
            r0.setId(r1)
            java.lang.String r1 = r10.getTitle()
            r0.setTitle(r1)
            java.lang.String r1 = r10.getUrl()
            r0.setUrl(r1)
            java.lang.String r1 = r10.getImageUrl()
            r0.setImageUrl(r1)
            java.lang.String r1 = r10.getArtworkBGColor()
            r0.setArtworkBGColor(r1)
            java.lang.String[] r1 = r10.getArtworkJoeColors()
            r0.setArtworkJoeColors(r1)
            boolean r1 = r10.isExplicit()
            r0.setExplicit(r1)
            com.apple.android.music.model.ContentRating r1 = new com.apple.android.music.model.ContentRating
            r1.<init>()
            boolean r2 = r10.isExplicit()
            r1.setExplicit(r2)
            r0.setContentRating(r1)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r10.getLibraryAttributes()
            r2 = 0
            if (r1 == 0) goto L55
            int r1 = r1.getLikeState()
            goto L56
        L55:
            r1 = r2
        L56:
            r0.setLikeState(r1)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r10.getLibraryAttributes()
            if (r1 == 0) goto L64
            int r1 = r1.getPinAction()
            goto L65
        L64:
            r1 = r2
        L65:
            r0.setPinAction(r1)
            boolean r1 = r10.isAvailable()
            r0.setAvailable(r1)
            r1 = 0
            if (r11 == 0) goto L79
            java.lang.String r3 = "KEY_RECOMMENDATION_ID"
            java.lang.String r3 = r11.getString(r3)
            goto L7a
        L79:
            r3 = r1
        L7a:
            r0.setRecommendationId(r3)
            java.lang.String r3 = "albums"
            if (r11 == 0) goto L89
            java.lang.String r4 = "KEY_COLLECTION_ID"
            java.lang.String r4 = r11.getString(r4)
            if (r4 != 0) goto Lcf
        L89:
            java.util.Map r4 = r10.getRelationships()
            if (r4 == 0) goto Laa
            java.lang.Object r4 = r4.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto Laa
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto Laa
            java.lang.Object r4 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            if (r4 == 0) goto Laa
            java.lang.String r4 = r4.getId()
            goto Lab
        Laa:
            r4 = r1
        Lab:
            if (r4 != 0) goto Lcf
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r10.getLibraryAttributes()
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r5 == 0) goto Lb8
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r4 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r4
            goto Lb9
        Lb8:
            r4 = r1
        Lb9:
            if (r4 == 0) goto Lc0
            java.lang.String r4 = r4.getAlbumStoreId()
            goto Lc1
        Lc0:
            r4 = r1
        Lc1:
            if (r4 != 0) goto Lcf
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r10.getParentEntity()
            if (r4 == 0) goto Lce
            java.lang.String r4 = r4.getId()
            goto Lcf
        Lce:
            r4 = r1
        Lcf:
            r0.setCollectionId(r4)
            if (r11 == 0) goto Ldb
            java.lang.String r4 = "KEY_CONTAINER_ID"
            java.lang.String r4 = r11.getString(r4)
            goto Ldc
        Ldb:
            r4 = r1
        Ldc:
            r0.setContainerId(r4)
            java.lang.Boolean r4 = r10.getContinuousPlayback()
            if (r4 == 0) goto Lea
            boolean r4 = r4.booleanValue()
            goto Leb
        Lea:
            r4 = r2
        Leb:
            r0.isContinuousPlayback = r4
            r0.getTitle()
            r0.getId()
            r0.getCollectionId()
            r0.getContainerId()
            r0.getComposerName()
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r10.getAttributes()
            if (r4 == 0) goto L107
            java.lang.Boolean r4 = r4.isVocalAttenuationAllowed()
            goto L108
        L107:
            r4 = r1
        L108:
            if (r4 != 0) goto L10c
        L10a:
            r4 = r2
            goto L11c
        L10c:
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r10.getAttributes()
            if (r4 == 0) goto L10a
            java.lang.Boolean r4 = r4.isVocalAttenuationAllowed()
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
        L11c:
            r0.isVocalAttenuationAllowed = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r10.getAttributes()
            if (r4 == 0) goto L12f
            java.lang.Integer r4 = r4.getDiscNumber()
            if (r4 == 0) goto L12f
            int r4 = r4.intValue()
            goto L130
        L12f:
            r4 = r2
        L130:
            r0.discNumber = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r10.getAttributes()
            if (r4 == 0) goto L143
            java.lang.Integer r4 = r4.getTrackNumber()
            if (r4 == 0) goto L143
            int r4 = r4.intValue()
            goto L144
        L143:
            r4 = r2
        L144:
            r0.trackNumber = r4
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r10.getAttributes()
            if (r4 == 0) goto L157
            java.lang.Integer r4 = r4.getTrackNumber()
            if (r4 == 0) goto L157
            int r4 = r4.intValue()
            goto L158
        L157:
            r4 = r2
        L158:
            r0.setPosition(r4)
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r10.getAttributes()
            if (r4 == 0) goto L166
            java.lang.String r4 = r4.getAlbumName()
            goto L167
        L166:
            r4 = r1
        L167:
            r0.setCollectionName(r4)
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r10.getAttributes()
            if (r4 == 0) goto L175
            java.lang.String r4 = r4.getArtistName()
            goto L176
        L175:
            r4 = r1
        L176:
            r0.setArtistName(r4)
            java.util.Map r4 = r10.getRelationships()
            java.lang.String r5 = "artists"
            if (r4 == 0) goto L19d
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L19d
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L19d
            java.lang.Object r4 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            if (r4 == 0) goto L19d
            java.lang.String r4 = r4.getId()
            if (r4 != 0) goto L1be
        L19d:
            if (r11 == 0) goto L1a7
            java.lang.String r4 = "KEY_ARTIST_ID"
            java.lang.String r11 = r11.getString(r4)
            r4 = r11
            goto L1a8
        L1a7:
            r4 = r1
        L1a8:
            if (r4 != 0) goto L1be
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r4 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r4 == 0) goto L1b5
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L1b6
        L1b5:
            r11 = r1
        L1b6:
            if (r11 == 0) goto L1bd
            java.lang.String r4 = r11.getArtistId()
            goto L1be
        L1bd:
            r4 = r1
        L1be:
            r0.setArtistId(r4)
            java.util.Map r11 = r10.getRelationships()
            if (r11 == 0) goto L1ea
            java.lang.Object r11 = r11.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = (com.apple.android.music.mediaapi.models.internals.Relationship) r11
            if (r11 == 0) goto L1ea
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r11.getEntities()
            if (r11 == 0) goto L1ea
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto L1ea
            java.lang.Long r11 = r11.getPersistentId()
            if (r11 == 0) goto L1ea
            long r4 = r11.longValue()
            r0.setArtistPersistentId(r4)
        L1ea:
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            r4 = 0
            if (r11 == 0) goto L1fd
            java.lang.Long r11 = r11.getDurationInMillis()
            if (r11 == 0) goto L1fd
            long r6 = r11.longValue()
            goto L1fe
        L1fd:
            r6 = r4
        L1fe:
            r11 = 1000(0x3e8, float:1.401E-42)
            long r8 = (long) r11
            long r6 = r6 / r8
            r0.setPlaybackDuration(r6)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L216
            java.lang.Boolean r11 = r11.getHasLyrics()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r11, r6)
            goto L217
        L216:
            r11 = r2
        L217:
            r0.setHasLyrics(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L22b
            java.lang.Boolean r11 = r11.getHasTimeSyncedLyrics()
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r11, r6)
            goto L22c
        L22b:
            r11 = r2
        L22c:
            r0.setHasTimeSyncedLyrics(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto L23a
            long r6 = r11.getPersistentId()
            goto L23b
        L23a:
            r6 = r4
        L23b:
            r0.setPersistentId(r6)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto L249
            boolean r11 = r11.isDownloaded()
            goto L24a
        L249:
            r11 = r2
        L24a:
            r0.setDownloaded(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto L258
            boolean r11 = r11.getInMyLibrary()
            goto L259
        L258:
            r11 = r2
        L259:
            r0.setInLibrary(r11)
            com.apple.android.music.mediaapi.models.internals.Meta r11 = r10.getMeta()
            if (r11 == 0) goto L267
            java.lang.String[] r11 = r11.getFormerIds()
            goto L268
        L267:
            r11 = r1
        L268:
            r0.setFormerIds(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r6 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r6 == 0) goto L276
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L277
        L276:
            r11 = r1
        L277:
            if (r11 == 0) goto L284
            java.lang.Long r11 = r11.getAlbumPersistentId()
            if (r11 == 0) goto L284
            long r6 = r11.longValue()
            goto L285
        L284:
            r6 = r4
        L285:
            r0.setCollectionPersistentId(r6)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r6 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r6 == 0) goto L293
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L294
        L293:
            r11 = r1
        L294:
            r6 = -1
            if (r11 == 0) goto L29c
            int r11 = r11.getPositionInPlaylist()
            goto L29d
        L29c:
            r11 = r6
        L29d:
            r0.setPositionInPlaylist(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto L2ab
            java.lang.String r11 = r11.getFetchableArtworkToken()
            goto L2ac
        L2ab:
            r11 = r1
        L2ac:
            r0.setArtworkToken(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto L2df
            java.util.Map r11 = r11.getAllArtworkTokens()
            if (r11 == 0) goto L2df
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L2c3:
            boolean r7 = r11.hasNext()
            if (r7 == 0) goto L2df
            java.lang.Object r7 = r11.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            com.apple.android.music.model.ArtworkVariantType r8 = (com.apple.android.music.model.ArtworkVariantType) r8
            java.lang.Object r7 = r7.getValue()
            java.lang.String r7 = (java.lang.String) r7
            r0.setArtworkToken(r8, r7)
            goto L2c3
        L2df:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r7 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r7 == 0) goto L2ea
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L2eb
        L2ea:
            r11 = r1
        L2eb:
            r7 = 3
            if (r11 == 0) goto L2f9
            java.lang.Integer r11 = r11.getEndPointType()
            if (r11 == 0) goto L2f9
            int r11 = r11.intValue()
            goto L2fa
        L2f9:
            r11 = r7
        L2fa:
            r0.setPlaybackEndpointType(r11)
            long r8 = r10.playlistItemPersistentId()
            r0.setPlaylistItemPersistentId(r8)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r8 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r8 == 0) goto L30f
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L310
        L30f:
            r11 = r1
        L310:
            if (r11 == 0) goto L317
            java.lang.String r11 = r11.getDownloadLocation()
            goto L318
        L317:
            r11 = r1
        L318:
            r0.setDownloadLocation(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r8 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r8 == 0) goto L326
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L327
        L326:
            r11 = r1
        L327:
            if (r11 == 0) goto L32e
            java.lang.String r11 = r11.getDownloadParams()
            goto L32f
        L32e:
            r11 = r1
        L32f:
            r0.setDownloadParams(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L343
            java.lang.Float r11 = r11.getDownloadProgress()
            if (r11 == 0) goto L343
            float r11 = r11.floatValue()
            goto L344
        L343:
            r11 = 0
        L344:
            r0.setProgress(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L358
            java.lang.Integer r11 = r11.getAudioTraits()
            if (r11 == 0) goto L358
            int r11 = r11.intValue()
            goto L359
        L358:
            r11 = r2
        L359:
            r0.setAudioTraits(r11)
            boolean r11 = r0.getIsMasteredForItunes()
            if (r11 != 0) goto L377
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L373
            java.lang.Boolean r11 = r11.isMasteredForItunes()
            if (r11 == 0) goto L373
            boolean r11 = r11.booleanValue()
            goto L374
        L373:
            r11 = r2
        L374:
            r0.setIsMasteredForItunes(r11)
        L377:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            if (r11 == 0) goto L382
            java.lang.String r11 = r11.getUniversalCloudId()
            goto L383
        L382:
            r11 = r1
        L383:
            r0.setCloudLibraryUniversalId(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L391
            java.lang.String r11 = r11.getComposerName()
            goto L392
        L391:
            r11 = r1
        L392:
            r0.setDescription(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L3a0
            java.lang.String r11 = r11.getMovementName()
            goto L3a1
        L3a0:
            r11 = r1
        L3a1:
            r0.movementName = r11
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L3b4
            java.lang.Integer r11 = r11.getMovementCount()
            if (r11 == 0) goto L3b4
            int r11 = r11.intValue()
            goto L3b5
        L3b4:
            r11 = r6
        L3b5:
            r0.setMovementCount(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L3c8
            java.lang.Integer r11 = r11.getMovementNumber()
            if (r11 == 0) goto L3c8
            int r6 = r11.intValue()
        L3c8:
            r0.setMovementNumber(r6)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L3d6
            java.lang.String r11 = r11.getWorkName()
            goto L3d7
        L3d6:
            r11 = r1
        L3d7:
            r0.workName = r11
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L3e4
            java.lang.String r11 = r11.getAttribution()
            goto L3e5
        L3e4:
            r11 = r1
        L3e5:
            r0.attribution = r11
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L3f8
            java.lang.Boolean r11 = r11.getHasCredits()
            if (r11 == 0) goto L3f8
            boolean r11 = r11.booleanValue()
            goto L3f9
        L3f8:
            r11 = r2
        L3f9:
            r0.hasCredits = r11
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L406
            boolean r11 = r11.getHasSparkle()
            goto L407
        L406:
            r11 = r2
        L407:
            r0.setSparkle(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r6 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r6 == 0) goto L415
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L416
        L415:
            r11 = r1
        L416:
            if (r11 == 0) goto L41d
            boolean r11 = r11.isFromCollaborativeContainer()
            goto L41e
        L41d:
            r11 = r2
        L41e:
            r0.setIsFromCollaborativeContainer(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r6 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r6 == 0) goto L42c
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L42d
        L42c:
            r11 = r1
        L42d:
            if (r11 == 0) goto L434
            int r11 = r11.getContainerCollaboratorStatus()
            goto L435
        L434:
            r11 = r2
        L435:
            r0.setContainerCollaboratorStatus(r11)
            int r11 = r0.getPlaybackEndpointType()
            if (r11 == 0) goto L44f
            r6 = 1
            if (r11 == r6) goto L44f
            r6 = 2
            if (r11 == r6) goto L44f
            if (r11 == r7) goto L447
            goto L452
        L447:
            java.lang.String r11 = r10.getId()
            r0.setSubscriptionStoreId(r11)
            goto L452
        L44f:
            r0.getPlaybackEndpointType()
        L452:
            java.util.Map r11 = r10.getRelationships()
            if (r11 == 0) goto L47d
            java.lang.Object r11 = r11.get(r3)
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = (com.apple.android.music.mediaapi.models.internals.Relationship) r11
            if (r11 == 0) goto L47d
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r11.getEntities()
            if (r11 == 0) goto L47d
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto L47d
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto L47d
            java.util.Map r11 = r11.getEditorialVideo()
            if (r11 == 0) goto L47d
            r0.setEditorialVideos(r11)
        L47d:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r3 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r3 == 0) goto L488
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L489
        L488:
            r11 = r1
        L489:
            if (r11 == 0) goto L48f
            long r4 = r11.getAssetAdamId()
        L48f:
            r0.setAssetAdamId(r4)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r3 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r3 == 0) goto L49d
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L49e
        L49d:
            r11 = r1
        L49e:
            if (r11 == 0) goto L4a5
            java.lang.String r11 = r11.getPositionUUID()
            goto L4a6
        L4a5:
            r11 = r1
        L4a6:
            r0.setPositionUUID(r11)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r10.getLibraryAttributes()
            boolean r3 = r11 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r3 == 0) goto L4b4
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r11 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r11
            goto L4b5
        L4b4:
            r11 = r1
        L4b5:
            if (r11 == 0) goto L4bb
            java.lang.String r1 = r11.getItemUUID()
        L4bb:
            r0.setItemUUID(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r10.getAttributes()
            if (r11 == 0) goto L4c8
            boolean r2 = r11.getHasSparkle()
        L4c8:
            r0.setSparkle(r2)
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.getParentEntity()
            if (r10 == 0) goto L4e4
            com.apple.android.music.mediaapi.models.internals.Attributes r10 = r10.getAttributes()
            if (r10 == 0) goto L4e4
            java.lang.Boolean r10 = r10.isCompilation()
            if (r10 == 0) goto L4e4
            boolean r10 = r10.booleanValue()
            r0.setIsParentCompilation(r10)
        L4e4:
            r0.getTitle()
            r0.getId()
            r0.getCollectionId()
            r0.getContainerId()
            r0.getComposerName()
            r0.getMovementNumber()
            r0.getCloudLibraryUniversalId()
            return r0
    }
}
