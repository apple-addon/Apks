package com.apple.android.music.room;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.paging.AbstractC9299T;
import androidx.paging.C9322i;
import androidx.paging.LivePagedList;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11507I0;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.common.InterfaceC11571R0;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11934a;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.MetricsBase;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.util.Log;
import eightbitlab.com.blurview.BlurTarget;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p106Ei.C1118N;
import p149Gj.C1723n;
import p151H0.C1852h;
import p201J9.InterfaceC2854a;
import p292Nj.AbstractC4044C;
import p292Nj.C4110k0;
import p292Nj.C4130u0;
import p402T4.C6354x0;
import p406T8.C6366a;
import p524Z6.C8238e;
import p525Z7.C8247f;
import p694ic.C19138b;
import p808p1.InterfaceC21454i1;
import p829q8.AbstractC22365d0;
import p829q8.InterfaceC22696w0;
import p840r.C22896c;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p920w0.C24132k6;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseRoomFragment<T extends BaseResponse> extends BaseActivityFragment {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f49923h = 0;

    /* JADX INFO: renamed from: a */
    public LinearLayoutManager f49924a;

    /* JADX INFO: renamed from: b */
    public RecyclerView f49925b;

    /* JADX INFO: renamed from: c */
    public C8238e f49926c;

    /* JADX INFO: renamed from: d */
    public C11931r f49927d;

    /* JADX INFO: renamed from: e */
    public int f49928e;

    /* JADX INFO: renamed from: f */
    public int f49929f;

    /* JADX INFO: renamed from: g */
    public BaseRoomViewModel<T> f49930g;

    /* JADX INFO: renamed from: A1 */
    public void mo18831A1(T t9) {
        pushPlayActivityFeatureName(null);
    }

    /* JADX INFO: renamed from: B1 */
    public void mo15237B1(C12174w0 c12174w0) {
        RecyclerView.AbstractC9412m abstractC9412mMo15240v1;
        boolean z10 = this.f49930g.isFromCache;
        C12175x c12175xMo15241y1 = mo15241y1();
        c12175xMo15241y1.mo7032c(c12174w0);
        int contentType = this.f49930g.getContentType();
        getContext();
        boolean z11 = true;
        if (contentType == 37) {
            c12175xMo15241y1 = new C12175x(R.layout.profile_list_item);
        } else if (contentType == 1) {
            c12175xMo15241y1 = mo15241y1();
        } else if (contentType == 16 || contentType == 15) {
            c12175xMo15241y1 = new C12175x(R.layout.large_list_a_item);
        } else if (z10) {
            c12175xMo15241y1 = new C12175x(R.layout.grid_b);
        }
        if (c12175xMo15241y1 instanceof C14584n) {
            ((C14584n) c12175xMo15241y1).f50005e = this.f49930g.isHomogeneous();
        }
        this.f49926c.f28589f = c12175xMo15241y1;
        if (this.f49925b.getLayoutManager() == null) {
            mo15241y1().mo7032c(c12174w0);
            int contentType2 = this.f49930g.getContentType();
            getContext();
            boolean z12 = (contentType2 == 1 && this.f49930g.isShouldShowAsTracklist()) || contentType2 == 42;
            if (contentType2 == 37 || z12 || contentType2 == 16 || contentType2 == 15) {
                this.f49924a = new LinearLayoutManager(1);
            } else {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(m18833t1(), 1);
                this.f49924a = gridLayoutManager;
                gridLayoutManager.f33564n0 = new C14567c(this);
            }
            this.f49925b.setLayoutManager(this.f49924a);
        }
        C8238e c8238e = this.f49926c;
        Context context = getContext();
        InterfaceC22696w0 interfaceC22696w0Mo15238s1 = mo15238s1();
        c8238e.f28591h = interfaceC22696w0Mo15238s1;
        if (c12174w0 != null && c8238e.f28590g == null) {
            InterfaceC11571R0 interfaceC11571R0Mo15248f = interfaceC22696w0Mo15238s1.mo15248f(context, c12174w0);
            c8238e.f28590g = interfaceC11571R0Mo15248f;
            if (interfaceC11571R0Mo15248f == null) {
                c8238e.f28590g = new C11931r(context, c12174w0);
            }
        }
        this.f49927d.f42887a = c12174w0;
        while (this.f49925b.getItemDecorationCount() != 0) {
            this.f49925b.m13479j0();
        }
        mo15241y1().mo7032c(c12174w0);
        int contentType3 = this.f49930g.getContentType();
        boolean z13 = (contentType3 == 1 && this.f49930g.isShouldShowAsTracklist()) || contentType3 == 42;
        if (contentType3 != 37 && !z13 && contentType3 != 16 && contentType3 != 15 && m18833t1() != 1) {
            this.f49925b.m13472g(new C14566b(this));
        }
        BaseRoomViewModel<T> baseRoomViewModel = this.f49930g;
        boolean z14 = baseRoomViewModel.isFromCache;
        int contentType4 = baseRoomViewModel.getContentType();
        if (c12174w0.getItemCount() > 0 && contentType4 != 37 && contentType4 != 16 && contentType4 != 15 && (abstractC9412mMo15240v1 = mo15240v1(c12174w0, z14)) != null) {
            this.f49925b.m13472g(abstractC9412mMo15240v1);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f49930g.getTitle());
        RecyclerView recyclerView = this.f49925b;
        InterfaceC9131C lifecycleOwner = getViewLifecycleOwner();
        AbstractC9138H<Integer> containerBottomGradientOverlayColor = getFloatingElementsViewModel().getContainerBottomGradientOverlayColor();
        if (!zIsEmpty && !isTablet()) {
            z11 = false;
        }
        C19981l.m26525g(recyclerView, "recyclerView");
        C19981l.m26525g(lifecycleOwner, "lifecycleOwner");
        C11934a.m16096c(recyclerView, lifecycleOwner, containerBottomGradientOverlayColor, z11, 16);
        AbstractC9299T.d.a aVar = new AbstractC9299T.d.a();
        aVar.f33117d = false;
        aVar.f33116c = c12174w0.getItemCount();
        aVar.f33115b = mo15239u1() * 3;
        aVar.m13179b(mo15239u1());
        AbstractC9299T.d dVarM13178a = aVar.m13178a();
        ExecutorService fetchExecutor = Executors.newFixedThreadPool(5);
        C8247f c8247f = new C8247f(c12174w0, false, Log.LOG_LEVEL_OFF);
        C4110k0 c4110k0 = C4110k0.f13810a;
        C1118N.m1831d(C22896c.f76369e);
        C19981l.m26525g(fetchExecutor, "fetchExecutor");
        AbstractC4044C abstractC4044CM1831d = C1118N.m1831d(fetchExecutor);
        new LivePagedList(c4110k0, null, dVarM13178a, null, new C6354x0(abstractC4044CM1831d, new C9322i(abstractC4044CM1831d, c8247f)), C1118N.m1831d(C22896c.f76368d), abstractC4044CM1831d).observe(getViewLifecycleOwner(), new InterfaceC9141K<AbstractC9299T<?>>() { // from class: com.apple.android.music.room.BaseRoomFragment.2
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(AbstractC9299T<?> abstractC9299T) {
                BaseRoomFragment.this.f49926c.f21180d.m13191d((AbstractC9299T<T>) abstractC9299T);
                BaseRoomFragment baseRoomFragment = BaseRoomFragment.this;
                baseRoomFragment.f49930g.onRestoreInstaceState(baseRoomFragment.f49924a);
            }
        });
        onPageContentReady(this.f49930g.getRoomUrl());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final C11507I0.b getCallback() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        if (m18834w1() != null) {
            return m18834w1().page;
        }
        return getMetricPageType() + "_" + getMetricPageId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        Collection collectionM14420G0;
        if (m18834w1() == null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(EditorialElement.Relationship.ROOM, this.f49930g.getTitle());
            return map;
        }
        if (m18834w1().pageDetails instanceof HashMap) {
            return (HashMap) m18834w1().pageDetails;
        }
        if (!(m18834w1().pageDetails instanceof String)) {
            return null;
        }
        HashMap<String, Object> map2 = new HashMap<>();
        String text = (String) m18834w1().pageDetails;
        C15564i c15564i = C15564i.f52666a;
        C19981l.m26525g(text, "text");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM2941h = new C1723n(" *& *").m2941h(0, text);
        if (listM2941h.isEmpty()) {
            collectionM14420G0 = C10085x.f36819a;
            break;
        }
        ListIterator listIterator = listM2941h.listIterator(listM2941h.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                collectionM14420G0 = C10085x.f36819a;
                break;
            }
            if (((String) listIterator.previous()).length() != 0) {
                collectionM14420G0 = C10083v.m14420G0(listM2941h, listIterator.nextIndex() + 1);
                break;
            }
        }
        for (String str : (String[]) collectionM14420G0.toArray(new String[0])) {
            String[] strArr = (String[]) new C1723n(" *= *").m2941h(2, str).toArray(new String[0]);
            linkedHashMap.put(strArr[0], strArr.length == 1 ? "" : strArr[1]);
        }
        map2.putAll(linkedHashMap);
        return map2;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        if (m18834w1() != null) {
            return m18834w1().pageId;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return m18834w1() != null ? m18834w1().pageType : Event.PageType.SeeAll.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p669h8.InterfaceC18885b
    public final RecyclerView getRecyclerView() {
        return this.f49925b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void initViewModels() {
        super.initViewModels();
        this.f49930g = mo15242z1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C15557f1.m19408l(getContext(), this.f49925b, m18833t1());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        mo18832r1(getArguments());
        this.f49929f = getArguments().getInt("intent_key_playlist_track_count", 0);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        T t9;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        pushPlayActivityFeatureName(null);
        int iRound = 0;
        AbstractC22365d0 abstractC22365d0 = (AbstractC22365d0) C8878g.m11715d(layoutInflater, R.layout.activity_room_new, viewGroup, false, C8878g.f31039b);
        abstractC22365d0.mo11685g0(getViewLifecycleOwner());
        abstractC22365d0.mo28863p0(getMainViewModel().getLiveStatusBarHeight());
        if (isTablet()) {
            Context context = requireContext();
            C15564i c15564i = C15564i.f52666a;
            C19981l.m26525g(context, "context");
            iRound = Math.round(C4130u0.m6258b(context).f14577a * C24132k6.f81136a);
        }
        abstractC22365d0.mo28862o0(iRound);
        abstractC22365d0.setTitle(this.f49930g.getTitle());
        this.f49925b = abstractC22365d0.f73809a0;
        this.f49928e = getResources().getDimensionPixelSize(R.dimen.middleMargin);
        C8238e c8238e = new C8238e(getContext(), null);
        this.f49926c = c8238e;
        this.f49925b.setAdapter(c8238e);
        this.f49927d = new C11931r(getContext(), null);
        if (isAddMusicMode()) {
            C11931r c11931r = this.f49927d;
            InterfaceC2854a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                c11931r.f42888b = playlistSession;
            } else {
                c11931r.getClass();
            }
            this.f49927d.f42889c = this.f49929f;
        }
        C8238e c8238e2 = this.f49926c;
        C11931r c11931r2 = this.f49927d;
        c8238e2.f28590g = c11931r2;
        if (c11931r2 != null) {
            c8238e2.f28595l = c11931r2;
        }
        C11590T0<T> value = this.f49930g.getPageResponse().getValue();
        if (value != null && (t9 = value.f41892c) != null) {
            mo15237B1((C12174w0) t9);
        }
        this.f49930g.getPageResponse().observe(getViewLifecycleOwner(), new InterfaceC9141K<C11590T0>() { // from class: com.apple.android.music.room.BaseRoomFragment.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(C11590T0 c11590t0) {
                if (c11590t0 == null) {
                    int i10 = BaseRoomFragment.f49923h;
                    return;
                }
                EnumC11592U0 enumC11592U0 = EnumC11592U0.LOADING;
                EnumC11592U0 enumC11592U1 = c11590t0.f41890a;
                if (enumC11592U1 == enumC11592U0) {
                    BaseRoomFragment.this.showLoader(true);
                    return;
                }
                EnumC11592U0 enumC11592U2 = EnumC11592U0.CACHED;
                T t10 = c11590t0.f41892c;
                if (enumC11592U1 == enumC11592U2) {
                    BaseRoomFragment baseRoomFragment = BaseRoomFragment.this;
                    T t11 = baseRoomFragment.f49930g.response;
                    if (t11 != null) {
                        baseRoomFragment.mo18831A1(t11);
                    }
                    BaseRoomFragment.this.mo15237B1((C12174w0) t10);
                    BaseRoomFragment.this.showLoader(false);
                    return;
                }
                if (enumC11592U1 != EnumC11592U0.SUCCESS) {
                    BaseRoomFragment.this.showLoader(false);
                    BaseRoomFragment.this.onResponseError(c11590t0.f41891b);
                    return;
                }
                BaseRoomFragment baseRoomFragment2 = BaseRoomFragment.this;
                T t12 = baseRoomFragment2.f49930g.response;
                if (t12 != null) {
                    baseRoomFragment2.mo18831A1(t12);
                }
                BaseRoomFragment.this.mo15237B1((C12174w0) t10);
                BaseRoomFragment.this.showLoader(false);
            }
        });
        return abstractC22365d0.f31017d;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        ArrayList arrayList = this.f49925b.f33649M0;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        this.f49930g.onSaveInstanceState(this.f49924a);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        View view2 = getView();
        BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
        View view3 = getView();
        if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
            composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
            composeView.setContent(new C1852h(-493022715, new C14582l(blurTarget), true));
        }
        this.f49930g.onViewCreated();
    }

    /* JADX INFO: renamed from: r1 */
    public void mo18832r1(Bundle bundle) {
        this.f49930g.extractFromBundle(bundle);
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        showLoader(true);
        removeErrorPage();
        this.f49930g.reload();
    }

    /* JADX INFO: renamed from: s1 */
    public abstract InterfaceC22696w0 mo15238s1();

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void showLoader(boolean z10) {
        super.showLoader(z10);
        if (z10) {
            this.f49925b.setVisibility(8);
        } else {
            this.f49925b.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final int m18833t1() {
        Context contextM15193a;
        int contentType = this.f49930g.getContentType();
        if (contentType == 2 || contentType == 14) {
            int i10 = C15557f1.f52645a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            return Math.max(2, AppleMusicApplication.C10541a.m15193a().getResources().getInteger(R.integer.grid_a_column_count));
        }
        if (getContext() != null) {
            contextM15193a = getContext();
        } else {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
            contextM15193a = AppleMusicApplication.C10541a.m15193a();
        }
        return C15557f1.m19401e(contextM15193a);
    }

    /* JADX INFO: renamed from: u1 */
    public int mo15239u1() {
        return 20;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Code duplicated, block: B:26:0x003d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[RETURN] */
    /* JADX INFO: renamed from: v1 */
    public RecyclerView.AbstractC9412m mo15240v1(C12174w0 c12174w0, boolean z10) {
        int contentType = this.f49930g.getContentType();
        int i10 = 1;
        boolean z11 = (contentType == 1 && this.f49930g.isShouldShowAsTracklist()) || contentType == 42;
        int iM18833t1 = m18833t1();
        if (c12174w0.getItemAtIndex(0) != null) {
            if (c12174w0 instanceof BaseRoomViewModel.C14538c) {
                if (z11) {
                    i10 = 2;
                }
            } else {
                if (c12174w0 instanceof C6366a) {
                    throw null;
                }
                i10 = -1;
            }
            if (i10 == iM18833t1) {
                if (z10) {
                    if (z11) {
                        return null;
                    }
                } else if (z11) {
                    return null;
                }
            } else if (z11) {
                return null;
            }
        } else if (z10 || contentType != 9) {
            if (z11) {
                return null;
            }
        }
        C14568d c14568d = new C14568d(this, getContext(), iM18833t1, iM18833t1);
        c14568d.f41636j = false;
        c14568d.f41632f = 0;
        return c14568d;
    }

    /* JADX INFO: renamed from: w1 */
    public final MetricsBase m18834w1() {
        BaseRoomViewModel<T> baseRoomViewModel = this.f49930g;
        if (baseRoomViewModel != null) {
            return baseRoomViewModel.getMetricsBase();
        }
        return null;
    }

    /* JADX INFO: renamed from: x1 */
    public int mo18835x1() {
        int contentType = this.f49930g.getContentType();
        if (((contentType == 1 && this.f49930g.isShouldShowAsTracklist()) || contentType == 42 || contentType == 37) && this.f49930g.isHomogeneous()) {
            return m18833t1();
        }
        return 1;
    }

    /* JADX INFO: renamed from: y1 */
    public abstract C12175x mo15241y1();

    /* JADX INFO: renamed from: z1 */
    public BaseRoomViewModel<T> mo15242z1() {
        C19138b c19138b = new C19138b(this.metricsPageRenderEvent);
        C9167f0 store = getViewModelStore();
        AbstractC23015a defaultCreationExtras = getDefaultViewModelCreationExtras();
        C19981l.m26525g(store, "store");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(store, c19138b, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(BaseRoomViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h != null) {
            return (BaseRoomViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
