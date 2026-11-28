package com.apple.android.music.library2;

import F7.C1128g;
import I.C1260q0;
import K.C1525b0;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Sb.C2305w;
import U5.C2431e;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.a0;
import androidx.lifecycle.C2915m;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.C3241s;
import com.airbnb.epoxy.c0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.C3613k0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3276e;
import com.apple.android.music.commerce.fragments.Y;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.F0;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.v0;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;
import p338q8.F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/library2/LibraryRecyclerContentFragment;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LibraryRecyclerContentFragment extends TopNavigationEpoxyFragment implements J {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f44101d0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.airbnb.epoxy.r f44102H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final d0 f44103L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final d0 f44104M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final d0 f44105Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public C3276e f44106T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public C2915m f44107U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.p f44108V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Y f44109W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public C3658p f44110X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.q f44111Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public J0 f44112Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public J0 f44113a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.B f44114b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public J0 f44115c0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f44116f = p020ai.l.b(new Sa.G(4));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC1721r0 f44117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC1721r0 f44118h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC1721r0 f44119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public UpdateLibraryEvent f44120k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public F4 f44121x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public LibraryMainContentEpoxyController f44122y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44123a;

        static {
            int[] iArr = new int[LibraryState.values().length];
            try {
                iArr[LibraryState.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LibraryState.LIBRARY_EDIT_PINS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LibraryState.LIBRARY_EDIT_CATEGORIES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LibraryState.DOWNLOADED_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f44123a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements F0.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f44127b;

        public c(int i10) {
            this.f44127b = i10;
        }

        @Override // com.apple.android.music.common.F0.d
        public final boolean a(int i10) {
            GridLayoutManager.c spanSizeLookup;
            LibraryMainContentEpoxyController libraryMainContentEpoxyController = LibraryRecyclerContentFragment.this.f44122y;
            return libraryMainContentEpoxyController != null && (spanSizeLookup = libraryMainContentEpoxyController.getSpanSizeLookup()) != null && spanSizeLookup.f(i10) == 1 && spanSizeLookup.f(i10 - this.f44127b) == 1;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public k() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public l() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = LibraryRecyclerContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryRecyclerContentFragment$startPageRefresh$1", f = "LibraryRecyclerContentFragment.kt", l = {902}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44137a;

        public m() {
            throw null;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(2, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f44137a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f44137a = 1;
                if (Nj.S.b(5000L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    public LibraryRecyclerContentFragment() {
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f44103L = a0.a(this, h3.b(ActivityViewModel.class), new d(), new e(), new f());
        this.f44104M = a0.a(this, h3.b(ActionBannerViewModel.class), new g(), new h(), new i());
        this.f44105Q = a0.a(this, h3.b(MLIViewModel.class), new j(), new k(), new l());
        this.f44114b0 = new com.apple.android.music.common.B();
    }

    public static boolean v1(LibraryRecyclerContentFragment libraryRecyclerContentFragment, MenuItem menuItem) {
        kotlin.jvm.internal.l.g(menuItem, "menuItem");
        return super.onOptionsItemSelected(menuItem);
    }

    public static boolean w1(LibraryRecyclerContentFragment libraryRecyclerContentFragment) {
        return super.onBackPressed();
    }

    public final void A1() {
        if (isFragmentFinishing()) {
            return;
        }
        i0();
        J0 j10 = this.f44113a0;
        if (j10 != null) {
            j10.Q(new CancellationException("Refreshing Library content; cancel the previous wait task"));
        }
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        J0 j0C = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new m(2, null), 3);
        j0C.G(new Vb.B(this, 6));
        this.f44113a0 = j0C;
    }

    @Override // com.apple.android.music.library2.J
    public final void F() {
        InterfaceC1721r0 interfaceC1721r0 = this.f44118h;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars.");
        }
        invalidateOptionsMenu();
        setToolbarCollapseViewVisible(false);
        removeErrorPage();
        com.airbnb.epoxy.r rVar = this.f44102H;
        LibraryMainContentEpoxyController libraryMainContentEpoxyController = this.f44122y;
        if (rVar != libraryMainContentEpoxyController) {
            if (libraryMainContentEpoxyController != null) {
                F4 f10 = this.f44121x;
                if (f10 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                f10.f69914Z.setController(libraryMainContentEpoxyController);
            }
            this.f44102H = this.f44122y;
        }
        F4 f11 = this.f44121x;
        if (f11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        f11.f69914Z.setOverScrollMode(1);
        if (this.f44112Z == null) {
            showLoader(true);
            J0 j10 = this.f44112Z;
            if (j10 != null) {
                j10.a(new CancellationException("Reloading Library content; cancel the previous wait task"));
            }
            androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
            kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            J0 j0C = C1699g.c(E.a.g(viewLifecycleOwner), null, null, new r(2, null), 3);
            j0C.G(new C2431e(this, 5));
            this.f44112Z = j0C;
            if (A.b.g()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.h()) {
                    l(false);
                    C3276e c3276e = this.f44106T;
                    if (c3276e != null) {
                        try {
                            getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c3276e);
                        } catch (IllegalArgumentException unused) {
                            getLibraryViewModel().getLibraryStateLiveResult().removeObserver(c3276e);
                            getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c3276e);
                        }
                    }
                    C2915m c2915m = this.f44107U;
                    if (c2915m != null) {
                        try {
                            getLibraryViewModel().getHeadersLiveResult().observe(getViewLifecycleOwner(), c2915m);
                        } catch (IllegalArgumentException unused2) {
                            getLibraryViewModel().getHeadersLiveResult().removeObserver(c2915m);
                            getLibraryViewModel().getHeadersLiveResult().observe(getViewLifecycleOwner(), c2915m);
                        }
                    }
                    com.apple.android.music.collection.mediaapi.viewmodel.p pVar = this.f44108V;
                    if (pVar != null) {
                        try {
                            getLibraryViewModel().getTitlesLiveResult().observe(getViewLifecycleOwner(), pVar);
                        } catch (IllegalArgumentException unused3) {
                            getLibraryViewModel().getTitlesLiveResult().removeObserver(pVar);
                            getLibraryViewModel().getTitlesLiveResult().observe(getViewLifecycleOwner(), pVar);
                        }
                    }
                    Y y10 = this.f44109W;
                    if (y10 != null) {
                        getLibraryViewModel().getRecentItemsLiveResult().observeForever(y10);
                    } else {
                        showLoader(false);
                    }
                    C3658p c3658p = this.f44110X;
                    if (c3658p != null) {
                        try {
                            getLibraryViewModel().getBannerProgressLiveResult().observe(getViewLifecycleOwner(), c3658p);
                        } catch (IllegalArgumentException unused4) {
                            getLibraryViewModel().getBannerProgressLiveResult().removeObserver(c3658p);
                            getLibraryViewModel().getBannerProgressLiveResult().observe(getViewLifecycleOwner(), c3658p);
                        }
                    }
                    com.apple.android.music.collection.mediaapi.viewmodel.q qVar = this.f44111Y;
                    if (qVar != null) {
                        try {
                            y1().getActionBannerLiveResult().observe(getViewLifecycleOwner(), qVar);
                        } catch (IllegalArgumentException unused5) {
                            y1().getActionBannerLiveResult().removeObserver(qVar);
                            y1().getActionBannerLiveResult().observe(getViewLifecycleOwner(), qVar);
                        }
                    }
                }
            }
        }
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final InterfaceC1721r0 getF44148c() {
        return this.f44119j;
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: I, reason: from getter */
    public final UpdateLibraryEvent getF44149d() {
        return this.f44120k;
    }

    @Override // com.apple.android.music.library2.J
    public final void P0(InterfaceC1721r0 interfaceC1721r0) {
        this.f44118h = interfaceC1721r0;
    }

    @Override // com.apple.android.music.library2.J
    public final void Q(InterfaceC1721r0 interfaceC1721r0) {
        this.f44117g = interfaceC1721r0;
    }

    @Override // com.apple.android.music.library2.J
    public final void Q0() {
        this.l = true;
    }

    @Override // com.apple.android.music.library2.J
    public final void R0(J0 j10) {
        this.f44115c0 = j10;
    }

    @Override // com.apple.android.music.library2.J
    public final void S(UpdateLibraryEvent updateLibraryEvent) {
        this.f44120k = updateLibraryEvent;
    }

    @Override // com.apple.android.music.library2.J
    public final boolean V() {
        return this.f44102H == this.f44122y && getLibraryViewModel().getHeadersLiveResult().hasActiveObservers();
    }

    @Override // com.apple.android.music.library2.J
    public final void W(InterfaceC1721r0 interfaceC1721r0) {
        this.f44119j = interfaceC1721r0;
    }

    @Override // com.apple.android.music.library2.J
    public String b0() {
        return "LibraryRecyclerContentFragment";
    }

    @Override // com.apple.android.music.library2.J
    public final Loader e0() {
        F4 f10 = this.f44121x;
        if (f10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        Loader initImportProgressLoader = f10.f69912X;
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
        if (y1().getActionBannerLiveResult().getValue() != null) {
            return p042bi.H.r(new Pair("referralStatus", ((MLIViewModel) this.f44105Q.getValue()).getProgressStatus().a()));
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        F4 f10 = this.f44121x;
        if (f10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        ScrollInterceptingEpoxyRecyclerView libraryRecycler = f10.f69914Z;
        kotlin.jvm.internal.l.f(libraryRecycler, "libraryRecycler");
        return libraryRecycler;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getRefUrl() {
        return ((MLIViewModel) this.f44105Q.getValue()).getMetricsRefUrl();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.f44116f.getValue();
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: m, reason: from getter */
    public final InterfaceC1721r0 getF44147b() {
        return this.f44118h;
    }

    @Override // com.apple.android.music.library2.J
    public final void n(UpdateLibraryEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
        B(event);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar == null || dVar == null) {
            return;
        }
        dVar.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library2.LibraryRecyclerContentFragment.observeChangesForNavigationFragment.1
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(DownloadServiceProgressAvailableEvent event) {
                LibraryRecyclerContentFragment.this.onDownloadServiceProgressAvailableEvent(event);
            }
        });
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        return o0(new C3659q(this, 0));
    }

    @Override // p398t8.c
    public final void onCollectionsDownloadedRefresh() {
        onSetOfflineAvailableSuccessMLEvent(new SetOfflineAvailableSuccessMLEvent(0, -1L, null));
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.apple.android.music.library2.p] */
    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        d0 d0Var = this.f44103L;
        libraryViewModel.init((ActivityViewModel) d0Var.getValue(), (ActivityViewModel) d0Var.getValue());
        this.f44106T = new C3276e(this, 3);
        int i10 = 1;
        this.f44107U = new C2915m(this, i10);
        this.f44108V = new com.apple.android.music.collection.mediaapi.viewmodel.p(this, i10);
        this.f44109W = new Y(this, 2);
        this.f44110X = new androidx.lifecycle.K() { // from class: com.apple.android.music.library2.p
            @Override // androidx.lifecycle.K
            public final void onChanged(Object obj) {
                C3643a c3643a = (C3643a) obj;
                int i11 = LibraryRecyclerContentFragment.f44101d0;
                LibraryRecyclerContentFragment libraryRecyclerContentFragment = this.f44289a;
                libraryRecyclerContentFragment.t1(new C3657o(libraryRecyclerContentFragment, libraryRecyclerContentFragment.getLibraryViewModel().getTitlesLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getHeadersLiveResult().getValue(), libraryRecyclerContentFragment.getLibraryViewModel().getRecentItemsLiveResult().getValue(), c3643a, libraryRecyclerContentFragment.y1().getActionBannerLiveResult().getValue()));
            }
        };
        this.f44111Y = new com.apple.android.music.collection.mediaapi.viewmodel.q(this, 1);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("library");
        this.f44121x = (F4) androidx.databinding.g.d(inflater, R.layout.fragment_library_recycler, viewGroup, false, androidx.databinding.g.f30585b);
        kotlin.jvm.internal.l.f(getParentFragmentManager(), "getParentFragmentManager(...)");
        LibraryMainContentEpoxyController libraryMainContentEpoxyControllerX1 = x1();
        F4 f10 = this.f44121x;
        if (f10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        f10.f69914Z.setController(libraryMainContentEpoxyControllerX1);
        this.f44102H = libraryMainContentEpoxyControllerX1;
        libraryMainContentEpoxyControllerX1.setRetryLibraryLoad(new C1128g(this, 4));
        this.f44122y = libraryMainContentEpoxyControllerX1;
        int iE = f1.e(getContext());
        LibraryMainContentEpoxyController libraryMainContentEpoxyController = this.f44122y;
        if (libraryMainContentEpoxyController != null) {
            libraryMainContentEpoxyController.setSpanCount(iE);
        }
        getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(iE);
        LibraryMainContentEpoxyController libraryMainContentEpoxyController2 = this.f44122y;
        gridLayoutManager.f33063n0 = libraryMainContentEpoxyController2 != null ? libraryMainContentEpoxyController2.getSpanSizeLookup() : null;
        getRecyclerView().setLayoutManager(gridLayoutManager);
        RecyclerView recyclerView = getRecyclerView();
        F0 f11 = new F0(getContext(), iE);
        f11.f40451j = false;
        f11.f40450i = new c(iE);
        f11.f40448g = new HashSet();
        recyclerView.g(f11);
        if (getLibraryViewModel().getTitlesLiveResult().getValue() == null) {
            LibraryViewModel libraryViewModel = getLibraryViewModel();
            LibraryStateInterpretor.State stateGenerateState = LibraryStateInterpretor.generateState(getLibraryViewModel().getCurrentLibraryState());
            kotlin.jvm.internal.l.f(stateGenerateState, "generateState(...)");
            libraryViewModel.notifyModeChanged(stateGenerateState);
        }
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            b1(new C1260q0(this, 3));
        } else {
            if (F9.o.t()) {
                F();
            } else {
                Z0();
            }
            u();
        }
        F4 f12 = this.f44121x;
        if (f12 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        f12.f69915a0.setOnRefreshListener(new G8.s(this, 4));
        MutableLiveData mutableLiveData = StoreListener.f51179i;
        if (mutableLiveData != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new androidx.lifecycle.K<I7.b>() { // from class: com.apple.android.music.library2.LibraryRecyclerContentFragment$setupListeners$3
                @Override // androidx.lifecycle.K
                public void onChanged(I7.b e10) {
                    if (e10 != null) {
                        LibraryRecyclerContentFragment libraryRecyclerContentFragment = this.this$0;
                        int i10 = LibraryRecyclerContentFragment.f44101d0;
                        libraryRecyclerContentFragment.onSubscriptionStatusUpdateEvent(e10);
                    }
                }
            });
        }
        LibraryMainContentEpoxyController libraryMainContentEpoxyController3 = this.f44122y;
        if (libraryMainContentEpoxyController3 != null) {
            F4 f13 = this.f44121x;
            if (f13 == null) {
                kotlin.jvm.internal.l.m("binding");
                throw null;
            }
            int iN = androidx.recyclerview.widget.p.d.n(3, 0);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(C3613k0.class);
            libraryMainContentEpoxyController3.setItemTouchHelper(new com.airbnb.epoxy.F(libraryMainContentEpoxyController3, f13.f69914Z, iN, C3613k0.class, arrayList).a(new C3660s(this, libraryMainContentEpoxyController3)));
        }
        this.f44114b0.b(new C1525b0(this, 6));
        F4 f14 = this.f44121x;
        if (f14 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        View view = f14.f30564d;
        kotlin.jvm.internal.l.f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        if (getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            LibraryViewModel.commitChangesToLibrarySections$default(getLibraryViewModel(), null, 1, null);
        }
        InterfaceC1721r0 interfaceC1721r0 = this.f44117g;
        if (interfaceC1721r0 != null) {
            J3.I.a(interfaceC1721r0, "fragment view destroyed");
        }
        this.f44117g = null;
        InterfaceC1721r0 interfaceC1721r1 = this.f44118h;
        if (interfaceC1721r1 != null) {
            J3.I.a(interfaceC1721r1, "fragment view destroyed");
        }
        this.f44118h = null;
        InterfaceC1721r0 interfaceC1721r2 = this.f44119j;
        if (interfaceC1721r2 != null) {
            J3.I.a(interfaceC1721r2, "fragment view destroyed");
        }
        this.f44119j = null;
        J0 j10 = this.f44115c0;
        if (j10 != null) {
            j10.Q(new CancellationException("fragment view destroyed"));
        }
        this.f44115c0 = null;
        Y y10 = this.f44109W;
        if (y10 != null) {
            getLibraryViewModel().getRecentItemsLiveResult().removeObserver(y10);
        }
        this.f44114b0.a();
        F4 f10 = this.f44121x;
        if (f10 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        f10.f69914Z.z0();
        this.f44102H = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        if (z10) {
            return;
        }
        kotlin.jvm.internal.l.f(getParentFragmentManager(), "getParentFragmentManager(...)");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        return n0(item, new C2305w(this, 2));
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        MediaLibrary mediaLibraryD0;
        kotlin.jvm.internal.l.g(menu, "menu");
        super.onPrepareOptionsMenu(menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.new_playlist);
        Qb.a.f15781a.getClass();
        if (Qb.a.h() && (mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0()) != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            if (menuItemFindItem != null) {
                menuItemFindItem.setVisible(true);
            }
        } else if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent event) {
        kotlin.jvm.internal.l.g(event, "event");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        boolean z10;
        List<LibrarySections> currentSectionHeaders;
        kotlin.jvm.internal.l.g(e10, "e");
        if (getCurrentLibraryState() == LibraryState.NORMAL && (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) != null) {
            z10 = currentSectionHeaders.contains(LibrarySections.DOWNLOADED);
        }
        if (z10) {
            l(false);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        List<LibrarySections> currentSectionHeaders;
        kotlin.jvm.internal.l.g(e10, "e");
        if ((getCurrentLibraryState() != LibraryState.NORMAL || (currentSectionHeaders = getLibraryViewModel().getCurrentSectionHeaders()) == null || currentSectionHeaders.contains(LibrarySections.DOWNLOADED)) ? false : true) {
            l(false);
        }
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

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        reload();
        if (D1.v.e().a().isLoggedIn()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                onPageContentReady(this.pageUrl);
            }
        }
    }

    @Override // com.apple.android.music.library2.J
    /* JADX INFO: renamed from: p0, reason: from getter */
    public final InterfaceC1721r0 getF44146a() {
        return this.f44117g;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        if (this.l) {
            this.l = false;
            p080dc.c.d("LF_NetworkEvent", "recoverLibraryFromStateError: ", true);
            B0();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                com.airbnb.epoxy.r rVar = this.f44102H;
                if (rVar != null && !(rVar instanceof LibraryMainContentEpoxyController)) {
                    F4 f10 = this.f44121x;
                    if (f10 == null) {
                        kotlin.jvm.internal.l.m("binding");
                        throw null;
                    }
                    f10.f69914Z.z0();
                    this.f44102H = null;
                }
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
        F4 f11 = this.f44121x;
        if (f11 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        f11.f69915a0.setRefreshing(false);
        F4 f12 = this.f44121x;
        if (f12 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        f12.f69915a0.setEnabled(false);
        removeErrorPage();
        if (this.f44102H instanceof LibraryUpsellEpoxyController) {
            return;
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        LibraryUpsellEpoxyController libraryUpsellEpoxyController = new LibraryUpsellEpoxyController(contextRequireContext, (ActivityViewModel) this.f44103L.getValue(), new C3661t(0, this, LibraryRecyclerContentFragment.class, "canLoadContent", "canLoadContent()Z", 0), new C3662u(0, this, LibraryRecyclerContentFragment.class, "showNetworkErrorPage", "showNetworkErrorPage()V", 0));
        F4 f13 = this.f44121x;
        if (f13 == null) {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
        f13.f69914Z.setController(libraryUpsellEpoxyController);
        libraryUpsellEpoxyController.requestModelBuild();
        this.f44102H = libraryUpsellEpoxyController;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void reloadFromFavoriteUpdateEvent(v0 newFavoriteStateItem) {
        kotlin.jvm.internal.l.g(newFavoriteStateItem, "newFavoriteStateItem");
        A1();
        getLibraryViewModel().forceNextLibraryRecentsRequery();
        l(false);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean shouldListenToDownloadState() {
        return true;
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean z10) {
        C3241s adapter;
        if (z10) {
            com.airbnb.epoxy.r rVar = this.f44102H;
            LibraryMainContentEpoxyController libraryMainContentEpoxyController = this.f44122y;
            if (rVar == libraryMainContentEpoxyController && libraryMainContentEpoxyController != null && (adapter = libraryMainContentEpoxyController.getAdapter()) != null && adapter.l > 0) {
                return;
            }
        } else {
            J0 j10 = this.f44112Z;
            if (j10 != null) {
                j10.Q(new CancellationException("Loader is explicitly dismissed; cancel the Library page content wait task."));
            }
        }
        super.showLoader(z10);
    }

    public LibraryMainContentEpoxyController x1() {
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        return new LibraryMainContentEpoxyController(activityC2871tRequireActivity, viewLifecycleOwner, getLibraryViewModel(), y1(), this);
    }

    @Override // com.apple.android.music.library2.J
    public final InterfaceC1721r0 y() {
        return this.f44115c0;
    }

    public final ActionBannerViewModel y1() {
        return (ActionBannerViewModel) this.f44104M.getValue();
    }

    public final void z1() {
        J0 j10 = this.f44113a0;
        if (j10 != null) {
            j10.Q(new CancellationException("Refresh loading spinner is explicitly dismissed; cancel the Library page refresh wait task."));
        }
        F4 f10 = this.f44121x;
        if (f10 != null) {
            f10.f69915a0.setRefreshing(false);
        } else {
            kotlin.jvm.internal.l.m("binding");
            throw null;
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    public final void u1() {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements c0 {
        public b() {
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(C3238o result) {
            kotlin.jvm.internal.l.g(result, "result");
            LibraryRecyclerContentFragment libraryRecyclerContentFragment = LibraryRecyclerContentFragment.this;
            LibraryMainContentEpoxyController libraryMainContentEpoxyController = libraryRecyclerContentFragment.f44122y;
            if (libraryMainContentEpoxyController != null) {
                libraryMainContentEpoxyController.removeModelBuildListener(this);
            }
            result.a(new a(libraryRecyclerContentFragment));
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p073d5.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LibraryRecyclerContentFragment f44125a;

            public a(LibraryRecyclerContentFragment libraryRecyclerContentFragment) {
                this.f44125a = libraryRecyclerContentFragment;
            }

            @Override // p073d5.b
            public final void a(int i10, int i11) {
                if (i10 == 0 && i11 == 1) {
                    this.f44125a.scrollToTop();
                }
            }

            @Override // p073d5.b
            public final void b(int i10, int i11) {
            }

            @Override // p073d5.b
            public final void e(int i10, int i11) {
            }

            @Override // p073d5.b
            public final void d(int i10, int i11, Object obj) {
            }
        }
    }
}
