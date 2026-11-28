package com.apple.android.music.room;

import Ei.N;
import Nj.C1708k0;
import Nj.C1727u0;
import T4.x0;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import androidx.lifecycle.f0;
import androidx.paging.C2936i;
import androidx.paging.LivePagedList;
import androidx.paging.T;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.I0;
import com.apple.android.music.common.R0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.common.r;
import com.apple.android.music.common.w0;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.MetricsBase;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.f1;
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
import p042bi.v;
import p042bi.x;
import p312p1.i1;
import p338q8.AbstractC5850d0;
import p338q8.InterfaceC6171w0;
import p446w0.k6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseRoomFragment<T extends BaseResponse> extends BaseActivityFragment {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f48563h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayoutManager f48564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f48565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z6.e f48566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f48567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BaseRoomViewModel<T> f48570g;

    public void A1(T t9) {
        pushPlayActivityFeatureName(null);
    }

    public void B1(w0 w0Var) {
        RecyclerView.m mVarV1;
        boolean z10 = this.f48570g.isFromCache;
        C3568x c3568xY1 = y1();
        c3568xY1.c(w0Var);
        int contentType = this.f48570g.getContentType();
        getContext();
        boolean z11 = true;
        if (contentType == 37) {
            c3568xY1 = new C3568x(R.layout.profile_list_item);
        } else if (contentType == 1) {
            c3568xY1 = y1();
        } else if (contentType == 16 || contentType == 15) {
            c3568xY1 = new C3568x(R.layout.large_list_a_item);
        } else if (z10) {
            c3568xY1 = new C3568x(R.layout.grid_b);
        }
        if (c3568xY1 instanceof n) {
            ((n) c3568xY1).f48644e = this.f48570g.isHomogeneous();
        }
        this.f48566c.f28191f = c3568xY1;
        if (this.f48565b.getLayoutManager() == null) {
            y1().c(w0Var);
            int contentType2 = this.f48570g.getContentType();
            getContext();
            boolean z12 = (contentType2 == 1 && this.f48570g.isShouldShowAsTracklist()) || contentType2 == 42;
            if (contentType2 == 37 || z12 || contentType2 == 16 || contentType2 == 15) {
                this.f48564a = new LinearLayoutManager(1);
            } else {
                GridLayoutManager gridLayoutManager = new GridLayoutManager(t1(), 1);
                this.f48564a = gridLayoutManager;
                gridLayoutManager.f33063n0 = new c(this);
            }
            this.f48565b.setLayoutManager(this.f48564a);
        }
        Z6.e eVar = this.f48566c;
        Context context = getContext();
        InterfaceC6171w0 interfaceC6171w0S1 = s1();
        eVar.f28193h = interfaceC6171w0S1;
        if (w0Var != null && eVar.f28192g == null) {
            R0 r0F = interfaceC6171w0S1.f(context, w0Var);
            eVar.f28192g = r0F;
            if (r0F == null) {
                eVar.f28192g = new r(context, w0Var);
            }
        }
        this.f48567d.f41694a = w0Var;
        while (this.f48565b.getItemDecorationCount() != 0) {
            this.f48565b.j0();
        }
        y1().c(w0Var);
        int contentType3 = this.f48570g.getContentType();
        boolean z13 = (contentType3 == 1 && this.f48570g.isShouldShowAsTracklist()) || contentType3 == 42;
        if (contentType3 != 37 && !z13 && contentType3 != 16 && contentType3 != 15 && t1() != 1) {
            this.f48565b.g(new b(this));
        }
        BaseRoomViewModel<T> baseRoomViewModel = this.f48570g;
        boolean z14 = baseRoomViewModel.isFromCache;
        int contentType4 = baseRoomViewModel.getContentType();
        if (w0Var.getItemCount() > 0 && contentType4 != 37 && contentType4 != 16 && contentType4 != 15 && (mVarV1 = v1(w0Var, z14)) != null) {
            this.f48565b.g(mVarV1);
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.f48570g.getTitle());
        RecyclerView recyclerView = this.f48565b;
        C lifecycleOwner = getViewLifecycleOwner();
        H<Integer> containerBottomGradientOverlayColor = getFloatingElementsViewModel().getContainerBottomGradientOverlayColor();
        if (!zIsEmpty && !isTablet()) {
            z11 = false;
        }
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.l.g(lifecycleOwner, "lifecycleOwner");
        com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(recyclerView, lifecycleOwner, containerBottomGradientOverlayColor, z11, 16);
        T.d.a aVar = new T.d.a();
        aVar.f32621d = false;
        aVar.f32620c = w0Var.getItemCount();
        aVar.f32619b = u1() * 3;
        aVar.b(u1());
        T.d dVarA = aVar.a();
        ExecutorService fetchExecutor = Executors.newFixedThreadPool(5);
        Z7.f fVar = new Z7.f(w0Var, false, Log.LOG_LEVEL_OFF);
        C1708k0 c1708k0 = C1708k0.f13636a;
        N.d(p349r.c.f74651e);
        kotlin.jvm.internal.l.g(fetchExecutor, "fetchExecutor");
        Nj.C cD = N.d(fetchExecutor);
        new LivePagedList(c1708k0, null, dVarA, null, new x0(cD, new C2936i(cD, fVar)), N.d(p349r.c.f74650d), cD).observe(getViewLifecycleOwner(), new K<T<?>>() { // from class: com.apple.android.music.room.BaseRoomFragment.2
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // androidx.lifecycle.K
            public void onChanged(T<?> t9) {
                BaseRoomFragment.this.f48566c.f20916d.d((T<T>) t9);
                BaseRoomFragment baseRoomFragment = BaseRoomFragment.this;
                baseRoomFragment.f48570g.onRestoreInstaceState(baseRoomFragment.f48564a);
            }
        });
        onPageContentReady(this.f48570g.getRoomUrl());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final I0.b getCallback() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPage() {
        if (w1() != null) {
            return w1().page;
        }
        return getMetricPageType() + "_" + getMetricPageId();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        Collection collectionG0;
        if (w1() == null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put(EditorialElement.Relationship.ROOM, this.f48570g.getTitle());
            return map;
        }
        if (w1().pageDetails instanceof HashMap) {
            return (HashMap) w1().pageDetails;
        }
        if (!(w1().pageDetails instanceof String)) {
            return null;
        }
        HashMap<String, Object> map2 = new HashMap<>();
        String text = (String) w1().pageDetails;
        C4153i c4153i = C4153i.f51285a;
        kotlin.jvm.internal.l.g(text, "text");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listH = new Gj.n(" *& *").h(0, text);
        if (listH.isEmpty()) {
            collectionG0 = x.f36258a;
            break;
        }
        ListIterator listIterator = listH.listIterator(listH.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                collectionG0 = x.f36258a;
                break;
            }
            if (((String) listIterator.previous()).length() != 0) {
                collectionG0 = v.G0(listH, listIterator.nextIndex() + 1);
                break;
            }
        }
        for (String str : (String[]) collectionG0.toArray(new String[0])) {
            String[] strArr = (String[]) new Gj.n(" *= *").h(2, str).toArray(new String[0]);
            linkedHashMap.put(strArr[0], strArr.length == 1 ? "" : strArr[1]);
        }
        map2.putAll(linkedHashMap);
        return map2;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        if (w1() != null) {
            return w1().pageId;
        }
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return w1() != null ? w1().pageType : Event.PageType.SeeAll.name();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final RecyclerView getRecyclerView() {
        return this.f48565b;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void initViewModels() {
        super.initViewModels();
        this.f48570g = z1();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
        return true;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f1.l(getContext(), this.f48565b, t1());
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r1(getArguments());
        this.f48569f = getArguments().getInt("intent_key_playlist_track_count", 0);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        T t9;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        pushPlayActivityFeatureName(null);
        int iRound = 0;
        AbstractC5850d0 abstractC5850d0 = (AbstractC5850d0) androidx.databinding.g.d(layoutInflater, R.layout.activity_room_new, viewGroup, false, androidx.databinding.g.f30585b);
        abstractC5850d0.g0(getViewLifecycleOwner());
        abstractC5850d0.p0(getMainViewModel().getLiveStatusBarHeight());
        if (isTablet()) {
            Context context = requireContext();
            C4153i c4153i = C4153i.f51285a;
            kotlin.jvm.internal.l.g(context, "context");
            iRound = Math.round(C1727u0.b(context).f14394a * k6.f79333a);
        }
        abstractC5850d0.o0(iRound);
        abstractC5850d0.setTitle(this.f48570g.getTitle());
        this.f48565b = abstractC5850d0.f72101a0;
        this.f48568e = getResources().getDimensionPixelSize(R.dimen.middleMargin);
        Z6.e eVar = new Z6.e(getContext(), null);
        this.f48566c = eVar;
        this.f48565b.setAdapter(eVar);
        this.f48567d = new r(getContext(), null);
        if (isAddMusicMode()) {
            r rVar = this.f48567d;
            J9.a playlistSession = getPlaylistSession();
            if (playlistSession != null) {
                rVar.f41695b = playlistSession;
            } else {
                rVar.getClass();
            }
            this.f48567d.f41696c = this.f48569f;
        }
        Z6.e eVar2 = this.f48566c;
        r rVar2 = this.f48567d;
        eVar2.f28192g = rVar2;
        if (rVar2 != null) {
            eVar2.l = rVar2;
        }
        T0<T> value = this.f48570g.getPageResponse().getValue();
        if (value != null && (t9 = value.f40704c) != null) {
            B1((w0) t9);
        }
        this.f48570g.getPageResponse().observe(getViewLifecycleOwner(), new K<T0>() { // from class: com.apple.android.music.room.BaseRoomFragment.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.lifecycle.K
            public void onChanged(T0 t10) {
                if (t10 == null) {
                    int i10 = BaseRoomFragment.f48563h;
                    return;
                }
                U0 u9 = U0.LOADING;
                U0 u10 = t10.f40702a;
                if (u10 == u9) {
                    BaseRoomFragment.this.showLoader(true);
                    return;
                }
                U0 u11 = U0.CACHED;
                T t11 = t10.f40704c;
                if (u10 == u11) {
                    BaseRoomFragment baseRoomFragment = BaseRoomFragment.this;
                    T t12 = baseRoomFragment.f48570g.response;
                    if (t12 != null) {
                        baseRoomFragment.A1(t12);
                    }
                    BaseRoomFragment.this.B1((w0) t11);
                    BaseRoomFragment.this.showLoader(false);
                    return;
                }
                if (u10 != U0.SUCCESS) {
                    BaseRoomFragment.this.showLoader(false);
                    BaseRoomFragment.this.onResponseError(t10.f40703b);
                    return;
                }
                BaseRoomFragment baseRoomFragment2 = BaseRoomFragment.this;
                T t13 = baseRoomFragment2.f48570g.response;
                if (t13 != null) {
                    baseRoomFragment2.A1(t13);
                }
                BaseRoomFragment.this.B1((w0) t11);
                BaseRoomFragment.this.showLoader(false);
            }
        });
        return abstractC5850d0.f30564d;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        ArrayList arrayList = this.f48565b.f33147M0;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        this.f48570g.onSaveInstanceState(this.f48564a);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        ComposeView composeView;
        super.onViewCreated(view, bundle);
        View view2 = getView();
        BlurTarget blurTarget = view2 != null ? (BlurTarget) view2.findViewById(R.id.blur_target) : null;
        View view3 = getView();
        if (view3 != null && (composeView = (ComposeView) view3.findViewById(R.id.floating_app_bar_container)) != null) {
            composeView.setViewCompositionStrategy(i1.c.f67935a);
            composeView.setContent(new H0.h(-493022715, new l(blurTarget), true));
        }
        this.f48570g.onViewCreated();
    }

    public void r1(Bundle bundle) {
        this.f48570g.extractFromBundle(bundle);
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
        showLoader(true);
        removeErrorPage();
        this.f48570g.reload();
    }

    public abstract InterfaceC6171w0 s1();

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean z10) {
        super.showLoader(z10);
        if (z10) {
            this.f48565b.setVisibility(8);
        } else {
            this.f48565b.setVisibility(0);
        }
    }

    public final int t1() {
        Context contextA;
        int contentType = this.f48570g.getContentType();
        if (contentType == 2 || contentType == 14) {
            int i10 = f1.f51264a;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return Math.max(2, AppleMusicApplication.a.a().getResources().getInteger(R.integer.grid_a_column_count));
        }
        if (getContext() != null) {
            contextA = getContext();
        } else {
            AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
            contextA = AppleMusicApplication.a.a();
        }
        return f1.e(contextA);
    }

    public int u1() {
        return 20;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0037  */
    /* JADX WARN: Code duplicated, block: B:26:0x003d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d A[RETURN] */
    public RecyclerView.m v1(w0 w0Var, boolean z10) {
        int contentType = this.f48570g.getContentType();
        int i10 = 1;
        boolean z11 = (contentType == 1 && this.f48570g.isShouldShowAsTracklist()) || contentType == 42;
        int iT1 = t1();
        if (w0Var.getItemAtIndex(0) != null) {
            if (w0Var instanceof BaseRoomViewModel.c) {
                if (z11) {
                    i10 = 2;
                }
            } else {
                if (w0Var instanceof T8.a) {
                    throw null;
                }
                i10 = -1;
            }
            if (i10 == iT1) {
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
        d dVar = new d(this, getContext(), iT1, iT1);
        dVar.f40451j = false;
        dVar.f40447f = 0;
        return dVar;
    }

    public final MetricsBase w1() {
        BaseRoomViewModel<T> baseRoomViewModel = this.f48570g;
        if (baseRoomViewModel != null) {
            return baseRoomViewModel.getMetricsBase();
        }
        return null;
    }

    public int x1() {
        int contentType = this.f48570g.getContentType();
        if (((contentType == 1 && this.f48570g.isShouldShowAsTracklist()) || contentType == 42 || contentType == 37) && this.f48570g.isHomogeneous()) {
            return t1();
        }
        return 1;
    }

    public abstract C3568x y1();

    public BaseRoomViewModel<T> z1() {
        p184ic.b bVar = new p184ic.b(this.metricsPageRenderEvent);
        f0 store = getViewModelStore();
        p374s3.a defaultCreationExtras = getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(store, "store");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(store, bVar, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(BaseRoomViewModel.class);
        String strH = dVarK.h();
        if (strH != null) {
            return (BaseRoomViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
