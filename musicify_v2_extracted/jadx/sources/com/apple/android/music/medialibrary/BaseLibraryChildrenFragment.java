package com.apple.android.music.medialibrary;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.K;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.events.NoNetworkEvent;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.search.fragments.viewpager.C4063b;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p020ai.k;
import p020ai.m;
import p468x2.E;
import p468x2.Q;
import p468x2.V;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;", "LYb/f;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseLibraryChildrenFragment extends Yb.f {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActivityViewModel f45372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BaseActivityFragmentViewModel f45373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActivityViewModel f45374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BaseActivityFragmentViewModel f45375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LibraryState f45376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f45377f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f45378g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f45379h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RelativeLayout f45380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f45381k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            View view;
            int i10;
            ViewTreeObserver viewTreeObserver;
            BaseLibraryChildrenFragment baseLibraryChildrenFragment = BaseLibraryChildrenFragment.this;
            View view2 = baseLibraryChildrenFragment.f45379h;
            if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            View view3 = baseLibraryChildrenFragment.f45379h;
            if ((view3 != null && view3.getVisibility() == 8) || baseLibraryChildrenFragment.isFragmentFinishing() || (view = baseLibraryChildrenFragment.getView()) == null) {
                return;
            }
            int height = view.getHeight();
            if (baseLibraryChildrenFragment.getActivity() instanceof MainActivity) {
                WeakHashMap<View, Q> weakHashMap = E.f82782a;
                V vA = E.e.a(view);
                int height2 = 0;
                int i11 = vA == null ? 0 : vA.f82818a.g(8).f65673d;
                Integer value = baseLibraryChildrenFragment.getMainViewModel().getLiveNavBarHeight().getValue();
                int iIntValue = value != null ? value.intValue() : 0;
                Integer value2 = baseLibraryChildrenFragment.getMainViewModel().getLiveNavTabsHeight().getValue();
                int iIntValue2 = value2 != null ? value2.intValue() : 0;
                Integer value3 = baseLibraryChildrenFragment.getMainViewModel().getLiveMiniPlayerHeight().getValue();
                int iIntValue3 = iIntValue + iIntValue2 + (value3 != null ? value3.intValue() : 0);
                View view4 = baseLibraryChildrenFragment.f45379h;
                int height3 = view4 != null ? view4.getHeight() : 0;
                int dimensionPixelSize = baseLibraryChildrenFragment.getResources().getDimensionPixelSize(R.dimen.padding_14);
                RelativeLayout relativeLayout = baseLibraryChildrenFragment.f45380j;
                if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
                    i10 = 0;
                } else {
                    RelativeLayout relativeLayout2 = baseLibraryChildrenFragment.f45380j;
                    height2 = relativeLayout2 != null ? relativeLayout2.getHeight() : 0;
                    i10 = dimensionPixelSize * 2;
                }
                int iMax = ((((height - Math.max(i11, iIntValue3)) - height3) - height2) - i10) / 2;
                view.getHeight();
                View view5 = baseLibraryChildrenFragment.f45379h;
                if (view5 != null) {
                    view5.setY(iMax);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<f0> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return BaseLibraryChildrenFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<p374s3.a> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return BaseLibraryChildrenFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<e0.c> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = BaseLibraryChildrenFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<ComponentCallbacksC2867o> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return BaseLibraryChildrenFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e f45387a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar) {
            super(0);
            this.f45387a = eVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f45387a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45388a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(k kVar) {
            super(0);
            this.f45388a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f45388a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f45389a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(k kVar) {
            super(0);
            this.f45389a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f45389a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f45391b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(k kVar) {
            super(0);
            this.f45391b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f45391b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = BaseLibraryChildrenFragment.this.getDefaultViewModelProviderFactory();
            l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public BaseLibraryChildrenFragment() {
        H h3 = G.f62970a;
        this.f45377f = a0.a(this, h3.b(ActivityViewModel.class), new b(), new c(), new d());
        k kVarA = p020ai.l.a(m.NONE, new f(new e()));
        this.f45378g = a0.a(this, h3.b(BaseActivityFragmentViewModel.class), new g(kVarA), new h(kVarA), new i(kVarA));
        this.f45381k = new a();
    }

    @Override // Yb.f
    public void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1030607226);
        interfaceC6988n.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public LibraryState getCurrentLibraryState() {
        LibraryState currentLibraryState = getLibraryViewModel().getCurrentLibraryState();
        return currentLibraryState == null ? LibraryState.NORMAL : currentLibraryState;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public int getEditPlaylistSessionTrackCount() {
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public N8.d getF26924a() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPage() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageContext() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageSearchTerm() {
        return "";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageType() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public String getOpenUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final J9.a getPlaylistSession() {
        ActivityViewModel activityViewModel = this.f45374c;
        if (activityViewModel != null) {
            return (J9.a) activityViewModel.getAttributeValue(32, J9.a.class);
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getRefApp() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public String getRefUrl() {
        return "";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void initViewModels() {
        if ((this instanceof RecentlySearchedFragment) || (this instanceof SearchViewPagerFragment) || (this instanceof Search2ResultsPagerFragment) || (this instanceof Search2ResultsPageFragment) || (this instanceof C4063b)) {
            super.initViewModels();
        }
        d0 d0Var = this.f45377f;
        this.f45372a = (ActivityViewModel) d0Var.getValue();
        this.f45374c = (ActivityViewModel) d0Var.getValue();
        this.f45375d = (BaseActivityFragmentViewModel) this.f45378g.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicToPlaylistMode() {
        if (this.f45374c == null) {
            return false;
        }
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isDownloadedMusicMode() {
        if (this.f45374c == null) {
            return false;
        }
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF48986g0() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public boolean isMetricImpressionEnabled() {
        return this instanceof LibraryDetailsPageFragment;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getIsPageReadyForMetric() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar == null) {
            return;
        }
        if (dVar != null) {
            dVar.observeEvent(45, new BasePropertiesChangeViewModelObserver<ConnectedToNetworkEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(ConnectedToNetworkEvent event) {
                    l.g(event, "event");
                    BaseLibraryChildrenFragment.this.s1();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar2 = this.observeChangesFromActivity;
        if (dVar2 != null) {
            dVar2.observeEvent(46, new BasePropertiesChangeViewModelObserver<NoNetworkEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.observeChangesForNavigationFragment.2
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(NoNetworkEvent event) {
                    l.g(event, "event");
                    BaseLibraryChildrenFragment.this.u1();
                }
            });
        }
        com.apple.android.music.viewmodel.d dVar3 = this.observeChangesFromActivity;
        if (dVar3 != null) {
            dVar3.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.observeChangesForNavigationFragment.3
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(DownloadServiceProgressAvailableEvent event) {
                    l.g(event, "event");
                    BaseLibraryChildrenFragment.this.onDownloadServiceProgressAvailableEvent(event);
                }
            });
        }
        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), new K<LibraryState>() { // from class: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.observeChangesForNavigationFragment.4
            @Override // androidx.lifecycle.K
            public void onChanged(LibraryState libraryState) {
                l.g(libraryState, "libraryState");
                BaseLibraryChildrenFragment baseLibraryChildrenFragment = BaseLibraryChildrenFragment.this;
                int i10 = BaseLibraryChildrenFragment.l;
                baseLibraryChildrenFragment.getClass();
                LibraryState libraryState2 = LibraryState.DOWNLOADED_MUSIC;
                boolean z10 = true;
                boolean z11 = libraryState == libraryState2 || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC;
                BaseLibraryChildrenFragment baseLibraryChildrenFragment2 = BaseLibraryChildrenFragment.this;
                LibraryState libraryState3 = baseLibraryChildrenFragment2.f45376e;
                if (libraryState3 == null || (libraryState3 != libraryState2 && libraryState3 != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC)) {
                    z10 = false;
                }
                if (z11 != z10) {
                    baseLibraryChildrenFragment2.t1();
                }
                BaseLibraryChildrenFragment.this.f45376e = libraryState;
            }
        });
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        l.g(e10, "e");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onAttach(Context context) {
        l.g(context, "context");
        super.onAttach(context);
        if (this.observeChangesFromActivity == null) {
            ComponentCallbacksC2867o parentFragment = getParentFragment();
            while (parentFragment != null && !(parentFragment instanceof BaseActivityFragment)) {
                parentFragment = parentFragment.getParentFragment();
            }
            if (parentFragment == null) {
                return;
            }
            d0 d0Var = this.f45378g;
            this.observeChangesFromActivity = (BaseActivityFragmentViewModel) d0Var.getValue();
            this.f45373b = (BaseActivityFragmentViewModel) d0Var.getValue();
        }
    }

    @Override // p398t8.c
    public final void onCollectionsDownloadedRefresh() {
        onSetOfflineAvailableSuccessMLEvent(new SetOfflineAvailableSuccessMLEvent(0, -1L, null));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroy() {
        super.onDestroy();
        this.f45372a = null;
        this.f45374c = null;
        this.f45375d = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        View viewFindViewById;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        super.onDestroyView();
        com.apple.android.music.viewmodel.d dVar = this.observeChangesFromActivity;
        if (dVar != null) {
            dVar.clearAllObservers(this);
        }
        this.f45373b = null;
        View view = this.f45379h;
        a aVar = this.f45381k;
        if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnGlobalLayoutListener(aVar);
            return;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(R.id.error_layout)) == null || (viewTreeObserver = viewFindViewById.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(aVar);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        l.g(e10, "e");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        l.g(e10, "e");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        l.g(e10, "e");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        l.g(e10, "e");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
        super.onStop();
        com.apple.android.music.download.controller.a.u(this);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void postAndNotifyActivityAttributeChange(int i10, Object payload) {
        ActivityViewModel activityViewModel;
        l.g(payload, "payload");
        if (shouldNotify() && (activityViewModel = this.f45372a) != null) {
            activityViewModel.setAndPostAttributeChange(i10, payload);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void setAndNotifyActivityAttributeChange(int i10, Object obj) {
        ActivityViewModel activityViewModel;
        if (shouldNotify() && (activityViewModel = this.f45372a) != null) {
            activityViewModel.setAndNotifyAttributeChange(i10, obj);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void setIsShowLibrarySectionEditMode(boolean z10) {
        ActivityViewModel activityViewModel = this.f45372a;
        if (activityViewModel != null) {
            activityViewModel.notifyEvent(71, Boolean.valueOf(z10));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean shouldNotify() {
        ComponentCallbacksC2867o parentFragment;
        Bundle arguments;
        Bundle arguments2;
        ActivityC2871t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity == null) {
            return false;
        }
        BaseActivityFragment baseActivityFragmentZ0 = topNavigationActivity.Z0();
        BaseActivityFragment baseActivityFragmentY0 = topNavigationActivity.Y0();
        if (baseActivityFragmentZ0 != getParentFragment() && baseActivityFragmentY0 != getParentFragment() && baseActivityFragmentZ0 != this && baseActivityFragmentY0 != this) {
            return false;
        }
        if (getArguments() != null && (arguments2 = getArguments()) != null && DialogHostFragmentKt.c(arguments2)) {
            return false;
        }
        if (getParentFragment() != null) {
            ComponentCallbacksC2867o parentFragment2 = getParentFragment();
            if ((parentFragment2 != null ? parentFragment2.getArguments() : null) != null && (parentFragment = getParentFragment()) != null && (arguments = parentFragment.getArguments()) != null && DialogHostFragmentKt.c(arguments)) {
                return false;
            }
        }
        return true;
    }

    public final void v1() {
        ViewTreeObserver viewTreeObserver;
        View view = this.f45379h;
        if (view == null || view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(this.f45381k);
    }

    public void s1() {
    }

    public void t1() {
    }

    public void u1() {
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void setPageReadyForMetric(boolean z10) {
    }
}
