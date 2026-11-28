package com.apple.android.music.library.fragments;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.C11502G;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;
import com.apple.android.music.common.recyclerview.SafeRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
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
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentTypeAware;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.Show;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p000A.C0001b;
import p025B3.C0230b;
import p047C3.C0532k;
import p201J9.InterfaceC2854a;
import p347Qb.C4777a;
import p457W.C7296K;
import p524Z6.C8237d;
import p637f8.C18415a;
import p638f9.C18423b;
import p670h9.C18889d;
import p691i9.C19131c;
import p709j7.EnumC19326a;
import p829q8.AbstractC21872A2;
import p829q8.AbstractC22636s8;
import p829q8.C22245W2;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryRecentlyAddedFragment extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: b0 */
    public static final /* synthetic */ int f45143b0 = 0;

    /* JADX INFO: renamed from: H */
    public C19131c f45144H;

    /* JADX INFO: renamed from: L */
    public C8237d f45145L;

    /* JADX INFO: renamed from: M */
    public LibraryRecentlyAddedViewModel f45146M;

    /* JADX INFO: renamed from: Q */
    public SwipeRefreshLayout f45147Q;

    /* JADX INFO: renamed from: T */
    public CustomTextView f45148T;

    /* JADX INFO: renamed from: U */
    public CustomTextView f45149U;

    /* JADX INFO: renamed from: V */
    public C18415a f45150V;

    /* JADX INFO: renamed from: W */
    public C18889d f45151W;

    /* JADX INFO: renamed from: X */
    public Parcelable f45152X;

    /* JADX INFO: renamed from: Y */
    public Parcelable f45153Y;

    /* JADX INFO: renamed from: Z */
    public C12733W f45154Z;

    /* JADX INFO: renamed from: x */
    public SafeRecyclerView f45156x;

    /* JADX INFO: renamed from: y */
    public boolean f45157y = false;

    /* JADX INFO: renamed from: a0 */
    public C12713a f45155a0 = new C12713a();

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12713a implements SwipeRefreshLayout.InterfaceC9513f {
        public C12713a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC9513f
        /* JADX INFO: renamed from: a */
        public final void mo2680a() {
            LibraryRecentlyAddedFragment.this.f45146M.onRefresh();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12714b extends C22245W2 {
        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: b */
        public final int mo16509b(ContentTypeAware contentTypeAware) {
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
            return super.mo16509b(contentTypeAware);
        }

        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: k */
        public final EnumC19326a mo16510k(CollectionItemView collectionItemView) {
            if (collectionItemView instanceof AlbumCollectionItem) {
                AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
                int albumMediaType = albumCollectionItem.getAlbumMediaType();
                if (albumCollectionItem.getItemCount() == 1) {
                    return C11502G.m15776b(C22245W2.m28821A(albumMediaType));
                }
            }
            return super.mo16510k(collectionItemView);
        }

        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: v */
        public final void mo16512v(CustomImageView customImageView, float f10, CollectionItemView collectionItemView) {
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
        if (getArguments() == null || !DialogHostFragmentKt.m15260c(getArguments())) {
            return R.menu.app_bar_main;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicMode() {
        Bundle arguments = getArguments();
        return super.isAddMusicMode() && (arguments != null && DialogHostFragmentKt.m15260c(arguments));
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void loadData() {
        this.f45146M.loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d == null) {
            return;
        }
        interfaceC15617d.observeEvent(60, new BasePropertiesChangeViewModelObserver<UpdateLibraryEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.8
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(UpdateLibraryEvent updateLibraryEvent) {
                LibraryRecentlyAddedFragment libraryRecentlyAddedFragment = LibraryRecentlyAddedFragment.this;
                SwipeRefreshLayout swipeRefreshLayout = libraryRecentlyAddedFragment.f45147Q;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                int i10 = updateLibraryEvent.f38354a;
                if (i10 != 30) {
                    if (i10 == 50 || i10 == 51) {
                        libraryRecentlyAddedFragment.f46620h.setVisibility(0);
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

    @Override // androidx.fragment.app.ComponentCallbacksC9028o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C15557f1.m19408l(getContext(), this.f45156x, m16519w1());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ActivityViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ActivityViewModel activityViewModel = (ActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        ActivityC9033t owner2 = getActivity();
        C19981l.m26525g(owner2, "owner");
        C9167f0 viewModelStore2 = owner2.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(LibraryViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        LibraryViewModel libraryViewModel = (LibraryViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k3 = C20883a.m27454k(LibraryRecentlyAddedViewModel.class);
        String strMo26514h3 = interfaceC23815dM27454k3.mo26514h();
        if (strMo26514h3 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        LibraryRecentlyAddedViewModel libraryRecentlyAddedViewModel = (LibraryRecentlyAddedViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h3), interfaceC23815dM27454k3);
        this.f45146M = libraryRecentlyAddedViewModel;
        libraryRecentlyAddedViewModel.init(activityViewModel, libraryViewModel);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f45146M.parseArguments(arguments);
        }
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (bundle != null) {
            this.f45152X = bundle.getParcelable("recycler_state");
        }
        AbstractC22636s8 abstractC22636s8 = (AbstractC22636s8) C8878g.m11715d(layoutInflater, R.layout.library_details_page_fragment, viewGroup, false, C8878g.f31039b);
        this.rootView = (ViewGroup) abstractC22636s8.f31017d;
        AbstractC21872A2 abstractC21872A2 = abstractC22636s8.f75151d0;
        this.f45156x = abstractC21872A2.f71240b0;
        SwipeRefreshLayout swipeRefreshLayout = abstractC21872A2.f71241c0;
        this.f45147Q = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(this.f45155a0);
        View viewFindViewById = this.rootView.findViewById(R.id.error_layout);
        this.f46620h = viewFindViewById;
        this.f45148T = (CustomTextView) viewFindViewById.findViewById(R.id.error_page_title);
        this.f45149U = (CustomTextView) this.f46620h.findViewById(R.id.error_page_description);
        abstractC22636s8.f75145X.setVisibility(8);
        this.f45144H = new C19131c();
        this.f45145L = new C8237d(getContext(), null, this.f45144H, null);
        C12714b c12714b = new C12714b();
        C8237d c8237d = this.f45145L;
        c8237d.f28611l = c12714b;
        c8237d.f28612m = this.impressionLogger;
        int iM16519w1 = m16519w1();
        getContext();
        SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = new SpaceItemDecorationGridLayoutManager(iM16519w1);
        this.f45156x.m13472g(new C12732V(this));
        SafeRecyclerView safeRecyclerView = this.f45156x;
        C11501F0 c11501f0 = (getArguments() == null || !DialogHostFragmentKt.m15260c(getArguments())) ? new C11501F0(getContext(), iM16519w1) : new C11501F0(iM16519w1, getResources().getDimensionPixelSize(R.dimen.default_padding), getResources().getDimensionPixelSize(R.dimen.playlist_item_margin_horizontal));
        c11501f0.f41636j = false;
        safeRecyclerView.m13472g(c11501f0);
        this.f45156x.setLayoutManager(spaceItemDecorationGridLayoutManager);
        if (this.f45152X != null) {
            this.f45156x.getLayoutManager().mo13419v0(this.f45152X);
        }
        this.f45151W = new C18889d(getContext(), null, getCurrentLibraryState(), null);
        if (isAddMusicToPlaylistMode()) {
            C18889d c18889d = this.f45151W;
            InterfaceC2854a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                c18889d.f42888b = playlistSession;
            } else {
                c18889d.getClass();
            }
            this.f45151W.f42889c = getEditPlaylistSessionTrackCount();
        }
        this.f45150V = new C18415a(this.f45145L, this.f45156x.getLayoutManager(), this.f45151W);
        this.f45156x.setAdapter(this.f45145L);
        this.f45156x.setPreserveFocusAfterLayout(true);
        spaceItemDecorationGridLayoutManager.mo13359w1(false);
        C12733W c12733w = new C12733W(this, spaceItemDecorationGridLayoutManager);
        this.f45154Z = c12733w;
        this.f45145L.m13538t(c12733w);
        this.f45145L.m10771z(this.f45151W);
        this.f45146M.getErrorLayoutVisibleLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.2
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryRecentlyAddedFragment libraryRecentlyAddedFragment = LibraryRecentlyAddedFragment.this;
                int i10 = LibraryRecentlyAddedFragment.f45143b0;
                libraryRecentlyAddedFragment.f46620h.setVisibility(bool.booleanValue() ? 0 : 8);
                if (bool.booleanValue()) {
                    LibraryRecentlyAddedFragment.this.m16889v1();
                }
            }
        });
        this.f45146M.getErrorTitleLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.3
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                CustomTextView customTextView = LibraryRecentlyAddedFragment.this.f45148T;
                if (customTextView != null) {
                    customTextView.setText(str);
                }
            }
        });
        this.f45146M.getErrorDescriptionLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.4
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                CustomTextView customTextView = LibraryRecentlyAddedFragment.this.f45149U;
                if (customTextView != null) {
                    customTextView.setText(str);
                }
            }
        });
        this.f45146M.getRefreshLayoutRefreshingLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.5
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryRecentlyAddedFragment.this.f45147Q.setRefreshing(bool.booleanValue());
            }
        });
        this.f45146M.getPayloadLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<LibraryRecentlyAddedViewModel.C12609b<C18423b>>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.6
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(LibraryRecentlyAddedViewModel.C12609b<C18423b> c12609b) {
                C18423b c18423b = c12609b.f44965b;
                LibraryRecentlyAddedFragment libraryRecentlyAddedFragment = LibraryRecentlyAddedFragment.this;
                libraryRecentlyAddedFragment.f45144H.f43899b = c18423b;
                libraryRecentlyAddedFragment.f45151W.f60658U = libraryRecentlyAddedFragment.getCurrentLibraryState();
                libraryRecentlyAddedFragment.f45145L.mo10766A(c18423b);
                libraryRecentlyAddedFragment.f45150V.mo24572g(c18423b, c12609b.f44964a);
                if (libraryRecentlyAddedFragment.isAddMusicToPlaylistMode()) {
                    libraryRecentlyAddedFragment.f45151W.f60657T = libraryRecentlyAddedFragment.f45146M.getPlaylistSessionId();
                    libraryRecentlyAddedFragment.f45151W.f42889c = libraryRecentlyAddedFragment.f45146M.getPlaylistTrackCount();
                }
            }
        });
        this.f45146M.createView();
        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<LibraryState>() { // from class: com.apple.android.music.library.fragments.LibraryRecentlyAddedFragment.7
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(LibraryState libraryState) {
                if (LibraryRecentlyAddedFragment.this.f45146M.getPriorLibraryState() != libraryState) {
                    LibraryRecentlyAddedFragment.this.f45146M.setPriorLibraryState(libraryState);
                    LibraryRecentlyAddedFragment.this.loadData();
                }
            }
        });
        return this.rootView;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        this.f45146M = null;
        this.f45155a0 = null;
        super.onDestroy();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        C12733W c12733w;
        SafeRecyclerView safeRecyclerView = this.f45156x;
        if (safeRecyclerView != null && safeRecyclerView.getLayoutManager() != null) {
            this.f45153Y = this.f45156x.getLayoutManager().mo13422w0();
            this.f45157y = true;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f45147Q;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(null);
        }
        C8237d c8237d = this.f45145L;
        if (c8237d != null && (c12733w = this.f45154Z) != null) {
            c8237d.m13540v(c12733w);
        }
        C8237d c8237d2 = this.f45145L;
        if (c8237d2 != null) {
            c8237d2.f28613n = null;
            c8237d2.f28603d = null;
            c8237d2.f28610k = null;
            c8237d2.f28604e = null;
            c8237d2.f28605f = null;
        }
        C18415a c18415a = this.f45150V;
        if (c18415a != null) {
            c18415a.f59540a = null;
            c18415a.f59541b = null;
            c18415a.f59542c = null;
        }
        this.f45156x = null;
        this.f45144H = null;
        this.f45145L = null;
        this.f45147Q = null;
        this.f45148T = null;
        this.f45149U = null;
        this.f45150V = null;
        this.f46620h = null;
        this.f45151W = null;
        this.rootView = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.library_edit) {
            setIsShowLibrarySectionEditMode(true);
            return true;
        }
        if (menuItem.getItemId() != R.id.new_playlist) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            return true;
        }
        if (getContext() == null) {
            return super.onOptionsItemSelected(menuItem);
        }
        getLibraryViewModel().createNewPlaylist(getContext(), -1L);
        EnumC13331b.m16923v(requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "NewPlaylist", null);
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        if (isTablet()) {
            setHasOptionsMenu(false);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPrepareOptionsMenu(Menu menu) {
        MenuItem menuItemFindItem = menu.findItem(R.id.library_edit);
        boolean zM7g = C0001b.m7g();
        MenuItem menuItemFindItem2 = menu.findItem(R.id.new_playlist);
        if (menuItemFindItem2 != null) {
            C4777a.f15977a.getClass();
            menuItemFindItem2.setVisible(C4777a.m7054h() && C10503a.m15114d0() != null && ((C10503a) C10503a.m15114d0()).isReady());
        }
        if (zM7g && !isDownloadedMusicMode() && C15557f1.m19406j(getActivity())) {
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

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (!isTablet() || getOptionsMenuLayout() == 0) {
            return;
        }
        setHasOptionsMenu(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
        if (this.f45157y) {
            bundle.putParcelable("recycler_state", this.f45153Y);
            return;
        }
        SafeRecyclerView safeRecyclerView = this.f45156x;
        if (safeRecyclerView == null || safeRecyclerView.getLayoutManager() == null) {
            return;
        }
        bundle.putParcelable("recycler_state", this.f45156x.getLayoutManager().mo13422w0());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        if (isDownloadedMusicMode()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        this.f45146M.onStart();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (isAddMusicMode()) {
            return;
        }
        C11934a.m16094a(this.f45156x, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor());
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final void scrollToTop() {
        SafeRecyclerView safeRecyclerView = this.f45156x;
        if (safeRecyclerView != null) {
            safeRecyclerView.m13499u0(0);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    /* JADX INFO: renamed from: t1 */
    public final void mo16490t1() {
        C18889d c18889d = this.f45151W;
        if (c18889d != null) {
            c18889d.f60658U = getCurrentLibraryState();
        }
        this.f45146M.onDownloadedLibraryStateChanged();
        loadData();
    }

    /* JADX INFO: renamed from: w1 */
    public final int m16519w1() {
        Context contextM15193a;
        if (getContext() != null) {
            contextM15193a = getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        return (getArguments() == null || !DialogHostFragmentKt.m15260c(getArguments())) ? C7296K.m9762e(3, contextM15193a, C15557f1.m19406j(getActivity())) : contextM15193a.getResources().getInteger(R.integer.playlist_flow_column_count);
    }
}
