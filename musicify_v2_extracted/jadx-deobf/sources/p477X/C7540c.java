package p477X;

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
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p116F7.C1319b;
import p149Gj.C1710a;
import p214K1.C3074f;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p660gk.C18812g;
import p700ik.C19248b;
import p700ik.C19251e;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: X.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7540c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25618a;

    public /* synthetic */ C7540c(int i10) {
        this.f25618a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f25618a) {
            case 0:
                List list = (List) obj;
                Object obj2 = list.get(0);
                C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                C19981l.m26523e(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new C7541d(iIntValue, ((Float) obj3).floatValue(), new C1319b(list, 1));
            case 1:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(item.mo9313a()));
            case 2:
                return CoverArtworkRecipe.pack$lambda$0((C18812g) obj);
            case 3:
                return ((AMSAnyVectorImpl) obj).wrap();
            case 4:
                return JSAccountOption.resolveAccount$lambda$0((MediaAccountAdaptor) obj);
            case 5:
                C24249H.m30478r((InterfaceC24253L) obj);
                return Unit.f64582a;
            case 6:
                C18812g Json = (C18812g) obj;
                C19981l.m26525g(Json, "$this$Json");
                Json.f60472c = true;
                Json.f60473d = true;
                Json.f60476g = true;
                Json.f60477h = "_type";
                C19251e c19251e = new C19251e();
                C19966H c19966h = C19965G.f64588a;
                C19248b c19248b = new C19248b(c19966h.mo26494b(MediaEntity.class));
                c19248b.m25606c(c19966h.mo26494b(RadioStation.class), RadioStation.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Song.class), Song.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Album.class), Album.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Playlist.class), Playlist.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(SocialProfile.class), SocialProfile.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(MarketingItems.class), MarketingItems.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(SyllableLyrics.class), SyllableLyrics.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(PlaylistCollaborations.class), PlaylistCollaborations.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Grouping.class), Grouping.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Room.class), Room.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(AppleCurator.class), AppleCurator.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Recommendation.class), Recommendation.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(LibraryAlbum.class), LibraryAlbum.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(LibraryPlaylist.class), LibraryPlaylist.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(LibrarySong.class), LibrarySong.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(MusicVideo.class), MusicVideo.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Artist.class), Artist.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Genre.class), Genre.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(PersonalSocialProfile.class), PersonalSocialProfile.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Composer.class), Composer.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(TvEpisode.class), TvEpisode.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(TvSeason.class), TvSeason.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Activity.class), Activity.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Lyrics.class), Lyrics.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(LibraryArtist.class), LibraryArtist.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(CreditArtist.class), CreditArtist.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(UploadedAudio.class), UploadedAudio.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(RecordLabel.class), RecordLabel.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(EditorialItem.class), EditorialItem.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Work.class), Work.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(EditorialElement.class), EditorialElement.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(RoleCategory.class), RoleCategory.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(TVShow.class), TVShow.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Movie.class), Movie.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(StoreFront.class), StoreFront.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Multiroom.class), Multiroom.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(StationEvent.class), StationEvent.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(AudioAnalysis.class), AudioAnalysis.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(UploadedVideo.class), UploadedVideo.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Curator.class), Curator.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(MusicSummaries.class), MusicSummaries.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Concert.class), Concert.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(Venue.class), Venue.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(CanvasShelvesHeader.class), CanvasShelvesHeader.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(CanvasShelvesGroup.class), CanvasShelvesGroup.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(CanvasShelvesCollection.class), CanvasShelvesCollection.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(CanvasShelvesText.class), CanvasShelvesText.INSTANCE.serializer());
                c19248b.m25606c(c19966h.mo26494b(CanvasShelvesClientMarker.class), CanvasShelvesClientMarker.INSTANCE.serializer());
                c19248b.m25604a(c19251e);
                Json.f60480k = c19251e.m25608a();
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) obj).floatValue();
                C3074f.a.m4893a(fFloatValue);
                return new C3074f.a(fFloatValue);
        }
    }
}
