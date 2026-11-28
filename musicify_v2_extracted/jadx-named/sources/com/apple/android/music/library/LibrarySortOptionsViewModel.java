package com.apple.android.music.library;

import com.apple.android.music.R;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.internal.C19981l;
import p198J6.InterfaceC2836f;
import p212K.C2951F;
import p304Oa.EnumC4427d;
import p712ja.C19412Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibrarySortOptionsViewModel extends BaseViewModel {
    private static final String TAG = "LibrarySortOptionsViewModel";
    protected LibrarySections detailTypeSection;
    protected InterfaceC2836f editSession;
    protected boolean isShowAlbumsListForContentType;
    protected LibrarySections librarySectionToShowAlbumSubSection;
    private String metricPageId;
    protected int sectionToDetail;
    protected long subsessionId;

    /* JADX INFO: renamed from: com.apple.android.music.library.LibrarySortOptionsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C12612a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44968a;

        static {
            int[] iArr = new int[LibrarySections.values().length];
            f44968a = iArr;
            try {
                iArr[LibrarySections.PLAYLISTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44968a[LibrarySections.ARTISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44968a[LibrarySections.ALBUMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44968a[LibrarySections.SONGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44968a[LibrarySections.MADEFORYOU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44968a[LibrarySections.MUSICVIDEOS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44968a[LibrarySections.COMPILATIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44968a[LibrarySections.GENRES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44968a[LibrarySections.COMPOSERS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44968a[LibrarySections.SHOWS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public LibrarySortOptionsViewModel() {
        this.subsessionId = -1L;
        this.librarySectionToShowAlbumSubSection = null;
    }

    public int getAllItemsMenuItemIcon() {
        switch (C12612a.f44968a[getDetailTypeSection().ordinal()]) {
            case 1:
                return R.drawable.library_menu_item_filter_playlist;
            case 2:
                return R.drawable.library_menu_item_filter_artist;
            case 3:
                return R.drawable.library_menu_item_filter_album;
            case 4:
                return R.drawable.library_menu_item_filter_song;
            case 5:
                return R.drawable.library_menu_item_filter_made_for_you;
            case 6:
                return R.drawable.library_menu_item_filter_musicvideos;
            case 7:
                return R.drawable.library_menu_item_filter_compilations;
            default:
                Objects.toString(getDetailTypeSection());
                return 0;
        }
    }

    public Integer getAllItemsMenuItemTitle() {
        boolean zIsTopLibrarySection = isTopLibrarySection();
        int i10 = R.string.library_filter_all_albums;
        if (!zIsTopLibrarySection) {
            return Integer.valueOf(R.string.library_filter_all_albums);
        }
        switch (C12612a.f44968a[getDetailTypeSection().ordinal()]) {
            case 1:
                i10 = R.string.all_playlists;
                break;
            case 2:
                i10 = R.string.library_filter_all_artists;
                break;
            case 3:
                break;
            case 4:
                i10 = R.string.library_filter_all_songs;
                break;
            case 5:
                i10 = R.string.library_filter_all_made_for_you;
                break;
            case 6:
                i10 = R.string.library_filter_all_music_videos;
                break;
            case 7:
                i10 = R.string.library_filter_all_compilations;
                break;
            default:
                Objects.toString(getDetailTypeSection());
                i10 = 0;
                break;
        }
        if (i10 == 0) {
            return null;
        }
        return Integer.valueOf(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r2 != 7) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if (r2 != 9) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<EnumC4427d> getAvailableSortOptions() {
        ArrayList arrayList = new ArrayList();
        if (isShowAlbumsListForContentType()) {
            int i10 = C12612a.f44968a[getLibrarySectionToShowAlbumSubSection().ordinal()];
            if (i10 != 2) {
                if (i10 == 8) {
                    arrayList.add(EnumC4427d.BY_TITLE);
                    arrayList.add(EnumC4427d.BY_RECENTLY_ADDED);
                    arrayList.add(EnumC4427d.BY_ARTIST);
                    arrayList.add(EnumC4427d.BY_NEWEST_FIRST);
                    arrayList.add(EnumC4427d.BY_OLDEST_FIRST);
                    return arrayList;
                }
            }
            arrayList.add(EnumC4427d.BY_TITLE);
            arrayList.add(EnumC4427d.BY_RECENTLY_ADDED);
            arrayList.add(EnumC4427d.BY_NEWEST_FIRST);
            arrayList.add(EnumC4427d.BY_OLDEST_FIRST);
            return arrayList;
        }
        int i11 = C12612a.f44968a[getDetailTypeSection().ordinal()];
        if (i11 != 1) {
            if (i11 == 10) {
                arrayList.add(EnumC4427d.BY_TITLE);
                arrayList.add(EnumC4427d.BY_RECENTLY_ADDED);
                arrayList.add(EnumC4427d.BY_NEWEST_FIRST);
                arrayList.add(EnumC4427d.BY_OLDEST_FIRST);
                return arrayList;
            }
            if (i11 != 3) {
                if (i11 != 4) {
                    if (i11 != 5) {
                        if (i11 != 6) {
                        }
                    }
                }
                arrayList.add(EnumC4427d.BY_TITLE);
                arrayList.add(EnumC4427d.BY_RECENTLY_ADDED);
                arrayList.add(EnumC4427d.BY_ARTIST);
                return arrayList;
            }
            arrayList.add(EnumC4427d.BY_TITLE);
            arrayList.add(EnumC4427d.BY_RECENTLY_ADDED);
            arrayList.add(EnumC4427d.BY_ARTIST);
            arrayList.add(EnumC4427d.BY_NEWEST_FIRST);
            arrayList.add(EnumC4427d.BY_OLDEST_FIRST);
            return arrayList;
        }
        arrayList.add(EnumC4427d.BY_TITLE);
        arrayList.add(EnumC4427d.BY_RECENTLY_ADDED);
        arrayList.add(EnumC4427d.BY_RECENTLY_PLAYED);
        arrayList.add(EnumC4427d.BY_RECENTLY_UPDATED);
        arrayList.add(EnumC4427d.BY_PLAYLIST_TYPE);
        return arrayList;
        return arrayList;
    }

    public LibrarySections getDetailTypeSection() {
        return this.detailTypeSection;
    }

    public InterfaceC2836f getEditSession() {
        return this.editSession;
    }

    public LibrarySections getLibrarySectionToShowAlbumSubSection() {
        return this.librarySectionToShowAlbumSubSection;
    }

    public String getMetricPageId() {
        return this.metricPageId;
    }

    public int getSectionToDetail() {
        return this.sectionToDetail;
    }

    public int getSortOrderPosition() {
        int iM25740h;
        LibrarySections detailTypeSection = getDetailTypeSection();
        if (!isShowAlbumsListForContentType() && (detailTypeSection == LibrarySections.ARTISTS || detailTypeSection == LibrarySections.GENRES || detailTypeSection == LibrarySections.COMPOSERS)) {
            return -1;
        }
        if (isShowAlbumsListForContentType()) {
            iM25740h = C19412Y.m25740h(getLibrarySectionToShowAlbumSubSection());
        } else {
            if (detailTypeSection == null) {
                return -1;
            }
            iM25740h = C19412Y.m25740h(detailTypeSection);
        }
        return iM25740h == -1 ? LibraryQueryHelper.getDefaultSortPreferenceForSection(detailTypeSection) : iM25740h;
    }

    public long getSubsessionId() {
        return this.subsessionId;
    }

    public boolean isArtistDetailPage() {
        return !isTopLibrarySection() && getLibrarySectionToShowAlbumSubSection() == LibrarySections.ARTISTS;
    }

    public boolean isComposerDetailPage() {
        return !isTopLibrarySection() && getLibrarySectionToShowAlbumSubSection() == LibrarySections.COMPOSERS;
    }

    public boolean isOnlyFavoriteFilterActive() {
        if (!shouldShowFavoriteMenuItemFiltersForLibrarySection()) {
            return false;
        }
        if (isTopLibrarySection()) {
            return C19412Y.m25737e(getDetailTypeSection());
        }
        LibrarySections section = getLibrarySectionToShowAlbumSubSection();
        C19412Y c19412y = C19412Y.f62180a;
        C19981l.m26525g(section, "section");
        ConcurrentHashMap<LibrarySections, Boolean> concurrentHashMap = C19412Y.f62176L;
        final C2951F c2951f = new C2951F(section, 7);
        Boolean boolComputeIfAbsent = concurrentHashMap.computeIfAbsent(section, new Function() { // from class: ja.V
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Boolean) c2951f.invoke(obj);
            }
        });
        C19981l.m26524f(boolComputeIfAbsent, "computeIfAbsent(...)");
        return boolComputeIfAbsent.booleanValue();
    }

    public boolean isShowAlbumsListForContentType() {
        return this.isShowAlbumsListForContentType;
    }

    public boolean isTopLibrarySection() {
        return !isShowAlbumsListForContentType();
    }

    public int resourceForFavoriteFilterStatus() {
        return isOnlyFavoriteFilterActive() ? R.drawable.library_details_favorite_filter_on : R.drawable.library_details_favorite_filter_off;
    }

    public void setDetailTypeSection(LibrarySections librarySections) {
        this.detailTypeSection = librarySections;
    }

    public void setEditSession(InterfaceC2836f interfaceC2836f) {
        this.editSession = interfaceC2836f;
    }

    public void setIsShowAlbumsListForContentType(boolean z10) {
        this.isShowAlbumsListForContentType = z10;
    }

    public void setLibrarySectionToShowAlbumSubSection(LibrarySections librarySections) {
        this.librarySectionToShowAlbumSubSection = librarySections;
    }

    public void setMetricPageId(String str) {
        this.metricPageId = str;
    }

    public void setSectionToDetail(int i10) {
        this.sectionToDetail = i10;
    }

    public void setShowAlbumsListForContentType(boolean z10) {
        this.isShowAlbumsListForContentType = z10;
    }

    public void setSubsessionId(long j10) {
        this.subsessionId = j10;
    }

    public boolean shouldShowFavoriteMenuItemFiltersForLibrarySection() {
        LibrarySections librarySectionToShowAlbumSubSection = getLibrarySectionToShowAlbumSubSection();
        LibrarySections librarySections = LibrarySections.GENRES;
        return (((librarySectionToShowAlbumSubSection == librarySections || getLibrarySectionToShowAlbumSubSection() == LibrarySections.COMPOSERS || getLibrarySectionToShowAlbumSubSection() == LibrarySections.ARTISTS) && isShowAlbumsListForContentType()) || getDetailTypeSection() == librarySections || getDetailTypeSection() == LibrarySections.COMPOSERS || getDetailTypeSection() == LibrarySections.SHOWS) ? false : true;
    }

    public LibrarySortOptionsViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel, InterfaceC15616c interfaceC15616c) {
        super(interfaceC15614a, interfaceC15614a2, libraryViewModel, interfaceC15616c);
        this.subsessionId = -1L;
        this.librarySectionToShowAlbumSubSection = null;
    }
}
