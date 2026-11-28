package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H$¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u001dJ\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\fH\u0014¢\u0006\u0004\b%\u0010\u0010J\u0017\u0010'\u001a\u00020\u000e2\b\b\u0001\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u001dJ\u0019\u0010)\u001a\u00020\u000e2\b\b\u0001\u0010(\u001a\u00020\u0006H\u0004¢\u0006\u0004\b)\u0010\u001dJ\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020.¢\u0006\u0004\b,\u0010/J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u000200¢\u0006\u0004\b,\u00101J\u0015\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u000202¢\u0006\u0004\b,\u00103J\u0015\u0010,\u001a\u00020\u000e2\u0006\u00105\u001a\u000204¢\u0006\u0004\b,\u00106J\u000f\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b:\u0010;J\u0011\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u000e2\u0006\u0010?\u001a\u00020\fH\u0002¢\u0006\u0004\b@\u0010\u0010J\u0017\u0010C\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010\u0010J\u0017\u0010H\u001a\u00020\u000e2\u0006\u0010G\u001a\u00020\u0006H\u0002¢\u0006\u0004\bH\u0010\u001dJ\u0017\u0010J\u001a\u00020\u000e2\u0006\u0010I\u001a\u00020\fH\u0002¢\u0006\u0004\bJ\u0010\u0010J\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u0006H\u0002¢\u0006\u0004\bL\u0010\u001dJ\u0011\u0010N\u001a\u0004\u0018\u00010MH\u0002¢\u0006\u0004\bN\u0010OR(\u0010T\u001a\u0004\u0018\u00010\u00172\b\u0010P\u001a\u0004\u0018\u00010\u00178\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010;R(\u0010Z\u001a\u0004\u0018\u00010U2\b\u0010P\u001a\u0004\u0018\u00010U8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR(\u0010K\u001a\u00020\u00068\u0004@\u0004X\u0085\u000e¢\u0006\u0018\n\u0004\b[\u0010\\\u0012\u0004\b_\u0010`\u001a\u0004\b]\u0010\u000b\"\u0004\b^\u0010\u001dR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020b0a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010d¨\u0006f"}, d2 = {"Lcom/apple/android/music/common/SwipingAddDownloadStateButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getBindingLayoutId", "()I", "", "isItemSelected", "", "setIsItemSelected", "(Z)V", "isShowOffYourPlaylistMode", "setIsShowOffYourPlaylistMode", "isLoading", "setLoading", "isSwipingSupported", "setSwipingActionSupported", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "setMediaEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "buttonDownloadState", "setButtonDownloadState", "(I)V", "contentType", "setContentType", "", "persistentId", "setPersistentId", "(J)V", "isDownloading", "setDownloading", "newState", "setNewState", "state", "setState", "Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;", "e", "onEventMainThread", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonLoadingEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadedEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadEvent;)V", "Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;", "(Lcom/apple/android/music/common/event/AddDownloadStateButtonDownloadingEvent;)V", "Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;", "event", "(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V", "Landroidx/lifecycle/C;", "getParentLifecycleOwner", "()Landroidx/lifecycle/C;", "getMediaEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "enable", "setEnableButton", "", "progress", "setProgress", "(F)V", "isEditMode", "setIsEditMode", "position", "setPosition", "isAddToPlaylist", "setAddMusicToPlaylistMode", "currentState", "setActionEnabled", "Lt8/c;", "getProgressListener", "()Lt8/c;", "value", "a", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getItem", "item", "Landroidx/databinding/ViewDataBinding;", "b", "Landroidx/databinding/ViewDataBinding;", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "binding", "c", "I", "getCurrentState", "setCurrentState", "getCurrentState$annotations", "()V", "Lzh/k;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "getLibraryStateObserver", "()Lzh/k;", "libraryStateObserver", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SwipingAddDownloadStateButton extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f40662L = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Nj.J0 f40663H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.mediaapi.models.MediaEntity f40664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.databinding.ViewDataBinding f40665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.C3528a f40667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f40668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.ref.WeakReference<p398t8.e> f40669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ah.a f40670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.os.Handler f40671h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> f40672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.music.common.G0 f40673k;
    public androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f40674x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Uj.C2505d f40675y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p522zh.k<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.SwipingAddDownloadStateButton f40676a;

        public a(com.apple.android.music.common.SwipingAddDownloadStateButton r1) {
                r0 = this;
                r0.<init>()
                r0.f40676a = r1
                return
        }

        @Override // p522zh.k
        public final void a(Ah.b r2) {
                r1 = this;
                java.lang.String r0 = "d"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.music.common.SwipingAddDownloadStateButton r1 = r1.f40676a
                Ah.a r1 = r1.f40670g
                if (r1 == 0) goto Le
                r1.c(r2)
            Le:
                return
        }

        @Override // p522zh.k
        public final void b() {
                r0 = this;
                int r0 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
                return
        }

        @Override // p522zh.k
        public final void c(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) {
                r1 = this;
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r2
                java.lang.String r0 = "mediaLibraryState"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
                if (r2 != r0) goto L10
                com.apple.android.music.common.SwipingAddDownloadStateButton r1 = r1.f40676a
                r1.j()
            L10:
                return
        }

        @Override // p522zh.k
        public final void onError(java.lang.Throwable r1) {
                r0 = this;
                java.lang.String r0 = "e"
                kotlin.jvm.internal.l.g(r1, r0)
                int r0 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
                r1.toString()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.SwipingAddDownloadStateButton$startListeningLegacyAppEvents$1", f = "SwipingAddDownloadStateButton.kt", l = {639}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.SwipingAddDownloadStateButton f40679c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Nj.G f40680a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.SwipingAddDownloadStateButton f40681b;

            public a(Nj.G r1, com.apple.android.music.common.SwipingAddDownloadStateButton r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f40680a = r1
                    r0.f40681b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    r4 = this;
                    P9.d r5 = (P9.d) r5
                    Nj.G r6 = r4.f40680a
                    boolean r6 = Nj.H.g(r6)
                    if (r6 == 0) goto Lfb
                    com.apple.android.music.common.SwipingAddDownloadStateButton r4 = r4.f40681b
                    boolean r6 = r4.isAttachedToWindow()
                    if (r6 != 0) goto L14
                    goto Lfb
                L14:
                    int r6 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
                    int r6 = r5.f15330a
                    java.lang.Object r6 = r5.f15331b
                    java.util.Objects.toString(r6)
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent
                    r1 = 1
                    if (r0 == 0) goto L31
                    com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r6 = (com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent) r6
                    boolean r5 = r4.i(r6)
                    if (r5 == 0) goto Lf8
                    java.lang.String r5 = r6.f3287a
                    r4.p(r1)
                    goto Lf8
                L31:
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent
                    if (r0 == 0) goto L45
                    com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r6 = (com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent) r6
                    boolean r5 = r4.i(r6)
                    if (r5 == 0) goto Lf8
                    java.lang.String r5 = r6.f3287a
                    r5 = 0
                    r4.setNewState(r5)
                    goto Lf8
                L45:
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.a
                    r2 = 4
                    if (r0 == 0) goto L5f
                    com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a r6 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.a) r6
                    boolean r5 = r4.i(r6)
                    if (r5 != 0) goto L58
                    boolean r5 = r4.h(r6)
                    if (r5 == 0) goto Lf8
                L58:
                    java.lang.String r5 = r6.f3287a
                    r4.setNewState(r2)
                    goto Lf8
                L5f:
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent
                    if (r0 == 0) goto L6a
                    com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r6 = (com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent) r6
                    com.apple.android.music.common.SwipingAddDownloadStateButton.c(r4, r6)
                    goto Lf8
                L6a:
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent
                    if (r0 == 0) goto L84
                    com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent r6 = (com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent) r6
                    boolean r5 = r4.i(r6)
                    if (r5 != 0) goto L7c
                    boolean r5 = r4.h(r6)
                    if (r5 == 0) goto Lf8
                L7c:
                    java.lang.String r5 = r6.f3287a
                    r5 = 3
                    r4.setNewState(r5)
                    goto Lf8
                L84:
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent
                    r3 = 6
                    if (r0 == 0) goto La0
                    com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent r6 = (com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent) r6
                    boolean r5 = r4.i(r6)
                    if (r5 != 0) goto L97
                    boolean r5 = r4.h(r6)
                    if (r5 == 0) goto Lf8
                L97:
                    java.lang.String r5 = r6.f3287a
                    r4.setState(r3)
                    r4.setNewState(r2)
                    goto Lf8
                La0:
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent
                    if (r0 == 0) goto Laa
                    com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r6 = (com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent) r6
                    com.apple.android.music.common.SwipingAddDownloadStateButton.b(r4, r6)
                    goto Lf8
                Laa:
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent
                    if (r0 == 0) goto Lc2
                    com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r6 = (com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent) r6
                    boolean r5 = r4.i(r6)
                    if (r5 != 0) goto Lbc
                    boolean r5 = r4.h(r6)
                    if (r5 == 0) goto Lf8
                Lbc:
                    java.lang.String r5 = r6.f3287a
                    r4.setNewState(r1)
                    goto Lf8
                Lc2:
                    boolean r0 = r6 instanceof com.apple.android.music.medialibrary.actions.AddToLibraryMLAction.AddToLibraryStartMLEvent
                    if (r0 == 0) goto Ld7
                    com.apple.android.music.medialibrary.actions.AddToLibraryMLAction$AddToLibraryStartMLEvent r6 = (com.apple.android.music.medialibrary.actions.AddToLibraryMLAction.AddToLibraryStartMLEvent) r6
                    boolean r5 = r4.i(r6)
                    if (r5 == 0) goto Lf8
                    r4.setState(r3)
                    java.lang.String r5 = r6.f3287a
                    r4.setNewState(r2)
                    goto Lf8
                Ld7:
                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                    java.lang.String r0 = "No handling event. Id: "
                    r4.<init>(r0)
                    int r5 = r5.f15330a
                    r4.append(r5)
                    java.lang.String r5 = " data: "
                    r4.append(r5)
                    r4.append(r6)
                    java.lang.String r4 = r4.toString()
                    java.lang.String r5 = "SwipingAddDownloadStateButton"
                    int r4 = android.util.Log.d(r5, r4)
                    Nj.K.c(r4)
                Lf8:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
                Lfb:
                    int r4 = com.apple.android.music.common.SwipingAddDownloadStateButton.f40662L
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public b(com.apple.android.music.common.SwipingAddDownloadStateButton r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.SwipingAddDownloadStateButton.b> r2) {
                r0 = this;
                r0.f40679c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.common.SwipingAddDownloadStateButton$b r0 = new com.apple.android.music.common.SwipingAddDownloadStateButton$b
                com.apple.android.music.common.SwipingAddDownloadStateButton r1 = r1.f40679c
                r0.<init>(r1, r3)
                r0.f40678b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.SwipingAddDownloadStateButton$b r0 = (com.apple.android.music.common.SwipingAddDownloadStateButton.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f40677a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L11:
                p020ai.r.b(r6)
                goto L35
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f40678b
                Nj.G r6 = (Nj.G) r6
                P9.f r1 = P9.f.f15333a
                r1.getClass()
                Qj.k0 r1 = P9.f.f15343k
                com.apple.android.music.common.SwipingAddDownloadStateButton$b$a r3 = new com.apple.android.music.common.SwipingAddDownloadStateButton$b$a
                com.apple.android.music.common.SwipingAddDownloadStateButton r4 = r5.f40679c
                r3.<init>(r6, r4)
                r5.f40677a = r2
                Qj.i0 r6 = r1.f16132a
                java.lang.Object r5 = r6.collect(r3, r5)
                if (r5 != r0) goto L35
                return r0
            L35:
                ai.h r5 = new ai.h
                r5.<init>()
                throw r5
        }
    }

    public SwipingAddDownloadStateButton(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public SwipingAddDownloadStateButton(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public SwipingAddDownloadStateButton(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            r3 = 100
            r1.f40666c = r3
            r3 = 1
            r1.f40668e = r3
            boolean r4 = r2 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r4 == 0) goto L1e
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            com.apple.android.music.common.activity.BaseActivity r2 = (com.apple.android.music.common.activity.BaseActivity) r2
            t8.e r2 = r2.f41165q0
            r4.<init>(r2)
            r1.f40669f = r4
        L1e:
            r1.setFocusable(r3)
            return
    }

    public /* synthetic */ SwipingAddDownloadStateButton(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.common.SwipingAddDownloadStateButton r0) {
            setBindingComponent$lambda$0(r0)
            return
    }

    public static final void b(com.apple.android.music.common.SwipingAddDownloadStateButton r3, com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r4) {
            boolean r0 = r3.i(r4)
            if (r0 != 0) goto Le
            boolean r0 = r3.h(r4)
            if (r0 == 0) goto Ld
            goto Le
        Ld:
            return
        Le:
            java.lang.String r4 = r4.f3287a
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.f40664a
            r0 = 0
            if (r4 == 0) goto L1e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            if (r4 == 0) goto L1e
            r4.setInMyLibrary(r0)
        L1e:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.f40664a
            if (r4 == 0) goto L2b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            if (r4 == 0) goto L2b
            r4.setDownloaded(r0)
        L2b:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r3.f40664a
            if (r4 == 0) goto L34
            r1 = 0
            r4.setPersistentId(r1)
        L34:
            r3.setActionEnabled(r0)
            r3.setNewState(r0)
            return
    }

    public static final void c(com.apple.android.music.common.SwipingAddDownloadStateButton r4, com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r5) {
            boolean r0 = r4.i(r5)
            if (r0 != 0) goto Le
            boolean r0 = r4.h(r5)
            if (r0 == 0) goto Ld
            goto Le
        Ld:
            return
        Le:
            java.lang.String r5 = r5.f3287a
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f40664a
            r0 = 1
            if (r5 == 0) goto L1e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            if (r5 == 0) goto L1e
            r5.setInMyLibrary(r0)
        L1e:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f40664a
            r1 = 0
            if (r5 == 0) goto L2c
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            if (r5 == 0) goto L2c
            r5.setDownloaded(r1)
        L2c:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f40664a
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.Album
            if (r2 == 0) goto L47
            r2 = 0
            if (r5 == 0) goto L3a
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            goto L3b
        L3a:
            r5 = r2
        L3b:
            boolean r3 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r3 == 0) goto L42
            r2 = r5
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r2
        L42:
            if (r2 == 0) goto L47
            r2.setDownloadedItemCount(r1)
        L47:
            r4.setActionEnabled(r0)
            r4.setNewState(r0)
            return
    }

    public static final void d(com.apple.android.music.common.SwipingAddDownloadStateButton r4, int r5, int r6, long r7) {
            java.lang.String r0 = "button"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.databinding.ViewDataBinding r0 = r4.f40665b
            if (r0 != 0) goto L1e
            android.content.Context r0 = r4.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = r4.getBindingLayoutId()
            q8.W2 r2 = androidx.databinding.g.f30585b
            r3 = 1
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r0, r1, r4, r3, r2)
            r4.f40665b = r0
        L1e:
            android.os.Handler r0 = r4.getHandler()
            if (r0 == 0) goto L2d
            J4.B2 r1 = new J4.B2
            r2 = 2
            r1.<init>(r4, r2)
            r0.post(r1)
        L2d:
            r0 = 0
            r4.setIsEditMode(r0)
            r4.setAddMusicToPlaylistMode(r0)
            r4.setIsItemSelected(r0)
            r4.setPosition(r0)
            r4.setIsShowOffYourPlaylistMode(r0)
            r4.setSwipingActionSupported(r0)
            r4.setButtonDownloadState(r5)
            r4.setContentType(r6)
            r4.setPersistentId(r7)
            return
    }

    public static /* synthetic */ void getCurrentState$annotations() {
            return
    }

    private final p522zh.k<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
            r1 = this;
            com.apple.android.music.common.SwipingAddDownloadStateButton$a r0 = new com.apple.android.music.common.SwipingAddDownloadStateButton$a
            r0.<init>(r1)
            return r0
    }

    private final p398t8.c getProgressListener() {
            r2 = this;
            com.apple.android.music.common.views.a r0 = r2.f40667d
            if (r0 != 0) goto L10
            com.apple.android.music.common.views.a r0 = new com.apple.android.music.common.views.a
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r2)
            r0.<init>(r1)
            r2.f40667d = r0
        L10:
            com.apple.android.music.common.views.a r2 = r2.f40667d
            return r2
    }

    private final void setActionEnabled(int r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto L13
            r0 = 6
            if (r2 != r0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 202(0xca, float:2.83E-43)
            r1.j0(r0, r2)
        L13:
            return
    }

    private final void setAddMusicToPlaylistMode(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 13
            r1.j0(r0, r2)
        Ld:
            return
    }

    private static final void setBindingComponent$lambda$0(com.apple.android.music.common.SwipingAddDownloadStateButton r2) {
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f40664a
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.Song
            if (r1 == 0) goto L11
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.mediaapi.models.Song r0 = (com.apple.android.music.mediaapi.models.Song) r0
            r2.q(r0)
            return
        L11:
            r0 = 0
            r2.p(r0)
            return
    }

    private final void setEnableButton(boolean r2) {
            r1 = this;
            boolean r0 = r1.f40668e
            if (r2 != r0) goto L5
            return
        L5:
            if (r2 == 0) goto Lb
            r1.g()
            goto Le
        Lb:
            r1.e()
        Le:
            r1.f40668e = r2
            return
    }

    private final void setIsEditMode(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 219(0xdb, float:3.07E-43)
            r1.j0(r0, r2)
        Ld:
            return
    }

    private final void setPosition(int r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 336(0x150, float:4.71E-43)
            r1.j0(r0, r2)
        Ld:
            return
    }

    private final void setProgress(float r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0 = 343(0x157, float:4.8E-43)
            r1.j0(r0, r2)
        Ld:
            return
    }

    public void e() {
            r0 = this;
            return
    }

    public void f() {
            r1 = this;
            r0 = 2
            r1.setNewState(r0)
            return
    }

    public void g() {
            r0 = this;
            return
    }

    public final androidx.databinding.ViewDataBinding getBinding() {
            r0 = this;
            androidx.databinding.ViewDataBinding r0 = r0.f40665b
            return r0
    }

    public abstract int getBindingLayoutId();

    public final int getCurrentState() {
            r0 = this;
            int r0 = r0.f40666c
            return r0
    }

    @Override // android.view.View
    public android.os.Handler getHandler() {
            r2 = this;
            android.os.Handler r0 = r2.f40671h
            if (r0 != 0) goto Lf
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.f40671h = r0
        Lf:
            android.os.Handler r2 = r2.f40671h
            return r2
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getItem() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f40664a
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getMediaEntity() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.f40664a
            return r0
    }

    public final androidx.lifecycle.C getParentLifecycleOwner() {
            r0 = this;
            androidx.lifecycle.C r0 = Jc.a.b(r0)
            return r0
    }

    public final boolean h(E9.b r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.f40664a
            if (r0 == 0) goto L2f
            if (r0 == 0) goto L18
            java.lang.Long r0 = r0.getCollectionPersistentId()
            if (r0 != 0) goto Ld
            goto L18
        Ld:
            long r0 = r0.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            goto L2f
        L18:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f40664a
            if (r4 == 0) goto L2f
            long r0 = r5.f3288b
            java.lang.Long r4 = r4.getCollectionPersistentId()
            if (r4 != 0) goto L25
            goto L2f
        L25:
            long r4 = r4.longValue()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L2f
            r4 = 1
            return r4
        L2f:
            r4 = 0
            return r4
    }

    public final boolean i(E9.b r6) {
            r5 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r5.f40664a
            if (r0 == 0) goto L34
            long r1 = r6.f3288b
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L1e
            if (r0 == 0) goto L1e
            java.lang.Long r0 = r0.getPersistentId()
            if (r0 != 0) goto L15
            goto L1e
        L15:
            long r3 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L1e
            goto L32
        L1e:
            java.lang.String r6 = r6.f3287a
            if (r6 == 0) goto L34
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f40664a
            if (r5 == 0) goto L2b
            java.lang.String r5 = r5.getId()
            goto L2c
        L2b:
            r5 = 0
        L2c:
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 == 0) goto L34
        L32:
            r5 = 1
            return r5
        L34:
            r5 = 0
            return r5
    }

    public final void j() {
            r1 = this;
            r0 = 1
            r1.setEnableButton(r0)
            return
    }

    public final void k() {
            r2 = this;
            boolean r0 = r2.f40674x
            if (r0 == 0) goto L5
            goto L1d
        L5:
            r0 = 0
            lh.b r1 = p248lh.b.b()     // Catch: java.lang.Exception -> L1b
            boolean r1 = r1.e(r2)     // Catch: java.lang.Exception -> L1b
            if (r1 != 0) goto L17
            lh.b r1 = p248lh.b.b()     // Catch: java.lang.Exception -> L1b
            r1.j(r0, r2, r0)     // Catch: java.lang.Exception -> L1b
        L17:
            r1 = 1
            r2.f40674x = r1     // Catch: java.lang.Exception -> L1b
            return
        L1b:
            r2.f40674x = r0
        L1d:
            return
    }

    public final void l(com.apple.android.music.mediaapi.models.MediaEntity r2, float r3) {
            r1 = this;
            if (r2 == 0) goto Lf
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto Lf
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            r2.setDownloadProgress(r0)
        Lf:
            r1.setProgress(r3)
            return
    }

    public final void m() {
            r4 = this;
            Uj.d r0 = r4.f40675y
            if (r0 == 0) goto Lc
            boolean r0 = Nj.H.g(r0)
            r1 = 1
            if (r0 != r1) goto Lc
            return
        Lc:
            Xj.c r0 = Nj.Y.f13596a
            Oj.e r0 = Uj.q.f22955a
            Nj.t0 r1 = Nj.C1727u0.c()
            ei.e r0 = r0.plus(r1)
            Uj.d r0 = Nj.H.a(r0)
            r4.f40675y = r0
            com.apple.android.music.common.SwipingAddDownloadStateButton$b r1 = new com.apple.android.music.common.SwipingAddDownloadStateButton$b
            r2 = 0
            r1.<init>(r4, r2)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r2, r2, r1, r3)
            r4.f40663H = r0
            return
    }

    public final void n() {
            r2 = this;
            Nj.J0 r0 = r2.f40663H     // Catch: java.lang.Exception -> L13
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)     // Catch: java.lang.Exception -> L13
        L8:
            r2.f40663H = r1     // Catch: java.lang.Exception -> L13
            Uj.d r0 = r2.f40675y     // Catch: java.lang.Exception -> L13
            if (r0 == 0) goto L11
            Nj.H.d(r0, r1)     // Catch: java.lang.Exception -> L13
        L11:
            r2.f40675y = r1     // Catch: java.lang.Exception -> L13
        L13:
            return
    }

    public final void o() {
            r2 = this;
            r0 = 0
            lh.b r1 = p248lh.b.b()     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L1b
            boolean r1 = r1.e(r2)     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L1b
            if (r1 == 0) goto L15
            lh.b r1 = p248lh.b.b()     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L1b
            r1.l(r2)     // Catch: java.lang.Throwable -> L13 java.lang.Exception -> L1b
            goto L15
        L13:
            r1 = move-exception
            goto L18
        L15:
            r2.f40674x = r0
            return
        L18:
            r2.f40674x = r0
            throw r1
        L1b:
            r2.f40674x = r0
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r3 = this;
            super.onAttachedToWindow()
            r3.k()
            r3.m()
            androidx.lifecycle.C r0 = r3.getParentLifecycleOwner()
            java.util.Objects.toString(r0)
            androidx.lifecycle.C r0 = r3.getParentLifecycleOwner()
            if (r0 != 0) goto L17
            goto L31
        L17:
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r3.f40672j
            if (r1 != 0) goto L31
            com.apple.android.music.common.G0 r1 = new com.apple.android.music.common.G0
            r2 = 0
            r1.<init>(r3, r2)
            r3.f40673k = r1
            androidx.lifecycle.MediatorLiveData r1 = new androidx.lifecycle.MediatorLiveData
            r1.<init>()
            com.apple.android.music.common.G0 r2 = r3.f40673k
            if (r2 == 0) goto L2f
            r1.observe(r0, r2)
        L2f:
            r3.f40672j = r1
        L31:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r3 = this;
            super.onDetachedFromWindow()
            r3.o()
            r3.n()
            r0 = 0
            r3.f40664a = r0
            android.os.Handler r1 = r3.getHandler()
            if (r1 == 0) goto L15
            r1.removeCallbacksAndMessages(r0)
        L15:
            r3.f40671h = r0
            androidx.lifecycle.C r1 = r3.getParentLifecycleOwner()
            if (r1 == 0) goto L28
            com.apple.android.music.common.G0 r1 = r3.f40673k
            if (r1 == 0) goto L28
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r3.f40672j
            if (r2 == 0) goto L28
            r2.removeObserver(r1)
        L28:
            androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r1 = r3.l
            if (r1 == 0) goto L33
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> r2 = r3.f40672j
            if (r2 == 0) goto L33
            r2.removeSource(r1)
        L33:
            r3.l = r0
            r3.f40672j = r0
            r3.f40673k = r0
            com.apple.android.music.common.views.a r1 = r3.f40667d
            if (r1 == 0) goto L40
            com.apple.android.music.download.controller.a.u(r1)
        L40:
            r3.f40667d = r0
            Ah.a r1 = r3.f40670g
            if (r1 == 0) goto L49
            r1.dispose()
        L49:
            r3.f40670g = r0
            androidx.databinding.ViewDataBinding r1 = r3.f40665b
            if (r1 == 0) goto L52
            r1.k0()
        L52:
            r3.f40665b = r0
            java.lang.ref.WeakReference<t8.e> r1 = r3.f40669f
            if (r1 == 0) goto L5b
            r1.clear()
        L5b:
            r3.f40669f = r0
            return
    }

    public final void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto Lc
            goto L16
        Lc:
            boolean r2 = r1.i(r2)
            if (r2 == 0) goto L16
            r2 = 1
            r1.setState(r2)
        L16:
            return
    }

    public final void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto Lc
            goto L29
        Lc:
            boolean r2 = r1.i(r2)
            if (r2 == 0) goto L29
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.f40664a
            if (r2 == 0) goto L25
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r2.getAttributes()
            if (r2 == 0) goto L25
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r2.setDownloadProgress(r0)
        L25:
            r2 = 3
            r1.setState(r2)
        L29:
            return
    }

    public final void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto Lc
            goto L16
        Lc:
            boolean r2 = r1.i(r2)
            if (r2 == 0) goto L16
            r2 = 2
            r1.setState(r2)
        L16:
            return
    }

    public final void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto Lc
            goto L16
        Lc:
            boolean r2 = r1.i(r2)
            if (r2 == 0) goto L16
            r2 = 4
            r1.setState(r2)
        L16:
            return
    }

    public final void onEventMainThread(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r5) {
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r4.isAttachedToWindow()
            if (r0 != 0) goto Lc
            goto L43
        Lc:
            Dh.b r5 = r5.a()
            if (r5 == 0) goto L43
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.f40664a
            if (r0 == 0) goto L43
            t8.c r4 = r4.getProgressListener()     // Catch: java.lang.Exception -> L3f
            if (r4 == 0) goto L43
            com.apple.android.music.download.controller.a r1 = com.apple.android.music.download.controller.a.f43025a     // Catch: java.lang.Exception -> L3f
            r1.getClass()     // Catch: java.lang.Exception -> L3f
            java.lang.Long r0 = r0.getPersistentId()     // Catch: java.lang.Exception -> L3f
            if (r0 != 0) goto L28
            goto L32
        L28:
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L3f
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L34
        L32:
            r0 = 1
            goto L35
        L34:
            r0 = 0
        L35:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Exception -> L3f
            r5.a(r0, r4)     // Catch: java.lang.Exception -> L3f
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L3f
            return
        L3f:
            r4 = move-exception
            r4.getMessage()
        L43:
            return
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int r4) {
            r3 = this;
            super.onWindowVisibilityChanged(r4)
            r0 = 0
            if (r4 != 0) goto L68
            r3.k()
            r3.m()
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            if (r4 == 0) goto L1f
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            boolean r4 = r4.isReady()
            if (r4 == 0) goto L1f
            r4 = 1
            r3.setEnableButton(r4)
            goto L4b
        L1f:
            Ah.a r4 = r3.f40670g
            if (r4 != 0) goto L2a
            Ah.a r4 = new Ah.a
            r4.<init>()
            r3.f40670g = r4
        L2a:
            Ah.a r4 = r3.f40670g
            if (r4 == 0) goto L4b
            zh.k r1 = r3.getLibraryStateObserver()
            Kh.o r0 = F9.o.l(r0, r1)
            J3.j r1 = new J3.j
            r1.<init>()
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Hh.i r0 = r0.j(r1, r2)
            r4.c(r0)
        L4b:
            com.apple.android.music.common.views.a r4 = r3.f40667d
            if (r4 != 0) goto L5b
            com.apple.android.music.common.views.a r4 = new com.apple.android.music.common.views.a
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            r4.<init>(r0)
            r3.f40667d = r4
        L5b:
            com.apple.android.music.common.views.a r4 = r3.f40667d
            com.apple.android.music.download.controller.a.u(r4)
            com.apple.android.music.common.views.a r3 = r3.f40667d
            if (r3 == 0) goto L67
            com.apple.android.music.download.controller.a.q(r3)
        L67:
            return
        L68:
            com.apple.android.music.common.views.a r4 = r3.f40667d
            if (r4 == 0) goto L6f
            com.apple.android.music.download.controller.a.u(r4)
        L6f:
            r3.f40667d = r0
            r3.n()
            r3.o()
            android.os.Handler r4 = r3.getHandler()
            if (r4 == 0) goto L80
            r4.removeCallbacksAndMessages(r0)
        L80:
            r3.f40671h = r0
            Ah.a r4 = r3.f40670g
            if (r4 == 0) goto L89
            r4.dispose()
        L89:
            r3.f40670g = r0
            return
    }

    public final void p(boolean r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.f40664a
            if (r0 == 0) goto L7
            r0.getId()
        L7:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.util.Objects.toString(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.f40664a
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.Song
            if (r1 == 0) goto L18
            if (r5 != 0) goto L18
            goto L99
        L18:
            boolean r5 = r0 instanceof com.apple.android.music.mediaapi.models.Album
            if (r5 == 0) goto L2a
            if (r0 == 0) goto L99
            java.lang.String r5 = r0.getId()
            if (r5 == 0) goto L99
            com.apple.android.music.mediaapi.models.Album r0 = new com.apple.android.music.mediaapi.models.Album
            r0.<init>(r5)
            goto L37
        L2a:
            if (r0 == 0) goto L99
            java.lang.String r5 = r0.getId()
            if (r5 == 0) goto L99
            com.apple.android.music.mediaapi.models.Song r0 = new com.apple.android.music.mediaapi.models.Song
            r0.<init>(r5)
        L37:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r5.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = r5.forEntity(r0)
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r2 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r3}
            java.util.Set r1 = p042bi.n.q0(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = r5.withSources(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r5 = r5.withMergeStrategy(r0)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r5 = r5.build()
            androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r4.l
            if (r0 == 0) goto L79
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> r1 = r4.f40672j
            if (r1 == 0) goto L79
            r1.removeSource(r0)
        L79:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            com.apple.android.music.mediaapi.repository.MediaApiRepository r0 = r0.getInstance()
            androidx.lifecycle.H r5 = r0.queryEntity(r5)
            r4.l = r5
            if (r5 == 0) goto L99
            androidx.lifecycle.MediatorLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> r0 = r4.f40672j
            if (r0 == 0) goto L99
            Ba.f0 r1 = new Ba.f0
            r2 = 4
            r1.<init>(r4, r2)
            com.apple.android.music.common.SwipingAddDownloadStateButton$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.common.SwipingAddDownloadStateButton$sam$androidx_lifecycle_Observer$0
            r4.<init>(r1)
            r0.addSource(r5, r4)
        L99:
            return
    }

    public final void q(com.apple.android.music.mediaapi.models.MediaEntity r12) {
            r11 = this;
            r12.getTitle()
            r12.getId()
            r12.getPersistentId()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.f40664a
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.Album
            if (r1 == 0) goto Lda
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r12.getLibraryAttributes()
            r1 = 0
            if (r0 == 0) goto L1b
            boolean r0 = r0.isDownloaded()
            goto L1c
        L1b:
            r0 = r1
        L1c:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = r12.getLibraryAttributes()
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L2c
            int r2 = r2.getActionButtonState()
            if (r2 != r3) goto L2c
            r2 = r4
            goto L2d
        L2c:
            r2 = r1
        L2d:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r12.getLibraryAttributes()
            boolean r6 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r7 = 0
            if (r6 == 0) goto L39
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r5 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r5
            goto L3a
        L39:
            r5 = r7
        L3a:
            if (r5 == 0) goto L41
            int r5 = r5.getLibraryItemCount()
            goto L42
        L41:
            r5 = r1
        L42:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r12.getLibraryAttributes()
            boolean r8 = r6 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r8 == 0) goto L4d
            r7 = r6
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r7 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r7
        L4d:
            if (r7 == 0) goto L54
            int r6 = r7.getDownloadedItemCount()
            goto L55
        L54:
            r6 = r1
        L55:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r12.getAttributes()
            if (r7 == 0) goto L66
            java.lang.Integer r7 = r7.getTrackCount()
            if (r7 == 0) goto L66
            int r7 = r7.intValue()
            goto L67
        L66:
            r7 = r1
        L67:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r12.getLibraryAttributes()
            r9 = 4
            if (r8 == 0) goto L76
            int r8 = r8.getActionButtonState()
            if (r8 != r9) goto L76
            r8 = r4
            goto L77
        L76:
            r8 = r1
        L77:
            if (r0 != 0) goto L84
            if (r5 <= 0) goto L82
            if (r6 <= 0) goto L82
            if (r5 != r6) goto L82
            if (r5 >= r7) goto L82
            goto L84
        L82:
            r10 = r1
            goto L85
        L84:
            r10 = r4
        L85:
            if (r0 != 0) goto L90
            if (r6 <= 0) goto L8e
            if (r6 != r7) goto L8e
            if (r5 != r7) goto L8e
            goto L90
        L8e:
            r0 = r1
            goto L91
        L90:
            r0 = r4
        L91:
            if (r5 <= 0) goto L99
            if (r7 <= 0) goto L99
            if (r5 >= r7) goto L99
            r6 = r4
            goto L9a
        L99:
            r6 = r1
        L9a:
            if (r5 <= 0) goto La2
            if (r7 <= 0) goto La2
            if (r5 != r7) goto La2
            r5 = r4
            goto La3
        La2:
            r5 = r1
        La3:
            if (r0 != 0) goto Lb7
            if (r10 == 0) goto La8
            goto Lb7
        La8:
            if (r2 == 0) goto Lac
            r1 = r3
            goto Lb8
        Lac:
            if (r6 != 0) goto Lb5
            if (r5 == 0) goto Lb1
            goto Lb5
        Lb1:
            if (r8 == 0) goto Lb8
            r1 = r9
            goto Lb8
        Lb5:
            r1 = r4
            goto Lb8
        Lb7:
            r1 = 3
        Lb8:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.f40664a
            if (r0 == 0) goto Lbf
            r0.getTitle()
        Lbf:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.f40664a
            if (r0 == 0) goto Lc6
            r0.getId()
        Lc6:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.f40664a
            if (r0 == 0) goto Lcd
            r0.getPersistentId()
        Lcd:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r12.getLibraryAttributes()
            if (r12 == 0) goto Ld6
            r12.getInMyLibrary()
        Ld6:
            r11.setNewState(r1)
            return
        Lda:
            com.apple.android.music.download.controller.a r12 = com.apple.android.music.download.controller.a.f43025a
            r12.getClass()
            int r12 = com.apple.android.music.download.controller.a.i(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.f40664a
            if (r0 == 0) goto Lea
            r0.getTitle()
        Lea:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.f40664a
            if (r0 == 0) goto Lf1
            r0.getPersistentId()
        Lf1:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.f40664a
            if (r0 == 0) goto Lfe
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto Lfe
            r0.getInMyLibrary()
        Lfe:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r11.f40664a
            if (r0 == 0) goto L10b
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L10b
            r0.isDownloaded()
        L10b:
            r11.setNewState(r12)
            return
    }

    public final void setButtonDownloadState(int r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 56
            r1.j0(r0, r2)
        Ld:
            return
    }

    public final void setContentType(int r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0 = 93
            r1.j0(r0, r2)
        Ld:
            return
    }

    public final void setCurrentState(int r1) {
            r0 = this;
            r0.f40666c = r1
            return
    }

    public void setDownloading(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L7
            r1 = 2
            r0.setNewState(r1)
            return
        L7:
            com.apple.android.music.common.views.a r1 = r0.f40667d
            if (r1 == 0) goto Le
            com.apple.android.music.download.controller.a.u(r1)
        Le:
            r1 = 0
            r0.f40667d = r1
            return
    }

    public final void setIsItemSelected(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 233(0xe9, float:3.27E-43)
            r1.j0(r0, r2)
        Ld:
            return
    }

    public final void setIsShowOffYourPlaylistMode(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 254(0xfe, float:3.56E-43)
            r1.j0(r0, r2)
        Ld:
            return
    }

    public final void setLoading(boolean r3) {
            r2 = this;
            androidx.databinding.ViewDataBinding r3 = r2.f40665b
            if (r3 == 0) goto Lf
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 343(0x157, float:4.8E-43)
            r3.j0(r1, r0)
        Lf:
            r3 = 2
            r2.setNewState(r3)
            return
    }

    public final void setMediaEntity(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            r2 = this;
            r2.f40664a = r3
            if (r3 == 0) goto L7
            r3.getTitle()
        L7:
            if (r3 == 0) goto Lc
            r3.getId()
        Lc:
            if (r3 == 0) goto L11
            r3.getPersistentId()
        L11:
            if (r3 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r3.getLibraryAttributes()
            if (r0 == 0) goto L1c
            r0.getInMyLibrary()
        L1c:
            if (r3 == 0) goto L27
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r3.getLibraryAttributes()
            if (r0 == 0) goto L27
            r0.isDownloaded()
        L27:
            androidx.databinding.ViewDataBinding r2 = r2.f40665b
            if (r2 == 0) goto L43
            if (r3 == 0) goto L38
            java.lang.Long r3 = r3.getPersistentId()
            if (r3 == 0) goto L38
            long r0 = r3.longValue()
            goto L3a
        L38:
            r0 = 0
        L3a:
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            r0 = 320(0x140, float:4.48E-43)
            r2.j0(r0, r3)
        L43:
            return
    }

    public final void setNewState(int r4) {
            r3 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f40664a
            if (r0 == 0) goto L7
            r0.getTitle()
        L7:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f40664a
            if (r0 == 0) goto L14
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()
            if (r0 == 0) goto L14
            r0.getInMyLibrary()
        L14:
            int r0 = r3.f40666c
            r3.setActionEnabled(r0)
            androidx.databinding.ViewDataBinding r0 = r3.f40665b
            if (r0 == 0) goto L37
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r3.f40664a
            if (r1 == 0) goto L2c
            java.lang.Long r1 = r1.getPersistentId()
            if (r1 == 0) goto L2c
            long r1 = r1.longValue()
            goto L2e
        L2c:
            r1 = 0
        L2e:
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 320(0x140, float:4.48E-43)
            r0.j0(r2, r1)
        L37:
            r3.setButtonDownloadState(r4)
            r3.f40666c = r4
            return
    }

    public final void setPersistentId(long r1) {
            r0 = this;
            androidx.databinding.ViewDataBinding r0 = r0.f40665b
            if (r0 == 0) goto Ld
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r2 = 320(0x140, float:4.48E-43)
            r0.j0(r2, r1)
        Ld:
            return
    }

    public final void setState(int r7) {
            r6 = this;
            int r0 = r6.f40666c
            r1 = 0
            r3 = 320(0x140, float:4.48E-43)
            if (r0 != r7) goto L25
            r6.setActionEnabled(r0)
            androidx.databinding.ViewDataBinding r7 = r6.f40665b
            if (r7 == 0) goto L8d
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.f40664a
            if (r6 == 0) goto L1d
            java.lang.Long r6 = r6.getPersistentId()
            if (r6 == 0) goto L1d
            long r1 = r6.longValue()
        L1d:
            java.lang.Long r6 = java.lang.Long.valueOf(r1)
            r7.j0(r3, r6)
            return
        L25:
            r6.f40666c = r7
            r0 = 1
            r4 = 0
            if (r7 == r0) goto L51
            r5 = 2
            if (r7 == r5) goto L4a
            r5 = 3
            if (r7 == r5) goto L40
            r5 = 4
            if (r7 == r5) goto L38
            r6.setClickable(r4)
            goto L57
        L38:
            r6.setLoading(r0)
            r6.setClickable(r0)
        L3e:
            r4 = r0
            goto L57
        L40:
            r6.setLoading(r4)
            r6.setDownloading(r4)
            r6.setClickable(r4)
            goto L3e
        L4a:
            r6.setDownloading(r0)
            r6.setClickable(r4)
            goto L3e
        L51:
            r6.setLoading(r4)
            r6.setDownloading(r4)
        L57:
            int r7 = r6.f40666c
            r6.setActionEnabled(r7)
            androidx.databinding.ViewDataBinding r7 = r6.f40665b
            if (r7 == 0) goto L75
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r6.f40664a
            if (r5 == 0) goto L6e
            java.lang.Long r5 = r5.getPersistentId()
            if (r5 == 0) goto L6e
            long r1 = r5.longValue()
        L6e:
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r7.j0(r3, r1)
        L75:
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r6.f40664a
            boolean r1 = r7 instanceof com.apple.android.music.mediaapi.models.Album
            r2 = 262(0x106, float:3.67E-43)
            if (r1 != 0) goto L8e
            boolean r7 = r7 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r7 == 0) goto L82
            goto L8e
        L82:
            androidx.databinding.ViewDataBinding r6 = r6.f40665b
            if (r6 == 0) goto L8d
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)
            r6.j0(r2, r7)
        L8d:
            return
        L8e:
            androidx.databinding.ViewDataBinding r7 = r6.f40665b
            if (r7 == 0) goto L97
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r7.j0(r2, r1)
        L97:
            r6.setClickable(r0)
            return
    }

    public final void setSwipingActionSupported(boolean r2) {
            r1 = this;
            androidx.databinding.ViewDataBinding r1 = r1.f40665b
            if (r1 == 0) goto Ld
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0 = 257(0x101, float:3.6E-43)
            r1.j0(r0, r2)
        Ld:
            return
    }
}
