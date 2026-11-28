package X;

/* JADX INFO: renamed from: X.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2676c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25278a;

    public /* synthetic */ C2676c(int r1) {
            r0 = this;
            r0.f25278a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r4 = r4.f25278a
            switch(r4) {
                case 0: goto L34b;
                case 1: goto L336;
                case 2: goto L32f;
                case 3: goto L328;
                case 4: goto L321;
                case 5: goto L319;
                case 6: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.l.e(r5, r4)
            java.lang.Float r5 = (java.lang.Float) r5
            float r4 = r5.floatValue()
            K1.f.a.a(r4)
            K1.f$a r5 = new K1.f$a
            r5.<init>(r4)
            return r5
        L19:
            gk.g r5 = (gk.g) r5
            java.lang.String r4 = "$this$Json"
            kotlin.jvm.internal.l.g(r5, r4)
            r4 = 1
            r5.f58912c = r4
            r5.f58913d = r4
            r5.f58916g = r4
            java.lang.String r4 = "_type"
            r5.f58917h = r4
            ik.e r4 = new ik.e
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r1 = com.apple.android.music.mediaapi.models.MediaEntity.class
            vi.d r1 = r0.b(r1)
            ik.b r2 = new ik.b
            r2.<init>(r1)
            java.lang.Class<com.apple.android.music.mediaapi.models.RadioStation> r1 = com.apple.android.music.mediaapi.models.RadioStation.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.RadioStation$Companion r3 = com.apple.android.music.mediaapi.models.RadioStation.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Song> r1 = com.apple.android.music.mediaapi.models.Song.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Song$Companion r3 = com.apple.android.music.mediaapi.models.Song.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Album> r1 = com.apple.android.music.mediaapi.models.Album.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Album$Companion r3 = com.apple.android.music.mediaapi.models.Album.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Playlist> r1 = com.apple.android.music.mediaapi.models.Playlist.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Playlist$Companion r3 = com.apple.android.music.mediaapi.models.Playlist.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.SocialProfile> r1 = com.apple.android.music.mediaapi.models.SocialProfile.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.SocialProfile$Companion r3 = com.apple.android.music.mediaapi.models.SocialProfile.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.MarketingItems> r1 = com.apple.android.music.mediaapi.models.MarketingItems.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.MarketingItems$Companion r3 = com.apple.android.music.mediaapi.models.MarketingItems.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.SyllableLyrics> r1 = com.apple.android.music.mediaapi.models.SyllableLyrics.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.SyllableLyrics$Companion r3 = com.apple.android.music.mediaapi.models.SyllableLyrics.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.PlaylistCollaborations> r1 = com.apple.android.music.mediaapi.models.PlaylistCollaborations.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.PlaylistCollaborations$Companion r3 = com.apple.android.music.mediaapi.models.PlaylistCollaborations.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Grouping> r1 = com.apple.android.music.mediaapi.models.Grouping.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Grouping$Companion r3 = com.apple.android.music.mediaapi.models.Grouping.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Room> r1 = com.apple.android.music.mediaapi.models.Room.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Room$Companion r3 = com.apple.android.music.mediaapi.models.Room.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.AppleCurator> r1 = com.apple.android.music.mediaapi.models.AppleCurator.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.AppleCurator$Companion r3 = com.apple.android.music.mediaapi.models.AppleCurator.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Recommendation> r1 = com.apple.android.music.mediaapi.models.Recommendation.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Recommendation$Companion r3 = com.apple.android.music.mediaapi.models.Recommendation.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.LibraryAlbum> r1 = com.apple.android.music.mediaapi.models.LibraryAlbum.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.LibraryAlbum$Companion r3 = com.apple.android.music.mediaapi.models.LibraryAlbum.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.LibraryPlaylist> r1 = com.apple.android.music.mediaapi.models.LibraryPlaylist.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.LibraryPlaylist$Companion r3 = com.apple.android.music.mediaapi.models.LibraryPlaylist.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.LibrarySong> r1 = com.apple.android.music.mediaapi.models.LibrarySong.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.LibrarySong$Companion r3 = com.apple.android.music.mediaapi.models.LibrarySong.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.MusicVideo> r1 = com.apple.android.music.mediaapi.models.MusicVideo.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.MusicVideo$Companion r3 = com.apple.android.music.mediaapi.models.MusicVideo.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Artist> r1 = com.apple.android.music.mediaapi.models.Artist.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Artist$Companion r3 = com.apple.android.music.mediaapi.models.Artist.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Genre> r1 = com.apple.android.music.mediaapi.models.Genre.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Genre$Companion r3 = com.apple.android.music.mediaapi.models.Genre.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.PersonalSocialProfile> r1 = com.apple.android.music.mediaapi.models.PersonalSocialProfile.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.PersonalSocialProfile$Companion r3 = com.apple.android.music.mediaapi.models.PersonalSocialProfile.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Composer> r1 = com.apple.android.music.mediaapi.models.Composer.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Composer$Companion r3 = com.apple.android.music.mediaapi.models.Composer.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.TvEpisode> r1 = com.apple.android.music.mediaapi.models.TvEpisode.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.TvEpisode$Companion r3 = com.apple.android.music.mediaapi.models.TvEpisode.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.TvSeason> r1 = com.apple.android.music.mediaapi.models.TvSeason.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.TvSeason$Companion r3 = com.apple.android.music.mediaapi.models.TvSeason.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Activity> r1 = com.apple.android.music.mediaapi.models.Activity.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Activity$Companion r3 = com.apple.android.music.mediaapi.models.Activity.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Lyrics> r1 = com.apple.android.music.mediaapi.models.Lyrics.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Lyrics$Companion r3 = com.apple.android.music.mediaapi.models.Lyrics.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.LibraryArtist> r1 = com.apple.android.music.mediaapi.models.LibraryArtist.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.LibraryArtist$Companion r3 = com.apple.android.music.mediaapi.models.LibraryArtist.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.CreditArtist> r1 = com.apple.android.music.mediaapi.models.CreditArtist.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.CreditArtist$Companion r3 = com.apple.android.music.mediaapi.models.CreditArtist.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.UploadedAudio> r1 = com.apple.android.music.mediaapi.models.UploadedAudio.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.UploadedAudio$Companion r3 = com.apple.android.music.mediaapi.models.UploadedAudio.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.RecordLabel> r1 = com.apple.android.music.mediaapi.models.RecordLabel.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.RecordLabel$Companion r3 = com.apple.android.music.mediaapi.models.RecordLabel.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.EditorialItem> r1 = com.apple.android.music.mediaapi.models.EditorialItem.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.EditorialItem$Companion r3 = com.apple.android.music.mediaapi.models.EditorialItem.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Work> r1 = com.apple.android.music.mediaapi.models.Work.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Work$Companion r3 = com.apple.android.music.mediaapi.models.Work.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.EditorialElement> r1 = com.apple.android.music.mediaapi.models.EditorialElement.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.EditorialElement$Companion r3 = com.apple.android.music.mediaapi.models.EditorialElement.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.RoleCategory> r1 = com.apple.android.music.mediaapi.models.RoleCategory.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.RoleCategory$Companion r3 = com.apple.android.music.mediaapi.models.RoleCategory.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.TVShow> r1 = com.apple.android.music.mediaapi.models.TVShow.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.TVShow$Companion r3 = com.apple.android.music.mediaapi.models.TVShow.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Movie> r1 = com.apple.android.music.mediaapi.models.Movie.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Movie$Companion r3 = com.apple.android.music.mediaapi.models.Movie.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.StoreFront> r1 = com.apple.android.music.mediaapi.models.StoreFront.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.StoreFront$Companion r3 = com.apple.android.music.mediaapi.models.StoreFront.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Multiroom> r1 = com.apple.android.music.mediaapi.models.Multiroom.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Multiroom$Companion r3 = com.apple.android.music.mediaapi.models.Multiroom.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.StationEvent> r1 = com.apple.android.music.mediaapi.models.StationEvent.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.StationEvent$Companion r3 = com.apple.android.music.mediaapi.models.StationEvent.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.AudioAnalysis> r1 = com.apple.android.music.mediaapi.models.AudioAnalysis.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.AudioAnalysis$Companion r3 = com.apple.android.music.mediaapi.models.AudioAnalysis.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.UploadedVideo> r1 = com.apple.android.music.mediaapi.models.UploadedVideo.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.UploadedVideo$Companion r3 = com.apple.android.music.mediaapi.models.UploadedVideo.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Curator> r1 = com.apple.android.music.mediaapi.models.Curator.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Curator$Companion r3 = com.apple.android.music.mediaapi.models.Curator.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.MusicSummaries> r1 = com.apple.android.music.mediaapi.models.MusicSummaries.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.MusicSummaries$Companion r3 = com.apple.android.music.mediaapi.models.MusicSummaries.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Concert> r1 = com.apple.android.music.mediaapi.models.Concert.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Concert$Companion r3 = com.apple.android.music.mediaapi.models.Concert.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.Venue> r1 = com.apple.android.music.mediaapi.models.Venue.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.Venue$Companion r3 = com.apple.android.music.mediaapi.models.Venue.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.CanvasShelvesHeader> r1 = com.apple.android.music.mediaapi.models.CanvasShelvesHeader.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.CanvasShelvesHeader$Companion r3 = com.apple.android.music.mediaapi.models.CanvasShelvesHeader.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.CanvasShelvesGroup> r1 = com.apple.android.music.mediaapi.models.CanvasShelvesGroup.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.CanvasShelvesGroup$Companion r3 = com.apple.android.music.mediaapi.models.CanvasShelvesGroup.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.CanvasShelvesCollection> r1 = com.apple.android.music.mediaapi.models.CanvasShelvesCollection.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.CanvasShelvesCollection$Companion r3 = com.apple.android.music.mediaapi.models.CanvasShelvesCollection.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.CanvasShelvesText> r1 = com.apple.android.music.mediaapi.models.CanvasShelvesText.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.mediaapi.models.CanvasShelvesText$Companion r3 = com.apple.android.music.mediaapi.models.CanvasShelvesText.Companion
            bk.c r3 = r3.serializer()
            r2.c(r1, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker> r1 = com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker$Companion r1 = com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker.Companion
            bk.c r1 = r1.serializer()
            r2.c(r0, r1)
            r2.a(r4)
            ik.c r4 = r4.a()
            r5.f58920k = r4
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L319:
            w1.L r5 = (p447w1.L) r5
            p447w1.H.r(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L321:
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5 = (com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor) r5
            com.apple.mediaservices.amskit.accounts.MediaAccount r4 = com.apple.mediaservices.amskit.webcontainers.JSAccountOption.a(r5)
            return r4
        L328:
            com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r5 = (com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl) r5
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r4 = com.apple.mediaservices.amskit.bag.BagImpl.c(r5)
            return r4
        L32f:
            gk.g r5 = (gk.g) r5
            kotlin.Unit r4 = com.apple.android.music.model.CoverArtworkRecipe.a(r5)
            return r4
        L336:
            V.x r5 = (V.InterfaceC2532x) r5
            java.lang.String r4 = "$this$item"
            kotlin.jvm.internal.l.g(r5, r4)
            int r4 = r5.a()
            long r4 = Gj.C1149a.b(r4)
            V.c r0 = new V.c
            r0.<init>(r4)
            return r0
        L34b:
            java.util.List r5 = (java.util.List) r5
            X.d r4 = new X.d
            r0 = 0
            java.lang.Object r0 = r5.get(r0)
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r0, r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1 = 1
            java.lang.Object r1 = r5.get(r1)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Float"
            kotlin.jvm.internal.l.e(r1, r2)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            F7.b r2 = new F7.b
            r3 = 1
            r2.<init>(r5, r3)
            r4.<init>(r0, r1, r2)
            return r4
    }
}
