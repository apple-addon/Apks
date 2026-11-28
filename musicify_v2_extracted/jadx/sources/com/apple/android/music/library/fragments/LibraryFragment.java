package com.apple.android.music.library.fragments;

import C3.C0993k;
import android.content.Context;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.C3466g;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.F0;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.common.w0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentTypeAware;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.Show;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class LibraryFragment extends LibraryBaseFragment implements p077d9.h {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static ArrayList f43846m0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p077d9.d f43847T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public RecyclerView f43848U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public C3568x f43849V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public SpaceItemDecorationGridLayoutManager f43850W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public SwipeRefreshLayout f43851X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public ViewPager f43852Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public TabLayout f43853Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public p077d9.f f43854a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public androidx.recyclerview.widget.p f43855b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public h9.d f43856c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public b f43857d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Loader f43858e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f43859f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public F0 f43860g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public p119f8.e f43861h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Parcelable f43862i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public LibraryPrimaryViewModel f43863j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public a f43864k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ViewGroup f43865l0;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass2 implements androidx.lifecycle.K<Boolean> {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onChanged$0() {
            LibraryFragment.this.onPageContentReady(null);
        }

        @Override // androidx.lifecycle.K
        public void onChanged(Boolean bool) {
            p120f9.g gVar = LibraryFragment.this.f43863j0.getMainDataSourceMutableLiveData().getValue() != null ? (p120f9.g) LibraryFragment.this.f43863j0.getMainDataSourceMutableLiveData().getValue().f43736b : null;
            if (bool.booleanValue()) {
                p080dc.c.d("LF_CanViewLib", "initializePageForActiveLibrary: ", true);
                LibraryFragment.this.G1();
                if (gVar != null) {
                    LibraryFragment.B1(LibraryFragment.this, gVar, false);
                }
            } else {
                LibraryFragment.this.H1();
                if (gVar != null) {
                    LibraryFragment.C1(LibraryFragment.this, gVar);
                }
            }
            if (LibraryFragment.this.getView() != null) {
                LibraryFragment.this.getView().post(new Runnable() { // from class: com.apple.android.music.library.fragments.J
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43767a.lambda$onChanged$0();
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ReinitializeLibraryUpdateEvent {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewPager.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f43866a;

        /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0526a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f43868a;

            public RunnableC0526a(int i10) {
                this.f43868a = i10;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0032  */
            @Override // java.lang.Runnable
            public final void run() {
                CollectionItemView itemAtIndex;
                a aVar = a.this;
                LibraryFragment libraryFragment = LibraryFragment.this;
                if (libraryFragment.f43854a0 != null) {
                    libraryFragment.dismissKeyboard();
                    LibraryFragment libraryFragment2 = LibraryFragment.this;
                    p077d9.f fVar = libraryFragment2.f43854a0;
                    w0 w0Var = fVar.f56679i;
                    if (w0Var == null || w0Var.getItemCount() <= 0) {
                        itemAtIndex = null;
                    } else {
                        int itemCount = fVar.f56679i.getItemCount();
                        int i10 = this.f43868a;
                        if (itemCount < i10 || i10 >= fVar.f56679i.getItemCount()) {
                            itemAtIndex = null;
                        } else {
                            itemAtIndex = fVar.f56679i.getItemAtIndex(i10);
                        }
                    }
                    if (itemAtIndex != null) {
                        com.apple.android.music.metrics.b.C(libraryFragment2.getContext(), itemAtIndex);
                    }
                }
            }
        }

        public a(ViewGroup viewGroup) {
            this.f43866a = viewGroup;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void a(float f10, int i10, int i11) {
            ArrayList arrayList = LibraryFragment.f43846m0;
            LibraryFragment.this.I1(i10);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void b(int i10) {
            ArrayList arrayList = LibraryFragment.f43846m0;
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public final void c(int i10) {
            ArrayList arrayList = LibraryFragment.f43846m0;
            this.f43866a.post(new RunnableC0526a(i10));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends W2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f43870b;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b bVar = b.this;
                Boolean value = LibraryFragment.this.f43863j0.getIsEditButtonEnabledLiveData().getValue();
                if (value == null || !value.booleanValue()) {
                    return;
                }
                LibraryFragment.this.f43863j0.getIsEditButtonEnabledLiveData().setValue(Boolean.FALSE);
                ArrayList arrayList = LibraryFragment.f43846m0;
                Objects.toString(LibraryFragment.this.f43863j0.getCurrentLibraryState());
                if (LibraryFragment.this.f43863j0.getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    LibraryFragment.this.setIsShowLibrarySectionEditMode(true);
                } else {
                    LibraryFragment.this.f43863j0.commitChangesToLibraryHeader();
                    LibraryFragment.this.setIsShowLibrarySectionEditMode(false);
                }
            }
        }

        public b(String str) {
            this.f43870b = str;
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final int b(ContentTypeAware contentTypeAware) {
            if (contentTypeAware instanceof AlbumCollectionItem) {
                int albumMediaType = ((AlbumCollectionItem) contentTypeAware).getAlbumMediaType();
                if (albumMediaType == 1) {
                    contentTypeAware = new MusicVideo();
                } else if (albumMediaType == 5) {
                    contentTypeAware = new Show();
                } else if (albumMediaType == 4) {
                    contentTypeAware = new Movie();
                }
            }
            return super.b(contentTypeAware);
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final p199j7.a k(CollectionItemView collectionItemView) {
            if (collectionItemView instanceof AlbumCollectionItem) {
                AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
                int albumMediaType = albumCollectionItem.getAlbumMediaType();
                if (albumCollectionItem.getItemCount() == 1) {
                    return com.apple.android.music.common.G.b(W2.A(albumMediaType));
                }
            }
            return super.k(collectionItemView);
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void l(CustomTextView customTextView, CollectionItemView collectionItemView) {
            customTextView.setText(this.f43870b);
            ArrayList arrayList = LibraryFragment.f43846m0;
            LibraryFragment libraryFragment = LibraryFragment.this;
            if (libraryFragment.isAddMusicToPlaylistMode() || libraryFragment.isDownloadedMusicMode()) {
                customTextView.setVisibility(8);
            } else {
                customTextView.setOnClickListener(new a());
            }
        }

        @Override // p338q8.W2, p338q8.InterfaceC6171w0
        public final void v(CustomImageView customImageView, float f10, CollectionItemView collectionItemView) {
            if (collectionItemView instanceof AlbumCollectionItem) {
                AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
                int albumMediaType = albumCollectionItem.getAlbumMediaType();
                if (albumCollectionItem.getItemCount() == 1) {
                    if (albumMediaType == 1 || albumMediaType == 5) {
                        customImageView.setAspectRatio(1.7777778f);
                        return;
                    } else if (albumMediaType == 4) {
                        customImageView.setAspectRatio(0.6666667f);
                        return;
                    }
                }
            }
            customImageView.setAspectRatio(collectionItemView.getImageAspectRatio());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends GridLayoutManager.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p120f9.g f43873e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f43874f;

        public c(p120f9.g gVar, int i10) {
            this.f43873e = gVar;
            this.f43874f = i10;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int f(int i10) {
            if (i10 >= this.f43873e.r()) {
                return 1;
            }
            return this.f43874f;
        }
    }

    public static void B1(LibraryFragment libraryFragment, p120f9.g gVar, boolean z10) {
        SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager;
        if (libraryFragment.isTablet()) {
            p077d9.d dVar = libraryFragment.f43847T;
            if (dVar != null) {
                dVar.g();
            }
            if (libraryFragment.f43854a0 != null) {
                libraryFragment.K1();
                p077d9.f fVar = libraryFragment.f43854a0;
                if (fVar.f56683n.get(0) != null) {
                    ((LibraryRecentlyAddedFragment) fVar.f56683n.get(0)).loadData();
                    return;
                }
                return;
            }
            return;
        }
        libraryFragment.f43849V.c(gVar);
        if (gVar != null && (spaceItemDecorationGridLayoutManager = libraryFragment.f43850W) != null) {
            spaceItemDecorationGridLayoutManager.f33063n0 = new c(gVar, libraryFragment.E1());
        }
        h9.d dVar2 = libraryFragment.f43856c0;
        if (dVar2 != null) {
            dVar2.f41694a = gVar;
            dVar2.f59098U = libraryFragment.f43863j0.getCurrentLibraryState();
        }
        p080dc.c.d("LF_1", "UpdateData:" + libraryFragment.f43863j0.getCurrentLibraryState().name(), true);
        libraryFragment.f43861h0.g(gVar, z10);
    }

    public static void C1(LibraryFragment libraryFragment, C3466g c3466g) {
        libraryFragment.f43849V.c(c3466g);
        libraryFragment.f43847T.A(c3466g);
        libraryFragment.f43847T.z(new I(libraryFragment, libraryFragment.getContext(), c3466g, c3466g));
        p080dc.c.d("LF_2", "Upsell UpdateData:" + libraryFragment.f43863j0.getCurrentLibraryState().name(), true);
        libraryFragment.f43861h0.g(c3466g, false);
    }

    public final void D1() {
        this.f43863j0.initializePage();
    }

    public final int E1() {
        Context contextA;
        if (getContext() != null) {
            contextA = getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        return f1.e(contextA);
    }

    public final void F1(ViewGroup viewGroup) {
        this.f43848U = (RecyclerView) viewGroup.findViewById(R.id.library_main_recyclerview);
        if (isTablet()) {
            this.f43852Y = (ViewPager) viewGroup.findViewById(R.id.library_main_viewpager);
            this.f43853Z = (TabLayout) viewGroup.findViewById(R.id.sliding_tabs);
            return;
        }
        this.f43860g0 = new F0(getContext(), E1());
        if (this.f43848U.getItemDecorationCount() == 0) {
            this.f43848U.g(this.f43860g0);
        }
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) viewGroup.findViewById(R.id.library_refresh_layout);
        this.f43851X = swipeRefreshLayout;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(new H(this));
        }
    }

    public final void G1() {
        ViewGroup viewGroup;
        if (isTablet()) {
            this.f43863j0.getRecyclerViewVisibleLiveData().setValue(Boolean.FALSE);
            if (this.f43852Y == null && (viewGroup = this.f43865l0) != null) {
                F1(viewGroup);
            } else if (this.f43865l0 == null) {
                reload();
                return;
            }
            if (this.f43852Y == null) {
                reload();
                return;
            }
            getContext();
            p077d9.f fVar = new p077d9.f(getChildFragmentManager());
            fVar.f56683n = new SparseArray<>();
            this.f43854a0 = fVar;
            ViewPager viewPager = this.f43852Y;
            a aVar = this.f43864k0;
            ArrayList arrayList = viewPager.f33932w0;
            if (arrayList != null) {
                arrayList.remove(aVar);
            }
            this.f43852Y.b(this.f43864k0);
            this.f43854a0.l(this.f43863j0.getCurrentLibraryState());
            J9.a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                p077d9.f fVar2 = this.f43854a0;
                int playlistTrackCount = this.f43863j0.getPlaylistTrackCount();
                fVar2.l = playlistSession;
                fVar2.f56682m = playlistTrackCount;
            }
            I1(this.f43852Y.getCurrentItem());
            this.f43853Z.setupWithViewPager(this.f43852Y);
            K1();
            p491y5.a adapter = this.f43852Y.getAdapter();
            p077d9.f fVar3 = this.f43854a0;
            if (adapter != fVar3) {
                this.f43852Y.setAdapter(fVar3);
                return;
            }
            return;
        }
        this.f43863j0.getRecyclerViewVisibleLiveData().setValue(Boolean.TRUE);
        this.f43849V = new p181i9.c();
        this.f43847T = new p077d9.d(getContext(), null, this.f43849V);
        b bVar = new b(this.f43863j0.getHeaderLinkTextLiveData().getValue());
        this.f43857d0 = bVar;
        this.f43847T.l = bVar;
        Context context = getContext();
        LibraryState currentLibraryState = this.f43863j0.getCurrentLibraryState();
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
        this.f43856c0 = new h9.d(context, null, currentLibraryState, (LibraryViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK));
        if (isAddMusicToPlaylistMode()) {
            this.f43856c0.f41696c = this.f43863j0.getPlaylistTrackCount();
            h9.d dVar = this.f43856c0;
            J9.a playlistSession2 = getPlaylistSession();
            if (playlistSession2 != null) {
                dVar.f41695b = playlistSession2;
            } else {
                dVar.getClass();
            }
        }
        this.f43847T.z(this.f43856c0);
        this.f43847T.f56674t = this;
        getContext();
        SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = new SpaceItemDecorationGridLayoutManager(E1());
        this.f43850W = spaceItemDecorationGridLayoutManager;
        this.f43861h0 = new p119f8.e(this.f43847T, spaceItemDecorationGridLayoutManager, this.f43856c0);
        this.f43848U.setLayoutManager(this.f43850W);
        p077d9.d dVar2 = this.f43847T;
        dVar2.f28205f = this.f43861h0;
        this.f43848U.setAdapter(dVar2);
        if (this.f43862i0 != null) {
            this.f43848U.getLayoutManager().v0(this.f43862i0);
        } else {
            this.f43848U.q0(this.f43859f0);
        }
    }

    public final void H1() {
        this.f43863j0.getRecyclerViewVisibleLiveData().setValue(Boolean.TRUE);
        p181i9.c cVar = new p181i9.c();
        Q7.h hVar = new Q7.h();
        hVar.f15710c = cVar;
        this.f43849V = hVar;
        this.f43847T = new p077d9.d(getContext(), null, this.f43849V);
        p120f9.g gVar = this.f43863j0.getMainDataSourceMutableLiveData().getValue() != null ? (p120f9.g) this.f43863j0.getMainDataSourceMutableLiveData().getValue().f43736b : null;
        if (gVar == null || gVar.f58052f.isEnabled()) {
            RecyclerView recyclerView = this.f43848U;
            getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
        } else {
            getContext();
            SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = new SpaceItemDecorationGridLayoutManager(E1());
            this.f43850W = spaceItemDecorationGridLayoutManager;
            spaceItemDecorationGridLayoutManager.f33063n0 = new c(gVar, E1());
            this.f43848U.setLayoutManager(this.f43850W);
        }
        this.f43848U.setAdapter(this.f43847T);
        this.f43861h0 = new p119f8.e(this.f43847T, this.f43850W, null);
    }

    public final void I1(int i10) {
        int i11 = 0;
        while (i11 < this.f43854a0.c()) {
            ComponentCallbacksC2867o componentCallbacksC2867o = this.f43854a0.f56683n.get(i11);
            if (componentCallbacksC2867o != null) {
                componentCallbacksC2867o.setHasOptionsMenu(i11 == i10);
            }
            i11++;
        }
    }

    public final void J1() {
        RecyclerView.n layoutManager;
        RecyclerView recyclerView = this.f43848U;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || !(layoutManager instanceof GridLayoutManager)) {
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        View viewH1 = gridLayoutManager.h1(0, gridLayoutManager.J(), true, false);
        this.f43859f0 = viewH1 == null ? -1 : RecyclerView.n.V(viewH1);
    }

    public final void K1() {
        if (this.f43854a0 == null || this.f43863j0.getHeaderSourceMutableLiveData().getValue() == null) {
            return;
        }
        this.f43854a0.f56679i = this.f43863j0.getHeaderSourceMutableLiveData().getValue().f43736b;
        p077d9.f fVar = this.f43854a0;
        synchronized (fVar) {
            try {
                DataSetObserver dataSetObserver = fVar.f84875b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        fVar.f84874a.notifyChanged();
    }

    @Override // p077d9.h
    public final void L0(RecyclerView.D d10) {
        if (this.f43863j0.getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            this.f43855b0.t(d10);
        }
    }

    public final void L1() {
        this.f43848U.y0();
        p080dc.c.d("LF_EditMode", "Editmode:" + this.f43863j0.getCurrentLibraryState(), true);
        h9.d dVar = this.f43856c0;
        if (dVar != null) {
            dVar.f59098U = this.f43863j0.getCurrentLibraryState();
        }
        p077d9.d dVar2 = this.f43847T;
        if (dVar2 != null) {
            dVar2.B(this.f43863j0.getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
        }
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        if (isTablet()) {
            return null;
        }
        return this;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final LibraryState getCurrentLibraryState() {
        return this.f43863j0.getCurrentLibraryState();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final int getEditPlaylistSessionTrackCount() {
        return this.f43863j0.getPlaylistTrackCount();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        Event.PageType pageType = Event.PageType.Library;
        if (pageType.name() == null && Event.PageContext.LibraryMenuSelection.name() == null) {
            return null;
        }
        return pageType.name() + "_" + Event.PageContext.LibraryMenuSelection.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return Event.PageContext.Library.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        boolean zJ;
        if (((getActivity() == null || getActivity().isFinishing()) ? null : getActivity()) != null) {
            Qb.a.f15781a.getClass();
            zJ = Qb.a.j();
        } else {
            zJ = false;
        }
        if (zJ) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", Event.PageDetails.upsell.name());
        return map;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        return Event.PageContext.LibraryMenuSelection.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return Event.PageType.Library.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        return this.f43848U;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return f43846m0;
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void initUI() {
        this.f43863j0.initUI();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null) {
            this.f43862i0 = bundle.getParcelable("recycler_state");
        } else {
            this.f43848U.q0(this.f43859f0);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        this.f43863j0.refreshRecentlyAddedOnly();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (f43846m0 == null) {
            ArrayList arrayList = new ArrayList();
            f43846m0 = arrayList;
            arrayList.add(new p160h8.a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
        }
        androidx.lifecycle.f0 store = getViewModelStore();
        androidx.lifecycle.e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK = p287ni.a.k(LibraryPrimaryViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        LibraryPrimaryViewModel libraryPrimaryViewModel = (LibraryPrimaryViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f43863j0 = libraryPrimaryViewModel;
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(com.apple.android.music.library.model.LibraryViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        libraryPrimaryViewModel.setLibraryViewModel((com.apple.android.music.library.model.LibraryViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2));
        ActivityC2871t owner2 = getActivity();
        kotlin.jvm.internal.l.g(owner2, "owner");
        androidx.lifecycle.f0 viewModelStore2 = owner2.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
        p413u3.d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
        p445vi.d dVarK3 = p287ni.a.k(ActivityViewModel.class);
        String strH3 = dVarK3.h();
        if (strH3 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45372a = (ActivityViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH3), dVarK3);
        this.f43863j0.parseArguments(getArguments());
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f43865l0 = (ViewGroup) viewOnCreateView;
        if (isDownloadedMusicMode()) {
            pushPlayActivityFeatureName("downloaded_music");
        } else {
            setPlayActivityFeatureName("library");
        }
        F1(this.f43865l0);
        Loader loader = (Loader) viewOnCreateView.findViewById(R.id.library_loader);
        this.f43858e0 = loader;
        loader.setPrimaryColor(getResources().getColor(R.color.background_color));
        this.f43864k0 = new a((ViewGroup) viewOnCreateView);
        this.f43863j0.getCanViewLibraryLiveData().observe(getViewLifecycleOwner(), new AnonymousClass2());
        this.f43863j0.getMainDataSourceMutableLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<LibraryPrimaryViewModel.f<p120f9.g>>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.3
            @Override // androidx.lifecycle.K
            public void onChanged(LibraryPrimaryViewModel.f<p120f9.g> fVar) {
                p120f9.g gVar = (p120f9.g) fVar.f43736b;
                boolean zBooleanValue = LibraryFragment.this.f43863j0.getCanViewLibraryLiveData().getValue().booleanValue();
                if (gVar != null) {
                    if (!zBooleanValue) {
                        LibraryFragment.C1(LibraryFragment.this, gVar);
                        return;
                    }
                    LibraryFragment libraryFragment = LibraryFragment.this;
                    if (libraryFragment.f43849V == null || libraryFragment.f43847T == null) {
                        libraryFragment.f43863j0.updateViewLibraryStatus();
                        if (libraryFragment.f43863j0.getCanViewLibraryLiveData().getValue().booleanValue()) {
                            libraryFragment.G1();
                        } else {
                            libraryFragment.H1();
                        }
                    }
                    LibraryFragment.B1(LibraryFragment.this, gVar, fVar.f43735a);
                }
            }
        });
        this.f43863j0.getShouldFinishAppLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.4
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    LibraryFragment.this.finish();
                }
            }
        });
        this.f43863j0.getHeaderSourceMutableLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<LibraryPrimaryViewModel.f<p120f9.a>>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.5
            @Override // androidx.lifecycle.K
            public void onChanged(LibraryPrimaryViewModel.f<p120f9.a> fVar) {
                p077d9.f fVar2;
                p120f9.a aVar = (p120f9.a) fVar.f43736b;
                LibraryFragment libraryFragment = LibraryFragment.this;
                ArrayList arrayList = LibraryFragment.f43846m0;
                if (!libraryFragment.isTablet() || (fVar2 = LibraryFragment.this.f43854a0) == null) {
                    return;
                }
                fVar2.f56679i = aVar;
                synchronized (fVar2) {
                    try {
                        DataSetObserver dataSetObserver = fVar2.f84875b;
                        if (dataSetObserver != null) {
                            dataSetObserver.onChanged();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                fVar2.f84874a.notifyChanged();
            }
        });
        this.f43863j0.getRefreshLayoutEnabledLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.6
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                SwipeRefreshLayout swipeRefreshLayout = LibraryFragment.this.f43851X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setEnabled(bool.booleanValue());
                }
            }
        });
        this.f43863j0.getViewPagerTabsColorLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.7
            @Override // androidx.lifecycle.K
            public void onChanged(Integer num) {
                LibraryFragment libraryFragment = LibraryFragment.this;
                TabLayout tabLayout = libraryFragment.f43853Z;
                if (tabLayout != null) {
                    tabLayout.setBackgroundColor(libraryFragment.getResources().getColor(num.intValue()));
                }
            }
        });
        this.f43863j0.getIndexForLeftRightSpacingLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.8
            @Override // androidx.lifecycle.K
            public void onChanged(Integer num) {
                F0 f10 = LibraryFragment.this.f43860g0;
                if (f10 != null) {
                    f10.f40447f = num.intValue();
                }
            }
        });
        this.f43863j0.getRefreshLayoutIsRefreshingMutableLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.9
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                SwipeRefreshLayout swipeRefreshLayout = LibraryFragment.this.f43851X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(bool.booleanValue());
                }
            }
        });
        this.f43863j0.getProgressLoaderLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.10
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryFragment.this.f43858e0.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f43863j0.getRecyclerViewVisibleLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.11
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryFragment.this.f43848U.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f43863j0.getRefreshLayoutEnabledLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.12
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                SwipeRefreshLayout swipeRefreshLayout = LibraryFragment.this.f43851X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setEnabled(bool.booleanValue());
                }
            }
        });
        this.f43863j0.getHeaderLinkTextLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.13
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                LibraryFragment libraryFragment = LibraryFragment.this;
                b bVar = libraryFragment.f43857d0;
                if (bVar != null) {
                    bVar.f43870b = str;
                    libraryFragment.f43847T.h(0);
                }
            }
        });
        this.f43863j0.getOfflineBannerVisible().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.14
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryFragment libraryFragment = LibraryFragment.this;
                bool.getClass();
                libraryFragment.setAndNotifyActivityAttributeChange(47, bool);
                BaseActivityFragmentViewModel baseActivityFragmentViewModel = libraryFragment.f45375d;
                if (baseActivityFragmentViewModel != null) {
                    baseActivityFragmentViewModel.setAttributeValue(47, bool);
                }
            }
        });
        this.observeChangesFromActivity.observeEvent(60, new BasePropertiesChangeViewModelObserver<UpdateLibraryEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryFragment.15
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(UpdateLibraryEvent updateLibraryEvent) {
                LibraryFragment.this.f43863j0.onUpdateLibraryEvent(updateLibraryEvent);
            }
        });
        setRetainInstance(false);
        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<LibraryState>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.16
            @Override // androidx.lifecycle.K
            public void onChanged(LibraryState libraryState) {
                LibraryFragment libraryFragment = LibraryFragment.this;
                ArrayList arrayList = LibraryFragment.f43846m0;
                if (libraryFragment.isTablet()) {
                    LibraryState previousLibraryStateObserved = LibraryFragment.this.f43863j0.getPreviousLibraryStateObserved();
                    LibraryState libraryState2 = LibraryState.LIBRARY_EDIT_CATEGORIES;
                    if (previousLibraryStateObserved != libraryState2 || libraryState2 == libraryState) {
                        return;
                    }
                    LibraryFragment.this.f43863j0.refreshHeaders();
                    return;
                }
                if (LibraryState.LIBRARY_EDIT_CATEGORIES != libraryState) {
                    LibraryFragment libraryFragment2 = LibraryFragment.this;
                    androidx.recyclerview.widget.p pVar = libraryFragment2.f43855b0;
                    if (pVar != null) {
                        pVar.i(null);
                    }
                    libraryFragment2.L1();
                    libraryFragment2.f43863j0.hideEditModeState();
                    return;
                }
                LibraryFragment libraryFragment3 = LibraryFragment.this;
                p077d9.e eVar = new p077d9.e(libraryFragment3.f43847T);
                androidx.recyclerview.widget.p pVar2 = libraryFragment3.f43855b0;
                if (pVar2 != null) {
                    pVar2.i(null);
                }
                androidx.recyclerview.widget.p pVar3 = new androidx.recyclerview.widget.p(eVar);
                libraryFragment3.f43855b0 = pVar3;
                pVar3.i(libraryFragment3.f43848U);
                libraryFragment3.L1();
                libraryFragment3.f43863j0.showLibraryEdit();
            }
        });
        androidx.recyclerview.widget.p pVar = this.f43855b0;
        if (pVar != null) {
            pVar.i(null);
        }
        L1();
        this.f43863j0.hideEditModeState();
        return viewOnCreateView;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        J1();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        int i10 = removeFromLibrarySuccessMLEvent.f3289c;
        if (i10 == 3 || i10 == 4 || i10 == 30 || i10 == 5) {
            J1();
            this.f43863j0.onRemoveFromLibrarySuccessMLEvent(removeFromLibrarySuccessMLEvent);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        J1();
        p080dc.c.d("LF_RemoveOffline", "RemoveOfflineAvailableSuccessMLEvent:", false);
        if (getView() != null) {
            this.f43863j0.setForceRequeryRecentlyDownloads(true);
            getView().post(new F6.f(this, 2));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() != this.areMusicVideosAllowed) {
            this.areMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
            this.f43863j0.refresh();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        RecyclerView recyclerView;
        super.onSaveInstanceState(bundle);
        if (isTablet() || (recyclerView = this.f43848U) == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        bundle.putParcelable("recycler_state", this.f43848U.getLayoutManager().w0());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        J1();
        p080dc.c.d("LF_AddOffline", "SetOfflineAvailableSuccessMLEvent:", false);
        this.f43863j0.onSetOfflineAvailableSuccessMLEvent(setOfflineAvailableSuccessMLEvent);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSignInSuccessful() {
        super.onSignInSuccessful();
        initUI();
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        ViewGroup viewGroup = this.f43865l0;
        if (viewGroup != null) {
            F1(viewGroup);
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        J1();
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        super.reload();
        this.rootView.removeAllViews();
        LayoutInflater.from(getContext()).inflate(R.layout.library_main, this.rootView, false);
        D1();
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
        p077d9.f fVar = this.f43854a0;
        if (fVar != null) {
            C3464a c3464a = fVar.f56680j;
            if (c3464a != null) {
                c3464a.scrollToTop();
                return;
            }
            return;
        }
        RecyclerView recyclerView = this.f43848U;
        if (recyclerView != null) {
            recyclerView.u0(0);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final boolean shouldListenToDownloadState() {
        return true;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
        p077d9.f fVar = this.f43854a0;
        if (fVar != null) {
            fVar.l(this.f43863j0.getCurrentLibraryState());
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final Class<LibraryPrimaryViewModel> w1() {
        return LibraryPrimaryViewModel.class;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    public final void y1() {
        super.y1();
        SwipeRefreshLayout swipeRefreshLayout = this.f43851X;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }
}
