package com.apple.android.music.medialibrary;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.download.controller.C12357a;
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
import com.apple.android.music.search.fragments.viewpager.C14719b;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment;
import com.apple.android.music.search.fragments.viewpager.SearchViewPagerFragment;
import com.apple.android.music.search2.RecentlySearchedFragment;
import com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver;
import com.apple.android.music.viewmodel.InterfaceC15617d;
import java.util.HashMap;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p201J9.InterfaceC2854a;
import p282N8.C3932d;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p865s3.AbstractC23015a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;", "LYb/f;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class BaseLibraryChildrenFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f46612l = 0;

    /* JADX INFO: renamed from: a */
    public ActivityViewModel f46613a;

    /* JADX INFO: renamed from: b */
    public BaseActivityFragmentViewModel f46614b;

    /* JADX INFO: renamed from: c */
    public ActivityViewModel f46615c;

    /* JADX INFO: renamed from: d */
    public BaseActivityFragmentViewModel f46616d;

    /* JADX INFO: renamed from: e */
    public LibraryState f46617e;

    /* JADX INFO: renamed from: f */
    public final C9163d0 f46618f;

    /* JADX INFO: renamed from: g */
    public final C9163d0 f46619g;

    /* JADX INFO: renamed from: h */
    public View f46620h;

    /* JADX INFO: renamed from: j */
    public RelativeLayout f46621j;

    /* JADX INFO: renamed from: k */
    public final ViewTreeObserverOnGlobalLayoutListenerC13311a f46622k;

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class ViewTreeObserverOnGlobalLayoutListenerC13311a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC13311a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            View view;
            int i10;
            ViewTreeObserver viewTreeObserver;
            BaseLibraryChildrenFragment baseLibraryChildrenFragment = BaseLibraryChildrenFragment.this;
            View view2 = baseLibraryChildrenFragment.f46620h;
            if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            View view3 = baseLibraryChildrenFragment.f46620h;
            if ((view3 != null && view3.getVisibility() == 8) || baseLibraryChildrenFragment.isFragmentFinishing() || (view = baseLibraryChildrenFragment.getView()) == null) {
                return;
            }
            int height = view.getHeight();
            if (baseLibraryChildrenFragment.getActivity() instanceof MainActivity) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24877V c24877vM30948a = C24861E.e.m30948a(view);
                int height2 = 0;
                int i11 = c24877vM30948a == null ? 0 : c24877vM30948a.f84666a.mo30999g(8).f67329d;
                Integer value = baseLibraryChildrenFragment.getMainViewModel().getLiveNavBarHeight().getValue();
                int iIntValue = value != null ? value.intValue() : 0;
                Integer value2 = baseLibraryChildrenFragment.getMainViewModel().getLiveNavTabsHeight().getValue();
                int iIntValue2 = value2 != null ? value2.intValue() : 0;
                Integer value3 = baseLibraryChildrenFragment.getMainViewModel().getLiveMiniPlayerHeight().getValue();
                int iIntValue3 = iIntValue + iIntValue2 + (value3 != null ? value3.intValue() : 0);
                View view4 = baseLibraryChildrenFragment.f46620h;
                int height3 = view4 != null ? view4.getHeight() : 0;
                int dimensionPixelSize = baseLibraryChildrenFragment.getResources().getDimensionPixelSize(R.dimen.padding_14);
                RelativeLayout relativeLayout = baseLibraryChildrenFragment.f46621j;
                if (relativeLayout == null || relativeLayout.getVisibility() != 0) {
                    i10 = 0;
                } else {
                    RelativeLayout relativeLayout2 = baseLibraryChildrenFragment.f46621j;
                    height2 = relativeLayout2 != null ? relativeLayout2.getHeight() : 0;
                    i10 = dimensionPixelSize * 2;
                }
                int iMax = ((((height - Math.max(i11, iIntValue3)) - height3) - height2) - i10) / 2;
                view.getHeight();
                View view5 = baseLibraryChildrenFragment.f46620h;
                if (view5 != null) {
                    view5.setY(iMax);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13312b extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C13312b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return BaseLibraryChildrenFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13313c extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C13313c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return BaseLibraryChildrenFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13314d extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C13314d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = BaseLibraryChildrenFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13315e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C13315e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return BaseLibraryChildrenFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13316f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13315e f46628a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13316f(C13315e c13315e) {
            super(0);
            this.f46628a = c13315e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f46628a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13317g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46629a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13317g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46629a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f46629a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13318h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f46630a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13318h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46630a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46630a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13319i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f46632b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13319i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f46632b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f46632b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = BaseLibraryChildrenFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public BaseLibraryChildrenFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f46618f = C9009a0.m12306a(this, c19966h.mo26494b(ActivityViewModel.class), new C13312b(), new C13313c(), new C13314d());
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C13316f(new C13315e()));
        this.f46619g = C9009a0.m12306a(this, c19966h.mo26494b(BaseActivityFragmentViewModel.class), new C13317g(interfaceC8534kM11030a), new C13318h(interfaceC8534kM11030a), new C13319i(interfaceC8534kM11030a));
        this.f46622k = new ViewTreeObserverOnGlobalLayoutListenerC13311a();
    }

    @Override // p508Yb.AbstractC7972f
    public void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1030607226);
        interfaceC25604n.mo31804J();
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger */
    public C3932d getF27290a() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPage() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageContext() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageSearchTerm() {
        return "";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageType() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public String getOpenUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final InterfaceC2854a getPlaylistSession() {
        ActivityViewModel activityViewModel = this.f46615c;
        if (activityViewModel != null) {
            return (InterfaceC2854a) activityViewModel.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getRefApp() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public String getRefUrl() {
        return "";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void initViewModels() {
        if ((this instanceof RecentlySearchedFragment) || (this instanceof SearchViewPagerFragment) || (this instanceof Search2ResultsPagerFragment) || (this instanceof Search2ResultsPageFragment) || (this instanceof C14719b)) {
            super.initViewModels();
        }
        C9163d0 c9163d0 = this.f46618f;
        this.f46613a = (ActivityViewModel) c9163d0.getValue();
        this.f46615c = (ActivityViewModel) c9163d0.getValue();
        this.f46616d = (BaseActivityFragmentViewModel) this.f46619g.getValue();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isAddMusicToPlaylistMode() {
        if (this.f46615c == null) {
            return false;
        }
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean isDownloadedMusicMode() {
        if (this.f46615c == null) {
            return false;
        }
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public boolean getF50353g0() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public boolean isMetricImpressionEnabled() {
        return this instanceof LibraryDetailsPageFragment;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric */
    public boolean getIsPageReadyForMetric() {
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void observeChangesForNavigationFragment() {
        super.observeChangesForNavigationFragment();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d == null) {
            return;
        }
        if (interfaceC15617d != null) {
            interfaceC15617d.observeEvent(45, new BasePropertiesChangeViewModelObserver<ConnectedToNetworkEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.observeChangesForNavigationFragment.1
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(ConnectedToNetworkEvent event) {
                    C19981l.m26525g(event, "event");
                    BaseLibraryChildrenFragment.this.mo16489s1();
                }
            });
        }
        InterfaceC15617d interfaceC15617d2 = this.observeChangesFromActivity;
        if (interfaceC15617d2 != null) {
            interfaceC15617d2.observeEvent(46, new BasePropertiesChangeViewModelObserver<NoNetworkEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.observeChangesForNavigationFragment.2
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(NoNetworkEvent event) {
                    C19981l.m26525g(event, "event");
                    BaseLibraryChildrenFragment.this.mo16491u1();
                }
            });
        }
        InterfaceC15617d interfaceC15617d3 = this.observeChangesFromActivity;
        if (interfaceC15617d3 != null) {
            interfaceC15617d3.observeEvent(63, new BasePropertiesChangeViewModelObserver<DownloadServiceProgressAvailableEvent>(getViewLifecycleOwner()) { // from class: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.observeChangesForNavigationFragment.3
                @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModelObserver
                public void onUpdate(DownloadServiceProgressAvailableEvent event) {
                    C19981l.m26525g(event, "event");
                    BaseLibraryChildrenFragment.this.onDownloadServiceProgressAvailableEvent(event);
                }
            });
        }
        getLibraryViewModel().getLibraryStateLiveResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<LibraryState>() { // from class: com.apple.android.music.medialibrary.BaseLibraryChildrenFragment.observeChangesForNavigationFragment.4
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(LibraryState libraryState) {
                C19981l.m26525g(libraryState, "libraryState");
                BaseLibraryChildrenFragment baseLibraryChildrenFragment = BaseLibraryChildrenFragment.this;
                int i10 = BaseLibraryChildrenFragment.f46612l;
                baseLibraryChildrenFragment.getClass();
                LibraryState libraryState2 = LibraryState.DOWNLOADED_MUSIC;
                boolean z10 = true;
                boolean z11 = libraryState == libraryState2 || libraryState == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC;
                BaseLibraryChildrenFragment baseLibraryChildrenFragment2 = BaseLibraryChildrenFragment.this;
                LibraryState libraryState3 = baseLibraryChildrenFragment2.f46617e;
                if (libraryState3 == null || (libraryState3 != libraryState2 && libraryState3 != LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC)) {
                    z10 = false;
                }
                if (z11 != z10) {
                    baseLibraryChildrenFragment2.mo16490t1();
                }
                BaseLibraryChildrenFragment.this.f46617e = libraryState;
            }
        });
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onAddToLibrarySuccessMLEvent(AddToLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onAttach(Context context) {
        C19981l.m26525g(context, "context");
        super.onAttach(context);
        if (this.observeChangesFromActivity == null) {
            ComponentCallbacksC9028o parentFragment = getParentFragment();
            while (parentFragment != null && !(parentFragment instanceof BaseActivityFragment)) {
                parentFragment = parentFragment.getParentFragment();
            }
            if (parentFragment == null) {
                return;
            }
            C9163d0 c9163d0 = this.f46619g;
            this.observeChangesFromActivity = (BaseActivityFragmentViewModel) c9163d0.getValue();
            this.f46614b = (BaseActivityFragmentViewModel) c9163d0.getValue();
        }
    }

    @Override // p881t8.InterfaceC23302c
    public final void onCollectionsDownloadedRefresh() {
        onSetOfflineAvailableSuccessMLEvent(new SetOfflineAvailableSuccessMLEvent(0, -1L, null));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroy() {
        super.onDestroy();
        this.f46613a = null;
        this.f46615c = null;
        this.f46616d = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        View viewFindViewById;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        super.onDestroyView();
        InterfaceC15617d interfaceC15617d = this.observeChangesFromActivity;
        if (interfaceC15617d != null) {
            interfaceC15617d.clearAllObservers(this);
        }
        this.f46614b = null;
        View view = this.f46620h;
        ViewTreeObserverOnGlobalLayoutListenerC13311a viewTreeObserverOnGlobalLayoutListenerC13311a = this.f46622k;
        if (view != null && (viewTreeObserver2 = view.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC13311a);
            return;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(R.id.error_layout)) == null || (viewTreeObserver = viewFindViewById.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC13311a);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveFromLibraryFailedMLEvent(RemoveFromLibraryFailedMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onRemoveOfflineAvailableSuccessMLEvent(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onStop() {
        super.onStop();
        C12357a.m16325u(this);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void postAndNotifyActivityAttributeChange(int i10, Object payload) {
        ActivityViewModel activityViewModel;
        C19981l.m26525g(payload, "payload");
        if (shouldNotify() && (activityViewModel = this.f46613a) != null) {
            activityViewModel.setAndPostAttributeChange(i10, payload);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void setAndNotifyActivityAttributeChange(int i10, Object obj) {
        ActivityViewModel activityViewModel;
        if (shouldNotify() && (activityViewModel = this.f46613a) != null) {
            activityViewModel.setAndNotifyAttributeChange(i10, obj);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void setIsShowLibrarySectionEditMode(boolean z10) {
        ActivityViewModel activityViewModel = this.f46613a;
        if (activityViewModel != null) {
            activityViewModel.notifyEvent(71, Boolean.valueOf(z10));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean shouldNotify() {
        ComponentCallbacksC9028o parentFragment;
        Bundle arguments;
        Bundle arguments2;
        ActivityC9033t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity == null) {
            return false;
        }
        BaseActivityFragment baseActivityFragmentMo15793Z0 = topNavigationActivity.mo15793Z0();
        BaseActivityFragment baseActivityFragmentMo15792Y0 = topNavigationActivity.mo15792Y0();
        if (baseActivityFragmentMo15793Z0 != getParentFragment() && baseActivityFragmentMo15792Y0 != getParentFragment() && baseActivityFragmentMo15793Z0 != this && baseActivityFragmentMo15792Y0 != this) {
            return false;
        }
        if (getArguments() != null && (arguments2 = getArguments()) != null && DialogHostFragmentKt.m15260c(arguments2)) {
            return false;
        }
        if (getParentFragment() != null) {
            ComponentCallbacksC9028o parentFragment2 = getParentFragment();
            if ((parentFragment2 != null ? parentFragment2.getArguments() : null) != null && (parentFragment = getParentFragment()) != null && (arguments = parentFragment.getArguments()) != null && DialogHostFragmentKt.m15260c(arguments)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: v1 */
    public final void m16889v1() {
        ViewTreeObserver viewTreeObserver;
        View view = this.f46620h;
        if (view == null || view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(this.f46622k);
    }

    /* JADX INFO: renamed from: s1 */
    public void mo16489s1() {
    }

    /* JADX INFO: renamed from: t1 */
    public void mo16490t1() {
    }

    /* JADX INFO: renamed from: u1 */
    public void mo16491u1() {
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void setPageReadyForMetric(boolean z10) {
    }
}
