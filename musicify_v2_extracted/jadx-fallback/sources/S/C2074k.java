package S;

/* JADX INFO: renamed from: S.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2074k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18792a;

    public /* synthetic */ C2074k(int r1) {
            r0 = this;
            r0.f18792a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C2074k(com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r1) {
            r0 = this;
            r1 = 4
            r0.f18792a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f18792a
            switch(r1) {
                case 0: goto L3e3;
                case 1: goto L3d3;
                case 2: goto L3c9;
                case 3: goto L3b6;
                case 4: goto L3a4;
                case 5: goto L39d;
                case 6: goto L396;
                default: goto L5;
            }
        L5:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L38a
            int r1 = r2.hashCode()
            switch(r1) {
                case -2135265887: goto L37b;
                case -2087953367: goto L36c;
                case -1865828127: goto L35d;
                case -1502664966: goto L34e;
                case -1482357808: goto L33f;
                case -1458090724: goto L330;
                case -1437067983: goto L321;
                case -1415163932: goto L312;
                case -1399757997: goto L302;
                case -1359717200: goto L2f2;
                case -1286343797: goto L2e2;
                case -1259552898: goto L2d2;
                case -1249499312: goto L2c2;
                case -1165443222: goto L2b2;
                case -1087772684: goto L2a2;
                case -1061535323: goto L292;
                case -1026748071: goto L282;
                case -948486645: goto L272;
                case -820059164: goto L262;
                case -732362228: goto L252;
                case -586428126: goto L242;
                case -583017843: goto L232;
                case -575317147: goto L222;
                case -509653064: goto L212;
                case -70735677: goto L202;
                case -13557174: goto L1f2;
                case 84008246: goto L1e2;
                case 108698360: goto L1d2;
                case 109620734: goto L1c2;
                case 113318786: goto L1b2;
                case 167659474: goto L1a2;
                case 229296317: goto L192;
                case 302661488: goto L182;
                case 347565011: goto L172;
                case 421060587: goto L162;
                case 503217894: goto L152;
                case 560150429: goto L142;
                case 582283837: goto L132;
                case 597107795: goto L122;
                case 647670842: goto L112;
                case 672642048: goto L102;
                case 711152982: goto Lf2;
                case 732532005: goto Le2;
                case 902582863: goto Ld2;
                case 966364984: goto Lc2;
                case 1178232240: goto Lb2;
                case 1197397186: goto La2;
                case 1249845415: goto L92;
                case 1267016031: goto L82;
                case 1318331839: goto L72;
                case 1404907116: goto L62;
                case 1424435796: goto L52;
                case 1685065979: goto L42;
                case 1760365299: goto L32;
                case 2048605165: goto L22;
                case 2102215111: goto L12;
                default: goto L10;
            }
        L10:
            goto L38a
        L12:
            java.lang.String r1 = "canvas-shelves-text"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.CanvasShelvesText$Companion r1 = com.apple.android.music.mediaapi.models.CanvasShelvesText.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L22:
            java.lang.String r1 = "activities"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Activity$Companion r1 = com.apple.android.music.mediaapi.models.Activity.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L32:
            java.lang.String r1 = "audio-analysis"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.AudioAnalysis$Companion r1 = com.apple.android.music.mediaapi.models.AudioAnalysis.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L42:
            java.lang.String r1 = "record-labels"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.RecordLabel$Companion r1 = com.apple.android.music.mediaapi.models.RecordLabel.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L52:
            java.lang.String r1 = "music-summaries-milestones"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.MusicSummariesMilestones$Companion r1 = com.apple.android.music.mediaapi.models.MusicSummariesMilestones.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L62:
            java.lang.String r1 = "library-songs"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.LibrarySong$Companion r1 = com.apple.android.music.mediaapi.models.LibrarySong.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L72:
            java.lang.String r1 = "stations"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.RadioStation$Companion r1 = com.apple.android.music.mediaapi.models.RadioStation.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L82:
            java.lang.String r1 = "multirooms"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Multiroom$Companion r1 = com.apple.android.music.mediaapi.models.Multiroom.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L92:
            java.lang.String r1 = "canvas-shelves-header"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.CanvasShelvesHeader$Companion r1 = com.apple.android.music.mediaapi.models.CanvasShelvesHeader.Companion
            bk.c r1 = r1.serializer()
            goto L389
        La2:
            java.lang.String r1 = "genre-period-summaries"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.GenrePeriodSummaries$Companion r1 = com.apple.android.music.mediaapi.models.GenrePeriodSummaries.Companion
            bk.c r1 = r1.serializer()
            goto L389
        Lb2:
            java.lang.String r1 = "monthly-song-period-summaries"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.MonthlySongPeriodSummaries$Companion r1 = com.apple.android.music.mediaapi.models.MonthlySongPeriodSummaries.Companion
            bk.c r1 = r1.serializer()
            goto L389
        Lc2:
            java.lang.String r1 = "credit-artists"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.CreditArtist$Companion r1 = com.apple.android.music.mediaapi.models.CreditArtist.Companion
            bk.c r1 = r1.serializer()
            goto L389
        Ld2:
            java.lang.String r1 = "library-playlists"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.LibraryPlaylist$Companion r1 = com.apple.android.music.mediaapi.models.LibraryPlaylist.Companion
            bk.c r1 = r1.serializer()
            goto L389
        Le2:
            java.lang.String r1 = "canvas-shelves-group"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.CanvasShelvesGroup$Companion r1 = com.apple.android.music.mediaapi.models.CanvasShelvesGroup.Companion
            bk.c r1 = r1.serializer()
            goto L389
        Lf2:
            java.lang.String r1 = "album-period-summaries"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.AlbumPeriodSummaries$Companion r1 = com.apple.android.music.mediaapi.models.AlbumPeriodSummaries.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L102:
            java.lang.String r1 = "music-videos"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.MusicVideo$Companion r1 = com.apple.android.music.mediaapi.models.MusicVideo.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L112:
            java.lang.String r1 = "editorial-items"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.EditorialItem$Companion r1 = com.apple.android.music.mediaapi.models.EditorialItem.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L122:
            java.lang.String r1 = "playlist-period-summaries"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.PlaylistPeriodSummaries$Companion r1 = com.apple.android.music.mediaapi.models.PlaylistPeriodSummaries.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L132:
            java.lang.String r1 = "editorial-elements"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.EditorialElement$Companion r1 = com.apple.android.music.mediaapi.models.EditorialElement.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L142:
            java.lang.String r1 = "curators"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Curator$Companion r1 = com.apple.android.music.mediaapi.models.Curator.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L152:
            java.lang.String r1 = "personal-recommendation"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Recommendation$Companion r1 = com.apple.android.music.mediaapi.models.Recommendation.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L162:
            java.lang.String r1 = "music-movies"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Movie$Companion r1 = com.apple.android.music.mediaapi.models.Movie.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L172:
            java.lang.String r1 = "role-categories"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.RoleCategory$Companion r1 = com.apple.android.music.mediaapi.models.RoleCategory.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L182:
            java.lang.String r1 = "song-period-summaries"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.SongPeriodSummaries$Companion r1 = com.apple.android.music.mediaapi.models.SongPeriodSummaries.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L192:
            java.lang.String r1 = "personal-social-profiles"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.PersonalSocialProfile$Companion r1 = com.apple.android.music.mediaapi.models.PersonalSocialProfile.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L1a2:
            java.lang.String r1 = "station-events"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.StationEvent$Companion r1 = com.apple.android.music.mediaapi.models.StationEvent.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L1b2:
            java.lang.String r1 = "works"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Work$Companion r1 = com.apple.android.music.mediaapi.models.Work.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L1c2:
            java.lang.String r1 = "songs"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Song$Companion r1 = com.apple.android.music.mediaapi.models.Song.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L1d2:
            java.lang.String r1 = "rooms"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Room$Companion r1 = com.apple.android.music.mediaapi.models.Room.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L1e2:
            java.lang.String r1 = "library-albums"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.LibraryAlbum$Companion r1 = com.apple.android.music.mediaapi.models.LibraryAlbum.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L1f2:
            java.lang.String r1 = "social-profiles"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.SocialProfile$Companion r1 = com.apple.android.music.mediaapi.models.SocialProfile.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L202:
            java.lang.String r1 = "tv-episodes"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.TvEpisode$Companion r1 = com.apple.android.music.mediaapi.models.TvEpisode.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L212:
            java.lang.String r1 = "canvas-shelves-collection"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.CanvasShelvesCollection$Companion r1 = com.apple.android.music.mediaapi.models.CanvasShelvesCollection.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L222:
            java.lang.String r1 = "uploaded-videos"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.UploadedVideo$Companion r1 = com.apple.android.music.mediaapi.models.UploadedVideo.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L232:
            java.lang.String r1 = "concerts"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Concert$Companion r1 = com.apple.android.music.mediaapi.models.Concert.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L242:
            java.lang.String r1 = "canvas-shelves-client-marker"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker$Companion r1 = com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L252:
            java.lang.String r1 = "artists"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Artist$Companion r1 = com.apple.android.music.mediaapi.models.Artist.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L262:
            java.lang.String r1 = "venues"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Venue$Companion r1 = com.apple.android.music.mediaapi.models.Venue.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L272:
            java.lang.String r1 = "tv-shows"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.TVShow$Companion r1 = com.apple.android.music.mediaapi.models.TVShow.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L282:
            java.lang.String r1 = "marketing-items"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.MarketingItems$Companion r1 = com.apple.android.music.mediaapi.models.MarketingItems.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L292:
            java.lang.String r1 = "tv-seasons"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.TvSeason$Companion r1 = com.apple.android.music.mediaapi.models.TvSeason.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L2a2:
            java.lang.String r1 = "lyrics"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Lyrics$Companion r1 = com.apple.android.music.mediaapi.models.Lyrics.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L2b2:
            java.lang.String r1 = "uploaded-audios"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.UploadedAudio$Companion r1 = com.apple.android.music.mediaapi.models.UploadedAudio.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L2c2:
            java.lang.String r1 = "genres"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Genre$Companion r1 = com.apple.android.music.mediaapi.models.Genre.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L2d2:
            java.lang.String r1 = "artist-period-summaries"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.ArtistPeriodSummaries$Companion r1 = com.apple.android.music.mediaapi.models.ArtistPeriodSummaries.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L2e2:
            java.lang.String r1 = "storefronts"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.StoreFront$Companion r1 = com.apple.android.music.mediaapi.models.StoreFront.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L2f2:
            java.lang.String r1 = "apple-curators"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.AppleCurator$Companion r1 = com.apple.android.music.mediaapi.models.AppleCurator.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L302:
            java.lang.String r1 = "composers"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Composer$Companion r1 = com.apple.android.music.mediaapi.models.Composer.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L312:
            java.lang.String r1 = "albums"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Album$Companion r1 = com.apple.android.music.mediaapi.models.Album.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L321:
            java.lang.String r1 = "station-period-summaries"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.StationPeriodSummaries$Companion r1 = com.apple.android.music.mediaapi.models.StationPeriodSummaries.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L330:
            java.lang.String r1 = "music-summaries"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.MusicSummaries$Companion r1 = com.apple.android.music.mediaapi.models.MusicSummaries.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L33f:
            java.lang.String r1 = "groupings"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Grouping$Companion r1 = com.apple.android.music.mediaapi.models.Grouping.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L34e:
            java.lang.String r1 = "library-artists"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.LibraryArtist$Companion r1 = com.apple.android.music.mediaapi.models.LibraryArtist.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L35d:
            java.lang.String r1 = "playlists"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.Playlist$Companion r1 = com.apple.android.music.mediaapi.models.Playlist.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L36c:
            java.lang.String r1 = "playlist-collaborations"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.PlaylistCollaborations$Companion r1 = com.apple.android.music.mediaapi.models.PlaylistCollaborations.Companion
            bk.c r1 = r1.serializer()
            goto L389
        L37b:
            java.lang.String r1 = "syllable-lyrics"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L38a
            com.apple.android.music.mediaapi.models.SyllableLyrics$Companion r1 = com.apple.android.music.mediaapi.models.SyllableLyrics.Companion
            bk.c r1 = r1.serializer()
        L389:
            return r1
        L38a:
            bk.i r1 = new bk.i
            java.lang.String r0 = "Unknown type: "
            java.lang.String r2 = A.b.e(r0, r2)
            r1.<init>(r2)
            throw r1
        L396:
            com.apple.mediaservices.amskit.accounts.MediaAccount r2 = (com.apple.mediaservices.amskit.accounts.MediaAccount) r2
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r1 = com.apple.mediaservices.amsuikit.pageview.PageViewContext.AnonymousClass1.a(r2)
            return r1
        L39d:
            com.apple.mediaservices.amskit.bindings.Session r2 = (com.apple.mediaservices.amskit.bindings.Session) r2
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r1 = com.apple.mediaservices.amskit.AMSKit.j(r2)
            return r1
        L3a4:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            int r2 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.u1()
            r2.setExperimentalAdaptiveTrackSelectorEnabled(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L3b6:
            V.x r2 = (V.InterfaceC2532x) r2
            java.lang.String r1 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 12
            long r1 = Gj.C1149a.b(r1)
            V.c r0 = new V.c
            r0.<init>(r1)
            return r0
        L3c9:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            int r1 = com.apple.android.music.common.views.VocalAttenuationControl.f42483T
            java.util.Objects.toString(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L3d3:
            o5.c r2 = (p295o5.c) r2
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r2.H0()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L3e3:
            m1.y0$a r2 = (m1.y0.a) r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
