package com.apple.android.music.library2;

import ai.C8535l;
import ai.C8543t;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10056H;
import bi.C10085x;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11422B;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.actionsheet.C11658b0;
import com.apple.android.music.common.banner.ActionBannerViewModel;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.mli.MLIViewModel;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import com.google.android.material.tabs.C17681c;
import com.google.android.material.tabs.TabLayout;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p087E.C0911a;
import p116F7.C1331n;
import p116F7.C1339v;
import p118F9.C1369o;
import p174I3.C2191K;
import p178I7.C2315b;
import p195J3.C2460I;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p298O4.C4347D;
import p298O4.C4388u;
import p343Q7.C4746e;
import p347Qb.C4777a;
import p377S.C5516B0;
import p424U5.C6630N;
import p603dc.C18088c;
import p712ja.C19412Y;
import p735kc.C19913a;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC21993H4;
import p865s3.AbstractC23015a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/library2/LibraryTabbedContentFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/library2/J;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryTabbedContentFragment extends BaseActivityFragment implements InterfaceC12784J {

    /* JADX INFO: renamed from: W */
    public static final /* synthetic */ int f45366W = 0;

    /* JADX INFO: renamed from: H */
    public C12875y f45367H;

    /* JADX INFO: renamed from: L */
    public C4059J0 f45368L;

    /* JADX INFO: renamed from: M */
    public C4059J0 f45369M;

    /* JADX INFO: renamed from: Q */
    public C4059J0 f45370Q;

    /* JADX INFO: renamed from: T */
    public final C11422B f45371T;

    /* JADX INFO: renamed from: U */
    public int f45372U;

    /* JADX INFO: renamed from: V */
    public final C8543t f45373V;

    /* JADX INFO: renamed from: a */
    public InterfaceC4124r0 f45374a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4124r0 f45375b;

    /* JADX INFO: renamed from: c */
    public InterfaceC4124r0 f45376c;

    /* JADX INFO: renamed from: d */
    public UpdateLibraryEvent f45377d;

    /* JADX INFO: renamed from: e */
    public boolean f45378e;

    /* JADX INFO: renamed from: f */
    public AbstractC21993H4 f45379f;

    /* JADX INFO: renamed from: g */
    public C12782H f45380g;

    /* JADX INFO: renamed from: h */
    public C17681c f45381h;

    /* JADX INFO: renamed from: j */
    public final C9163d0 f45382j;

    /* JADX INFO: renamed from: k */
    public final C9163d0 f45383k;

    /* JADX INFO: renamed from: l */
    public final C9163d0 f45384l;

    /* JADX INFO: renamed from: x */
    public C11658b0 f45385x;

    /* JADX INFO: renamed from: y */
    public C12874x f45386y;

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C12808a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45387a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f45388b;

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
            f45387a = iArr;
            int[] iArr2 = new int[C4746e.a.values().length];
            try {
                iArr2[C4746e.a.MLI_INITIATE_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[C4746e.a.MLI_PROGRESS_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[C4746e.a.MLI_CONNECTIVITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C4746e.a.MLI_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f45388b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12809b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12809b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12810c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12810c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12811d extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12811d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12812e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12812e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12813f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12813f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12814g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12814g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12815h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12815h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12816i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12816i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryTabbedContentFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12817j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12817j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = LibraryTabbedContentFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public LibraryTabbedContentFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f45382j = C9009a0.m12306a(this, c19966h.mo26494b(ActivityViewModel.class), new C12809b(), new C12810c(), new C12811d());
        this.f45383k = C9009a0.m12306a(this, c19966h.mo26494b(ActionBannerViewModel.class), new C12812e(), new C12813f(), new C12814g());
        this.f45384l = C9009a0.m12306a(this, c19966h.mo26494b(MLIViewModel.class), new C12815h(), new C12816i(), new C12817j());
        this.f45371T = new C11422B();
        this.f45372U = -1;
        this.f45373V = C8535l.m11031b(new C1339v(this, 3));
    }

    /* JADX INFO: renamed from: r1 */
    public static boolean m16632r1(LibraryTabbedContentFragment libraryTabbedContentFragment, MenuItem menuItem) {
        C19981l.m26525g(menuItem, "menuItem");
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: renamed from: s1 */
    public static boolean m16633s1(LibraryTabbedContentFragment libraryTabbedContentFragment) {
        return super.onBackPressed();
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: F */
    public final void mo16542F() {
        InterfaceC4124r0 interfaceC4124r0 = this.f45375b;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars.");
        }
        setToolbarCollapseViewVisible(true);
        initializeToolbarCollapseViewVisible(m16634t1());
        AbstractC21993H4 abstractC21993H4 = this.f45379f;
        if (abstractC21993H4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        TabLayout slidingTabs = abstractC21993H4.f71793b0;
        C19981l.m26524f(slidingTabs, "slidingTabs");
        slidingTabs.setVisibility(getLibraryViewModel().getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES ? 0 : 8);
        removeErrorPage();
        m16635u1();
        if (this.f45368L == null) {
            showLoader(true);
            C4059J0 c4059j0 = this.f45368L;
            if (c4059j0 != null) {
                c4059j0.mo6132a(new CancellationException("Reloading Library content; cancel the previous wait task"));
            }
            InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            C4059J0 c4059j0M6221c = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12775A(2, null), 3);
            c4059j0M6221c.mo6129G(new C6630N(this, 5));
            this.f45368L = c4059j0M6221c;
            if (C0001b.m7g()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7054h()) {
                    m16583l(true);
                    C11658b0 c11658b0 = this.f45385x;
                    if (c11658b0 != null) {
                        getLibraryViewModel().getHeadersLiveResult().observe(getViewLifecycleOwner(), c11658b0);
                    } else {
                        showLoader(false);
                    }
                    C12874x c12874x = this.f45386y;
                    if (c12874x != null) {
                        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), c12874x);
                    }
                    C12875y c12875y = this.f45367H;
                    if (c12875y != null) {
                        ((ActionBannerViewModel) this.f45383k.getValue()).getActionBannerLiveResult().observe(getViewLifecycleOwner(), c12875y);
                    }
                }
            }
        }
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: H0, reason: from getter */
    public final InterfaceC4124r0 getF45346j() {
        return this.f45376c;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: I, reason: from getter */
    public final UpdateLibraryEvent getF45347k() {
        return this.f45377d;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: P0 */
    public final void mo16554P0(InterfaceC4124r0 interfaceC4124r0) {
        this.f45375b = interfaceC4124r0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: Q */
    public final void mo16555Q(InterfaceC4124r0 interfaceC4124r0) {
        this.f45374a = interfaceC4124r0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: Q0 */
    public final void mo16556Q0() {
        this.f45378e = true;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: R0 */
    public final void mo16557R0(C4059J0 c4059j0) {
        this.f45369M = c4059j0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: S */
    public final void mo16558S(UpdateLibraryEvent updateLibraryEvent) {
        this.f45377d = updateLibraryEvent;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: V */
    public final boolean mo16563V() {
        AbstractC21993H4 abstractC21993H4 = this.f45379f;
        if (abstractC21993H4 != null) {
            return abstractC21993H4.f71792a0.getAdapter() == this.f45380g && getLibraryViewModel().getHeadersLiveResult().hasActiveObservers();
        }
        C19981l.m26531m("binding");
        throw null;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: W */
    public final void mo16565W(InterfaceC4124r0 interfaceC4124r0) {
        this.f45376c = interfaceC4124r0;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: b0 */
    public final String mo16572b0() {
        return "LibraryTabbedContentFragment";
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: e0 */
    public final Loader mo16576e0() {
        AbstractC21993H4 abstractC21993H4 = this.f45379f;
        if (abstractC21993H4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        Loader initImportProgressLoader = abstractC21993H4.f71790Y;
        C19981l.m26524f(initImportProgressLoader, "initImportProgressLoader");
        return initImportProgressLoader;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        C4777a.f15977a.getClass();
        if (!C4777a.m7056j()) {
            return C10056H.m14323r(new Pair("name", "upsell"));
        }
        if (((ActionBannerViewModel) this.f45383k.getValue()).getActionBannerLiveResult().getValue() != null) {
            return C10056H.m14323r(new Pair("referralStatus", ((MLIViewModel) this.f45384l.getValue()).getProgressStatus().m16965a()));
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return "LibraryMenuSelection";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Library";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || ((C10503a) mediaLibraryM15114d0).m15123e0()) {
            return R.menu.app_bar_main;
        }
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return ((MLIViewModel) this.f45384l.getValue()).getMetricsRefUrl();
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: k */
    public final void mo16582k(String str, String str2, String str3, boolean z10) {
        C12782H c12782h = this.f45380g;
        int size = c12782h != null ? c12782h.f45285l.size() : 0;
        if (mo16563V() && size > 0 && getLibraryViewModel().getLibraryRefreshingState().getValue().booleanValue()) {
            getLibraryViewModel().updatePullToRefreshState(false);
        } else {
            super.mo16582k(str, str2, str3, z10);
        }
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: m, reason: from getter */
    public final InterfaceC4124r0 getF45345h() {
        return this.f45375b;
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: n */
    public final void mo16585n(UpdateLibraryEvent event) {
        C19981l.m26525g(event, "event");
        super.showLoader(true);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d != null) {
            if (interfaceC15617d != null) {
                interfaceC15617d.observeEvent(54, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library2.LibraryTabbedContentFragment.observeChangesForNavigationFragment.1
                    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                    public void onUpdate(Object payload) {
                        if (LibraryTabbedContentFragment.this.getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                            LibraryViewModel.commitChangesToLibrarySections$default(LibraryTabbedContentFragment.this.getLibraryViewModel(), null, 1, null);
                            LibraryTabbedContentFragment.this.m16577f();
                        }
                    }
                });
            }
            InterfaceC15617d interfaceC15617d2 = this.observeChangesFromActivity;
            if (interfaceC15617d2 != null) {
                interfaceC15617d2.observeEvent(53, new BasePropertiesChangeViewModelObserver<Boolean>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library2.LibraryTabbedContentFragment.observeChangesForNavigationFragment.2
                    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                    public void onUpdate(Boolean isChecked) {
                        LibraryTabbedContentFragment libraryTabbedContentFragment = LibraryTabbedContentFragment.this;
                        int i10 = LibraryTabbedContentFragment.f45366W;
                        if (libraryTabbedContentFragment.getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
                            if (C19981l.m26521c(isChecked, Boolean.TRUE) && !LibraryTabbedContentFragment.this.isDownloadedMusicMode()) {
                                LibraryTabbedContentFragment.this.setDownloadedMusicMode(true);
                            } else if (C19981l.m26521c(isChecked, Boolean.FALSE) && LibraryTabbedContentFragment.this.isDownloadedMusicMode()) {
                                LibraryTabbedContentFragment.this.setDownloadedMusicMode(false);
                            }
                        }
                    }
                });
            }
            InterfaceC15617d interfaceC15617d3 = this.observeChangesFromActivity;
            if (interfaceC15617d3 != null) {
                interfaceC15617d3.observeEvent(79, new BasePropertiesChangeViewModelObserver<Object>(getViewLifecycleOwner()) { // from class: com.apple.android.music.library2.LibraryTabbedContentFragment.observeChangesForNavigationFragment.3
                    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                    public void onUpdate(Object payload) {
                        Boolean boolValueOf;
                        Bundle arguments = LibraryTabbedContentFragment.this.getArguments();
                        if (arguments != null) {
                            InterfaceC12784J.a aVar = InterfaceC12784J.f45292t;
                            aVar.getClass();
                            String str = InterfaceC12784J.a.f45294b;
                            if (arguments.getBoolean(str)) {
                                Bundle arguments2 = LibraryTabbedContentFragment.this.getArguments();
                                if (arguments2 != null) {
                                    aVar.getClass();
                                    arguments2.remove(str);
                                }
                                Bundle arguments3 = LibraryTabbedContentFragment.this.getArguments();
                                if (arguments3 != null) {
                                    aVar.getClass();
                                    boolValueOf = Boolean.valueOf(arguments3.getBoolean(InterfaceC12784J.a.f45295c));
                                } else {
                                    boolValueOf = null;
                                }
                                int i10 = LibraryTabbedContentFragment.f45366W;
                                if (C19981l.m26521c(boolValueOf, Boolean.TRUE)) {
                                    LibraryTabbedContentFragment.this.setDownloadedMusicMode(true);
                                    C19412Y.m25751u(true);
                                } else {
                                    LibraryTabbedContentFragment.this.setDownloadedMusicMode(false);
                                    C19412Y.m25751u(false);
                                }
                                LibraryTabbedContentFragment libraryTabbedContentFragment = LibraryTabbedContentFragment.this;
                                libraryTabbedContentFragment.initializeToolbarCollapseViewVisible(libraryTabbedContentFragment.m16634t1());
                            }
                        }
                    }
                });
            }
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        return m16587o0(new C4388u(this, 4));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        LibraryViewModel libraryViewModel = getLibraryViewModel();
        C9163d0 c9163d0 = this.f45382j;
        libraryViewModel.init((ActivityViewModel) c9163d0.getValue(), (ActivityViewModel) c9163d0.getValue());
        this.f45385x = new C11658b0(this, 1);
        int i10 = 0;
        this.f45386y = new C12874x(this, i10);
        this.f45367H = new C12875y(this, i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("library");
        AbstractC21993H4 abstractC21993H4 = (AbstractC21993H4) C8878g.m11715d(inflater, R.layout.fragment_library_tabbed, viewGroup, false, C8878g.f31039b);
        abstractC21993H4.mo11685g0(getViewLifecycleOwner());
        abstractC21993H4.mo28644o0(getMainViewModel().getLiveStatusBarHeight());
        this.f45379f = abstractC21993H4;
        C19981l.m26524f(getParentFragmentManager(), "getParentFragmentManager(...)");
        List<LibrarySections> value = getLibraryViewModel().getHeadersLiveResult().getValue();
        if (value == null) {
            value = C10085x.f36819a;
        }
        AbstractC21993H4 abstractC21993H5 = this.f45379f;
        if (abstractC21993H5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        C12782H c12782h = new C12782H(this, value);
        this.f45380g = c12782h;
        abstractC21993H5.f71792a0.setAdapter(c12782h);
        AbstractC21993H4 abstractC21993H6 = this.f45379f;
        if (abstractC21993H6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        C17681c c17681c = new C17681c(abstractC21993H6.f71793b0, abstractC21993H6.f71792a0, false, new C2191K(this));
        c17681c.m22534a();
        this.f45381h = c17681c;
        mo16576e0().setLoaderSize(C15557f1.m19403g().widthPixels / 2);
        if (C10503a.m15114d0() == null) {
            m16573b1(new C1331n(this, 5));
        } else {
            if (C1369o.m2323t()) {
                mo16542F();
            } else {
                m16570Z0();
            }
            m16593u();
        }
        MutableLiveData mutableLiveData = StoreListener.f52559i;
        if (mutableLiveData != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new InterfaceC9141K<C2315b>() { // from class: com.apple.android.music.library2.LibraryTabbedContentFragment$setupListeners$2
                @Override // androidx.lifecycle.InterfaceC9141K
                public void onChanged(C2315b e10) {
                    if (e10 != null) {
                        LibraryTabbedContentFragment libraryTabbedContentFragment = this.this$0;
                        int i10 = LibraryTabbedContentFragment.f45366W;
                        libraryTabbedContentFragment.onSubscriptionStatusUpdateEvent(e10);
                    }
                }
            });
        }
        this.f45371T.m15741b(new C5516B0(this, 4));
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f45370Q = C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12776B(this, null), 3);
        AbstractC21993H4 abstractC21993H7 = this.f45379f;
        if (abstractC21993H7 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21993H7.f71793b0.m22504a(new C12777C(this));
        AbstractC21993H4 abstractC21993H8 = this.f45379f;
        if (abstractC21993H8 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        this.f45372U = abstractC21993H8.f71793b0.getSelectedTabPosition();
        AbstractC21993H4 abstractC21993H9 = this.f45379f;
        if (abstractC21993H9 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        View view = abstractC21993H9.f31017d;
        C19981l.m26524f(view, "getRoot(...)");
        return view;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        if (getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            LibraryViewModel.commitChangesToLibrarySections$default(getLibraryViewModel(), null, 1, null);
        }
        this.f45371T.m15740a();
        AbstractC21993H4 abstractC21993H4 = this.f45379f;
        if (abstractC21993H4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21993H4.f71792a0.setAdapter(null);
        this.f45380g = null;
        C17681c c17681c = this.f45381h;
        if (c17681c != null) {
            c17681c.m22535b();
        }
        this.f45381h = null;
        InterfaceC4124r0 interfaceC4124r0 = this.f45374a;
        if (interfaceC4124r0 != null) {
            C2460I.m3873a(interfaceC4124r0, "fragment view destroyed");
        }
        this.f45374a = null;
        InterfaceC4124r0 interfaceC4124r1 = this.f45375b;
        if (interfaceC4124r1 != null) {
            C2460I.m3873a(interfaceC4124r1, "fragment view destroyed");
        }
        this.f45375b = null;
        InterfaceC4124r0 interfaceC4124r2 = this.f45376c;
        if (interfaceC4124r2 != null) {
            C2460I.m3873a(interfaceC4124r2, "fragment view destroyed");
        }
        this.f45376c = null;
        C4059J0 c4059j0 = this.f45369M;
        if (c4059j0 != null) {
            c4059j0.mo6280Q(new CancellationException("fragment view destroyed"));
        }
        this.f45369M = null;
        C4059J0 c4059j1 = this.f45370Q;
        if (c4059j1 != null) {
            c4059j1.mo6280Q(new CancellationException("fragment view destroyed"));
        }
        this.f45370Q = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            return;
        }
        C19981l.m26524f(getParentFragmentManager(), "getParentFragmentManager(...)");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        return m16586n0(item, new C4347D(this, 6));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        mo16558S(null);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        if (e10.m3646c() && e10.m3644a()) {
            reload();
        } else if (e10.m3647d() || !e10.m3644a()) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        reload();
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: p0, reason: from getter */
    public final InterfaceC4124r0 getF45344g() {
        return this.f45374a;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void refreshViews() {
        if (this.f45378e) {
            this.f45378e = false;
            C18088c.m24077d("LF_NetworkEvent", "recoverLibraryFromStateError: ", true);
            m16540B0();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                m16635u1();
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null) {
                    MediaLibrary.MediaLibraryState mediaLibraryState = ((C10503a) mediaLibraryM15114d0).f38372h;
                    C19981l.m26524f(mediaLibraryState, "state(...)");
                    if (m16547I0(mediaLibraryState)) {
                        return;
                    }
                    showLoader(true);
                    return;
                }
                return;
            }
        }
        AbstractC21993H4 abstractC21993H4 = this.f45379f;
        if (abstractC21993H4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        TabLayout slidingTabs = abstractC21993H4.f71793b0;
        C19981l.m26524f(slidingTabs, "slidingTabs");
        slidingTabs.setVisibility(8);
        removeErrorPage();
        AbstractC21993H4 abstractC21993H5 = this.f45379f;
        if (abstractC21993H5 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        if (abstractC21993H5.f71792a0.getAdapter() instanceof C12849V) {
            return;
        }
        AbstractC21993H4 abstractC21993H6 = this.f45379f;
        if (abstractC21993H6 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        abstractC21993H6.f71792a0.setAdapter(new C12849V(this));
        setToolbarCollapseViewVisible(false);
        mo16579g0();
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showLoader(boolean z10) {
        if (z10) {
            AbstractC21993H4 abstractC21993H4 = this.f45379f;
            if (abstractC21993H4 == null) {
                C19981l.m26531m("binding");
                throw null;
            }
            RecyclerView.AbstractC9405f adapter = abstractC21993H4.f71792a0.getAdapter();
            if (adapter != null && adapter.mo8627d() > 0) {
                return;
            }
        } else {
            C4059J0 c4059j0 = this.f45368L;
            if (c4059j0 != null) {
                c4059j0.mo6280Q(new CancellationException("Loader is explicitly dismissed; cancel the Library page content wait task."));
            }
        }
        super.showLoader(z10);
    }

    /* JADX INFO: renamed from: t1 */
    public final C19913a m16634t1() {
        C19913a c19913a = new C19913a();
        c19913a.f64425a = m16560T(isAddMusicToPlaylistMode(), isDownloadedMusicMode());
        c19913a.f64429e = true;
        c19913a.f64430f = isDownloadedMusicMode();
        C4777a.f15977a.getClass();
        if (C4777a.m7054h()) {
            c19913a.f64425a = getString(R.string.setting_library);
            c19913a.f64426b = getString(R.string.offline_filter_switch_text);
            c19913a.f64427c = true;
        }
        if (!C4777a.m7054h() || !C1369o.m2323t()) {
            c19913a.f64427c = false;
            c19913a.f64429e = false;
        } else if (getLibraryViewModel().getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            c19913a.f64431g = C15557f1.m19400d(requireContext());
            c19913a.f64426b = getString(R.string.library_edit_done);
            c19913a.f64427c = true;
            c19913a.f64429e = false;
            c19913a.f64428d = requireContext().getColor(R.color.color_primary);
        } else {
            c19913a.f64431g = C15557f1.m19400d(requireContext());
            c19913a.f64427c = true;
            c19913a.f64429e = true;
            c19913a.f64428d = requireContext().getColor(R.color.system_gray);
            c19913a.f64430f = C19412Y.m25738f();
        }
        isAddMusicToPlaylistMode();
        return c19913a;
    }

    /* JADX INFO: renamed from: u1 */
    public final void m16635u1() {
        AbstractC21993H4 abstractC21993H4 = this.f45379f;
        if (abstractC21993H4 == null) {
            C19981l.m26531m("binding");
            throw null;
        }
        if (abstractC21993H4.f71792a0.getAdapter() instanceof C12849V) {
            AbstractC21993H4 abstractC21993H5 = this.f45379f;
            if (abstractC21993H5 != null) {
                abstractC21993H5.f71792a0.setAdapter(this.f45380g);
            } else {
                C19981l.m26531m("binding");
                throw null;
            }
        }
    }

    @Override // com.apple.android.music.library2.InterfaceC12784J
    /* JADX INFO: renamed from: y */
    public final InterfaceC4124r0 mo16596y() {
        return this.f45369M;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return this;
    }
}
