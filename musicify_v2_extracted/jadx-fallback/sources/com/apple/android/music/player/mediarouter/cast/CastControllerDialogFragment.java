package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u00015\b\u0007\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;", "Lcom/google/android/material/bottomsheet/c;", "Lia/a$c;", "<init>", "()V", "", "updateCastInfo", "LJ4/x;", "browser", "updateMediaInfo", "(LJ4/x;)V", "updateSkipForwardButton", "", "playWhenReady", "updatePlayPauseButton", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "getTheme", "()I", "onDestroyView", "Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel$delegate", "Lai/k;", "getMainViewModel", "()Lcom/apple/android/music/common/MainActivityViewModel;", "mainViewModel", "Lq8/C1;", "binding", "Lq8/C1;", "Lce/e;", "castSession", "Lce/e;", "LNj/G;", "workScope", "LNj/G;", "Lz3/F$c;", "mediaBrowserListener", "Lz3/F$c;", "com/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1", "castVolumeListener", "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastControllerDialogFragment extends com.google.android.material.bottomsheet.c implements ia.a.c {
    public static final int $stable = 0;
    public static final com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private p338q8.C1 binding;
    private p060ce.C3205e castSession;
    private final com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 castVolumeListener;
    private final p020ai.k mainViewModel$delegate;
    private final z3.F.c mediaBrowserListener;
    private final Nj.G workScope;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$Companion;", "", "<init>", "()V", "TAG", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5", f = "CastControllerDialogFragment.kt", l = {121}, m = "invokeSuspend")
    public static final class AnonymousClass5 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int label;
        final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment this$0;

        /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
        @p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1", f = "CastControllerDialogFragment.kt", l = {124, 146}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
            java.lang.Object L$0;
            java.lang.Object L$1;
            int label;
            final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment this$0;

            public AnonymousClass1(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.AnonymousClass5.AnonymousClass1> r2) {
                    r0 = this;
                    r0.this$0 = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0 = r0.this$0
                    r1.<init>(r0, r2)
                    return r1
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1 r0 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.AnonymousClass5.AnonymousClass1) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    java.lang.Object r0 = r0.invoke2(r1, r2)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L25
                    if (r1 == r3) goto L19
                    if (r1 != r2) goto L11
                    p020ai.r.b(r8)
                    goto La4
                L11:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L19:
                    java.lang.Object r1 = r7.L$1
                    com.apple.android.music.player.mediarouter.cast.CastManager r1 = (com.apple.android.music.player.mediarouter.cast.CastManager) r1
                    java.lang.Object r4 = r7.L$0
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r4 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment) r4
                    p020ai.r.b(r8)
                    goto L45
                L25:
                    p020ai.r.b(r8)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r8 = r7.this$0
                    android.content.Context r8 = r8.getContext()
                    if (r8 == 0) goto La4
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r4 = r7.this$0
                    com.apple.android.music.player.mediarouter.cast.CastManager$Companion r1 = com.apple.android.music.player.mediarouter.cast.CastManager.Companion
                    com.apple.android.music.player.mediarouter.cast.CastManager r1 = r1.getInstance(r8)
                    r7.L$0 = r4
                    r7.L$1 = r1
                    r7.label = r3
                    java.lang.Object r8 = r1.getCastContext(r7)
                    if (r8 != r0) goto L45
                    goto La3
                L45:
                    J4.x r8 = r4.getMediaBrowser()
                    if (r8 == 0) goto L66
                    z3.F$c r5 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$getMediaBrowserListener$p(r4)
                    r8.m(r5)
                    z3.F$c r5 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$getMediaBrowserListener$p(r4)
                    r8.Y(r5)
                    boolean r5 = r8.getPlayWhenReady()
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updatePlayPauseButton(r4, r5)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updateMediaInfo(r4, r8)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updateSkipForwardButton(r4)
                L66:
                    ce.e r8 = r1.getCurrentCastSession()
                    if (r8 == 0) goto L89
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 r5 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$getCastVolumeListener$p(r4)
                    r8.m(r5)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 r5 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$getCastVolumeListener$p(r4)
                    java.lang.String r6 = "Must be called from the main thread."
                    p283ne.C5538m.d(r6)
                    if (r5 == 0) goto L83
                    java.util.HashSet r6 = r8.f37259d
                    r6.add(r5)
                L83:
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$setCastSession$p(r4, r8)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.access$updateCastInfo(r4)
                L89:
                    Qj.g r8 = r1.getSessionStateFlow()
                    Qj.D r8 = com.apple.android.music.library3.Q0.p(r8, r3)
                    com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3 r1 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3
                    r3 = 0
                    r1.<init>(r4, r3)
                    r7.L$0 = r3
                    r7.L$1 = r3
                    r7.label = r2
                    java.lang.Object r7 = com.apple.android.music.library3.Q0.k(r8, r1, r7)
                    if (r7 != r0) goto La4
                La3:
                    return r0
                La4:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public AnonymousClass5(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.AnonymousClass5> r2) {
                r0 = this;
                r0.this$0 = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5 r1 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5
                com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0 = r0.this$0
                r1.<init>(r0, r2)
                return r1
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5 r0 = (com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.AnonymousClass5) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L36
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r7 = r6.this$0
                androidx.lifecycle.C r7 = r7.getViewLifecycleOwner()
                java.lang.String r1 = "getViewLifecycleOwner(...)"
                kotlin.jvm.internal.l.f(r7, r1)
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.STARTED
                com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1 r3 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1
                com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r4 = r6.this$0
                r5 = 0
                r3.<init>(r4, r5)
                r6.label = r2
                java.lang.Object r6 = androidx.lifecycle.P.b(r7, r1, r3, r6)
                if (r6 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }


    static {
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$Companion r0 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.Companion = r0
            r0 = 8
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.$stable = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment> r1 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.TAG = r0
            return
    }

    public CastControllerDialogFragment() {
            r4 = this;
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r1 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$activityViewModels$default$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$activityViewModels$default$1
            r1.<init>(r4)
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$activityViewModels$default$2 r2 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$activityViewModels$default$2
            r3 = 0
            r2.<init>(r3, r4)
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$activityViewModels$default$3 r3 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$activityViewModels$default$3
            r3.<init>(r4)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r4, r0, r1, r2, r3)
            r4.mainViewModel$delegate = r0
            Nj.L0 r0 = Gj.p.c()
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            r1.getClass()
            Xj.j r1 = Xj.j.f26494b
            java.lang.String r2 = "CastControllerDialogFragment"
            r3 = 1
            Nj.C r1 = r1.v0(r3, r2)
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            Nj.D$a r1 = Nj.D.a.f13561a
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$CoroutineExceptionHandler$1 r2 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$special$$inlined$CoroutineExceptionHandler$1
            r2.<init>(r1)
            ei.e r0 = r0.plus(r2)
            Uj.d r0 = Nj.H.a(r0)
            r4.workScope = r0
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$mediaBrowserListener$1 r0 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$mediaBrowserListener$1
            r0.<init>(r4)
            r4.mediaBrowserListener = r0
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 r0 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1
            r0.<init>(r4)
            r4.castVolumeListener = r0
            return
    }

    public static final /* synthetic */ p060ce.C3205e access$getCastSession$p(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0) {
            ce.e r0 = r0.castSession
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 access$getCastVolumeListener$p(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0) {
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 r0 = r0.castVolumeListener
            return r0
    }

    public static final /* synthetic */ z3.F.c access$getMediaBrowserListener$p(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0) {
            z3.F$c r0 = r0.mediaBrowserListener
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment.TAG
            return r0
    }

    public static final /* synthetic */ void access$setCastSession$p(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, p060ce.C3205e r1) {
            r0.castSession = r1
            return
    }

    public static final /* synthetic */ void access$updateCastInfo(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0) {
            r0.updateCastInfo()
            return
    }

    public static final /* synthetic */ void access$updateMediaInfo(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, J4.C1483x r1) {
            r0.updateMediaInfo(r1)
            return
    }

    public static final /* synthetic */ void access$updatePlayPauseButton(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, boolean r1) {
            r0.updatePlayPauseButton(r1)
            return
    }

    public static final /* synthetic */ void access$updateSkipForwardButton(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0) {
            r0.updateSkipForwardButton()
            return
    }

    public static /* synthetic */ void d1(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, android.view.View r1) {
            onViewCreated$lambda$2(r0, r1)
            return
    }

    public static /* synthetic */ void e1(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, android.view.View r1) {
            onViewCreated$lambda$5(r0, r1)
            return
    }

    public static /* synthetic */ void f1(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, android.view.View r1) {
            onViewCreated$lambda$7(r0, r1)
            return
    }

    public static /* synthetic */ void g1(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, android.view.View r1) {
            onViewCreated$lambda$4(r0, r1)
            return
    }

    private final com.apple.android.music.common.MainActivityViewModel getMainViewModel() {
            r0 = this;
            ai.k r0 = r0.mainViewModel$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            return r0
    }

    private static final void onViewCreated$lambda$2(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, android.view.View r1) {
            J4.x r0 = r0.getMediaBrowser()
            if (r0 == 0) goto L9
            r0.w()
        L9:
            return
    }

    private static final void onViewCreated$lambda$4(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, android.view.View r1) {
            J4.x r0 = r0.getMediaBrowser()
            if (r0 == 0) goto L13
            boolean r1 = r0.getPlayWhenReady()
            if (r1 == 0) goto L10
            r0.pause()
            return
        L10:
            r0.play()
        L13:
            return
    }

    private static final void onViewCreated$lambda$5(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r0, android.view.View r1) {
            J4.x r0 = r0.getMediaBrowser()
            if (r0 == 0) goto L9
            r0.I()
        L9:
            return
    }

    private static final void onViewCreated$lambda$7(com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment r3, android.view.View r4) {
            android.content.Context r4 = r3.getContext()
            if (r4 == 0) goto L49
            ca.a r0 = p056ca.a.f36639b
            if (r0 != 0) goto L30
            java.lang.Class<ca.a> r0 = p056ca.a.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            ca.a r1 = p056ca.a.f36639b     // Catch: java.lang.Throwable -> L28
            if (r1 != 0) goto L2a
            ca.a r1 = new ca.a     // Catch: java.lang.Throwable -> L28
            android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L28
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r4, r2)     // Catch: java.lang.Throwable -> L28
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L28
            p056ca.a.f36639b = r1     // Catch: java.lang.Throwable -> L28
            goto L2a
        L28:
            r3 = move-exception
            goto L2e
        L2a:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)
            goto L30
        L2e:
            monitor-exit(r0)
            throw r3
        L30:
            ca.a r4 = p056ca.a.f36639b
            if (r4 == 0) goto L42
            com.apple.android.music.player.mediarouter.cast.CastManager r4 = r4.f36640a
            r0 = 2
            r4.unselectRoute(r0)
            O4.w r3 = E1.M.g(r3)
            r3.f()
            return
        L42:
            java.lang.String r3 = "instance"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
        L49:
            return
    }

    private final void updateCastInfo() {
            r4 = this;
            ce.e r0 = r4.castSession
            if (r0 == 0) goto Le
            com.google.android.gms.cast.CastDevice r0 = r0.j()
            if (r0 == 0) goto Le
            java.lang.String r0 = r0.f52752d
            if (r0 != 0) goto L10
        Le:
            java.lang.String r0 = ""
        L10:
            q8.C1 r1 = r4.binding
            if (r1 == 0) goto L1b
            com.apple.android.music.common.views.CustomTextView r1 = r1.f69687Z
            if (r1 == 0) goto L1b
            r1.setText(r0)
        L1b:
            ce.e r0 = r4.castSession
            if (r0 == 0) goto L36
            double r0 = r0.l()
            q8.C1 r4 = r4.binding
            if (r4 == 0) goto L36
            android.widget.SeekBar r4 = r4.f69693f0
            if (r4 == 0) goto L36
            r2 = 20
            double r2 = (double) r2
            double r0 = r0 * r2
            int r0 = p347qi.a.a(r0)
            r4.setProgress(r0)
        L36:
            return
    }

    private final void updateMediaInfo(J4.C1483x r4) {
            r3 = this;
            z3.y r4 = r4.i0()
            java.lang.String r0 = "getMediaMetadata(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            r0 = 2132020088(0x7f140b78, float:1.967853E38)
            java.lang.CharSequence r1 = r4.f87169a
            if (r1 == 0) goto L23
            boolean r2 = Gj.A.Q(r1)
            if (r2 == 0) goto L17
            goto L23
        L17:
            q8.C1 r2 = r3.binding
            if (r2 == 0) goto L2e
            com.apple.android.music.common.views.CustomTextView r2 = r2.f69692e0
            if (r2 == 0) goto L2e
            r2.setText(r1)
            goto L2e
        L23:
            q8.C1 r1 = r3.binding
            if (r1 == 0) goto L2e
            com.apple.android.music.common.views.CustomTextView r1 = r1.f69692e0
            if (r1 == 0) goto L2e
            r1.setText(r0)
        L2e:
            java.lang.CharSequence r1 = r4.f87170b
            if (r1 == 0) goto L45
            boolean r2 = Gj.A.Q(r1)
            if (r2 == 0) goto L39
            goto L45
        L39:
            q8.C1 r0 = r3.binding
            if (r0 == 0) goto L50
            com.apple.android.music.common.views.CustomTextView r0 = r0.f69686Y
            if (r0 == 0) goto L50
            r0.setText(r1)
            goto L50
        L45:
            q8.C1 r1 = r3.binding
            if (r1 == 0) goto L50
            com.apple.android.music.common.views.CustomTextView r1 = r1.f69686Y
            if (r1 == 0) goto L50
            r1.setText(r0)
        L50:
            q8.C1 r0 = r3.binding
            if (r0 == 0) goto L64
            android.widget.ImageView r0 = r0.f69685X
            if (r0 == 0) goto L64
            Nj.G r3 = r3.workScope
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1 r1 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$updateMediaInfo$1$1
            r2 = 0
            r1.<init>(r4, r0, r2)
            r4 = 3
            Nj.C1699g.c(r3, r2, r2, r1, r4)
        L64:
            return
    }

    private final void updatePlayPauseButton(boolean r1) {
            r0 = this;
            q8.C1 r0 = r0.binding
            if (r0 == 0) goto L14
            android.widget.ImageView r0 = r0.f69689b0
            if (r0 == 0) goto L14
            if (r1 == 0) goto Le
            r1 = 2131232276(0x7f080614, float:1.8080657E38)
            goto L11
        Le:
            r1 = 2131232277(0x7f080615, float:1.8080659E38)
        L11:
            r0.setImageResource(r1)
        L14:
            return
    }

    private final void updateSkipForwardButton() {
            r1 = this;
            J4.x r0 = r1.getMediaBrowser()
            if (r0 == 0) goto L15
            q8.C1 r1 = r1.binding
            if (r1 == 0) goto L15
            android.widget.ImageView r1 = r1.f69691d0
            if (r1 == 0) goto L15
            boolean r0 = r0.B()
            r1.setEnabled(r0)
        L15:
            return
    }

    @Override // ia.a.c
    public /* bridge */ /* synthetic */ J4.C1483x getMediaBrowser() {
            r0 = this;
            J4.x r0 = super.getMediaBrowser()
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
            r0 = this;
            r0 = 2132082718(0x7f15001e, float:1.9805558E38)
            return r0
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            android.app.Dialog r1 = super.onCreateDialog(r2)
            java.lang.String r2 = "onCreateDialog(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r2 = r1 instanceof com.google.android.material.bottomsheet.b
            if (r2 == 0) goto L11
            r2 = r1
            com.google.android.material.bottomsheet.b r2 = (com.google.android.material.bottomsheet.b) r2
            goto L12
        L11:
            r2 = 0
        L12:
            if (r2 == 0) goto L26
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r2.f54440f
            if (r0 != 0) goto L1b
            r2.e()
        L1b:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r2 = r2.f54440f
            if (r2 == 0) goto L26
            r0 = 3
            r2.M(r0)
            r0 = 1
            r2.f54407l0 = r0
        L26:
            return r1
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
            r2 = this;
            java.lang.String r5 = "inflater"
            kotlin.jvm.internal.l.g(r3, r5)
            q8.W2 r5 = androidx.databinding.g.f30585b
            r0 = 2131558756(0x7f0d0164, float:1.8742837E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r0, r4, r1, r5)
            q8.C1 r3 = (p338q8.C1) r3
            com.apple.android.music.common.MainActivityViewModel r4 = r2.getMainViewModel()
            androidx.lifecycle.MutableLiveData r4 = r4.getLiveNavBarHeight()
            r3.o0(r4)
            r2.binding = r3
            android.view.View r2 = r3.f30564d
            return r2
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r3 = this;
            ce.e r0 = r3.castSession
            if (r0 == 0) goto L9
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$castVolumeListener$1 r1 = r3.castVolumeListener
            r0.m(r1)
        L9:
            r0 = 0
            r3.castSession = r0
            J4.x r1 = r3.getMediaBrowser()
            if (r1 == 0) goto L17
            z3.F$c r2 = r3.mediaBrowserListener
            r1.m(r2)
        L17:
            Nj.G r1 = r3.workScope
            Nj.H.d(r1, r0)
            super.onDestroyView()
            r3.binding = r0
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            q8.C1 r3 = r2.binding
            if (r3 == 0) goto L15
            android.widget.SeekBar r3 = r3.f69693f0
            if (r3 == 0) goto L15
            r4 = 20
            r3.setMax(r4)
        L15:
            q8.C1 r3 = r2.binding
            if (r3 == 0) goto L26
            android.widget.ImageView r3 = r3.f69690c0
            if (r3 == 0) goto L26
            a7.h r4 = new a7.h
            r0 = 2
            r4.<init>(r2, r0)
            r3.setOnClickListener(r4)
        L26:
            q8.C1 r3 = r2.binding
            if (r3 == 0) goto L37
            android.widget.ImageView r3 = r3.f69689b0
            if (r3 == 0) goto L37
            a7.i r4 = new a7.i
            r0 = 1
            r4.<init>(r2, r0)
            r3.setOnClickListener(r4)
        L37:
            q8.C1 r3 = r2.binding
            if (r3 == 0) goto L48
            android.widget.ImageView r3 = r3.f69691d0
            if (r3 == 0) goto L48
            com.apple.android.music.commerce.fragments.W r4 = new com.apple.android.music.commerce.fragments.W
            r0 = 1
            r4.<init>(r2, r0)
            r3.setOnClickListener(r4)
        L48:
            q8.C1 r3 = r2.binding
            if (r3 == 0) goto L58
            com.apple.android.music.common.views.CustomTextButton r3 = r3.f69688a0
            if (r3 == 0) goto L58
            com.apple.android.music.player.mediarouter.cast.a r4 = new com.apple.android.music.player.mediarouter.cast.a
            r4.<init>(r2)
            r3.setOnClickListener(r4)
        L58:
            androidx.lifecycle.C r3 = r2.getViewLifecycleOwner()
            java.lang.String r4 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            androidx.lifecycle.x r3 = E.a.g(r3)
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5 r4 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5
            r0 = 0
            r4.<init>(r2, r0)
            r1 = 3
            Nj.C1699g.c(r3, r0, r0, r4, r1)
            q8.C1 r3 = r2.binding
            if (r3 == 0) goto L7f
            android.widget.SeekBar r3 = r3.f69693f0
            if (r3 == 0) goto L7f
            com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$6 r4 = new com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$6
            r4.<init>(r2)
            r3.setOnSeekBarChangeListener(r4)
        L7f:
            return
    }
}
