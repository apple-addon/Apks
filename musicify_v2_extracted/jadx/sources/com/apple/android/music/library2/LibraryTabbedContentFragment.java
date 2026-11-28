package com.apple.android.music.library2;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.J0;
import O4.C1810u;
import S.B0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.actionsheet.b0;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.google.android.material.tabs.TabLayout;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import p202ja.Y;
import p338q8.H4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/library2/LibraryTabbedContentFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryTabbedContentFragment extends BaseActivityFragment implements J {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f44138W = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public y f44139H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public J0 f44140L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public J0 f44141M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public J0 f44142Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final com.apple.android.music.common.B f44143T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f44144U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final p020ai.t f44145V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC1721r0 f44146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC1721r0 f44147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC1721r0 f44148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public UpdateLibraryEvent f44149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f44150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public H4 f44151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public H f44152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.material.tabs.c f44153h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f44154j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f44155k;
    public final d0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public b0 f44156x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public x f44157y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44159b;

        static {
            int[] iArr = new int[LibraryState.values().length];
            try {
                iArr[LibraryState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LibraryState.LIBRARY_EDIT_CATEGORIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f44158a = iArr;
            int[] iArr2 = new int[Q7.e.a.values().length];
            try {
                iArr2[Q7.e.a.MLI_INITIATE_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Q7.e.a.MLI_PROGRESS_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Q7.e.a.MLI_CONNECTIVITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Q7.e.a.MLI_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f44159b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public LibraryTabbedContentFragment() {
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f44154j = a0.a(this, h3.b(ActivityViewModel.class), new b(), new c(), new d());
        this.f44155k = a0.a(this, h3.b(ActionBannerViewModel.class), new e(), new f(), new g());
        this.l = a0.a(this, h3.b(MLIViewModel.class), new h(), new i(), new j());
        this.f44143T = new com.apple.android.music.common.B();
        this.f44144U = -1;
        this.f44145V = p020ai.l.b(new F7.v(this, 3));
    }

    public static boolean r1(LibraryTabbedContentFragment libraryTabbedContentFragment, MenuItem menuItem) {
        kotlin.jvm.internal.l.g(menuItem, "menuItem");
        return super.onOptionsItemSelected(menuItem);
    }

    public static boolean s1(LibraryTabbedContentFragment libraryTabbedContentFragment) {
        return super.onBackPressed();
    }

    @Override // com.apple.android.music.library2.J
    public final void F() {
        InterfaceC1721r0 interfaceC1721r0 = this.f44147b;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars.");
        }
        setToolbarCollapseViewVisible(true);
        initializeToolbarCollapseViewVisible(t1());
        H4 h10 = this.f44151f;
        if (h10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        TabLayout slidingTabs = h10.f70085b0;
        kotlin.jvm.internal.l.f(slidingTabs, "slidingTabs");
        slidingTabs.setVisibility(getLibraryViewModel().getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES ? 0 : 8);
        removeErrorPage();
        u1();
        if (this.f44140L == null) {
            showLoader(true);
            J0 j10 = this.f44140L;
            if (j10 != null) {
                j10.a(new CancellationException("Reloading Library content; cancel the previous wait task"));
            }
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            J0 j0C = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new A(2, null), 3);
            j0C.G(new U5.N(this, 5));
            this.f44140L = j0C;
            if (A.b.g()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.h()) {
                    l(true);
                    b0 b0Var = this.f44156x;
                    if (b0Var != null) {
                        getLibraryViewModel().getHeadersLiveResult().observe(getViewLifecycleOwner(), b0Var);
                    } else {
                        showLoader(false);
                    }
                    x xVar = this.f44157y;
                    if (xVar != null) {
                        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), xVar);
                    }
                    y yVar = this.f44139H;
                    if (yVar != null) {
                        ((ActionBannerViewModel) this.f44155k.getValue()).getActionBannerLiveResult().observe(getViewLifecycleOwner(), yVar);
                    }
                }
            }
        }
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final InterfaceC1721r0 getF44119j() {
        return this.f44148c;
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: I, reason: from getter */
    public final UpdateLibraryEvent getF44120k() {
        return this.f44149d;
    }

    @Override // com.apple.android.music.library2.J
    public final void P0(InterfaceC1721r0 interfaceC1721r0) {
        this.f44147b = interfaceC1721r0;
    }

    @Override // com.apple.android.music.library2.J
    public final void Q(InterfaceC1721r0 interfaceC1721r0) {
        this.f44146a = interfaceC1721r0;
    }

    @Override // com.apple.android.music.library2.J
    public final void Q0() {
        this.f44150e = true;
    }

    @Override // com.apple.android.music.library2.J
    public final void R0(J0 j10) {
        this.f44141M = j10;
    }

    @Override // com.apple.android.music.library2.J
    public final void S(UpdateLibraryEvent updateLibraryEvent) {
        this.f44149d = updateLibraryEvent;
    }

    @Override // com.apple.android.music.library2.J
    public final boolean V() {
        H4 h10 = this.f44151f;
        if (h10 != null) {
            return h10.f70084a0.getAdapter() == this.f44152g && getLibraryViewModel().getHeadersLiveResult().hasActiveObservers();
        }
        kotlin.jvm.internal.l.m("binding");
        throw null;
    }

    @Override // com.apple.android.music.library2.J
    public final void W(InterfaceC1721r0 interfaceC1721r0) {
        this.f44148c = interfaceC1721r0;
    }

    @Override // com.apple.android.music.library2.J
    public final String b0() {
        return "LibraryTabbedContentFragment";
    }

    @Override // com.apple.android.music.library2.J
    public final Loader e0() {
        H4 h10 = this.f44151f;
        if (h10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        Loader initImportProgressLoader = h10.f70082Y;
        kotlin.jvm.internal.l.f(initImportProgressLoader, "initImportProgressLoader");
        return initImportProgressLoader;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        Qb.a.f15781a.getClass();
        if (!Qb.a.j()) {
            return p042bi.H.r(new Pair("name", "upsell"));
        }
        if (((ActionBannerViewModel) this.f44155k.getValue()).getActionBannerLiveResult().getValue() != null) {
            return p042bi.H.r(new Pair("referralStatus", ((MLIViewModel) this.l.getValue()).getProgressStatus().a()));
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return "LibraryMenuSelection";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || ((com.apple.android.medialibrary.library.a) mediaLibraryD0).e0()) {
            return R.menu.app_bar_main;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getRefUrl() {
        return ((MLIViewModel) this.l.getValue()).getMetricsRefUrl();
    }

    @Override // com.apple.android.music.library2.J
    public final void k(String str, String str2, String str3, boolean z10) {
        H h3 = this.f44152g;
        int size = h3 != null ? h3.l.size() : 0;
        if (V() && size > 0 && getLibraryViewModel().getLibraryRefreshingState().getValue().booleanValue()) {
            getLibraryViewModel().updatePullToRefreshState(false);
        } else {
            super.k(str, str2, str3, z10);
        }
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: m, reason: from getter */
    public final InterfaceC1721r0 getF44118h() {
        return this.f44147b;
    }

    @Override // com.apple.android.music.library2.J
    public final void n(UpdateLibraryEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        super.showLoader(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar != null) {
            if (dVar != null) {
                dVar.observeEvent(54, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library2.LibraryTabbedContentFragment.observeChangesForNavigationFragment.1
                    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                    public void onUpdate(Object payload) {
                        if (LibraryTabbedContentFragment.this.getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                            LibraryViewModel.commitChangesToLibrarySections$default(LibraryTabbedContentFragment.this.getLibraryViewModel(), null, 1, null);
                            LibraryTabbedContentFragment.this.f();
                        }
                    }
                });
            }
            com.apple.android.music.viewmodel.d dVar2 = this.observeChangesFromActivity;
            if (dVar2 != null) {
                dVar2.observeEvent(53, new BasePropertiesChangeViewModelObserver<Boolean>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library2.LibraryTabbedContentFragment.observeChangesForNavigationFragment.2
                    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                    public void onUpdate(Boolean isChecked) {
                        LibraryTabbedContentFragment libraryTabbedContentFragment = LibraryTabbedContentFragment.this;
                        int i10 = LibraryTabbedContentFragment.f44138W;
                        if (libraryTabbedContentFragment.getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                            if (kotlin.jvm.internal.l.c(isChecked, Boolean.TRUE) && !LibraryTabbedContentFragment.this.isDownloadedMusicMode()) {
                                LibraryTabbedContentFragment.this.setDownloadedMusicMode(true);
                            } else if (kotlin.jvm.internal.l.c(isChecked, Boolean.FALSE) && LibraryTabbedContentFragment.this.isDownloadedMusicMode()) {
                                LibraryTabbedContentFragment.this.setDownloadedMusicMode(false);
                            }
                        }
                    }
                });
            }
            com.apple.android.music.viewmodel.d dVar3 = this.observeChangesFromActivity;
            if (dVar3 != null) {
                dVar3.observeEvent(79, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library2.LibraryTabbedContentFragment.observeChangesForNavigationFragment.3
                    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                    public void onUpdate(Object payload) {
                        Boolean boolValueOf;
                        Bundle arguments = LibraryTabbedContentFragment.this.getArguments();
                        if (arguments != null) {
                            J.a aVar = J.f44065t;
                            aVar.getClass();
                            String str = J.a.f44067b;
                            if (arguments.getBoolean(str)) {
                                Bundle arguments2 = LibraryTabbedContentFragment.this.getArguments();
                                if (arguments2 != null) {
                                    aVar.getClass();
                                    arguments2.remove(str);
                                }
                                Bundle arguments3 = LibraryTabbedContentFragment.this.getArguments();
                                if (arguments3 != null) {
                                    aVar.getClass();
                                    boolValueOf = Boolean.valueOf(arguments3.getBoolean(J.a.f44068c));
                                } else {
                                    boolValueOf = null;
                                }
                                int i10 = LibraryTabbedContentFragment.f44138W;
                                if (kotlin.jvm.internal.l.c(boolValueOf, Boolean.TRUE)) {
                                    LibraryTabbedContentFragment.this.setDownloadedMusicMode(true);
                                    Y.u(true);
                                } else {
                                    LibraryTabbedContentFragment.this.setDownloadedMusicMode(false);
                                    Y.u(false);
                                }
                                LibraryTabbedContentFragment libraryTabbedContentFragment = LibraryTabbedContentFragment.this;
                                libraryTabbedContentFragment.initializeToolbarCollapseViewVisible(libraryTabbedContentFragment.t1());
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        return o0(new C1810u(this, 4));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        d0 d0Var = this.f44154j;
        libraryViewModel.init((ActivityViewModel) d0Var.getValue(), (ActivityViewModel) d0Var.getValue());
        this.f44156x = new b0(this, 1);
        int i10 = 0;
        this.f44157y = new x(this, i10);
        this.f44139H = new y(this, i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("library");
        H4 h10 = (H4) androidx.databinding.g.d(inflater, R.layout.fragment_library_tabbed, viewGroup, false, androidx.databinding.g.f30585b);
        h10.g0(getViewLifecycleOwner());
        h10.o0(getMainViewModel().getLiveStatusBarHeight());
        this.f44151f = h10;
        kotlin.jvm.internal.l.f(getParentFragmentManager(), "getParentFragmentManager(...)");
        List<LibrarySections> value = getLibraryViewModel().getHeadersLiveResult().getValue();
        if (value == null) {
            value = p042bi.x.f36258a;
        }
        H4 h11 = this.f44151f;
        if (h11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        H h3 = new H(this, value);
        this.f44152g = h3;
        h11.f70084a0.setAdapter(h3);
        H4 h12 = this.f44151f;
        if (h12 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        com.google.android.material.tabs.c cVar = new com.google.android.material.tabs.c(h12.f70085b0, h12.f70084a0, false, new I3.K(this));
        cVar.a();
        this.f44153h = cVar;
        e0().setLoaderSize(f1.g().widthPixels / 2);
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            b1(new F7.n(this, 5));
        } else {
            if (F9.o.t()) {
                F();
            } else {
                Z0();
            }
            u();
        }
        MutableLiveData mutableLiveData = StoreListener.f51179i;
        if (mutableLiveData != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new androidx.lifecycle.K<I7.b>() { // from class: com.apple.android.music.library2.LibraryTabbedContentFragment$setupListeners$2
                @Override // androidx.lifecycle.K
                public void onChanged(I7.b e10) {
                    if (e10 != null) {
                        LibraryTabbedContentFragment libraryTabbedContentFragment = this.this$0;
                        int i10 = LibraryTabbedContentFragment.f44138W;
                        libraryTabbedContentFragment.onSubscriptionStatusUpdateEvent(e10);
                    }
                }
            });
        }
        this.f44143T.b(new B0(this, 4));
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f44142Q = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new B(this, null), 3);
        H4 h13 = this.f44151f;
        if (h13 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        h13.f70085b0.a(new C(this));
        H4 h14 = this.f44151f;
        if (h14 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        this.f44144U = h14.f70085b0.getSelectedTabPosition();
        H4 h15 = this.f44151f;
        if (h15 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View view = h15.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        if (getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            LibraryViewModel.commitChangesToLibrarySections$default(getLibraryViewModel(), null, 1, null);
        }
        this.f44143T.a();
        H4 h10 = this.f44151f;
        if (h10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        h10.f70084a0.setAdapter(null);
        this.f44152g = null;
        com.google.android.material.tabs.c cVar = this.f44153h;
        if (cVar != null) {
            cVar.b();
        }
        this.f44153h = null;
        InterfaceC1721r0 interfaceC1721r0 = this.f44146a;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, "fragment view destroyed");
        }
        this.f44146a = null;
        InterfaceC1721r0 interfaceC1721r1 = this.f44147b;
        if (interfaceC1721r1 != null) {
            J3.I.a(interfaceC1721r1, "fragment view destroyed");
        }
        this.f44147b = null;
        InterfaceC1721r0 interfaceC1721r2 = this.f44148c;
        if (interfaceC1721r2 != null) {
            J3.I.a(interfaceC1721r2, "fragment view destroyed");
        }
        this.f44148c = null;
        J0 j10 = this.f44141M;
        if (j10 != null) {
            j10.Q(new CancellationException("fragment view destroyed"));
        }
        this.f44141M = null;
        J0 j11 = this.f44142Q;
        if (j11 != null) {
            j11.Q(new CancellationException("fragment view destroyed"));
        }
        this.f44142Q = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            return;
        }
        kotlin.jvm.internal.l.f(getParentFragmentManager(), "getParentFragmentManager(...)");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        return n0(item, new O4.D(this, 6));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        S(null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (e10.c() && e10.a()) {
            reload();
        } else if (e10.d() || !e10.a()) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        reload();
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: p0, reason: from getter */
    public final InterfaceC1721r0 getF44117g() {
        return this.f44146a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        if (this.f44150e) {
            this.f44150e = false;
            p080dc.c.d("LF_NetworkEvent", "recoverLibraryFromStateError: ", true);
            B0();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                u1();
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null) {
                    MediaLibrary.MediaLibraryState mediaLibraryState = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h;
                    kotlin.jvm.internal.l.f(mediaLibraryState, "state(...)");
                    if (I0(mediaLibraryState)) {
                        return;
                    }
                    showLoader(true);
                    return;
                }
                return;
            }
        }
        H4 h10 = this.f44151f;
        if (h10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        TabLayout slidingTabs = h10.f70085b0;
        kotlin.jvm.internal.l.f(slidingTabs, "slidingTabs");
        slidingTabs.setVisibility(8);
        removeErrorPage();
        H4 h11 = this.f44151f;
        if (h11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        if (h11.f70084a0.getAdapter() instanceof V) {
            return;
        }
        H4 h12 = this.f44151f;
        if (h12 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        h12.f70084a0.setAdapter(new V(this));
        setToolbarCollapseViewVisible(false);
        g0();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean z10) {
        if (z10) {
            H4 h10 = this.f44151f;
            if (h10 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            RecyclerView.f adapter = h10.f70084a0.getAdapter();
            if (adapter != null && adapter.d() > 0) {
                return;
            }
        } else {
            J0 j10 = this.f44140L;
            if (j10 != null) {
                j10.Q(new CancellationException("Loader is explicitly dismissed; cancel the Library page content wait task."));
            }
        }
        super.showLoader(z10);
    }

    public final p225kc.a t1() {
        p225kc.a aVar = new p225kc.a();
        aVar.f62810a = T(isAddMusicToPlaylistMode(), isDownloadedMusicMode());
        aVar.f62814e = true;
        aVar.f62815f = isDownloadedMusicMode();
        Qb.a.f15781a.getClass();
        if (Qb.a.h()) {
            aVar.f62810a = getString(R.string.setting_library);
            aVar.f62811b = getString(R.string.offline_filter_switch_text);
            aVar.f62812c = true;
        }
        if (!Qb.a.h() || !F9.o.t()) {
            aVar.f62812c = false;
            aVar.f62814e = false;
        } else if (getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            aVar.f62816g = f1.d(requireContext());
            aVar.f62811b = getString(R.string.library_edit_done);
            aVar.f62812c = true;
            aVar.f62814e = false;
            aVar.f62813d = requireContext().getColor(R.color.color_primary);
        } else {
            aVar.f62816g = f1.d(requireContext());
            aVar.f62812c = true;
            aVar.f62814e = true;
            aVar.f62813d = requireContext().getColor(R.color.system_gray);
            aVar.f62815f = Y.f();
        }
        isAddMusicToPlaylistMode();
        return aVar;
    }

    public final void u1() {
        H4 h10 = this.f44151f;
        if (h10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        if (h10.f70084a0.getAdapter() instanceof V) {
            H4 h11 = this.f44151f;
            if (h11 != null) {
                h11.f70084a0.setAdapter(this.f44152g);
            } else {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.library2.J
    public final InterfaceC1721r0 y() {
        return this.f44141M;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return this;
    }
}
