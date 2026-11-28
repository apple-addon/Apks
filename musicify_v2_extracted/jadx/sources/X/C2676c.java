package X;

import F7.C1123b;
import Gj.C1149a;
import V.C2512c;
import V.InterfaceC2532x;
import com.apple.android.music.mediaapi.models.Activity;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.Artist;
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
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryArtist;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.LibrarySong;
import com.apple.android.music.mediaapi.models.Lyrics;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.Multiroom;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.PlaylistCollaborations;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.RecordLabel;
import com.apple.android.music.mediaapi.models.RoleCategory;
import com.apple.android.music.mediaapi.models.Room;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.StoreFront;
import com.apple.android.music.mediaapi.models.SyllableLyrics;
import com.apple.android.music.mediaapi.models.TVShow;
import com.apple.android.music.mediaapi.models.TvEpisode;
import com.apple.android.music.mediaapi.models.TvSeason;
import com.apple.android.music.mediaapi.models.UploadedAudio;
import com.apple.android.music.mediaapi.models.UploadedVideo;
import com.apple.android.music.mediaapi.models.Venue;
import com.apple.android.music.mediaapi.models.Work;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl;
import com.apple.mediaservices.amskit.webcontainers.JSAccountOption;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: X.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2676c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25278a;

    public /* synthetic */ C2676c(int i10) {
        this.f25278a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f25278a) {
            case 0:
                List list = (List) obj;
                Object obj2 = list.get(0);
                kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                kotlin.jvm.internal.l.e(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new C2677d(iIntValue, ((Float) obj3).floatValue(), new C1123b(list, 1));
            case 1:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(item.a()));
            case 2:
                return CoverArtworkRecipe.pack$lambda$0((gk.g) obj);
            case 3:
                return ((AMSAnyVectorImpl) obj).wrap();
            case 4:
                return JSAccountOption.resolveAccount$lambda$0((MediaAccountAdaptor) obj);
            case 5:
                p447w1.H.r((p447w1.L) obj);
                return Unit.f62964a;
            case 6:
                gk.g Json = (gk.g) obj;
                kotlin.jvm.internal.l.g(Json, "$this$Json");
                Json.f58912c = true;
                Json.f58913d = true;
                Json.f58916g = true;
                Json.f58917h = "_type";
                ik.e eVar = new ik.e();
                kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
                ik.b bVar = new ik.b(h3.b(MediaEntity.class));
                bVar.c(h3.b(RadioStation.class), RadioStation.INSTANCE.serializer());
                bVar.c(h3.b(Song.class), Song.INSTANCE.serializer());
                bVar.c(h3.b(Album.class), Album.INSTANCE.serializer());
                bVar.c(h3.b(Playlist.class), Playlist.INSTANCE.serializer());
                bVar.c(h3.b(SocialProfile.class), SocialProfile.INSTANCE.serializer());
                bVar.c(h3.b(MarketingItems.class), MarketingItems.INSTANCE.serializer());
                bVar.c(h3.b(SyllableLyrics.class), SyllableLyrics.INSTANCE.serializer());
                bVar.c(h3.b(PlaylistCollaborations.class), PlaylistCollaborations.INSTANCE.serializer());
                bVar.c(h3.b(Grouping.class), Grouping.INSTANCE.serializer());
                bVar.c(h3.b(Room.class), Room.INSTANCE.serializer());
                bVar.c(h3.b(AppleCurator.class), AppleCurator.INSTANCE.serializer());
                bVar.c(h3.b(Recommendation.class), Recommendation.INSTANCE.serializer());
                bVar.c(h3.b(LibraryAlbum.class), LibraryAlbum.INSTANCE.serializer());
                bVar.c(h3.b(LibraryPlaylist.class), LibraryPlaylist.INSTANCE.serializer());
                bVar.c(h3.b(LibrarySong.class), LibrarySong.INSTANCE.serializer());
                bVar.c(h3.b(MusicVideo.class), MusicVideo.INSTANCE.serializer());
                bVar.c(h3.b(Artist.class), Artist.INSTANCE.serializer());
                bVar.c(h3.b(Genre.class), Genre.INSTANCE.serializer());
                bVar.c(h3.b(PersonalSocialProfile.class), PersonalSocialProfile.INSTANCE.serializer());
                bVar.c(h3.b(Composer.class), Composer.INSTANCE.serializer());
                bVar.c(h3.b(TvEpisode.class), TvEpisode.INSTANCE.serializer());
                bVar.c(h3.b(TvSeason.class), TvSeason.INSTANCE.serializer());
                bVar.c(h3.b(Activity.class), Activity.INSTANCE.serializer());
                bVar.c(h3.b(Lyrics.class), Lyrics.INSTANCE.serializer());
                bVar.c(h3.b(LibraryArtist.class), LibraryArtist.INSTANCE.serializer());
                bVar.c(h3.b(CreditArtist.class), CreditArtist.INSTANCE.serializer());
                bVar.c(h3.b(UploadedAudio.class), UploadedAudio.INSTANCE.serializer());
                bVar.c(h3.b(RecordLabel.class), RecordLabel.INSTANCE.serializer());
                bVar.c(h3.b(EditorialItem.class), EditorialItem.INSTANCE.serializer());
                bVar.c(h3.b(Work.class), Work.INSTANCE.serializer());
                bVar.c(h3.b(EditorialElement.class), EditorialElement.INSTANCE.serializer());
                bVar.c(h3.b(RoleCategory.class), RoleCategory.INSTANCE.serializer());
                bVar.c(h3.b(TVShow.class), TVShow.INSTANCE.serializer());
                bVar.c(h3.b(Movie.class), Movie.INSTANCE.serializer());
                bVar.c(h3.b(StoreFront.class), StoreFront.INSTANCE.serializer());
                bVar.c(h3.b(Multiroom.class), Multiroom.INSTANCE.serializer());
                bVar.c(h3.b(StationEvent.class), StationEvent.INSTANCE.serializer());
                bVar.c(h3.b(AudioAnalysis.class), AudioAnalysis.INSTANCE.serializer());
                bVar.c(h3.b(UploadedVideo.class), UploadedVideo.INSTANCE.serializer());
                bVar.c(h3.b(Curator.class), Curator.INSTANCE.serializer());
                bVar.c(h3.b(MusicSummaries.class), MusicSummaries.INSTANCE.serializer());
                bVar.c(h3.b(Concert.class), Concert.INSTANCE.serializer());
                bVar.c(h3.b(Venue.class), Venue.INSTANCE.serializer());
                bVar.c(h3.b(CanvasShelvesHeader.class), CanvasShelvesHeader.INSTANCE.serializer());
                bVar.c(h3.b(CanvasShelvesGroup.class), CanvasShelvesGroup.INSTANCE.serializer());
                bVar.c(h3.b(CanvasShelvesCollection.class), CanvasShelvesCollection.INSTANCE.serializer());
                bVar.c(h3.b(CanvasShelvesText.class), CanvasShelvesText.INSTANCE.serializer());
                bVar.c(h3.b(CanvasShelvesClientMarker.class), CanvasShelvesClientMarker.INSTANCE.serializer());
                bVar.a(eVar);
                Json.f58920k = eVar.a();
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) obj).floatValue();
                K1.f.a.a(fFloatValue);
                return new K1.f.a(fFloatValue);
        }
    }
}
