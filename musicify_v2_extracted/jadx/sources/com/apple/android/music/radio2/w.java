package com.apple.android.music.radio2;

import C3.C0993k;
import Ck.C1022g;
import J4.C1483x;
import K.V0;
import X8.o0;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.a0;
import androidx.lifecycle.C;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.K;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3238o;
import com.airbnb.epoxy.C3241s;
import com.airbnb.epoxy.c0;
import com.apple.android.music.R;
import com.apple.android.music.common.J0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.actionsheet.b0;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.w0;
import com.apple.android.music.events.RadioRecentlyPlayedUpdateEvent;
import com.apple.android.music.library3.C3696l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.player.L0;
import com.apple.android.music.utils.C4175t0;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.apple.android.music.viewmodel.SocialBadgingViewModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p020ai.InterfaceC2824d;
import p202ja.C5143u0;
import p312p1.i1;
import p338q8.AbstractC6226z4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/radio2/w;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/common/J0;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w extends TopNavigationEpoxyFragment implements J0 {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final BannerTargetLocation f48228U = BannerTargetLocation.Radio;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.library2.x f48229H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public com.apple.android.music.library2.y f48230L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f48231M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final b f48232Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final c f48233T;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p020ai.t f48234f = p020ai.l.b(new V0(4));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC6226z4 f48235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RadioEpoxyController f48236h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d0 f48237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f48238k;
    public v l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public C3696l f48239x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public b0 f48240y;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48241a;

        static {
            int[] iArr = new int[U0.values().length];
            try {
                iArr[U0.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[U0.NETWORK_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[U0.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[U0.FAIL_RETRY_SUGGESTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f48241a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public b() {
        }

        public final void onEventMainThread(RadioRecentlyPlayedUpdateEvent e10) {
            kotlin.jvm.internal.l.g(e10, "e");
            BannerTargetLocation bannerTargetLocation = w.f48228U;
            w.this.A1();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            BannerTargetLocation bannerTargetLocation = w.f48228U;
            w wVar = w.this;
            if (wVar.y1().getNextLiveRadioUpdateTime() != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a"));
                Date date = new Date();
                if (date.before(wVar.y1().getNextLiveRadioUpdateTime())) {
                    simpleDateFormat.format(date);
                    simpleDateFormat.format(wVar.y1().getNextLiveRadioUpdateTime());
                } else {
                    simpleDateFormat.format(wVar.y1().getNextLiveRadioUpdateTime());
                    wVar.reload();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return w.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return w.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = w.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final f0 invoke() {
            return w.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return w.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory = w.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public w() {
        H h3 = G.f62970a;
        this.f48237j = a0.a(this, h3.b(RadioViewModel.class), new e(), new f(), new g());
        this.f48238k = a0.a(this, h3.b(SocialBadgingViewModel.class), new h(), new i(), new j());
        this.f48232Q = new b();
        this.f48233T = new c();
    }

    public static Unit v1(w wVar) {
        v vVar = wVar.l;
        if (vVar != null) {
            wVar.y1().loadRadioGroupings().observe(wVar.getViewLifecycleOwner(), vVar);
        } else {
            super.showLoader(false);
        }
        C3696l c3696l = wVar.f48239x;
        if (c3696l != null) {
            wVar.y1().getRadioRecentsLiveResult().observe(wVar.getViewLifecycleOwner(), c3696l);
        }
        b0 b0Var = wVar.f48240y;
        if (b0Var != null) {
            wVar.x1().getSocialBadgingLiveResult().observe(wVar.getViewLifecycleOwner(), b0Var);
        }
        com.apple.android.music.library2.x xVar = wVar.f48229H;
        if (xVar != null) {
            wVar.y1().getBannerLiveResult().observe(wVar.getViewLifecycleOwner(), xVar);
        }
        com.apple.android.music.library2.y yVar = wVar.f48230L;
        if (yVar != null) {
            wVar.y1().getPersonalGenreStationItemResult().observe(wVar.getViewLifecycleOwner(), yVar);
        }
        return Unit.f62964a;
    }

    public static void w1(w wVar, T0 groupingsResult) {
        kotlin.jvm.internal.l.g(groupingsResult, "groupingsResult");
        super.showLoader(false);
        U0 u9 = groupingsResult.f40702a;
        int i10 = u9 == null ? -1 : a.f48241a[u9.ordinal()];
        if (i10 == 1) {
            List list = (List) groupingsResult.f40704c;
            T0<MediaEntity[]> value = wVar.y1().getRadioRecentsLiveResult().getValue();
            MediaEntity[] mediaEntityArr = value != null ? value.f40704c : null;
            T0<Map<String, List<C4175t0<String, SocialProfile>>>> value2 = wVar.x1().getSocialBadgingLiveResult().getValue();
            Map<String, List<C4175t0<String, SocialProfile>>> map = value2 != null ? value2.f40704c : null;
            T0<R7.a<w0>> value3 = wVar.y1().getBannerLiveResult().getValue();
            wVar.t1(new C1022g(wVar, list, mediaEntityArr, map, value3 != null ? value3.f40704c : null));
            return;
        }
        if (i10 == 2) {
            if (wVar.r1()) {
                C0993k.e();
                return;
            } else {
                wVar.showNetworkErrorPage();
                return;
            }
        }
        if (i10 == 3) {
            if (wVar.r1()) {
                C0993k.e();
                return;
            } else {
                wVar.showResponseErrorPage(false);
                return;
            }
        }
        if (i10 != 4) {
            Objects.toString(u9);
        } else if (wVar.r1()) {
            C0993k.e();
        } else {
            wVar.showResponseErrorPage(true);
        }
    }

    public final void A1() {
        if (this.f41515c || !isResumed()) {
            this.f48231M = true;
        } else {
            y1().fetchRadioRecentlyPlayed();
            this.f48231M = false;
        }
    }

    @Override // com.apple.android.music.common.J0
    public final void P() {
        toString();
        RadioViewModel radioViewModelY1 = y1();
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        radioViewModelY1.refreshForBanner(viewLifecycleOwner);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageContext() {
        return "Radio";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        HashMap<String, Object> map = new HashMap<>();
        HashMap<String, Object> metricPageDetails = super.getMetricPageDetails();
        if (metricPageDetails == null) {
            metricPageDetails = null;
        }
        if (metricPageDetails != null) {
            for (Map.Entry<String, Object> entry : metricPageDetails.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    map.put(key.toString(), value.toString());
                }
            }
        }
        map.put(Relationship.GROUPING_RELATIONSHIP_KEY, getString(R.string.radio));
        return map;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        o0 value = y1().getPageIdResult().getValue();
        if (value != null) {
            return value.f26070a;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Genre";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageUrl() {
        String str;
        String string;
        o0 value = y1().getPageIdResult().getValue();
        return (value == null || (str = value.f26071b) == null || (string = new Uri.Builder().scheme("https").authority(y1().getMediaApiDefaultDomain()).path(str).build().toString()) == null) ? "" : string;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        AbstractC6226z4 abstractC6226z4 = this.f48235g;
        if (abstractC6226z4 != null) {
            return abstractC6226z4.f74027a0;
        }
        kotlin.jvm.internal.l.m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final List<p160h8.a> getTitleScrollListenerViewBundles() {
        return (List) this.f48234f.getValue();
    }

    @Override // com.apple.android.music.common.J0
    public final boolean h0(String bannerSetId) {
        R7.a<w0> aVar;
        kotlin.jvm.internal.l.g(bannerSetId, "bannerSetId");
        T0<R7.a<w0>> value = y1().getBannerLiveResult().getValue();
        return kotlin.jvm.internal.l.c((value == null || (aVar = value.f40704c) == null) ? null : aVar.b(), bannerSetId);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            y1().onRestoreInstanceState(this.f48236h);
            return;
        }
        RadioEpoxyController radioEpoxyController = this.f48236h;
        if (radioEpoxyController != null) {
            radioEpoxyController.onRestoreInstanceState(bundle);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        RadioEpoxyController radioEpoxyController = this.f48236h;
        if (radioEpoxyController != null) {
            radioEpoxyController.restartMotion();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        RadioEpoxyController radioEpoxyController = this.f48236h;
        if (radioEpoxyController != null) {
            radioEpoxyController.pauseMotion();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p182ia.a.InterfaceC0705a
    public final void onBrowserConnected(C1483x mediaBrowser) {
        kotlin.jvm.internal.l.g(mediaBrowser, "mediaBrowser");
        z1(getArguments());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        p248lh.b.b().j(0, this.f48232Q, false);
        this.l = new v(this, 0);
        this.f48239x = new C3696l(this, 1);
        this.f48240y = new b0(this, 2);
        int i10 = 1;
        this.f48229H = new com.apple.android.music.library2.x(this, i10);
        this.f48230L = new com.apple.android.music.library2.y(this, i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("radio");
        AbstractC6226z4 abstractC6226z4 = (AbstractC6226z4) androidx.databinding.g.d(inflater, R.layout.fragment_grouping, viewGroup, false, androidx.databinding.g.f30585b);
        ComposeView composeView = abstractC6226z4.f74025Y;
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        composeView.setContent(com.apple.android.music.radio2.a.f48149b);
        ScrollInterceptingEpoxyRecyclerView groupingRecycler = abstractC6226z4.f74027a0;
        kotlin.jvm.internal.l.f(groupingRecycler, "groupingRecycler");
        C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(groupingRecycler, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false);
        this.f48235g = abstractC6226z4;
        ActivityC2871t activityC2871tRequireActivity = requireActivity();
        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
        RadioViewModel radioViewModelY1 = y1();
        FloatingElementsViewModel floatingElementsViewModel = getFloatingElementsViewModel();
        C viewLifecycleOwner2 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        Xa.b bVar = new Xa.b(viewLifecycleOwner2, x1());
        C viewLifecycleOwner3 = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        RadioEpoxyController radioEpoxyController = new RadioEpoxyController(activityC2871tRequireActivity, radioViewModelY1, floatingElementsViewModel, bVar, viewLifecycleOwner3);
        AbstractC6226z4 abstractC6226z5 = this.f48235g;
        if (abstractC6226z5 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6226z5.f74027a0.setController(radioEpoxyController);
        this.f48236h = radioEpoxyController;
        C5143u0.f60961a.getClass();
        C2916n.b(C5143u0.l(), null, 3).observe(getViewLifecycleOwner(), new K<Boolean>() { // from class: com.apple.android.music.radio2.RadioFragment$setupListeners$1
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean t9) {
                BannerTargetLocation bannerTargetLocation = w.f48228U;
                this.this$0.reload();
            }
        });
        AbstractC6226z4 abstractC6226z6 = this.f48235g;
        if (abstractC6226z6 != null) {
            return abstractC6226z6.f30564d;
        }
        kotlin.jvm.internal.l.m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        p248lh.b.b().l(this.f48232Q);
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC6226z4 abstractC6226z4 = this.f48235g;
        if (abstractC6226z4 == null) {
            kotlin.jvm.internal.l.m("mBinding");
            throw null;
        }
        abstractC6226z4.f74027a0.z0();
        this.f48236h = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            reload();
            RecyclerView recyclerView = getRecyclerView();
            RecyclerView.n layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                T0<R7.a<w0>> value = y1().getBannerLiveResult().getValue();
                R7.a<w0> aVar = value != null ? value.f40704c : null;
                R7.a<w0> aVar2 = aVar != null ? aVar : null;
                if (aVar2 != null) {
                    Q7.n.a aVar3 = Q7.n.f15730a;
                    int iE1 = linearLayoutManager.e1();
                    aVar3.getClass();
                    Q7.n.a.f(aVar2, iE1);
                }
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        if (!z10 && this.f48231M) {
            A1();
        }
        if (z10) {
            RadioEpoxyController radioEpoxyController = this.f48236h;
            if (radioEpoxyController != null) {
                radioEpoxyController.pauseMotion();
                return;
            }
            return;
        }
        RadioEpoxyController radioEpoxyController2 = this.f48236h;
        if (radioEpoxyController2 != null) {
            radioEpoxyController2.restartMotion();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onNewIntent(Intent intent) {
        Bundle extras;
        super.onNewIntent(intent);
        if (intent == null || (extras = intent.getExtras()) == null || extras.isEmpty()) {
            return;
        }
        z1(intent.getExtras());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        y1().onSaveInstanceState(this.f48236h);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        if (this.f48231M) {
            A1();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        RadioEpoxyController radioEpoxyController = this.f48236h;
        if (radioEpoxyController != null) {
            radioEpoxyController.onSaveInstanceState(outState);
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        RadioEpoxyController radioEpoxyController = this.f48236h;
        if (radioEpoxyController != null) {
            radioEpoxyController.setImpressionLogger(getF26924a());
        }
        reload();
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            activity.registerReceiver(this.f48233T, new IntentFilter("android.intent.action.TIME_TICK"));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        ActivityC2871t activity = getActivity();
        if (activity != null) {
            activity.unregisterReceiver(this.f48233T);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(I7.b e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        if (e10.c() && e10.a()) {
            reload();
            A1();
            P();
        } else if (e10.d() || !e10.a()) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        if (initLoadContent() && this.f41516d.isEmpty()) {
            showLoader(true);
            s1(null, new O4.C(this, 3));
        }
        onPageContentReady(this.pageUrl);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        removeErrorPage();
        if (initLoadContent() && this.f41516d.isEmpty()) {
            showLoader(true);
            s1(null, new O4.C(this, 3));
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean z10) {
        RadioEpoxyController radioEpoxyController;
        C3241s adapter;
        if (!z10 || (radioEpoxyController = this.f48236h) == null || (adapter = radioEpoxyController.getAdapter()) == null || adapter.l <= 0) {
            super.showLoader(z10);
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    public final void u1() {
        x1().reload(true);
    }

    public final SocialBadgingViewModel x1() {
        return (SocialBadgingViewModel) this.f48238k.getValue();
    }

    public final RadioViewModel y1() {
        return (RadioViewModel) this.f48237j.getValue();
    }

    @Override // com.apple.android.music.common.J0
    public final boolean z(String bannerId) {
        R7.a<w0> aVar;
        kotlin.jvm.internal.l.g(bannerId, "bannerId");
        T0<R7.a<w0>> value = y1().getBannerLiveResult().getValue();
        return kotlin.jvm.internal.l.c((value == null || (aVar = value.f40704c) == null) ? null : aVar.j(), bannerId);
    }

    public final void z1(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        Iterator<String> it = bundle.keySet().iterator();
        while (it.hasNext()) {
            Objects.toString(bundle.get(it.next()));
        }
        String string = bundle.getString("intent_key_play_content_url");
        if (bundle.getBoolean("intent_key_is_url_from_user_tap", false)) {
            int i10 = bundle.getInt("page_code", -1);
            if (i10 == 57) {
                y1().getPersonalStationItem(string);
            } else if (i10 != 58) {
                Context contextRequireContext = requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                L0.J(contextRequireContext, string);
            } else {
                y1().getGenreStationId(string);
            }
        } else {
            Context contextRequireContext2 = requireContext();
            kotlin.jvm.internal.l.f(contextRequireContext2, "requireContext(...)");
            L0.J(contextRequireContext2, string);
        }
        bundle.putBoolean("intent_key_is_url_from_user_tap", false);
        bundle.putInt("page_code", -1);
        bundle.putString("intent_key_play_content_url", null);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements c0 {
        public d() {
        }

        @Override // com.airbnb.epoxy.c0
        public final void a(C3238o result) {
            kotlin.jvm.internal.l.g(result, "result");
            w wVar = w.this;
            RadioEpoxyController radioEpoxyController = wVar.f48236h;
            if (radioEpoxyController != null) {
                radioEpoxyController.removeModelBuildListener(this);
            }
            result.a(new a(wVar));
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements p073d5.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ w f48245a;

            public a(w wVar) {
                this.f48245a = wVar;
            }

            @Override // p073d5.b
            public final void a(int i10, int i11) {
                if (i10 == 0 && i11 == 1) {
                    this.f48245a.scrollToTop();
                }
            }

            @Override // p073d5.b
            public final void b(int i10, int i11) {
            }

            @Override // p073d5.b
            public final void e(int i10, int i11) {
            }

            @Override // p073d5.b
            public final void d(int i10, int i11, Object obj) {
            }
        }
    }
}
