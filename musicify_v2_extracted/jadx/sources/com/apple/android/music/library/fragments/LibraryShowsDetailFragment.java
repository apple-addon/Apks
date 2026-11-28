package com.apple.android.music.library.fragments;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.F0;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.library.LibraryShowsDetailViewModel;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.f1;
import java.util.ArrayList;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailFragment extends g0<LibraryShowsDetailViewModel> {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ int f43937Z = 0;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public RecyclerView f43938L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f43939M = -1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public SwipeRefreshLayout f43940Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public ProgressBar f43941T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public FastScroller f43942U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Z6.d f43943V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public h9.c f43944W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public e0 f43945X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public LibraryShowsDetailViewModel f43946Y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements SwipeRefreshLayout.f {
        public a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
        public final void a() {
            LibraryShowsDetailFragment libraryShowsDetailFragment = LibraryShowsDetailFragment.this;
            if (!libraryShowsDetailFragment.canLoadContent()) {
                libraryShowsDetailFragment.f43940Q.setRefreshing(false);
                return;
            }
            libraryShowsDetailFragment.f43946Y.updateRefreshLoader(0);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.c().l(MediaLibrary.g.UserInitiatedPoll, new G4.E(this, 5), new I3.J(this, 3));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends W2 {
        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void a(int i10, View view, CollectionItemView collectionItemView) {
            if (i10 == 0) {
                view.setVisibility(8);
            }
            super.a(i10, view, collectionItemView);
        }
    }

    public final Z6.d B1(int i10, C3568x c3568x, b bVar) {
        this.f43943V = null;
        if (getActivity() != null) {
            Z6.d dVar = new Z6.d(getContext(), null, c3568x, null);
            this.f43943V = dVar;
            if (bVar != null) {
                dVar.l = bVar;
            }
            this.f43944W = new h9.c(getContext(), null, null, null);
            Bundle arguments = getArguments();
            if (arguments != null && arguments.containsKey("intent_key_add_item_to_playlist")) {
                this.f43944W.f41697d = (CollectionItemView) getArguments().getSerializable("intent_key_add_item_to_playlist");
            }
            h9.c cVar = this.f43944W;
            cVar.f59089V = i10;
            cVar.f59093Z = isDownloadedMusicMode();
            this.f43943V.z(this.f43944W);
            this.f43943V.f28211m = this.impressionLogger;
            int i11 = this.f43939M;
            if (i11 > 0) {
                this.f43938L.q0(i11);
            }
        }
        return this.f43943V;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
        this.f43946Y.loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        if (addToLibrarySuccessMLEvent.f3289c == this.f43946Y.getContentType()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.library.fragments.g0, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.lifecycle.f0 store = getViewModelStore();
        androidx.lifecycle.e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(LibraryShowsDetailViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f43946Y = (LibraryShowsDetailViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f43946Y.setContentType(getArguments().getInt("content_type", 0));
        int contentType = this.f43946Y.getContentType();
        if (contentType == 30) {
            LibrarySections librarySections = LibrarySections.SHOWS;
            this.f44009y.setDetailTypeSection(librarySections);
            this.f43946Y.setDetailTypeSection(librarySections);
        } else {
            if (contentType != 33) {
                return;
            }
            LibrarySections librarySections2 = LibrarySections.SHOWS;
            this.f44009y.setDetailTypeSection(librarySections2);
            this.f43946Y.setDetailTypeSection(librarySections2);
        }
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        setRetainInstance(true);
        return layoutInflater.inflate(R.layout.show_library_detail_page, viewGroup, false);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        if (removeFromLibrarySuccessMLEvent.f3289c == this.f43946Y.getContentType()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        if (isDownloadedMusicMode() && removeOfflineAvailableSuccessMLEvent.f3289c == this.f43946Y.getContentType()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        this.f43946Y.onStart();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        RecyclerView recyclerView = this.f43938L;
        if (recyclerView != null) {
            RecyclerView.n layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                View viewH1 = linearLayoutManager.h1(0, linearLayoutManager.J(), true, false);
                this.f43939M = viewH1 == null ? -1 : RecyclerView.n.V(viewH1);
            }
        }
        super.onStop();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        Context contextA;
        this.f43938L = (RecyclerView) view.findViewById(R.id.library_details_list);
        this.f43940Q = (SwipeRefreshLayout) view.findViewById(R.id.library_refresh_layout);
        if (isDownloadedMusicMode()) {
            this.f43940Q.setEnabled(false);
        } else {
            this.f43940Q.setOnRefreshListener(new a());
        }
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.library_progress_bar);
        this.f43941T = progressBar;
        progressBar.getProgressDrawable().setColorFilter(getResources().getColor(R.color.color_primary_pressed), PorterDuff.Mode.SRC_IN);
        this.f43942U = (FastScroller) view.findViewById(R.id.fastscroller);
        this.f45379h = (LinearLayout) view.findViewById(R.id.error_layout);
        this.f43942U.setRecyclerView(this.f43938L);
        FastScroller fastScroller = this.f43942U;
        FastScroller.d dVar = new FastScroller.d(this.f43938L, fastScroller);
        if (fastScroller.getHeight() != 0) {
            dVar.f43658c = fastScroller.getHeight();
        }
        fastScroller.setScrollListener(dVar);
        int contentType = this.f43946Y.getContentType();
        if (contentType == 30) {
            int contentType2 = this.f43946Y.getContentType();
            if (this.f43938L.getLayoutManager() == null) {
                RecyclerView recyclerView = this.f43938L;
                getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(1));
            }
            p181i9.b bVar = new p181i9.b();
            b bVar2 = new b();
            while (this.f43938L.getItemDecorationCount() != 0) {
                this.f43938L.j0();
            }
            if (contentType2 == 30) {
                RecyclerView recyclerView2 = this.f43938L;
                float dimension = getResources().getDimension(R.dimen.default_padding);
                Context context = getContext();
                V7.b bVar3 = new V7.b(dimension, context);
                bVar3.f23515a.setColor(context.getColor(R.color.translucent_separator_color));
                recyclerView2.g(bVar3);
            }
            B1(contentType2, bVar, bVar2);
        } else if (contentType == 33) {
            int contentType3 = this.f43946Y.getContentType();
            getContext();
            GridLayoutManager gridLayoutManager = new GridLayoutManager((contentType3 == 33 && f1.j(getContext())) ? f1.e(getContext()) : 2);
            Z6.d dVarB1 = B1(contentType3, new p181i9.a(), null);
            this.f43938L.setLayoutManager(gridLayoutManager);
            while (this.f43938L.getItemDecorationCount() != 0) {
                this.f43938L.j0();
            }
            RecyclerView recyclerView3 = this.f43938L;
            if (getContext() != null) {
                contextA = getContext();
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                contextA = AppleMusicApplication.a.a();
            }
            recyclerView3.g(new F0(getContext(), f1.e(contextA)));
            if (dVarB1 != null) {
                int contentType4 = this.f43946Y.getContentType();
                e0 e0Var = new e0(this, getContext(), getString(R.string.seasons), contentType4);
                this.f43945X = e0Var;
                e0Var.f59089V = contentType4;
                dVarB1.z(e0Var);
            }
        }
        this.f43938L.setAdapter(this.f43943V);
        this.f43946Y.setDownloadedMusicMode(isDownloadedMusicMode());
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.a(this.f43938L, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor());
        this.f43946Y.getIsErrorLayoutVisibleLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.2
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryShowsDetailFragment libraryShowsDetailFragment = LibraryShowsDetailFragment.this;
                int i10 = LibraryShowsDetailFragment.f43937Z;
                libraryShowsDetailFragment.f45379h.setVisibility(bool.booleanValue() ? 0 : 8);
                if (bool.booleanValue()) {
                    LibraryShowsDetailFragment.this.v1();
                }
            }
        });
        this.f43946Y.getIsFastScrollerEnabled().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.3
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue() && LibraryShowsDetailFragment.this.f43942U.getScrollListener() != null) {
                    LibraryShowsDetailFragment libraryShowsDetailFragment = LibraryShowsDetailFragment.this;
                    FastScroller fastScroller2 = libraryShowsDetailFragment.f43942U;
                    fastScroller2.f43651x = false;
                    libraryShowsDetailFragment.f43938L.j(fastScroller2.getScrollListener());
                    return;
                }
                LibraryShowsDetailFragment libraryShowsDetailFragment2 = LibraryShowsDetailFragment.this;
                libraryShowsDetailFragment2.f43942U.f43651x = true;
                ArrayList arrayList = libraryShowsDetailFragment2.f43938L.f33147M0;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
        });
        this.f43946Y.getIsRefreshLibraryProgressBarVisible().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.4
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryShowsDetailFragment.this.f43941T.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f43946Y.getRefreshLayoutRefreshing().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.5
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryShowsDetailFragment.this.f43940Q.setRefreshing(bool.booleanValue());
            }
        });
        this.f43946Y.getLibraryProgressBarProgress().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.6
            @Override // androidx.lifecycle.K
            public void onChanged(Integer num) {
                LibraryShowsDetailFragment.this.f43941T.setProgress(num.intValue());
            }
        });
        this.f43946Y.getDataSourceMutableLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<p120f9.b>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.7
            @Override // androidx.lifecycle.K
            public void onChanged(p120f9.b bVar4) {
                LibraryShowsDetailFragment.this.f43944W.A0(bVar4);
                LibraryShowsDetailFragment.this.f43943V.A(bVar4);
                e0 e0Var2 = LibraryShowsDetailFragment.this.f43945X;
                if (e0Var2 != null) {
                    e0Var2.A0(bVar4);
                }
                LibraryShowsDetailFragment.this.f43943V.g();
            }
        });
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final Class<LibraryShowsDetailViewModel> w1() {
        return LibraryShowsDetailViewModel.class;
    }

    @Override // com.apple.android.music.library.fragments.g0
    public final void x1() {
        loadData();
    }
}
