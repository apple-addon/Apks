package com.apple.android.music.library.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryViewModel;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p000A.C0001b;
import p047C3.C0532k;
import p105Eh.EnumC1101b;
import p118F9.C1355a;
import p118F9.C1369o;
import p134G4.C1505A;
import p167Hh.C1976i;
import p178I7.C2315b;
import p195J3.C2452E;
import p230Kh.C3334o;
import p347Qb.C4777a;
import p494Xh.C7847c;
import p658gc.C18715d;
import p712ja.C19412Y;
import p714jc.C19496a;
import p735kc.C19913a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class LibraryActivityFragment extends BaseActivityFragment {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f45004j = 0;

    /* JADX INFO: renamed from: a */
    public boolean f45005a;

    /* JADX INFO: renamed from: b */
    public boolean f45006b;

    /* JADX INFO: renamed from: c */
    public int f45007c = 0;

    /* JADX INFO: renamed from: d */
    public ViewDataBinding f45008d;

    /* JADX INFO: renamed from: e */
    public boolean f45009e;

    /* JADX INFO: renamed from: f */
    public LibraryViewModel f45010f;

    /* JADX INFO: renamed from: g */
    public C12743d f45011g;

    /* JADX INFO: renamed from: h */
    public C1976i f45012h;

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void autoPlayContent() {
        if (C1369o.m2323t()) {
            C1355a.b bVar = new C1355a.b();
            bVar.f4129e = true;
            bVar.f4126b = 1;
            bVar.f4128d = 0L;
            C13606L0.m17217L(new C1355a(bVar), getContext(), null);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return Event.PageContext.Library.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        C4777a.f15977a.getClass();
        if (C4777a.m7056j()) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", Event.PageDetails.upsell.name());
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return Event.PageContext.LibraryMenuSelection.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return Event.PageType.Library.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        MediaLibrary mediaLibraryM15114d0;
        if (!C15557f1.m19406j(getContext()) || !this.f45006b) {
            return R.menu.app_bar_main;
        }
        if (C15557f1.m19406j(getContext()) && this.f45006b && (mediaLibraryM15114d0 = C10503a.m15114d0()) != null && ((C10503a) mediaLibraryM15114d0).m15123e0()) {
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
                int i10 = LibraryActivityFragment.f45004j;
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
                int i10 = LibraryActivityFragment.f45004j;
                if (libraryActivityFragment.getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    C12622G c12622g = (C12622G) libraryActivityFragment.getChildFragmentManager().m12158E("G");
                    if (c12622g != null) {
                        c12622g.m16463g1();
                    }
                    libraryActivityFragment.setIsShowLibrarySectionEditMode(false);
                }
            }
        });
        this.observeChangesFromActivity.observeEvent(55, new BasePropertiesChangeViewModelObserver<MediaLibrary.MediaLibraryState>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryActivityFragment.6
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(MediaLibrary.MediaLibraryState mediaLibraryState) {
                LibraryActivityFragment libraryActivityFragment = LibraryActivityFragment.this;
                boolean z10 = libraryActivityFragment.f45006b;
                C4777a.f15977a.getClass();
                if (z10 != C4777a.m7054h()) {
                    libraryActivityFragment.f45006b = C4777a.m7054h();
                    libraryActivityFragment.invalidateOptionsMenu();
                }
                if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
                    libraryActivityFragment.m16466s1();
                }
            }
        });
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 4914 && i11 == -1) {
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onAttach(Context context) {
        super.onAttach(context);
        C7847c c7847c = C10503a.f38360F;
        C12741c c12741c = new C12741c(this);
        c7847c.getClass();
        this.f45012h = new C3334o(c7847c, c12741c).m32279j(new C1505A(7), new C2452E(3));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            if (C15557f1.m19406j(getContext())) {
                ((C12622G) getChildFragmentManager().m12158E("G")).m16463g1();
                if (getChildFragmentManager().m12166Q()) {
                    return false;
                }
                getChildFragmentManager().m12170U();
            }
            setIsShowLibrarySectionEditMode(false);
            return true;
        }
        if (((LibraryFragment) getChildFragmentManager().m12158E("LibraryFragment")) == null) {
            return super.onBackPressed();
        }
        if (getPlaylistSession() == null) {
            return super.onBackPressed();
        }
        if (C10503a.m15114d0() != null && getPlaylistSession() != null) {
            notifyActivityOfEvent(62);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004a  */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f45009e = bundle.getBoolean("intent_key_library_edit_sections", false);
        } else {
            this.f45009e = getArguments().getBoolean("intent_key_library_edit_sections", false);
            this.f45007c = getArguments().getInt("intent_key_playlist_track_count", 0);
        }
        getArguments();
        this.f45007c = getArguments().getInt("intent_key_playlist_track_count", 0);
        if (!isDownloadedMusicMode()) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context context = getContext();
            c18715dM24829d.getClass();
            z10 = C18715d.m24831f(context) ? false : true;
        }
        this.f45005a = z10;
        C4777a.f15977a.getClass();
        this.f45006b = C4777a.m7054h();
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(LibraryViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45010f = (LibraryViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        getChildFragmentManager().m12174Y(new C19496a(), true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (this.f45005a) {
            pushPlayActivityFeatureName("downloaded_music");
        } else {
            setPlayActivityFeatureName("library");
        }
        if (this.f45008d == null) {
            ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(layoutInflater, R.layout.activity_library, viewGroup, false, C8878g.f31039b);
            this.f45008d = viewDataBindingM11715d;
            this.rootView = (ViewGroup) viewDataBindingM11715d.f31017d;
        }
        AbstractC8989G childFragmentManager = getChildFragmentManager();
        LibraryFragment libraryFragment = (LibraryFragment) childFragmentManager.m12158E("LibraryFragment");
        if (libraryFragment == null) {
            libraryFragment = new LibraryFragment();
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        if (isAddMusicToPlaylistMode()) {
            bundle2.putBoolean("intent_key_library_add_music", isAddMusicToPlaylistMode());
            bundle2.putInt("intent_key_playlist_track_count", this.f45007c);
        }
        bundle2.putBoolean("intent_key_show_offline_banner", getArguments().getBoolean("intent_key_show_offline_banner", false));
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("playActivityFeatureName")) != null) {
            bundle2.putString("playActivityFeatureName", string);
        }
        libraryFragment.setArguments(bundle2);
        libraryFragment.isAdded();
        if (!libraryFragment.isAdded() && !childFragmentManager.m12166Q()) {
            C9008a c9008a = new C9008a(childFragmentManager);
            c9008a.mo12268d(R.id.library_main_container, libraryFragment, "LibraryFragment", 1);
            c9008a.m12297h(false);
        }
        if (isAutoPlay()) {
            autoPlayContent();
        }
        if (C0001b.m7g() && this.f45006b && C19412Y.m25739g()) {
            m16466s1();
        }
        if (this.f45009e && getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES && this.f45006b) {
            setIsShowLibrarySectionEditMode(true);
        }
        this.f45010f.getLibraryStateLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<LibraryState>() { // from class: com.apple.android.music.library.fragments.LibraryActivityFragment.1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(LibraryState libraryState) {
                if (libraryState == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    LibraryActivityFragment libraryActivityFragment = LibraryActivityFragment.this;
                    int i10 = LibraryActivityFragment.f45004j;
                    if (C15557f1.m19406j(libraryActivityFragment.getContext())) {
                        if (((C12622G) libraryActivityFragment.getChildFragmentManager().m12158E("G")) == null && !libraryActivityFragment.getChildFragmentManager().m12166Q()) {
                            C12622G c12622g = new C12622G();
                            AbstractC8989G childFragmentManager2 = libraryActivityFragment.getChildFragmentManager();
                            childFragmentManager2.getClass();
                            C9008a c9008a2 = new C9008a(childFragmentManager2);
                            c9008a2.mo12268d(R.id.library_main_container, c12622g, "G", 1);
                            c9008a2.m12267c(null);
                            c9008a2.m12297h(false);
                        }
                        libraryActivityFragment.invalidateOptionsMenu();
                    }
                } else {
                    LibraryActivityFragment libraryActivityFragment2 = LibraryActivityFragment.this;
                    int i11 = LibraryActivityFragment.f45004j;
                    if (((C12622G) libraryActivityFragment2.getChildFragmentManager().m12158E("G")) != null && !libraryActivityFragment2.getChildFragmentManager().m12166Q()) {
                        libraryActivityFragment2.getChildFragmentManager().m12170U();
                        AbstractC8989G childFragmentManager3 = libraryActivityFragment2.getChildFragmentManager();
                        ArrayList arrayList = LibraryFragment.f45072m0;
                        childFragmentManager3.m12158E("LibraryFragment");
                        libraryActivityFragment2.invalidateOptionsMenu();
                    }
                }
                LibraryActivityFragment libraryActivityFragment3 = LibraryActivityFragment.this;
                libraryActivityFragment3.initializeToolbarCollapseViewVisible(libraryActivityFragment3.m16465r1());
            }
        });
        onPageContentReady("Library");
        return this.f45008d.f31017d;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        this.f45010f = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        this.rootView = null;
        this.f45008d = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDetach() {
        super.onDetach();
        C12743d c12743d = this.f45011g;
        if (c12743d != null) {
            c12743d.dispose();
        }
        C1976i c1976i = this.f45012h;
        if (c1976i != null) {
            EnumC1101b.m1809a(c1976i);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (C15557f1.m19406j(getContext())) {
            return;
        }
        for (ComponentCallbacksC9028o componentCallbacksC9028o : getChildFragmentManager().f31340c.m12262f()) {
            if (componentCallbacksC9028o instanceof LibraryFragment) {
                LibraryFragment libraryFragment = (LibraryFragment) componentCallbacksC9028o;
                libraryFragment.m16505J1();
                super.onFragmentChange(libraryFragment.f46616d, libraryFragment.getCallback(), z10);
                return;
            }
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        boolean z10 = false;
        if (getContext() instanceof BaseActivity ? ((BaseActivity) getContext()).m15639d0() : false) {
            return super.onOptionsItemSelected(menuItem);
        }
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            if (getPlaylistSession() != null) {
                if (C10503a.m15114d0() != null && getPlaylistSession() != null) {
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
            if (C10503a.m15114d0() != null && getPlaylistSession() != null) {
                notifyActivityOfEvent(61);
                return true;
            }
        }
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        m16466s1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        bundle.putBoolean("intent_key_library_edit_sections", getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        boolean z10;
        super.onStart();
        boolean z11 = this.f45006b;
        C4777a.f15977a.getClass();
        if (z11 != C4777a.m7054h()) {
            this.f45006b = C4777a.m7054h();
            invalidateOptionsMenu();
        }
        if (isDownloadedMusicMode()) {
            z10 = true;
        } else {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context context = getContext();
            c18715dM24829d.getClass();
            if (C18715d.m24831f(context)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        this.f45005a = z10;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b c2315b) {
        super.onSubscriptionStatusUpdateEvent(c2315b);
        boolean z10 = this.f45006b;
        C4777a.f15977a.getClass();
        if (z10 != C4777a.m7054h()) {
            this.f45006b = C4777a.m7054h();
            m16466s1();
        }
        invalidateOptionsMenu();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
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
                        if (swipeRefreshLayout != null && swipeRefreshLayout.f34378c) {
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

    /* JADX INFO: renamed from: r1 */
    public final C19913a m16465r1() {
        String string;
        C19913a c19913a = new C19913a();
        if (isAddMusicToPlaylistMode()) {
            string = getString(R.string.playlist_edit_add_music);
        } else if (isDownloadedMusicMode()) {
            string = getString(R.string.downloaded_music);
        } else {
            string = this.f45006b ? getString(R.string.setting_library) : "";
        }
        c19913a.f64425a = string;
        c19913a.f64429e = true;
        c19913a.f64430f = isDownloadedMusicMode();
        if (this.f45006b) {
            c19913a.f64425a = getString(R.string.setting_library);
            c19913a.f64426b = getString(R.string.offline_filter_switch_text);
            c19913a.f64427c = true;
        }
        if (!this.f45006b || !C1369o.m2323t()) {
            c19913a.f64427c = false;
            c19913a.f64429e = false;
        } else if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            c19913a.f64431g = C15557f1.m19400d(getContext());
            c19913a.f64426b = getString(R.string.library_edit_done);
            c19913a.f64427c = true;
            c19913a.f64429e = false;
            c19913a.f64428d = getResources().getColor(R.color.color_primary);
        } else {
            c19913a.f64431g = C15557f1.m19400d(getContext());
            c19913a.f64427c = true;
            c19913a.f64429e = true;
            c19913a.f64428d = getResources().getColor(R.color.system_gray);
            c19913a.f64430f = C19412Y.m25738f();
        }
        isAddMusicToPlaylistMode();
        return c19913a;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m16466s1() {
        if (C15557f1.m19406j(getContext())) {
            setToolbarCollapseViewVisible(true);
            initializeToolbarCollapseViewVisible(m16465r1());
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final void scrollToTop() {
        LibraryFragment libraryFragment;
        if ((isDownloadedMusicMode() && !C15557f1.m19406j(getContext())) || isAddMusicToPlaylistMode() || (libraryFragment = (LibraryFragment) getChildFragmentManager().m12158E("LibraryFragment")) == null) {
            return;
        }
        libraryFragment.scrollToTop();
    }
}
