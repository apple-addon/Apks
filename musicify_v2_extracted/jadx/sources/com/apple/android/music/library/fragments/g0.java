package com.apple.android.music.library.fragments;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.library.LibrarySortOptionsViewModel;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.medialibrary.BaseLibraryChildrenFragment;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g0<T extends LibrarySortOptionsViewModel> extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ int f44007H = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p010a8.a f44008x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public LibrarySortOptionsViewModel f44009y;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44010a;

        static {
            int[] iArr = new int[LibrarySections.values().length];
            f44010a = iArr;
            try {
                iArr[LibrarySections.GENRES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44010a[LibrarySections.COMPOSERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44010a[LibrarySections.ARTISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44010a[LibrarySections.MADEFORYOU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44010a[LibrarySections.PLAYLISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44010a[LibrarySections.ALBUMS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44010a[LibrarySections.SONGS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44010a[LibrarySections.MUSICVIDEOS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44010a[LibrarySections.COMPILATIONS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44010a[LibrarySections.SHOWS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public final boolean A1() {
        LibrarySections librarySectionToShowAlbumSubSection = this.f44009y.getLibrarySectionToShowAlbumSubSection();
        LibrarySections librarySections = LibrarySections.GENRES;
        if ((librarySectionToShowAlbumSubSection == librarySections || this.f44009y.getLibrarySectionToShowAlbumSubSection() == LibrarySections.COMPOSERS || this.f44009y.getLibrarySectionToShowAlbumSubSection() == LibrarySections.ARTISTS) && this.f44009y.isShowAlbumsListForContentType()) {
            return true;
        }
        return (this.f44009y.getDetailTypeSection() == LibrarySections.ARTISTS || this.f44009y.getDetailTypeSection() == librarySections || this.f44009y.getDetailTypeSection() == LibrarySections.COMPOSERS || this.f44009y.getDetailTypeSection() == LibrarySections.SHOWS) ? false : true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        if (getArguments() != null && DialogHostFragmentKt.c(getArguments())) {
            return 0;
        }
        if (!A1()) {
            return R.menu.app_bar_main;
        }
        ArrayList arrayList = new ArrayList();
        int[] iArr = a.f44010a;
        switch (iArr[this.f44009y.getDetailTypeSection().ordinal()]) {
            case 4:
                arrayList.add(new p010a8.a(Oa.d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_PLAYED.getPosition(), R.string.sort_by_recently_played));
                arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_UPDATED.getPosition(), R.string.sort_by_recently_updated));
                arrayList.add(new p010a8.a(Oa.d.BY_PLAYLIST_TYPE.getPosition(), R.string.sort_by_playlist_type));
                break;
            case 5:
                arrayList.add(new p010a8.a(Oa.d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_PLAYED.getPosition(), R.string.sort_by_recently_played));
                arrayList.add(new p010a8.a(Oa.d.BY_PLAYLIST_TYPE.getPosition(), R.string.sort_by_playlist_type));
                arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_UPDATED.getPosition(), R.string.sort_by_recently_updated));
                break;
            case 6:
                if (this.f44009y.isShowAlbumsListForContentType()) {
                    int i10 = iArr[this.f44009y.getLibrarySectionToShowAlbumSubSection().ordinal()];
                    if (i10 == 1 || i10 == 2 || i10 == 3) {
                        arrayList.add(new p010a8.a(Oa.d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                        arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                        arrayList.add(new p010a8.a(Oa.d.BY_NEWEST_FIRST.getPosition(), R.string.sort_by_newest_first));
                        arrayList.add(new p010a8.a(Oa.d.BY_OLDEST_FIRST.getPosition(), R.string.sort_by_oldest_first));
                    } else {
                        arrayList.add(new p010a8.a(Oa.d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                        arrayList.add(new p010a8.a(Oa.d.BY_ARTIST.getPosition(), R.string.sort_by_artist));
                    }
                    break;
                }
            case 7:
            case 8:
            case 9:
                arrayList.add(new p010a8.a(Oa.d.BY_ARTIST.getPosition(), R.string.sort_by_artist, 0));
                arrayList.add(new p010a8.a(Oa.d.BY_TITLE.getPosition(), R.string.sort_by_title));
                arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                break;
            case 10:
                arrayList.add(new p010a8.a(Oa.d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                arrayList.add(new p010a8.a(Oa.d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                arrayList.add(new p010a8.a(Oa.d.BY_NEWEST_FIRST.getPosition(), R.string.sort_by_newest_first));
                arrayList.add(new p010a8.a(Oa.d.BY_OLDEST_FIRST.getPosition(), R.string.sort_by_oldest_first));
                break;
        }
        p010a8.a aVar = new p010a8.a(-10, R.string.sort_album_title);
        this.f44008x = aVar;
        aVar.f28850c = arrayList;
        return R.menu.menu_library_details_sort;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void invalidateOptionsMenu() {
        this.f45372a.notifyEvent(22);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p184ic.a aVar = new p184ic.a(getActivity());
        androidx.lifecycle.f0 store = getViewModelStore();
        p374s3.a defaultCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(store, aVar, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(w1());
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f44009y = (LibrarySortOptionsViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroy() {
        this.f44009y = null;
        this.f44008x = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        p010a8.a aVar;
        boolean zY1 = false;
        switch (menuItem.getItemId()) {
            case 22:
                break;
            case android.R.id.home:
                ComponentCallbacksC2867o parentFragment = getParentFragment();
                if (parentFragment instanceof LibraryFragment) {
                    if (((LibraryFragment) parentFragment).f43863j0.getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                        return super.onOptionsItemSelected(menuItem);
                    }
                    ActivityC2871t activity = getActivity();
                    if (activity != null) {
                        if (activity.M().Q()) {
                            return false;
                        }
                        activity.onBackPressed();
                    }
                    return true;
                }
                if (parentFragment instanceof LibraryDetailsFragment) {
                    return super.onOptionsItemSelected(menuItem);
                }
                break;
            case R.id.action_overflow /* 2131361921 */:
                View viewFindViewById = getActivity().findViewById(R.id.action_overflow);
                if (viewFindViewById == null) {
                    viewFindViewById = menuItem.getActionView();
                }
                int sortOrderPosition = this.f44009y.getSortOrderPosition();
                if (sortOrderPosition != -1 && (aVar = this.f44008x) != null) {
                    ArrayList arrayList = aVar.f28850c;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((p010a8.a) arrayList.get(i10)).f28848a = ((p010a8.a) arrayList.get(i10)).f28852e == sortOrderPosition;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new p010a8.a(3, getString(R.string.settings)));
                if (D1.v.e().a().isLoggedIn() && !isDownloadedMusicMode() && this.f44009y.getSectionToDetail() == 0 && isTablet()) {
                    arrayList2.add(new p010a8.a(5, getString(R.string.headers_edit)));
                }
                if (A.b.g() && this.f44009y.shouldShowFavoriteMenuItemFiltersForLibrarySection()) {
                    boolean zIsOnlyFavoriteFilterActive = this.f44009y.isOnlyFavoriteFilterActive();
                    Integer allItemsMenuItemTitle = this.f44009y.getAllItemsMenuItemTitle();
                    p010a8.a aVar2 = new p010a8.a(100, allItemsMenuItemTitle != null ? getString(allItemsMenuItemTitle.intValue()) : null);
                    aVar2.f28854g = true;
                    aVar2.f28853f = true;
                    aVar2.f28848a = !zIsOnlyFavoriteFilterActive;
                    aVar2.f28851d = this.f44009y.getAllItemsMenuItemIcon();
                    arrayList2.add(aVar2);
                    p010a8.a aVar3 = new p010a8.a(101, getString(R.string.library_filter_favorites));
                    aVar3.f28853f = true;
                    aVar3.f28848a = zIsOnlyFavoriteFilterActive;
                    aVar3.f28851d = R.drawable.library_menu_item_favorited;
                    arrayList2.add(aVar3);
                }
                p010a8.a aVar4 = this.f44008x;
                if (aVar4 != null) {
                    for (p010a8.a aVar5 : aVar4.f28850c) {
                        aVar5.f28853f = true;
                        arrayList2.add(aVar5);
                    }
                }
                p010a8.b.a(getContext(), viewFindViewById, arrayList2, new a8.d.a() { // from class: com.apple.android.music.library.fragments.f0
                    @Override // a8.d.a
                    public final void a(p010a8.a aVar6, PopupWindow popupWindow) {
                        int i11 = g0.f44007H;
                        g0 g0Var = this.f44005a;
                        boolean z10 = aVar6.f28853f;
                        int i12 = aVar6.f28852e;
                        if (z10) {
                            if (i12 == 100 || i12 == 101) {
                                g0Var.z1(i12);
                            } else {
                                g0Var.y1(i12);
                                if (g0Var.getActivity() != null) {
                                    g0Var.getActivity().invalidateOptionsMenu();
                                }
                                g0Var.x1();
                            }
                        } else if (i12 == 3) {
                            if (g0Var.getContext() != null) {
                                M9.p.a(g0Var.getContext(), R.id.action_settings);
                            }
                        } else if (i12 == 5) {
                            g0Var.setIsShowLibrarySectionEditMode(true);
                        }
                        popupWindow.dismiss();
                    }
                });
                return false;
            case R.id.library_edit /* 2131363532 */:
                setIsShowLibrarySectionEditMode(true);
                break;
            case R.id.menu_item_positive_option /* 2131363698 */:
                popFragmentsInAddToPlaylist(getContext(), this.numOfFragmentsToPop);
                return true;
            default:
                zY1 = y1(menuItem.getItemId());
                break;
        }
        if (zY1) {
            if (getActivity() != null) {
                getActivity().invalidateOptionsMenu();
            }
            x1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem;
        MenuItem menuItemFindItem2;
        Drawable icon;
        SubMenu subMenu;
        MenuItem menuItemFindItem3 = menu.findItem(R.id.new_playlist);
        if (this.f44009y.getDetailTypeSection() == LibrarySections.PLAYLISTS && menuItemFindItem3 != null) {
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            Qb.a.f15781a.getClass();
            menuItemFindItem3.setVisible(Qb.a.h() && mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady());
        }
        int sortOrderPosition = this.f44009y.getSortOrderPosition();
        if (sortOrderPosition != -1 && menu.findItem(22) != null && (subMenu = menu.findItem(22).getSubMenu()) != null) {
            for (int i10 = 0; i10 < subMenu.size(); i10++) {
                MenuItem item = subMenu.getItem(i10);
                if (item.getItemId() == sortOrderPosition) {
                    item.setChecked(true);
                }
            }
        }
        MenuItem menuItemFindItem4 = menu.findItem(R.id.library_edit);
        if (A.b.g() && !isDownloadedMusicMode() && this.f44009y.getSectionToDetail() == 0 && isTablet()) {
            if (menuItemFindItem4 != null) {
                menuItemFindItem4.setVisible(true);
            }
        } else if (menuItemFindItem4 != null) {
            menuItemFindItem4.setVisible(false);
        }
        if (this.f44009y.getDetailTypeSection() == LibrarySections.PLAYLISTS && (menuItemFindItem2 = menu.findItem(R.id.new_playlist)) != null && (icon = menuItemFindItem2.getIcon()) != null) {
            icon.mutate();
            icon.setColorFilter(requireContext().getColor(R.color.color_primary), PorterDuff.Mode.SRC_ATOP);
        }
        if (!this.f44009y.shouldShowFavoriteMenuItemFiltersForLibrarySection() || (menuItemFindItem = menu.findItem(R.id.action_overflow)) == null) {
            return;
        }
        Drawable drawable = requireContext().getDrawable(this.f44009y.resourceForFavoriteFilterStatus());
        drawable.mutate();
        drawable.setColorFilter(requireContext().getColor(R.color.color_primary), PorterDuff.Mode.SRC_ATOP);
        View actionView = menuItemFindItem.getActionView();
        if (actionView == null) {
            menuItemFindItem.setIcon(drawable);
        } else if (actionView instanceof ImageView) {
            ((ImageView) actionView).setImageDrawable(drawable);
        }
    }

    public abstract Class<T> w1();

    public final boolean y1(int i10) {
        int sortOrderPosition = this.f44009y.getSortOrderPosition();
        if (sortOrderPosition == -1 || i10 == sortOrderPosition) {
            return false;
        }
        if (this.f44009y.isShowAlbumsListForContentType()) {
            LibrarySections section = this.f44009y.getLibrarySectionToShowAlbumSubSection();
            p202ja.Y y10 = p202ja.Y.f60604a;
            kotlin.jvm.internal.l.g(section, "section");
            p202ja.Y.f60598J.put(section, Integer.valueOf(i10));
            p202ja.Y.f60604a.getClass();
            p202ja.Y.j().h(p202ja.Y.z(section), Integer.valueOf(i10));
            return true;
        }
        LibrarySections section2 = this.f44009y.getDetailTypeSection();
        p202ja.Y y11 = p202ja.Y.f60604a;
        kotlin.jvm.internal.l.g(section2, "section");
        p202ja.Y.f60598J.put(section2, Integer.valueOf(i10));
        p202ja.Y.f60604a.getClass();
        p202ja.Y.j().h(p202ja.Y.z(section2), Integer.valueOf(i10));
        return true;
    }

    public void z1(int i10) {
        boolean z10 = i10 == 101;
        if (this.f44009y.isTopLibrarySection()) {
            LibrarySections section = this.f44009y.getDetailTypeSection();
            p202ja.Y y10 = p202ja.Y.f60604a;
            kotlin.jvm.internal.l.g(section, "section");
            p202ja.Y.f60599K.put(section, Boolean.valueOf(z10));
            p202ja.Y.f60604a.getClass();
            p202ja.Y.j().h(p202ja.Y.b(section), Boolean.valueOf(z10));
        } else {
            LibrarySections section2 = this.f44009y.getLibrarySectionToShowAlbumSubSection();
            p202ja.Y y11 = p202ja.Y.f60604a;
            kotlin.jvm.internal.l.g(section2, "section");
            p202ja.Y.f60600L.put(section2, Boolean.valueOf(z10));
            p202ja.Y.f60604a.getClass();
            p202ja.Y.j().h(p202ja.Y.c(section2), Boolean.valueOf(z10));
        }
        if (getActivity() != null) {
            getActivity().invalidateOptionsMenu();
        }
        x1();
    }

    public void x1() {
    }
}
