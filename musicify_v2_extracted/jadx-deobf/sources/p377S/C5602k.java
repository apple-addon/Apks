package p377S;

import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.mediaapi.models.Activity;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.AlbumPeriodSummaries;
import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.ArtistPeriodSummaries;
import com.apple.android.music.mediaapi.models.AudioAnalysis;
import com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker;
import com.apple.android.music.mediaapi.models.CanvasShelvesCollection;
import com.apple.android.music.mediaapi.models.CanvasShelvesGroup;
import com.apple.android.music.mediaapi.models.CanvasShelvesHeader;
import com.apple.android.music.mediaapi.models.CanvasShelvesText;
import com.apple.android.music.mediaapi.models.Composer;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.CreditArtist;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.EditorialItem;
import com.apple.android.music.mediaapi.models.Genre;
import com.apple.android.music.mediaapi.models.GenrePeriodSummaries;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryArtist;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.LibrarySong;
import com.apple.android.music.mediaapi.models.Lyrics;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.MonthlySongPeriodSummaries;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.Multiroom;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicSummariesMilestones;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.PlaylistCollaborations;
import com.apple.android.music.mediaapi.models.PlaylistPeriodSummaries;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.RecordLabel;
import com.apple.android.music.mediaapi.models.RoleCategory;
import com.apple.android.music.mediaapi.models.Room;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.SongPeriodSummaries;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.StationPeriodSummaries;
import com.apple.android.music.mediaapi.models.StoreFront;
import com.apple.android.music.mediaapi.models.SyllableLyrics;
import com.apple.android.music.mediaapi.models.TVShow;
import com.apple.android.music.mediaapi.models.TvEpisode;
import com.apple.android.music.mediaapi.models.TvSeason;
import com.apple.android.music.mediaapi.models.UploadedAudio;
import com.apple.android.music.mediaapi.models.UploadedVideo;
import com.apple.android.music.mediaapi.models.Venue;
import com.apple.android.music.mediaapi.models.Work;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p149Gj.C1710a;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p569bk.C10097i;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5602k implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19033a;

    public /* synthetic */ C5602k(int i10) {
        this.f19033a = i10;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19033a) {
            case 0:
                return Unit.f64582a;
            case 1:
                InterfaceC21052c it = (InterfaceC21052c) obj;
                C19981l.m26525g(it, "it");
                return Boolean.valueOf(it.mo13839H0());
            case 2:
                int i10 = VocalAttenuationControl.f43685T;
                Objects.toString((Throwable) obj);
                return Unit.f64582a;
            case 3:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(12));
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i11 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment.m18999u1().setExperimentalAdaptiveTrackSelectorEnabled(zBooleanValue);
                return Unit.f64582a;
            case 5:
                return AMSKit._get_anisetteProvider_$lambda$18((Session) obj);
            case 6:
                return PageViewContext.C159881.handleAuthentication$lambda$2((MediaAccount) obj);
            default:
                String str = (String) obj;
                if (str != null) {
                    switch (str.hashCode()) {
                        case -2135265887:
                            if (str.equals("syllable-lyrics")) {
                                return SyllableLyrics.INSTANCE.serializer();
                            }
                            break;
                        case -2087953367:
                            if (str.equals("playlist-collaborations")) {
                                return PlaylistCollaborations.INSTANCE.serializer();
                            }
                            break;
                        case -1865828127:
                            if (str.equals("playlists")) {
                                return Playlist.INSTANCE.serializer();
                            }
                            break;
                        case -1502664966:
                            if (str.equals("library-artists")) {
                                return LibraryArtist.INSTANCE.serializer();
                            }
                            break;
                        case -1482357808:
                            if (str.equals("groupings")) {
                                return Grouping.INSTANCE.serializer();
                            }
                            break;
                        case -1458090724:
                            if (str.equals("music-summaries")) {
                                return MusicSummaries.INSTANCE.serializer();
                            }
                            break;
                        case -1437067983:
                            if (str.equals("station-period-summaries")) {
                                return StationPeriodSummaries.INSTANCE.serializer();
                            }
                            break;
                        case -1415163932:
                            if (str.equals(Relationship.ALBUMS_RELATIONSHIP_KEY)) {
                                return Album.INSTANCE.serializer();
                            }
                            break;
                        case -1399757997:
                            if (str.equals("composers")) {
                                return Composer.INSTANCE.serializer();
                            }
                            break;
                        case -1359717200:
                            if (str.equals("apple-curators")) {
                                return AppleCurator.INSTANCE.serializer();
                            }
                            break;
                        case -1286343797:
                            if (str.equals(AccountProperties.Storefronts)) {
                                return StoreFront.INSTANCE.serializer();
                            }
                            break;
                        case -1259552898:
                            if (str.equals("artist-period-summaries")) {
                                return ArtistPeriodSummaries.INSTANCE.serializer();
                            }
                            break;
                        case -1249499312:
                            if (str.equals("genres")) {
                                return Genre.INSTANCE.serializer();
                            }
                            break;
                        case -1165443222:
                            if (str.equals("uploaded-audios")) {
                                return UploadedAudio.INSTANCE.serializer();
                            }
                            break;
                        case -1087772684:
                            if (str.equals("lyrics")) {
                                return Lyrics.INSTANCE.serializer();
                            }
                            break;
                        case -1061535323:
                            if (str.equals("tv-seasons")) {
                                return TvSeason.INSTANCE.serializer();
                            }
                            break;
                        case -1026748071:
                            if (str.equals("marketing-items")) {
                                return MarketingItems.INSTANCE.serializer();
                            }
                            break;
                        case -948486645:
                            if (str.equals("tv-shows")) {
                                return TVShow.INSTANCE.serializer();
                            }
                            break;
                        case -820059164:
                            if (str.equals(Relationship.VENUES_RELATIONSHIP_KEY)) {
                                return Venue.INSTANCE.serializer();
                            }
                            break;
                        case -732362228:
                            if (str.equals(Relationship.ARTISTS_RELATIONSHIP_KEY)) {
                                return Artist.INSTANCE.serializer();
                            }
                            break;
                        case -586428126:
                            if (str.equals("canvas-shelves-client-marker")) {
                                return CanvasShelvesClientMarker.INSTANCE.serializer();
                            }
                            break;
                        case -583017843:
                            if (str.equals("concerts")) {
                                return Concert.INSTANCE.serializer();
                            }
                            break;
                        case -575317147:
                            if (str.equals("uploaded-videos")) {
                                return UploadedVideo.INSTANCE.serializer();
                            }
                            break;
                        case -509653064:
                            if (str.equals("canvas-shelves-collection")) {
                                return CanvasShelvesCollection.INSTANCE.serializer();
                            }
                            break;
                        case -70735677:
                            if (str.equals("tv-episodes")) {
                                return TvEpisode.INSTANCE.serializer();
                            }
                            break;
                        case -13557174:
                            if (str.equals("social-profiles")) {
                                return SocialProfile.INSTANCE.serializer();
                            }
                            break;
                        case 84008246:
                            if (str.equals("library-albums")) {
                                return LibraryAlbum.INSTANCE.serializer();
                            }
                            break;
                        case 108698360:
                            if (str.equals("rooms")) {
                                return Room.INSTANCE.serializer();
                            }
                            break;
                        case 109620734:
                            if (str.equals("songs")) {
                                return Song.INSTANCE.serializer();
                            }
                            break;
                        case 113318786:
                            if (str.equals(Relationship.WORKS_RELATIONSHIP_KEY)) {
                                return Work.INSTANCE.serializer();
                            }
                            break;
                        case 167659474:
                            if (str.equals("station-events")) {
                                return StationEvent.INSTANCE.serializer();
                            }
                            break;
                        case 229296317:
                            if (str.equals("personal-social-profiles")) {
                                return PersonalSocialProfile.INSTANCE.serializer();
                            }
                            break;
                        case 302661488:
                            if (str.equals("song-period-summaries")) {
                                return SongPeriodSummaries.INSTANCE.serializer();
                            }
                            break;
                        case 347565011:
                            if (str.equals("role-categories")) {
                                return RoleCategory.INSTANCE.serializer();
                            }
                            break;
                        case 421060587:
                            if (str.equals("music-movies")) {
                                return Movie.INSTANCE.serializer();
                            }
                            break;
                        case 503217894:
                            if (str.equals("personal-recommendation")) {
                                return Recommendation.INSTANCE.serializer();
                            }
                            break;
                        case 560150429:
                            if (str.equals("curators")) {
                                return Curator.INSTANCE.serializer();
                            }
                            break;
                        case 582283837:
                            if (str.equals("editorial-elements")) {
                                return EditorialElement.INSTANCE.serializer();
                            }
                            break;
                        case 597107795:
                            if (str.equals("playlist-period-summaries")) {
                                return PlaylistPeriodSummaries.INSTANCE.serializer();
                            }
                            break;
                        case 647670842:
                            if (str.equals("editorial-items")) {
                                return EditorialItem.INSTANCE.serializer();
                            }
                            break;
                        case 672642048:
                            if (str.equals(BaseProfileEpoxyController.MUSIC_VIDEOS)) {
                                return MusicVideo.INSTANCE.serializer();
                            }
                            break;
                        case 711152982:
                            if (str.equals("album-period-summaries")) {
                                return AlbumPeriodSummaries.INSTANCE.serializer();
                            }
                            break;
                        case 732532005:
                            if (str.equals("canvas-shelves-group")) {
                                return CanvasShelvesGroup.INSTANCE.serializer();
                            }
                            break;
                        case 902582863:
                            if (str.equals("library-playlists")) {
                                return LibraryPlaylist.INSTANCE.serializer();
                            }
                            break;
                        case 966364984:
                            if (str.equals(Relationship.CREDIT_ARTISTS_RELATIONSHIP_KEY)) {
                                return CreditArtist.INSTANCE.serializer();
                            }
                            break;
                        case 1178232240:
                            if (str.equals("monthly-song-period-summaries")) {
                                return MonthlySongPeriodSummaries.INSTANCE.serializer();
                            }
                            break;
                        case 1197397186:
                            if (str.equals("genre-period-summaries")) {
                                return GenrePeriodSummaries.INSTANCE.serializer();
                            }
                            break;
                        case 1249845415:
                            if (str.equals("canvas-shelves-header")) {
                                return CanvasShelvesHeader.INSTANCE.serializer();
                            }
                            break;
                        case 1267016031:
                            if (str.equals("multirooms")) {
                                return Multiroom.INSTANCE.serializer();
                            }
                            break;
                        case 1318331839:
                            if (str.equals("stations")) {
                                return RadioStation.INSTANCE.serializer();
                            }
                            break;
                        case 1404907116:
                            if (str.equals("library-songs")) {
                                return LibrarySong.INSTANCE.serializer();
                            }
                            break;
                        case 1424435796:
                            if (str.equals("music-summaries-milestones")) {
                                return MusicSummariesMilestones.INSTANCE.serializer();
                            }
                            break;
                        case 1685065979:
                            if (str.equals(Relationship.RECORD_LABEL_RELATIONSHIP_KEY)) {
                                return RecordLabel.INSTANCE.serializer();
                            }
                            break;
                        case 1760365299:
                            if (str.equals(Relationship.AUDIO_ANALYSIS_RELATIONSHIP_KEY)) {
                                return AudioAnalysis.INSTANCE.serializer();
                            }
                            break;
                        case 2048605165:
                            if (str.equals("activities")) {
                                return Activity.INSTANCE.serializer();
                            }
                            break;
                        case 2102215111:
                            if (str.equals("canvas-shelves-text")) {
                                return CanvasShelvesText.INSTANCE.serializer();
                            }
                            break;
                    }
                }
                throw new C10097i(C0001b.m5e("Unknown type: ", str));
        }
    }

    public /* synthetic */ C5602k(InternalDebugSettingsFragment internalDebugSettingsFragment) {
        this.f19033a = 4;
    }
}
