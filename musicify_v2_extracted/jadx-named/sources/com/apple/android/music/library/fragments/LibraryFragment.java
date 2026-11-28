package com.apple.android.music.library.fragments;

import android.content.Context;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.C9447p;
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
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.C11502G;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11909g;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.CustomImageView;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.layoutmanager.SpaceItemDecorationGridLayoutManager;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryViewModel;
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
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p025B3.C0230b;
import p047C3.C0532k;
import p115F6.RunnableC1296f;
import p201J9.InterfaceC2854a;
import p343Q7.C4749h;
import p347Qb.C4777a;
import p600d9.C18069d;
import p600d9.C18070e;
import p600d9.C18071f;
import p600d9.InterfaceC18073h;
import p603dc.C18088c;
import p637f8.C18419e;
import p638f9.C18422a;
import p638f9.C18428g;
import p669h8.C18884a;
import p670h9.C18889d;
import p691i9.C19131c;
import p709j7.EnumC19326a;
import p829q8.C22245W2;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p968y5.AbstractC25286a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class LibraryFragment extends LibraryBaseFragment implements InterfaceC18073h {

    /* JADX INFO: renamed from: m0 */
    public static ArrayList f45072m0;

    /* JADX INFO: renamed from: T */
    public C18069d f45073T;

    /* JADX INFO: renamed from: U */
    public RecyclerView f45074U;

    /* JADX INFO: renamed from: V */
    public C12175x f45075V;

    /* JADX INFO: renamed from: W */
    public SpaceItemDecorationGridLayoutManager f45076W;

    /* JADX INFO: renamed from: X */
    public SwipeRefreshLayout f45077X;

    /* JADX INFO: renamed from: Y */
    public ViewPager f45078Y;

    /* JADX INFO: renamed from: Z */
    public TabLayout f45079Z;

    /* JADX INFO: renamed from: a0 */
    public C18071f f45080a0;

    /* JADX INFO: renamed from: b0 */
    public C9447p f45081b0;

    /* JADX INFO: renamed from: c0 */
    public C18889d f45082c0;

    /* JADX INFO: renamed from: d0 */
    public C12687b f45083d0;

    /* JADX INFO: renamed from: e0 */
    public Loader f45084e0;

    /* JADX INFO: renamed from: f0 */
    public int f45085f0;

    /* JADX INFO: renamed from: g0 */
    public C11501F0 f45086g0;

    /* JADX INFO: renamed from: h0 */
    public C18419e f45087h0;

    /* JADX INFO: renamed from: i0 */
    public Parcelable f45088i0;

    /* JADX INFO: renamed from: j0 */
    public LibraryPrimaryViewModel f45089j0;

    /* JADX INFO: renamed from: k0 */
    public C12686a f45090k0;

    /* JADX INFO: renamed from: l0 */
    public ViewGroup f45091l0;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$2 */
    /* JADX INFO: compiled from: MusicApp */
    public class C126782 implements InterfaceC9141K<Boolean> {
        public C126782() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onChanged$0() {
            LibraryFragment.this.onPageContentReady(null);
        }

        @Override // androidx.lifecycle.InterfaceC9141K
        public void onChanged(Boolean bool) {
            C18428g c18428g = LibraryFragment.this.f45089j0.getMainDataSourceMutableLiveData().getValue() != null ? (C18428g) LibraryFragment.this.f45089j0.getMainDataSourceMutableLiveData().getValue().f44962b : null;
            if (bool.booleanValue()) {
                C18088c.m24077d("LF_CanViewLib", "initializePageForActiveLibrary: ", true);
                LibraryFragment.this.m16502G1();
                if (c18428g != null) {
                    LibraryFragment.m16497B1(LibraryFragment.this, c18428g, false);
                }
            } else {
                LibraryFragment.this.m16503H1();
                if (c18428g != null) {
                    LibraryFragment.m16498C1(LibraryFragment.this, c18428g);
                }
            }
            if (LibraryFragment.this.getView() != null) {
                LibraryFragment.this.getView().post(new Runnable() { // from class: com.apple.android.music.library.fragments.J
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f44993a.lambda$onChanged$0();
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class ReinitializeLibraryUpdateEvent {
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12686a implements ViewPager.InterfaceC9524j {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f45092a;

        /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f45094a;

            public a(int i10) {
                this.f45094a = i10;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0032  */
            @Override // java.lang.Runnable
            public final void run() {
                CollectionItemView itemAtIndex;
                C12686a c12686a = C12686a.this;
                LibraryFragment libraryFragment = LibraryFragment.this;
                if (libraryFragment.f45080a0 != null) {
                    libraryFragment.dismissKeyboard();
                    LibraryFragment libraryFragment2 = LibraryFragment.this;
                    C18071f c18071f = libraryFragment2.f45080a0;
                    C12174w0 c12174w0 = c18071f.f58184i;
                    if (c12174w0 == null || c12174w0.getItemCount() <= 0) {
                        itemAtIndex = null;
                    } else {
                        int itemCount = c18071f.f58184i.getItemCount();
                        int i10 = this.f45094a;
                        if (itemCount < i10 || i10 >= c18071f.f58184i.getItemCount()) {
                            itemAtIndex = null;
                        } else {
                            itemAtIndex = c18071f.f58184i.getItemAtIndex(i10);
                        }
                    }
                    if (itemAtIndex != null) {
                        EnumC13331b.m16896C(libraryFragment2.getContext(), itemAtIndex);
                    }
                }
            }
        }

        public C12686a(ViewGroup viewGroup) {
            this.f45092a = viewGroup;
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: a */
        public final void mo13900a(float f10, int i10, int i11) {
            ArrayList arrayList = LibraryFragment.f45072m0;
            LibraryFragment.this.m16504I1(i10);
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: b */
        public final void mo13901b(int i10) {
            ArrayList arrayList = LibraryFragment.f45072m0;
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC9524j
        /* JADX INFO: renamed from: c */
        public final void mo13902c(int i10) {
            ArrayList arrayList = LibraryFragment.f45072m0;
            this.f45092a.post(new a(i10));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12687b extends C22245W2 {

        /* JADX INFO: renamed from: b */
        public String f45096b;

        /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12687b c12687b = C12687b.this;
                Boolean value = LibraryFragment.this.f45089j0.getIsEditButtonEnabledLiveData().getValue();
                if (value == null || !value.booleanValue()) {
                    return;
                }
                LibraryFragment.this.f45089j0.getIsEditButtonEnabledLiveData().setValue(Boolean.FALSE);
                ArrayList arrayList = LibraryFragment.f45072m0;
                Objects.toString(LibraryFragment.this.f45089j0.getCurrentLibraryState());
                if (LibraryFragment.this.f45089j0.getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    LibraryFragment.this.setIsShowLibrarySectionEditMode(true);
                } else {
                    LibraryFragment.this.f45089j0.commitChangesToLibraryHeader();
                    LibraryFragment.this.setIsShowLibrarySectionEditMode(false);
                }
            }
        }

        public C12687b(String str) {
            this.f45096b = str;
        }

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
        /* JADX INFO: renamed from: l */
        public final void mo16511l(CustomTextView customTextView, CollectionItemView collectionItemView) {
            customTextView.setText(this.f45096b);
            ArrayList arrayList = LibraryFragment.f45072m0;
            LibraryFragment libraryFragment = LibraryFragment.this;
            if (libraryFragment.isAddMusicToPlaylistMode() || libraryFragment.isDownloadedMusicMode()) {
                customTextView.setVisibility(8);
            } else {
                customTextView.setOnClickListener(new a());
            }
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

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C12688c extends GridLayoutManager.AbstractC9388c {

        /* JADX INFO: renamed from: e */
        public final C18428g f45099e;

        /* JADX INFO: renamed from: f */
        public final int f45100f;

        public C12688c(C18428g c18428g, int i10) {
            this.f45099e = c18428g;
            this.f45100f = i10;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC9388c
        /* JADX INFO: renamed from: f */
        public final int mo13363f(int i10) {
            if (i10 >= this.f45099e.m24586r()) {
                return 1;
            }
            return this.f45100f;
        }
    }

    /* JADX INFO: renamed from: B1 */
    public static void m16497B1(LibraryFragment libraryFragment, C18428g c18428g, boolean z10) {
        SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager;
        if (libraryFragment.isTablet()) {
            C18069d c18069d = libraryFragment.f45073T;
            if (c18069d != null) {
                c18069d.m13533g();
            }
            if (libraryFragment.f45080a0 != null) {
                libraryFragment.m16506K1();
                C18071f c18071f = libraryFragment.f45080a0;
                if (c18071f.f58189n.get(0) != null) {
                    ((LibraryRecentlyAddedFragment) c18071f.f58189n.get(0)).loadData();
                    return;
                }
                return;
            }
            return;
        }
        libraryFragment.f45075V.mo7032c(c18428g);
        if (c18428g != null && (spaceItemDecorationGridLayoutManager = libraryFragment.f45076W) != null) {
            spaceItemDecorationGridLayoutManager.f33564n0 = new C12688c(c18428g, libraryFragment.m16500E1());
        }
        C18889d c18889d = libraryFragment.f45082c0;
        if (c18889d != null) {
            c18889d.f42887a = c18428g;
            c18889d.f60658U = libraryFragment.f45089j0.getCurrentLibraryState();
        }
        C18088c.m24077d("LF_1", "UpdateData:" + libraryFragment.f45089j0.getCurrentLibraryState().name(), true);
        libraryFragment.f45087h0.mo24572g(c18428g, z10);
    }

    /* JADX INFO: renamed from: C1 */
    public static void m16498C1(LibraryFragment libraryFragment, C11909g c11909g) {
        libraryFragment.f45075V.mo7032c(c11909g);
        libraryFragment.f45073T.mo10766A(c11909g);
        libraryFragment.f45073T.m10771z(new C12624I(libraryFragment, libraryFragment.getContext(), c11909g, c11909g));
        C18088c.m24077d("LF_2", "Upsell UpdateData:" + libraryFragment.f45089j0.getCurrentLibraryState().name(), true);
        libraryFragment.f45087h0.mo24572g(c11909g, false);
    }

    /* JADX INFO: renamed from: D1 */
    public final void m16499D1() {
        this.f45089j0.initializePage();
    }

    /* JADX INFO: renamed from: E1 */
    public final int m16500E1() {
        Context contextM15193a;
        if (getContext() != null) {
            contextM15193a = getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        return C15557f1.m19401e(contextM15193a);
    }

    /* JADX INFO: renamed from: F1 */
    public final void m16501F1(ViewGroup viewGroup) {
        this.f45074U = (RecyclerView) viewGroup.findViewById(R.id.library_main_recyclerview);
        if (isTablet()) {
            this.f45078Y = (ViewPager) viewGroup.findViewById(R.id.library_main_viewpager);
            this.f45079Z = (TabLayout) viewGroup.findViewById(R.id.sliding_tabs);
            return;
        }
        this.f45086g0 = new C11501F0(getContext(), m16500E1());
        if (this.f45074U.getItemDecorationCount() == 0) {
            this.f45074U.m13472g(this.f45086g0);
        }
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) viewGroup.findViewById(R.id.library_refresh_layout);
        this.f45077X = swipeRefreshLayout;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(new C12623H(this));
        }
    }

    /* JADX INFO: renamed from: G1 */
    public final void m16502G1() {
        ViewGroup viewGroup;
        if (isTablet()) {
            this.f45089j0.getRecyclerViewVisibleLiveData().setValue(Boolean.FALSE);
            if (this.f45078Y == null && (viewGroup = this.f45091l0) != null) {
                m16501F1(viewGroup);
            } else if (this.f45091l0 == null) {
                reload();
                return;
            }
            if (this.f45078Y == null) {
                reload();
                return;
            }
            getContext();
            C18071f c18071f = new C18071f(getChildFragmentManager());
            c18071f.f58189n = new SparseArray<>();
            this.f45080a0 = c18071f;
            ViewPager viewPager = this.f45078Y;
            C12686a c12686a = this.f45090k0;
            ArrayList arrayList = viewPager.f34450w0;
            if (arrayList != null) {
                arrayList.remove(c12686a);
            }
            this.f45078Y.m13877b(this.f45090k0);
            this.f45080a0.m24073l(this.f45089j0.getCurrentLibraryState());
            InterfaceC2854a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                C18071f c18071f2 = this.f45080a0;
                int playlistTrackCount = this.f45089j0.getPlaylistTrackCount();
                c18071f2.f58187l = playlistSession;
                c18071f2.f58188m = playlistTrackCount;
            }
            m16504I1(this.f45078Y.getCurrentItem());
            this.f45079Z.setupWithViewPager(this.f45078Y);
            m16506K1();
            AbstractC25286a adapter = this.f45078Y.getAdapter();
            C18071f c18071f3 = this.f45080a0;
            if (adapter != c18071f3) {
                this.f45078Y.setAdapter(c18071f3);
                return;
            }
            return;
        }
        this.f45089j0.getRecyclerViewVisibleLiveData().setValue(Boolean.TRUE);
        this.f45075V = new C19131c();
        this.f45073T = new C18069d(getContext(), null, this.f45075V);
        C12687b c12687b = new C12687b(this.f45089j0.getHeaderLinkTextLiveData().getValue());
        this.f45083d0 = c12687b;
        this.f45073T.f28611l = c12687b;
        Context context = getContext();
        LibraryState currentLibraryState = this.f45089j0.getCurrentLibraryState();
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
        this.f45082c0 = new C18889d(context, null, currentLibraryState, (LibraryViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k));
        if (isAddMusicToPlaylistMode()) {
            this.f45082c0.f42889c = this.f45089j0.getPlaylistTrackCount();
            C18889d c18889d = this.f45082c0;
            InterfaceC2854a playlistSession2 = getPlaylistSession();
            if (playlistSession2 != null) {
                c18889d.f42888b = playlistSession2;
            } else {
                c18889d.getClass();
            }
        }
        this.f45073T.m10771z(this.f45082c0);
        this.f45073T.f58178t = this;
        getContext();
        SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = new SpaceItemDecorationGridLayoutManager(m16500E1());
        this.f45076W = spaceItemDecorationGridLayoutManager;
        this.f45087h0 = new C18419e(this.f45073T, spaceItemDecorationGridLayoutManager, this.f45082c0);
        this.f45074U.setLayoutManager(this.f45076W);
        C18069d c18069d = this.f45073T;
        c18069d.f28605f = this.f45087h0;
        this.f45074U.setAdapter(c18069d);
        if (this.f45088i0 != null) {
            this.f45074U.getLayoutManager().mo13419v0(this.f45088i0);
        } else {
            this.f45074U.m13491q0(this.f45085f0);
        }
    }

    /* JADX INFO: renamed from: H1 */
    public final void m16503H1() {
        this.f45089j0.getRecyclerViewVisibleLiveData().setValue(Boolean.TRUE);
        C19131c c19131c = new C19131c();
        C4749h c4749h = new C4749h();
        c4749h.f15906c = c19131c;
        this.f45075V = c4749h;
        this.f45073T = new C18069d(getContext(), null, this.f45075V);
        C18428g c18428g = this.f45089j0.getMainDataSourceMutableLiveData().getValue() != null ? (C18428g) this.f45089j0.getMainDataSourceMutableLiveData().getValue().f44962b : null;
        if (c18428g == null || c18428g.f59596f.isEnabled()) {
            RecyclerView recyclerView = this.f45074U;
            getContext();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
        } else {
            getContext();
            SpaceItemDecorationGridLayoutManager spaceItemDecorationGridLayoutManager = new SpaceItemDecorationGridLayoutManager(m16500E1());
            this.f45076W = spaceItemDecorationGridLayoutManager;
            spaceItemDecorationGridLayoutManager.f33564n0 = new C12688c(c18428g, m16500E1());
            this.f45074U.setLayoutManager(this.f45076W);
        }
        this.f45074U.setAdapter(this.f45073T);
        this.f45087h0 = new C18419e(this.f45073T, this.f45076W, null);
    }

    /* JADX INFO: renamed from: I1 */
    public final void m16504I1(int i10) {
        int i11 = 0;
        while (i11 < this.f45080a0.mo16520c()) {
            ComponentCallbacksC9028o componentCallbacksC9028o = this.f45080a0.f58189n.get(i11);
            if (componentCallbacksC9028o != null) {
                componentCallbacksC9028o.setHasOptionsMenu(i11 == i10);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: J1 */
    public final void m16505J1() {
        RecyclerView.AbstractC9413n layoutManager;
        RecyclerView recyclerView = this.f45074U;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || !(layoutManager instanceof GridLayoutManager)) {
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        View viewM13403h1 = gridLayoutManager.m13403h1(0, gridLayoutManager.m13579J(), true, false);
        this.f45085f0 = viewM13403h1 == null ? -1 : RecyclerView.AbstractC9413n.m13566V(viewM13403h1);
    }

    /* JADX INFO: renamed from: K1 */
    public final void m16506K1() {
        if (this.f45080a0 == null || this.f45089j0.getHeaderSourceMutableLiveData().getValue() == null) {
            return;
        }
        this.f45080a0.f58184i = this.f45089j0.getHeaderSourceMutableLiveData().getValue().f44962b;
        C18071f c18071f = this.f45080a0;
        synchronized (c18071f) {
            try {
                DataSetObserver dataSetObserver = c18071f.f86761b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c18071f.f86760a.notifyChanged();
    }

    @Override // p600d9.InterfaceC18073h
    /* JADX INFO: renamed from: L0 */
    public final void mo16461L0(RecyclerView.AbstractC9399D abstractC9399D) {
        if (this.f45089j0.getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            this.f45081b0.m13762t(abstractC9399D);
        }
    }

    /* JADX INFO: renamed from: L1 */
    public final void m16507L1() {
        this.f45074U.m13507y0();
        C18088c.m24077d("LF_EditMode", "Editmode:" + this.f45089j0.getCurrentLibraryState(), true);
        C18889d c18889d = this.f45082c0;
        if (c18889d != null) {
            c18889d.f60658U = this.f45089j0.getCurrentLibraryState();
        }
        C18069d c18069d = this.f45073T;
        if (c18069d != null) {
            c18069d.mo10767B(this.f45089j0.getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
        }
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        if (isTablet()) {
            return null;
        }
        return this;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final LibraryState getCurrentLibraryState() {
        return this.f45089j0.getCurrentLibraryState();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final int getEditPlaylistSessionTrackCount() {
        return this.f45089j0.getPlaylistTrackCount();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        Event.PageType pageType = Event.PageType.Library;
        if (pageType.name() == null && Event.PageContext.LibraryMenuSelection.name() == null) {
            return null;
        }
        return pageType.name() + "_" + Event.PageContext.LibraryMenuSelection.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return Event.PageContext.Library.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        boolean zM7056j;
        if (((getActivity() == null || getActivity().isFinishing()) ? null : getActivity()) != null) {
            C4777a.f15977a.getClass();
            zM7056j = C4777a.m7056j();
        } else {
            zM7056j = false;
        }
        if (zM7056j) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", Event.PageDetails.upsell.name());
        return map;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return Event.PageContext.LibraryMenuSelection.name();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return Event.PageType.Library.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        return this.f45074U;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return f45072m0;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void initUI() {
        this.f45089j0.initUI();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null) {
            this.f45088i0 = bundle.getParcelable("recycler_state");
        } else {
            this.f45074U.m13491q0(this.f45085f0);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        this.f45089j0.refreshRecentlyAddedOnly();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (f45072m0 == null) {
            ArrayList arrayList = new ArrayList();
            f45072m0 = arrayList;
            arrayList.add(new C18884a(R.id.header_page_c_title_relative_layout, R.id.header_page_c_top_main_title, R.id.app_bar_layout));
        }
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(LibraryPrimaryViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        LibraryPrimaryViewModel libraryPrimaryViewModel = (LibraryPrimaryViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f45089j0 = libraryPrimaryViewModel;
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(com.apple.android.music.library.model.LibraryViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        libraryPrimaryViewModel.setLibraryViewModel((com.apple.android.music.library.model.LibraryViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2));
        ActivityC9033t owner2 = getActivity();
        C19981l.m26525g(owner2, "owner");
        C9167f0 viewModelStore2 = owner2.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory2 = owner2.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner2.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k3 = C20883a.m27454k(ActivityViewModel.class);
        String strMo26514h3 = interfaceC23815dM27454k3.mo26514h();
        if (strMo26514h3 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f46613a = (ActivityViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h3), interfaceC23815dM27454k3);
        this.f45089j0.parseArguments(getArguments());
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.f45091l0 = (ViewGroup) viewOnCreateView;
        if (isDownloadedMusicMode()) {
            pushPlayActivityFeatureName("downloaded_music");
        } else {
            setPlayActivityFeatureName("library");
        }
        m16501F1(this.f45091l0);
        Loader loader = (Loader) viewOnCreateView.findViewById(R.id.library_loader);
        this.f45084e0 = loader;
        loader.setPrimaryColor(getResources().getColor(R.color.background_color));
        this.f45090k0 = new C12686a((ViewGroup) viewOnCreateView);
        this.f45089j0.getCanViewLibraryLiveData().observe(getViewLifecycleOwner(), new C126782());
        this.f45089j0.getMainDataSourceMutableLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<LibraryPrimaryViewModel.C12607f<C18428g>>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.3
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(LibraryPrimaryViewModel.C12607f<C18428g> c12607f) {
                C18428g c18428g = (C18428g) c12607f.f44962b;
                boolean zBooleanValue = LibraryFragment.this.f45089j0.getCanViewLibraryLiveData().getValue().booleanValue();
                if (c18428g != null) {
                    if (!zBooleanValue) {
                        LibraryFragment.m16498C1(LibraryFragment.this, c18428g);
                        return;
                    }
                    LibraryFragment libraryFragment = LibraryFragment.this;
                    if (libraryFragment.f45075V == null || libraryFragment.f45073T == null) {
                        libraryFragment.f45089j0.updateViewLibraryStatus();
                        if (libraryFragment.f45089j0.getCanViewLibraryLiveData().getValue().booleanValue()) {
                            libraryFragment.m16502G1();
                        } else {
                            libraryFragment.m16503H1();
                        }
                    }
                    LibraryFragment.m16497B1(LibraryFragment.this, c18428g, c12607f.f44961a);
                }
            }
        });
        this.f45089j0.getShouldFinishAppLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.4
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue()) {
                    LibraryFragment.this.finish();
                }
            }
        });
        this.f45089j0.getHeaderSourceMutableLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<LibraryPrimaryViewModel.C12607f<C18422a>>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.5
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(LibraryPrimaryViewModel.C12607f<C18422a> c12607f) {
                C18071f c18071f;
                C18422a c18422a = (C18422a) c12607f.f44962b;
                LibraryFragment libraryFragment = LibraryFragment.this;
                ArrayList arrayList = LibraryFragment.f45072m0;
                if (!libraryFragment.isTablet() || (c18071f = LibraryFragment.this.f45080a0) == null) {
                    return;
                }
                c18071f.f58184i = c18422a;
                synchronized (c18071f) {
                    try {
                        DataSetObserver dataSetObserver = c18071f.f86761b;
                        if (dataSetObserver != null) {
                            dataSetObserver.onChanged();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                c18071f.f86760a.notifyChanged();
            }
        });
        this.f45089j0.getRefreshLayoutEnabledLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.6
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                SwipeRefreshLayout swipeRefreshLayout = LibraryFragment.this.f45077X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setEnabled(bool.booleanValue());
                }
            }
        });
        this.f45089j0.getViewPagerTabsColorLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.7
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Integer num) {
                LibraryFragment libraryFragment = LibraryFragment.this;
                TabLayout tabLayout = libraryFragment.f45079Z;
                if (tabLayout != null) {
                    tabLayout.setBackgroundColor(libraryFragment.getResources().getColor(num.intValue()));
                }
            }
        });
        this.f45089j0.getIndexForLeftRightSpacingLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.8
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Integer num) {
                C11501F0 c11501f0 = LibraryFragment.this.f45086g0;
                if (c11501f0 != null) {
                    c11501f0.f41632f = num.intValue();
                }
            }
        });
        this.f45089j0.getRefreshLayoutIsRefreshingMutableLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.9
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                SwipeRefreshLayout swipeRefreshLayout = LibraryFragment.this.f45077X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(bool.booleanValue());
                }
            }
        });
        this.f45089j0.getProgressLoaderLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.10
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryFragment.this.f45084e0.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f45089j0.getRecyclerViewVisibleLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.11
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryFragment.this.f45074U.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f45089j0.getRefreshLayoutEnabledLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.12
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                SwipeRefreshLayout swipeRefreshLayout = LibraryFragment.this.f45077X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setEnabled(bool.booleanValue());
                }
            }
        });
        this.f45089j0.getHeaderLinkTextLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<String>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.13
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(String str) {
                LibraryFragment libraryFragment = LibraryFragment.this;
                C12687b c12687b = libraryFragment.f45083d0;
                if (c12687b != null) {
                    c12687b.f45096b = str;
                    libraryFragment.f45073T.m13534h(0);
                }
            }
        });
        this.f45089j0.getOfflineBannerVisible().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.14
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryFragment libraryFragment = LibraryFragment.this;
                bool.getClass();
                libraryFragment.setAndNotifyActivityAttributeChange(47, bool);
                BaseActivityFragmentViewModel baseActivityFragmentViewModel = libraryFragment.f46616d;
                if (baseActivityFragmentViewModel != null) {
                    baseActivityFragmentViewModel.setAttributeValue(47, bool);
                }
            }
        });
        this.observeChangesFromActivity.observeEvent(60, new BasePropertiesChangeViewModelObserver<UpdateLibraryEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library.fragments.LibraryFragment.15
            @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
            public void onUpdate(UpdateLibraryEvent updateLibraryEvent) {
                LibraryFragment.this.f45089j0.onUpdateLibraryEvent(updateLibraryEvent);
            }
        });
        setRetainInstance(false);
        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<LibraryState>() { // from class: com.apple.android.music.library.fragments.LibraryFragment.16
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(LibraryState libraryState) {
                LibraryFragment libraryFragment = LibraryFragment.this;
                ArrayList arrayList = LibraryFragment.f45072m0;
                if (libraryFragment.isTablet()) {
                    LibraryState previousLibraryStateObserved = LibraryFragment.this.f45089j0.getPreviousLibraryStateObserved();
                    LibraryState libraryState2 = LibraryState.LIBRARY_EDIT_CATEGORIES;
                    if (previousLibraryStateObserved != libraryState2 || libraryState2 == libraryState) {
                        return;
                    }
                    LibraryFragment.this.f45089j0.refreshHeaders();
                    return;
                }
                if (LibraryState.LIBRARY_EDIT_CATEGORIES != libraryState) {
                    LibraryFragment libraryFragment2 = LibraryFragment.this;
                    C9447p c9447p = libraryFragment2.f45081b0;
                    if (c9447p != null) {
                        c9447p.m13752i(null);
                    }
                    libraryFragment2.m16507L1();
                    libraryFragment2.f45089j0.hideEditModeState();
                    return;
                }
                LibraryFragment libraryFragment3 = LibraryFragment.this;
                C18070e c18070e = new C18070e(libraryFragment3.f45073T);
                C9447p c9447p2 = libraryFragment3.f45081b0;
                if (c9447p2 != null) {
                    c9447p2.m13752i(null);
                }
                C9447p c9447p3 = new C9447p(c18070e);
                libraryFragment3.f45081b0 = c9447p3;
                c9447p3.m13752i(libraryFragment3.f45074U);
                libraryFragment3.m16507L1();
                libraryFragment3.f45089j0.showLibraryEdit();
            }
        });
        C9447p c9447p = this.f45081b0;
        if (c9447p != null) {
            c9447p.m13752i(null);
        }
        m16507L1();
        this.f45089j0.hideEditModeState();
        return viewOnCreateView;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        m16505J1();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        int i10 = removeFromLibrarySuccessMLEvent.f3295c;
        if (i10 == 3 || i10 == 4 || i10 == 30 || i10 == 5) {
            m16505J1();
            this.f45089j0.onRemoveFromLibrarySuccessMLEvent(removeFromLibrarySuccessMLEvent);
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        m16505J1();
        C18088c.m24077d("LF_RemoveOffline", "RemoveOfflineAvailableSuccessMLEvent:", false);
        if (getView() != null) {
            this.f45089j0.setForceRequeryRecentlyDownloads(true);
            getView().post(new RunnableC1296f(this, 2));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (MediaPlaybackPreferences.getInstance().areMusicVideosAllowed() != this.areMusicVideosAllowed) {
            this.areMusicVideosAllowed = MediaPlaybackPreferences.getInstance().areMusicVideosAllowed();
            this.f45089j0.refresh();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        RecyclerView recyclerView;
        super.onSaveInstanceState(bundle);
        if (isTablet() || (recyclerView = this.f45074U) == null || recyclerView.getLayoutManager() == null) {
            return;
        }
        bundle.putParcelable("recycler_state", this.f45074U.getLayoutManager().mo13422w0());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        m16505J1();
        C18088c.m24077d("LF_AddOffline", "SetOfflineAvailableSuccessMLEvent:", false);
        this.f45089j0.onSetOfflineAvailableSuccessMLEvent(setOfflineAvailableSuccessMLEvent);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSignInSuccessful() {
        super.onSignInSuccessful();
        initUI();
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        ViewGroup viewGroup = this.f45091l0;
        if (viewGroup != null) {
            m16501F1(viewGroup);
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment, com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        m16505J1();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        super.reload();
        this.rootView.removeAllViews();
        LayoutInflater.from(getContext()).inflate(R.layout.library_main, this.rootView, false);
        m16499D1();
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final void scrollToTop() {
        C18071f c18071f = this.f45080a0;
        if (c18071f != null) {
            C11883a c11883a = c18071f.f58185j;
            if (c11883a != null) {
                c11883a.scrollToTop();
                return;
            }
            return;
        }
        RecyclerView recyclerView = this.f45074U;
        if (recyclerView != null) {
            recyclerView.m13499u0(0);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final boolean shouldListenToDownloadState() {
        return true;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    /* JADX INFO: renamed from: t1 */
    public final void mo16490t1() {
        C18071f c18071f = this.f45080a0;
        if (c18071f != null) {
            c18071f.m24073l(this.f45089j0.getCurrentLibraryState());
        }
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    /* JADX INFO: renamed from: w1 */
    public final Class<LibraryPrimaryViewModel> mo16468w1() {
        return LibraryPrimaryViewModel.class;
    }

    @Override // com.apple.android.music.library.fragments.LibraryBaseFragment
    /* JADX INFO: renamed from: y1 */
    public final void mo16470y1() {
        super.mo16470y1();
        SwipeRefreshLayout swipeRefreshLayout = this.f45077X;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }
}
