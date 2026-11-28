package com.apple.android.music.library.fragments;

import G4.C1138f;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.F0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.medialibrary.BaseLibraryChildrenFragment;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.f1;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Y extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ int f43965Z = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public RecyclerView f43966H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public SwipeRefreshLayout f43967L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public LibraryQueryHelper f43968M;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p120f9.c f43970T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public b0 f43971U;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Hh.f f43973W;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f43976x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f43977y;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f43969Q = false;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f43972V = -1;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Ah.a f43974X = new Ah.a();

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Z f43975Y = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.c<com.apple.android.medialibrary.results.l, com.apple.android.medialibrary.results.l, Boolean> {
        public a() {
        }

        @Override // Dh.c
        public final Boolean apply(com.apple.android.medialibrary.results.l lVar, com.apple.android.medialibrary.results.l lVar2) throws Throwable {
            com.apple.android.medialibrary.results.l lVar3 = lVar;
            com.apple.android.medialibrary.results.l lVar4 = lVar2;
            Y y10 = Y.this;
            y10.f43969Q = false;
            com.apple.android.medialibrary.results.l[] lVarArr = {lVar3, lVar4};
            if (y10.isAdded()) {
                y10.getContext();
                y10.f43975Y = new Z(y10.w1());
                p181i9.a aVar = new p181i9.a();
                aVar.f59733c = R.layout.header_section_a_library;
                Z6.d dVar = (Z6.d) y10.f43966H.getAdapter();
                if (dVar == null) {
                    y10.f43970T = new p120f9.c(y10.getContext(), false, (String) null, 33, lVarArr);
                    if (y10.getActivity() != null) {
                        Z6.d dVar2 = new Z6.d(y10.getContext(), y10.f43970T, aVar, null);
                        for (int i10 = 0; i10 < 2; i10++) {
                            lVarArr[i10].addObserver(new com.apple.android.music.medialibrary.a());
                        }
                        y10.f43966H.setAdapter(dVar2);
                        int i11 = y10.f43972V;
                        if (i11 > 0) {
                            y10.f43966H.q0(i11);
                        }
                        dVar = dVar2;
                    } else {
                        dVar = null;
                    }
                    y10.f43975Y.f33063n0 = new a0(y10);
                    y10.f43966H.setLayoutManager(y10.f43975Y);
                    while (y10.f43966H.getItemDecorationCount() != 0) {
                        y10.f43966H.j0();
                    }
                    y10.f43966H.g(new F0(y10.getContext(), f1.e(y10.getContext())));
                    y10.f43971U = new b0(y10, y10.getContext(), y10.f43970T, y10.getString(R.string.seasons));
                    if (y10.getArguments().containsKey("intent_key_add_item_to_playlist")) {
                        y10.f43971U.f41697d = (CollectionItemView) y10.getActivity().getIntent().getSerializableExtra("intent_key_add_item_to_playlist");
                    }
                    dVar.z(y10.f43971U);
                    y10.f43966H.setAdapter(dVar);
                } else {
                    p120f9.c cVar = new p120f9.c(y10.getContext(), false, (String) null, 33, lVarArr);
                    y10.f43970T = cVar;
                    y10.f43971U.A0(cVar);
                    dVar.A(y10.f43970T);
                    dVar.g();
                }
                dVar.f28211m = y10.impressionLogger;
                y10.f43971U.f59093Z = y10.isDownloadedMusicMode();
                dVar.z(new b0(y10, y10.getContext(), y10.f43970T, y10.getString(R.string.seasons)));
            }
            if (lVar3.getItemCount() == 0 && lVar4.getItemCount() == 0) {
                y10.f45379h.setVisibility(0);
                if (y10.isDownloadedMusicMode()) {
                    ((CustomTextView) y10.rootView.findViewById(R.id.error_page_title)).setText(y10.getString(R.string.empty_downloads_error_title));
                    ((CustomTextView) y10.rootView.findViewById(R.id.error_page_description)).setText(y10.getString(R.string.empty_downloads_error_desc));
                } else {
                    ((CustomTextView) y10.rootView.findViewById(R.id.error_page_title)).setText(y10.getString(R.string.empty_library_empty_title));
                    ((CustomTextView) y10.rootView.findViewById(R.id.error_page_description)).setText(y10.getString(R.string.empty_library_empty_desc));
                }
                lVar3.release();
                lVar4.release();
                y10.v1();
            } else {
                if (y10.f45379h.getVisibility() != 8) {
                    y10.f45379h.setVisibility(8);
                }
                if (y10.f43966H.getVisibility() != 0) {
                    y10.f43966H.setVisibility(0);
                }
            }
            return Boolean.TRUE;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).r()) {
            showResponseErrorPage();
        } else {
            if (this.f43969Q) {
                return;
            }
            this.f43969Q = true;
            this.f43973W = p522zh.m.m(this.f43968M.getLibraryShows().i(p502yh.a.a()), this.f43968M.getLibraryMovies().i(p502yh.a.a()), new a()).j(new C1138f(5), new D0().a());
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        loadData();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f1.l(getContext(), this.f43966H, w1());
        if (this.f43966H.getLayoutManager() instanceof GridLayoutManager) {
            ((GridLayoutManager) this.f43966H.getLayoutManager()).f33063n0 = new a0(this);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f43976x = arguments.getString("intent_key_library_detail_title");
            this.f43977y = arguments.getInt("num");
        }
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.library_details_page_fragment, viewGroup, false);
        this.rootView = viewGroup2;
        this.f43966H = (RecyclerView) viewGroup2.findViewById(R.id.library_details_list);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) this.rootView.findViewById(R.id.library_refresh_layout);
        this.f43967L = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(new X(this));
        this.f45379h = this.rootView.findViewById(R.id.error_layout);
        this.f43968M = new LibraryQueryHelper(isDownloadedMusicMode());
        if (f1.j(getContext())) {
            ((AppBarLayout) this.rootView.findViewById(R.id.app_bar)).setVisibility(8);
        }
        if (getArguments().getBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode()) != isDownloadedMusicMode()) {
            this.f43968M = new LibraryQueryHelper(isDownloadedMusicMode());
        }
        loadData();
        return this.rootView;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        this.f43968M = null;
        Hh.f fVar = this.f43973W;
        if (fVar != null) {
            Eh.b.a(fVar);
        }
        Ah.a aVar = this.f43974X;
        if (aVar != null) {
            aVar.d();
            this.f43974X = null;
        }
        super.onDestroy();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        p120f9.c cVar = this.f43970T;
        if (cVar != null) {
            cVar.release();
            this.f43970T = null;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f43967L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(null);
        }
        this.f43966H = null;
        this.f43967L = null;
        this.f43971U = null;
        this.f43975Y = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.library_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        setIsShowLibrarySectionEditMode(true);
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        if (isTablet()) {
            setHasOptionsMenu(false);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem = menu.findItem(R.id.library_edit);
        if (A.b.g() && !isDownloadedMusicMode() && f1.j(getActivity())) {
            if (menuItemFindItem != null) {
                menuItemFindItem.setVisible(true);
            }
        } else if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
        MenuItem menuItemFindItem2 = menu.findItem(R.id.new_playlist);
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setVisible(false);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        loadData();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (getArguments() != null && getArguments().getBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode()) != isDownloadedMusicMode()) {
            this.f43968M = new LibraryQueryHelper(isDownloadedMusicMode());
            SwipeRefreshLayout swipeRefreshLayout = this.f43967L;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setEnabled(!isDownloadedMusicMode());
            }
            loadData();
        }
        if (isTablet()) {
            setHasOptionsMenu(true);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        loadData();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        this.f43974X.c(F9.o.l(new c0(this), null).j(new C1138f(5), new D0().a()));
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        Ah.a aVar = this.f43974X;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        SwipeRefreshLayout swipeRefreshLayout = this.f43967L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(!isDownloadedMusicMode());
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
        this.f43968M = new LibraryQueryHelper(isDownloadedMusicMode());
        SwipeRefreshLayout swipeRefreshLayout = this.f43967L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(!isDownloadedMusicMode());
        }
        loadData();
    }

    public final int w1() {
        Context contextA;
        if (!f1.j(getContext())) {
            return 2;
        }
        if (getContext() != null) {
            contextA = getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        return f1.e(contextA);
    }
}
