package com.apple.android.music.library.fragments;

import android.content.Context;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.library.FastScroller;
import com.apple.android.music.library.LibraryShowsDetailViewModel;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15557f1;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p025B3.C0230b;
import p134G4.C1509E;
import p174I3.C2190J;
import p445V7.C7049b;
import p524Z6.C8237d;
import p638f9.C18423b;
import p670h9.C18888c;
import p691i9.C19129a;
import p691i9.C19130b;
import p829q8.C22245W2;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailFragment extends AbstractC12750g0<LibraryShowsDetailViewModel> {

    /* JADX INFO: renamed from: Z */
    public static final /* synthetic */ int f45163Z = 0;

    /* JADX INFO: renamed from: L */
    public RecyclerView f45164L;

    /* JADX INFO: renamed from: M */
    public int f45165M = -1;

    /* JADX INFO: renamed from: Q */
    public SwipeRefreshLayout f45166Q;

    /* JADX INFO: renamed from: T */
    public ProgressBar f45167T;

    /* JADX INFO: renamed from: U */
    public FastScroller f45168U;

    /* JADX INFO: renamed from: V */
    public C8237d f45169V;

    /* JADX INFO: renamed from: W */
    public C18888c f45170W;

    /* JADX INFO: renamed from: X */
    public C12746e0 f45171X;

    /* JADX INFO: renamed from: Y */
    public LibraryShowsDetailViewModel f45172Y;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryShowsDetailFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12722a implements SwipeRefreshLayout.InterfaceC9513f {
        public C12722a() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC9513f
        /* JADX INFO: renamed from: a */
        public final void mo2680a() {
            LibraryShowsDetailFragment libraryShowsDetailFragment = LibraryShowsDetailFragment.this;
            if (!libraryShowsDetailFragment.canLoadContent()) {
                libraryShowsDetailFragment.f45166Q.setRefreshing(false);
                return;
            }
            libraryShowsDetailFragment.f45172Y.updateRefreshLoader(0);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, new C1509E(this, 5), new C2190J(this, 3));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.LibraryShowsDetailFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12723b extends C22245W2 {
        @Override // p829q8.C22245W2, p829q8.InterfaceC22696w0
        /* JADX INFO: renamed from: a */
        public final void mo16523a(int i10, View view, CollectionItemView collectionItemView) {
            if (i10 == 0) {
                view.setVisibility(8);
            }
            super.mo16523a(i10, view, collectionItemView);
        }
    }

    /* JADX INFO: renamed from: B1 */
    public final C8237d m16522B1(int i10, C12175x c12175x, C12723b c12723b) {
        this.f45169V = null;
        if (getActivity() != null) {
            C8237d c8237d = new C8237d(getContext(), null, c12175x, null);
            this.f45169V = c8237d;
            if (c12723b != null) {
                c8237d.f28611l = c12723b;
            }
            this.f45170W = new C18888c(getContext(), null, null, null);
            Bundle arguments = getArguments();
            if (arguments != null && arguments.containsKey("intent_key_add_item_to_playlist")) {
                this.f45170W.f42890d = (CollectionItemView) getArguments().getSerializable("intent_key_add_item_to_playlist");
            }
            C18888c c18888c = this.f45170W;
            c18888c.f60649V = i10;
            c18888c.f60653Z = isDownloadedMusicMode();
            this.f45169V.m10771z(this.f45170W);
            this.f45169V.f28612m = this.impressionLogger;
            int i11 = this.f45165M;
            if (i11 > 0) {
                this.f45164L.m13491q0(i11);
            }
        }
        return this.f45169V;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void loadData() {
        this.f45172Y.loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        if (addToLibrarySuccessMLEvent.f3295c == this.f45172Y.getContentType()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C9167f0 store = getViewModelStore();
        C9165e0.c factory = getDefaultViewModelProviderFactory();
        AbstractC23015a defaultViewModelCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(factory, "factory");
        C23411d c23411dM480b = C0230b.m480b(defaultViewModelCreationExtras, "defaultCreationExtras", store, factory, defaultViewModelCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(LibraryShowsDetailViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f45172Y = (LibraryShowsDetailViewModel) c23411dM480b.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f45172Y.setContentType(getArguments().getInt("content_type", 0));
        int contentType = this.f45172Y.getContentType();
        if (contentType == 30) {
            LibrarySections librarySections = LibrarySections.SHOWS;
            this.f45235y.setDetailTypeSection(librarySections);
            this.f45172Y.setDetailTypeSection(librarySections);
        } else {
            if (contentType != 33) {
                return;
            }
            LibrarySections librarySections2 = LibrarySections.SHOWS;
            this.f45235y.setDetailTypeSection(librarySections2);
            this.f45172Y.setDetailTypeSection(librarySections2);
        }
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        setRetainInstance(true);
        return layoutInflater.inflate(R.layout.show_library_detail_page, viewGroup, false);
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        if (removeFromLibrarySuccessMLEvent.f3295c == this.f45172Y.getContentType()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent) {
        if (isDownloadedMusicMode() && removeOfflineAvailableSuccessMLEvent.f3295c == this.f45172Y.getContentType()) {
            loadData();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        this.f45172Y.onStart();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        RecyclerView recyclerView = this.f45164L;
        if (recyclerView != null) {
            RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                View viewM13403h1 = linearLayoutManager.m13403h1(0, linearLayoutManager.m13579J(), true, false);
                this.f45165M = viewM13403h1 == null ? -1 : RecyclerView.AbstractC9413n.m13566V(viewM13403h1);
            }
        }
        super.onStop();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        Context contextM15193a;
        this.f45164L = (RecyclerView) view.findViewById(R.id.library_details_list);
        this.f45166Q = (SwipeRefreshLayout) view.findViewById(R.id.library_refresh_layout);
        if (isDownloadedMusicMode()) {
            this.f45166Q.setEnabled(false);
        } else {
            this.f45166Q.setOnRefreshListener(new C12722a());
        }
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.library_progress_bar);
        this.f45167T = progressBar;
        progressBar.getProgressDrawable().setColorFilter(getResources().getColor(R.color.color_primary_pressed), PorterDuff.Mode.SRC_IN);
        this.f45168U = (FastScroller) view.findViewById(R.id.fastscroller);
        this.f46620h = (LinearLayout) view.findViewById(R.id.error_layout);
        this.f45168U.setRecyclerView(this.f45164L);
        FastScroller fastScroller = this.f45168U;
        FastScroller.C12572d c12572d = new FastScroller.C12572d(this.f45164L, fastScroller);
        if (fastScroller.getHeight() != 0) {
            c12572d.f44884c = fastScroller.getHeight();
        }
        fastScroller.setScrollListener(c12572d);
        int contentType = this.f45172Y.getContentType();
        if (contentType == 30) {
            int contentType2 = this.f45172Y.getContentType();
            if (this.f45164L.getLayoutManager() == null) {
                RecyclerView recyclerView = this.f45164L;
                getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager(1));
            }
            C19130b c19130b = new C19130b();
            C12723b c12723b = new C12723b();
            while (this.f45164L.getItemDecorationCount() != 0) {
                this.f45164L.m13479j0();
            }
            if (contentType2 == 30) {
                RecyclerView recyclerView2 = this.f45164L;
                float dimension = getResources().getDimension(R.dimen.default_padding);
                Context context = getContext();
                C7049b c7049b = new C7049b(dimension, context);
                c7049b.f23819a.setColor(context.getColor(R.color.translucent_separator_color));
                recyclerView2.m13472g(c7049b);
            }
            m16522B1(contentType2, c19130b, c12723b);
        } else if (contentType == 33) {
            int contentType3 = this.f45172Y.getContentType();
            getContext();
            GridLayoutManager gridLayoutManager = new GridLayoutManager((contentType3 == 33 && C15557f1.m19406j(getContext())) ? C15557f1.m19401e(getContext()) : 2);
            C8237d c8237dM16522B1 = m16522B1(contentType3, new C19129a(), null);
            this.f45164L.setLayoutManager(gridLayoutManager);
            while (this.f45164L.getItemDecorationCount() != 0) {
                this.f45164L.m13479j0();
            }
            RecyclerView recyclerView3 = this.f45164L;
            if (getContext() != null) {
                contextM15193a = getContext();
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                contextM15193a = AppleMusicApplication.C10541a.m15193a();
            }
            recyclerView3.m13472g(new C11501F0(getContext(), C15557f1.m19401e(contextM15193a)));
            if (c8237dM16522B1 != null) {
                int contentType4 = this.f45172Y.getContentType();
                C12746e0 c12746e0 = new C12746e0(this, getContext(), getString(R.string.seasons), contentType4);
                this.f45171X = c12746e0;
                c12746e0.f60649V = contentType4;
                c8237dM16522B1.m10771z(c12746e0);
            }
        }
        this.f45164L.setAdapter(this.f45169V);
        this.f45172Y.setDownloadedMusicMode(isDownloadedMusicMode());
        C11934a.m16094a(this.f45164L, getViewLifecycleOwner(), getFloatingElementsViewModel().getContainerBottomGradientOverlayColor());
        this.f45172Y.getIsErrorLayoutVisibleLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.2
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryShowsDetailFragment libraryShowsDetailFragment = LibraryShowsDetailFragment.this;
                int i10 = LibraryShowsDetailFragment.f45163Z;
                libraryShowsDetailFragment.f46620h.setVisibility(bool.booleanValue() ? 0 : 8);
                if (bool.booleanValue()) {
                    LibraryShowsDetailFragment.this.m16889v1();
                }
            }
        });
        this.f45172Y.getIsFastScrollerEnabled().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.3
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                if (bool.booleanValue() && LibraryShowsDetailFragment.this.f45168U.getScrollListener() != null) {
                    LibraryShowsDetailFragment libraryShowsDetailFragment = LibraryShowsDetailFragment.this;
                    FastScroller fastScroller2 = libraryShowsDetailFragment.f45168U;
                    fastScroller2.f44877x = false;
                    libraryShowsDetailFragment.f45164L.m13478j(fastScroller2.getScrollListener());
                    return;
                }
                LibraryShowsDetailFragment libraryShowsDetailFragment2 = LibraryShowsDetailFragment.this;
                libraryShowsDetailFragment2.f45168U.f44877x = true;
                ArrayList arrayList = libraryShowsDetailFragment2.f45164L.f33649M0;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
        });
        this.f45172Y.getIsRefreshLibraryProgressBarVisible().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.4
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryShowsDetailFragment.this.f45167T.setVisibility(bool.booleanValue() ? 0 : 8);
            }
        });
        this.f45172Y.getRefreshLayoutRefreshing().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.5
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                LibraryShowsDetailFragment.this.f45166Q.setRefreshing(bool.booleanValue());
            }
        });
        this.f45172Y.getLibraryProgressBarProgress().observe(getViewLifecycleOwner(), new InterfaceC9141K<Integer>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.6
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Integer num) {
                LibraryShowsDetailFragment.this.f45167T.setProgress(num.intValue());
            }
        });
        this.f45172Y.getDataSourceMutableLiveData().observe(getViewLifecycleOwner(), new InterfaceC9141K<C18423b>() { // from class: com.apple.android.music.library.fragments.LibraryShowsDetailFragment.7
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C18423b c18423b) {
                LibraryShowsDetailFragment.this.f45170W.m25112A0(c18423b);
                LibraryShowsDetailFragment.this.f45169V.mo10766A(c18423b);
                C12746e0 c12746e1 = LibraryShowsDetailFragment.this.f45171X;
                if (c12746e1 != null) {
                    c12746e1.m25112A0(c18423b);
                }
                LibraryShowsDetailFragment.this.f45169V.m13533g();
            }
        });
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0
    /* JADX INFO: renamed from: w1 */
    public final Class<LibraryShowsDetailViewModel> mo16492w1() {
        return LibraryShowsDetailViewModel.class;
    }

    @Override // com.apple.android.music.library.fragments.AbstractC12750g0
    /* JADX INFO: renamed from: x1 */
    public final void mo16493x1() {
        loadData();
    }
}
