package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 l26\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001:\u0001mB7\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013JM\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0014¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u00020\u00192\u0006\u0010)\u001a\u00020(2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020%H\u0002¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u00020\u00192\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b3\u00104J?\u0010<\u001a\u00020\u00192\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u0002072\b\u00109\u001a\u0004\u0018\u00010\u001e2\b\u0010:\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b<\u0010=R\u001a\u0010\t\u001a\u00020\b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u000b\u001a\u00020\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u000b\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\r\u001a\u00020\f8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bE\u0010FR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010GR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010HR$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR*\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010W8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u001b\u0010d\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010#R\u0016\u0010e\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010RR,\u0010j\u001a\u001a\u0012\u0004\u0012\u00020g\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0i0h0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010k¨\u0006p²\u0006\f\u0010o\u001a\u00020n8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;", "Lcom/apple/android/music/common/recyclerview/Typed5EpoxyController;", "Lcom/apple/android/music/library2/I;", "", "Lcom/apple/android/music/library/model/LibrarySections;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/library2/a;", "LQ7/e;", "Le/i;", "context", "Landroidx/lifecycle/C;", "viewLifecycleOwner", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "Lcom/apple/android/music/common/banner/ActionBannerViewModel;", "actionBannerViewModel", "LN8/q;", "metricsProvider", "<init>", "(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;)V", "titles", "displayHeaders", "recentItems", "bannerProgress", "actionBanner", "", "buildModels", "(Lcom/apple/android/music/library2/I;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/library2/a;LQ7/e;)V", "buildPageTitleModel", "(Lcom/apple/android/music/library2/I;)V", "", "getRecentsSectionTitle", "()Ljava/lang/String;", "Lcom/apple/android/music/common/t0;", "createViewController", "()Lcom/apple/android/music/common/t0;", "banner", "", "shouldShowActionBanner", "(LQ7/e;)Z", "Lcom/apple/android/music/k0;", "model", "Landroid/view/View;", "clickedView", "onLinkClicked", "(Lcom/apple/android/music/k0;Landroid/view/View;)V", "Landroid/widget/CompoundButton;", "checkedView", "isChecked", "onLinkChecked", "(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V", "buildBannerModel", "(LQ7/e;)V", "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;", "targetType", "Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;", "actionType", "targetId", "actionContext", "actionUrl", "logMetricsClickEvent", "(Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Le/i;", "getContext", "()Le/i;", "Landroidx/lifecycle/C;", "getViewLifecycleOwner", "()Landroidx/lifecycle/C;", "Lcom/apple/android/music/library2/LibraryViewModel;", "getViewModel", "()Lcom/apple/android/music/library2/LibraryViewModel;", "Lcom/apple/android/music/common/banner/ActionBannerViewModel;", "LN8/q;", "Landroidx/recyclerview/widget/p;", "itemTouchHelper", "Landroidx/recyclerview/widget/p;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/p;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/p;)V", "", "numModelsBeforeLibrarySections", "I", "getNumModelsBeforeLibrarySections", "()I", "setNumModelsBeforeLibrarySections", "(I)V", "Lkotlin/Function0;", "retryLibraryLoad", "Loi/a;", "getRetryLibraryLoad", "()Loi/a;", "setRetryLibraryLoad", "(Loi/a;)V", "Lq8/W2;", "bindingComp", "Lq8/W2;", "viewCtrl$delegate", "Lai/k;", "getViewCtrl", "viewCtrl", "numChecked", "Landroid/util/LruCache;", "", "Landroidx/lifecycle/MutableLiveData;", "", "liveImageUrlsMap", "Landroid/util/LruCache;", "Companion", "a", "Lcom/apple/android/music/common/ActivityViewModel;", "activityViewModel", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LibraryMainContentEpoxyController extends com.apple.android.music.common.recyclerview.Typed5EpoxyController<com.apple.android.music.library2.I, java.util.List<? extends com.apple.android.music.library.model.LibrarySections>, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, com.apple.android.music.library2.C3643a, Q7.e> {
    public static final int $stable = 8;
    public static final com.apple.android.music.library2.LibraryMainContentEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "LibraryMainContentEpoxyController";
    private final com.apple.android.music.common.banner.ActionBannerViewModel actionBannerViewModel;
    private final p338q8.W2 bindingComp;
    private final p089e.i context;
    private androidx.recyclerview.widget.p itemTouchHelper;
    private final android.util.LruCache<java.lang.Long, androidx.lifecycle.MutableLiveData<java.lang.String[]>> liveImageUrlsMap;
    private final N8.q metricsProvider;
    private int numChecked;
    private int numModelsBeforeLibrarySections;
    private p308oi.a<kotlin.Unit> retryLibraryLoad;
    private final p020ai.k viewCtrl$delegate;
    private final androidx.lifecycle.C viewLifecycleOwner;
    private final com.apple.android.music.library2.LibraryViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f44096a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f44097b = null;

        static {
                com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.SHOWS     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.library2.LibraryMainContentEpoxyController.b.f44096a = r0
                Q7.e$a[] r0 = Q7.e.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Q7.e$a r3 = Q7.e.a.MLI_INITIATE_IMPORT     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                Q7.e$a r1 = Q7.e.a.MLI_PROGRESS_INDICATOR     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                Q7.e$a r1 = Q7.e.a.MLI_CONNECTIVITY     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                Q7.e$a r1 = Q7.e.a.MLI_COMPLETION     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                com.apple.android.music.library2.LibraryMainContentEpoxyController.b.f44097b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f44098a;

        public c(p089e.i r1) {
                r0 = this;
                r0.f44098a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                e.i r0 = r0.f44098a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f44099a;

        public d(p089e.i r1) {
                r0 = this;
                r0.f44099a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                e.i r0 = r0.f44099a
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.i f44100a;

        public e(p089e.i r1) {
                r0 = this;
                r0.f44100a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                e.i r0 = r0.f44100a
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    static {
            com.apple.android.music.library2.LibraryMainContentEpoxyController$a r0 = new com.apple.android.music.library2.LibraryMainContentEpoxyController$a
            r0.<init>()
            com.apple.android.music.library2.LibraryMainContentEpoxyController.Companion = r0
            return
    }

    public LibraryMainContentEpoxyController(p089e.i r3, androidx.lifecycle.C r4, com.apple.android.music.library2.LibraryViewModel r5, com.apple.android.music.common.banner.ActionBannerViewModel r6, N8.q r7) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            r2.context = r3
            r2.viewLifecycleOwner = r4
            r2.viewModel = r5
            r2.actionBannerViewModel = r6
            r2.metricsProvider = r7
            q8.W2 r3 = new q8.W2
            r3.<init>()
            r2.bindingComp = r3
            O.l r3 = new O.l
            r4 = 4
            r3.<init>(r2, r4)
            ai.t r3 = p020ai.l.b(r3)
            r2.viewCtrl$delegate = r3
            android.util.LruCache r3 = new android.util.LruCache
            r4 = 66
            r3.<init>(r4)
            r2.liveImageUrlsMap = r3
            return
    }

    public /* synthetic */ LibraryMainContentEpoxyController(p089e.i r2, androidx.lifecycle.C r3, com.apple.android.music.library2.LibraryViewModel r4, com.apple.android.music.common.banner.ActionBannerViewModel r5, N8.q r6, int r7, kotlin.jvm.internal.C5263g r8) {
            r1 = this;
            r8 = r7 & 8
            r0 = 0
            if (r8 == 0) goto L6
            r5 = r0
        L6:
            r7 = r7 & 16
            if (r7 == 0) goto Lb
            r6 = r0
        Lb:
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ boolean a(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C3613k0 r1, android.view.View r2, android.view.MotionEvent r3) {
            boolean r0 = buildModels$lambda$14$lambda$13$lambda$11$lambda$10$lambda$9(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void b(com.apple.android.music.mediaapi.models.MediaEntity r0, com.apple.android.music.library2.LibraryMainContentEpoxyController r1, androidx.lifecycle.MutableLiveData r2, com.apple.android.music.w1 r3, com.airbnb.epoxy.AbstractC3235l.a r4, int r5) {
            buildModels$lambda$24$lambda$23$lambda$22(r0, r1, r2, r3, r4, r5)
            return
    }

    private final void buildBannerModel(Q7.e r8) {
            r7 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            if (r8 == 0) goto L8
            Q7.e$a r3 = r8.f15698a
            goto L9
        L8:
            r3 = r2
        L9:
            if (r3 != 0) goto Ld
            r3 = -1
            goto L15
        Ld:
            int[] r4 = com.apple.android.music.library2.LibraryMainContentEpoxyController.b.f44097b
            int r3 = r3.ordinal()
            r3 = r4[r3]
        L15:
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            if (r3 == r1) goto L11d
            r5 = 2
            r6 = 2131100744(0x7f060448, float:1.7813878E38)
            if (r3 == r5) goto Lce
            r5 = 3
            if (r3 == r5) goto L8e
            r5 = 4
            if (r3 == r5) goto L2e
            if (r8 == 0) goto L2a
            Q7.e$a r2 = r8.f15698a
        L2a:
            java.util.Objects.toString(r2)
            return
        L2e:
            com.apple.android.music.M r2 = new com.apple.android.music.M
            r2.<init>()
            r3 = 2131363739(0x7f0a079b, float:1.8347295E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Number[] r1 = new java.lang.Number[r1]
            r1[r0] = r3
            r2.r(r1)
            e.i r0 = r7.context
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r4)
            r2.t()
            r2.f38080k = r0
            java.lang.String r0 = r8.f15699b
            r2.t()
            r2.l = r0
            r2.t()
            java.lang.String r0 = r8.f15701d
            r2.f38081x = r0
            r2.t()
            java.lang.String r0 = r8.f15702e
            r2.f38082y = r0
            J4.X3 r0 = new J4.X3
            r0.<init>(r8, r7)
            r2.t()
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r2.f38078H = r1
            J4.J0 r0 = new J4.J0
            r0.<init>(r8, r7)
            r2.t()
            com.airbnb.epoxy.q0 r8 = new com.airbnb.epoxy.q0
            r8.<init>(r0)
            r2.f38079L = r8
            J3.j r8 = new J3.j
            r8.<init>()
            r2.f37599h = r8
            r7.add(r2)
            return
        L8e:
            com.apple.android.music.J0 r2 = new com.apple.android.music.J0
            r2.<init>()
            r3 = 2131363741(0x7f0a079d, float:1.83473E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Number[] r1 = new java.lang.Number[r1]
            r1[r0] = r3
            r2.r(r1)
            e.i r0 = r7.context
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r4)
            r2.t()
            r2.f38026k = r0
            java.lang.String r0 = r8.f15699b
            r2.t()
            r2.l = r0
            r2.t()
            java.lang.String r8 = r8.f15701d
            r2.f38027x = r8
            r2.t()
            r2.f38028y = r6
            J3.f r8 = new J3.f
            r8.<init>()
            r2.f37599h = r8
            r7.add(r2)
            return
        Lce:
            com.apple.android.music.O0 r2 = new com.apple.android.music.O0
            r2.<init>()
            r3 = 2131363743(0x7f0a079f, float:1.8347303E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Number[] r1 = new java.lang.Number[r1]
            r1[r0] = r3
            r2.r(r1)
            e.i r0 = r7.context
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r4)
            r2.t()
            r2.f38134k = r0
            java.lang.String r0 = r8.f15699b
            r2.t()
            r2.l = r0
            r2.t()
            java.lang.Float r8 = r8.f15703f
            r2.f38135x = r8
            if (r8 == 0) goto L112
            float r8 = r8.floatValue()
            r0 = 0
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 > 0) goto L10a
            goto L10d
        L10a:
            r6 = 2131099919(0x7f06010f, float:1.7812205E38)
        L10d:
            r2.t()
            r2.f38136y = r6
        L112:
            J3.e r8 = new J3.e
            r8.<init>()
            r2.f37599h = r8
            r7.add(r2)
            return
        L11d:
            com.apple.android.music.n r2 = new com.apple.android.music.n
            r2.<init>()
            r3 = 2131363742(0x7f0a079e, float:1.8347301E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Number[] r1 = new java.lang.Number[r1]
            r1[r0] = r3
            r2.r(r1)
            e.i r0 = r7.context
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r4)
            r2.t()
            r2.f45550k = r0
            e.i r0 = r7.context
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131166712(0x7f0705f8, float:1.7947677E38)
            float r0 = r0.getDimension(r1)
            r2.t()
            r2.l = r0
            e.i r0 = r7.context
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r1)
            r2.t()
            r2.f45551x = r0
            e.i r0 = r7.context
            int r1 = r8.f15700c
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            r2.t()
            r2.f45552y = r0
            e.i r0 = r7.context
            r1 = 2131099777(0x7f060081, float:1.7811917E38)
            int r0 = r0.getColor(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.t()
            r2.f45544H = r0
            r2.t()
            java.lang.String r0 = r8.f15699b
            r2.f45545L = r0
            r2.t()
            java.lang.String r0 = r8.f15701d
            r2.f45546M = r0
            r2.t()
            java.lang.String r0 = r8.f15702e
            r2.f45547Q = r0
            J4.x2 r0 = new J4.x2
            r0.<init>(r8, r7)
            r2.t()
            com.airbnb.epoxy.q0 r1 = new com.airbnb.epoxy.q0
            r1.<init>(r0)
            r2.f45548T = r1
            Nd.j r0 = new Nd.j
            r0.<init>(r7, r8)
            r2.t()
            com.airbnb.epoxy.q0 r8 = new com.airbnb.epoxy.q0
            r8.<init>(r0)
            r2.f45549U = r8
            A.e r8 = new A.e
            r0 = 5
            r8.<init>(r0)
            r2.f37599h = r8
            r7.add(r2)
            return
    }

    private static final void buildBannerModel$lambda$36$lambda$33(Q7.e r6, com.apple.android.music.library2.LibraryMainContentEpoxyController r7, com.apple.android.music.C3830n r8, com.airbnb.epoxy.AbstractC3235l.a r9, android.view.View r10, int r11) {
            oi.a<kotlin.Unit> r8 = r6.f15704g
            if (r8 == 0) goto L7
            r8.invoke()
        L7:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r3 = "GetStarted"
            java.lang.String r4 = "mli_start"
            java.lang.String r5 = r6.f15707j
            r0 = r7
            r0.logMetricsClickEvent(r1, r2, r3, r4, r5)
            com.apple.android.music.common.banner.ActionBannerViewModel r6 = r0.actionBannerViewModel
            if (r6 == 0) goto L1c
            r6.dismissBanner()
        L1c:
            return
    }

    private static final void buildBannerModel$lambda$36$lambda$34(com.apple.android.music.library2.LibraryMainContentEpoxyController r8, Q7.e r9, com.apple.android.music.C3830n r10, com.airbnb.epoxy.AbstractC3235l.a r11, android.view.View r12, int r13) {
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r6 = 16
            r7 = 0
            java.lang.String r3 = "Close"
            java.lang.String r4 = "mli_start"
            r5 = 0
            r0 = r8
            logMetricsClickEvent$default(r0, r1, r2, r3, r4, r5, r6, r7)
            oi.a<kotlin.Unit> r8 = r9.f15705h
            if (r8 == 0) goto L17
            r8.invoke()
        L17:
            return
    }

    private static final int buildBannerModel$lambda$36$lambda$35(int r0, int r1, int r2) {
            return r0
    }

    private static final int buildBannerModel$lambda$39$lambda$38(int r0, int r1, int r2) {
            return r0
    }

    private static final int buildBannerModel$lambda$41$lambda$40(int r0, int r1, int r2) {
            return r0
    }

    private static final void buildBannerModel$lambda$45$lambda$42(Q7.e r8, com.apple.android.music.library2.LibraryMainContentEpoxyController r9, com.apple.android.music.M r10, com.airbnb.epoxy.AbstractC3235l.a r11, android.view.View r12, int r13) {
            oi.a<kotlin.Unit> r10 = r8.f15704g
            if (r10 == 0) goto L7
            r10.invoke()
        L7:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r6 = 16
            r7 = 0
            java.lang.String r3 = r8.f15706i
            java.lang.String r4 = r8.f15708k
            r5 = 0
            r0 = r9
            logMetricsClickEvent$default(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private static final void buildBannerModel$lambda$45$lambda$43(Q7.e r8, com.apple.android.music.library2.LibraryMainContentEpoxyController r9, com.apple.android.music.M r10, com.airbnb.epoxy.AbstractC3235l.a r11, android.view.View r12, int r13) {
            oi.a<kotlin.Unit> r10 = r8.f15705h
            if (r10 == 0) goto L7
            r10.invoke()
        L7:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.banner
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.DISMISS
            r6 = 16
            r7 = 0
            java.lang.String r3 = "Close"
            java.lang.String r4 = r8.f15708k
            r5 = 0
            r0 = r9
            logMetricsClickEvent$default(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private static final int buildBannerModel$lambda$45$lambda$44(int r0, int r1, int r2) {
            return r0
    }

    private static final void buildModels$lambda$14$lambda$13$lambda$11(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            boolean r3 = r2 instanceof p338q8.AbstractC6229z7
            if (r3 == 0) goto L9
            q8.z7 r2 = (p338q8.AbstractC6229z7) r2
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L16
            com.apple.android.music.library2.i r3 = new com.apple.android.music.library2.i
            r3.<init>(r0, r1)
            android.widget.ImageView r0 = r2.f74036Y
            r0.setOnTouchListener(r3)
        L16:
            return
    }

    private static final boolean buildModels$lambda$14$lambda$13$lambda$11$lambda$10$lambda$9(com.apple.android.music.library2.LibraryMainContentEpoxyController r2, com.apple.android.music.C3613k0 r3, android.view.View r4, android.view.MotionEvent r5) {
            int r4 = r5.getActionMasked()
            if (r4 != 0) goto L25
            com.airbnb.epoxy.s r4 = r2.getAdapter()
            com.airbnb.epoxy.h r4 = r4.f37487f
            F.u<com.airbnb.epoxy.J> r4 = r4.f37491a
            long r0 = r3.f37592a
            java.lang.Object r4 = r4.b(r0)
            com.airbnb.epoxy.J r4 = (com.airbnb.epoxy.J) r4
            if (r4 == 0) goto L20
            androidx.recyclerview.widget.p r2 = r2.itemTouchHelper
            if (r2 == 0) goto L25
            r2.t(r4)
            goto L25
        L20:
            com.apple.android.music.library.model.LibrarySections r2 = r3.l
            java.util.Objects.toString(r2)
        L25:
            r2 = 1
            return r2
    }

    private static final int buildModels$lambda$14$lambda$13$lambda$12(int r0, int r1, int r2) {
            return r0
    }

    private static final void buildModels$lambda$14$lambda$13$lambda$7(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            kotlin.jvm.internal.l.d(r1)
            kotlin.jvm.internal.l.d(r3)
            r0.onLinkClicked(r1, r3)
            return
    }

    private static final void buildModels$lambda$14$lambda$13$lambda$8(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.widget.CompoundButton r3, boolean r4, int r5) {
            kotlin.jvm.internal.l.d(r1)
            kotlin.jvm.internal.l.d(r3)
            r0.onLinkChecked(r1, r3, r4)
            return
    }

    private static final int buildModels$lambda$16$lambda$15(int r0, int r1, int r2) {
            return r0
    }

    private static final void buildModels$lambda$24$lambda$23$lambda$22(com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.library2.LibraryMainContentEpoxyController r8, androidx.lifecycle.MutableLiveData r9, com.apple.android.music.w1 r10, com.airbnb.epoxy.AbstractC3235l.a r11, int r12) {
            r10 = 0
            if (r11 == 0) goto L6
            androidx.databinding.ViewDataBinding r11 = r11.f37500a
            goto L7
        L6:
            r11 = r10
        L7:
            boolean r0 = r11 instanceof p338q8.Oe
            if (r0 == 0) goto Le
            q8.Oe r11 = (p338q8.Oe) r11
            goto Lf
        Le:
            r11 = r10
        Lf:
            if (r11 == 0) goto L43
            java.lang.Long r0 = r7.getPersistentId()
            if (r0 == 0) goto L31
            androidx.lifecycle.C r0 = r8.viewLifecycleOwner
            r11.g0(r0)
            r0 = 0
            com.apple.android.music.model.CollectionItemView r2 = r7.toCollectionItemView(r10, r0)
            if (r2 == 0) goto L31
            com.apple.android.music.model.extensions.DelegatingCollectionItemView r1 = new com.apple.android.music.model.extensions.DelegatingCollectionItemView
            r6 = 0
            r4 = 0
            r5 = 4
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.android.music.common.N r9 = com.apple.android.music.common.N.INSTANCE
            r9.w(r1)
        L31:
            com.apple.android.music.library2.g r9 = new com.apple.android.music.library2.g
            r9.<init>(r8, r7, r12)
            androidx.constraintlayout.widget.ConstraintLayout r10 = r11.f70769a0
            r10.setOnClickListener(r9)
            com.apple.android.music.library2.h r9 = new com.apple.android.music.library2.h
            r9.<init>(r8, r7, r12)
            r10.setOnLongClickListener(r9)
        L43:
            return
    }

    private static final void buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19(com.apple.android.music.library2.LibraryMainContentEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            com.apple.android.music.common.t0 r1 = r1.getViewCtrl()
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            r1.j(r2, r4, r3, r0)
            return
    }

    private static final boolean buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(com.apple.android.music.library2.LibraryMainContentEpoxyController r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3, android.view.View r4) {
            com.apple.android.music.library2.LibraryViewModel r0 = r1.viewModel
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            boolean r0 = r0.isAddMusicMode()
            if (r0 != 0) goto L1d
            com.apple.android.music.common.t0 r1 = r1.getViewCtrl()
            kotlin.jvm.internal.l.d(r4)
            r0 = 0
            boolean r1 = r1.q(r2, r4, r3, r0)
            return r1
        L1d:
            r1 = 0
            return r1
    }

    private static final void buildModels$lambda$4$lambda$1(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C4035q0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            oi.a<kotlin.Unit> r0 = r0.retryLibraryLoad
            if (r0 == 0) goto L7
            r0.invoke()
        L7:
            return
    }

    private static final void buildModels$lambda$4$lambda$2(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C4035q0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            com.apple.android.music.library2.LibraryViewModel r1 = r0.viewModel
            r2 = 1
            r1.setIgnoreAllLibraryImportUpdates(r2)
            com.apple.android.music.library2.LibraryViewModel r0 = r0.viewModel
            r1 = 0
            r0.notifyProgressBannerChanged(r1)
            return
    }

    private static final int buildModels$lambda$4$lambda$3(int r0, int r1, int r2) {
            return r0
    }

    private static final int buildModels$lambda$6$lambda$5(int r0, int r1, int r2) {
            return r0
    }

    private static final int buildPageTitleModel$lambda$31$lambda$25(int r0, int r1, int r2) {
            return r0
    }

    private static final void buildPageTitleModel$lambda$31$lambda$30(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.InterfaceC3586e0 r1, com.apple.android.music.C3589f0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            boolean r3 = r2 instanceof p338q8.AbstractC6042o6
            if (r3 == 0) goto L9
            q8.o6 r2 = (p338q8.AbstractC6042o6) r2
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L17
            com.apple.android.music.common.activity.e r3 = new com.apple.android.music.common.activity.e
            r4 = 1
            r3.<init>(r0, r4, r1)
            com.apple.android.music.common.views.CustomTextView r0 = r2.f73117a0
            r0.setOnClickListener(r3)
        L17:
            return
    }

    private static final void buildPageTitleModel$lambda$31$lambda$30$lambda$29$lambda$28(com.apple.android.music.library2.LibraryMainContentEpoxyController r9, com.apple.android.music.InterfaceC3586e0 r10, android.view.View r11) {
            com.apple.android.music.library2.LibraryViewModel r10 = r9.viewModel
            androidx.lifecycle.H r10 = r10.getTitlesLiveResult()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.library2.I r10 = (com.apple.android.music.library2.I) r10
            if (r10 == 0) goto L27
            r11 = 1
            boolean r10 = r10.f44062b
            if (r10 == 0) goto L19
            com.apple.android.music.library2.LibraryViewModel r0 = r9.viewModel
            r1 = 0
            com.apple.android.music.library2.LibraryViewModel.commitChangesToLibrarySections$default(r0, r1, r11, r1)
        L19:
            com.apple.android.music.library2.LibraryViewModel r2 = r9.viewModel
            r3 = r10 ^ 1
            r7 = 8
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            com.apple.android.music.library2.LibraryViewModel.notifyModeChanged$default(r2, r3, r4, r5, r6, r7, r8)
            return
        L27:
            com.apple.android.music.library2.LibraryViewModel r9 = r9.viewModel
            com.apple.android.music.library.model.LibraryState r10 = com.apple.android.music.library.model.LibraryState.NORMAL
            com.apple.android.music.library.model.LibraryStateInterpretor$State r10 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r10)
            java.lang.String r11 = "generateState(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            r9.notifyModeChanged(r10)
            return
    }

    public static /* synthetic */ void c(Q7.e r0, com.apple.android.music.library2.LibraryMainContentEpoxyController r1, com.apple.android.music.M r2, com.airbnb.epoxy.AbstractC3235l.a r3, android.view.View r4, int r5) {
            buildBannerModel$lambda$45$lambda$43(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ int d(int r0, int r1, int r2) {
            int r0 = buildBannerModel$lambda$36$lambda$35(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ int e(int r0, int r1, int r2) {
            int r0 = buildBannerModel$lambda$39$lambda$38(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ int f(int r0, int r1, int r2) {
            int r0 = buildBannerModel$lambda$45$lambda$44(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ void g(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$19(r0, r1, r2, r3)
            return
    }

    private final com.apple.android.music.common.C3492t0 getViewCtrl() {
            r0 = this;
            ai.k r0 = r0.viewCtrl$delegate
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.t0 r0 = (com.apple.android.music.common.C3492t0) r0
            return r0
    }

    public static /* synthetic */ int h(int r0, int r1, int r2) {
            int r0 = buildPageTitleModel$lambda$31$lambda$25(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ void i(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$14$lambda$13$lambda$11(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ int j(int r0, int r1, int r2) {
            int r0 = buildModels$lambda$6$lambda$5(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ void k(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C3589f0 r1, com.apple.android.music.C3589f0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            buildPageTitleModel$lambda$31$lambda$30(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void l(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            buildModels$lambda$14$lambda$13$lambda$7(r0, r1, r2, r3, r4)
            return
    }

    private final void logMetricsClickEvent(com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r12, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r13, java.lang.String r14, java.lang.String r15, java.lang.String r16) {
            r11 = this;
            N8.q r0 = r11.metricsProvider
            if (r0 == 0) goto L13
            r7 = 0
            r9 = 0
            r5 = 0
            r6 = 0
            r10 = 512(0x200, float:7.17E-43)
            r1 = r12
            r2 = r13
            r3 = r14
            r8 = r15
            r4 = r16
            com.apple.android.music.metrics.c.h(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L13:
            return
    }

    public static /* synthetic */ void logMetricsClickEvent$default(com.apple.android.music.library2.LibraryMainContentEpoxyController r6, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r7, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L11
            r12 = r12 & 16
            if (r12 == 0) goto L7
            r11 = 0
        L7:
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.logMetricsClickEvent(r1, r2, r3, r4, r5)
            return
        L11:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: logMetricsClickEvent"
            r6.<init>(r7)
            throw r6
    }

    public static /* synthetic */ boolean m(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, android.view.View r3) {
            boolean r0 = buildModels$lambda$24$lambda$23$lambda$22$lambda$21$lambda$20(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ void n(Q7.e r1, com.apple.android.music.library2.LibraryMainContentEpoxyController r2, com.apple.android.music.C3830n r3, com.airbnb.epoxy.AbstractC3235l.a r4, android.view.View r5, int r6) {
            r0 = r2
            r2 = r1
            r1 = r0
            buildBannerModel$lambda$36$lambda$34(r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ int o(int r0, int r1, int r2) {
            int r0 = buildModels$lambda$14$lambda$13$lambda$12(r0, r1, r2)
            return r0
    }

    private final void onLinkChecked(com.apple.android.music.C3613k0 r3, android.widget.CompoundButton r4, boolean r5) {
            r2 = this;
            int r0 = r2.numChecked
            r1 = 1
            if (r0 > r1) goto L3a
            if (r5 == 0) goto L8
            goto L3a
        L8:
            r4.setChecked(r1)
            android.content.Context r2 = r4.getContext()
            boolean r3 = r2 instanceof android.view.ContextThemeWrapper
            r5 = 0
            if (r3 == 0) goto L17
            android.view.ContextThemeWrapper r2 = (android.view.ContextThemeWrapper) r2
            goto L18
        L17:
            r2 = r5
        L18:
            if (r2 == 0) goto L20
            android.content.Context r2 = r2.getBaseContext()
            if (r2 != 0) goto L24
        L20:
            android.content.Context r2 = r4.getContext()
        L24:
            androidx.appcompat.app.d$a r3 = new androidx.appcompat.app.d$a
            r3.<init>(r2)
            r2 = 2132018718(0x7f14061e, float:1.967575E38)
            r3.a(r2)
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            androidx.appcompat.app.d$a r2 = r3.setPositiveButton(r2, r5)
            r2.d()
            return
        L3a:
            com.apple.android.music.library.model.LibrarySections r4 = r3.l
            r4.setEnabled(r5)
            com.apple.android.music.library2.LibraryViewModel r2 = r2.viewModel
            r2.refreshHeaders()
            com.apple.android.music.library.model.LibrarySections r2 = r3.l
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r2 != r3) goto L4d
            p202ja.Y.s()
        L4d:
            return
    }

    private final void onLinkClicked(com.apple.android.music.C3613k0 r11, android.view.View r12) {
            r10 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r10.viewModel
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r2 = 1
            if (r0 == r1) goto Led
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            com.apple.android.music.library.model.LibrarySections r1 = r11.l
            if (r1 != 0) goto L16
            r1 = -1
            goto L1e
        L16:
            int[] r3 = com.apple.android.music.library2.LibraryMainContentEpoxyController.b.f44096a
            int r1 = r1.ordinal()
            r1 = r3[r1]
        L1e:
            java.lang.String r3 = "intent_key_library_downloaded_music"
            java.lang.String r4 = "intent_destination_id"
            if (r1 == r2) goto L4e
            r6 = 2
            r7 = 0
            if (r1 == r6) goto L3b
            r1 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            r5.putInt(r4, r1)
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r0 == r1) goto L36
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r0 != r1) goto L37
        L36:
            r7 = r2
        L37:
            r5.putBoolean(r3, r7)
            goto L88
        L3b:
            r1 = 2131363549(0x7f0a06dd, float:1.834691E38)
            r5.putInt(r4, r1)
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.DOWNLOADED_MUSIC
            if (r0 == r1) goto L49
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r0 != r1) goto L4a
        L49:
            r7 = r2
        L4a:
            r5.putBoolean(r3, r7)
            goto L88
        L4e:
            r1 = 2131361905(0x7f0a0071, float:1.8343576E38)
            r5.putInt(r4, r1)
            r5.putBoolean(r3, r2)
            com.apple.android.music.library2.LibraryViewModel r1 = r10.viewModel
            boolean r1 = r1.isDownloadedMusicMode()
            if (r1 != 0) goto L88
            e.i r1 = r10.context
            com.apple.android.music.library2.LibraryMainContentEpoxyController$c r3 = new com.apple.android.music.library2.LibraryMainContentEpoxyController$c
            r3.<init>(r1)
            androidx.lifecycle.d0 r6 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r7 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r8 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r7 = r7.b(r8)
            com.apple.android.music.library2.LibraryMainContentEpoxyController$d r8 = new com.apple.android.music.library2.LibraryMainContentEpoxyController$d
            r8.<init>(r1)
            com.apple.android.music.library2.LibraryMainContentEpoxyController$e r9 = new com.apple.android.music.library2.LibraryMainContentEpoxyController$e
            r9.<init>(r1)
            r6.<init>(r7, r8, r3, r9)
            com.apple.android.music.common.ActivityViewModel r1 = onLinkClicked$lambda$32(r6)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r6 = 70
            r1.notifyEvent(r6, r3)
        L88:
            android.content.Context r1 = r12.getContext()
            com.apple.android.music.library.model.LibrarySections r3 = r11.l
            int r3 = r3.getTitleResourceId()
            java.lang.String r1 = r1.getString(r3)
            java.lang.String r3 = "intent_key_library_detail_title"
            r5.putString(r3, r1)
            com.apple.android.music.library.model.LibrarySections r1 = r11.l
            int r1 = r1.getPosition()
            java.lang.String r3 = "intent_key_library_detail_pagetype_position"
            r5.putInt(r3, r1)
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST
            if (r0 == r1) goto Lca
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC
            if (r0 != r1) goto Laf
            goto Lca
        Laf:
            android.content.Context r10 = r12.getContext()
            com.apple.android.music.model.CommonHeaderCollectionItem r0 = new com.apple.android.music.model.CommonHeaderCollectionItem
            android.content.Context r1 = r12.getContext()
            com.apple.android.music.library.model.LibrarySections r11 = r11.l
            int r11 = r11.getTitleResourceId()
            java.lang.String r11 = r1.getString(r11)
            r0.<init>(r11)
            com.apple.android.music.metrics.b.C(r10, r0)
            goto Lda
        Lca:
            java.lang.String r11 = "intent_key_library_add_music"
            r5.putBoolean(r11, r2)
            com.apple.android.music.common.t0 r10 = r10.getViewCtrl()
            int r10 = r10.f41696c
            java.lang.String r11 = "intent_key_playlist_track_count"
            r5.putInt(r11, r10)
        Lda:
            O4.w r3 = O4.Q.a(r12)
            r10 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r4 = r5.getInt(r4, r10)
            r6 = 0
            r7 = 0
            r8 = 12
            M9.p.p(r3, r4, r5, r6, r7, r8)
            return
        Led:
            int r0 = r10.numChecked
            if (r0 > r2) goto L115
            com.apple.android.music.library.model.LibrarySections r0 = r11.l
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto Lfa
            goto L115
        Lfa:
            androidx.appcompat.app.d$a r10 = new androidx.appcompat.app.d$a
            android.content.Context r11 = r12.getContext()
            r10.<init>(r11)
            r11 = 2132018718(0x7f14061e, float:1.967575E38)
            r10.a(r11)
            r11 = 2132019111(0x7f1407a7, float:1.9676548E38)
            r12 = 0
            androidx.appcompat.app.d$a r10 = r10.setPositiveButton(r11, r12)
            r10.d()
            return
        L115:
            com.apple.android.music.library.model.LibrarySections r12 = r11.l
            boolean r0 = r12.isEnabled()
            r0 = r0 ^ r2
            r12.setEnabled(r0)
            com.apple.android.music.library2.LibraryViewModel r10 = r10.viewModel
            r10.refreshHeaders()
            com.apple.android.music.library.model.LibrarySections r10 = r11.l
            com.apple.android.music.library.model.LibrarySections r11 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r10 != r11) goto L12d
            p202ja.Y.s()
        L12d:
            return
    }

    private static final com.apple.android.music.common.ActivityViewModel onLinkClicked$lambda$32(p020ai.k<? extends com.apple.android.music.common.ActivityViewModel> r0) {
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.common.ActivityViewModel r0 = (com.apple.android.music.common.ActivityViewModel) r0
            return r0
    }

    public static /* synthetic */ void p(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.widget.CompoundButton r3, boolean r4, int r5) {
            buildModels$lambda$14$lambda$13$lambda$8(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void q(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.InterfaceC3586e0 r1, android.view.View r2) {
            buildPageTitleModel$lambda$31$lambda$30$lambda$29$lambda$28(r0, r1, r2)
            return
    }

    public static /* synthetic */ int r(int r0, int r1, int r2) {
            int r0 = buildModels$lambda$16$lambda$15(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ void s(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C4035q0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            buildModels$lambda$4$lambda$1(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ void t(Q7.e r0, com.apple.android.music.library2.LibraryMainContentEpoxyController r1, com.apple.android.music.C3830n r2, com.airbnb.epoxy.AbstractC3235l.a r3, android.view.View r4, int r5) {
            buildBannerModel$lambda$36$lambda$33(r0, r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.common.C3492t0 u(com.apple.android.music.library2.LibraryMainContentEpoxyController r0) {
            com.apple.android.music.common.t0 r0 = viewCtrl_delegate$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ int v(int r0, int r1, int r2) {
            int r0 = buildModels$lambda$4$lambda$3(r0, r1, r2)
            return r0
    }

    private static final com.apple.android.music.common.C3492t0 viewCtrl_delegate$lambda$0(com.apple.android.music.library2.LibraryMainContentEpoxyController r0) {
            com.apple.android.music.common.t0 r0 = r0.createViewController()
            return r0
    }

    public static /* synthetic */ void w(com.apple.android.music.library2.LibraryMainContentEpoxyController r0, com.apple.android.music.C4035q0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            buildModels$lambda$4$lambda$2(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ int x(int r0, int r1, int r2) {
            int r0 = buildBannerModel$lambda$41$lambda$40(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ void y(Q7.e r0, com.apple.android.music.library2.LibraryMainContentEpoxyController r1, com.apple.android.music.M r2, com.airbnb.epoxy.AbstractC3235l.a r3, android.view.View r4, int r5) {
            buildBannerModel$lambda$45$lambda$42(r0, r1, r2, r3, r4, r5)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(com.apple.android.music.library2.I r11, java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r12, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r13, com.apple.android.music.library2.C3643a r14, Q7.e r15) {
            r10 = this;
            r0 = 8
            r1 = 1
            r2 = 2
            r10.buildPageTitleModel(r11)
            if (r14 == 0) goto L50
            com.apple.android.music.q0 r3 = new com.apple.android.music.q0
            r3.<init>()
            java.lang.String r4 = "library-update-banner"
            r3.p(r4)
            java.lang.String r4 = r14.f44234a
            r3.t()
            r3.f47976k = r4
            r3.t()
            java.lang.Float r4 = r14.f44235b
            r3.l = r4
            r3.t()
            java.lang.String r4 = r14.f44236c
            r3.f47977x = r4
            J4.m1 r4 = new J4.m1
            r4.<init>(r10, r2)
            r3.t()
            com.airbnb.epoxy.q0 r5 = new com.airbnb.epoxy.q0
            r5.<init>(r4)
            r3.f47978y = r5
            J4.K r4 = new J4.K
            r4.<init>(r10, r2)
            r3.t()
            com.airbnb.epoxy.q0 r2 = new com.airbnb.epoxy.q0
            r2.<init>(r4)
            r3.f47975H = r2
            J4.w1 r2 = new J4.w1
            r2.<init>()
            r3.f37599h = r2
            r10.add(r3)
        L50:
            if (r14 != 0) goto L63
            if (r11 == 0) goto L59
            boolean r14 = r11.f44062b
            if (r14 != r1) goto L59
            goto L63
        L59:
            boolean r14 = r10.shouldShowActionBanner(r15)
            if (r14 == 0) goto L63
            r10.buildBannerModel(r15)
            goto L8a
        L63:
            com.apple.android.music.V r14 = new com.apple.android.music.V
            r14.<init>()
            java.lang.String r15 = "header-divider"
            r14.p(r15)
            e.i r15 = r10.context
            android.content.res.Resources r15 = r15.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r15 = r15.getDimension(r2)
            r14.O(r15)
            r14.N(r15)
            I3.d r15 = new I3.d
            r15.<init>()
            r14.f37599h = r15
            r10.add(r14)
        L8a:
            r14 = 0
            r10.numChecked = r14
            r15 = 0
            if (r12 == 0) goto L143
            r2 = r12
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r3 = r14
        L98:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L143
            java.lang.Object r4 = r2.next()
            int r5 = r3 + 1
            if (r3 < 0) goto L13f
            com.apple.android.music.library.model.LibrarySections r4 = (com.apple.android.music.library.model.LibrarySections) r4
            if (r3 != 0) goto Lb0
            int r6 = r10.getModelCountBuiltSoFar()
            r10.numModelsBeforeLibrarySections = r6
        Lb0:
            boolean r6 = r4.isEnabled()
            if (r6 == 0) goto Lbb
            int r6 = r10.numChecked
            int r6 = r6 + r1
            r10.numChecked = r6
        Lbb:
            com.apple.android.music.k0 r6 = new com.apple.android.music.k0
            r6.<init>()
            int r7 = r4.getPosition()
            java.lang.String r8 = r4.name()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r7)
            java.lang.String r7 = "-"
            r9.append(r7)
            r9.append(r8)
            java.lang.String r7 = r9.toString()
            r6.p(r7)
            r6.t()
            r6.l = r4
            int r7 = p042bi.o.s(r12)
            if (r3 != r7) goto Lec
            r3 = r1
            goto Led
        Lec:
            r3 = r14
        Led:
            r6.t()
            r6.f43600x = r3
            if (r11 == 0) goto Lfa
            boolean r3 = r11.f44062b
            if (r3 != r1) goto Lfa
            r3 = r1
            goto Lfb
        Lfa:
            r3 = r14
        Lfb:
            r6.t()
            r6.f43601y = r3
            boolean r3 = r4.isEnabled()
            r6.t()
            r6.f43595H = r3
            J4.S r3 = new J4.S
            r3.<init>(r10, r0)
            r6.t()
            com.airbnb.epoxy.q0 r4 = new com.airbnb.epoxy.q0
            r4.<init>(r3)
            r6.f43597M = r4
            G8.i r3 = new G8.i
            r4 = 4
            r3.<init>(r10, r4)
            r6.t()
            com.airbnb.epoxy.p0 r4 = new com.airbnb.epoxy.p0
            r4.<init>(r3)
            r6.f43598Q = r4
            J4.U r3 = new J4.U
            r3.<init>(r10)
            r6.t()
            r6.f43599k = r3
            J3.r r3 = new J3.r
            r3.<init>()
            r6.f37599h = r3
            r10.add(r6)
            r3 = r5
            goto L98
        L13f:
            p042bi.o.z()
            throw r15
        L143:
            if (r11 == 0) goto L26b
            boolean r11 = r11.f44062b
            if (r11 != 0) goto L26b
            r11 = r13
            java.util.Collection r11 = (java.util.Collection) r11
            if (r11 == 0) goto L175
            boolean r11 = r11.isEmpty()
            if (r11 == 0) goto L155
            goto L175
        L155:
            com.apple.android.music.F0 r11 = new com.apple.android.music.F0
            r11.<init>()
            java.lang.String r12 = "librarySection:RECENTLY_ADDED:title"
            r11.p(r12)
            android.text.SpannableString r12 = new android.text.SpannableString
            java.lang.String r2 = r10.getRecentsSectionTitle()
            r12.<init>(r2)
            r11.O(r12)
            I.W r12 = new I.W
            r12.<init>(r0)
            r11.f37599h = r12
            r10.add(r11)
        L175:
            if (r13 == 0) goto L17a
            r13.size()
        L17a:
            if (r13 == 0) goto L26b
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r11 = r13.iterator()
        L182:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L26b
            java.lang.Object r12 = r11.next()
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            java.lang.Long r13 = r12.getPersistentId()
            if (r13 == 0) goto L199
            long r2 = r13.longValue()
            goto L19b
        L199:
            r2 = -1
        L19b:
            android.util.LruCache<java.lang.Long, androidx.lifecycle.MutableLiveData<java.lang.String[]>> r13 = r10.liveImageUrlsMap
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.Object r13 = r13.get(r0)
            androidx.lifecycle.MutableLiveData r13 = (androidx.lifecycle.MutableLiveData) r13
            if (r13 != 0) goto L1b7
            androidx.lifecycle.MutableLiveData r13 = new androidx.lifecycle.MutableLiveData
            r13.<init>()
            android.util.LruCache<java.lang.Long, androidx.lifecycle.MutableLiveData<java.lang.String[]>> r0 = r10.liveImageUrlsMap
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.put(r2, r13)
        L1b7:
            java.lang.String r0 = r12.getImageUrl()
            if (r0 == 0) goto L1c4
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r13.setValue(r0)
        L1c4:
            com.apple.android.music.w1 r0 = new com.apple.android.music.w1
            r0.<init>()
            int r2 = r12.getContentType()
            java.lang.Long r3 = r12.getPersistentId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "type:"
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = ":pid:"
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            r0.p(r2)
            java.lang.String r2 = r12.getArtworkBGColor()
            r0.t()
            r0.f51559M = r2
            int r2 = r12.getContentType()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.t()
            r0.f51564W = r2
            r0.t()
            r0.f51571y = r13
            boolean r2 = com.apple.android.music.collection.mediaapi.controller.b.c.g(r12)
            r0.t()
            r0.f51566Y = r2
            boolean r2 = r12.isExplicit()
            r0.t()
            r0.f51567Z = r2
            float r2 = r12.getImageAspectRatio()
            r0.t()
            r0.f51565X = r2
            q8.W2 r2 = r10.bindingComp
            com.apple.android.music.model.CollectionItemView r3 = r12.toCollectionItemView(r15, r14)
            int r2 = r2.b(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.t()
            r0.f51560Q = r2
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.viewmodel.UtilsKt.a(r12)
            r0.t()
            r0.f51557H = r2
            java.lang.String r2 = r12.getUniversalCloudLibraryId()
            if (r2 == 0) goto L244
            r2 = r1
            goto L245
        L244:
            r2 = r14
        L245:
            r0.t()
            r0.f51558L = r2
            java.lang.String r2 = r12.getTitle()
            r0.t()
            r0.f51562U = r2
            java.lang.String r2 = r12.getSubtitle()
            r0.t()
            r0.f51563V = r2
            com.apple.android.music.library2.k r2 = new com.apple.android.music.library2.k
            r2.<init>(r12, r10, r13)
            r0.t()
            r0.f51569k = r2
            r10.add(r0)
            goto L182
        L26b:
            return
    }

    @Override // com.apple.android.music.common.recyclerview.Typed5EpoxyController
    public /* bridge */ /* synthetic */ void buildModels(com.apple.android.music.library2.I r1, java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r2, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r3, com.apple.android.music.library2.C3643a r4, Q7.e r5) {
            r0 = this;
            com.apple.android.music.library2.I r1 = (com.apple.android.music.library2.I) r1
            java.util.List r2 = (java.util.List) r2
            java.util.List r3 = (java.util.List) r3
            com.apple.android.music.library2.a r4 = (com.apple.android.music.library2.C3643a) r4
            Q7.e r5 = (Q7.e) r5
            r0.buildModels2(r1, r2, r3, r4, r5)
            return
    }

    public void buildPageTitleModel(com.apple.android.music.library2.I r4) {
            r3 = this;
            com.apple.android.music.f0 r0 = new com.apple.android.music.f0
            r0.<init>()
            java.lang.String r1 = "header"
            r0.p(r1)
            r1 = 0
            if (r4 == 0) goto L10
            java.lang.String r2 = r4.f44061a
            goto L11
        L10:
            r2 = r1
        L11:
            r0.t()
            r0.f43096x = r2
            if (r4 == 0) goto L47
            boolean r2 = F9.o.t()
            if (r2 != 0) goto L1f
            goto L47
        L1f:
            boolean r2 = r4.f44064d
            if (r2 != 0) goto L3a
            boolean r2 = r4.f44062b
            if (r2 == 0) goto L28
            goto L3a
        L28:
            boolean r4 = r4.f44063c
            if (r4 != 0) goto L47
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2132018590(0x7f14059e, float:1.967549E38)
            java.lang.String r1 = r4.getString(r1)
            goto L47
        L3a:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r4 = com.apple.android.music.AppleMusicApplication.a.a()
            r1 = 2132018648(0x7f1405d8, float:1.9675609E38)
            java.lang.String r1 = r4.getString(r1)
        L47:
            r0.t()
            r0.f43097y = r1
            J3.k r4 = new J3.k
            r4.<init>()
            r0.f37599h = r4
            com.apple.android.music.library2.j r4 = new com.apple.android.music.library2.j
            r4.<init>(r3, r0)
            r0.t()
            r0.f43095k = r4
            r3.add(r0)
            return
    }

    public com.apple.android.music.common.C3492t0 createViewController() {
            r3 = this;
            com.apple.android.music.library2.m r0 = new com.apple.android.music.library2.m
            e.i r1 = r3.context
            androidx.lifecycle.C r2 = r3.viewLifecycleOwner
            com.apple.android.music.library2.LibraryViewModel r3 = r3.viewModel
            r0.<init>(r1, r2, r3)
            return r0
    }

    public final p089e.i getContext() {
            r0 = this;
            e.i r0 = r0.context
            return r0
    }

    public final androidx.recyclerview.widget.p getItemTouchHelper() {
            r0 = this;
            androidx.recyclerview.widget.p r0 = r0.itemTouchHelper
            return r0
    }

    public final int getNumModelsBeforeLibrarySections() {
            r0 = this;
            int r0 = r0.numModelsBeforeLibrarySections
            return r0
    }

    public java.lang.String getRecentsSectionTitle() {
            r1 = this;
            e.i r1 = r1.context
            r0 = 2132019297(0x7f140861, float:1.9676925E38)
            java.lang.String r1 = r1.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final p308oi.a<kotlin.Unit> getRetryLibraryLoad() {
            r0 = this;
            oi.a<kotlin.Unit> r0 = r0.retryLibraryLoad
            return r0
    }

    public final androidx.lifecycle.C getViewLifecycleOwner() {
            r0 = this;
            androidx.lifecycle.C r0 = r0.viewLifecycleOwner
            return r0
    }

    public final com.apple.android.music.library2.LibraryViewModel getViewModel() {
            r0 = this;
            com.apple.android.music.library2.LibraryViewModel r0 = r0.viewModel
            return r0
    }

    public final void setItemTouchHelper(androidx.recyclerview.widget.p r1) {
            r0 = this;
            r0.itemTouchHelper = r1
            return
    }

    public final void setNumModelsBeforeLibrarySections(int r1) {
            r0 = this;
            r0.numModelsBeforeLibrarySections = r1
            return
    }

    public final void setRetryLibraryLoad(p308oi.a<kotlin.Unit> r1) {
            r0 = this;
            r0.retryLibraryLoad = r1
            return
    }

    public boolean shouldShowActionBanner(Q7.e r2) {
            r1 = this;
            if (r2 == 0) goto L5
            Q7.e$a r1 = r2.f15698a
            goto L6
        L5:
            r1 = 0
        L6:
            if (r1 != 0) goto La
            r1 = -1
            goto L12
        La:
            int[] r2 = com.apple.android.music.library2.LibraryMainContentEpoxyController.b.f44097b
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L12:
            r2 = 1
            if (r1 == r2) goto L20
            r0 = 2
            if (r1 == r0) goto L20
            r0 = 3
            if (r1 == r0) goto L20
            r0 = 4
            if (r1 == r0) goto L20
            r1 = 0
            return r1
        L20:
            return r2
    }
}
