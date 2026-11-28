package com.apple.android.music.radio2;

import ai.C8535l;
import ai.C8543t;
import ai.InterfaceC8527d;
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
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C10438o;
import com.airbnb.epoxy.C10451s;
import com.airbnb.epoxy.InterfaceC10413c0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.InterfaceC11509J0;
import com.apple.android.music.common.actionsheet.C11658b0;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.events.RadioRecentlyPlayedUpdateEvent;
import com.apple.android.music.library2.C12874x;
import com.apple.android.music.library2.C12875y;
import com.apple.android.music.library3.C12996l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.utils.C15588t0;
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
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p047C3.C0532k;
import p064Ck.C0690g;
import p178I7.C2315b;
import p196J4.C2806x;
import p212K.C2983V0;
import p298O4.C4346C;
import p343Q7.C4755n;
import p364R7.C5034a;
import p485X8.C7739o0;
import p487Xa.C7753b;
import p596d5.InterfaceC18051b;
import p669h8.C18884a;
import p712ja.C19465u0;
import p753lh.C20390b;
import p803oi.InterfaceC21222a;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22751z4;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: com.apple.android.music.radio2.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/radio2/w;", "Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/common/J0;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C14262w extends TopNavigationEpoxyFragment implements InterfaceC11509J0 {

    /* JADX INFO: renamed from: U */
    public static final BannerTargetLocation f49528U = BannerTargetLocation.Radio;

    /* JADX INFO: renamed from: H */
    public C12874x f49529H;

    /* JADX INFO: renamed from: L */
    public C12875y f49530L;

    /* JADX INFO: renamed from: M */
    public boolean f49531M;

    /* JADX INFO: renamed from: Q */
    public final b f49532Q;

    /* JADX INFO: renamed from: T */
    public final c f49533T;

    /* JADX INFO: renamed from: f */
    public final C8543t f49534f = C8535l.m11031b(new C2983V0(4));

    /* JADX INFO: renamed from: g */
    public AbstractC22751z4 f49535g;

    /* JADX INFO: renamed from: h */
    public RadioEpoxyController f49536h;

    /* JADX INFO: renamed from: j */
    public final C9163d0 f49537j;

    /* JADX INFO: renamed from: k */
    public final C9163d0 f49538k;

    /* JADX INFO: renamed from: l */
    public C14261v f49539l;

    /* JADX INFO: renamed from: x */
    public C12996l f49540x;

    /* JADX INFO: renamed from: y */
    public C11658b0 f49541y;

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f49542a;

        static {
            int[] iArr = new int[EnumC11592U0.values().length];
            try {
                iArr[EnumC11592U0.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11592U0.NETWORK_FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11592U0.FAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11592U0.FAIL_RETRY_SUGGESTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f49542a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public b() {
        }

        public final void onEventMainThread(RadioRecentlyPlayedUpdateEvent e10) {
            C19981l.m26525g(e10, "e");
            BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
            C14262w.this.m17701A1();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
            C14262w c14262w = C14262w.this;
            if (c14262w.m17703y1().getNextLiveRadioUpdateTime() != null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "h:mm a"));
                Date date = new Date();
                if (date.before(c14262w.m17703y1().getNextLiveRadioUpdateTime())) {
                    simpleDateFormat.format(date);
                    simpleDateFormat.format(c14262w.m17703y1().getNextLiveRadioUpdateTime());
                } else {
                    simpleDateFormat.format(c14262w.m17703y1().getNextLiveRadioUpdateTime());
                    c14262w.reload();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C14262w.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C14262w.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C14262w.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C14262w.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C14262w.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C14262w.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public C14262w() {
        C19966H c19966h = C19965G.f64588a;
        this.f49537j = C9009a0.m12306a(this, c19966h.mo26494b(RadioViewModel.class), new e(), new f(), new g());
        this.f49538k = C9009a0.m12306a(this, c19966h.mo26494b(SocialBadgingViewModel.class), new h(), new i(), new j());
        this.f49532Q = new b();
        this.f49533T = new c();
    }

    /* JADX INFO: renamed from: v1 */
    public static Unit m17699v1(C14262w c14262w) {
        C14261v c14261v = c14262w.f49539l;
        if (c14261v != null) {
            c14262w.m17703y1().loadRadioGroupings().observe(c14262w.getViewLifecycleOwner(), c14261v);
        } else {
            super.showLoader(false);
        }
        C12996l c12996l = c14262w.f49540x;
        if (c12996l != null) {
            c14262w.m17703y1().getRadioRecentsLiveResult().observe(c14262w.getViewLifecycleOwner(), c12996l);
        }
        C11658b0 c11658b0 = c14262w.f49541y;
        if (c11658b0 != null) {
            c14262w.m17702x1().getSocialBadgingLiveResult().observe(c14262w.getViewLifecycleOwner(), c11658b0);
        }
        C12874x c12874x = c14262w.f49529H;
        if (c12874x != null) {
            c14262w.m17703y1().getBannerLiveResult().observe(c14262w.getViewLifecycleOwner(), c12874x);
        }
        C12875y c12875y = c14262w.f49530L;
        if (c12875y != null) {
            c14262w.m17703y1().getPersonalGenreStationItemResult().observe(c14262w.getViewLifecycleOwner(), c12875y);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: w1 */
    public static void m17700w1(C14262w c14262w, C11590T0 groupingsResult) {
        C19981l.m26525g(groupingsResult, "groupingsResult");
        super.showLoader(false);
        EnumC11592U0 enumC11592U0 = groupingsResult.f41890a;
        int i10 = enumC11592U0 == null ? -1 : a.f49542a[enumC11592U0.ordinal()];
        if (i10 == 1) {
            List list = (List) groupingsResult.f41892c;
            C11590T0<MediaEntity[]> value = c14262w.m17703y1().getRadioRecentsLiveResult().getValue();
            MediaEntity[] mediaEntityArr = value != null ? value.f41892c : null;
            C11590T0<Map<String, List<C15588t0<String, SocialProfile>>>> value2 = c14262w.m17702x1().getSocialBadgingLiveResult().getValue();
            Map<String, List<C15588t0<String, SocialProfile>>> map = value2 != null ? value2.f41892c : null;
            C11590T0<C5034a<C12174w0>> value3 = c14262w.m17703y1().getBannerLiveResult().getValue();
            c14262w.m16043t1(new C0690g(c14262w, list, mediaEntityArr, map, value3 != null ? value3.f41892c : null));
            return;
        }
        if (i10 == 2) {
            if (c14262w.m16041r1()) {
                C0532k.m1028e();
                return;
            } else {
                c14262w.showNetworkErrorPage();
                return;
            }
        }
        if (i10 == 3) {
            if (c14262w.m16041r1()) {
                C0532k.m1028e();
                return;
            } else {
                c14262w.showResponseErrorPage(false);
                return;
            }
        }
        if (i10 != 4) {
            Objects.toString(enumC11592U0);
        } else if (c14262w.m16041r1()) {
            C0532k.m1028e();
        } else {
            c14262w.showResponseErrorPage(true);
        }
    }

    /* JADX INFO: renamed from: A1 */
    public final void m17701A1() {
        if (this.f42708c || !isResumed()) {
            this.f49531M = true;
        } else {
            m17703y1().fetchRadioRecentlyPlayed();
            this.f49531M = false;
        }
    }

    @Override // com.apple.android.music.common.InterfaceC11509J0
    /* JADX INFO: renamed from: P */
    public final void mo15785P() {
        toString();
        RadioViewModel radioViewModelM17703y1 = m17703y1();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        radioViewModelM17703y1.refreshForBanner(viewLifecycleOwner);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Radio";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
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

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        C7739o0 value = m17703y1().getPageIdResult().getValue();
        if (value != null) {
            return value.f26419a;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Genre";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        String str;
        String string;
        C7739o0 value = m17703y1().getPageIdResult().getValue();
        return (value == null || (str = value.f26420b) == null || (string = new Uri.Builder().scheme("https").authority(m17703y1().getMediaApiDefaultDomain()).path(str).build().toString()) == null) ? "" : string;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        AbstractC22751z4 abstractC22751z4 = this.f49535g;
        if (abstractC22751z4 != null) {
            return abstractC22751z4.f75735a0;
        }
        C19981l.m26531m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final List<C18884a> getTitleScrollListenerViewBundles() {
        return (List) this.f49534f.getValue();
    }

    @Override // com.apple.android.music.common.InterfaceC11509J0
    /* JADX INFO: renamed from: h0 */
    public final boolean mo15786h0(String bannerSetId) {
        C5034a<C12174w0> c5034a;
        C19981l.m26525g(bannerSetId, "bannerSetId");
        C11590T0<C5034a<C12174w0>> value = m17703y1().getBannerLiveResult().getValue();
        return C19981l.m26521c((value == null || (c5034a = value.f41892c) == null) ? null : c5034a.mo7340b(), bannerSetId);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null || !bundle.containsKey("saved_state_view_holders")) {
            m17703y1().onRestoreInstanceState(this.f49536h);
            return;
        }
        RadioEpoxyController radioEpoxyController = this.f49536h;
        if (radioEpoxyController != null) {
            radioEpoxyController.onRestoreInstanceState(bundle);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetCollapsed() {
        super.onBottomSheetCollapsed();
        RadioEpoxyController radioEpoxyController = this.f49536h;
        if (radioEpoxyController != null) {
            radioEpoxyController.restartMotion();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onBottomSheetExpanded() {
        super.onBottomSheetExpanded();
        RadioEpoxyController radioEpoxyController = this.f49536h;
        if (radioEpoxyController != null) {
            radioEpoxyController.pauseMotion();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p692ia.C19132a.a
    public final void onBrowserConnected(C2806x mediaBrowser) {
        C19981l.m26525g(mediaBrowser, "mediaBrowser");
        m17704z1(getArguments());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C20390b.m26863b().m26871j(0, this.f49532Q, false);
        this.f49539l = new C14261v(this, 0);
        this.f49540x = new C12996l(this, 1);
        this.f49541y = new C11658b0(this, 2);
        int i10 = 1;
        this.f49529H = new C12874x(this, i10);
        this.f49530L = new C12875y(this, i10);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        setPlayActivityFeatureName("radio");
        AbstractC22751z4 abstractC22751z4 = (AbstractC22751z4) C8878g.m11715d(inflater, R.layout.fragment_grouping, viewGroup, false, C8878g.f31039b);
        ComposeView composeView = abstractC22751z4.f75733Y;
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(C14240a.f49449b);
        ScrollInterceptingEpoxyRecyclerView groupingRecycler = abstractC22751z4.f75735a0;
        C19981l.m26524f(groupingRecycler, "groupingRecycler");
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C11934a.m16097d(groupingRecycler, viewLifecycleOwner, getFloatingElementsViewModel().getContainerBottomGradientOverlayColor(), false);
        this.f49535g = abstractC22751z4;
        ActivityC9033t activityC9033tRequireActivity = requireActivity();
        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
        RadioViewModel radioViewModelM17703y1 = m17703y1();
        FloatingElementsViewModel floatingElementsViewModel = getFloatingElementsViewModel();
        InterfaceC9131C viewLifecycleOwner2 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C7753b c7753b = new C7753b(viewLifecycleOwner2, m17702x1());
        InterfaceC9131C viewLifecycleOwner3 = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        RadioEpoxyController radioEpoxyController = new RadioEpoxyController(activityC9033tRequireActivity, radioViewModelM17703y1, floatingElementsViewModel, c7753b, viewLifecycleOwner3);
        AbstractC22751z4 abstractC22751z5 = this.f49535g;
        if (abstractC22751z5 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22751z5.f75735a0.setController(radioEpoxyController);
        this.f49536h = radioEpoxyController;
        C19465u0.f62547a.getClass();
        C9180n.m12819b(C19465u0.m25830l(), null, 3).observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.radio2.RadioFragment$setupListeners$1
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean t9) {
                BannerTargetLocation bannerTargetLocation = C14262w.f49528U;
                this.this$0.reload();
            }
        });
        AbstractC22751z4 abstractC22751z6 = this.f49535g;
        if (abstractC22751z6 != null) {
            return abstractC22751z6.f31017d;
        }
        C19981l.m26531m("mBinding");
        throw null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        C20390b.m26863b().m26873l(this.f49532Q);
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC22751z4 abstractC22751z4 = this.f49535g;
        if (abstractC22751z4 == null) {
            C19981l.m26531m("mBinding");
            throw null;
        }
        abstractC22751z4.f75735a0.m14892z0();
        this.f49536h = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentChange(boolean z10) {
        super.onFragmentChange(z10);
        if (z10) {
            reload();
            RecyclerView recyclerView = getRecyclerView();
            RecyclerView.AbstractC9413n layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                C11590T0<C5034a<C12174w0>> value = m17703y1().getBannerLiveResult().getValue();
                C5034a<C12174w0> c5034a = value != null ? value.f41892c : null;
                C5034a<C12174w0> c5034a2 = c5034a != null ? c5034a : null;
                if (c5034a2 != null) {
                    C4755n.a aVar = C4755n.f15926a;
                    int iM13398e1 = linearLayoutManager.m13398e1();
                    aVar.getClass();
                    C4755n.a.m7039f(c5034a2, iM13398e1);
                }
            }
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment
    public final void onFragmentHidden(boolean z10) {
        super.onFragmentHidden(z10);
        if (!z10 && this.f49531M) {
            m17701A1();
        }
        if (z10) {
            RadioEpoxyController radioEpoxyController = this.f49536h;
            if (radioEpoxyController != null) {
                radioEpoxyController.pauseMotion();
                return;
            }
            return;
        }
        RadioEpoxyController radioEpoxyController2 = this.f49536h;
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
        m17704z1(intent.getExtras());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        m17703y1().onSaveInstanceState(this.f49536h);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (this.f49531M) {
            m17701A1();
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        RadioEpoxyController radioEpoxyController = this.f49536h;
        if (radioEpoxyController != null) {
            radioEpoxyController.onSaveInstanceState(outState);
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        RadioEpoxyController radioEpoxyController = this.f49536h;
        if (radioEpoxyController != null) {
            radioEpoxyController.setImpressionLogger(getF27290a());
        }
        reload();
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            activity.registerReceiver(this.f49533T, new IntentFilter("android.intent.action.TIME_TICK"));
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        ActivityC9033t activity = getActivity();
        if (activity != null) {
            activity.unregisterReceiver(this.f49533T);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void onSubscriptionStatusUpdateEvent(C2315b e10) {
        C19981l.m26525g(e10, "e");
        if (e10.m3646c() && e10.m3644a()) {
            reload();
            m17701A1();
            mo15785P();
        } else if (e10.m3647d() || !e10.m3644a()) {
            reload();
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        if (initLoadContent() && this.f42709d.isEmpty()) {
            showLoader(true);
            m16042s1(null, new C4346C(this, 3));
        }
        onPageContentReady(this.pageUrl);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        removeErrorPage();
        if (initLoadContent() && this.f42709d.isEmpty()) {
            showLoader(true);
            m16042s1(null, new C4346C(this, 3));
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment, com.apple.android.music.common.fragment.C11883a
    public final void showLoader(boolean z10) {
        RadioEpoxyController radioEpoxyController;
        C10451s adapter;
        if (!z10 || (radioEpoxyController = this.f49536h) == null || (adapter = radioEpoxyController.getAdapter()) == null || adapter.f38124l <= 0) {
            super.showLoader(z10);
        }
    }

    @Override // com.apple.android.music.common.fragment.TopNavigationEpoxyFragment
    /* JADX INFO: renamed from: u1 */
    public final void mo16044u1() {
        m17702x1().reload(true);
    }

    /* JADX INFO: renamed from: x1 */
    public final SocialBadgingViewModel m17702x1() {
        return (SocialBadgingViewModel) this.f49538k.getValue();
    }

    /* JADX INFO: renamed from: y1 */
    public final RadioViewModel m17703y1() {
        return (RadioViewModel) this.f49537j.getValue();
    }

    @Override // com.apple.android.music.common.InterfaceC11509J0
    /* JADX INFO: renamed from: z */
    public final boolean mo15787z(String bannerId) {
        C5034a<C12174w0> c5034a;
        C19981l.m26525g(bannerId, "bannerId");
        C11590T0<C5034a<C12174w0>> value = m17703y1().getBannerLiveResult().getValue();
        return C19981l.m26521c((value == null || (c5034a = value.f41892c) == null) ? null : c5034a.mo7341j(), bannerId);
    }

    /* JADX INFO: renamed from: z1 */
    public final void m17704z1(Bundle bundle) {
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
                m17703y1().getPersonalStationItem(string);
            } else if (i10 != 58) {
                Context contextRequireContext = requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                C13606L0.m17215J(contextRequireContext, string);
            } else {
                m17703y1().getGenreStationId(string);
            }
        } else {
            Context contextRequireContext2 = requireContext();
            C19981l.m26524f(contextRequireContext2, "requireContext(...)");
            C13606L0.m17215J(contextRequireContext2, string);
        }
        bundle.putBoolean("intent_key_is_url_from_user_tap", false);
        bundle.putInt("page_code", -1);
        bundle.putString("intent_key_play_content_url", null);
    }

    /* JADX INFO: renamed from: com.apple.android.music.radio2.w$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC10413c0 {
        public d() {
        }

        @Override // com.airbnb.epoxy.InterfaceC10413c0
        /* JADX INFO: renamed from: a */
        public final void mo14940a(C10438o result) {
            C19981l.m26525g(result, "result");
            C14262w c14262w = C14262w.this;
            RadioEpoxyController radioEpoxyController = c14262w.f49536h;
            if (radioEpoxyController != null) {
                radioEpoxyController.removeModelBuildListener(this);
            }
            result.m14962a(new a(c14262w));
        }

        /* JADX INFO: renamed from: com.apple.android.music.radio2.w$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements InterfaceC18051b {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C14262w f49546a;

            public a(C14262w c14262w) {
                this.f49546a = c14262w;
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: a */
            public final void mo8623a(int i10, int i11) {
                if (i10 == 0 && i11 == 1) {
                    this.f49546a.scrollToTop();
                }
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: b */
            public final void mo8624b(int i10, int i11) {
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: e */
            public final void mo8626e(int i10, int i11) {
            }

            @Override // p596d5.InterfaceC18051b
            /* JADX INFO: renamed from: d */
            public final void mo8625d(int i10, int i11, Object obj) {
            }
        }
    }
}
