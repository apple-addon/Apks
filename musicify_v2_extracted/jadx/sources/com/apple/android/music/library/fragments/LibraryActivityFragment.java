package com.apple.android.music.library.fragments;

import C3.C0993k;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryViewModel;
import com.apple.android.music.player.L0;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class LibraryActivityFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f43778j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f43779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f43780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43781c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ViewDataBinding f43782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f43783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LibraryViewModel f43784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C3621d f43785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Hh.i f43786h;

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void autoPlayContent() {
        if (F9.o.t()) {
            F9.a.b bVar = new F9.a.b();
            bVar.f4114e = true;
            bVar.f4111b = 1;
            bVar.f4113d = 0L;
            L0.L(new F9.a(bVar), getContext(), null);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return Event.PageContext.Library.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        Qb.a.f15781a.getClass();
        if (Qb.a.j()) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", Event.PageDetails.upsell.name());
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return Event.PageContext.LibraryMenuSelection.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return Event.PageType.Library.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        MediaLibrary mediaLibraryD0;
        if (!f1.j(getContext()) || !this.f43780b) {
            return R.menu.app_bar_main;
        }
        if (f1.j(getContext()) && this.f43780b && (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).e0()) {
            return R.menu.app_bar_main;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        this.observeChangesFromActivity.observeEvent(53, new BasePropertiesChangeViewModelObserver<Boolean>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryActivityFragment.4
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Boolean bool) {
                LibraryActivityFragment libraryActivityFragment = LibraryActivityFragment.this;
                boolean zBooleanValue = bool.booleanValue();
                int i10 = LibraryActivityFragment.f43778j;
                if (zBooleanValue) {
                    libraryActivityFragment.setDownloadedMusicMode(true);
                } else {
                    libraryActivityFragment.setDownloadedMusicMode(false);
                }
            }
        });
        this.observeChangesFromActivity.observeEvent(54, new BasePropertiesChangeViewModelObserver(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryActivityFragment.5
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(Object obj) {
                LibraryActivityFragment libraryActivityFragment = LibraryActivityFragment.this;
                int i10 = LibraryActivityFragment.f43778j;
                if (libraryActivityFragment.getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    G g10 = (G) libraryActivityFragment.getChildFragmentManager().E("G");
                    if (g10 != null) {
                        g10.g1();
                    }
                    libraryActivityFragment.setIsShowLibrarySectionEditMode(false);
                }
            }
        });
        this.observeChangesFromActivity.observeEvent(55, new BasePropertiesChangeViewModelObserver<MediaLibrary.MediaLibraryState>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryActivityFragment.6
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(MediaLibrary.MediaLibraryState mediaLibraryState) {
                LibraryActivityFragment libraryActivityFragment = LibraryActivityFragment.this;
                boolean z10 = libraryActivityFragment.f43780b;
                Qb.a.f15781a.getClass();
                if (z10 != Qb.a.h()) {
                    libraryActivityFragment.f43780b = Qb.a.h();
                    libraryActivityFragment.invalidateOptionsMenu();
                }
                if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
                    libraryActivityFragment.s1();
                }
            }
        });
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 4914 && i11 == -1) {
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onAttach(Context context) {
        super.onAttach(context);
        Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
        C3620c c3620c = new C3620c(this);
        cVar.getClass();
        this.f43786h = new Kh.o(cVar, c3620c).j(new G4.A(7), new J3.E(3));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            if (f1.j(getContext())) {
                ((G) getChildFragmentManager().E("G")).g1();
                if (getChildFragmentManager().Q()) {
                    return false;
                }
                getChildFragmentManager().U();
            }
            setIsShowLibrarySectionEditMode(false);
            return true;
        }
        if (((LibraryFragment) getChildFragmentManager().E("LibraryFragment")) == null) {
            return super.onBackPressed();
        }
        if (getPlaylistSession() == null) {
            return super.onBackPressed();
        }
        if (com.apple.android.medialibrary.library.a.d0() != null && getPlaylistSession() != null) {
            notifyActivityOfEvent(62);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004a  */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f43783e = bundle.getBoolean("intent_key_library_edit_sections", false);
        } else {
            this.f43783e = getArguments().getBoolean("intent_key_library_edit_sections", false);
            this.f43781c = getArguments().getInt("intent_key_playlist_track_count", 0);
        }
        getArguments();
        this.f43781c = getArguments().getInt("intent_key_playlist_track_count", 0);
        if (!isDownloadedMusicMode()) {
            p144gc.d dVarD = p144gc.d.d();
            Context context = getContext();
            dVarD.getClass();
            z10 = p144gc.d.f(context) ? false : true;
        }
        this.f43779a = z10;
        Qb.a.f15781a.getClass();
        this.f43780b = Qb.a.h();
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(LibraryViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f43784f = (LibraryViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        getChildFragmentManager().Y(new p204jc.a(), true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (this.f43779a) {
            pushPlayActivityFeatureName("downloaded_music");
        } else {
            setPlayActivityFeatureName("library");
        }
        if (this.f43782d == null) {
            ViewDataBinding viewDataBindingD = androidx.databinding.g.d(layoutInflater, R.layout.activity_library, viewGroup, false, androidx.databinding.g.f30585b);
            this.f43782d = viewDataBindingD;
            this.rootView = (ViewGroup) viewDataBindingD.f30564d;
        }
        androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
        LibraryFragment libraryFragment = (LibraryFragment) childFragmentManager.E("LibraryFragment");
        if (libraryFragment == null) {
            libraryFragment = new LibraryFragment();
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        if (isAddMusicToPlaylistMode()) {
            bundle2.putBoolean("intent_key_library_add_music", isAddMusicToPlaylistMode());
            bundle2.putInt("intent_key_playlist_track_count", this.f43781c);
        }
        bundle2.putBoolean("intent_key_show_offline_banner", getArguments().getBoolean("intent_key_show_offline_banner", false));
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("playActivityFeatureName")) != null) {
            bundle2.putString("playActivityFeatureName", string);
        }
        libraryFragment.setArguments(bundle2);
        libraryFragment.isAdded();
        if (!libraryFragment.isAdded() && !childFragmentManager.Q()) {
            C2853a c2853a = new C2853a(childFragmentManager);
            c2853a.d(R.id.library_main_container, libraryFragment, "LibraryFragment", 1);
            c2853a.h(false);
        }
        if (isAutoPlay()) {
            autoPlayContent();
        }
        if (A.b.g() && this.f43780b && p202ja.Y.g()) {
            s1();
        }
        if (this.f43783e && getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES && this.f43780b) {
            setIsShowLibrarySectionEditMode(true);
        }
        this.f43784f.getLibraryStateLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<LibraryState>() { // from class: com.apple.android.music.library.fragments.LibraryActivityFragment.1
            @Override // androidx.lifecycle.K
            public void onChanged(LibraryState libraryState) {
                if (libraryState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    LibraryActivityFragment libraryActivityFragment = LibraryActivityFragment.this;
                    int i10 = LibraryActivityFragment.f43778j;
                    if (f1.j(libraryActivityFragment.getContext())) {
                        if (((G) libraryActivityFragment.getChildFragmentManager().E("G")) == null && !libraryActivityFragment.getChildFragmentManager().Q()) {
                            G g10 = new G();
                            androidx.fragment.app.G childFragmentManager2 = libraryActivityFragment.getChildFragmentManager();
                            childFragmentManager2.getClass();
                            C2853a c2853a2 = new C2853a(childFragmentManager2);
                            c2853a2.d(R.id.library_main_container, g10, "G", 1);
                            c2853a2.c(null);
                            c2853a2.h(false);
                        }
                        libraryActivityFragment.invalidateOptionsMenu();
                    }
                } else {
                    LibraryActivityFragment libraryActivityFragment2 = LibraryActivityFragment.this;
                    int i11 = LibraryActivityFragment.f43778j;
                    if (((G) libraryActivityFragment2.getChildFragmentManager().E("G")) != null && !libraryActivityFragment2.getChildFragmentManager().Q()) {
                        libraryActivityFragment2.getChildFragmentManager().U();
                        androidx.fragment.app.G childFragmentManager3 = libraryActivityFragment2.getChildFragmentManager();
                        ArrayList arrayList = LibraryFragment.f43846m0;
                        childFragmentManager3.E("LibraryFragment");
                        libraryActivityFragment2.invalidateOptionsMenu();
                    }
                }
                LibraryActivityFragment libraryActivityFragment3 = LibraryActivityFragment.this;
                libraryActivityFragment3.initializeToolbarCollapseViewVisible(libraryActivityFragment3.r1());
            }
        });
        onPageContentReady("Library");
        return this.f43782d.f30564d;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        this.f43784f = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        this.rootView = null;
        this.f43782d = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDetach() {
        super.onDetach();
        C3621d c3621d = this.f43785g;
        if (c3621d != null) {
            c3621d.dispose();
        }
        Hh.i iVar = this.f43786h;
        if (iVar != null) {
            Eh.b.a(iVar);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (f1.j(getContext())) {
            return;
        }
        for (ComponentCallbacksC2867o componentCallbacksC2867o : getChildFragmentManager().f30883c.f()) {
            if (componentCallbacksC2867o instanceof LibraryFragment) {
                LibraryFragment libraryFragment = (LibraryFragment) componentCallbacksC2867o;
                libraryFragment.J1();
                super.onFragmentChange(libraryFragment.f45375d, libraryFragment.getCallback(), z10);
                return;
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        boolean z10 = false;
        if (getContext() instanceof BaseActivity ? ((BaseActivity) getContext()).d0() : false) {
            return super.onOptionsItemSelected(menuItem);
        }
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            if (getPlaylistSession() != null) {
                if (com.apple.android.medialibrary.library.a.d0() != null && getPlaylistSession() != null) {
                    notifyActivityOfEvent(62);
                }
                z10 = true;
            }
            if (!z10) {
                return super.onOptionsItemSelected(menuItem);
            }
        } else {
            if (itemId != R.id.menu_item_positive_option) {
                return super.onOptionsItemSelected(menuItem);
            }
            if (com.apple.android.medialibrary.library.a.d0() != null && getPlaylistSession() != null) {
                notifyActivityOfEvent(61);
                return true;
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        s1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        bundle.putBoolean("intent_key_library_edit_sections", getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        boolean z10;
        super.onStart();
        boolean z11 = this.f43780b;
        Qb.a.f15781a.getClass();
        if (z11 != Qb.a.h()) {
            this.f43780b = Qb.a.h();
            invalidateOptionsMenu();
        }
        if (isDownloadedMusicMode()) {
            z10 = true;
        } else {
            p144gc.d dVarD = p144gc.d.d();
            Context context = getContext();
            dVarD.getClass();
            if (p144gc.d.f(context)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        this.f43779a = z10;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b bVar) {
        super.onSubscriptionStatusUpdateEvent(bVar);
        boolean z10 = this.f43780b;
        Qb.a.f15781a.getClass();
        if (z10 != Qb.a.h()) {
            this.f43780b = Qb.a.h();
            s1();
        }
        invalidateOptionsMenu();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        ViewGroup viewGroup = (ViewGroup) this.rootView.findViewById(R.id.library_main_container);
        if (viewGroup.getChildCount() > 1) {
            int childCount = viewGroup.getChildCount() - 1;
            while (childCount >= 0) {
                View childAt = viewGroup.getChildAt(childCount);
                for (int i10 = childCount - 1; i10 >= 0; i10--) {
                    View childAt2 = viewGroup.getChildAt(i10);
                    if (childAt2.getId() == childAt.getId()) {
                        getResources().getResourceName(childAt2.getId());
                        RecyclerView recyclerView = (RecyclerView) childAt2.findViewById(R.id.library_main_recyclerview);
                        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) childAt2.findViewById(R.id.library_refresh_layout);
                        if (swipeRefreshLayout != null && swipeRefreshLayout.f33862c) {
                            swipeRefreshLayout.setRefreshing(false);
                        }
                        if (recyclerView != null) {
                            recyclerView.setAdapter(null);
                        }
                        viewGroup.removeViewAt(i10);
                        childCount--;
                    }
                }
                childCount--;
            }
        }
    }

    public final p225kc.a r1() {
        String string;
        p225kc.a aVar = new p225kc.a();
        if (isAddMusicToPlaylistMode()) {
            string = getString(R.string.playlist_edit_add_music);
        } else if (isDownloadedMusicMode()) {
            string = getString(R.string.downloaded_music);
        } else {
            string = this.f43780b ? getString(R.string.setting_library) : "";
        }
        aVar.f62810a = string;
        aVar.f62814e = true;
        aVar.f62815f = isDownloadedMusicMode();
        if (this.f43780b) {
            aVar.f62810a = getString(R.string.setting_library);
            aVar.f62811b = getString(R.string.offline_filter_switch_text);
            aVar.f62812c = true;
        }
        if (!this.f43780b || !F9.o.t()) {
            aVar.f62812c = false;
            aVar.f62814e = false;
        } else if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            aVar.f62816g = f1.d(getContext());
            aVar.f62811b = getString(R.string.library_edit_done);
            aVar.f62812c = true;
            aVar.f62814e = false;
            aVar.f62813d = getResources().getColor(R.color.color_primary);
        } else {
            aVar.f62816g = f1.d(getContext());
            aVar.f62812c = true;
            aVar.f62814e = true;
            aVar.f62813d = getResources().getColor(R.color.system_gray);
            aVar.f62815f = p202ja.Y.f();
        }
        isAddMusicToPlaylistMode();
        return aVar;
    }

    public final void s1() {
        if (f1.j(getContext())) {
            setToolbarCollapseViewVisible(true);
            initializeToolbarCollapseViewVisible(r1());
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
        LibraryFragment libraryFragment;
        if ((isDownloadedMusicMode() && !f1.j(getContext())) || isAddMusicToPlaylistMode() || (libraryFragment = (LibraryFragment) getChildFragmentManager().E("LibraryFragment")) == null) {
            return;
        }
        libraryFragment.scrollToTop();
    }
}
