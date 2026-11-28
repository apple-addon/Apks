package com.apple.android.music.library.fragments;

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
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.medialibrary.BaseLibraryChildrenFragment;
import com.apple.android.music.medialibrary.C13324a;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.appbar.AppBarLayout;
import p000A.C0001b;
import p017Ah.C0135a;
import p083Dh.InterfaceC0871c;
import p1000zh.AbstractC25927m;
import p105Eh.EnumC1101b;
import p118F9.C1369o;
import p134G4.C1524f;
import p167Hh.C1973f;
import p524Z6.C8237d;
import p638f9.C18424c;
import p691i9.C19129a;
import p979yh.C25431a;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C12735Y extends BaseLibraryChildrenFragment {

    /* JADX INFO: renamed from: Z */
    public static final /* synthetic */ int f45191Z = 0;

    /* JADX INFO: renamed from: H */
    public RecyclerView f45192H;

    /* JADX INFO: renamed from: L */
    public SwipeRefreshLayout f45193L;

    /* JADX INFO: renamed from: M */
    public LibraryQueryHelper f45194M;

    /* JADX INFO: renamed from: T */
    public C18424c f45196T;

    /* JADX INFO: renamed from: U */
    public C12740b0 f45197U;

    /* JADX INFO: renamed from: W */
    public C1973f f45199W;

    /* JADX INFO: renamed from: x */
    public String f45202x;

    /* JADX INFO: renamed from: y */
    public int f45203y;

    /* JADX INFO: renamed from: Q */
    public boolean f45195Q = false;

    /* JADX INFO: renamed from: V */
    public final int f45198V = -1;

    /* JADX INFO: renamed from: X */
    public C0135a f45200X = new C0135a();

    /* JADX INFO: renamed from: Y */
    public C12736Z f45201Y = null;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0871c<AbstractC10525l, AbstractC10525l, Boolean> {
        public a() {
        }

        @Override // p083Dh.InterfaceC0871c
        public final Boolean apply(AbstractC10525l abstractC10525l, AbstractC10525l abstractC10525l2) throws Throwable {
            AbstractC10525l abstractC10525l3 = abstractC10525l;
            AbstractC10525l abstractC10525l4 = abstractC10525l2;
            C12735Y c12735y = C12735Y.this;
            c12735y.f45195Q = false;
            AbstractC10525l[] abstractC10525lArr = {abstractC10525l3, abstractC10525l4};
            if (c12735y.isAdded()) {
                c12735y.getContext();
                c12735y.f45201Y = new C12736Z(c12735y.m16524w1());
                C19129a c19129a = new C19129a();
                c19129a.f61301c = R.layout.header_section_a_library;
                C8237d c8237d = (C8237d) c12735y.f45192H.getAdapter();
                if (c8237d == null) {
                    c12735y.f45196T = new C18424c(c12735y.getContext(), false, (String) null, 33, abstractC10525lArr);
                    if (c12735y.getActivity() != null) {
                        C8237d c8237d2 = new C8237d(c12735y.getContext(), c12735y.f45196T, c19129a, null);
                        for (int i10 = 0; i10 < 2; i10++) {
                            abstractC10525lArr[i10].addObserver(new C13324a());
                        }
                        c12735y.f45192H.setAdapter(c8237d2);
                        int i11 = c12735y.f45198V;
                        if (i11 > 0) {
                            c12735y.f45192H.m13491q0(i11);
                        }
                        c8237d = c8237d2;
                    } else {
                        c8237d = null;
                    }
                    c12735y.f45201Y.f33564n0 = new C12738a0(c12735y);
                    c12735y.f45192H.setLayoutManager(c12735y.f45201Y);
                    while (c12735y.f45192H.getItemDecorationCount() != 0) {
                        c12735y.f45192H.m13479j0();
                    }
                    c12735y.f45192H.m13472g(new C11501F0(c12735y.getContext(), C15557f1.m19401e(c12735y.getContext())));
                    c12735y.f45197U = new C12740b0(c12735y, c12735y.getContext(), c12735y.f45196T, c12735y.getString(R.string.seasons));
                    if (c12735y.getArguments().containsKey("intent_key_add_item_to_playlist")) {
                        c12735y.f45197U.f42890d = (CollectionItemView) c12735y.getActivity().getIntent().getSerializableExtra("intent_key_add_item_to_playlist");
                    }
                    c8237d.m10771z(c12735y.f45197U);
                    c12735y.f45192H.setAdapter(c8237d);
                } else {
                    C18424c c18424c = new C18424c(c12735y.getContext(), false, (String) null, 33, abstractC10525lArr);
                    c12735y.f45196T = c18424c;
                    c12735y.f45197U.m25112A0(c18424c);
                    c8237d.mo10766A(c12735y.f45196T);
                    c8237d.m13533g();
                }
                c8237d.f28612m = c12735y.impressionLogger;
                c12735y.f45197U.f60653Z = c12735y.isDownloadedMusicMode();
                c8237d.m10771z(new C12740b0(c12735y, c12735y.getContext(), c12735y.f45196T, c12735y.getString(R.string.seasons)));
            }
            if (abstractC10525l3.getItemCount() == 0 && abstractC10525l4.getItemCount() == 0) {
                c12735y.f46620h.setVisibility(0);
                if (c12735y.isDownloadedMusicMode()) {
                    ((CustomTextView) c12735y.rootView.findViewById(R.id.error_page_title)).setText(c12735y.getString(R.string.empty_downloads_error_title));
                    ((CustomTextView) c12735y.rootView.findViewById(R.id.error_page_description)).setText(c12735y.getString(R.string.empty_downloads_error_desc));
                } else {
                    ((CustomTextView) c12735y.rootView.findViewById(R.id.error_page_title)).setText(c12735y.getString(R.string.empty_library_empty_title));
                    ((CustomTextView) c12735y.rootView.findViewById(R.id.error_page_description)).setText(c12735y.getString(R.string.empty_library_empty_desc));
                }
                abstractC10525l3.release();
                abstractC10525l4.release();
                c12735y.m16889v1();
            } else {
                if (c12735y.f46620h.getVisibility() != 8) {
                    c12735y.f46620h.setVisibility(8);
                }
                if (c12735y.f45192H.getVisibility() != 0) {
                    c12735y.f45192H.setVisibility(0);
                }
            }
            return Boolean.TRUE;
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.app_bar_main;
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void loadData() {
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).mo15094r()) {
            showResponseErrorPage();
        } else {
            if (this.f45195Q) {
                return;
            }
            this.f45195Q = true;
            this.f45199W = AbstractC25927m.m32288m(this.f45194M.getLibraryShows().m32294i(C25431a.m31570a()), this.f45194M.getLibraryMovies().m32294i(C25431a.m31570a()), new a()).m32295j(new C1524f(5), new C11497D0().m15767a());
        }
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent) {
        loadData();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C15557f1.m19408l(getContext(), this.f45192H, m16524w1());
        if (this.f45192H.getLayoutManager() instanceof GridLayoutManager) {
            ((GridLayoutManager) this.f45192H.getLayoutManager()).f33564n0 = new C12738a0(this);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f45202x = arguments.getString("intent_key_library_detail_title");
            this.f45203y = arguments.getInt("num");
        }
    }

    @Override // p508Yb.AbstractC7972f, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.library_details_page_fragment, viewGroup, false);
        this.rootView = viewGroup2;
        this.f45192H = (RecyclerView) viewGroup2.findViewById(R.id.library_details_list);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) this.rootView.findViewById(R.id.library_refresh_layout);
        this.f45193L = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(new C12734X(this));
        this.f46620h = this.rootView.findViewById(R.id.error_layout);
        this.f45194M = new LibraryQueryHelper(isDownloadedMusicMode());
        if (C15557f1.m19406j(getContext())) {
            ((AppBarLayout) this.rootView.findViewById(R.id.app_bar)).setVisibility(8);
        }
        if (getArguments().getBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode()) != isDownloadedMusicMode()) {
            this.f45194M = new LibraryQueryHelper(isDownloadedMusicMode());
        }
        loadData();
        return this.rootView;
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        this.f45194M = null;
        C1973f c1973f = this.f45199W;
        if (c1973f != null) {
            EnumC1101b.m1809a(c1973f);
        }
        C0135a c0135a = this.f45200X;
        if (c0135a != null) {
            c0135a.m317d();
            this.f45200X = null;
        }
        super.onDestroy();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        C18424c c18424c = this.f45196T;
        if (c18424c != null) {
            c18424c.release();
            this.f45196T = null;
        }
        SwipeRefreshLayout swipeRefreshLayout = this.f45193L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(null);
        }
        this.f45192H = null;
        this.f45193L = null;
        this.f45197U = null;
        this.f45201Y = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.library_edit) {
            return super.onOptionsItemSelected(menuItem);
        }
        setIsShowLibrarySectionEditMode(true);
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
        if (C0001b.m7g() && !isDownloadedMusicMode() && C15557f1.m19406j(getActivity())) {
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

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (getArguments() != null && getArguments().getBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode()) != isDownloadedMusicMode()) {
            this.f45194M = new LibraryQueryHelper(isDownloadedMusicMode());
            SwipeRefreshLayout swipeRefreshLayout = this.f45193L;
            if (swipeRefreshLayout != null) {
                swipeRefreshLayout.setEnabled(!isDownloadedMusicMode());
            }
            loadData();
        }
        if (isTablet()) {
            setHasOptionsMenu(true);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("intent_key_library_downloaded_music", isDownloadedMusicMode());
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        loadData();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        this.f45200X.mo316c(C1369o.m2315l(new C12742c0(this), null).m32279j(new C1524f(5), new C11497D0().m15767a()));
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        C0135a c0135a = this.f45200X;
        if (c0135a != null) {
            c0135a.m317d();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        SwipeRefreshLayout swipeRefreshLayout = this.f45193L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(!isDownloadedMusicMode());
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        loadData();
    }

    @Override // com.apple.android.music.medialibrary.BaseLibraryChildrenFragment
    /* JADX INFO: renamed from: t1 */
    public final void mo16490t1() {
        this.f45194M = new LibraryQueryHelper(isDownloadedMusicMode());
        SwipeRefreshLayout swipeRefreshLayout = this.f45193L;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(!isDownloadedMusicMode());
        }
        loadData();
    }

    /* JADX INFO: renamed from: w1 */
    public final int m16524w1() {
        Context contextM15193a;
        if (!C15557f1.m19406j(getContext())) {
            return 2;
        }
        if (getContext() != null) {
            contextM15193a = getContext();
        } else {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        return C15557f1.m19401e(contextM15193a);
    }
}
