package com.apple.android.music.room;

import com.apple.android.music.model.BaseResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseRoomFragment<T extends com.apple.android.music.model.BaseResponse> extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f48563h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.recyclerview.widget.LinearLayoutManager f48564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f48565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z6.e f48566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.r f48567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f48568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f48569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.room.BaseRoomViewModel<T> f48570g;



    public BaseRoomFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    public void A1(T r1) {
            r0 = this;
            r1 = 0
            r0.pushPlayActivityFeatureName(r1)
            return
    }

    public void B1(com.apple.android.music.common.w0 r12) {
            r11 = this;
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r11.f48570g
            boolean r0 = r0.isFromCache
            com.apple.android.music.common.x r1 = r11.y1()
            r1.c(r12)
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r2 = r11.f48570g
            int r2 = r2.getContentType()
            r11.getContext()
            r3 = 16
            r4 = 15
            r5 = 1
            r6 = 37
            if (r2 != r6) goto L26
            com.apple.android.music.common.x r1 = new com.apple.android.music.common.x
            r0 = 2131559629(0x7f0d04cd, float:1.8744607E38)
            r1.<init>(r0)
            goto L45
        L26:
            if (r2 != r5) goto L2d
            com.apple.android.music.common.x r1 = r11.y1()
            goto L45
        L2d:
            if (r2 == r3) goto L3d
            if (r2 != r4) goto L32
            goto L3d
        L32:
            if (r0 == 0) goto L45
            com.apple.android.music.common.x r1 = new com.apple.android.music.common.x
            r0 = 2131559319(0x7f0d0397, float:1.8743979E38)
            r1.<init>(r0)
            goto L45
        L3d:
            com.apple.android.music.common.x r1 = new com.apple.android.music.common.x
            r0 = 2131559388(0x7f0d03dc, float:1.8744119E38)
            r1.<init>(r0)
        L45:
            boolean r0 = r1 instanceof com.apple.android.music.room.n
            if (r0 == 0) goto L54
            r0 = r1
            com.apple.android.music.room.n r0 = (com.apple.android.music.room.n) r0
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r2 = r11.f48570g
            boolean r2 = r2.isHomogeneous()
            r0.f48644e = r2
        L54:
            Z6.e r0 = r11.f48566c
            r0.f28191f = r1
            androidx.recyclerview.widget.RecyclerView r0 = r11.f48565b
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.getLayoutManager()
            r1 = 42
            r2 = 0
            if (r0 != 0) goto Lbc
            com.apple.android.music.common.x r0 = r11.y1()
            r0.c(r12)
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r11.f48570g
            int r0 = r0.getContentType()
            r11.getContext()
            if (r0 != r5) goto L7d
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r7 = r11.f48570g
            boolean r7 = r7.isShouldShowAsTracklist()
            if (r7 != 0) goto L7f
        L7d:
            if (r0 != r1) goto L81
        L7f:
            r7 = r5
            goto L82
        L81:
            r7 = r2
        L82:
            if (r0 != r6) goto L8c
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.<init>(r5)
            r11.f48564a = r0
            goto Lb5
        L8c:
            if (r7 == 0) goto L96
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.<init>(r5)
            r11.f48564a = r0
            goto Lb5
        L96:
            if (r0 == r3) goto Lae
            if (r0 != r4) goto L9b
            goto Lae
        L9b:
            androidx.recyclerview.widget.GridLayoutManager r0 = new androidx.recyclerview.widget.GridLayoutManager
            int r7 = r11.t1()
            r0.<init>(r7, r5)
            r11.f48564a = r0
            com.apple.android.music.room.c r7 = new com.apple.android.music.room.c
            r7.<init>(r11)
            r0.f33063n0 = r7
            goto Lb5
        Lae:
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.<init>(r5)
            r11.f48564a = r0
        Lb5:
            androidx.recyclerview.widget.RecyclerView r0 = r11.f48565b
            androidx.recyclerview.widget.LinearLayoutManager r7 = r11.f48564a
            r0.setLayoutManager(r7)
        Lbc:
            Z6.e r0 = r11.f48566c
            android.content.Context r7 = r11.getContext()
            q8.w0 r8 = r11.s1()
            r0.f28193h = r8
            if (r12 == 0) goto Ldd
            com.apple.android.music.common.R0 r9 = r0.f28192g
            if (r9 != 0) goto Ldd
            com.apple.android.music.common.R0 r8 = r8.f(r7, r12)
            r0.f28192g = r8
            if (r8 != 0) goto Ldd
            com.apple.android.music.common.r r8 = new com.apple.android.music.common.r
            r8.<init>(r7, r12)
            r0.f28192g = r8
        Ldd:
            com.apple.android.music.common.r r0 = r11.f48567d
            r0.f41694a = r12
        Le1:
            androidx.recyclerview.widget.RecyclerView r0 = r11.f48565b
            int r0 = r0.getItemDecorationCount()
            if (r0 == 0) goto Lef
            androidx.recyclerview.widget.RecyclerView r0 = r11.f48565b
            r0.j0()
            goto Le1
        Lef:
            com.apple.android.music.common.x r0 = r11.y1()
            r0.c(r12)
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r11.f48570g
            int r0 = r0.getContentType()
            if (r0 != r5) goto L106
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r7 = r11.f48570g
            boolean r7 = r7.isShouldShowAsTracklist()
            if (r7 != 0) goto L108
        L106:
            if (r0 != r1) goto L10a
        L108:
            r1 = r5
            goto L10b
        L10a:
            r1 = r2
        L10b:
            if (r0 != r6) goto L10e
            goto L126
        L10e:
            if (r1 == 0) goto L111
            goto L126
        L111:
            if (r0 == r3) goto L126
            if (r0 != r4) goto L116
            goto L126
        L116:
            int r0 = r11.t1()
            if (r0 == r5) goto L126
            androidx.recyclerview.widget.RecyclerView r0 = r11.f48565b
            com.apple.android.music.room.b r1 = new com.apple.android.music.room.b
            r1.<init>(r11)
            r0.g(r1)
        L126:
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r11.f48570g
            boolean r1 = r0.isFromCache
            int r0 = r0.getContentType()
            int r7 = r12.getItemCount()
            if (r7 <= 0) goto L145
            if (r0 == r6) goto L145
            if (r0 == r3) goto L145
            if (r0 == r4) goto L145
            androidx.recyclerview.widget.RecyclerView$m r0 = r11.v1(r12, r1)
            if (r0 == 0) goto L145
            androidx.recyclerview.widget.RecyclerView r1 = r11.f48565b
            r1.g(r0)
        L145:
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r11.f48570g
            java.lang.String r0 = r0.getTitle()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            androidx.recyclerview.widget.RecyclerView r1 = r11.f48565b
            androidx.lifecycle.C r4 = r11.getViewLifecycleOwner()
            com.apple.android.music.viewmodel.FloatingElementsViewModel r6 = r11.getFloatingElementsViewModel()
            androidx.lifecycle.H r6 = r6.getContainerBottomGradientOverlayColor()
            if (r0 != 0) goto L167
            boolean r0 = r11.isTablet()
            if (r0 == 0) goto L166
            goto L167
        L166:
            r5 = r2
        L167:
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "lifecycleOwner"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r1, r4, r6, r5, r3)
            androidx.paging.T$d$a r0 = new androidx.paging.T$d$a
            r0.<init>()
            r0.f32621d = r2
            int r1 = r12.getItemCount()
            r0.f32620c = r1
            int r1 = r11.u1()
            int r1 = r1 * 3
            r0.f32619b = r1
            int r1 = r11.u1()
            r0.b(r1)
            androidx.paging.T$d r6 = r0.a()
            r0 = 5
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newFixedThreadPool(r0)
            Z7.f r1 = new Z7.f
            r3 = 2147483647(0x7fffffff, float:NaN)
            r1.<init>(r12, r2, r3)
            Nj.k0 r4 = Nj.C1708k0.f13636a
            r.b r12 = p349r.c.f74651e
            Ei.N.d(r12)
            java.lang.String r12 = "fetchExecutor"
            kotlin.jvm.internal.l.g(r0, r12)
            Nj.C r10 = Ei.N.d(r0)
            T4.x0 r8 = new T4.x0
            androidx.paging.i r12 = new androidx.paging.i
            r12.<init>(r10, r1)
            r8.<init>(r10, r12)
            androidx.paging.LivePagedList r3 = new androidx.paging.LivePagedList
            r.a r12 = p349r.c.f74650d
            Nj.C r9 = Ei.N.d(r12)
            r5 = 0
            r7 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            androidx.lifecycle.C r12 = r11.getViewLifecycleOwner()
            com.apple.android.music.room.BaseRoomFragment$2 r0 = new com.apple.android.music.room.BaseRoomFragment$2
            r0.<init>(r11)
            r3.observe(r12, r0)
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r12 = r11.f48570g
            java.lang.String r12 = r12.getRoomUrl()
            r11.onPageContentReady(r12)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPage() {
            r2 = this;
            com.apple.android.music.model.MetricsBase r0 = r2.w1()
            if (r0 == 0) goto Ld
            com.apple.android.music.model.MetricsBase r2 = r2.w1()
            java.lang.String r2 = r2.page
            return r2
        Ld:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.getMetricPageType()
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            java.lang.String r2 = r2.getMetricPageId()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r9 = this;
            r0 = 1
            com.apple.android.music.model.MetricsBase r1 = r9.w1()
            if (r1 == 0) goto Lb3
            com.apple.android.music.model.MetricsBase r1 = r9.w1()
            java.lang.Object r1 = r1.pageDetails
            boolean r1 = r1 instanceof java.util.HashMap
            if (r1 == 0) goto L1a
            com.apple.android.music.model.MetricsBase r9 = r9.w1()
            java.lang.Object r9 = r9.pageDetails
            java.util.HashMap r9 = (java.util.HashMap) r9
            return r9
        L1a:
            com.apple.android.music.model.MetricsBase r1 = r9.w1()
            java.lang.Object r1 = r1.pageDetails
            boolean r1 = r1 instanceof java.lang.String
            if (r1 == 0) goto Lb1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.apple.android.music.model.MetricsBase r9 = r9.w1()
            java.lang.Object r9 = r9.pageDetails
            java.lang.String r9 = (java.lang.String) r9
            com.apple.android.music.utils.i r2 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.String r2 = "text"
            kotlin.jvm.internal.l.g(r9, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            Gj.n r3 = new Gj.n
            java.lang.String r4 = " *& *"
            r3.<init>(r4)
            r4 = 0
            java.util.List r9 = r3.h(r4, r9)
            boolean r3 = r9.isEmpty()
            if (r3 != 0) goto L76
            int r3 = r9.size()
            java.util.ListIterator r3 = r9.listIterator(r3)
        L57:
            boolean r5 = r3.hasPrevious()
            if (r5 == 0) goto L76
            java.lang.Object r5 = r3.previous()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L6a
            goto L57
        L6a:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            int r3 = r3.nextIndex()
            int r3 = r3 + r0
            java.util.List r9 = p042bi.v.G0(r9, r3)
            goto L78
        L76:
            bi.x r9 = p042bi.x.f36258a
        L78:
            java.util.Collection r9 = (java.util.Collection) r9
            java.lang.String[] r3 = new java.lang.String[r4]
            java.lang.Object[] r9 = r9.toArray(r3)
            java.lang.String[] r9 = (java.lang.String[]) r9
            int r3 = r9.length
            r5 = r4
        L84:
            if (r5 >= r3) goto Lad
            r6 = r9[r5]
            Gj.n r7 = new Gj.n
            java.lang.String r8 = " *= *"
            r7.<init>(r8)
            r8 = 2
            java.util.List r6 = r7.h(r8, r6)
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.String[] r7 = new java.lang.String[r4]
            java.lang.Object[] r6 = r6.toArray(r7)
            java.lang.String[] r6 = (java.lang.String[]) r6
            r7 = r6[r4]
            int r8 = r6.length
            if (r8 != r0) goto La6
            java.lang.String r6 = ""
            goto La8
        La6:
            r6 = r6[r0]
        La8:
            r2.put(r7, r6)
            int r5 = r5 + r0
            goto L84
        Lad:
            r1.putAll(r2)
            return r1
        Lb1:
            r9 = 0
            return r9
        Lb3:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r9 = r9.f48570g
            java.lang.String r9 = r9.getTitle()
            java.lang.String r1 = "room"
            r0.put(r1, r9)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r1 = this;
            com.apple.android.music.model.MetricsBase r0 = r1.w1()
            if (r0 == 0) goto Ld
            com.apple.android.music.model.MetricsBase r1 = r1.w1()
            java.lang.String r1 = r1.pageId
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r1 = this;
            com.apple.android.music.model.MetricsBase r0 = r1.w1()
            if (r0 == 0) goto Ld
            com.apple.android.music.model.MetricsBase r1 = r1.w1()
            java.lang.String r1 = r1.pageType
            return r1
        Ld:
            com.apple.android.music.figarometrics.events.Event$PageType r1 = com.apple.android.music.figarometrics.events.Event.PageType.SeeAll
            java.lang.String r1 = r1.name()
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r0.f48565b
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void initViewModels() {
            r1 = this;
            super.initViewModels()
            com.apple.android.music.room.BaseRoomViewModel r0 = r1.z1()
            r1.f48570g = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r2) {
            r1 = this;
            super.onConfigurationChanged(r2)
            android.content.Context r2 = r1.getContext()
            androidx.recyclerview.widget.RecyclerView r0 = r1.f48565b
            int r1 = r1.t1()
            com.apple.android.music.utils.f1.l(r2, r0, r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r3) {
            r2 = this;
            super.onCreate(r3)
            android.os.Bundle r3 = r2.getArguments()
            r2.r1(r3)
            android.os.Bundle r3 = r2.getArguments()
            java.lang.String r0 = "intent_key_playlist_track_count"
            r1 = 0
            int r3 = r3.getInt(r0, r1)
            r2.f48569f = r3
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            super.onCreateView(r4, r5, r6)
            r6 = 0
            r3.pushPlayActivityFeatureName(r6)
            q8.W2 r0 = androidx.databinding.g.f30585b
            r1 = 2131558471(0x7f0d0047, float:1.8742259E38)
            r2 = 0
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r4, r1, r5, r2, r0)
            q8.d0 r4 = (p338q8.AbstractC5850d0) r4
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            r4.g0(r5)
            com.apple.android.music.common.MainActivityViewModel r5 = r3.getMainViewModel()
            androidx.lifecycle.MutableLiveData r5 = r5.getLiveStatusBarHeight()
            r4.p0(r5)
            boolean r5 = r3.isTablet()
            if (r5 == 0) goto L43
            android.content.Context r5 = r3.requireContext()
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            O1.e r5 = Nj.C1727u0.b(r5)
            float r0 = p446w0.k6.f79333a
            float r5 = r5.f14394a
            float r5 = r5 * r0
            int r2 = java.lang.Math.round(r5)
        L43:
            r4.o0(r2)
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r5 = r3.f48570g
            java.lang.String r5 = r5.getTitle()
            r4.setTitle(r5)
            androidx.recyclerview.widget.RecyclerView r5 = r4.f72101a0
            r3.f48565b = r5
            android.content.res.Resources r5 = r3.getResources()
            r0 = 2131166195(0x7f0703f3, float:1.7946628E38)
            int r5 = r5.getDimensionPixelSize(r0)
            r3.f48568e = r5
            Z6.e r5 = new Z6.e
            android.content.Context r0 = r3.getContext()
            r5.<init>(r0, r6)
            r3.f48566c = r5
            androidx.recyclerview.widget.RecyclerView r0 = r3.f48565b
            r0.setAdapter(r5)
            com.apple.android.music.common.r r5 = new com.apple.android.music.common.r
            android.content.Context r0 = r3.getContext()
            r5.<init>(r0, r6)
            r3.f48567d = r5
            boolean r5 = r3.isAddMusicMode()
            if (r5 == 0) goto L95
            com.apple.android.music.common.r r5 = r3.f48567d
            J9.a r6 = r3.getPlaylistSession()
            if (r6 == 0) goto L8c
            r5.f41695b = r6
            goto L8f
        L8c:
            r5.getClass()
        L8f:
            com.apple.android.music.common.r r5 = r3.f48567d
            int r6 = r3.f48569f
            r5.f41696c = r6
        L95:
            Z6.e r5 = r3.f48566c
            com.apple.android.music.common.r r6 = r3.f48567d
            r5.f28192g = r6
            if (r6 == 0) goto L9f
            r5.l = r6
        L9f:
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r5 = r3.f48570g
            androidx.lifecycle.MutableLiveData r5 = r5.getPageResponse()
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.common.T0 r5 = (com.apple.android.music.common.T0) r5
            if (r5 == 0) goto Lb6
            T r5 = r5.f40704c
            if (r5 == 0) goto Lb6
            com.apple.android.music.common.w0 r5 = (com.apple.android.music.common.w0) r5
            r3.B1(r5)
        Lb6:
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r5 = r3.f48570g
            androidx.lifecycle.MutableLiveData r5 = r5.getPageResponse()
            androidx.lifecycle.C r6 = r3.getViewLifecycleOwner()
            com.apple.android.music.room.BaseRoomFragment$1 r0 = new com.apple.android.music.room.BaseRoomFragment$1
            r0.<init>(r3)
            r5.observe(r6, r0)
            android.view.View r3 = r4.f30564d
            return r3
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r0 = this;
            super.onDestroyView()
            androidx.recyclerview.widget.RecyclerView r0 = r0.f48565b
            java.util.ArrayList r0 = r0.f33147M0
            if (r0 == 0) goto Lc
            r0.clear()
        Lc:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r1 = this;
            super.onPause()
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r1.f48570g
            androidx.recyclerview.widget.LinearLayoutManager r1 = r1.f48564a
            r0.onSaveInstanceState(r1)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            super.onViewCreated(r4, r5)
            android.view.View r4 = r3.getView()
            if (r4 == 0) goto L13
            r5 = 2131362134(0x7f0a0156, float:1.834404E38)
            android.view.View r4 = r4.findViewById(r5)
            eightbitlab.com.blurview.BlurTarget r4 = (eightbitlab.com.blurview.BlurTarget) r4
            goto L14
        L13:
            r4 = 0
        L14:
            android.view.View r5 = r3.getView()
            if (r5 == 0) goto L3b
            r0 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            android.view.View r5 = r5.findViewById(r0)
            androidx.compose.ui.platform.ComposeView r5 = (androidx.compose.ui.platform.ComposeView) r5
            if (r5 == 0) goto L3b
            p1.i1$c r0 = p1.i1.c.f67935a
            r5.setViewCompositionStrategy(r0)
            com.apple.android.music.room.l r0 = new com.apple.android.music.room.l
            r0.<init>(r4)
            H0.h r4 = new H0.h
            r1 = -493022715(0xffffffffe29d1205, float:-1.4487186E21)
            r2 = 1
            r4.<init>(r1, r0, r2)
            r5.setContent(r4)
        L3b:
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r3 = r3.f48570g
            r3.onViewCreated()
            return
    }

    public void r1(android.os.Bundle r1) {
            r0 = this;
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r0.f48570g
            r0.extractFromBundle(r1)
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r1 = this;
            r0 = 1
            r1.showLoader(r0)
            r1.removeErrorPage()
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r1 = r1.f48570g
            r1.reload()
            return
    }

    public abstract p338q8.InterfaceC6171w0 s1();

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void showLoader(boolean r1) {
            r0 = this;
            super.showLoader(r1)
            if (r1 == 0) goto Ld
            androidx.recyclerview.widget.RecyclerView r0 = r0.f48565b
            r1 = 8
            r0.setVisibility(r1)
            return
        Ld:
            androidx.recyclerview.widget.RecyclerView r0 = r0.f48565b
            r1 = 0
            r0.setVisibility(r1)
            return
    }

    public final int t1() {
            r3 = this;
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r3.f48570g
            int r0 = r0.getContentType()
            r1 = 2
            if (r0 == r1) goto L24
            r2 = 14
            if (r0 != r2) goto Le
            goto L24
        Le:
            android.content.Context r0 = r3.getContext()
            if (r0 == 0) goto L19
            android.content.Context r3 = r3.getContext()
            goto L1f
        L19:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
        L1f:
            int r3 = com.apple.android.music.utils.f1.e(r3)
            return r3
        L24:
            int r3 = com.apple.android.music.utils.f1.f51264a
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2131427358(0x7f0b001e, float:1.847633E38)
            int r3 = r3.getInteger(r0)
            int r3 = java.lang.Math.max(r1, r3)
            return r3
    }

    public int u1() {
            r0 = this;
            r0 = 20
            return r0
    }

    public androidx.recyclerview.widget.RecyclerView.m v1(com.apple.android.music.common.w0 r8, boolean r9) {
            r7 = this;
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r7.f48570g
            int r0 = r0.getContentType()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L12
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r3 = r7.f48570g
            boolean r3 = r3.isShouldShowAsTracklist()
            if (r3 != 0) goto L16
        L12:
            r3 = 42
            if (r0 != r3) goto L18
        L16:
            r3 = r1
            goto L19
        L18:
            r3 = r2
        L19:
            int r4 = r7.t1()
            com.apple.android.music.model.CollectionItemView r5 = r8.getItemAtIndex(r2)
            r6 = 0
            if (r5 == 0) goto L37
            boolean r5 = r8 instanceof com.apple.android.music.room.BaseRoomViewModel.c
            if (r5 == 0) goto L2c
            if (r3 == 0) goto L31
            r1 = 2
            goto L31
        L2c:
            boolean r1 = r8 instanceof T8.a
            if (r1 != 0) goto L34
            r1 = -1
        L31:
            if (r1 != r4) goto L3d
            goto L37
        L34:
            T8.a r8 = (T8.a) r8
            throw r6
        L37:
            if (r9 != 0) goto L3d
            r8 = 9
            if (r0 == r8) goto L3f
        L3d:
            if (r3 != 0) goto L4d
        L3f:
            com.apple.android.music.room.d r8 = new com.apple.android.music.room.d
            android.content.Context r9 = r7.getContext()
            r8.<init>(r7, r9, r4, r4)
            r8.f40451j = r2
            r8.f40447f = r2
            return r8
        L4d:
            return r6
    }

    public final com.apple.android.music.model.MetricsBase w1() {
            r0 = this;
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r0.f48570g
            if (r0 == 0) goto L9
            com.apple.android.music.model.MetricsBase r0 = r0.getMetricsBase()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public int x1() {
            r3 = this;
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r3.f48570g
            int r0 = r0.getContentType()
            r1 = 1
            if (r0 != r1) goto L11
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r2 = r3.f48570g
            boolean r2 = r2.isShouldShowAsTracklist()
            if (r2 != 0) goto L19
        L11:
            r2 = 42
            if (r0 == r2) goto L19
            r2 = 37
            if (r0 != r2) goto L26
        L19:
            com.apple.android.music.room.BaseRoomViewModel<T extends com.apple.android.music.model.BaseResponse> r0 = r3.f48570g
            boolean r0 = r0.isHomogeneous()
            if (r0 == 0) goto L26
            int r3 = r3.t1()
            return r3
        L26:
            return r1
    }

    public abstract com.apple.android.music.common.C3568x y1();

    public com.apple.android.music.room.BaseRoomViewModel<T> z1() {
            r3 = this;
            ic.b r0 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r1 = r3.metricsPageRenderEvent
            r0.<init>(r1)
            androidx.lifecycle.f0 r1 = r3.getViewModelStore()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r2 = "store"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r3, r2)
            u3.d r2 = new u3.d
            r2.<init>(r1, r0, r3)
            java.lang.Class<com.apple.android.music.room.BaseRoomViewModel> r3 = com.apple.android.music.room.BaseRoomViewModel.class
            vi.d r3 = p287ni.a.k(r3)
            java.lang.String r0 = r3.h()
            if (r0 == 0) goto L37
            java.lang.String r1 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r0 = r1.concat(r0)
            androidx.lifecycle.b0 r3 = r2.a(r0, r3)
            com.apple.android.music.room.BaseRoomViewModel r3 = (com.apple.android.music.room.BaseRoomViewModel) r3
            return r3
        L37:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Local and anonymous classes can not be ViewModels"
            r3.<init>(r0)
            throw r3
    }
}
