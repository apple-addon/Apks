package com.apple.android.music.library.model;

import android.util.Pair;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10522i;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.storeapi.model.BagConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p006A6.C0076b;
import p006A6.C0087m;
import p083Dh.InterfaceC0875g;
import p094E6.C1002a;
import p1000zh.AbstractC25917c;
import p1000zh.AbstractC25927m;
import p1003zk.InterfaceC25949a;
import p115F6.AbstractC1304n;
import p115F6.C1302l;
import p118F9.C1357c;
import p118F9.C1369o;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p147Gh.InterfaceC1701a;
import p149Gj.C1731v;
import p150H.C1787a;
import p188Ih.C2406d;
import p188Ih.C2408f;
import p188Ih.C2414l;
import p188Ih.C2421s;
import p188Ih.C2425w;
import p195J3.C2456G;
import p195J3.C2458H;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3757k;
import p270Mh.C3760n;
import p270Mh.C3761o;
import p270Mh.C3762p;
import p280N6.AbstractC3920h;
import p280N6.C3913a;
import p280N6.C3914b;
import p280N6.C3915c;
import p280N6.C3916d;
import p280N6.C3917e;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.C3922j;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p304Oa.EnumC4427d;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p374Rh.EnumC5433e;
import p475Wh.C7482a;
import p712ja.C19388L0;
import p712ja.C19412Y;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryQueryHelper {
    private static final String TAG = "LibraryQueryHelper";
    private LibraryState currentLibraryState;
    private final boolean isDownloadedMusicMode;
    private final boolean isInLibraryItemsOnly;

    /* JADX INFO: renamed from: com.apple.android.music.library.model.LibraryQueryHelper$1 */
    /* JADX INFO: compiled from: MusicApp */
    public class C127701 implements InterfaceC0875g<Integer, InterfaceC25949a<Boolean>> {
        final /* synthetic */ boolean val$isDownloadedMode;
        final /* synthetic */ List val$sectionsToCheck;

        public C127701(List list, boolean z10) {
            this.val$sectionsToCheck = list;
            this.val$isDownloadedMode = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Boolean lambda$apply$0(LibrarySections librarySections, Throwable th2) throws Throwable {
            Objects.toString(librarySections);
            return Boolean.FALSE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public InterfaceC25949a<Boolean> mo32311apply(Integer num) throws Exception {
            final LibrarySections librarySections = (LibrarySections) this.val$sectionsToCheck.get(num.intValue());
            AbstractC3920h.a aVarM16533d = LibraryQueryHelper.m16533d(librarySections, this.val$isDownloadedMode);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C3760n c3760n = new C3760n(((C10503a) mediaLibraryM15114d0).mo15092p(aVarM16533d.mo5990a()).m32296l(C7482a.f25399c), new InterfaceC0875g() { // from class: com.apple.android.music.library.model.b
                    @Override // p083Dh.InterfaceC0875g
                    /* JADX INFO: renamed from: apply */
                    public final Object mo32311apply(Object obj) {
                        return LibraryQueryHelper.C127701.lambda$apply$0(librarySections, (Throwable) obj);
                    }
                });
                return c3760n instanceof InterfaceC1701a ? ((InterfaceC1701a) c3760n).mo2846c() : new C3762p(c3760n);
            }
            Objects.toString(librarySections);
            C3757k c3757kM32287g = AbstractC25927m.m32287g(Boolean.FALSE);
            return c3757kM32287g instanceof InterfaceC1701a ? ((InterfaceC1701a) c3757kM32287g).mo2846c() : new C3762p(c3757kM32287g);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.model.LibraryQueryHelper$3 */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C127723 {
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

    private static void addLibraryAndMoviesRestrictions(AbstractC3920h.a aVar) {
        C3916d c3916d = new C3916d();
        try {
            int libraryMoviesCurrentSettingRatingLevel = getLibraryMoviesCurrentSettingRatingLevel();
            if (libraryMoviesCurrentSettingRatingLevel < 0 || libraryMoviesCurrentSettingRatingLevel > 1000) {
                throw new C0076b("Illegal tvShows rank");
            }
            c3916d.f13312a.setRestrictedMoviesRank(libraryMoviesCurrentSettingRatingLevel);
            int libraryShowsCurrentSettingRatingLevel = getLibraryShowsCurrentSettingRatingLevel();
            if (libraryShowsCurrentSettingRatingLevel < 0 || libraryShowsCurrentSettingRatingLevel > 1000) {
                throw new C0076b("Illegal tvShows rank");
            }
            c3916d.f13312a.setRestrictedTVShowsRank(libraryShowsCurrentSettingRatingLevel);
            aVar.f13346e = c3916d;
        } catch (C0076b unused) {
        }
    }

    private static void addLibraryMovieRatingsParams(AbstractC3920h.a aVar) {
        C3916d c3916d = new C3916d();
        try {
            int libraryMoviesCurrentSettingRatingLevel = getLibraryMoviesCurrentSettingRatingLevel();
            if (libraryMoviesCurrentSettingRatingLevel < 0 || libraryMoviesCurrentSettingRatingLevel > 1000) {
                throw new C0076b("Illegal tvShows rank");
            }
            c3916d.f13312a.setRestrictedMoviesRank(libraryMoviesCurrentSettingRatingLevel);
            aVar.f13346e = c3916d;
        } catch (C0076b unused) {
        }
    }

    private void addLibrarySectionIfNotAdded(List<LibrarySections> list, LibrarySections librarySections) {
        if (list == null || librarySections == null || list.contains(librarySections)) {
            return;
        }
        list.add(librarySections);
    }

    private static void addLibraryShowsRatingsParams(AbstractC3920h.a aVar) {
        C3916d c3916d = new C3916d();
        try {
            int libraryShowsCurrentSettingRatingLevel = getLibraryShowsCurrentSettingRatingLevel();
            if (libraryShowsCurrentSettingRatingLevel < 0 || libraryShowsCurrentSettingRatingLevel > 1000) {
                throw new C0076b("Illegal tvShows rank");
            }
            c3916d.f13312a.setRestrictedTVShowsRank(libraryShowsCurrentSettingRatingLevel);
            aVar.f13346e = c3916d;
        } catch (C0076b unused) {
        }
    }

    private AbstractC25927m<List<LibrarySections>> checkAndRemoveEmptySections(boolean z10, final List<LibrarySections> list, List<LibrarySections> list2) {
        final ArrayList arrayList = new ArrayList();
        for (LibrarySections librarySections : list2) {
            if (list.contains(librarySections)) {
                arrayList.add(librarySections);
            }
        }
        return arrayList.isEmpty() ? AbstractC25927m.m32287g(list) : getLibraryNonEmptySectionsSingle(arrayList, z10).m32293h(new InterfaceC0875g<List<Boolean>, List<LibrarySections>>() { // from class: com.apple.android.music.library.model.LibraryQueryHelper.2
            @Override // p083Dh.InterfaceC0875g
            /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public List<LibrarySections> mo32311apply(List<Boolean> list3) throws Exception {
                for (int i10 = 0; i10 < list3.size(); i10++) {
                    if (list3.get(i10).booleanValue()) {
                        list.remove(arrayList.get(i10));
                    }
                }
                return list;
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static /* bridge */ /* synthetic */ AbstractC3920h.a m16533d(LibrarySections librarySections, boolean z10) {
        return populateDownloadedQueryParams(librarySections, z10, false, true, false);
    }

    private AbstractC25927m<List<LibrarySections>> doEmptyCheckIfNeeded(List<LibrarySections> list, LibraryState libraryState) {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        boolean z10 = true;
        boolean zIsVideoSupported = bagConfigM3016b != null ? bagConfigM3016b.getIsVideoSupported() : true;
        if (libraryState != LibraryState.DOWNLOADED_MUSIC && libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            z10 = false;
        }
        int i10 = C127723.$SwitchMap$com$apple$android$music$library$model$LibraryState[libraryState.ordinal()];
        if (i10 != 3) {
            return (i10 == 4 || i10 == 5) ? checkAndRemoveEmptySections(z10, list, getLibrarySectionsToRemoveIfEmpty(zIsVideoSupported)) : getLibraryNonEmptySectionsSingle(list, z10).m32293h(getFunctionToMap(zIsVideoSupported, list, libraryState));
        }
        if (zIsVideoSupported) {
            return AbstractC25927m.m32287g(list);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(LibrarySections.SHOWS);
        arrayList.add(LibrarySections.MUSICVIDEOS);
        return checkAndRemoveEmptySections(z10, list, arrayList);
    }

    public static int getDefaultSortPreferenceForSection(LibrarySections librarySections) {
        int i10 = C127723.$SwitchMap$com$apple$android$music$library$model$LibrarySections[librarySections.ordinal()];
        return (i10 == 1 || i10 == 2) ? EnumC4427d.BY_PLAYLIST_TYPE.getPosition() : EnumC4427d.BY_TITLE.getPosition();
    }

    private InterfaceC0875g<List<Boolean>, List<LibrarySections>> getFunctionToMap(final boolean z10, final List<LibrarySections> list, final LibraryState libraryState) {
        return new InterfaceC0875g() { // from class: com.apple.android.music.library.model.a
            @Override // p083Dh.InterfaceC0875g
            /* JADX INFO: renamed from: apply */
            public final Object mo32311apply(Object obj) {
                return this.f45271a.lambda$getFunctionToMap$2(list, z10, libraryState, (List) obj);
            }
        };
    }

    public static int getLibraryMoviesCurrentSettingRatingLevel() {
        C19388L0 c19388l0 = C19388L0.f62081a;
        Integer numM2967q = C1731v.m2967q((String) C19388L0.m25696a().m25679d(C19388L0.f62086f, ""));
        if (numM2967q != null) {
            return numM2967q.intValue();
        }
        return 900;
    }

    private AbstractC25927m<AbstractC10525l> getLibraryRecentlyAddedOrDownloaded(LibraryState libraryState, boolean z10) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibraryImp instance null!!");
        }
        boolean z11 = true;
        if (libraryState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            C10522i c10522iM15158o = C10522i.m15158o(null, true, null);
            c10522iM15158o.release();
            return AbstractC25927m.m32287g(c10522iM15158o);
        }
        if (libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST && libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            z11 = false;
        }
        return ((C10503a) mediaLibraryM15114d0).mo15087j(getRecentlyAddedOrDownloadedQueryParams(z11, z10, this.isDownloadedMusicMode, libraryState));
    }

    public static C3924l getLibrarySectionSortDescriptor(LibrarySections librarySections) {
        C3924l.a aVar = C3924l.a.NONE;
        C3924l c3924lM6016a = C3924l.m6016a(aVar);
        int iM25740h = C19412Y.m25740h(librarySections);
        if (iM25740h == -1) {
            iM25740h = getDefaultSortPreferenceForSection(librarySections);
        }
        if (iM25740h == EnumC4427d.BY_TITLE.getPosition()) {
            return C3924l.m6016a(C3924l.a.BY_TITLE);
        }
        if (iM25740h == EnumC4427d.BY_ARTIST.getPosition()) {
            return new C3924l(C3924l.a.BY_ARTIST_NAME, C3924l.b.ASCENDING_ORDER);
        }
        if (iM25740h == EnumC4427d.BY_PLAYLIST_TYPE.getPosition()) {
            return C3924l.m6016a(aVar);
        }
        if (iM25740h == EnumC4427d.BY_OLDEST_FIRST.getPosition()) {
            return new C3924l(C3924l.a.BY_DATE_RELEASED, C3924l.b.ASCENDING_ORDER);
        }
        if (iM25740h == EnumC4427d.BY_NEWEST_FIRST.getPosition()) {
            return new C3924l(C3924l.a.BY_DATE_RELEASED, C3924l.b.DESCENDING_ORDER);
        }
        if (iM25740h == EnumC4427d.BY_RECENTLY_ADDED.getPosition()) {
            return new C3924l(C3924l.a.BY_DATE_ADDED, C3924l.b.DESCENDING_ORDER);
        }
        if (iM25740h == EnumC4427d.BY_RECENTLY_PLAYED.getPosition()) {
            return new C3924l(C3924l.a.BY_DATE_PLAYED, C3924l.b.DESCENDING_ORDER);
        }
        if (iM25740h == EnumC4427d.BY_RECENTLY_DOWNLOADED.getPosition()) {
            return new C3924l(C3924l.a.BY_RECENTLY_DOWNLOADED, C3924l.b.DESCENDING_ORDER);
        }
        return iM25740h == EnumC4427d.BY_RECENTLY_UPDATED.getPosition() ? new C3924l(C3924l.a.BY_DATE_MODIFIED, C3924l.b.DESCENDING_ORDER) : c3924lM6016a;
    }

    public static int getLibraryShowsCurrentSettingRatingLevel() {
        C19388L0 c19388l0 = C19388L0.f62081a;
        Integer numM2967q = C1731v.m2967q((String) C19388L0.m25696a().m25679d(C19388L0.f62087g, ""));
        if (numM2967q != null) {
            return numM2967q.intValue();
        }
        return 900;
    }

    private static HashMap<MediaLibrary.EnumC10500e, InterfaceC3919g> getRecentlyAddedOrDownloadedQueryParams(boolean z10, boolean z11, boolean z12, LibraryState libraryState) {
        C3913a.b bVar = new C3913a.b();
        bVar.m5991b(C3913a.a.ALBUM);
        bVar.m5991b(C3913a.a.COMPILATION);
        bVar.m5994e(InterfaceC3919g.c.MediaTypeSong);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeMusicVideo);
        if (!z10) {
            bVar.m5992c(InterfaceC3919g.c.MediaTypeMovie);
            bVar.m5992c(InterfaceC3919g.c.MediaTypeTVShow);
        }
        bVar.f13343b = new C3922j(66);
        addLibraryAndMoviesRestrictions(bVar);
        C3924l.a aVar = z11 ? C3924l.a.BY_RECENTLY_ADDED : C3924l.a.BY_RECENTLY_DOWNLOADED;
        C3924l.b bVar2 = C3924l.b.DESCENDING_ORDER;
        bVar.f13342a = new C3924l(aVar, bVar2);
        bVar.f13303o = z12 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
        addLibraryAndMoviesRestrictions(bVar);
        C3921i.a aVar2 = new C3921i.a();
        aVar2.f13342a = new C3924l(z11 ? C3924l.a.BY_RECENTLY_ADDED : C3924l.a.BY_RECENTLY_DOWNLOADED, bVar2);
        aVar2.f13343b = new C3922j(66);
        aVar2.f13344c = z12 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
        boolean z13 = true;
        aVar2.f13364p = true;
        aVar2.f13362n = true;
        if (!z11 && libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST && libraryState != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC) {
            z13 = false;
        }
        aVar2.f13366r = z13;
        HashMap<MediaLibrary.EnumC10500e, InterfaceC3919g> map = new HashMap<>();
        map.put(MediaLibrary.EnumC10500e.EntityTypeAlbum, bVar.mo5990a());
        map.put(MediaLibrary.EnumC10500e.EntityTypeContainer, aVar2.mo5990a());
        return map;
    }

    public static AbstractC25927m<Boolean> isEmptyCollaborationPlaylists() {
        C3921i.a aVar = new C3921i.a();
        aVar.f13344c = InterfaceC3919g.a.None;
        aVar.m6013b(C3921i.b.COLLABORATIVE_PLAYLISTS);
        aVar.f13366r = false;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15092p(aVar.mo5990a());
    }

    public static AbstractC25927m<Boolean> isEntityEmpty(LibrarySections librarySections, boolean z10) {
        Objects.toString(librarySections);
        return isEntityEmpty(librarySections, z10, false, false, false);
    }

    public static AbstractC25927m<Boolean> isLibraryEmpty(boolean z10, LibraryState libraryState) {
        AbstractC3920h.a aVarPopulateItemQueryParams = populateItemQueryParams(z10, libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return AbstractC25927m.m32288m(((C10503a) mediaLibraryM15114d0).mo15092p(aVarPopulateItemQueryParams.mo5990a()).m32294i(C25431a.m31570a()), isEntityEmpty(LibrarySections.PLAYLISTS, libraryState == LibraryState.DOWNLOADED_MUSIC).m32294i(C25431a.m31570a()), new C2458H());
    }

    public static AbstractC25927m<Boolean> isRecentlyAddedEmpty() {
        HashMap<MediaLibrary.EnumC10500e, InterfaceC3919g> recentlyAddedOrDownloadedQueryParams = getRecentlyAddedOrDownloadedQueryParams(true, true, false, LibraryState.ADD_MUSIC_TO_PLAYLIST);
        InterfaceC3919g interfaceC3919g = recentlyAddedOrDownloadedQueryParams.get(MediaLibrary.EnumC10500e.EntityTypeAlbum);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        return AbstractC25927m.m32288m(c10503a.mo15092p(recentlyAddedOrDownloadedQueryParams.get(MediaLibrary.EnumC10500e.EntityTypeContainer)), c10503a.mo15092p(interfaceC3919g), new C2456G(5));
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

    private static AbstractC3920h.a populateDownloadedQueryParams(LibrarySections librarySections, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = z10 || librarySections.equals(LibrarySections.DOWNLOADED);
        switch (C127723.$SwitchMap$com$apple$android$music$library$model$LibrarySections[librarySections.ordinal()]) {
            case 1:
                C3921i.a aVar = new C3921i.a();
                aVar.m6013b(C3921i.b.PERSONALIZED_PLAYLISTS);
                aVar.f13344c = z14 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                if (z14) {
                    aVar.f13347f = false;
                }
                return aVar;
            case 2:
                C3921i.a aVar2 = new C3921i.a();
                aVar2.f13344c = z14 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                if (z14) {
                    aVar2.f13347f = false;
                }
                return aVar2;
            case 3:
                C3913a.b bVar = new C3913a.b();
                bVar.m5993d(C3913a.a.ALBUM);
                if (z14) {
                    bVar.f13303o = InterfaceC3919g.a.Downloaded;
                }
                if (z12) {
                    bVar.f13304p = false;
                    bVar.m5991b(C3913a.a.COMPILATION);
                }
                return bVar;
            case 4:
                C3914b.a aVar3 = new C3914b.a();
                aVar3.f13344c = z14 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                if (z12) {
                    aVar3.f13310n = false;
                }
                if (z13) {
                    aVar3.f13311o = true;
                }
                return aVar3;
            case 5:
                C3913a.b bVar2 = new C3913a.b();
                bVar2.m5993d(C3913a.a.COMPILATION);
                if (z14) {
                    bVar2.f13303o = InterfaceC3919g.a.Downloaded;
                }
                return bVar2;
            case 6:
                C3918f.a aVar4 = new C3918f.a();
                aVar4.m5996c(InterfaceC3919g.c.MediaTypeSong);
                aVar4.f13344c = z14 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                return aVar4;
            case 7:
                C3918f.a aVar5 = new C3918f.a();
                aVar5.m5996c(InterfaceC3919g.c.MediaTypeMusicVideo);
                aVar5.f13344c = z14 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                return aVar5;
            case 8:
                C3917e.a aVar6 = new C3917e.a();
                aVar6.f13344c = z14 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                return aVar6;
            case 9:
                C3915c.a aVar7 = new C3915c.a();
                aVar7.f13344c = z14 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                return aVar7;
            case 10:
                C3918f.a aVar8 = new C3918f.a();
                aVar8.m5996c(InterfaceC3919g.c.MediaTypeTVShow);
                aVar8.m5995b(InterfaceC3919g.c.MediaTypeMovie);
                addLibraryAndMoviesRestrictions(aVar8);
                aVar8.f13344c = z14 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
                return aVar8;
            default:
                C3918f.a aVar9 = new C3918f.a();
                if (!z11) {
                    aVar9.m5995b(InterfaceC3919g.c.MediaTypeMovie);
                    aVar9.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
                }
                aVar9.f13344c = InterfaceC3919g.a.Downloaded;
                if (z14) {
                    aVar9.f13347f = false;
                }
                return aVar9;
        }
    }

    private static AbstractC3920h.a populateItemQueryParams(boolean z10, boolean z11) {
        C3918f.a aVar = new C3918f.a();
        aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
        if (!z11) {
            aVar.m5995b(InterfaceC3919g.c.MediaTypeMovie);
            aVar.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
        }
        aVar.f13344c = z10 ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
        return aVar;
    }

    private void setInLibraryItemsOnlyFilterParam(AbstractC3920h.a aVar) {
        if (this.isInLibraryItemsOnly) {
            return;
        }
        aVar.f13347f = false;
    }

    private void setOfflineFilterParamForAlbumQuery(C3913a.b bVar) {
        bVar.f13303o = this.isDownloadedMusicMode ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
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

    public AbstractC25927m<AbstractC10525l> getAllDownloadedArtists() {
        C3914b.a aVar = new C3914b.a();
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        InterfaceC3919g.c cVar = InterfaceC3919g.c.MediaTypeMusicVideo;
        aVar.f13309m = cVar.m6009a() | aVar.f13309m;
        aVar.f13342a = getLibrarySectionSortDescriptor(LibrarySections.ARTISTS);
        aVar.f13310n = false;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15085h(new C3914b(aVar));
    }

    public AbstractC25927m<AbstractC10525l> getAllDownloadedAssets() {
        C3918f.a aVar = new C3918f.a();
        aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
        aVar.m5995b(InterfaceC3919g.c.MediaTypeMovie);
        aVar.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
        aVar.f13347f = false;
        aVar.f13344c = InterfaceC3919g.a.Downloaded;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15084g(new C3918f(aVar));
    }

    public AbstractC25927m<AbstractC10525l> getAllDownloadedEpisodes() {
        C3918f.a aVar = new C3918f.a();
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        aVar.m5996c(InterfaceC3919g.c.MediaTypeTVShow);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15084g(new C3918f(aVar));
    }

    public AbstractC25927m<AbstractC10525l> getAllDownloadedMovies() {
        C3918f.a aVar = new C3918f.a();
        aVar.m5996c(InterfaceC3919g.c.MediaTypeMovie);
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        C3918f c3918f = new C3918f(aVar);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return mediaLibraryM15114d0 == null ? C0087m.m225a("MediaLibrary instance null") : ((C10503a) mediaLibraryM15114d0).mo15084g(c3918f);
    }

    public AbstractC25927m<Long> getAllDownloadedSongsFileSize() {
        C3918f.a aVar = new C3918f.a();
        aVar.m5995b(InterfaceC3919g.c.MediaTypeMovie);
        aVar.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        C3918f c3918f = new C3918f(aVar);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        if (!c10503a.mo15094r()) {
            return AbstractC25927m.m32286e(new C0076b("getTotalDownloadedSpace error, state = " + c10503a.f38372h));
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
        C1302l c1302l = new C1302l(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "l", c10503a);
        c1302l.f3950g = sVMediaLibraryPtr;
        c1302l.f3949f = c3918f;
        ExecutorService executorService = AbstractC1304n.f3952e;
        C4518o c4518o = C7482a.f25397a;
        C3761o c3761oM32296l = c1302l.m32296l(new C4507d(executorService));
        C1002a c1002a = c10503a.f38368d;
        return new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c1302l, c1002a)), new C1569h(c1302l, c1002a)), new C1571j(c1302l, c1002a));
    }

    public AbstractC25927m<AbstractC10525l> getArtistAlbums(long j10) {
        C3651d c3651dM2311h = C1369o.m2311h(6, j10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15096t(c3651dM2311h, getArtistAlbumsParams());
    }

    public InterfaceC3919g getArtistAlbumsParams() {
        C3913a.b bVar = new C3913a.b();
        bVar.m5994e(InterfaceC3919g.c.MediaTypeSong);
        bVar.m5993d(C3913a.a.ALBUM);
        bVar.m5991b(C3913a.a.COMPILATION);
        LibrarySections librarySections = LibrarySections.ARTISTS;
        bVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        bVar.f13351j = C19412Y.m25744n(librarySections);
        setOfflineFilterParamForAlbumQuery(bVar);
        setInLibraryItemsOnlyFilterParam(bVar);
        return bVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getComposerAlbums(long j10) {
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeComposer, C3651d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15067H(c3651d, getComposerAlbumsParams());
    }

    public InterfaceC3919g getComposerAlbumsParams() {
        C3913a.b bVar = new C3913a.b();
        bVar.f13342a = C3924l.m6016a(C3924l.a.NONE);
        setOfflineFilterParamForAlbumQuery(bVar);
        C3913a.a aVar = C3913a.a.COMPILATION;
        bVar.m5991b(aVar);
        LibrarySections librarySections = LibrarySections.COMPOSERS;
        bVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        bVar.f13351j = C19412Y.m25744n(librarySections);
        bVar.m5993d(C3913a.a.ALBUM);
        bVar.m5991b(aVar);
        return bVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getDownloadedSongsForAlbum(long j10) {
        C3918f.a aVar = new C3918f.a();
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbum, C3651d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15081d(c3651d, new C3918f(aVar));
    }

    public AbstractC25927m<AbstractC10525l> getGenreAlbums(long j10) {
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeGenre, C3651d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15071M(c3651d, getGenreAlbumsParams());
    }

    public InterfaceC3919g getGenreAlbumsParams() {
        C3913a.b bVar = new C3913a.b();
        bVar.f13342a = C3924l.m6016a(C3924l.a.NONE);
        setOfflineFilterParamForAlbumQuery(bVar);
        LibrarySections librarySections = LibrarySections.GENRES;
        bVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        bVar.f13351j = C19412Y.m25744n(librarySections);
        bVar.f13304p = false;
        bVar.m5991b(C3913a.a.COMPILATION);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeMovie);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeMusicVideo);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeTVShow);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeSong);
        return bVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getLibraryAlbums() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15098v(getLibraryAlbumsParams());
    }

    public InterfaceC3919g getLibraryAlbumsParams() {
        C3913a.b bVar = new C3913a.b();
        bVar.m5993d(C3913a.a.ALBUM);
        bVar.m5991b(C3913a.a.COMPILATION);
        bVar.m5994e(InterfaceC3919g.c.MediaTypeSong);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeMusicVideo);
        bVar.f13304p = false;
        setOfflineFilterParamForAlbumQuery(bVar);
        setInLibraryItemsOnlyFilterParam(bVar);
        LibrarySections librarySections = LibrarySections.ALBUMS;
        bVar.f13351j = shouldQueryFavoritesOnly(librarySections, C19412Y.m25737e(librarySections));
        bVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        return bVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getLibraryArtists() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15085h(getLibraryArtistsParams());
    }

    public InterfaceC3919g getLibraryArtistsParams() {
        C3914b.a aVar = new C3914b.a();
        setOfflineFilterParam(aVar);
        LibrarySections librarySections = LibrarySections.ARTISTS;
        aVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        aVar.f13351j = shouldQueryFavoritesOnly(librarySections, C19412Y.m25737e(librarySections));
        InterfaceC3919g.c cVar = InterfaceC3919g.c.MediaTypeMusicVideo;
        aVar.f13309m = cVar.m6009a() | aVar.f13309m;
        aVar.f13310n = false;
        return new C3914b(aVar);
    }

    public AbstractC25927m<AbstractC10525l> getLibraryCompilations() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15098v(getLibraryCompilationsParams());
    }

    public InterfaceC3919g getLibraryCompilationsParams() {
        C3913a.b bVar = new C3913a.b();
        bVar.m5993d(C3913a.a.COMPILATION);
        bVar.m5994e(InterfaceC3919g.c.MediaTypeMusicVideo);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeSong);
        LibrarySections librarySections = LibrarySections.COMPILATIONS;
        bVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        bVar.f13351j = shouldQueryFavoritesOnly(librarySections, C19412Y.m25737e(librarySections));
        setOfflineFilterParamForAlbumQuery(bVar);
        return bVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getLibraryComposers() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15070L(getLibraryComposersParams());
    }

    public InterfaceC3919g getLibraryComposersParams() {
        C3915c.a aVar = new C3915c.a();
        setOfflineFilterParam(aVar);
        aVar.f13342a = getLibrarySectionSortDescriptor(LibrarySections.COMPOSERS);
        return aVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getLibraryGenres() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15073O(getLibraryGenresParams());
    }

    public InterfaceC3919g getLibraryGenresParams() {
        C3917e.a aVar = new C3917e.a();
        setOfflineFilterParam(aVar);
        aVar.f13342a = getLibrarySectionSortDescriptor(LibrarySections.GENRES);
        return aVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getLibraryMadeForYou(long j10, C3921i.b bVar) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15076R(getLibraryMadeForYouParams(j10, bVar));
    }

    public InterfaceC3919g getLibraryMadeForYouParams(long j10, C3921i.b bVar) {
        C3921i.a aVar = new C3921i.a();
        setOfflineFilterParam(aVar);
        aVar.f13347f = true;
        aVar.f13364p = true;
        aVar.m6013b(C3921i.b.PERSONALIZED_PLAYLISTS);
        LibrarySections librarySections = LibrarySections.MADEFORYOU;
        aVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        aVar.f13351j = shouldQueryFavoritesOnly(librarySections, C19412Y.m25737e(librarySections));
        return aVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getLibraryMovies() {
        C3918f.a aVar = new C3918f.a();
        addLibraryMovieRatingsParams(aVar);
        aVar.m5996c(InterfaceC3919g.c.MediaTypeMovie);
        setOfflineFilterParam(aVar);
        aVar.f13342a = getLibrarySectionSortDescriptor(LibrarySections.SHOWS);
        C3918f c3918f = new C3918f(aVar);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return mediaLibraryM15114d0 == null ? C0087m.m225a("MediaLibrary instance null") : ((C10503a) mediaLibraryM15114d0).mo15084g(c3918f);
    }

    public AbstractC25927m<AbstractC10525l> getLibraryMusicVideos() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15084g(getLibraryMusicVideosParams());
    }

    public InterfaceC3919g getLibraryMusicVideosParams() {
        C3918f.a aVar = new C3918f.a();
        aVar.m5996c(InterfaceC3919g.c.MediaTypeMusicVideo);
        setOfflineFilterParam(aVar);
        LibrarySections librarySections = LibrarySections.MUSICVIDEOS;
        aVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        aVar.f13351j = shouldQueryFavoritesOnly(librarySections, C19412Y.m25737e(librarySections));
        return new C3918f(aVar);
    }

    public AbstractC25927m<List<Boolean>> getLibraryNonEmptySectionsSingle(List<LibrarySections> list, boolean z10) {
        AbstractC25917c c2421s;
        AbstractC25917c abstractC25917c;
        int size = list.size();
        int i10 = AbstractC25917c.f89470a;
        if (size < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(size, "count >= 0 required but it was "));
        }
        if (size == 0) {
            abstractC25917c = C2408f.f7787b;
        } else {
            if (size == 1) {
                c2421s = new C2414l(0);
            } else {
                if (((long) 0) + ((long) (size - 1)) > 2147483647L) {
                    throw new IllegalArgumentException("Integer overflow");
                }
                c2421s = new C2421s(size);
            }
            abstractC25917c = c2421s;
        }
        C127701 c127701 = new C127701(list, z10);
        abstractC25917c.getClass();
        C13012j.m16724i(8, "maxConcurrency");
        C13012j.m16724i(1, "prefetch");
        return new C2425w(new C2406d(abstractC25917c, c127701, EnumC5433e.IMMEDIATE));
    }

    public AbstractC25927m<AbstractC10525l> getLibraryPins() {
        return getLibraryPins(this.currentLibraryState);
    }

    public AbstractC25927m<AbstractC10525l> getLibraryPlaylists(long j10, List<C3921i.b> list, boolean z10) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15076R(getLibraryPlaylistsParams(j10, list, z10));
    }

    public InterfaceC3919g getLibraryPlaylistsParams(long j10, List<C3921i.b> list) {
        return getLibraryPlaylistsParams(j10, list, false);
    }

    public AbstractC25927m<AbstractC10525l> getLibraryRecentPlaylists(long j10, int i10) {
        C3921i.a aVar = new C3921i.a();
        aVar.f13342a = new C3924l(C3924l.a.BY_DATE_MODIFIED, C3924l.b.DESCENDING_ORDER);
        aVar.m6013b(C3921i.b.USER_CREATED_PLAYLISTS);
        C3921i.b bVar = C3921i.b.COLLABORATIVE_PLAYLISTS;
        aVar.f13363o = bVar.m6014a() | aVar.f13363o;
        setOfflineFilterParam(aVar);
        if (this.isDownloadedMusicMode) {
            aVar.f13347f = false;
        }
        aVar.f13361m = j10;
        aVar.f13343b = new C3922j(i10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15076R(aVar.mo5990a());
    }

    public AbstractC25927m<AbstractC10525l> getLibraryRecentlyAdded(LibraryState libraryState) {
        return getLibraryRecentlyAddedOrDownloaded(libraryState, true);
    }

    public AbstractC25927m<AbstractC10525l> getLibraryRecentlyDownloaded(LibraryState libraryState) {
        return getLibraryRecentlyAddedOrDownloaded(libraryState, false);
    }

    public List<LibrarySections> getLibrarySectionsToRemoveIfEmpty(boolean z10) {
        ArrayList arrayList = new ArrayList();
        List<Pair<Integer, Boolean>> listM25743l = C19412Y.m25743l();
        if (listM25743l == null) {
            arrayList.add(LibrarySections.MADEFORYOU);
            break;
        }
        Iterator<Pair<Integer, Boolean>> it = listM25743l.iterator();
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

    public AbstractC25927m<AbstractC10525l> getLibraryShows() {
        C3914b.a aVar = new C3914b.a();
        addLibraryShowsRatingsParams(aVar);
        setOfflineFilterParam(aVar);
        aVar.f13309m = InterfaceC3919g.c.MediaTypeTVShow.m6009a();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15069K(new C3914b(aVar));
    }

    public AbstractC25927m<AbstractC10525l> getLibrarySongs() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15084g(getLibrarySongsParams());
    }

    public InterfaceC3919g getLibrarySongsParams() {
        C3918f.a aVar = new C3918f.a();
        aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        LibrarySections librarySections = LibrarySections.SONGS;
        aVar.f13351j = shouldQueryFavoritesOnly(librarySections, C19412Y.m25737e(librarySections));
        aVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        return new C3918f(aVar);
    }

    public AbstractC25927m<AbstractC10525l> getMusicVideosForArtist(long j10, boolean z10) {
        C3918f.a aVar = new C3918f.a();
        setOfflineFilterParam(aVar);
        setInLibraryItemsOnlyFilterParam(aVar);
        if (z10) {
            C3924l librarySectionSortDescriptor = getLibrarySectionSortDescriptor(LibrarySections.ARTISTS);
            if (C3924l.a.m6017a(librarySectionSortDescriptor.f13373a.sortType()) == C3924l.a.BY_TITLE) {
                librarySectionSortDescriptor.f13373a.setSortType(C3924l.a.BY_TITLE_ONLY.m6018e());
            }
            aVar.f13342a = librarySectionSortDescriptor;
        }
        aVar.m5996c(InterfaceC3919g.c.MediaTypeMusicVideo);
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbumArtist, C3651d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15088k(c3651d, new C3918f(aVar));
    }

    public AbstractC25927m<AbstractC10525l> getSeasonEpisodes(long j10) {
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbum, C3651d.b.ID_TYPE_PID, j10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15075Q(c3651d, getSeasonEpisodesParams());
    }

    public InterfaceC3919g getSeasonEpisodesParams() {
        C3918f.a aVar = new C3918f.a();
        aVar.m5996c(InterfaceC3919g.c.MediaTypeTVShow);
        setOfflineFilterParam(aVar);
        return new C3918f(aVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public AbstractC25927m<List<LibrarySections>> getSectionsToShow(List<LibrarySections> list, LibraryState libraryState) {
        ArrayList arrayList = new ArrayList(list);
        switch (C127723.$SwitchMap$com$apple$android$music$library$model$LibraryState[libraryState.ordinal()]) {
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

    public AbstractC25927m<AbstractC10525l> getShowSeasons(long j10) {
        C3651d c3651dM2311h = C1369o.m2311h(33, j10);
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15065F(c3651dM2311h, getShowSeasonsParams());
    }

    public InterfaceC3919g getShowSeasonsParams() {
        C3913a.b bVar = new C3913a.b();
        bVar.m5994e(InterfaceC3919g.c.MediaTypeTVShow);
        setOfflineFilterParamForAlbumQuery(bVar);
        return bVar.mo5990a();
    }

    public AbstractC25927m<AbstractC10525l> getUpcomingPrereleaseAlbums(int i10) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15098v(getUpcomingPrereleaseAlbumsParams(i10));
    }

    public InterfaceC3919g getUpcomingPrereleaseAlbumsParams(int i10) {
        C3913a.b bVar = new C3913a.b();
        bVar.m5993d(C3913a.a.ALBUM);
        bVar.m5991b(C3913a.a.COMPILATION);
        bVar.m5994e(InterfaceC3919g.c.MediaTypeSong);
        bVar.m5992c(InterfaceC3919g.c.MediaTypeMusicVideo);
        bVar.f13304p = false;
        bVar.f13305q = true;
        bVar.f13342a = new C3924l(C3924l.a.BY_EXPECTED_RELEASE_DATE, C3924l.b.ASCENDING_ORDER);
        bVar.f13343b = new C3922j(i10);
        return bVar.mo5990a();
    }

    public void setCurrentLibraryState(LibraryState libraryState) {
        this.currentLibraryState = libraryState;
    }

    public void setOfflineFilterParam(AbstractC3920h.a aVar) {
        aVar.f13344c = this.isDownloadedMusicMode ? InterfaceC3919g.a.Downloaded : InterfaceC3919g.a.None;
    }

    public boolean showSectionForMode(LibraryState libraryState, LibrarySections librarySections, boolean z10) {
        int i10 = C127723.$SwitchMap$com$apple$android$music$library$model$LibraryState[libraryState.ordinal()];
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

    private AbstractC25927m<AbstractC10525l> getLibraryPins(LibraryState libraryState) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibraryImp instance null!!");
        }
        if (libraryState != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            return ((C10503a) mediaLibraryM15114d0).m15130l0(this.isDownloadedMusicMode);
        }
        C10522i c10522iM15158o = C10522i.m15158o(null, true, null);
        c10522iM15158o.release();
        return AbstractC25927m.m32287g(c10522iM15158o);
    }

    public InterfaceC3919g getLibraryPlaylistsParams(long j10, List<C3921i.b> list, boolean z10) {
        C3921i.a aVar = new C3921i.a();
        setOfflineFilterParam(aVar);
        if (this.isDownloadedMusicMode) {
            aVar.f13347f = false;
        }
        aVar.f13361m = j10;
        if (list != null && !list.isEmpty()) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                C3921i.b bVar = list.get(i10);
                if (bVar != null) {
                    if (i10 == 0) {
                        aVar.f13363o = bVar.m6014a();
                    } else {
                        aVar.f13363o = bVar.m6014a() | aVar.f13363o;
                    }
                }
            }
        }
        LibrarySections librarySections = LibrarySections.PLAYLISTS;
        aVar.f13342a = getLibrarySectionSortDescriptor(librarySections);
        aVar.f13351j = shouldQueryFavoritesOnly(librarySections, C19412Y.m25737e(librarySections));
        aVar.f13366r = z10;
        return aVar.mo5990a();
    }

    public static AbstractC25927m<Boolean> isEntityEmpty(LibrarySections librarySections, boolean z10, boolean z11, boolean z12, boolean z13) {
        AbstractC3920h.a aVarPopulateDownloadedQueryParams = populateDownloadedQueryParams(librarySections, z10, z11, true, z13);
        if (aVarPopulateDownloadedQueryParams instanceof C3921i.a) {
            ((C3921i.a) aVarPopulateDownloadedQueryParams).f13366r = z12;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15092p(aVarPopulateDownloadedQueryParams.mo5990a());
    }

    public LibraryQueryHelper(boolean z10, boolean z11) {
        this.currentLibraryState = LibraryState.NORMAL;
        this.isDownloadedMusicMode = z10;
        this.isInLibraryItemsOnly = z11;
    }

    public AbstractC25927m<AbstractC10525l> getLibraryPlaylists(long j10, List<C3921i.b> list) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return C0087m.m225a("MediaLibrary instance null");
        }
        return ((C10503a) mediaLibraryM15114d0).mo15076R(getLibraryPlaylistsParams(j10, list, false));
    }
}
