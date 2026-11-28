package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/room/MultiRoomFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "Lcom/apple/android/music/common/I0$b;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiRoomFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f48582f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView f48583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p338q8.AbstractC6226z4 f48584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.List<? extends p160h8.a> f48585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f48586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48587e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p338q8.AbstractC6226z4 f48588a;

        public a(p338q8.AbstractC6226z4 r1) {
                r0 = this;
                r0.<init>()
                r0.f48588a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L2d
            L18:
                com.apple.android.music.room.i r4 = new com.apple.android.music.room.i
                q8.z4 r2 = r2.f48588a
                r4.<init>(r2)
                r2 = 1746226962(0x68154f12, float:2.8203648E24)
                r0 = 1
                H0.h r2 = H0.i.c(r2, r0, r4, r3)
                r4 = 48
                r1 = 0
                p036bc.e.b(r1, r2, r3, r4, r0)
            L2d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.MultiRoomFragment f48589a;

        public b(com.apple.android.music.room.MultiRoomFragment r1) {
                r0 = this;
                r0.f48589a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.room.MultiRoomFragment r0 = r0.f48589a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.MultiRoomFragment.b f48590a;

        public c(com.apple.android.music.room.MultiRoomFragment.b r1) {
                r0 = this;
                r0.f48590a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.room.MultiRoomFragment$b r0 = r0.f48590a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48591a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f48591a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48591a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48592a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f48592a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48592a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.MultiRoomFragment f48593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48594b;

        public f(com.apple.android.music.room.MultiRoomFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f48593a = r1
                r0.f48594b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f48594b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.room.MultiRoomFragment r2 = r2.f48593a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public MultiRoomFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.room.MultiRoomFragment$b r0 = new com.apple.android.music.room.MultiRoomFragment$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.room.MultiRoomFragment$c r2 = new com.apple.android.music.room.MultiRoomFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.room.MultiRoomVM> r2 = com.apple.android.music.room.MultiRoomVM.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.room.MultiRoomFragment$d r2 = new com.apple.android.music.room.MultiRoomFragment$d
            r2.<init>(r0)
            com.apple.android.music.room.MultiRoomFragment$e r3 = new com.apple.android.music.room.MultiRoomFragment$e
            r3.<init>(r0)
            com.apple.android.music.room.MultiRoomFragment$f r4 = new com.apple.android.music.room.MultiRoomFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f48587e = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final com.apple.android.music.common.views.Loader getLoader() {
            r0 = this;
            q8.z4 r0 = r0.f48584b
            if (r0 == 0) goto Lb
            q8.Vf r0 = r0.f74028b0
            if (r0 == 0) goto Lb
            com.apple.android.music.common.views.Loader r0 = r0.f71396X
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final androidx.recyclerview.widget.RecyclerView getRecyclerView() {
            r0 = this;
            q8.z4 r0 = r0.f48584b
            if (r0 == 0) goto L7
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r0 = r0.f74027a0
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final java.util.List<p160h8.a> getTitleScrollListenerViewBundles() {
            r0 = this;
            java.util.List<? extends h8.a> r0 = r0.f48585c
            if (r0 == 0) goto Lb
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.M0(r0)
            return r0
        Lb:
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            android.os.Bundle r4 = r3.getArguments()
            if (r4 == 0) goto L25
            com.apple.android.music.room.MultiRoomVM r0 = r3.r1()
            java.lang.String r1 = "url"
            java.lang.String r1 = r4.getString(r1)
            r0.setRoomUrl(r1)
            com.apple.android.music.room.MultiRoomVM r0 = r3.r1()
            r0.getRoomUrl()
            java.lang.String r0 = "KEY_RECOMMENDATION_ID"
            java.lang.String r4 = r4.getString(r0)
            r3.f48586d = r4
        L25:
            h8.a r4 = new h8.a
            r0 = 2131363364(0x7f0a0624, float:1.8346535E38)
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131363373(0x7f0a062d, float:1.8346553E38)
            r4.<init>(r2, r0, r1)
            java.util.List r4 = Bd.c.l(r4)
            r3.f48585c = r4
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r5, r0)
            super.onCreateView(r5, r6, r7)
            java.lang.String r7 = "multi_room"
            r4.pushPlayActivityFeatureName(r7)
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131558978(0x7f0d0242, float:1.8743287E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r0, r6, r1, r7)
            q8.z4 r5 = (p338q8.AbstractC6226z4) r5
            androidx.compose.ui.platform.ComposeView r6 = r5.f74025Y
            p1.i1$c r7 = p1.i1.c.f67935a
            r6.setViewCompositionStrategy(r7)
            com.apple.android.music.room.MultiRoomFragment$a r7 = new com.apple.android.music.room.MultiRoomFragment$a
            r7.<init>(r5)
            H0.h r0 = new H0.h
            r1 = 1735195236(0x676cfa64, float:1.1190974E24)
            r2 = 1
            r0.<init>(r1, r7, r2)
            r6.setContent(r0)
            r4.f48584b = r5
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r5 = r5.f74027a0
            r4.f48583a = r5
            r4.showLoader(r2)
            com.apple.android.music.room.MultiRoomVM r5 = r4.r1()
            r6 = 0
            com.apple.android.music.room.MultiRoomVM.loadData$default(r5, r6, r2, r6)
            com.apple.android.music.room.MultiRoomEpoxyController r5 = new com.apple.android.music.room.MultiRoomEpoxyController
            androidx.fragment.app.t r7 = r4.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            java.lang.String r0 = r4.f48586d
            Ck.G r1 = new Ck.G
            r2 = 4
            r1.<init>(r4, r2)
            E5.a r2 = new E5.a
            r3 = 6
            r2.<init>(r4, r3)
            r5.<init>(r7, r0, r1, r2)
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r7 = r4.f48583a
            if (r7 == 0) goto L65
            r7.setController(r5)
        L65:
            com.apple.android.music.room.MultiRoomVM r7 = r4.r1()
            androidx.lifecycle.H r7 = r7.getGroupingsLiveData()
            androidx.lifecycle.C r0 = r4.getViewLifecycleOwner()
            Ck.I r1 = new Ck.I
            r2 = 4
            r1.<init>(r4, r2, r5)
            com.apple.android.music.room.MultiRoomFragment$sam$androidx_lifecycle_Observer$0 r5 = new com.apple.android.music.room.MultiRoomFragment$sam$androidx_lifecycle_Observer$0
            r5.<init>(r1)
            r7.observe(r0, r5)
            q8.z4 r4 = r4.f48584b
            if (r4 == 0) goto L86
            android.view.View r4 = r4.f30564d
            return r4
        L86:
            return r6
    }

    public final com.apple.android.music.room.MultiRoomVM r1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f48587e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.room.MultiRoomVM r0 = (com.apple.android.music.room.MultiRoomVM) r0
            return r0
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void reload() {
            r2 = this;
            r2.removeErrorPage()
            r0 = 1
            r2.showLoader(r0)
            com.apple.android.music.room.MultiRoomVM r2 = r2.r1()
            r1 = 0
            com.apple.android.music.room.MultiRoomVM.loadData$default(r2, r1, r0, r1)
            return
    }

    public final void s1(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            if (r5 == 0) goto L34
            boolean r0 = r5.hasUber()
            r1 = 0
            r2 = 0
            r3 = 1
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = com.apple.android.music.mediaapi.models.MediaEntity.getUberArtwork$default(r5, r2, r3, r1)
            if (r1 == 0) goto L15
            java.lang.String r1 = r1.getBgColor()
            if (r1 != 0) goto L19
        L15:
            java.lang.String r1 = r5.getArtworkBGColor()
        L19:
            int r5 = com.apple.android.music.utils.F.o(r1)
            boolean r5 = com.apple.android.music.utils.F.i(r5)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r4 = r4.getFloatingElementsViewModel()
            if (r0 == 0) goto L2f
            if (r5 == 0) goto L2c
            com.apple.android.music.viewmodel.h r5 = com.apple.android.music.viewmodel.h.DARK
            goto L31
        L2c:
            com.apple.android.music.viewmodel.h r5 = com.apple.android.music.viewmodel.h.LIGHT
            goto L31
        L2f:
            com.apple.android.music.viewmodel.h r5 = com.apple.android.music.viewmodel.h.AUTO
        L31:
            r4.setSystemBarAppearance(r5)
        L34:
            return
    }
}
