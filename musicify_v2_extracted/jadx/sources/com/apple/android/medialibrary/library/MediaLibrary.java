package com.apple.android.medialibrary.library;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.medialibrary.results.h;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface MediaLibrary {

    /* JADX INFO: compiled from: MusicApp */
    public enum MediaLibraryState {
        IDLE(0),
        VALIDATING(1),
        INITIAL_IMPORT_IN_PROGRESS(2),
        IMPORT_IN_PROGRESS(3),
        INITIALIZED(4),
        ERROR(5),
        ITEMS_INITIALIZED(6),
        CONTAINERS_INITIALIZED(7),
        TASTES_INITIALIZED(8),
        LYRICS_INITIALIZED(9),
        RESET_SYNC_IMPORT_IN_PROGRESS(10);

        private static MediaLibraryState[] allValues = values();
        private final int state;

        MediaLibraryState(int i10) {
            this.state = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        AddToFavoritesBehaviorUndecided(0),
        AddToFavoritesBehaviorAddToLibrary(1),
        AddToFavoritesBehaviorAddToFavoritesPlaylistOnly(2);

        private static a[] allValues = values();
        private final int type;

        a(int i10) {
            this.type = i10;
        }

        public static a a(int i10) {
            return allValues[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        AddToPlaylistBehaviorUndecided(0),
        AddToPlaylistBehaviorAddToLibrary(1),
        AddToPlaylistBehaviorAddToPlaylistOnly(2);

        private static b[] allValues = values();
        private final int type;

        b(int i10) {
            this.type = i10;
        }

        public static b a(int i10) {
            return allValues[i10];
        }

        public final int e() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        Unknown(0),
        Item(1),
        Screenshot(2),
        Chapter(3),
        ArtistHero(4),
        Playlist(5);

        private final int type;

        c(int i10) {
            this.type = i10;
        }

        public final int a() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum d {
        SourceNone(0),
        SourceLibraryPage(1),
        SourceStorePage(2);

        private int sourceType;

        d(int i10) {
            this.sourceType = i10;
        }

        public final int a() {
            return this.sourceType;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum e {
        EntityTypeUnknown(-1),
        EntityTypeTrack(0),
        EntityTypeContainer(1),
        EntityTypeArtist(2),
        EntityTypeGenre(3),
        EntityTypeAlbum(4),
        EntityTypeComposer(5),
        EntityTypeStoreLink(6),
        EntityTypeAlbumArtist(7),
        EntityTypeLibraryProperty(8),
        EntityTypeContainerItem(9),
        EntityTypePerson(10),
        EntityTypeContainerItemPerson(11);

        private static e[] allValues = values();
        private final int entityType;

        e(int i10) {
            this.entityType = i10;
        }

        public static e a(int i10) {
            e eVar = EntityTypeUnknown;
            for (e eVar2 : allValues) {
                if (eVar2.entityType == i10) {
                    return eVar2;
                }
            }
            return eVar;
        }

        public final int e() {
            return this.entityType;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum f {
        Unknown(0),
        None(1),
        Liked(2),
        Unliked(3);

        private static f[] allValues = values();
        private int state;

        f(int i10) {
            this.state = i10;
        }

        public static f a(int i10) {
            return allValues[i10];
        }

        public final int e() {
            return this.state;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum g {
        Undefined(0),
        InitialLoad(1),
        Push(2),
        UserInitiatedPoll(3),
        PeriodicPoll(4),
        PeriodicReload(5),
        UserInitiatedReload(6),
        AppLaunchPoll(7),
        EditInitiatedPoll(8),
        EditErrorReload(9),
        SubscribedPlaylistPoll(10),
        SubscribedPlaylistTTL(11),
        SubscribedPlaylistManual(12),
        DeferredPush(13),
        ForcePins(14);

        private int reason;

        g(int i10) {
            this.reason = i10;
        }

        public final int a() {
            return this.reason;
        }
    }

    Xh.b A();

    m<com.apple.android.medialibrary.results.c> B(a aVar);

    m<l> C(M6.d dVar, N6.g gVar);

    m<l> D(List<M6.d> list, N6.g gVar);

    m<l> F(M6.d dVar, N6.g gVar);

    m<l> G(N6.g gVar);

    m<l> H(M6.d dVar, N6.g gVar);

    m<com.apple.android.medialibrary.results.c> I(b bVar);

    m<l> K(N6.g gVar);

    m<l> L(N6.g gVar);

    m<l> M(M6.d dVar, N6.g gVar);

    m<l> N(M6.d dVar, N6.g gVar);

    m<l> O(N6.g gVar);

    m<l> P(M6.d dVar);

    m<l> Q(M6.d dVar, N6.g gVar);

    m<l> R(N6.g gVar);

    Xh.b S();

    m a(ArrayList arrayList);

    m b(List list, List list2);

    h c();

    m<l> d(M6.d dVar, N6.g gVar);

    m<l> e(M6.d dVar, N6.g gVar);

    Xh.c f();

    m<l> g(N6.g gVar);

    m<l> h(N6.g gVar);

    Xh.c i();

    boolean isReady();

    m<l> j(Map<e, N6.g> map);

    m<l> k(M6.d dVar, N6.g gVar);

    m<com.apple.android.medialibrary.results.c> m(M6.d dVar, boolean z10);

    SVMediaLibrary.SVMediaLibraryPtr n();

    m<SVMediaError> o(boolean z10);

    m<Boolean> p(N6.g gVar);

    m<p434v6.a> q(List<M6.d> list);

    boolean r();

    m<com.apple.android.medialibrary.results.c> s(List<M6.d> list, List<CollectionItemView> list2);

    MediaLibraryState state();

    m<l> t(M6.d dVar, N6.g gVar);

    m<SVMediaError> u(M6.d dVar, d dVar2);

    m<l> v(N6.g gVar);

    m<p434v6.a> w(List<M6.d> list, c cVar, boolean z10);

    m<l> x(M6.d dVar);

    Xh.b y();
}
