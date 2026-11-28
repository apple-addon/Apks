package com.apple.android.music.library;

import J6.f;
import K.F;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.viewmodel.c;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.internal.l;
import p202ja.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibrarySortOptionsViewModel extends BaseViewModel {
    private static final String TAG = "LibrarySortOptionsViewModel";
    protected LibrarySections detailTypeSection;
    protected f editSession;
    protected boolean isShowAlbumsListForContentType;
    protected LibrarySections librarySectionToShowAlbumSubSection;
    private String metricPageId;
    protected int sectionToDetail;
    protected long subsessionId;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43742a;

        static {
            int[] iArr = new int[LibrarySections.values().length];
            f43742a = iArr;
            try {
                iArr[LibrarySections.PLAYLISTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43742a[LibrarySections.ARTISTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43742a[LibrarySections.ALBUMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43742a[LibrarySections.SONGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f43742a[LibrarySections.MADEFORYOU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f43742a[LibrarySections.MUSICVIDEOS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f43742a[LibrarySections.COMPILATIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f43742a[LibrarySections.GENRES.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f43742a[LibrarySections.COMPOSERS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f43742a[LibrarySections.SHOWS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public LibrarySortOptionsViewModel() {
        this.subsessionId = -1L;
        this.librarySectionToShowAlbumSubSection = null;
    }

    public int getAllItemsMenuItemIcon() {
        switch (a.f43742a[getDetailTypeSection().ordinal()]) {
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
        switch (a.f43742a[getDetailTypeSection().ordinal()]) {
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
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<Oa.d> getAvailableSortOptions() {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.library.LibrarySortOptionsViewModel.getAvailableSortOptions():java.util.List");
    }

    public LibrarySections getDetailTypeSection() {
        return this.detailTypeSection;
    }

    public f getEditSession() {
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
        int iH;
        LibrarySections detailTypeSection = getDetailTypeSection();
        if (!isShowAlbumsListForContentType() && (detailTypeSection == LibrarySections.ARTISTS || detailTypeSection == LibrarySections.GENRES || detailTypeSection == LibrarySections.COMPOSERS)) {
            return -1;
        }
        if (isShowAlbumsListForContentType()) {
            iH = Y.h(getLibrarySectionToShowAlbumSubSection());
        } else {
            if (detailTypeSection == null) {
                return -1;
            }
            iH = Y.h(detailTypeSection);
        }
        return iH == -1 ? LibraryQueryHelper.getDefaultSortPreferenceForSection(detailTypeSection) : iH;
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
            return Y.e(getDetailTypeSection());
        }
        LibrarySections section = getLibrarySectionToShowAlbumSubSection();
        Y y10 = Y.f60604a;
        l.g(section, "section");
        ConcurrentHashMap<LibrarySections, Boolean> concurrentHashMap = Y.f60600L;
        final F f10 = new F(section, 7);
        Boolean boolComputeIfAbsent = concurrentHashMap.computeIfAbsent(section, new Function() { // from class: ja.V
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (Boolean) f10.invoke(obj);
            }
        });
        l.f(boolComputeIfAbsent, "computeIfAbsent(...)");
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

    public void setEditSession(f fVar) {
        this.editSession = fVar;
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

    public LibrarySortOptionsViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel, c cVar) {
        super(aVar, aVar2, libraryViewModel, cVar);
        this.subsessionId = -1L;
        this.librarySectionToShowAlbumSubSection = null;
    }
}
