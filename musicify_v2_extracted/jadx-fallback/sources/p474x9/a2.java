package p474x9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gk.r f83369a = null;

    static {
            X.c r0 = new X.c
            r1 = 6
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            p474x9.a2.f83369a = r0
            return
    }

    public static final com.apple.android.music.mediaapi.models.MediaEntity a(java.lang.String r1) {
            if (r1 == 0) goto L12
            int r0 = r1.length()
            if (r0 != 0) goto L9
            goto L12
        L9:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = b(r1)     // Catch: java.lang.Exception -> Le
            return r1
        Le:
            r1 = move-exception
            r1.getMessage()
        L12:
            r1 = 0
            return r1
    }

    public static com.apple.android.music.mediaapi.models.MediaEntity b(java.lang.String r3) {
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r3)
            java.lang.String r1 = "type"
            java.lang.String r0 = r0.optString(r1)
            if (r0 == 0) goto L4f4
            int r1 = r0.hashCode()
            gk.r r2 = p474x9.a2.f83369a
            switch(r1) {
                case -2135265887: goto L4db;
                case -2087953367: goto L4c2;
                case -1865828127: goto L4a9;
                case -1502664966: goto L490;
                case -1482357808: goto L476;
                case -1458090724: goto L45c;
                case -1415163932: goto L442;
                case -1399757997: goto L428;
                case -1359717200: goto L40e;
                case -1286343797: goto L3f4;
                case -1249499312: goto L3da;
                case -1165443222: goto L3c0;
                case -1087772684: goto L3a6;
                case -1061535323: goto L38c;
                case -1026748071: goto L372;
                case -948486645: goto L358;
                case -820059164: goto L33e;
                case -732362228: goto L324;
                case -586428126: goto L30a;
                case -583017843: goto L2f0;
                case -575317147: goto L2d6;
                case -509653064: goto L2bc;
                case -70735677: goto L2a2;
                case -13557174: goto L288;
                case 84008246: goto L26e;
                case 108698360: goto L254;
                case 109620734: goto L23a;
                case 113318786: goto L220;
                case 167659474: goto L206;
                case 229296317: goto L1ec;
                case 347565011: goto L1d2;
                case 421060587: goto L1b8;
                case 503217894: goto L19e;
                case 560150429: goto L184;
                case 582283837: goto L16a;
                case 647670842: goto L150;
                case 672642048: goto L136;
                case 732532005: goto L11c;
                case 902582863: goto L102;
                case 966364984: goto Le8;
                case 1249845415: goto Lce;
                case 1267016031: goto Lb4;
                case 1318331839: goto L9a;
                case 1404907116: goto L80;
                case 1685065979: goto L66;
                case 1760365299: goto L4c;
                case 2048605165: goto L32;
                case 2102215111: goto L18;
                default: goto L16;
            }
        L16:
            goto L4f4
        L18:
            java.lang.String r1 = "canvas-shelves-text"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22
            goto L4f4
        L22:
            r2.getClass()
            com.apple.android.music.mediaapi.models.CanvasShelvesText$Companion r0 = com.apple.android.music.mediaapi.models.CanvasShelvesText.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L32:
            java.lang.String r1 = "activities"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3c
            goto L4f4
        L3c:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Activity$Companion r0 = com.apple.android.music.mediaapi.models.Activity.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L4c:
            java.lang.String r1 = "audio-analysis"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L56
            goto L4f4
        L56:
            r2.getClass()
            com.apple.android.music.mediaapi.models.AudioAnalysis$Companion r0 = com.apple.android.music.mediaapi.models.AudioAnalysis.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L66:
            java.lang.String r1 = "record-labels"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L70
            goto L4f4
        L70:
            r2.getClass()
            com.apple.android.music.mediaapi.models.RecordLabel$Companion r0 = com.apple.android.music.mediaapi.models.RecordLabel.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L80:
            java.lang.String r1 = "library-songs"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L8a
            goto L4f4
        L8a:
            r2.getClass()
            com.apple.android.music.mediaapi.models.LibrarySong$Companion r0 = com.apple.android.music.mediaapi.models.LibrarySong.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L9a:
            java.lang.String r1 = "stations"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto La4
            goto L4f4
        La4:
            r2.getClass()
            com.apple.android.music.mediaapi.models.RadioStation$Companion r0 = com.apple.android.music.mediaapi.models.RadioStation.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        Lb4:
            java.lang.String r1 = "multirooms"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lbe
            goto L4f4
        Lbe:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Multiroom$Companion r0 = com.apple.android.music.mediaapi.models.Multiroom.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        Lce:
            java.lang.String r1 = "canvas-shelves-header"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Ld8
            goto L4f4
        Ld8:
            r2.getClass()
            com.apple.android.music.mediaapi.models.CanvasShelvesHeader$Companion r0 = com.apple.android.music.mediaapi.models.CanvasShelvesHeader.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        Le8:
            java.lang.String r1 = "credit-artists"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto Lf2
            goto L4f4
        Lf2:
            r2.getClass()
            com.apple.android.music.mediaapi.models.CreditArtist$Companion r0 = com.apple.android.music.mediaapi.models.CreditArtist.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L102:
            java.lang.String r1 = "library-playlists"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L10c
            goto L4f4
        L10c:
            r2.getClass()
            com.apple.android.music.mediaapi.models.LibraryPlaylist$Companion r0 = com.apple.android.music.mediaapi.models.LibraryPlaylist.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L11c:
            java.lang.String r1 = "canvas-shelves-group"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L126
            goto L4f4
        L126:
            r2.getClass()
            com.apple.android.music.mediaapi.models.CanvasShelvesGroup$Companion r0 = com.apple.android.music.mediaapi.models.CanvasShelvesGroup.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L136:
            java.lang.String r1 = "music-videos"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L140
            goto L4f4
        L140:
            r2.getClass()
            com.apple.android.music.mediaapi.models.MusicVideo$Companion r0 = com.apple.android.music.mediaapi.models.MusicVideo.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L150:
            java.lang.String r1 = "editorial-items"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L15a
            goto L4f4
        L15a:
            r2.getClass()
            com.apple.android.music.mediaapi.models.EditorialItem$Companion r0 = com.apple.android.music.mediaapi.models.EditorialItem.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L16a:
            java.lang.String r1 = "editorial-elements"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L174
            goto L4f4
        L174:
            r2.getClass()
            com.apple.android.music.mediaapi.models.EditorialElement$Companion r0 = com.apple.android.music.mediaapi.models.EditorialElement.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L184:
            java.lang.String r1 = "curators"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L18e
            goto L4f4
        L18e:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Curator$Companion r0 = com.apple.android.music.mediaapi.models.Curator.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L19e:
            java.lang.String r1 = "personal-recommendation"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1a8
            goto L4f4
        L1a8:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Recommendation$Companion r0 = com.apple.android.music.mediaapi.models.Recommendation.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L1b8:
            java.lang.String r1 = "music-movies"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1c2
            goto L4f4
        L1c2:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Movie$Companion r0 = com.apple.android.music.mediaapi.models.Movie.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L1d2:
            java.lang.String r1 = "role-categories"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1dc
            goto L4f4
        L1dc:
            r2.getClass()
            com.apple.android.music.mediaapi.models.RoleCategory$Companion r0 = com.apple.android.music.mediaapi.models.RoleCategory.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L1ec:
            java.lang.String r1 = "personal-social-profiles"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1f6
            goto L4f4
        L1f6:
            r2.getClass()
            com.apple.android.music.mediaapi.models.PersonalSocialProfile$Companion r0 = com.apple.android.music.mediaapi.models.PersonalSocialProfile.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L206:
            java.lang.String r1 = "station-events"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L210
            goto L4f4
        L210:
            r2.getClass()
            com.apple.android.music.mediaapi.models.StationEvent$Companion r0 = com.apple.android.music.mediaapi.models.StationEvent.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L220:
            java.lang.String r1 = "works"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L22a
            goto L4f4
        L22a:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Work$Companion r0 = com.apple.android.music.mediaapi.models.Work.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L23a:
            java.lang.String r1 = "songs"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L244
            goto L4f4
        L244:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Song$Companion r0 = com.apple.android.music.mediaapi.models.Song.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L254:
            java.lang.String r1 = "rooms"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L25e
            goto L4f4
        L25e:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Room$Companion r0 = com.apple.android.music.mediaapi.models.Room.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L26e:
            java.lang.String r1 = "library-albums"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L278
            goto L4f4
        L278:
            r2.getClass()
            com.apple.android.music.mediaapi.models.LibraryAlbum$Companion r0 = com.apple.android.music.mediaapi.models.LibraryAlbum.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L288:
            java.lang.String r1 = "social-profiles"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L292
            goto L4f4
        L292:
            r2.getClass()
            com.apple.android.music.mediaapi.models.SocialProfile$Companion r0 = com.apple.android.music.mediaapi.models.SocialProfile.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L2a2:
            java.lang.String r1 = "tv-episodes"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2ac
            goto L4f4
        L2ac:
            r2.getClass()
            com.apple.android.music.mediaapi.models.TvEpisode$Companion r0 = com.apple.android.music.mediaapi.models.TvEpisode.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L2bc:
            java.lang.String r1 = "canvas-shelves-collection"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2c6
            goto L4f4
        L2c6:
            r2.getClass()
            com.apple.android.music.mediaapi.models.CanvasShelvesCollection$Companion r0 = com.apple.android.music.mediaapi.models.CanvasShelvesCollection.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L2d6:
            java.lang.String r1 = "uploaded-videos"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2e0
            goto L4f4
        L2e0:
            r2.getClass()
            com.apple.android.music.mediaapi.models.UploadedVideo$Companion r0 = com.apple.android.music.mediaapi.models.UploadedVideo.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L2f0:
            java.lang.String r1 = "concerts"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L2fa
            goto L4f4
        L2fa:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Concert$Companion r0 = com.apple.android.music.mediaapi.models.Concert.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L30a:
            java.lang.String r1 = "canvas-shelves-client-marker"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L314
            goto L4f4
        L314:
            r2.getClass()
            com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker$Companion r0 = com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L324:
            java.lang.String r1 = "artists"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L32e
            goto L4f4
        L32e:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Artist$Companion r0 = com.apple.android.music.mediaapi.models.Artist.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L33e:
            java.lang.String r1 = "venues"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L348
            goto L4f4
        L348:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Venue$Companion r0 = com.apple.android.music.mediaapi.models.Venue.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L358:
            java.lang.String r1 = "tv-shows"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L362
            goto L4f4
        L362:
            r2.getClass()
            com.apple.android.music.mediaapi.models.TVShow$Companion r0 = com.apple.android.music.mediaapi.models.TVShow.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L372:
            java.lang.String r1 = "marketing-items"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L37c
            goto L4f4
        L37c:
            r2.getClass()
            com.apple.android.music.mediaapi.models.MarketingItems$Companion r0 = com.apple.android.music.mediaapi.models.MarketingItems.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L38c:
            java.lang.String r1 = "tv-seasons"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L396
            goto L4f4
        L396:
            r2.getClass()
            com.apple.android.music.mediaapi.models.TvSeason$Companion r0 = com.apple.android.music.mediaapi.models.TvSeason.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L3a6:
            java.lang.String r1 = "lyrics"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3b0
            goto L4f4
        L3b0:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Lyrics$Companion r0 = com.apple.android.music.mediaapi.models.Lyrics.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L3c0:
            java.lang.String r1 = "uploaded-audios"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3ca
            goto L4f4
        L3ca:
            r2.getClass()
            com.apple.android.music.mediaapi.models.UploadedVideo$Companion r0 = com.apple.android.music.mediaapi.models.UploadedVideo.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L3da:
            java.lang.String r1 = "genres"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3e4
            goto L4f4
        L3e4:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Genre$Companion r0 = com.apple.android.music.mediaapi.models.Genre.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L3f4:
            java.lang.String r1 = "storefronts"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3fe
            goto L4f4
        L3fe:
            r2.getClass()
            com.apple.android.music.mediaapi.models.StoreFront$Companion r0 = com.apple.android.music.mediaapi.models.StoreFront.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L40e:
            java.lang.String r1 = "apple-curators"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L418
            goto L4f4
        L418:
            r2.getClass()
            com.apple.android.music.mediaapi.models.AppleCurator$Companion r0 = com.apple.android.music.mediaapi.models.AppleCurator.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L428:
            java.lang.String r1 = "composers"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L432
            goto L4f4
        L432:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Composer$Companion r0 = com.apple.android.music.mediaapi.models.Composer.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L442:
            java.lang.String r1 = "albums"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L44c
            goto L4f4
        L44c:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Album$Companion r0 = com.apple.android.music.mediaapi.models.Album.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L45c:
            java.lang.String r1 = "music-summaries"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L466
            goto L4f4
        L466:
            r2.getClass()
            com.apple.android.music.mediaapi.models.MusicSummaries$Companion r0 = com.apple.android.music.mediaapi.models.MusicSummaries.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L476:
            java.lang.String r1 = "groupings"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L480
            goto L4f4
        L480:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Grouping$Companion r0 = com.apple.android.music.mediaapi.models.Grouping.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L490:
            java.lang.String r1 = "library-artists"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L499
            goto L4f4
        L499:
            r2.getClass()
            com.apple.android.music.mediaapi.models.LibraryArtist$Companion r0 = com.apple.android.music.mediaapi.models.LibraryArtist.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L4a9:
            java.lang.String r1 = "playlists"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4b2
            goto L4f4
        L4b2:
            r2.getClass()
            com.apple.android.music.mediaapi.models.Playlist$Companion r0 = com.apple.android.music.mediaapi.models.Playlist.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L4c2:
            java.lang.String r1 = "playlist-collaborations"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4cb
            goto L4f4
        L4cb:
            r2.getClass()
            com.apple.android.music.mediaapi.models.PlaylistCollaborations$Companion r0 = com.apple.android.music.mediaapi.models.PlaylistCollaborations.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L4db:
            java.lang.String r1 = "syllable-lyrics"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L4e4
            goto L4f4
        L4e4:
            r2.getClass()
            com.apple.android.music.mediaapi.models.SyllableLyrics$Companion r0 = com.apple.android.music.mediaapi.models.SyllableLyrics.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r2.b(r0, r3)
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            return r3
        L4f4:
            r3 = 0
            return r3
    }

    public static final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> c(java.lang.String r5) {
            if (r5 == 0) goto L4d
            int r0 = r5.length()
            if (r0 != 0) goto L9
            goto L4d
        L9:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L47
            r0.<init>(r5)     // Catch: java.lang.Exception -> L47
            int r5 = r0.length()     // Catch: java.lang.Exception -> L47
            r1 = 50
            if (r5 <= r1) goto L19
            r0.length()     // Catch: java.lang.Exception -> L47
        L19:
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Exception -> L47
            int r1 = r0.length()     // Catch: java.lang.Exception -> L47
            r5.<init>(r1)     // Catch: java.lang.Exception -> L47
            int r1 = r0.length()     // Catch: java.lang.Exception -> L47
            r2 = 0
        L27:
            if (r2 >= r1) goto L4c
            org.json.JSONObject r3 = r0.getJSONObject(r2)     // Catch: java.lang.Exception -> L40
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L40
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Exception -> L40
            com.apple.android.music.mediaapi.models.MediaEntity r3 = b(r3)     // Catch: java.lang.Exception -> L40
            if (r3 == 0) goto L44
            r5.add(r3)     // Catch: java.lang.Exception -> L40
            goto L44
        L40:
            r3 = move-exception
            r3.getMessage()     // Catch: java.lang.Exception -> L47
        L44:
            int r2 = r2 + 1
            goto L27
        L47:
            r5 = move-exception
            r5.getMessage()
            r5 = 0
        L4c:
            return r5
        L4d:
            bi.x r5 = p042bi.x.f36258a
            return r5
    }

    public static final java.lang.String d(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            if (r4 != 0) goto L3
            goto L1b
        L3:
            gk.r r0 = p474x9.a2.f83369a     // Catch: java.lang.Exception -> L17
            bk.f r1 = new bk.f     // Catch: java.lang.Exception -> L17
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r2 = com.apple.android.music.mediaapi.models.MediaEntity.class
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a     // Catch: java.lang.Exception -> L17
            vi.d r2 = r3.b(r2)     // Catch: java.lang.Exception -> L17
            r1.<init>(r2)     // Catch: java.lang.Exception -> L17
            java.lang.String r4 = r0.d(r1, r4)     // Catch: java.lang.Exception -> L17
            return r4
        L17:
            r4 = move-exception
            r4.getMessage()
        L1b:
            java.lang.String r4 = ""
            return r4
    }

    public static final java.lang.String e(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r5) {
            r0 = r5
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.String r1 = "[]"
            if (r0 == 0) goto L62
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            goto L62
        Le:
            int r0 = r5.size()
            r2 = 50
            if (r0 <= r2) goto L19
            r5.size()
        L19:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L44
            r0.<init>()     // Catch: java.lang.Exception -> L44
            r2 = r5
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Exception -> L44
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L44
        L25:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Exception -> L44
            if (r3 == 0) goto L46
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Exception -> L44
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3     // Catch: java.lang.Exception -> L44
            java.lang.String r3 = d(r3)     // Catch: java.lang.Exception -> L44
            int r4 = r3.length()     // Catch: java.lang.Exception -> L44
            if (r4 <= 0) goto L25
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L44
            r4.<init>(r3)     // Catch: java.lang.Exception -> L44
            r0.put(r4)     // Catch: java.lang.Exception -> L44
            goto L25
        L44:
            r0 = move-exception
            goto L5c
        L46:
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L44
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r2)     // Catch: java.lang.Exception -> L44
            int r2 = r0.length()     // Catch: java.lang.Exception -> L44
            r3 = 50000(0xc350, float:7.0065E-41)
            if (r2 <= r3) goto L5b
            r5.size()     // Catch: java.lang.Exception -> L44
        L5b:
            return r0
        L5c:
            r0.getMessage()
            r5.size()
        L62:
            return r1
    }
}
