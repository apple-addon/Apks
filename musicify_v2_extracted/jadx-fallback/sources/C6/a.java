package C6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static java.util.Date a(long r2) {
            r0 = 978307200(0x3a4fc880, double:4.833479786E-315)
            long r2 = r2 + r0
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            java.util.Date r0 = new java.util.Date
            r0.<init>(r2)
            return r0
    }

    public static com.apple.android.music.model.Album b(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r13) throws A6.b {
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r13.get()
            if (r0 == 0) goto L309
            com.apple.android.music.model.Album r0 = new com.apple.android.music.model.Album
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 2
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPersistentId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L37
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L37
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setArtistName(r2)
            r1.deallocate()
        L37:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 801(0x321, float:1.122E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            java.lang.String r2 = ""
            if (r1 == 0) goto L5a
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            if (r3 == 0) goto L5a
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            java.lang.String r3 = r3.toString()
            r0.setNonRepresentativeAlbumTitle(r3)
            r1.deallocate()
            goto L5b
        L5a:
            r3 = r2
        L5b:
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 == 0) goto L7c
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r4 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r1.get()
            if (r4 == 0) goto L7c
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            java.lang.String r3 = r3.toString()
            r1.deallocate()
        L7c:
            r0.setTitle(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r3 = 204(0xcc, float:2.86E-43)
            int r1 = r1.get32BitNumericProperty(r3)
            r0.setItemCount(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r4 = 206(0xce, float:2.89E-43)
            int r1 = r1.get32BitNumericProperty(r4)
            r0.setDownloadedItemCount(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            int r1 = r1.downloadState()
            B6.f$a r4 = B6.f.a.DOWNLOADED
            int r4 = r4.e()
            r5 = 0
            r6 = 1
            if (r1 != r4) goto Lad
            r1 = r6
            goto Lae
        Lad:
            r1 = r5
        Lae:
            r0.setDownloaded(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            int r1 = r1.downloadState()
            B6.f$a r4 = B6.f.a.DOWNLOADING
            int r4 = r4.e()
            if (r1 != r4) goto Lc3
            r1 = r6
            goto Lc4
        Lc3:
            r1 = r5
        Lc4:
            r0.setDownloading(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            int r1 = r1.likeState()
            r0.setLikeState(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r4 = 804(0x324, float:1.127E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            r7 = 0
            if (r1 == 0) goto Lfd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r1.get()
            if (r4 == 0) goto Lfd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r1.get()
            long r9 = r4.getLength()
            int r4 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r4 <= 0) goto Lfd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r1.deallocate()
        Lfd:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            int r1 = r1.get32BitNumericProperty(r3)
            if (r1 <= 0) goto L109
            r1 = r6
            goto L10a
        L109:
            r1 = r5
        L10a:
            r0.setInLibrary(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            long r9 = r1.get64BitNumericProperty(r5)
            java.lang.String r1 = java.lang.String.valueOf(r9)
            r0.setId(r1)
            r0.setCloudId(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 8
            long r9 = r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            long r11 = r1.get64BitNumericProperty(r2)
            int r1 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r1 == 0) goto L13c
            java.util.Date r1 = a(r9)
            r0.setReleaseDate(r1)
        L13c:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r4 = 201(0xc9, float:2.82E-43)
            int r1 = r1.get32BitNumericProperty(r4)
            r0.setReleaseYear(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r4 = 3
            long r7 = r1.get64BitNumericProperty(r4)
            r0.setArtistPersistentId(r7)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r4 = 402(0x192, float:5.63E-43)
            boolean r1 = r1.getBooleanProperty(r4)
            r1 = r1 ^ r6
            r0.setHasPrimaryArtist(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            boolean r1 = r1.getBooleanProperty(r4)
            r4 = 5
            if (r1 == 0) goto L171
            r0.setContentType(r4)
        L171:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r7 = 202(0xca, float:2.83E-43)
            int r1 = r1.get32BitNumericProperty(r7)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r7 = r13.get()
            int r3 = r7.get32BitNumericProperty(r3)
            r7 = 6
            if (r1 != r2) goto L187
            goto L19c
        L187:
            r2 = 1032(0x408, float:1.446E-42)
            if (r1 != r2) goto L18f
            if (r3 != r6) goto L19c
            r5 = r6
            goto L19c
        L18f:
            r2 = 512(0x200, float:7.17E-43)
            if (r1 != r2) goto L195
            r5 = r4
            goto L19c
        L195:
            r2 = 2048(0x800, float:2.87E-42)
            if (r1 != r2) goto L19b
            r5 = 4
            goto L19c
        L19b:
            r5 = r7
        L19c:
            r0.setAlbumMediaType(r5)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            long r1 = r1.get64BitNumericProperty(r6)
            r0.setRepresentativeItemPersistentID(r1)
            r0.setStrictLibraryInstance(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 803(0x323, float:1.125E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L1cd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L1cd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setGenreName(r2)
            r1.deallocate()
        L1cd:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 9
            long r1 = r1.get64BitNumericProperty(r2)
            r5 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r5
            r0.setFileSize(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 806(0x326, float:1.13E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            java.lang.String r1 = m(r1)
            if (r1 == 0) goto L1f2
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r0.setArtworkToken(r2, r1)
        L1f2:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 807(0x327, float:1.131E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            java.lang.String r1 = m(r1)
            if (r1 == 0) goto L207
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.MOTION
            r0.setArtworkToken(r2, r1)
        L207:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 808(0x328, float:1.132E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            java.lang.String r1 = m(r1)
            if (r1 == 0) goto L21c
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            r0.setArtworkToken(r2, r1)
        L21c:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 809(0x329, float:1.134E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            java.lang.String r1 = m(r1)
            if (r1 == 0) goto L231
            com.apple.android.music.model.ArtworkVariantType r2 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            r0.setArtworkToken(r2, r1)
        L231:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 211(0xd3, float:2.96E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setAudioTraits(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 411(0x19b, float:5.76E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setIsMasteredForItunes(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 13
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setReportingAdamId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 207(0xcf, float:2.9E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setAvailableItemCount(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            long r1 = r1.get64BitNumericProperty(r4)
            java.util.Date r1 = a(r1)
            r0.setLatestItemDateAdded(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            long r1 = r1.get64BitNumericProperty(r7)
            java.util.Date r1 = a(r1)
            r0.setLatestItemDateDownloaded(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 7
            long r1 = r1.get64BitNumericProperty(r2)
            java.util.Date r1 = a(r1)
            r0.setLatestItemDatePlayed(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 10
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setItemPlayCount(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 208(0xd0, float:2.91E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setPinAction(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 600(0x258, float:8.41E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            r0.setArtworkVariantsInfo(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 403(0x193, float:5.65E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setPrerelease(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 404(0x194, float:5.66E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setCountdownEnabled(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 209(0xd1, float:2.93E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setAlbumType(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 11
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setExpectedReleaseDate(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r13.get()
            r2 = 601(0x259, float:8.42E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            r0.setChannelId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r13 = r13.get()
            r1 = 405(0x195, float:5.68E-43)
            boolean r13 = r13.getBooleanProperty(r1)
            r0.setIsFollowed(r13)
            return r0
        L309:
            A6.b r13 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVAlbum shared_ptr"
            r13.<init>(r1, r0)
            throw r13
    }

    public static com.apple.android.music.model.ArtistCollectionItem c(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r18) throws A6.b {
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            if (r0 == 0) goto L155
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            r1 = 0
            long r0 = r0.get64BitNumericProperty(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r18.get()
            r3 = 1
            long r4 = r2.get64BitNumericProperty(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r18.get()
            r6 = 2
            long r6 = r2.get64BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r18.get()
            r8 = 3
            long r8 = r2.get64BitNumericProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r18.get()
            r10 = 4
            long r10 = r2.get64BitNumericProperty(r10)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r18.get()
            r12 = 5
            long r12 = r2.get64BitNumericProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r18.get()
            r14 = 200(0xc8, float:2.8E-43)
            int r2 = r2.get32BitNumericProperty(r14)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r14 = r18.get()
            r15 = 205(0xcd, float:2.87E-43)
            int r14 = r14.get32BitNumericProperty(r15)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r18.get()
            r3 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r15.getDataProperty(r3)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r3.get()
            if (r3 == 0) goto L68
            java.lang.String r15 = r3.toString()
            r3.deallocate()
            goto L6a
        L68:
            java.lang.String r15 = ""
        L6a:
            com.apple.android.music.model.ArtistCollectionItem r3 = new com.apple.android.music.model.ArtistCollectionItem
            r3.<init>()
            r16 = r0
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            r1 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r0 = r0.getDataProperty(r1)
            java.lang.String r0 = m(r0)
            if (r0 == 0) goto L86
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r3.setArtworkToken(r1, r0)
        L86:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            r1 = 804(0x324, float:1.127E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r0 = r0.getDataProperty(r1)
            java.lang.String r0 = m(r0)
            if (r0 == 0) goto L9b
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.MOTION
            r3.setArtworkToken(r1, r0)
        L9b:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            r1 = 805(0x325, float:1.128E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r0 = r0.getDataProperty(r1)
            java.lang.String r0 = m(r0)
            if (r0 == 0) goto Lb0
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            r3.setArtworkToken(r1, r0)
        Lb0:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            r1 = 806(0x326, float:1.13E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r0 = r0.getDataProperty(r1)
            java.lang.String r0 = m(r0)
            if (r0 == 0) goto Lc5
            com.apple.android.music.model.ArtworkVariantType r1 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            r3.setArtworkToken(r1, r0)
        Lc5:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            long r0 = r0.persistentID()
            r3.setPersistentId(r0)
            r3.setArtistName(r15)
            java.lang.String r0 = java.lang.String.valueOf(r16)
            r3.setId(r0)
            r0 = 1
            r3.setInLibrary(r0)
            r0 = 1000(0x3e8, double:4.94E-321)
            long r4 = r4 * r0
            r3.setFileSize(r4)
            r3.setItemCount(r2)
            r3.setLibraryItemCount(r14)
            java.util.Date r0 = a(r6)
            r3.setLatestItemDateAdded(r0)
            java.util.Date r0 = a(r8)
            r3.setLatestItemDateDownloaded(r0)
            java.util.Date r0 = a(r10)
            r3.setLatestItemDatePlayed(r0)
            r3.setItemPlayCount(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            r1 = 803(0x323, float:1.125E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r0 = r0.getDataProperty(r1)
            if (r0 == 0) goto L120
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r0.get()
            if (r1 == 0) goto L120
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r0.get()
            java.lang.String r1 = r1.toString()
            r0.deallocate()
            goto L121
        L120:
            r1 = 0
        L121:
            r3.setCloudId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            r1 = 6
            long r0 = r0.get64BitNumericProperty(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r18.get()
            r4 = 203(0xcb, float:2.84E-43)
            int r2 = r2.get32BitNumericProperty(r4)
            r3.setFavoriteState(r2)
            r4 = 0
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L147
            java.util.Date r0 = a(r0)
            r3.setDateFavorited(r0)
        L147:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r18.get()
            r1 = 204(0xcc, float:2.86E-43)
            int r0 = r0.get32BitNumericProperty(r1)
            r3.setPinAction(r0)
            return r3
        L155:
            A6.b r0 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r1.<init>(r2)
            java.lang.String r2 = "ERROR Invalid SVArtist shared_ptr"
            r0.<init>(r2, r1)
            throw r0
    }

    public static com.apple.android.music.model.Collaborator d(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r3) throws A6.b {
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r3.get()
            if (r0 == 0) goto Ldc
            com.apple.android.music.model.Collaborator r0 = new com.apple.android.music.model.Collaborator
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            long r1 = r1.persistentID()
            r0.setPersistentID(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 0
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPlaylistPersistentID(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 1
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPlaylistStoreCloudID(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 2
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPersonPersistentID(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 100
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setRole(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 200(0xc8, float:2.8E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setDaapLightProfile(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L74
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L74
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setSocialProfileId(r2)
            r1.deallocate()
        L74:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 801(0x321, float:1.122E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L94
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L94
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setHandle(r2)
            r1.deallocate()
        L94:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto Lb4
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto Lb4
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setName(r2)
            r1.deallocate()
        Lb4:
            com.apple.android.music.model.Artwork r1 = new com.apple.android.music.model.Artwork
            r1.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r3.get()
            r2 = 803(0x323, float:1.125E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r3.getDataProperty(r2)
            if (r3 == 0) goto Ld8
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r3.get()
            if (r2 == 0) goto Ld8
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r3.get()
            java.lang.String r2 = r2.toString()
            r1.url = r2
            r3.deallocate()
        Ld8:
            r0.setArtwork(r1)
            return r0
        Ldc:
            A6.b r3 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVCollaborator"
            r3.<init>(r1, r0)
            throw r3
    }

    public static com.apple.android.music.model.Composer e(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r3) throws A6.b {
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r3.get()
            if (r0 == 0) goto L3d
            com.apple.android.music.model.Composer r0 = new com.apple.android.music.model.Composer
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            long r1 = r1.persistentID()
            r0.setPersistentId(r1)
            r1 = 1
            r0.setInLibrary(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r3.get()
            r1 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r3.getDataProperty(r1)
            if (r3 == 0) goto L38
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            if (r1 == 0) goto L38
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            java.lang.String r1 = r1.toString()
            r3.deallocate()
            goto L39
        L38:
            r1 = 0
        L39:
            r0.setTitle(r1)
            return r0
        L3d:
            A6.b r3 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVComposer"
            r3.<init>(r1, r0)
            throw r3
    }

    public static com.apple.android.music.model.Genre f(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r3) throws A6.b {
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r3.get()
            if (r0 == 0) goto L37
            com.apple.android.music.model.Genre r0 = new com.apple.android.music.model.Genre
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            long r1 = r1.persistentID()
            r0.setPersistentId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r3.get()
            r1 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r3.getDataProperty(r1)
            if (r3 == 0) goto L36
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            if (r1 == 0) goto L36
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            java.lang.String r1 = r1.toString()
            r0.setLabel(r1)
            r3.deallocate()
        L36:
            return r0
        L37:
            A6.b r3 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVGenre"
            r3.<init>(r1, r0)
            throw r3
    }

    public static com.apple.android.music.model.BasePlaybackItem g(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r3) throws A6.b {
            if (r3 == 0) goto L5d
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r3.get()
            if (r0 == 0) goto L5d
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r3.get()
            r1 = 206(0xce, float:2.89E-43)
            int r0 = r0.get32BitNumericProperty(r1)
            r1 = 8
            if (r0 != r1) goto L1f
            com.apple.android.music.model.Song r1 = new com.apple.android.music.model.Song
            r1.<init>()
            n(r1, r3)
            goto L47
        L1f:
            r1 = 1032(0x408, float:1.446E-42)
            if (r0 != r1) goto L2c
            com.apple.android.music.model.MusicVideo r1 = new com.apple.android.music.model.MusicVideo
            r1.<init>()
            n(r1, r3)
            goto L47
        L2c:
            r1 = 512(0x200, float:7.17E-43)
            if (r0 != r1) goto L39
            com.apple.android.music.model.TvEpisode r1 = new com.apple.android.music.model.TvEpisode
            r1.<init>()
            n(r1, r3)
            goto L47
        L39:
            r1 = 2048(0x800, float:2.87E-42)
            if (r0 != r1) goto L46
            com.apple.android.music.model.Movie r1 = new com.apple.android.music.model.Movie
            r1.<init>()
            n(r1, r3)
            goto L47
        L46:
            r1 = 0
        L47:
            if (r1 == 0) goto L4a
            return r1
        L4a:
            A6.b r3 = new A6.b
            java.lang.String r1 = "ERROR Invalid SVItem mediaType: "
            java.lang.String r0 = F9.c.a(r0, r1)
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r1.<init>(r2)
            r3.<init>(r0, r1)
            throw r3
        L5d:
            A6.b r3 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVItem shared_ptr"
            r3.<init>(r1, r0)
            throw r3
    }

    public static com.apple.android.music.model.SocialProfile h(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r6) throws A6.b {
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r6.get()
            if (r0 == 0) goto L97
            com.apple.android.music.model.SocialProfile r0 = new com.apple.android.music.model.SocialProfile
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r6.get()
            r2 = 801(0x321, float:1.122E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r6.get()
            r3 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r2 = r2.getDataProperty(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r6.get()
            r4 = 803(0x323, float:1.125E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r3.getDataProperty(r4)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r4 = r6.get()
            r5 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r4 = r4.getDataProperty(r5)
            if (r1 == 0) goto L49
            com.apple.android.mediaservices.javanative.common.Data$DataNative r5 = r1.get()
            if (r5 == 0) goto L49
            com.apple.android.mediaservices.javanative.common.Data$DataNative r5 = r1.get()
            java.lang.String r5 = r5.toString()
            r0.setHandle(r5)
            r1.deallocate()
        L49:
            if (r2 == 0) goto L5f
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r2.get()
            if (r1 == 0) goto L5f
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r2.get()
            java.lang.String r1 = r1.toString()
            r0.setId(r1)
            r2.deallocate()
        L5f:
            if (r3 == 0) goto L75
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            if (r1 == 0) goto L75
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            java.lang.String r1 = r1.toString()
            r0.setImageUrl(r1)
            r3.deallocate()
        L75:
            if (r4 == 0) goto L8b
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r4.get()
            if (r1 == 0) goto L8b
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r4.get()
            java.lang.String r1 = r1.toString()
            r0.setTitle(r1)
            r4.deallocate()
        L8b:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r6 = r6.get()
            long r1 = r6.persistentID()
            r0.setPersistentId(r1)
            return r0
        L97:
            A6.b r6 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVPerson"
            r6.<init>(r1, r0)
            throw r6
    }

    public static com.apple.android.music.model.Playlist i(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r42) throws A6.b {
            r1 = 4
            r2 = 0
            r3 = 2
            r4 = 1
            r5 = 6
            r6 = 3
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r7 = r42.get()
            if (r7 == 0) goto L42a
            com.apple.android.music.model.Playlist r7 = new com.apple.android.music.model.Playlist
            r7.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r8 = r42.get()
            long r8 = r8.persistentID()
            r7.setPersistentId(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r8 = r42.get()
            r9 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r8 = r8.getDataProperty(r9)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r8 = r8.get()
            if (r8 == 0) goto L34
            java.lang.String r10 = r8.toString()
            r8.deallocate()
            goto L35
        L34:
            r10 = 0
        L35:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r8 = r42.get()
            long r11 = r8.get64BitNumericProperty(r6)
            r13 = 0
            int r6 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r6 == 0) goto L4a
            java.util.Date r6 = a(r11)
            r7.setLastDatePlayed(r6)
        L4a:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r6 = r42.get()
            long r11 = r6.get64BitNumericProperty(r5)
            int r6 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r6 == 0) goto L59
            r7.setPlayCount(r11)
        L59:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r6 = r42.get()
            long r11 = r6.get64BitNumericProperty(r4)
            int r6 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r6 == 0) goto L6c
            java.util.Date r6 = a(r11)
            r7.setDateCreated(r6)
        L6c:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r6 = r42.get()
            long r15 = r6.get64BitNumericProperty(r3)
            int r3 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r3 == 0) goto L7f
            java.util.Date r3 = a(r15)
            r7.setLastModifiedDate(r3)
        L7f:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r42.get()
            r6 = 803(0x323, float:1.125E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r3.getDataProperty(r6)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r3.get()
            if (r3 == 0) goto L97
            java.lang.String r6 = r3.toString()
            r3.deallocate()
            goto L98
        L97:
            r6 = 0
        L98:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r42.get()
            r8 = 400(0x190, float:5.6E-43)
            boolean r3 = r3.getBooleanProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r8 = r42.get()
            r9 = 401(0x191, float:5.62E-43)
            boolean r8 = r8.getBooleanProperty(r9)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r9 = r42.get()
            long r17 = r9.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r9 = r42.get()
            r19 = r13
            long r13 = r9.get64BitNumericProperty(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r42.get()
            r9 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r9)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r1.get()
            if (r1 == 0) goto Ld6
            java.lang.String r9 = r1.toString()
            r1.deallocate()
            goto Ld7
        Ld6:
            r9 = 0
        Ld7:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r42.get()
            r2 = 801(0x321, float:1.122E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L100
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L100
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            long r21 = r2.getLength()
            int r2 = (r21 > r19 ? 1 : (r21 == r19 ? 0 : -1))
            if (r2 <= 0) goto L100
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r9 = r2.toString()
            r1.deallocate()
        L100:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r42.get()
            r2 = 600(0x258, float:8.41E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r42.get()
            r4 = 402(0x192, float:5.63E-43)
            boolean r2 = r2.getBooleanProperty(r4)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r4 = r42.get()
            r5 = 403(0x193, float:5.65E-43)
            boolean r4 = r4.getBooleanProperty(r5)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r42.get()
            r0 = 413(0x19d, float:5.79E-43)
            boolean r0 = r5.getBooleanProperty(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r42.get()
            r24 = r6
            r6 = 205(0xcd, float:2.87E-43)
            int r5 = r5.get32BitNumericProperty(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r6 = r42.get()
            r25 = r10
            r10 = 7
            r26 = r11
            long r10 = r6.get64BitNumericProperty(r10)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r6 = r42.get()
            r12 = 404(0x194, float:5.66E-43)
            boolean r6 = r6.getBooleanProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r12 = r42.get()
            r28 = r15
            r15 = 408(0x198, float:5.72E-43)
            boolean r12 = r12.getBooleanProperty(r15)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r30 = r10
            r10 = 411(0x19b, float:5.76E-43)
            boolean r10 = r15.getBooleanProperty(r10)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r11 = r42.get()
            r15 = 405(0x195, float:5.68E-43)
            r11.getBooleanProperty(r15)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r11 = r42.get()
            r15 = 200(0xc8, float:2.8E-43)
            r11.get32BitNumericProperty(r15)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r11 = r42.get()
            r15 = 406(0x196, float:5.69E-43)
            boolean r11 = r11.getBooleanProperty(r15)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r15.isShareable()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r16 = r5
            r5 = 601(0x259, float:8.42E-43)
            java.lang.String r5 = r15.getStringProperty(r5)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            int r15 = r15.downloadState()
            B6.f.a.a(r15)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r15.likeState()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r32 = r0
            r0 = 407(0x197, float:5.7E-43)
            boolean r0 = r15.getBooleanProperty(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r33 = r0
            r0 = 409(0x199, float:5.73E-43)
            boolean r0 = r15.getBooleanProperty(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r34 = r10
            r10 = 602(0x25a, float:8.44E-43)
            java.lang.String r10 = r15.getStringProperty(r10)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r35 = r12
            r12 = 5
            r15.get64BitNumericProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r12 = r42.get()
            r15 = 410(0x19a, float:5.75E-43)
            boolean r12 = r12.getBooleanProperty(r15)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r23 = r12
            r12 = 201(0xc9, float:2.82E-43)
            r15.get32BitNumericProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r12 = r42.get()
            r15 = 202(0xca, float:2.83E-43)
            int r12 = r12.get32BitNumericProperty(r15)
            r15 = 6
            int[] r15 = new int[r15]
            r15 = {x043a: FILL_ARRAY_DATA , data: [0, 1, 2, 3, 4, 5} // fill-array
            r22 = r15
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r36 = r12
            r12 = 203(0xcb, float:2.84E-43)
            int r12 = r15.get32BitNumericProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r37 = r12
            r12 = 603(0x25b, float:8.45E-43)
            java.lang.String r12 = r15.getStringProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r38 = r12
            r12 = 412(0x19c, float:5.77E-43)
            boolean r12 = r15.getBooleanProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r39 = r12
            r12 = 604(0x25c, float:8.46E-43)
            java.lang.String r12 = r15.getStringProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r40 = r12
            r12 = 414(0x19e, float:5.8E-43)
            boolean r12 = r15.getBooleanProperty(r12)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r15 = r42.get()
            r41 = r12
            r12 = 805(0x325, float:1.128E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r12 = r15.getDataProperty(r12)
            java.lang.String r12 = m(r12)
            if (r12 == 0) goto L24c
            com.apple.android.music.model.ArtworkVariantType r15 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r7.setArtworkToken(r15, r12)
        L24c:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r12 = r42.get()
            r15 = 807(0x327, float:1.131E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r12 = r12.getDataProperty(r15)
            java.lang.String r12 = m(r12)
            if (r12 == 0) goto L261
            com.apple.android.music.model.ArtworkVariantType r15 = com.apple.android.music.model.ArtworkVariantType.MOTION
            r7.setArtworkToken(r15, r12)
        L261:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r12 = r42.get()
            r15 = 808(0x328, float:1.132E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r12 = r12.getDataProperty(r15)
            java.lang.String r12 = m(r12)
            if (r12 == 0) goto L276
            com.apple.android.music.model.ArtworkVariantType r15 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            r7.setArtworkToken(r15, r12)
        L276:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r12 = r42.get()
            r15 = 809(0x329, float:1.134E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r12 = r12.getDataProperty(r15)
            java.lang.String r12 = m(r12)
            if (r12 == 0) goto L28b
            com.apple.android.music.model.ArtworkVariantType r15 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            r7.setArtworkToken(r15, r12)
        L28b:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r12 = r42.get()
            r15 = 806(0x326, float:1.13E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r12 = r12.getDataProperty(r15)
            if (r12 == 0) goto L2a9
            com.apple.android.mediaservices.javanative.common.Data$DataNative r15 = r12.get()
            if (r15 == 0) goto L2a9
            com.apple.android.mediaservices.javanative.common.Data$DataNative r15 = r12.get()
            java.lang.String r15 = r15.toString()
            r12.deallocate()
            goto L2aa
        L2a9:
            r15 = 0
        L2aa:
            if (r15 == 0) goto L2b5
            com.apple.android.music.model.CoverArtworkRecipe$Companion r12 = com.apple.android.music.model.CoverArtworkRecipe.Companion
            com.apple.android.music.model.CoverArtworkRecipe r12 = r12.createCoverArtworkRecipe(r15)
            r7.setCoverArtworkRecipe(r12)
        L2b5:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r12 = r42.get()
            r15 = 606(0x25e, float:8.49E-43)
            java.lang.String r12 = r12.getStringProperty(r15)
            r7.setArtworkVariantsInfo(r12)
            r7.setCloudLibraryUniversalId(r10)
            r7.setId(r1)
            r7.setGlobalId(r1)
            java.lang.String r1 = r7.getId()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L2e8
            if (r4 != 0) goto L2e1
            if (r34 != 0) goto L2e1
            java.lang.String r1 = java.lang.String.valueOf(r10)
            r7.setId(r1)
            goto L2e8
        L2e1:
            java.lang.String r1 = java.lang.String.valueOf(r17)
            r7.setId(r1)
        L2e8:
            java.lang.String r1 = java.lang.String.valueOf(r17)
            r7.setCloudId(r1)
            if (r25 == 0) goto L2f6
            java.lang.String r10 = r25.trim()
            goto L2f8
        L2f6:
            r10 = r25
        L2f8:
            r7.setTitle(r10)
            if (r24 == 0) goto L30c
            com.apple.android.music.model.Notes r1 = new com.apple.android.music.model.Notes
            r1.<init>()
            java.lang.String r10 = r24.trim()
            r1.setStandardNotes(r10)
            r7.setNotes(r1)
        L30c:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r42.get()
            r10 = 605(0x25d, float:8.48E-43)
            java.lang.String r1 = r1.getStringProperty(r10)
            r7.setCollaborationInviteUrl(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r42.get()
            r10 = 206(0xce, float:2.89E-43)
            int r1 = r1.get32BitNumericProperty(r10)
            r10 = r0
            long r0 = (long) r1
            r7.setCollaborationInviteExpiry(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r42.get()
            r1 = 204(0xcc, float:2.86E-43)
            int r0 = r0.get32BitNumericProperty(r1)
            r7.setCollaborationInviteType(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r42.get()
            r1 = 207(0xcf, float:2.9E-43)
            int r0 = r0.get32BitNumericProperty(r1)
            r7.setPinAction(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r42.get()
            r1 = 8
            long r0 = r0.get64BitNumericProperty(r1)
            int r0 = (int) r0
            r7.setItemCount(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r42.get()
            int r0 = r0.downloadState()
            B6.f$a r1 = B6.f.a.DOWNLOADED
            int r1 = r1.e()
            if (r0 != r1) goto L362
            r0 = 1
            goto L363
        L362:
            r0 = 0
        L363:
            r7.setDownloaded(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r42.get()
            int r0 = r0.downloadState()
            B6.f$a r1 = B6.f.a.DOWNLOADING
            int r1 = r1.e()
            if (r0 != r1) goto L378
            r0 = 1
            goto L379
        L378:
            r0 = 0
        L379:
            r7.setDownloading(r0)
            r7.setCuratorName(r9)
            int r0 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r0 != 0) goto L388
            if (r33 != 0) goto L386
            goto L388
        L386:
            r0 = 0
            goto L389
        L388:
            r0 = 1
        L389:
            r7.setInLibrary(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r42.get()
            int r0 = r0.likeState()
            r7.setLikeState(r0)
            if (r32 == 0) goto L39d
            r7.setEditable(r6)
            goto L3a7
        L39d:
            if (r6 == 0) goto L3a3
            if (r2 == 0) goto L3a3
            r0 = 1
            goto L3a4
        L3a3:
            r0 = 0
        L3a4:
            r7.setEditable(r0)
        L3a7:
            r7.setSmart(r8)
            r7.setIsFolder(r11)
            r7.setIsSmartGenius(r3)
            r7.setParentPersistentId(r13)
            r7.setOwner(r2)
            r7.setUrl(r5)
            r7.setHasCloudArtwork(r10)
            r0 = 1
            r7.setStrictLibraryInstance(r0)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r42.get()
            boolean r0 = r0.isShareable()
            r7.setShareable(r0)
            r7.setSubscribed(r4)
            r0 = r35
            r7.setSharedPlaylist(r0)
            r0 = r23
            r7.setChart(r0)
            r0 = r38
            r7.setVersionHash(r0)
            r0 = r34
            r7.setIsPublic(r0)
            r0 = r39
            r7.setPersonalMix(r0)
            r0 = r40
            r7.setPersonalMixSortKey(r0)
            r0 = r36
            r7.setSortDescriptor(r0)
            r0 = r37
            r7.setSortOrder(r0)
            r0 = r22
            r7.setAvailableSortDescriptors(r0)
            r0 = r32
            r7.setIsCollaborative(r0)
            r7.setIsCollaborativeInCatalog(r0)
            r0 = r16
            r7.setContainerCollaboratorStatus(r0)
            r0 = r41
            r7.setFavoritesPlaylist(r0)
            r0 = r30
            r7.setNonCollaborativeTracksCount(r0)
            r7.getLikeState()
            r7.getTitle()
            r7.isFavoritesPlaylist()
            java.util.Date r0 = a(r28)
            r0.toString()
            java.util.Date r0 = a(r26)
            r0.toString()
            return r7
        L42a:
            A6.b r0 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r1.<init>(r2)
            java.lang.String r2 = "ERROR Invalid SVPlaylist"
            r0.<init>(r2, r1)
            throw r0
    }

    public static com.apple.android.music.model.Reaction j(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r3) throws A6.b {
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r3.get()
            if (r0 == 0) goto Lc7
            com.apple.android.music.model.Reaction r0 = new com.apple.android.music.model.Reaction
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            long r1 = r1.persistentID()
            r0.setPersistentID(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 0
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPlaylistItemPersistentID(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 1
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPersonPersistentID(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 2
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setReactionDate(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 3
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPlaylistPersistentID(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 100
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L66
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L66
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setReaction(r2)
            r1.deallocate()
        L66:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 101(0x65, float:1.42E-43)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L86
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L86
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setPersonName(r2)
            r1.deallocate()
        L86:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r3.get()
            r2 = 102(0x66, float:1.43E-43)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto La6
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto La6
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setPersonCloudIdentifier(r2)
            r1.deallocate()
        La6:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r3.get()
            r1 = 103(0x67, float:1.44E-43)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r3.getDataProperty(r1)
            if (r3 == 0) goto Lc6
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            if (r1 == 0) goto Lc6
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r3.get()
            java.lang.String r1 = r1.toString()
            r0.setPersonArtworkURL(r1)
            r3.deallocate()
        Lc6:
            return r0
        Lc7:
            A6.b r3 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVReaction"
            r3.<init>(r1, r0)
            throw r3
    }

    public static com.apple.android.music.model.TvSeason k(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r10) throws A6.b {
            if (r10 == 0) goto L14b
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r10.get()
            if (r0 == 0) goto L14b
            com.apple.android.music.model.TvSeason r0 = new com.apple.android.music.model.TvSeason
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            long r1 = r1.persistentID()
            r0.setPersistentId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L38
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L38
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setArtistName(r2)
            r1.deallocate()
        L38:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 801(0x321, float:1.122E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L7b
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L7b
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto L75
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r10.get()
            r4 = 802(0x322, float:1.124E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r3 = r3.getDataProperty(r4)
            if (r3 == 0) goto L75
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r3.get()
            if (r4 == 0) goto L75
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r3.get()
            java.lang.String r2 = r2.toString()
            r3.deallocate()
        L75:
            r0.setTitle(r2)
            r1.deallocate()
        L7b:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r2 = 204(0xcc, float:2.86E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setItemCount(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            int r1 = r1.downloadState()
            B6.f$a r3 = B6.f.a.DOWNLOADED
            int r3 = r3.e()
            r4 = 0
            r5 = 1
            if (r1 != r3) goto L9c
            r1 = r5
            goto L9d
        L9c:
            r1 = r4
        L9d:
            r0.setDownloaded(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            int r1 = r1.downloadState()
            B6.f$a r3 = B6.f.a.DOWNLOADING
            int r3 = r3.e()
            if (r1 != r3) goto Lb2
            r1 = r5
            goto Lb3
        Lb2:
            r1 = r4
        Lb3:
            r0.setDownloading(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            int r1 = r1.likeState()
            r0.setLikeState(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            r3 = 804(0x324, float:1.127E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r3)
            if (r1 == 0) goto Led
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            if (r3 == 0) goto Led
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            long r6 = r3.getLength()
            r8 = 0
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 <= 0) goto Led
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            java.lang.String r3 = r3.toString()
            r1.deallocate()
            goto Lef
        Led:
            java.lang.String r3 = ""
        Lef:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            int r1 = r1.get32BitNumericProperty(r2)
            if (r1 <= 0) goto Lfb
            r1 = r5
            goto Lfc
        Lfb:
            r1 = r4
        Lfc:
            r0.setInLibrary(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            long r1 = r1.get64BitNumericProperty(r4)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.setId(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            r1 = r1 ^ r5
            r0.setInLibrary(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r10.get()
            long r1 = r1.get64BitNumericProperty(r4)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.setId(r1)
            java.util.Date r1 = new java.util.Date
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r2 = r10.get()
            r3 = 8
            long r2 = r2.get64BitNumericProperty(r3)
            r1.<init>(r2)
            r0.setReleaseDate(r1)
            r0.setStrictLibraryInstance(r5)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r10 = r10.get()
            r1 = 9
            long r1 = r10.get64BitNumericProperty(r1)
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            r0.setFileSize(r1)
            return r0
        L14b:
            A6.b r10 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVAlbum shared_ptr"
            r10.<init>(r1, r0)
            throw r10
    }

    public static com.apple.android.music.model.Show l(com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r9) throws A6.b {
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r0 = r9.get()
            if (r0 == 0) goto L63
            com.apple.android.music.model.Show r0 = new com.apple.android.music.model.Show
            r0.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            long r1 = r1.persistentID()
            r0.setPersistentId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r9.get()
            r2 = 0
            long r1 = r1.get64BitNumericProperty(r2)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r9.get()
            r4 = 2
            long r3 = r3.get64BitNumericProperty(r4)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r9.get()
            r6 = 1
            long r7 = r5.get64BitNumericProperty(r6)
            int r5 = (int) r7
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r9 = r9.get()
            r7 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r9 = r9.getDataProperty(r7)
            com.apple.android.mediaservices.javanative.common.Data$DataNative r9 = r9.get()
            if (r9 == 0) goto L4a
            java.lang.String r7 = r9.toString()
            r9.deallocate()
            goto L4c
        L4a:
            java.lang.String r7 = ""
        L4c:
            r0.setArtistName(r7)
            java.lang.String r9 = java.lang.String.valueOf(r1)
            r0.setId(r9)
            r0.setItemCount(r5)
            r0.setInLibrary(r6)
            r1 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r1
            r0.setFileSize(r3)
            return r0
        L63:
            A6.b r9 = new A6.b
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r1 = com.apple.android.medialibrary.results.SVMediaError.a.InvalidEntity
            r0.<init>(r1)
            java.lang.String r1 = "ERROR Invalid SVItemArtist shared_ptr"
            r9.<init>(r1, r0)
            throw r9
    }

    public static java.lang.String m(com.apple.android.mediaservices.javanative.common.Data.DataPtr r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            com.apple.android.mediaservices.javanative.common.Data$DataNative r1 = r2.get()     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto Le
            r2.deallocate()
            return r0
        Le:
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L16
            r2.deallocate()
            return r0
        L16:
            r0 = move-exception
            r2.deallocate()
            throw r0
    }

    public static void n(com.apple.android.music.model.BasePlaybackItem r21, com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative.SVEntitySRef r22) {
            r0 = r21
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            long r1 = r1.persistentID()
            r0.setPersistentId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 4
            long r3 = r1.get64BitNumericProperty(r2)
            r0.setCollectionPersistentId(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r3 = 200(0xc8, float:2.8E-43)
            int r1 = r1.get32BitNumericProperty(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r22.get()
            r4 = 1
            long r5 = r3.get64BitNumericProperty(r4)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r22.get()
            r7 = 0
            long r8 = r3.get64BitNumericProperty(r7)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r22.get()
            r10 = 2
            long r11 = r3.get64BitNumericProperty(r10)
            r13 = 0
            r3 = 3
            if (r1 == 0) goto L62
            if (r1 == r4) goto L5a
            if (r1 == r10) goto L52
            if (r1 == r3) goto L4a
            goto L84
        L4a:
            java.lang.String r8 = java.lang.String.valueOf(r5)
            r0.setId(r8)
            goto L84
        L52:
            java.lang.String r8 = java.lang.String.valueOf(r11)
            r0.setId(r8)
            goto L84
        L5a:
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r0.setId(r8)
            goto L84
        L62:
            int r1 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r1 == 0) goto L6f
            java.lang.String r1 = java.lang.String.valueOf(r11)
            r0.setId(r1)
            r1 = r10
            goto L84
        L6f:
            int r1 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r1 == 0) goto L7c
            java.lang.String r1 = java.lang.String.valueOf(r8)
            r0.setId(r1)
            r1 = r4
            goto L84
        L7c:
            java.lang.String r1 = java.lang.String.valueOf(r5)
            r0.setId(r1)
            r1 = r3
        L84:
            int r8 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r8 == 0) goto L8f
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r0.setSubscriptionStoreId(r5)
        L8f:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r5 = r22.get()
            r6 = 1000(0x3e8, float:1.401E-42)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntitySRef r5 = r5.getEntity(r6)
            r6 = 802(0x322, float:1.124E-42)
            r8 = 803(0x323, float:1.125E-42)
            r9 = 800(0x320, float:1.121E-42)
            r15 = 801(0x321, float:1.122E-42)
            r16 = 0
            if (r5 == 0) goto L16c
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r17 = r5.get()
            if (r17 == 0) goto L16c
            r17 = r7
            com.apple.android.music.model.SocialProfile r7 = new com.apple.android.music.model.SocialProfile
            r7.<init>()
            r18 = r13
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r13 = r5.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r13 = r13.getDataProperty(r15)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r14 = r5.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r14 = r14.getDataProperty(r9)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r4 = r5.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r4 = r4.getDataProperty(r8)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r10 = r5.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r10 = r10.getDataProperty(r6)
            if (r13 == 0) goto Le7
            com.apple.android.mediaservices.javanative.common.Data$DataNative r20 = r13.get()
            if (r20 == 0) goto Le7
            com.apple.android.mediaservices.javanative.common.Data$DataNative r20 = r13.get()
            java.lang.String r20 = r20.toString()
            r3 = r20
            goto Le9
        Le7:
            r3 = r16
        Le9:
            r7.setHandle(r3)
            if (r14 == 0) goto Lfd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r14.get()
            if (r3 == 0) goto Lfd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r14.get()
            java.lang.String r3 = r3.toString()
            goto Lff
        Lfd:
            r3 = r16
        Lff:
            r7.setId(r3)
            if (r4 == 0) goto L113
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r4.get()
            if (r3 == 0) goto L113
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r4.get()
            java.lang.String r3 = r3.toString()
            goto L115
        L113:
            r3 = r16
        L115:
            r7.setImageUrl(r3)
            if (r10 == 0) goto L129
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r10.get()
            if (r3 == 0) goto L129
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r10.get()
            java.lang.String r3 = r3.toString()
            goto L12b
        L129:
            r3 = r16
        L12b:
            r7.setTitle(r3)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r3 = r5.get()
            long r8 = r3.persistentID()
            r7.setPersistentId(r8)
            r0.addSocialProfile(r7)
            if (r13 == 0) goto L147
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r13.get()
            if (r3 == 0) goto L147
            r13.deallocate()
        L147:
            if (r14 == 0) goto L152
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r14.get()
            if (r3 == 0) goto L152
            r14.deallocate()
        L152:
            if (r4 == 0) goto L15d
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r4.get()
            if (r3 == 0) goto L15d
            r4.deallocate()
        L15d:
            if (r10 == 0) goto L168
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r10.get()
            if (r3 == 0) goto L168
            r10.deallocate()
        L168:
            r5.deallocate()
            goto L170
        L16c:
            r17 = r7
            r18 = r13
        L170:
            r0.setPlaybackEndPointType(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r15)
            if (r1 == 0) goto L191
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            if (r3 == 0) goto L191
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            java.lang.String r3 = r3.toString()
            r0.setTitle(r3)
            r1.deallocate()
        L191:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r3 = 809(0x329, float:1.134E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r3)
            if (r1 == 0) goto L1b1
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            if (r3 == 0) goto L1b1
            com.apple.android.mediaservices.javanative.common.Data$DataNative r3 = r1.get()
            java.lang.String r3 = r3.toString()
            r0.setArtistName(r3)
            r1.deallocate()
        L1b1:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r3 = 404(0x194, float:5.66E-43)
            boolean r1 = r1.getBooleanProperty(r3)
            r0.setExplicit(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r3 = 5
            long r4 = r1.get64BitNumericProperty(r3)
            java.lang.String r1 = java.lang.String.valueOf(r4)
            r0.setCollectionId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setCollectionPersistentId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 800(0x320, float:1.121E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L1f9
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L1f9
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setCollectionName(r2)
            r1.deallocate()
        L1f9:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 401(0x191, float:5.62E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setAvailable(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 212(0xd4, float:2.97E-43)
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setIsArtistUploadedContent(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            int r1 = r1.likeState()
            r0.setLikeState(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 402(0x192, float:5.63E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setInLibrary(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 201(0xc9, float:2.82E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setTrackNumber(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 7
            long r1 = r1.get64BitNumericProperty(r2)
            int r4 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            r5 = 8
            if (r4 != 0) goto L24f
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            long r1 = r1.get64BitNumericProperty(r5)
        L24f:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.setArtistId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 6
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setArtistPersistentId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            int r1 = r1.downloadState()
            B6.f$a r2 = B6.f.a.DOWNLOADED
            int r2 = r2.e()
            if (r1 != r2) goto L274
            r1 = 1
            goto L276
        L274:
            r1 = r17
        L276:
            r0.setDownloaded(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            int r1 = r1.downloadState()
            B6.f$a r2 = B6.f.a.DOWNLOADING
            int r2 = r2.e()
            if (r1 != r2) goto L28b
            r1 = 1
            goto L28d
        L28b:
            r1 = r17
        L28d:
            r0.setDownloading(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 601(0x259, float:8.42E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            r0.setDownloadParams(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 405(0x195, float:5.68E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setReportPlayActivity(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r6)
            if (r1 == 0) goto L2c8
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L2c8
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setDownloadLocation(r2)
            r1.deallocate()
        L2c8:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 407(0x197, float:5.7E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setBookmarkPlayPosition(r1)
            r0.setCloudId(r11)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 408(0x198, float:5.72E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setHasLyrics(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 409(0x199, float:5.73E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setHasCustomLyrics(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 803(0x323, float:1.125E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L312
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L312
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setWorkName(r2)
            r1.deallocate()
        L312:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 804(0x324, float:1.127E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r2)
            if (r1 == 0) goto L332
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            if (r2 == 0) goto L332
            com.apple.android.mediaservices.javanative.common.Data$DataNative r2 = r1.get()
            java.lang.String r2 = r2.toString()
            r0.setMovementName(r2)
            r1.deallocate()
        L332:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 204(0xcc, float:2.86E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setMovementNumber(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 412(0x19c, float:5.77E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setIsVocalAttenuationAllowed(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 3
            long r6 = r1.get64BitNumericProperty(r2)
            r1 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r1
            r0.setPlaybackDuration(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r4 = r22.get()
            r6 = 10
            long r6 = r4.get64BitNumericProperty(r6)
            long r6 = r6 * r1
            r0.setFileSize(r6)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 600(0x258, float:8.41E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            r0.setCloudLibraryUniversalId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 11
            long r1 = r1.get64BitNumericProperty(r2)
            int r1 = (int) r1
            r0.setPositionInPlaylist(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 12
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPlaylistItemPersistentId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 406(0x196, float:5.69E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            if (r1 == 0) goto L3bd
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 805(0x325, float:1.128E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            if (r1 == 0) goto L3bd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r1.get()
            if (r4 == 0) goto L3bd
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r1.get()
            java.lang.String r4 = r4.toString()
            r0.setDescription(r4)
            r1.deallocate()
        L3bd:
            java.lang.String r1 = r0.getWorkName()
            if (r1 == 0) goto L3d0
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 205(0xcd, float:2.87E-43)
            int r1 = r1.get32BitNumericProperty(r4)
            r0.setShowWorkAsDisplayName(r1)
        L3d0:
            int r1 = r0.getContentType()
            r4 = 30
            r6 = 27
            if (r1 == r4) goto L3e0
            int r1 = r0.getContentType()
            if (r1 != r6) goto L405
        L3e0:
            com.apple.android.music.model.ContentRating r1 = new com.apple.android.music.model.ContentRating
            r1.<init>()
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r4 = r22.get()
            r7 = 207(0xcf, float:2.9E-43)
            int r4 = r4.get32BitNumericProperty(r7)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.setValue(r4)
            r0.setContentRating(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 3
            long r7 = r1.get64BitNumericProperty(r4)
            r0.setPlaybackDuration(r7)
        L405:
            int r1 = r0.getContentType()
            r4 = 2
            if (r1 != r4) goto L43b
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 209(0xd1, float:2.93E-43)
            int r1 = r1.get32BitNumericProperty(r4)
            r4 = r0
            com.apple.android.music.model.MusicVideo r4 = (com.apple.android.music.model.MusicVideo) r4
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r4.setReleaseYear(r1)
            java.lang.String r1 = "0"
            java.lang.String r4 = r0.getArtistId()
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L43b
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            long r4 = r1.get64BitNumericProperty(r5)
            java.lang.String r1 = java.lang.String.valueOf(r4)
            r0.setArtistId(r1)
        L43b:
            int r1 = r0.getContentType()
            if (r1 != r6) goto L468
            boolean r1 = r0 instanceof com.apple.android.music.model.TvEpisode
            if (r1 == 0) goto L468
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 808(0x328, float:1.132E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            if (r1 == 0) goto L468
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r1.get()
            if (r4 == 0) goto L468
            r4 = r0
            com.apple.android.music.model.TvEpisode r4 = (com.apple.android.music.model.TvEpisode) r4
            com.apple.android.mediaservices.javanative.common.Data$DataNative r5 = r1.get()
            java.lang.String r5 = r5.toString()
            r4.setEpisodeTypeDisplayName(r5)
            r1.deallocate()
        L468:
            boolean r1 = r0.hasCustomLyrics()
            if (r1 == 0) goto L48e
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 810(0x32a, float:1.135E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            if (r1 == 0) goto L48e
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r1.get()
            if (r4 == 0) goto L48e
            com.apple.android.mediaservices.javanative.common.Data$DataNative r4 = r1.get()
            java.lang.String r4 = r4.toString()
            r0.setCustomLyrics(r4)
            r1.deallocate()
        L48e:
            r1 = 1
            r0.setStrictLibraryInstance(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 812(0x32c, float:1.138E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            java.lang.String r1 = m(r1)
            if (r1 == 0) goto L4a7
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r0.setArtworkToken(r4, r1)
        L4a7:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 813(0x32d, float:1.139E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            java.lang.String r1 = m(r1)
            if (r1 == 0) goto L4bc
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.MOTION
            r0.setArtworkToken(r4, r1)
        L4bc:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 814(0x32e, float:1.14E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            java.lang.String r1 = m(r1)
            if (r1 == 0) goto L4d1
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT
            r0.setArtworkToken(r4, r1)
        L4d1:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r4 = 815(0x32f, float:1.142E-42)
            com.apple.android.mediaservices.javanative.common.Data$DataPtr r1 = r1.getDataProperty(r4)
            java.lang.String r1 = m(r1)
            if (r1 == 0) goto L4e6
            com.apple.android.music.model.ArtworkVariantType r4 = com.apple.android.music.model.ArtworkVariantType.PORTRAIT_MOTION
            r0.setArtworkToken(r4, r1)
        L4e6:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            boolean r1 = r1.getBooleanProperty(r2)
            boolean r2 = r0 instanceof com.apple.android.music.model.Song
            if (r2 == 0) goto L4f8
            r2 = r0
            com.apple.android.music.model.Song r2 = (com.apple.android.music.model.Song) r2
            r2.setShowComposer(r1)
        L4f8:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 211(0xd3, float:2.96E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setAudioTraits(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 410(0x19a, float:5.75E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setPlaylistEditorialSpatial(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 411(0x19b, float:5.76E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setIsMasteredForItunes(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 13
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setReportingAdamId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 213(0xd5, float:2.98E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setCachedAudioTraits(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 214(0xd6, float:3.0E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setDownloadedAudioTrait(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 14
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setPlayCount(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 15
            long r1 = r1.get64BitNumericProperty(r2)
            java.util.Date r1 = a(r1)
            r0.setDatePlayed(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 16
            long r1 = r1.get64BitNumericProperty(r2)
            java.util.Date r1 = a(r1)
            r0.setDateDownloaded(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 17
            long r1 = r1.get64BitNumericProperty(r2)
            java.util.Date r1 = a(r1)
            r0.setDateAdded(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 602(0x25a, float:8.44E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            if (r1 == 0) goto L5b4
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L5b4
            java.lang.String r2 = ","
            java.lang.String[] r1 = r1.split(r2)
            int r2 = r1.length
            if (r2 == r3) goto L5a3
            r1 = r16
        L5a3:
            if (r1 == 0) goto L5b4
            r2 = r1[r17]
            r0.setArtworkBGColor(r2)
            r2 = 1
            java.lang.Object[] r1 = java.util.Arrays.copyOfRange(r1, r2, r3)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.setArtworkJoeColors(r1)
        L5b4:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 413(0x19d, float:5.79E-43)
            boolean r1 = r1.getBooleanProperty(r2)
            r0.setIsFromCollaborativeContainer(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 215(0xd7, float:3.01E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setContainerCollaboratorStatus(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 18
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setAssetAdamId(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 19
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setReactionCount(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 604(0x25c, float:8.46E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            if (r1 == 0) goto L5fd
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L5fd
            r0.setItemUUID(r1)
        L5fd:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 603(0x25b, float:8.45E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            if (r1 == 0) goto L612
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L612
            r0.setPositionUUID(r1)
        L612:
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 216(0xd8, float:3.03E-43)
            int r1 = r1.get32BitNumericProperty(r2)
            r0.setPinAction(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 605(0x25d, float:8.48E-43)
            java.lang.String r1 = r1.getStringProperty(r2)
            r0.setOfflineLyricsFilePath(r1)
            com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVEntityNative$SVEntityNativeInstance r1 = r22.get()
            r2 = 20
            long r1 = r1.get64BitNumericProperty(r2)
            r0.setOfflineLyricsExpirationDateMillis(r1)
            return
    }
}
