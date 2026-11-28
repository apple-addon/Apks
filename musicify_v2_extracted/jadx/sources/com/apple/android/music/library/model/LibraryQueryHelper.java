package com.apple.android.music.library.model;

import Dh.g;
import Gj.v;
import H.C1151a;
import Ih.s;
import Ih.w;
import J3.G;
import J3.H;
import Mh.k;
import Mh.n;
import Mh.p;
import N6.c;
import N6.d;
import N6.e;
import N6.f;
import N6.h;
import N6.j;
import Oh.o;
import android.util.Pair;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.i;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p202ja.L0;
import p202ja.Y;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryQueryHelper {
    private static final String TAG = "LibraryQueryHelper";
    private LibraryState currentLibraryState;
    private final boolean isDownloadedMusicMode;
    private final boolean isInLibraryItemsOnly;

    /* JADX INFO: renamed from: com.apple.android.music.library.model.LibraryQueryHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass1 implements g<Integer, zk.a<Boolean>> {
        final /* synthetic */ boolean val$isDownloadedMode;
        final /* synthetic */ List val$sectionsToCheck;

        public AnonymousClass1(List list, boolean z10) {
            this.val$sectionsToCheck = list;
            this.val$isDownloadedMode = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean lambda$apply$0(LibrarySections librarySections, Throwable th2) throws Throwable {
            Objects.toString(librarySections);
            return Boolean.FALSE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Dh.g
        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public zk.a<Boolean> mo3apply(Integer num) throws Exception {
            final LibrarySections librarySections = (LibrarySections) this.val$sectionsToCheck.get(num.intValue());
            h.a aVarD = LibraryQueryHelper.d(librarySections, this.val$isDownloadedMode);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                n nVar = new n(((com.apple.android.medialibrary.library.a) mediaLibraryD0).p(aVarD.a()).l(Wh.a.f25062c), new g() { // from class: com.apple.android.music.library.model.b
                    @Override // Dh.g
                    /* JADX INFO: renamed from: apply */
                    public final Object mo3apply(Object obj) {
                        return LibraryQueryHelper.AnonymousClass1.lambda$apply$0(librarySections, (Throwable) obj);
                    }
                });
                return nVar instanceof Gh.a ? ((Gh.a) nVar).c() : new p(nVar);
            }
            Objects.toString(librarySections);
            k kVarG = m.g(Boolean.FALSE);
            return kVarG instanceof Gh.a ? ((Gh.a) kVarG).c() : new p(kVarG);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.model.LibraryQueryHelper$3, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$library$model$LibrarySections;
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$library$model$LibraryState;

        static {
            int[] iArr = new int[LibraryState.values().length];
            $SwitchMap$com$apple$android$music$library$model$LibraryState = iArr;
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibraryState[LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibraryState[LibraryState.LIBRARY_EDIT_CATEGORIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibraryState[LibraryState.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibraryState[LibraryState.LIBRARY_EDIT_PINS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibraryState[LibraryState.DOWNLOADED_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[LibrarySections.values().length];
            $SwitchMap$com$apple$android$music$library$model$LibrarySections = iArr2;
            try {
                iArr2[LibrarySections.MADEFORYOU.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.PLAYLISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.ALBUMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.ARTISTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.COMPILATIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.SONGS.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.MUSICVIDEOS.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.GENRES.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.COMPOSERS.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.SHOWS.ordinal()] = 10;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$apple$android$music$library$model$LibrarySections[LibrarySections.DOWNLOADED.ordinal()] = 11;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public LibraryQueryHelper(boolean z10) {
        this.currentLibraryState = LibraryState.NORMAL;
        this.isDownloadedMusicMode = z10;
        this.isInLibraryItemsOnly = true;
    }

    private static void addLibraryAndMoviesRestrictions(h.a aVar) {
        d dVar = new d();
        try {
            int libraryMoviesCurrentSettingRatingLevel = getLibraryMoviesCurrentSettingRatingLevel();
            if (libraryMoviesCurrentSettingRatingLevel < 0 || libraryMoviesCurrentSettingRatingLevel > 1000) {
                throw new A6.b("Illegal tvShows rank");
            }
            dVar.f13147a.setRestrictedMoviesRank(libraryMoviesCurrentSettingRatingLevel);
            int libraryShowsCurrentSettingRatingLevel = getLibraryShowsCurrentSettingRatingLevel();
            if (libraryShowsCurrentSettingRatingLevel < 0 || libraryShowsCurrentSettingRatingLevel > 1000) {
                throw new A6.b("Illegal tvShows rank");
            }
            dVar.f13147a.setRestrictedTVShowsRank(libraryShowsCurrentSettingRatingLevel);
            aVar.f13180e = dVar;
        } catch (A6.b unused) {
        }
    }

    private static void addLibraryMovieRatingsParams(h.a aVar) {
        d dVar = new d();
        try {
            int libraryMoviesCurrentSettingRatingLevel = getLibraryMoviesCurrentSettingRatingLevel();
            if (libraryMoviesCurrentSettingRatingLevel < 0 || libraryMoviesCurrentSettingRatingLevel > 1000) {
                throw new A6.b("Illegal tvShows rank");
            }
            dVar.f13147a.setRestrictedMoviesRank(libraryMoviesCurrentSettingRatingLevel);
            aVar.f13180e = dVar;
        } catch (A6.b unused) {
        }
    }

    private void addLibrarySectionIfNotAdded(List<LibrarySections> list, LibrarySections librarySections) {
        if (list == null || librarySections == null || list.contains(librarySections)) {
            return;
        }
        list.add(librarySections);
    }

    private static void addLibraryShowsRatingsParams(h.a aVar) {
        d dVar = new d();
        try {
            int libraryShowsCurrentSettingRatingLevel = getLibraryShowsCurrentSettingRatingLevel();
            if (libraryShowsCurrentSettingRatingLevel < 0 || libraryShowsCurrentSettingRatingLevel > 1000) {
                throw new A6.b("Illegal tvShows rank");
            }
            dVar.f13147a.setRestrictedTVShowsRank(libraryShowsCurrentSettingRatingLevel);
            aVar.f13180e = dVar;
        } catch (A6.b unused) {
        }
    }

    private m<List<LibrarySections>> checkAndRemoveEmptySections(boolean z10, final List<LibrarySections> list, List<LibrarySections> list2) {
        final ArrayList arrayList = new ArrayList();
        for (LibrarySections librarySections : list2) {
            if (list.contains(librarySections)) {
                arrayList.add(librarySections);
            }
        }
        return arrayList.isEmpty() ? m.g(list) : getLibraryNonEmptySectionsSingle(arrayList, z10).h(new g<List<Boolean>, List<LibrarySections>>() { // from class: com.apple.android.music.library.model.LibraryQueryHelper.2
            @Override // Dh.g
            /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public List<LibrarySections> mo3apply(List<Boolean> list3) throws Exception {
                for (int i10 = 0; i10 < list3.size(); i10++) {
                    if (list3.get(i10).booleanValue()) {
                        list.remove(arrayList.get(i10));
                    }
                }
                return list;
            }
        });
    }

    public static /* bridge */ /* synthetic */ h.a d(LibrarySections librarySections, boolean z10) {
        return populateDownloadedQueryParams(librarySections, z10, false, true, false);
    }

    private m<List<LibrarySections>> doEmptyCheckIfNeeded(List<LibrarySections> list, LibraryState libraryState) {
        BagConfig bagConfigB = C1151a.b();
        boolean z10 = true;
        boolean zIsVideoSupported = bagConfigB != null ? bagConfigB.getIsVideoSupported() : true;
        if (libraryState != LibraryState.DOWNLOADED_MUSIC && libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            z10 = false;
        }
        int i10 = AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState[libraryState.ordinal()];
        if (i10 != 3) {
            return (i10 == 4 || i10 == 5) ? checkAndRemoveEmptySections(z10, list, getLibrarySectionsToRemoveIfEmpty(zIsVideoSupported)) : getLibraryNonEmptySectionsSingle(list, z10).h(getFunctionToMap(zIsVideoSupported, list, libraryState));
        }
        if (zIsVideoSupported) {
            return m.g(list);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(LibrarySections.SHOWS);
        arrayList.add(LibrarySections.MUSICVIDEOS);
        return checkAndRemoveEmptySections(z10, list, arrayList);
    }

    public static int getDefaultSortPreferenceForSection(LibrarySections librarySections) {
        int i10 = AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections[librarySections.ordinal()];
        return (i10 == 1 || i10 == 2) ? Oa.d.BY_PLAYLIST_TYPE.getPosition() : Oa.d.BY_TITLE.getPosition();
    }

    private g<List<Boolean>, List<LibrarySections>> getFunctionToMap(final boolean z10, final List<LibrarySections> list, final LibraryState libraryState) {
        return new g() { // from class: com.apple.android.music.library.model.a
            @Override // Dh.g
            /* JADX INFO: renamed from: apply */
            public final Object mo3apply(Object obj) {
                return this.f44045a.lambda$getFunctionToMap$2(list, z10, libraryState, (List) obj);
            }
        };
    }

    public static int getLibraryMoviesCurrentSettingRatingLevel() {
        L0 l10 = L0.f60507a;
        Integer numQ = v.q((String) L0.a().d(L0.f60512f, ""));
        if (numQ != null) {
            return numQ.intValue();
        }
        return 900;
    }

    private m<l> getLibraryRecentlyAddedOrDownloaded(LibraryState libraryState, boolean z10) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibraryImp instance null!!");
        }
        boolean z11 = true;
        if (libraryState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            i iVarO = i.o(null, true, null);
            iVarO.release();
            return m.g(iVarO);
        }
        if (libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST && libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            z11 = false;
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).j(getRecentlyAddedOrDownloadedQueryParams(z11, z10, this.isDownloadedMusicMode, libraryState));
    }

    public static N6.l getLibrarySectionSortDescriptor(LibrarySections librarySections) {
        N6.l.a aVar = N6.l.a.NONE;
        N6.l lVarA = N6.l.a(aVar);
        int iH = Y.h(librarySections);
        if (iH == -1) {
            iH = getDefaultSortPreferenceForSection(librarySections);
        }
        if (iH == Oa.d.BY_TITLE.getPosition()) {
            return N6.l.a(N6.l.a.BY_TITLE);
        }
        if (iH == Oa.d.BY_ARTIST.getPosition()) {
            return new N6.l(N6.l.a.BY_ARTIST_NAME, N6.l.b.ASCENDING_ORDER);
        }
        if (iH == Oa.d.BY_PLAYLIST_TYPE.getPosition()) {
            return N6.l.a(aVar);
        }
        if (iH == Oa.d.BY_OLDEST_FIRST.getPosition()) {
            return new N6.l(N6.l.a.BY_DATE_RELEASED, N6.l.b.ASCENDING_ORDER);
        }
        if (iH == Oa.d.BY_NEWEST_FIRST.getPosition()) {
            return new N6.l(N6.l.a.BY_DATE_RELEASED, N6.l.b.DESCENDING_ORDER);
        }
        if (iH == Oa.d.BY_RECENTLY_ADDED.getPosition()) {
            return new N6.l(N6.l.a.BY_DATE_ADDED, N6.l.b.DESCENDING_ORDER);
        }
        if (iH == Oa.d.BY_RECENTLY_PLAYED.getPosition()) {
            return new N6.l(N6.l.a.BY_DATE_PLAYED, N6.l.b.DESCENDING_ORDER);
        }
        if (iH == Oa.d.BY_RECENTLY_DOWNLOADED.getPosition()) {
            return new N6.l(N6.l.a.BY_RECENTLY_DOWNLOADED, N6.l.b.DESCENDING_ORDER);
        }
        return iH == Oa.d.BY_RECENTLY_UPDATED.getPosition() ? new N6.l(N6.l.a.BY_DATE_MODIFIED, N6.l.b.DESCENDING_ORDER) : lVarA;
    }

    public static int getLibraryShowsCurrentSettingRatingLevel() {
        L0 l10 = L0.f60507a;
        Integer numQ = v.q((String) L0.a().d(L0.f60513g, ""));
        if (numQ != null) {
            return numQ.intValue();
        }
        return 900;
    }

    private static HashMap<MediaLibrary.e, N6.g> getRecentlyAddedOrDownloadedQueryParams(boolean z10, boolean z11, boolean z12, LibraryState libraryState) {
        N6.a.b bVar = new N6.a.b();
        bVar.b(N6.a.EnumC0127a.ALBUM);
        bVar.b(N6.a.EnumC0127a.COMPILATION);
        bVar.e(N6.g.c.MediaTypeSong);
        bVar.c(N6.g.c.MediaTypeMusicVideo);
        if (!z10) {
            bVar.c(N6.g.c.MediaTypeMovie);
            bVar.c(N6.g.c.MediaTypeTVShow);
        }
        bVar.f13177b = new j(66);
        addLibraryAndMoviesRestrictions(bVar);
        N6.l.a aVar = z11 ? N6.l.a.BY_RECENTLY_ADDED : N6.l.a.BY_RECENTLY_DOWNLOADED;
        N6.l.b bVar2 = N6.l.b.DESCENDING_ORDER;
        bVar.f13176a = new N6.l(aVar, bVar2);
        bVar.f13138o = z12 ? N6.g.a.Downloaded : N6.g.a.None;
        addLibraryAndMoviesRestrictions(bVar);
        N6.i.a aVar2 = new N6.i.a();
        aVar2.f13176a = new N6.l(z11 ? N6.l.a.BY_RECENTLY_ADDED : N6.l.a.BY_RECENTLY_DOWNLOADED, bVar2);
        aVar2.f13177b = new j(66);
        aVar2.f13178c = z12 ? N6.g.a.Downloaded : N6.g.a.None;
        boolean z13 = true;
        aVar2.f13197p = true;
        aVar2.f13195n = true;
        if (!z11 && libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST && libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            z13 = false;
        }
        aVar2.f13199r = z13;
        HashMap<MediaLibrary.e, N6.g> map = new HashMap<>();
        map.put(MediaLibrary.e.EntityTypeAlbum, bVar.a());
        map.put(MediaLibrary.e.EntityTypeContainer, aVar2.a());
        return map;
    }

    public static m<Boolean> isEmptyCollaborationPlaylists() {
        N6.i.a aVar = new N6.i.a();
        aVar.f13178c = N6.g.a.None;
        aVar.b(N6.i.b.COLLABORATIVE_PLAYLISTS);
        aVar.f13199r = false;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).p(aVar.a());
    }

    public static m<Boolean> isEntityEmpty(LibrarySections librarySections, boolean z10) {
        Objects.toString(librarySections);
        return isEntityEmpty(librarySections, z10, false, false, false);
    }

    public static m<Boolean> isLibraryEmpty(boolean z10, LibraryState libraryState) {
        h.a aVarPopulateItemQueryParams = populateItemQueryParams(z10, libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return m.m(((com.apple.android.medialibrary.library.a) mediaLibraryD0).p(aVarPopulateItemQueryParams.a()).i(p502yh.a.a()), isEntityEmpty(LibrarySections.PLAYLISTS, libraryState == LibraryState.DOWNLOADED_MUSIC).i(p502yh.a.a()), new H());
    }

    public static m<Boolean> isRecentlyAddedEmpty() {
        HashMap<MediaLibrary.e, N6.g> recentlyAddedOrDownloadedQueryParams = getRecentlyAddedOrDownloadedQueryParams(true, true, false, LibraryState.ADD_MUSIC_TO_PLAYLIST);
        N6.g gVar = recentlyAddedOrDownloadedQueryParams.get(MediaLibrary.e.EntityTypeAlbum);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        return m.m(aVar.p(recentlyAddedOrDownloadedQueryParams.get(MediaLibrary.e.EntityTypeContainer)), aVar.p(gVar), new G(5));
    }

    private boolean isShowsRestrictedInSettings() {
        return getLibraryMoviesCurrentSettingRatingLevel() == 0 && getLibraryShowsCurrentSettingRatingLevel() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$getFunctionToMap$2(List list, boolean z10, LibraryState libraryState, List list2) throws Throwable {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i10 = 0; i10 < list2.size(); i10++) {
            if (!skipVideoForStoreFront(z10, (LibrarySections) list.get(i10), (Boolean) list2.get(i10)) && showSectionForMode(libraryState, (LibrarySections) list.get(i10), ((Boolean) list2.get(i10)).booleanValue())) {
                arrayList.add((LibrarySections) list.get(i10));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isLibraryEmpty$0(Boolean bool, Boolean bool2) throws Throwable {
        return bool.booleanValue() ? bool2 : bool;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$isRecentlyAddedEmpty$1(Boolean bool, Boolean bool2) throws Throwable {
        return Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
    }

    private static h.a populateDownloadedQueryParams(LibrarySections librarySections, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = z10 || librarySections.equals(LibrarySections.DOWNLOADED);
        switch (AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibrarySections[librarySections.ordinal()]) {
            case 1:
                N6.i.a aVar = new N6.i.a();
                aVar.b(N6.i.b.PERSONALIZED_PLAYLISTS);
                aVar.f13178c = z14 ? N6.g.a.Downloaded : N6.g.a.None;
                if (z14) {
                    aVar.f13181f = false;
                }
                return aVar;
            case 2:
                N6.i.a aVar2 = new N6.i.a();
                aVar2.f13178c = z14 ? N6.g.a.Downloaded : N6.g.a.None;
                if (z14) {
                    aVar2.f13181f = false;
                }
                return aVar2;
            case 3:
                N6.a.b bVar = new N6.a.b();
                bVar.d(N6.a.EnumC0127a.ALBUM);
                if (z14) {
                    bVar.f13138o = N6.g.a.Downloaded;
                }
                if (z12) {
                    bVar.f13139p = false;
                    bVar.b(N6.a.EnumC0127a.COMPILATION);
                }
                return bVar;
            case 4:
                N6.b.a aVar3 = new N6.b.a();
                aVar3.f13178c = z14 ? N6.g.a.Downloaded : N6.g.a.None;
                if (z12) {
                    aVar3.f13145n = false;
                }
                if (z13) {
                    aVar3.f13146o = true;
                }
                return aVar3;
            case 5:
                N6.a.b bVar2 = new N6.a.b();
                bVar2.d(N6.a.EnumC0127a.COMPILATION);
                if (z14) {
                    bVar2.f13138o = N6.g.a.Downloaded;
                }
                return bVar2;
            case 6:
                f.a aVar4 = new f.a();
                aVar4.c(N6.g.c.MediaTypeSong);
                aVar4.f13178c = z14 ? N6.g.a.Downloaded : N6.g.a.None;
                return aVar4;
            case 7:
                f.a aVar5 = new f.a();
                aVar5.c(N6.g.c.MediaTypeMusicVideo);
                aVar5.f13178c = z14 ? N6.g.a.Downloaded : N6.g.a.None;
                return aVar5;
            case 8:
                e.a aVar6 = new e.a();
                aVar6.f13178c = z14 ? N6.g.a.Downloaded : N6.g.a.None;
                return aVar6;
            case 9:
                c.a aVar7 = new c.a();
                aVar7.f13178c = z14 ? N6.g.a.Downloaded : N6.g.a.None;
                return aVar7;
            case 10:
                f.a aVar8 = new f.a();
                aVar8.c(N6.g.c.MediaTypeTVShow);
                aVar8.b(N6.g.c.MediaTypeMovie);
                addLibraryAndMoviesRestrictions(aVar8);
                aVar8.f13178c = z14 ? N6.g.a.Downloaded : N6.g.a.None;
                return aVar8;
            default:
                f.a aVar9 = new f.a();
                if (!z11) {
                    aVar9.b(N6.g.c.MediaTypeMovie);
                    aVar9.b(N6.g.c.MediaTypeTVShow);
                }
                aVar9.f13178c = N6.g.a.Downloaded;
                if (z14) {
                    aVar9.f13181f = false;
                }
                return aVar9;
        }
    }

    private static h.a populateItemQueryParams(boolean z10, boolean z11) {
        f.a aVar = new f.a();
        aVar.c(N6.g.c.MediaTypeSong);
        aVar.b(N6.g.c.MediaTypeMusicVideo);
        if (!z11) {
            aVar.b(N6.g.c.MediaTypeMovie);
            aVar.b(N6.g.c.MediaTypeTVShow);
        }
        aVar.f13178c = z10 ? N6.g.a.Downloaded : N6.g.a.None;
        return aVar;
    }

    private void setInLibraryItemsOnlyFilterParam(h.a aVar) {
        if (this.isInLibraryItemsOnly) {
            return;
        }
        aVar.f13181f = false;
    }

    private void setOfflineFilterParamForAlbumQuery(N6.a.b bVar) {
        bVar.f13138o = this.isDownloadedMusicMode ? N6.g.a.Downloaded : N6.g.a.None;
    }

    private boolean shouldQueryFavoritesOnly(LibrarySections librarySections, boolean z10) {
        boolean z11 = false;
        boolean z12 = this.currentLibraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST;
        if (z10 && !z12) {
            z11 = true;
        }
        Objects.toString(librarySections);
        return z11;
    }

    private boolean skipVideoForStoreFront(boolean z10, LibrarySections librarySections, Boolean bool) {
        if (z10 || !bool.booleanValue()) {
            return false;
        }
        return librarySections == LibrarySections.MUSICVIDEOS || librarySections == LibrarySections.SHOWS;
    }

    public m<l> getAllDownloadedArtists() {
        N6.b.a aVar = new N6.b.a();
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        N6.g.c cVar = N6.g.c.MediaTypeMusicVideo;
        aVar.f13144m = cVar.a() | aVar.f13144m;
        aVar.f13176a = getLibrarySectionSortDescriptor(LibrarySections.ARTISTS);
        aVar.f13145n = false;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).h(new N6.b(aVar));
    }

    public m<l> getAllDownloadedAssets() {
        f.a aVar = new f.a();
        aVar.c(N6.g.c.MediaTypeSong);
        aVar.b(N6.g.c.MediaTypeMusicVideo);
        aVar.b(N6.g.c.MediaTypeMovie);
        aVar.b(N6.g.c.MediaTypeTVShow);
        aVar.f13181f = false;
        aVar.f13178c = N6.g.a.Downloaded;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(new f(aVar));
    }

    public m<l> getAllDownloadedEpisodes() {
        f.a aVar = new f.a();
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        aVar.c(N6.g.c.MediaTypeTVShow);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(new f(aVar));
    }

    public m<l> getAllDownloadedMovies() {
        f.a aVar = new f.a();
        aVar.c(N6.g.c.MediaTypeMovie);
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        f fVar = new f(aVar);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return mediaLibraryD0 == null ? A6.m.a("MediaLibrary instance null") : ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(fVar);
    }

    public m<Long> getAllDownloadedSongsFileSize() {
        f.a aVar = new f.a();
        aVar.b(N6.g.c.MediaTypeMovie);
        aVar.b(N6.g.c.MediaTypeTVShow);
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        f fVar = new f(aVar);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        if (!aVar2.r()) {
            return m.e(new A6.b("getTotalDownloadedSpace error, state = " + aVar2.f37779h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar2.f37778g;
        F6.l lVar = new F6.l(((AtomicInteger) aVar2.f37776e.f3194a).getAndIncrement(), "l", aVar2);
        lVar.f3937g = sVMediaLibraryPtr;
        lVar.f3936f = fVar;
        ExecutorService executorService = F6.n.f3939e;
        o oVar = Wh.a.f25060a;
        Mh.o oVarL = lVar.l(new Oh.d(executorService));
        E6.a aVar3 = aVar2.f37775d;
        return new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(lVar, aVar3)), new G6.h(lVar, aVar3)), new G6.j(lVar, aVar3));
    }

    public m<l> getArtistAlbums(long j10) {
        M6.d dVarH = F9.o.h(6, j10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).t(dVarH, getArtistAlbumsParams());
    }

    public N6.g getArtistAlbumsParams() {
        N6.a.b bVar = new N6.a.b();
        bVar.e(N6.g.c.MediaTypeSong);
        bVar.d(N6.a.EnumC0127a.ALBUM);
        bVar.b(N6.a.EnumC0127a.COMPILATION);
        LibrarySections librarySections = LibrarySections.ARTISTS;
        bVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        bVar.f13185j = Y.n(librarySections);
        setOfflineFilterParamForAlbumQuery(bVar);
        setInLibraryItemsOnlyFilterParam(bVar);
        return bVar.a();
    }

    public m<l> getComposerAlbums(long j10) {
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeComposer, M6.d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).H(dVar, getComposerAlbumsParams());
    }

    public N6.g getComposerAlbumsParams() {
        N6.a.b bVar = new N6.a.b();
        bVar.f13176a = N6.l.a(N6.l.a.NONE);
        setOfflineFilterParamForAlbumQuery(bVar);
        N6.a.EnumC0127a enumC0127a = N6.a.EnumC0127a.COMPILATION;
        bVar.b(enumC0127a);
        LibrarySections librarySections = LibrarySections.COMPOSERS;
        bVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        bVar.f13185j = Y.n(librarySections);
        bVar.d(N6.a.EnumC0127a.ALBUM);
        bVar.b(enumC0127a);
        return bVar.a();
    }

    public m<l> getDownloadedSongsForAlbum(long j10) {
        f.a aVar = new f.a();
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        aVar.c(N6.g.c.MediaTypeSong);
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeAlbum, M6.d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).d(dVar, new f(aVar));
    }

    public m<l> getGenreAlbums(long j10) {
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeGenre, M6.d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).M(dVar, getGenreAlbumsParams());
    }

    public N6.g getGenreAlbumsParams() {
        N6.a.b bVar = new N6.a.b();
        bVar.f13176a = N6.l.a(N6.l.a.NONE);
        setOfflineFilterParamForAlbumQuery(bVar);
        LibrarySections librarySections = LibrarySections.GENRES;
        bVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        bVar.f13185j = Y.n(librarySections);
        bVar.f13139p = false;
        bVar.b(N6.a.EnumC0127a.COMPILATION);
        bVar.c(N6.g.c.MediaTypeMovie);
        bVar.c(N6.g.c.MediaTypeMusicVideo);
        bVar.c(N6.g.c.MediaTypeTVShow);
        bVar.c(N6.g.c.MediaTypeSong);
        return bVar.a();
    }

    public m<l> getLibraryAlbums() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).v(getLibraryAlbumsParams());
    }

    public N6.g getLibraryAlbumsParams() {
        N6.a.b bVar = new N6.a.b();
        bVar.d(N6.a.EnumC0127a.ALBUM);
        bVar.b(N6.a.EnumC0127a.COMPILATION);
        bVar.e(N6.g.c.MediaTypeSong);
        bVar.c(N6.g.c.MediaTypeMusicVideo);
        bVar.f13139p = false;
        setOfflineFilterParamForAlbumQuery(bVar);
        setInLibraryItemsOnlyFilterParam(bVar);
        LibrarySections librarySections = LibrarySections.ALBUMS;
        bVar.f13185j = shouldQueryFavoritesOnly(librarySections, Y.e(librarySections));
        bVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        return bVar.a();
    }

    public m<l> getLibraryArtists() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).h(getLibraryArtistsParams());
    }

    public N6.g getLibraryArtistsParams() {
        N6.b.a aVar = new N6.b.a();
        setOfflineFilterParam(aVar);
        LibrarySections librarySections = LibrarySections.ARTISTS;
        aVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        aVar.f13185j = shouldQueryFavoritesOnly(librarySections, Y.e(librarySections));
        N6.g.c cVar = N6.g.c.MediaTypeMusicVideo;
        aVar.f13144m = cVar.a() | aVar.f13144m;
        aVar.f13145n = false;
        return new N6.b(aVar);
    }

    public m<l> getLibraryCompilations() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).v(getLibraryCompilationsParams());
    }

    public N6.g getLibraryCompilationsParams() {
        N6.a.b bVar = new N6.a.b();
        bVar.d(N6.a.EnumC0127a.COMPILATION);
        bVar.e(N6.g.c.MediaTypeMusicVideo);
        bVar.c(N6.g.c.MediaTypeSong);
        LibrarySections librarySections = LibrarySections.COMPILATIONS;
        bVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        bVar.f13185j = shouldQueryFavoritesOnly(librarySections, Y.e(librarySections));
        setOfflineFilterParamForAlbumQuery(bVar);
        return bVar.a();
    }

    public m<l> getLibraryComposers() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).L(getLibraryComposersParams());
    }

    public N6.g getLibraryComposersParams() {
        c.a aVar = new c.a();
        setOfflineFilterParam(aVar);
        aVar.f13176a = getLibrarySectionSortDescriptor(LibrarySections.COMPOSERS);
        return aVar.a();
    }

    public m<l> getLibraryGenres() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).O(getLibraryGenresParams());
    }

    public N6.g getLibraryGenresParams() {
        e.a aVar = new e.a();
        setOfflineFilterParam(aVar);
        aVar.f13176a = getLibrarySectionSortDescriptor(LibrarySections.GENRES);
        return aVar.a();
    }

    public m<l> getLibraryMadeForYou(long j10, N6.i.b bVar) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).R(getLibraryMadeForYouParams(j10, bVar));
    }

    public N6.g getLibraryMadeForYouParams(long j10, N6.i.b bVar) {
        N6.i.a aVar = new N6.i.a();
        setOfflineFilterParam(aVar);
        aVar.f13181f = true;
        aVar.f13197p = true;
        aVar.b(N6.i.b.PERSONALIZED_PLAYLISTS);
        LibrarySections librarySections = LibrarySections.MADEFORYOU;
        aVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        aVar.f13185j = shouldQueryFavoritesOnly(librarySections, Y.e(librarySections));
        return aVar.a();
    }

    public m<l> getLibraryMovies() {
        f.a aVar = new f.a();
        addLibraryMovieRatingsParams(aVar);
        aVar.c(N6.g.c.MediaTypeMovie);
        setOfflineFilterParam(aVar);
        aVar.f13176a = getLibrarySectionSortDescriptor(LibrarySections.SHOWS);
        f fVar = new f(aVar);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return mediaLibraryD0 == null ? A6.m.a("MediaLibrary instance null") : ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(fVar);
    }

    public m<l> getLibraryMusicVideos() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(getLibraryMusicVideosParams());
    }

    public N6.g getLibraryMusicVideosParams() {
        f.a aVar = new f.a();
        aVar.c(N6.g.c.MediaTypeMusicVideo);
        setOfflineFilterParam(aVar);
        LibrarySections librarySections = LibrarySections.MUSICVIDEOS;
        aVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        aVar.f13185j = shouldQueryFavoritesOnly(librarySections, Y.e(librarySections));
        return new f(aVar);
    }

    public m<List<Boolean>> getLibraryNonEmptySectionsSingle(List<LibrarySections> list, boolean z10) {
        p522zh.c sVar;
        p522zh.c cVar;
        int size = list.size();
        int i10 = p522zh.c.f87519a;
        if (size < 0) {
            throw new IllegalArgumentException(F9.c.a(size, "count >= 0 required but it was "));
        }
        if (size == 0) {
            cVar = Ih.f.f7702b;
        } else {
            if (size == 1) {
                sVar = new Ih.l(0);
            } else {
                if (((long) 0) + ((long) (size - 1)) > 2147483647L) {
                    throw new IllegalArgumentException("Integer overflow");
                }
                sVar = new s(size);
            }
            cVar = sVar;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(list, z10);
        cVar.getClass();
        com.apple.android.music.library3.librarypin.j.i(8, "maxConcurrency");
        com.apple.android.music.library3.librarypin.j.i(1, "prefetch");
        return new w(new Ih.d(cVar, anonymousClass1, Rh.e.IMMEDIATE));
    }

    public m<l> getLibraryPins() {
        return getLibraryPins(this.currentLibraryState);
    }

    public m<l> getLibraryPlaylists(long j10, List<N6.i.b> list, boolean z10) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).R(getLibraryPlaylistsParams(j10, list, z10));
    }

    public N6.g getLibraryPlaylistsParams(long j10, List<N6.i.b> list) {
        return getLibraryPlaylistsParams(j10, list, false);
    }

    public m<l> getLibraryRecentPlaylists(long j10, int i10) {
        N6.i.a aVar = new N6.i.a();
        aVar.f13176a = new N6.l(N6.l.a.BY_DATE_MODIFIED, N6.l.b.DESCENDING_ORDER);
        aVar.b(N6.i.b.USER_CREATED_PLAYLISTS);
        N6.i.b bVar = N6.i.b.COLLABORATIVE_PLAYLISTS;
        aVar.f13196o = bVar.a() | aVar.f13196o;
        setOfflineFilterParam(aVar);
        if (this.isDownloadedMusicMode) {
            aVar.f13181f = false;
        }
        aVar.f13194m = j10;
        aVar.f13177b = new j(i10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).R(aVar.a());
    }

    public m<l> getLibraryRecentlyAdded(LibraryState libraryState) {
        return getLibraryRecentlyAddedOrDownloaded(libraryState, true);
    }

    public m<l> getLibraryRecentlyDownloaded(LibraryState libraryState) {
        return getLibraryRecentlyAddedOrDownloaded(libraryState, false);
    }

    public List<LibrarySections> getLibrarySectionsToRemoveIfEmpty(boolean z10) {
        ArrayList arrayList = new ArrayList();
        List<Pair<Integer, Boolean>> listL = Y.l();
        if (listL == null) {
            arrayList.add(LibrarySections.MADEFORYOU);
            break;
        }
        Iterator<Pair<Integer, Boolean>> it = listL.iterator();
        do {
            if (!it.hasNext()) {
                arrayList.add(LibrarySections.MADEFORYOU);
                break;
            }
        } while (LibrarySections.getItemAtPosition(((Integer) it.next().first).intValue()) != LibrarySections.MADEFORYOU);
        if (z10) {
            arrayList.add(LibrarySections.DOWNLOADED);
            return arrayList;
        }
        arrayList.add(LibrarySections.SHOWS);
        arrayList.add(LibrarySections.MUSICVIDEOS);
        arrayList.add(LibrarySections.DOWNLOADED);
        return arrayList;
    }

    public m<l> getLibraryShows() {
        N6.b.a aVar = new N6.b.a();
        addLibraryShowsRatingsParams(aVar);
        setOfflineFilterParam(aVar);
        aVar.f13144m = N6.g.c.MediaTypeTVShow.a();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).K(new N6.b(aVar));
    }

    public m<l> getLibrarySongs() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(getLibrarySongsParams());
    }

    public N6.g getLibrarySongsParams() {
        f.a aVar = new f.a();
        aVar.c(N6.g.c.MediaTypeSong);
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        LibrarySections librarySections = LibrarySections.SONGS;
        aVar.f13185j = shouldQueryFavoritesOnly(librarySections, Y.e(librarySections));
        aVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        return new f(aVar);
    }

    public m<l> getMusicVideosForArtist(long j10, boolean z10) {
        f.a aVar = new f.a();
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        if (z10) {
            N6.l librarySectionSortDescriptor = getLibrarySectionSortDescriptor(LibrarySections.ARTISTS);
            if (N6.l.a.a(librarySectionSortDescriptor.f13206a.sortType()) == N6.l.a.BY_TITLE) {
                librarySectionSortDescriptor.f13206a.setSortType(N6.l.a.BY_TITLE_ONLY.e());
            }
            aVar.f13176a = librarySectionSortDescriptor;
        }
        aVar.c(N6.g.c.MediaTypeMusicVideo);
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeAlbumArtist, M6.d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).k(dVar, new f(aVar));
    }

    public m<l> getSeasonEpisodes(long j10) {
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeAlbum, M6.d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).Q(dVar, getSeasonEpisodesParams());
    }

    public N6.g getSeasonEpisodesParams() {
        f.a aVar = new f.a();
        aVar.c(N6.g.c.MediaTypeTVShow);
        setOfflineFilterParam(aVar);
        return new f(aVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public m<List<LibrarySections>> getSectionsToShow(List<LibrarySections> list, LibraryState libraryState) {
        ArrayList arrayList = new ArrayList(list);
        switch (AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState[libraryState.ordinal()]) {
            case 1:
                arrayList.remove(LibrarySections.SHOWS);
                addLibrarySectionIfNotAdded(arrayList, LibrarySections.PLAYLISTS);
                addLibrarySectionIfNotAdded(arrayList, LibrarySections.ARTISTS);
                addLibrarySectionIfNotAdded(arrayList, LibrarySections.ALBUMS);
                addLibrarySectionIfNotAdded(arrayList, LibrarySections.SONGS);
                addLibrarySectionIfNotAdded(arrayList, LibrarySections.MUSICVIDEOS);
                addLibrarySectionIfNotAdded(arrayList, LibrarySections.GENRES);
                addLibrarySectionIfNotAdded(arrayList, LibrarySections.COMPILATIONS);
                addLibrarySectionIfNotAdded(arrayList, LibrarySections.COMPOSERS);
                list = arrayList;
                break;
            case 2:
                arrayList.remove(LibrarySections.SHOWS);
                arrayList.remove(LibrarySections.DOWNLOADED);
                arrayList.size();
                libraryState.toString();
                list = arrayList;
                break;
            case 3:
                for (LibrarySections librarySections : LibrarySections.values()) {
                    if (!librarySections.isHidden() && !arrayList.contains(librarySections)) {
                        librarySections.setEnabled(false);
                        arrayList.add(librarySections);
                    }
                }
                arrayList.toString();
                list = arrayList;
                break;
            case 4:
            case 5:
                break;
            case 6:
                list.remove(LibrarySections.DOWNLOADED);
                LibrarySections librarySections2 = LibrarySections.CURRENTLY_DOWNLOADING;
                if (librarySections2.isHidden()) {
                    list.remove(librarySections2);
                } else {
                    addLibrarySectionIfNotAdded(list, librarySections2);
                }
                list.size();
                libraryState.toString();
                break;
            default:
                list = arrayList;
                break;
        }
        return doEmptyCheckIfNeeded(list, libraryState);
    }

    public m<l> getShowSeasons(long j10) {
        M6.d dVarH = F9.o.h(33, j10);
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).F(dVarH, getShowSeasonsParams());
    }

    public N6.g getShowSeasonsParams() {
        N6.a.b bVar = new N6.a.b();
        bVar.e(N6.g.c.MediaTypeTVShow);
        setOfflineFilterParamForAlbumQuery(bVar);
        return bVar.a();
    }

    public m<l> getUpcomingPrereleaseAlbums(int i10) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).v(getUpcomingPrereleaseAlbumsParams(i10));
    }

    public N6.g getUpcomingPrereleaseAlbumsParams(int i10) {
        N6.a.b bVar = new N6.a.b();
        bVar.d(N6.a.EnumC0127a.ALBUM);
        bVar.b(N6.a.EnumC0127a.COMPILATION);
        bVar.e(N6.g.c.MediaTypeSong);
        bVar.c(N6.g.c.MediaTypeMusicVideo);
        bVar.f13139p = false;
        bVar.f13140q = true;
        bVar.f13176a = new N6.l(N6.l.a.BY_EXPECTED_RELEASE_DATE, N6.l.b.ASCENDING_ORDER);
        bVar.f13177b = new j(i10);
        return bVar.a();
    }

    public void setCurrentLibraryState(LibraryState libraryState) {
        this.currentLibraryState = libraryState;
    }

    public void setOfflineFilterParam(h.a aVar) {
        aVar.f13178c = this.isDownloadedMusicMode ? N6.g.a.Downloaded : N6.g.a.None;
    }

    public boolean showSectionForMode(LibraryState libraryState, LibrarySections librarySections, boolean z10) {
        int i10 = AnonymousClass3.$SwitchMap$com$apple$android$music$library$model$LibraryState[libraryState.ordinal()];
        if (i10 == 1) {
            if (librarySections == LibrarySections.SHOWS) {
                return false;
            }
            return !z10;
        }
        if (i10 == 2) {
            if (librarySections == LibrarySections.SHOWS || librarySections == LibrarySections.DOWNLOADED) {
                return false;
            }
            return !z10;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 6 || librarySections == LibrarySections.DOWNLOADED) {
                    return false;
                }
                if (librarySections == LibrarySections.SHOWS) {
                    return (isShowsRestrictedInSettings() || z10) ? false : true;
                }
                return !z10;
            }
            if (librarySections == LibrarySections.SHOWS) {
                return !isShowsRestrictedInSettings();
            }
        }
        return true;
    }

    private m<l> getLibraryPins(LibraryState libraryState) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibraryImp instance null!!");
        }
        if (libraryState != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).l0(this.isDownloadedMusicMode);
        }
        i iVarO = i.o(null, true, null);
        iVarO.release();
        return m.g(iVarO);
    }

    public N6.g getLibraryPlaylistsParams(long j10, List<N6.i.b> list, boolean z10) {
        N6.i.a aVar = new N6.i.a();
        setOfflineFilterParam(aVar);
        if (this.isDownloadedMusicMode) {
            aVar.f13181f = false;
        }
        aVar.f13194m = j10;
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                N6.i.b bVar = list.get(i10);
                if (bVar != null) {
                    if (i10 == 0) {
                        aVar.f13196o = bVar.a();
                    } else {
                        aVar.f13196o = bVar.a() | aVar.f13196o;
                    }
                }
            }
        }
        LibrarySections librarySections = LibrarySections.PLAYLISTS;
        aVar.f13176a = getLibrarySectionSortDescriptor(librarySections);
        aVar.f13185j = shouldQueryFavoritesOnly(librarySections, Y.e(librarySections));
        aVar.f13199r = z10;
        return aVar.a();
    }

    public static m<Boolean> isEntityEmpty(LibrarySections librarySections, boolean z10, boolean z11, boolean z12, boolean z13) {
        h.a aVarPopulateDownloadedQueryParams = populateDownloadedQueryParams(librarySections, z10, z11, true, z13);
        if (aVarPopulateDownloadedQueryParams instanceof N6.i.a) {
            ((N6.i.a) aVarPopulateDownloadedQueryParams).f13199r = z12;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).p(aVarPopulateDownloadedQueryParams.a());
    }

    public LibraryQueryHelper(boolean z10, boolean z11) {
        this.currentLibraryState = LibraryState.NORMAL;
        this.isDownloadedMusicMode = z10;
        this.isInLibraryItemsOnly = z11;
    }

    public m<l> getLibraryPlaylists(long j10, List<N6.i.b> list) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return A6.m.a("MediaLibrary instance null");
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).R(getLibraryPlaylistsParams(j10, list, false));
    }
}
