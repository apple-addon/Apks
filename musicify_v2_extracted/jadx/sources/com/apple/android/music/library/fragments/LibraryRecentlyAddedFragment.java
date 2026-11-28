package com.apple.android.music.library.fragments;

import C3.C0993k;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.F0;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;
import com.apple.android.music.common.recyclerview.SafeRecyclerView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.LibraryRecentlyAddedViewModel;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.medialibrary.BaseLibraryChildrenFragment;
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
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import p338q8.A2;
import p338q8.AbstractC6111s8;
import p338q8.W2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryRecentlyAddedFragment extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f43917b0 = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public p181i9.c f43918H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Z6.d f43919L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public LibraryRecentlyAddedViewModel f43920M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public SwipeRefreshLayout f43921Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CustomTextView f43922T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public CustomTextView f43923U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p119f8.a f43924V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public h9.d f43925W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public Parcelable f43926X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public Parcelable f43927Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public W f43928Z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public SafeRecyclerView f43930x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f43931y = false;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public a f43929a0 = new a();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements SwipeRefreshLayout.f {
        public a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.f
        public final void a() {
            LibraryRecentlyAddedFragment.this.f43920M.onRefresh();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends W2 {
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

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        if (getArguments() == null || !DialogHostFragmentKt.c(getArguments())) {
            return R.menu.app_bar_main;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments = getArguments();
        return super.isAddMusicMode() && (arguments != null && DialogHostFragmentKt.c(arguments));
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void loadData() {
        this.f43920M.loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar == null) {
            return;
        }
        dVar.observeEvent(60, new BasePropertiesChangeViewModelObserver<UpdateLibraryEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.8
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(UpdateLibraryEvent updateLibraryEvent) {
                LibraryRecentlyAddedFragment libraryRecentlyAddedFragment = LibraryRecentlyAddedFragment.this;
                SwipeRefreshLayout swipeRefreshLayout = libraryRecentlyAddedFragment.f43921Q;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                int i10 = updateLibraryEvent.f37761a;
                if (i10 != 30) {
                    if (i10 == 50 || i10 == 51) {
                        libraryRecentlyAddedFragment.f45379h.setVisibility(0);
                        return;
                    } else if (i10 != 60 && i10 != 61) {
                        return;
                    }
                }
                libraryRecentlyAddedFragment.loadData();
            }
        });
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        loadData();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f1.l(getContext(), this.f43930x, w1());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(ActivityViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ActivityViewModel activityViewModel = (ActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        ActivityC2871t owner2 = getActivity();
        kotlin.jvm.internal.l.g(owner2, "owner");
        androidx.lifecycle.f0 viewModelStore2 = owner2.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
        p413u3.d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(LibraryViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        LibraryViewModel libraryViewModel = (LibraryViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        androidx.lifecycle.f0 store = getViewModelStore();
        androidx.lifecycle.e0.c factory = getDefaultViewModelProviderFactory();
        p374s3.a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(factory, "factory");
        p413u3.d dVarB = B3.b.b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        p445vi.d dVarK3 = p287ni.a.k(LibraryRecentlyAddedViewModel.class);
        String strH3 = dVarK3.h();
        if (strH3 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        LibraryRecentlyAddedViewModel libraryRecentlyAddedViewModel = (LibraryRecentlyAddedViewModel) dVarB.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH3), dVarK3);
        this.f43920M = libraryRecentlyAddedViewModel;
        libraryRecentlyAddedViewModel.init(activityViewModel, libraryViewModel);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f43920M.parseArguments(arguments);
        }
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (bundle != null) {
            this.f43926X = bundle.getParcelable("recycler_state");
        }
        AbstractC6111s8 abstractC6111s8 = (AbstractC6111s8) androidx.databinding.g.d(layoutInflater, R.layout.library_details_page_fragment, viewGroup, false, androidx.databinding.g.f30585b);
        this.rootView = (ViewGroup) abstractC6111s8.f30564d;
        A2 a10 = abstractC6111s8.f73443d0;
        this.f43930x = a10.f69532b0;
        SwipeRefreshLayout swipeRefreshLayout = a10.f69533c0;
        this.f43921Q = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(this.f43929a0);
        View viewFindViewById = this.rootView.findViewById(R.id.error_layout);
        this.f45379h = viewFindViewById;
        this.f43922T = (CustomTextView) viewFindViewById.findViewById(R.id.error_page_title);
        this.f43923U = (CustomTextView) this.f45379h.findViewById(R.id.error_page_description);
        abstractC6111s8.f73437X.setVisibility(8);
        this.f43918H = new p181i9.c();
        this.f43919L = new Z6.d(getContext(), null, this.f43918H, null);
        b bVar = new b();
        Z6.d dVar = this.f43919L;
        dVar.l = bVar;
        dVar.f28211m = this.impressionLogger;
        int iW1 = w1();
        getContext();
        SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = new SpaceItemDecorationGridLayoutManager(iW1);
        this.f43930x.g(new V(this));
        SafeRecyclerView safeRecyclerView = this.f43930x;
        F0 f10 = (getArguments() == null || !DialogHostFragmentKt.c(getArguments())) ? new F0(getContext(), iW1) : new F0(iW1, getResources().getDimensionPixelSize(R.dimen.default_padding), getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal));
        f10.f40451j = false;
        safeRecyclerView.g(f10);
        this.f43930x.setLayoutManager(spaceItemDecorationGridLayoutManager);
        if (this.f43926X != null) {
            this.f43930x.getLayoutManager().v0(this.f43926X);
        }
        this.f43925W = new h9.d(getContext(), null, getCurrentLibraryState(), null);
        if (isAddMusicToPlaylistMode()) {
            h9.d dVar2 = this.f43925W;
            J9.a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                dVar2.f41695b = playlistSession;
            } else {
                dVar2.getClass();
            }
            this.f43925W.f41696c = getEditPlaylistSessionTrackCount();
        }
        this.f43924V = new p119f8.a(this.f43919L, this.f43930x.getLayoutManager(), this.f43925W);
        this.f43930x.setAdapter(this.f43919L);
        this.f43930x.setPreserveFocusAfterLayout(true);
        spaceItemDecorationGridLayoutManager.w1(false);
        W w = new W(this, spaceItemDecorationGridLayoutManager);
        this.f43928Z = w;
        this.f43919L.t(w);
        this.f43919L.z(this.f43925W);
        this.f43920M.getErrorLayoutVisibleLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.2
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryRecentlyAddedFragment libraryRecentlyAddedFragment = LibraryRecentlyAddedFragment.this;
                int i10 = LibraryRecentlyAddedFragment.f43917b0;
                libraryRecentlyAddedFragment.f45379h.setVisibility(bool.booleanValue() ? 0 : 8);
                if (bool.booleanValue()) {
                    LibraryRecentlyAddedFragment.this.v1();
                }
            }
        });
        this.f43920M.getErrorTitleLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.3
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                CustomTextView customTextView = LibraryRecentlyAddedFragment.this.f43922T;
                if (customTextView != null) {
                    customTextView.setText(str);
                }
            }
        });
        this.f43920M.getErrorDescriptionLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<String>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.4
            @Override // androidx.lifecycle.K
            public void onChanged(String str) {
                CustomTextView customTextView = LibraryRecentlyAddedFragment.this.f43923U;
                if (customTextView != null) {
                    customTextView.setText(str);
                }
            }
        });
        this.f43920M.getRefreshLayoutRefreshingLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.5
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                LibraryRecentlyAddedFragment.this.f43921Q.setRefreshing(bool.booleanValue());
            }
        });
        this.f43920M.getPayloadLiveData().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<LibraryRecentlyAddedViewModel.b<p120f9.b>>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.6
            @Override // androidx.lifecycle.K
            public void onChanged(LibraryRecentlyAddedViewModel.b<p120f9.b> bVar2) {
                p120f9.b bVar3 = bVar2.f43739b;
                LibraryRecentlyAddedFragment libraryRecentlyAddedFragment = LibraryRecentlyAddedFragment.this;
                libraryRecentlyAddedFragment.f43918H.f42693b = bVar3;
                libraryRecentlyAddedFragment.f43925W.f59098U = libraryRecentlyAddedFragment.getCurrentLibraryState();
                libraryRecentlyAddedFragment.f43919L.A(bVar3);
                libraryRecentlyAddedFragment.f43924V.g(bVar3, bVar2.f43738a);
                if (libraryRecentlyAddedFragment.isAddMusicToPlaylistMode()) {
                    libraryRecentlyAddedFragment.f43925W.f59097T = libraryRecentlyAddedFragment.f43920M.getPlaylistSessionId();
                    libraryRecentlyAddedFragment.f43925W.f41696c = libraryRecentlyAddedFragment.f43920M.getPlaylistTrackCount();
                }
            }
        });
        this.f43920M.createView();
        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<LibraryState>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.7
            @Override // androidx.lifecycle.K
            public void onChanged(LibraryState libraryState) {
                if (LibraryRecentlyAddedFragment.this.f43920M.getPriorLibraryState() != libraryState) {
                    LibraryRecentlyAddedFragment.this.f43920M.setPriorLibraryState(libraryState);
                    LibraryRecentlyAddedFragment.this.loadData();
                }
            }
        });
        return this.rootView;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        this.f43920M = null;
        this.f43929a0 = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        W w;
        SafeRecyclerView safeRecyclerView = this.f43930x;
        if (safeRecyclerView != null && safeRecyclerView.getLayoutManager() != null) {
            this.f43927Y = this.f43930x.getLayoutManager().w0();
            this.f43931y = true;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f43921Q;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(null);
        }
        Z6.d dVar = this.f43919L;
        if (dVar != null && (w = this.f43928Z) != null) {
            dVar.v(w);
        }
        Z6.d dVar2 = this.f43919L;
        if (dVar2 != null) {
            dVar2.f28212n = null;
            dVar2.f28203d = null;
            dVar2.f28210k = null;
            dVar2.f28204e = null;
            dVar2.f28205f = null;
        }
        p119f8.a aVar = this.f43924V;
        if (aVar != null) {
            aVar.f57997a = null;
            aVar.f57998b = null;
            aVar.f57999c = null;
        }
        this.f43930x = null;
        this.f43918H = null;
        this.f43919L = null;
        this.f43921Q = null;
        this.f43922T = null;
        this.f43923U = null;
        this.f43924V = null;
        this.f45379h = null;
        this.f43925W = null;
        this.rootView = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.library_edit) {
            setIsShowLibrarySectionEditMode(true);
            return true;
        }
        if (menuItem.getItemId() != R.id.new_playlist) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            return true;
        }
        if (getContext() == null) {
            return super.onOptionsItemSelected(menuItem);
        }
        getLibraryViewModel().createNewPlaylist(getContext(), -1L);
        com.apple.android.music.metrics.b.v(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "NewPlaylist", null);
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
        boolean zG = A.b.g();
        MenuItem menuItemFindItem2 = menu.findItem(R.id.new_playlist);
        if (menuItemFindItem2 != null) {
            Qb.a.f15781a.getClass();
            menuItemFindItem2.setVisible(Qb.a.h() && com.apple.android.medialibrary.library.a.d0() != null && ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady());
        }
        if (zG && !isDownloadedMusicMode() && f1.j(getActivity())) {
            if (menuItemFindItem != null) {
                menuItemFindItem.setVisible(true);
            }
        } else if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        super.onRemoveFromLibrarySuccessMLEvent(removeFromLibrarySuccessMLEvent);
        loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        if (isDownloadedMusicMode()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (!isTablet() || getOptionsMenuLayout() == 0) {
            return;
        }
        setHasOptionsMenu(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        if (this.f43931y) {
            bundle.putParcelable("recycler_state", this.f43927Y);
            return;
        }
        SafeRecyclerView safeRecyclerView = this.f43930x;
        if (safeRecyclerView == null || safeRecyclerView.getLayoutManager() == null) {
            return;
        }
        bundle.putParcelable("recycler_state", this.f43930x.getLayoutManager().w0());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        if (isDownloadedMusicMode()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        this.f43920M.onStart();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (isAddMusicMode()) {
            return;
        }
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.a(this.f43930x, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor());
    }

    @Override // Yb.f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
        SafeRecyclerView safeRecyclerView = this.f43930x;
        if (safeRecyclerView != null) {
            safeRecyclerView.u0(0);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    public final void t1() {
        h9.d dVar = this.f43925W;
        if (dVar != null) {
            dVar.f59098U = getCurrentLibraryState();
        }
        this.f43920M.onDownloadedLibraryStateChanged();
        loadData();
    }

    public final int w1() {
        Context contextA;
        if (getContext() != null) {
            contextA = getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        return (getArguments() == null || !DialogHostFragmentKt.c(getArguments())) ? W.K.e(3, contextA, f1.j(getActivity())) : contextA.getResources().getInteger(R.integer.playlist_flow_column_count);
    }
}
