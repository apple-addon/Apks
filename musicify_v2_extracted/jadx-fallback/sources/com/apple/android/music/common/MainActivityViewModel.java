package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0010\b\u0007\u0018\u0000 G2\u00020\u0001:\u0002HIB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00168\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010$R%\u0010'\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010%0%0\u00168\u0006¢\u0006\f\n\u0004\b'\u0010\u0018\u001a\u0004\b(\u0010$R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00168\u0006¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b+\u0010$R%\u0010,\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010!0!0\u00168\u0006¢\u0006\f\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010$R%\u0010.\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010)0)0\u00168\u0006¢\u0006\f\n\u0004\b.\u0010\u0018\u001a\u0004\b/\u0010$R%\u00100\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010\u00070\u00070\u00168\u0006¢\u0006\f\n\u0004\b0\u0010\u0018\u001a\u0004\b0\u0010$R%\u00101\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010\u00070\u00070\u00168\u0006¢\u0006\f\n\u0004\b1\u0010\u0018\u001a\u0004\b1\u0010$R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b2\u0010\u0018\u001a\u0004\b3\u0010$R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b4\u0010\u0018\u001a\u0004\b5\u0010$R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020%0\u00168\u0006¢\u0006\f\n\u0004\b6\u0010\u0018\u001a\u0004\b7\u0010$R\u001d\u00109\u001a\b\u0012\u0004\u0012\u0002080\u00168\u0006¢\u0006\f\n\u0004\b9\u0010\u0018\u001a\u0004\b:\u0010$R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u00168\u0006¢\u0006\f\n\u0004\b<\u0010\u0018\u001a\u0004\b=\u0010$R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020?0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/apple/android/music/common/MainActivityViewModel;", "Lcom/apple/android/music/common/SystemBarsAwareViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Landroidx/lifecycle/H;", "", "condition", "", "addInitializationCondition", "(Landroidx/lifecycle/H;)V", "onConsumptionOnlyResolved", "()V", "requestPlayerSheetCollapse", "requestPlayerSheetExpand", "com/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1", "initializationConditionObserver", "Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;", "", "initializationConditions", "Ljava/util/List;", "Landroidx/lifecycle/MutableLiveData;", "_liveIsConsumptionOnlyResolved", "Landroidx/lifecycle/MutableLiveData;", "liveIsConsumptionOnlyResolved", "Landroidx/lifecycle/H;", "getLiveIsConsumptionOnlyResolved", "()Landroidx/lifecycle/H;", "value", "isInitializationComplete", "Z", "()Z", "", "actionBarTitleTranslationY", "getActionBarTitleTranslationY", "()Landroidx/lifecycle/MutableLiveData;", "", "kotlin.jvm.PlatformType", "actionBarTitleColor", "getActionBarTitleColor", "", "actionBarTitle", "getActionBarTitle", "actionBarMainTitleTextSize", "getActionBarMainTitleTextSize", "libraryTabName", "getLibraryTabName", "isTopGradientVisible", "isBottomGradientVisible", "musicContentContainerGradientsBaseColor", "getMusicContentContainerGradientsBaseColor", "musicContentContainerTopGradientOverlayColor", "getMusicContentContainerTopGradientOverlayColor", "musicContentContainerBottomGradientOverlayColor", "getMusicContentContainerBottomGradientOverlayColor", "LBa/l0;", "floatingElementColorScheme", "getFloatingElementColorScheme", "Lcom/apple/android/music/viewmodel/h;", "systemBarAppearance", "getSystemBarAppearance", "LQj/i0;", "Lcom/apple/android/music/common/MainActivityViewModel$b;", "mutablePlayerSheetSignalChannel", "LQj/i0;", "LQj/n0;", "playerSheetSignalChannel", "LQj/n0;", "getPlayerSheetSignalChannel", "()LQj/n0;", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainActivityViewModel extends com.apple.android.music.common.SystemBarsAwareViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.common.MainActivityViewModel.a Companion = null;
    private static final java.lang.String TAG = "MainActivityViewModel";
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _liveIsConsumptionOnlyResolved;
    private final androidx.lifecycle.MutableLiveData<java.lang.Float> actionBarMainTitleTextSize;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> actionBarTitle;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> actionBarTitleColor;
    private final androidx.lifecycle.MutableLiveData<java.lang.Float> actionBarTitleTranslationY;
    private final androidx.lifecycle.MutableLiveData<Ba.l0> floatingElementColorScheme;
    private final com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1 initializationConditionObserver;
    private final java.util.List<androidx.lifecycle.H<java.lang.Boolean>> initializationConditions;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isBottomGradientVisible;
    private boolean isInitializationComplete;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isTopGradientVisible;
    private final androidx.lifecycle.MutableLiveData<java.lang.String> libraryTabName;
    private final androidx.lifecycle.H<java.lang.Boolean> liveIsConsumptionOnlyResolved;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> musicContentContainerBottomGradientOverlayColor;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> musicContentContainerGradientsBaseColor;
    private final androidx.lifecycle.MutableLiveData<java.lang.Integer> musicContentContainerTopGradientOverlayColor;
    private final Qj.i0<com.apple.android.music.common.MainActivityViewModel.b> mutablePlayerSheetSignalChannel;
    private final Qj.n0<com.apple.android.music.common.MainActivityViewModel.b> playerSheetSignalChannel;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.viewmodel.h> systemBarAppearance;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.music.common.MainActivityViewModel.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.common.MainActivityViewModel.b[] $VALUES = null;
        public static final com.apple.android.music.common.MainActivityViewModel.b COLLAPSE = null;
        public static final com.apple.android.music.common.MainActivityViewModel.b EXPAND = null;

        static {
                com.apple.android.music.common.MainActivityViewModel$b r0 = new com.apple.android.music.common.MainActivityViewModel$b
                java.lang.String r1 = "EXPAND"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.common.MainActivityViewModel.b.EXPAND = r0
                com.apple.android.music.common.MainActivityViewModel$b r1 = new com.apple.android.music.common.MainActivityViewModel$b
                java.lang.String r2 = "COLLAPSE"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.common.MainActivityViewModel.b.COLLAPSE = r1
                com.apple.android.music.common.MainActivityViewModel$b[] r0 = new com.apple.android.music.common.MainActivityViewModel.b[]{r0, r1}
                com.apple.android.music.common.MainActivityViewModel.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.common.MainActivityViewModel.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.common.MainActivityViewModel.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.MainActivityViewModel$b> r0 = com.apple.android.music.common.MainActivityViewModel.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.MainActivityViewModel$b r1 = (com.apple.android.music.common.MainActivityViewModel.b) r1
                return r1
        }

        public static com.apple.android.music.common.MainActivityViewModel.b[] values() {
                com.apple.android.music.common.MainActivityViewModel$b[] r0 = com.apple.android.music.common.MainActivityViewModel.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.MainActivityViewModel$b[] r0 = (com.apple.android.music.common.MainActivityViewModel.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivityViewModel$requestPlayerSheetCollapse$1", f = "MainActivityViewModel.kt", l = {142}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivityViewModel f40546b;

        public c(com.apple.android.music.common.MainActivityViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.MainActivityViewModel.c> r2) {
                r0 = this;
                r0.f40546b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.MainActivityViewModel$c r1 = new com.apple.android.music.common.MainActivityViewModel$c
                com.apple.android.music.common.MainActivityViewModel r0 = r0.f40546b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.MainActivityViewModel$c r0 = (com.apple.android.music.common.MainActivityViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f40545a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.common.MainActivityViewModel r4 = r3.f40546b
                Qj.i0 r4 = com.apple.android.music.common.MainActivityViewModel.access$getMutablePlayerSheetSignalChannel$p(r4)
                com.apple.android.music.common.MainActivityViewModel$b r1 = com.apple.android.music.common.MainActivityViewModel.b.COLLAPSE
                r3.f40545a = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.MainActivityViewModel$requestPlayerSheetExpand$1", f = "MainActivityViewModel.kt", l = {151}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivityViewModel f40548b;

        public d(com.apple.android.music.common.MainActivityViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.MainActivityViewModel.d> r2) {
                r0 = this;
                r0.f40548b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.MainActivityViewModel$d r1 = new com.apple.android.music.common.MainActivityViewModel$d
                com.apple.android.music.common.MainActivityViewModel r0 = r0.f40548b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.MainActivityViewModel$d r0 = (com.apple.android.music.common.MainActivityViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f40547a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.common.MainActivityViewModel r4 = r3.f40548b
                Qj.i0 r4 = com.apple.android.music.common.MainActivityViewModel.access$getMutablePlayerSheetSignalChannel$p(r4)
                com.apple.android.music.common.MainActivityViewModel$b r1 = com.apple.android.music.common.MainActivityViewModel.b.EXPAND
                r3.f40547a = r2
                java.lang.Object r3 = r4.emit(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.common.MainActivityViewModel$a r0 = new com.apple.android.music.common.MainActivityViewModel$a
            r0.<init>()
            com.apple.android.music.common.MainActivityViewModel.Companion = r0
            return
    }

    public MainActivityViewModel(android.app.Application r5) {
            r4 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r5, r0)
            r4.<init>(r5)
            com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1 r0 = new com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1
            r0.<init>(r4)
            r4.initializationConditionObserver = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r0.iterator()
        L18:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r1.next()
            androidx.lifecycle.H r2 = (androidx.lifecycle.H) r2
            com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1 r3 = r4.initializationConditionObserver
            r2.observeForever(r3)
            goto L18
        L2a:
            r4.initializationConditions = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r4._liveIsConsumptionOnlyResolved = r0
            r4.liveIsConsumptionOnlyResolved = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r4.actionBarTitleTranslationY = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            android.content.Context r1 = r5.getApplicationContext()
            r2 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r1 = r1.getColor(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            r4.actionBarTitleColor = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r4.actionBarTitle = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            android.content.Context r5 = r5.getApplicationContext()
            android.content.res.Resources r5 = r5.getResources()
            r1 = 2131166694(0x7f0705e6, float:1.794764E38)
            float r5 = r5.getDimension(r1)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r0.<init>(r5)
            r4.actionBarMainTitleTextSize = r0
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            com.apple.android.music.common.z r0 = com.apple.android.music.common.EnumC3570z.LIBRARY
            java.lang.String r0 = r0.p()
            r5.<init>(r0)
            r4.libraryTabName = r5
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.<init>(r0)
            r4.isTopGradientVisible = r5
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            r5.<init>(r0)
            r4.isBottomGradientVisible = r5
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            r5.<init>()
            r4.musicContentContainerGradientsBaseColor = r5
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            r5.<init>()
            r4.musicContentContainerTopGradientOverlayColor = r5
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            r5.<init>()
            r4.musicContentContainerBottomGradientOverlayColor = r5
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            r5.<init>()
            r4.floatingElementColorScheme = r5
            androidx.lifecycle.MutableLiveData r5 = new androidx.lifecycle.MutableLiveData
            r5.<init>()
            r4.systemBarAppearance = r5
            r5 = 0
            r0 = 0
            r1 = 7
            Qj.o0 r5 = Qj.q0.b(r5, r5, r0, r1)
            r4.mutablePlayerSheetSignalChannel = r5
            Qj.k0 r5 = com.apple.android.music.library3.Q0.e(r5)
            r4.playerSheetSignalChannel = r5
            return
    }

    public static final /* synthetic */ java.util.List access$getInitializationConditions$p(com.apple.android.music.common.MainActivityViewModel r0) {
            java.util.List<androidx.lifecycle.H<java.lang.Boolean>> r0 = r0.initializationConditions
            return r0
    }

    public static final /* synthetic */ Qj.i0 access$getMutablePlayerSheetSignalChannel$p(com.apple.android.music.common.MainActivityViewModel r0) {
            Qj.i0<com.apple.android.music.common.MainActivityViewModel$b> r0 = r0.mutablePlayerSheetSignalChannel
            return r0
    }

    public static final /* synthetic */ void access$setInitializationComplete$p(com.apple.android.music.common.MainActivityViewModel r0, boolean r1) {
            r0.isInitializationComplete = r1
            return
    }

    public final void addInitializationCondition(androidx.lifecycle.H<java.lang.Boolean> r2) {
            r1 = this;
            java.lang.String r0 = "condition"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.common.MainActivityViewModel$initializationConditionObserver$1 r0 = r1.initializationConditionObserver
            r2.observeForever(r0)
            java.util.List<androidx.lifecycle.H<java.lang.Boolean>> r1 = r1.initializationConditions
            r1.add(r2)
            return
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Float> getActionBarMainTitleTextSize() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Float> r0 = r0.actionBarMainTitleTextSize
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.String> getActionBarTitle() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.actionBarTitle
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getActionBarTitleColor() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.actionBarTitleColor
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Float> getActionBarTitleTranslationY() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Float> r0 = r0.actionBarTitleTranslationY
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<Ba.l0> getFloatingElementColorScheme() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<Ba.l0> r0 = r0.floatingElementColorScheme
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.String> getLibraryTabName() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.libraryTabName
            return r0
    }

    public final androidx.lifecycle.H<java.lang.Boolean> getLiveIsConsumptionOnlyResolved() {
            r0 = this;
            androidx.lifecycle.H<java.lang.Boolean> r0 = r0.liveIsConsumptionOnlyResolved
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getMusicContentContainerBottomGradientOverlayColor() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.musicContentContainerBottomGradientOverlayColor
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getMusicContentContainerGradientsBaseColor() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.musicContentContainerGradientsBaseColor
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Integer> getMusicContentContainerTopGradientOverlayColor() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.musicContentContainerTopGradientOverlayColor
            return r0
    }

    public final Qj.n0<com.apple.android.music.common.MainActivityViewModel.b> getPlayerSheetSignalChannel() {
            r0 = this;
            Qj.n0<com.apple.android.music.common.MainActivityViewModel$b> r0 = r0.playerSheetSignalChannel
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.viewmodel.h> getSystemBarAppearance() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.viewmodel.h> r0 = r0.systemBarAppearance
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isBottomGradientVisible() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isBottomGradientVisible
            return r0
    }

    public final boolean isInitializationComplete() {
            r0 = this;
            boolean r0 = r0.isInitializationComplete
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isTopGradientVisible() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.isTopGradientVisible
            return r0
    }

    public final void onConsumptionOnlyResolved() {
            r1 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1._liveIsConsumptionOnlyResolved
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
            return
    }

    public final void requestPlayerSheetCollapse() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.common.MainActivityViewModel$c r1 = new com.apple.android.music.common.MainActivityViewModel$c
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void requestPlayerSheetExpand() {
            r3 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.common.MainActivityViewModel$d r1 = new com.apple.android.music.common.MainActivityViewModel$d
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
