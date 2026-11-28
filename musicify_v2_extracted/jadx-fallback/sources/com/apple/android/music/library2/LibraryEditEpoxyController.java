package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 +2\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001:\u0001,B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010%¨\u0006-"}, d2 = {"Lcom/apple/android/music/library2/LibraryEditEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/library/model/LibrarySections;", "Landroid/content/Context;", "ctx", "Lcom/apple/android/music/library2/LibraryViewModel;", "viewModel", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/library2/LibraryViewModel;)V", "Lcom/apple/android/music/k0;", "model", "Landroid/view/View;", "clickedView", "", "onLinkClicked", "(Lcom/apple/android/music/k0;Landroid/view/View;)V", "Landroid/widget/CompoundButton;", "checkedView", "", "isChecked", "onLinkChecked", "(Lcom/apple/android/music/k0;Landroid/widget/CompoundButton;Z)V", "displayHeaders", "buildModels", "(Ljava/util/List;)V", "Landroid/content/Context;", "Lcom/apple/android/music/library2/LibraryViewModel;", "Landroidx/recyclerview/widget/p;", "itemTouchHelper", "Landroidx/recyclerview/widget/p;", "getItemTouchHelper", "()Landroidx/recyclerview/widget/p;", "setItemTouchHelper", "(Landroidx/recyclerview/widget/p;)V", "", "numModelsBeforeLibrarySections", "I", "getNumModelsBeforeLibrarySections", "()I", "setNumModelsBeforeLibrarySections", "(I)V", "numChecked", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryEditEpoxyController extends com.airbnb.epoxy.TypedEpoxyController<java.util.List<? extends com.apple.android.music.library.model.LibrarySections>> {
    public static final int $stable = 8;
    public static final com.apple.android.music.library2.LibraryEditEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "LibraryEditEpoxyController";
    private final android.content.Context ctx;
    private androidx.recyclerview.widget.p itemTouchHelper;
    private int numChecked;
    private int numModelsBeforeLibrarySections;
    private final com.apple.android.music.library2.LibraryViewModel viewModel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.library2.LibraryEditEpoxyController$a r0 = new com.apple.android.music.library2.LibraryEditEpoxyController$a
            r0.<init>()
            com.apple.android.music.library2.LibraryEditEpoxyController.Companion = r0
            return
    }

    public LibraryEditEpoxyController(android.content.Context r2, com.apple.android.music.library2.LibraryViewModel r3) {
            r1 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.ctx = r2
            r1.viewModel = r3
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.library2.LibraryEditEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            buildModels$lambda$7$lambda$6$lambda$5(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void b(com.apple.android.music.library2.LibraryEditEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.widget.CompoundButton r3, boolean r4, int r5) {
            buildModels$lambda$7$lambda$6$lambda$2(r0, r1, r2, r3, r4, r5)
            return
    }

    private static final void buildModels$lambda$7$lambda$6$lambda$1(com.apple.android.music.library2.LibraryEditEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            kotlin.jvm.internal.l.d(r1)
            kotlin.jvm.internal.l.d(r3)
            r0.onLinkClicked(r1, r3)
            return
    }

    private static final void buildModels$lambda$7$lambda$6$lambda$2(com.apple.android.music.library2.LibraryEditEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.widget.CompoundButton r3, boolean r4, int r5) {
            kotlin.jvm.internal.l.d(r1)
            kotlin.jvm.internal.l.d(r3)
            r0.onLinkChecked(r1, r3, r4)
            return
    }

    private static final void buildModels$lambda$7$lambda$6$lambda$5(com.apple.android.music.library2.LibraryEditEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            androidx.databinding.ViewDataBinding r2 = r2.f37500a
            boolean r3 = r2 instanceof p338q8.AbstractC6229z7
            if (r3 == 0) goto L9
            q8.z7 r2 = (p338q8.AbstractC6229z7) r2
            goto La
        L9:
            r2 = 0
        La:
            if (r2 == 0) goto L16
            com.apple.android.music.library2.c r3 = new com.apple.android.music.library2.c
            r3.<init>(r0, r1)
            android.widget.ImageView r0 = r2.f74036Y
            r0.setOnTouchListener(r3)
        L16:
            return
    }

    private static final boolean buildModels$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(com.apple.android.music.library2.LibraryEditEpoxyController r2, com.apple.android.music.C3613k0 r3, android.view.View r4, android.view.MotionEvent r5) {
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

    public static /* synthetic */ void c(com.apple.android.music.library2.LibraryEditEpoxyController r0, com.apple.android.music.C3613k0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, android.view.View r3, int r4) {
            buildModels$lambda$7$lambda$6$lambda$1(r0, r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ boolean d(com.apple.android.music.library2.LibraryEditEpoxyController r0, com.apple.android.music.C3613k0 r1, android.view.View r2, android.view.MotionEvent r3) {
            boolean r0 = buildModels$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(r0, r1, r2, r3)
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

    private final void onLinkClicked(com.apple.android.music.C3613k0 r3, android.view.View r4) {
            r2 = this;
            int r0 = r2.numChecked
            r1 = 1
            if (r0 > r1) goto L29
            com.apple.android.music.library.model.LibrarySections r0 = r3.l
            boolean r0 = r0.isEnabled()
            if (r0 != 0) goto Le
            goto L29
        Le:
            androidx.appcompat.app.d$a r2 = new androidx.appcompat.app.d$a
            android.content.Context r3 = r4.getContext()
            r2.<init>(r3)
            r3 = 2132018718(0x7f14061e, float:1.967575E38)
            r2.a(r3)
            r3 = 2132019111(0x7f1407a7, float:1.9676548E38)
            r4 = 0
            androidx.appcompat.app.d$a r2 = r2.setPositiveButton(r3, r4)
            r2.d()
            return
        L29:
            com.apple.android.music.library.model.LibrarySections r4 = r3.l
            boolean r0 = r4.isEnabled()
            r0 = r0 ^ r1
            r4.setEnabled(r0)
            com.apple.android.music.library2.LibraryViewModel r2 = r2.viewModel
            r2.refreshHeaders()
            com.apple.android.music.library.model.LibrarySections r2 = r3.l
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            if (r2 != r3) goto L41
            p202ja.Y.s()
        L41:
            return
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r1) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            r0.buildModels2(r1)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.util.List<? extends com.apple.android.music.library.model.LibrarySections> r11) {
            r10 = this;
            com.apple.android.music.V r0 = new com.apple.android.music.V
            r0.<init>()
            java.lang.String r1 = "header-divider"
            r0.p(r1)
            android.content.Context r1 = r10.ctx
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r1 = r1.getDimension(r2)
            r0.O(r1)
            r0.N(r1)
            r10.add(r0)
            r0 = 0
            r10.numChecked = r0
            if (r11 == 0) goto Lca
            r1 = r11
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r2 = r0
        L2d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lca
            java.lang.Object r3 = r1.next()
            int r4 = r2 + 1
            if (r2 < 0) goto Lc5
            com.apple.android.music.library.model.LibrarySections r3 = (com.apple.android.music.library.model.LibrarySections) r3
            if (r2 != 0) goto L45
            int r5 = r10.getModelCountBuiltSoFar()
            r10.numModelsBeforeLibrarySections = r5
        L45:
            boolean r5 = r3.isEnabled()
            r6 = 1
            if (r5 == 0) goto L51
            int r5 = r10.numChecked
            int r5 = r5 + r6
            r10.numChecked = r5
        L51:
            com.apple.android.music.k0 r5 = new com.apple.android.music.k0
            r5.<init>()
            int r7 = r3.getPosition()
            java.lang.String r8 = r3.name()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r7)
            java.lang.String r7 = "-"
            r9.append(r7)
            r9.append(r8)
            java.lang.String r7 = r9.toString()
            r5.p(r7)
            r5.t()
            r5.l = r3
            int r7 = p042bi.o.s(r11)
            if (r2 != r7) goto L82
            r2 = r6
            goto L83
        L82:
            r2 = r0
        L83:
            r5.t()
            r5.f43600x = r2
            r5.t()
            r5.f43601y = r6
            boolean r2 = r3.isEnabled()
            r5.t()
            r5.f43595H = r2
            C2.d r2 = new C2.d
            r2.<init>(r10)
            r5.t()
            com.airbnb.epoxy.q0 r3 = new com.airbnb.epoxy.q0
            r3.<init>(r2)
            r5.f43597M = r3
            C2.e r2 = new C2.e
            r3 = 6
            r2.<init>(r10, r3)
            r5.t()
            com.airbnb.epoxy.p0 r3 = new com.airbnb.epoxy.p0
            r3.<init>(r2)
            r5.f43598Q = r3
            C2.f r2 = new C2.f
            r2.<init>(r10)
            r5.t()
            r5.f43599k = r2
            r10.add(r5)
            r2 = r4
            goto L2d
        Lc5:
            p042bi.o.z()
            r10 = 0
            throw r10
        Lca:
            return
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
}
