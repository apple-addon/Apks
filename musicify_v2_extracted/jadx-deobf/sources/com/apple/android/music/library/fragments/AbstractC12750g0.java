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
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9167f0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.library.LibrarySortOptionsViewModel;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.medialibrary.BaseLibraryChildrenFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p000A.C0001b;
import p067D1.C0767v;
import p262M9.C3671p;
import p304Oa.EnumC4427d;
import p347Qb.C4777a;
import p547a8.C8440a;
import p547a8.C8441b;
import p547a8.C8443d;
import p694ic.C19137a;
import p712ja.C19412Y;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12750g0<T extends LibrarySortOptionsViewModel> extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: H */
    public static final /* synthetic */ int f45233H = 0;

    /* JADX INFO: renamed from: x */
    public C8440a f45234x;

    /* JADX INFO: renamed from: y */
    public LibrarySortOptionsViewModel f45235y;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45236a;

        static {
            int[] iArr = new int[LibrarySections.values().length];
            f45236a = iArr;
            try {
                iArr[LibrarySections.GENRES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45236a[LibrarySections.COMPOSERS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45236a[LibrarySections.ARTISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45236a[LibrarySections.MADEFORYOU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45236a[LibrarySections.PLAYLISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45236a[LibrarySections.ALBUMS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45236a[LibrarySections.SONGS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f45236a[LibrarySections.MUSICVIDEOS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f45236a[LibrarySections.COMPILATIONS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f45236a[LibrarySections.SHOWS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: A1 */
    public final boolean m16525A1() {
        LibrarySections librarySectionToShowAlbumSubSection = this.f45235y.getLibrarySectionToShowAlbumSubSection();
        LibrarySections librarySections = LibrarySections.GENRES;
        if ((librarySectionToShowAlbumSubSection == librarySections || this.f45235y.getLibrarySectionToShowAlbumSubSection() == LibrarySections.COMPOSERS || this.f45235y.getLibrarySectionToShowAlbumSubSection() == LibrarySections.ARTISTS) && this.f45235y.isShowAlbumsListForContentType()) {
            return true;
        }
        return (this.f45235y.getDetailTypeSection() == LibrarySections.ARTISTS || this.f45235y.getDetailTypeSection() == librarySections || this.f45235y.getDetailTypeSection() == LibrarySections.COMPOSERS || this.f45235y.getDetailTypeSection() == LibrarySections.SHOWS) ? false : true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        if (getArguments() != null && DialogHostFragmentKt.m15260c(getArguments())) {
            return 0;
        }
        if (!m16525A1()) {
            return R.menu.app_bar_main;
        }
        ArrayList arrayList = new ArrayList();
        int[] iArr = a.f45236a;
        switch (iArr[this.f45235y.getDetailTypeSection().ordinal()]) {
            case 4:
                arrayList.add(new C8440a(EnumC4427d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_PLAYED.getPosition(), R.string.sort_by_recently_played));
                arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_UPDATED.getPosition(), R.string.sort_by_recently_updated));
                arrayList.add(new C8440a(EnumC4427d.BY_PLAYLIST_TYPE.getPosition(), R.string.sort_by_playlist_type));
                break;
            case 5:
                arrayList.add(new C8440a(EnumC4427d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_PLAYED.getPosition(), R.string.sort_by_recently_played));
                arrayList.add(new C8440a(EnumC4427d.BY_PLAYLIST_TYPE.getPosition(), R.string.sort_by_playlist_type));
                arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_UPDATED.getPosition(), R.string.sort_by_recently_updated));
                break;
            case 6:
                if (this.f45235y.isShowAlbumsListForContentType()) {
                    int i10 = iArr[this.f45235y.getLibrarySectionToShowAlbumSubSection().ordinal()];
                    if (i10 == 1 || i10 == 2 || i10 == 3) {
                        arrayList.add(new C8440a(EnumC4427d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                        arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                        arrayList.add(new C8440a(EnumC4427d.BY_NEWEST_FIRST.getPosition(), R.string.sort_by_newest_first));
                        arrayList.add(new C8440a(EnumC4427d.BY_OLDEST_FIRST.getPosition(), R.string.sort_by_oldest_first));
                    } else {
                        arrayList.add(new C8440a(EnumC4427d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                        arrayList.add(new C8440a(EnumC4427d.BY_ARTIST.getPosition(), R.string.sort_by_artist));
                    }
                    break;
                }
            case 7:
            case 8:
            case 9:
                arrayList.add(new C8440a(EnumC4427d.BY_ARTIST.getPosition(), R.string.sort_by_artist, 0));
                arrayList.add(new C8440a(EnumC4427d.BY_TITLE.getPosition(), R.string.sort_by_title));
                arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                break;
            case 10:
                arrayList.add(new C8440a(EnumC4427d.BY_TITLE.getPosition(), R.string.sort_by_title, 0));
                arrayList.add(new C8440a(EnumC4427d.BY_RECENTLY_ADDED.getPosition(), R.string.sort_by_recently_added));
                arrayList.add(new C8440a(EnumC4427d.BY_NEWEST_FIRST.getPosition(), R.string.sort_by_newest_first));
                arrayList.add(new C8440a(EnumC4427d.BY_OLDEST_FIRST.getPosition(), R.string.sort_by_oldest_first));
                break;
        }
        C8440a c8440a = new C8440a(-10, R.string.sort_album_title);
        this.f45234x = c8440a;
        c8440a.f29260c = arrayList;
        return R.menu.menu_library_details_sort;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void invalidateOptionsMenu() {
        this.f46613a.notifyEvent(22);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C19137a c19137a = new C19137a(getActivity());
        C9167f0 store = getViewModelStore();
        AbstractC23015a defaultCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(store, c19137a, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(mo16492w1());
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45235y = (LibrarySortOptionsViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroy() {
        this.f45235y = null;
        this.f45234x = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        C8440a c8440a;
        boolean zM16526y1 = false;
        switch (menuItem.getItemId()) {
            case 22:
                break;
            case android.R.id.home:
                ComponentCallbacksC9028o parentFragment = getParentFragment();
                if (parentFragment instanceof LibraryFragment) {
                    if (((LibraryFragment) parentFragment).f45089j0.getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                        return super.onOptionsItemSelected(menuItem);
                    }
                    ActivityC9033t activity = getActivity();
                    if (activity != null) {
                        if (activity.m12337M().m12166Q()) {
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
                int sortOrderPosition = this.f45235y.getSortOrderPosition();
                if (sortOrderPosition != -1 && (c8440a = this.f45234x) != null) {
                    ArrayList arrayList = c8440a.f29260c;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        ((C8440a) arrayList.get(i10)).f29258a = ((C8440a) arrayList.get(i10)).f29262e == sortOrderPosition;
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new C8440a(3, getString(R.string.settings)));
                if (C0767v.m1394e().m26791a().isLoggedIn() && !isDownloadedMusicMode() && this.f45235y.getSectionToDetail() == 0 && isTablet()) {
                    arrayList2.add(new C8440a(5, getString(R.string.headers_edit)));
                }
                if (C0001b.m7g() && this.f45235y.shouldShowFavoriteMenuItemFiltersForLibrarySection()) {
                    boolean zIsOnlyFavoriteFilterActive = this.f45235y.isOnlyFavoriteFilterActive();
                    Integer allItemsMenuItemTitle = this.f45235y.getAllItemsMenuItemTitle();
                    C8440a c8440a2 = new C8440a(100, allItemsMenuItemTitle != null ? getString(allItemsMenuItemTitle.intValue()) : null);
                    c8440a2.f29264g = true;
                    c8440a2.f29263f = true;
                    c8440a2.f29258a = !zIsOnlyFavoriteFilterActive;
                    c8440a2.f29261d = this.f45235y.getAllItemsMenuItemIcon();
                    arrayList2.add(c8440a2);
                    C8440a c8440a3 = new C8440a(101, getString(R.string.library_filter_favorites));
                    c8440a3.f29263f = true;
                    c8440a3.f29258a = zIsOnlyFavoriteFilterActive;
                    c8440a3.f29261d = R.drawable.library_menu_item_favorited;
                    arrayList2.add(c8440a3);
                }
                C8440a c8440a4 = this.f45234x;
                if (c8440a4 != null) {
                    for (C8440a c8440a5 : c8440a4.f29260c) {
                        c8440a5.f29263f = true;
                        arrayList2.add(c8440a5);
                    }
                }
                C8441b.m10962a(getContext(), viewFindViewById, arrayList2, new C8443d.a() { // from class: com.apple.android.music.library.fragments.f0
                    @Override // p547a8.C8443d.a
                    /* JADX INFO: renamed from: a */
                    public final void mo10963a(C8440a c8440a6, PopupWindow popupWindow) {
                        int i11 = AbstractC12750g0.f45233H;
                        AbstractC12750g0 abstractC12750g0 = this.f45231a;
                        boolean z10 = c8440a6.f29263f;
                        int i12 = c8440a6.f29262e;
                        if (z10) {
                            if (i12 == 100 || i12 == 101) {
                                abstractC12750g0.mo16494z1(i12);
                            } else {
                                abstractC12750g0.m16526y1(i12);
                                if (abstractC12750g0.getActivity() != null) {
                                    abstractC12750g0.getActivity().invalidateOptionsMenu();
                                }
                                abstractC12750g0.mo16493x1();
                            }
                        } else if (i12 == 3) {
                            if (abstractC12750g0.getContext() != null) {
                                C3671p.m5684a(abstractC12750g0.getContext(), R.id.action_settings);
                            }
                        } else if (i12 == 5) {
                            abstractC12750g0.setIsShowLibrarySectionEditMode(true);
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
                zM16526y1 = m16526y1(menuItem.getItemId());
                break;
        }
        if (zM16526y1) {
            if (getActivity() != null) {
                getActivity().invalidateOptionsMenu();
            }
            mo16493x1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem;
        MenuItem menuItemFindItem2;
        Drawable icon;
        SubMenu subMenu;
        MenuItem menuItemFindItem3 = menu.findItem(R.id.new_playlist);
        if (this.f45235y.getDetailTypeSection() == LibrarySections.PLAYLISTS && menuItemFindItem3 != null) {
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            C4777a.f15977a.getClass();
            menuItemFindItem3.setVisible(C4777a.m7054h() && mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).isReady());
        }
        int sortOrderPosition = this.f45235y.getSortOrderPosition();
        if (sortOrderPosition != -1 && menu.findItem(22) != null && (subMenu = menu.findItem(22).getSubMenu()) != null) {
            for (int i10 = 0; i10 < subMenu.size(); i10++) {
                MenuItem item = subMenu.getItem(i10);
                if (item.getItemId() == sortOrderPosition) {
                    item.setChecked(true);
                }
            }
        }
        MenuItem menuItemFindItem4 = menu.findItem(R.id.library_edit);
        if (C0001b.m7g() && !isDownloadedMusicMode() && this.f45235y.getSectionToDetail() == 0 && isTablet()) {
            if (menuItemFindItem4 != null) {
                menuItemFindItem4.setVisible(true);
            }
        } else if (menuItemFindItem4 != null) {
            menuItemFindItem4.setVisible(false);
        }
        if (this.f45235y.getDetailTypeSection() == LibrarySections.PLAYLISTS && (menuItemFindItem2 = menu.findItem(R.id.new_playlist)) != null && (icon = menuItemFindItem2.getIcon()) != null) {
            icon.mutate();
            icon.setColorFilter(requireContext().getColor(R.color.color_primary), PorterDuff.Mode.SRC_ATOP);
        }
        if (!this.f45235y.shouldShowFavoriteMenuItemFiltersForLibrarySection() || (menuItemFindItem = menu.findItem(R.id.action_overflow)) == null) {
            return;
        }
        Drawable drawable = requireContext().getDrawable(this.f45235y.resourceForFavoriteFilterStatus());
        drawable.mutate();
        drawable.setColorFilter(requireContext().getColor(R.color.color_primary), PorterDuff.Mode.SRC_ATOP);
        View actionView = menuItemFindItem.getActionView();
        if (actionView == null) {
            menuItemFindItem.setIcon(drawable);
        } else if (actionView instanceof ImageView) {
            ((ImageView) actionView).setImageDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: w1 */
    public abstract Class<T> mo16492w1();

    /* JADX INFO: renamed from: y1 */
    public final boolean m16526y1(int i10) {
        int sortOrderPosition = this.f45235y.getSortOrderPosition();
        if (sortOrderPosition == -1 || i10 == sortOrderPosition) {
            return false;
        }
        if (this.f45235y.isShowAlbumsListForContentType()) {
            LibrarySections section = this.f45235y.getLibrarySectionToShowAlbumSubSection();
            C19412Y c19412y = C19412Y.f62180a;
            C19981l.m26525g(section, "section");
            C19412Y.f62174J.put(section, Integer.valueOf(i10));
            C19412Y.f62180a.getClass();
            C19412Y.m25741j().m25683h(C19412Y.m25756z(section), Integer.valueOf(i10));
            return true;
        }
        LibrarySections section2 = this.f45235y.getDetailTypeSection();
        C19412Y c19412y2 = C19412Y.f62180a;
        C19981l.m26525g(section2, "section");
        C19412Y.f62174J.put(section2, Integer.valueOf(i10));
        C19412Y.f62180a.getClass();
        C19412Y.m25741j().m25683h(C19412Y.m25756z(section2), Integer.valueOf(i10));
        return true;
    }

    /* JADX INFO: renamed from: z1 */
    public void mo16494z1(int i10) {
        boolean z10 = i10 == 101;
        if (this.f45235y.isTopLibrarySection()) {
            LibrarySections section = this.f45235y.getDetailTypeSection();
            C19412Y c19412y = C19412Y.f62180a;
            C19981l.m26525g(section, "section");
            C19412Y.f62175K.put(section, Boolean.valueOf(z10));
            C19412Y.f62180a.getClass();
            C19412Y.m25741j().m25683h(C19412Y.m25735b(section), Boolean.valueOf(z10));
        } else {
            LibrarySections section2 = this.f45235y.getLibrarySectionToShowAlbumSubSection();
            C19412Y c19412y2 = C19412Y.f62180a;
            C19981l.m26525g(section2, "section");
            C19412Y.f62176L.put(section2, Boolean.valueOf(z10));
            C19412Y.f62180a.getClass();
            C19412Y.m25741j().m25683h(C19412Y.m25736c(section2), Boolean.valueOf(z10));
        }
        if (getActivity() != null) {
            getActivity().invalidateOptionsMenu();
        }
        mo16493x1();
    }

    /* JADX INFO: renamed from: x1 */
    public void mo16493x1() {
    }
}
