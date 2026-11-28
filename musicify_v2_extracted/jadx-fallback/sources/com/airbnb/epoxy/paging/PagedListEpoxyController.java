package com.airbnb.epoxy.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 &*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001'B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0004¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u001a\u001a\u00020\u00122\f\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\n¢\u0006\u0004\b\"\u0010\fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/airbnb/epoxy/paging/PagedListEpoxyController;", "T", "Lcom/airbnb/epoxy/r;", "Landroid/os/Handler;", "modelBuildingHandler", "diffingHandler", "Landroidx/recyclerview/widget/m$e;", "itemDiffCallback", "<init>", "(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;)V", "", "buildModels", "()V", "", "Lcom/airbnb/epoxy/w;", "models", "addModels", "(Ljava/util/List;)V", "", "currentPosition", "item", "buildItemModel", "(ILjava/lang/Object;)Lcom/airbnb/epoxy/w;", "Lcom/airbnb/epoxy/J;", "holder", "boundModel", "position", "previouslyBoundModel", "onModelBound", "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V", "Landroidx/paging/T;", "newList", "submitList", "(Landroidx/paging/T;)V", "requestForcedModelBuild", "Lo6/e;", "modelCache", "Lo6/e;", "Companion", "b", "epoxy-paging_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class PagedListEpoxyController<T> extends com.airbnb.epoxy.r {
    public static final com.airbnb.epoxy.paging.PagedListEpoxyController.b Companion = null;
    private static final androidx.recyclerview.widget.m.e<java.lang.Object> DEFAULT_ITEM_DIFF_CALLBACK = null;
    private final p296o6.e<T> modelCache;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.recyclerview.widget.m.e<java.lang.Object> {
        @Override // androidx.recyclerview.widget.m.e
        @android.annotation.SuppressLint({"DiffUtilEquals"})
        public final boolean a(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                java.lang.String r0 = "oldItem"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "newItem"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r1.equals(r2)
                return r0
        }

        @Override // androidx.recyclerview.widget.m.e
        public final boolean b(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                java.lang.String r0 = "oldItem"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "newItem"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r1.equals(r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<java.lang.Integer, T, com.airbnb.epoxy.AbstractC3245w<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.paging.PagedListEpoxyController<T> f37516a;

        public c(com.airbnb.epoxy.paging.PagedListEpoxyController<T> r1) {
                r0 = this;
                r0.f37516a = r1
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final com.airbnb.epoxy.AbstractC3245w<?> invoke(java.lang.Integer r1, java.lang.Object r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                com.airbnb.epoxy.paging.PagedListEpoxyController<T> r0 = r0.f37516a
                com.airbnb.epoxy.w r0 = r0.buildItemModel(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.paging.PagedListEpoxyController<T> f37517a;

        public d(com.airbnb.epoxy.paging.PagedListEpoxyController<T> r1) {
                r0 = this;
                r0.f37517a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                com.airbnb.epoxy.paging.PagedListEpoxyController<T> r0 = r0.f37517a
                r0.requestModelBuild()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            com.airbnb.epoxy.paging.PagedListEpoxyController$b r0 = new com.airbnb.epoxy.paging.PagedListEpoxyController$b
            r0.<init>()
            com.airbnb.epoxy.paging.PagedListEpoxyController.Companion = r0
            com.airbnb.epoxy.paging.PagedListEpoxyController$a r0 = new com.airbnb.epoxy.paging.PagedListEpoxyController$a
            r0.<init>()
            com.airbnb.epoxy.paging.PagedListEpoxyController.DEFAULT_ITEM_DIFF_CALLBACK = r0
            return
    }

    public PagedListEpoxyController() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public PagedListEpoxyController(android.os.Handler r3, android.os.Handler r4, androidx.recyclerview.widget.m.e<T> r5) {
            r2 = this;
            java.lang.String r0 = "modelBuildingHandler"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "diffingHandler"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "itemDiffCallback"
            kotlin.jvm.internal.l.g(r5, r0)
            r2.<init>(r3, r4)
            o6.e r4 = new o6.e
            com.airbnb.epoxy.paging.PagedListEpoxyController$c r0 = new com.airbnb.epoxy.paging.PagedListEpoxyController$c
            r0.<init>(r2)
            com.airbnb.epoxy.paging.PagedListEpoxyController$d r1 = new com.airbnb.epoxy.paging.PagedListEpoxyController$d
            r1.<init>(r2)
            r4.<init>(r0, r1, r5, r3)
            r2.modelCache = r4
            return
    }

    public /* synthetic */ PagedListEpoxyController(android.os.Handler r1, android.os.Handler r2, androidx.recyclerview.widget.m.e r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto Lb
            android.os.Handler r1 = com.airbnb.epoxy.r.defaultModelBuildingHandler
            java.lang.String r5 = "defaultModelBuildingHandler"
            kotlin.jvm.internal.l.f(r1, r5)
        Lb:
            r5 = r4 & 2
            if (r5 == 0) goto L16
            android.os.Handler r2 = com.airbnb.epoxy.r.defaultDiffingHandler
            java.lang.String r5 = "defaultDiffingHandler"
            kotlin.jvm.internal.l.f(r2, r5)
        L16:
            r4 = r4 & 4
            if (r4 == 0) goto L21
            androidx.recyclerview.widget.m$e<java.lang.Object> r3 = com.airbnb.epoxy.paging.PagedListEpoxyController.DEFAULT_ITEM_DIFF_CALLBACK
            java.lang.String r4 = "null cannot be cast to non-null type androidx.recyclerview.widget.DiffUtil.ItemCallback<T of com.airbnb.epoxy.paging.PagedListEpoxyController>"
            kotlin.jvm.internal.l.e(r3, r4)
        L21:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ androidx.recyclerview.widget.m.e access$getDEFAULT_ITEM_DIFF_CALLBACK$cp() {
            androidx.recyclerview.widget.m$e<java.lang.Object> r0 = com.airbnb.epoxy.paging.PagedListEpoxyController.DEFAULT_ITEM_DIFF_CALLBACK
            return r0
    }

    public void addModels(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r2) {
            r1 = this;
            java.lang.String r0 = "models"
            kotlin.jvm.internal.l.g(r2, r0)
            super.add(r2)
            return
    }

    public abstract com.airbnb.epoxy.AbstractC3245w<?> buildItemModel(int r1, T r2);

    @Override // com.airbnb.epoxy.r
    public final void buildModels() {
            r8 = this;
            o6.e<T> r0 = r8.modelCache
            monitor-enter(r0)
            o6.c r1 = r0.f66867g     // Catch: java.lang.Throwable -> L4f
            androidx.paging.T r1 = r1.a()     // Catch: java.lang.Throwable -> L4f
            if (r1 != 0) goto Ld
            bi.x r1 = p042bi.x.f36258a     // Catch: java.lang.Throwable -> L4f
        Ld:
            android.os.Looper r2 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L4f
            android.os.Handler r3 = r0.f66863c     // Catch: java.lang.Throwable -> L4f
            android.os.Looper r3 = r3.getLooper()     // Catch: java.lang.Throwable -> L4f
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)     // Catch: java.lang.Throwable -> L4f
            r3 = 0
            if (r2 != 0) goto L64
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4f
            r5 = 10
            int r5 = p042bi.p.A(r2, r5)     // Catch: java.lang.Throwable -> L4f
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L4f
        L30:
            boolean r5 = r2.hasNext()     // Catch: java.lang.Throwable -> L4f
            if (r5 == 0) goto L57
            java.lang.Object r5 = r2.next()     // Catch: java.lang.Throwable -> L4f
            int r6 = r3 + 1
            if (r3 < 0) goto L52
            com.airbnb.epoxy.paging.PagedListEpoxyController$c r7 = r0.f66861a     // Catch: java.lang.Throwable -> L4f
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r3 = r7.invoke(r3, r5)     // Catch: java.lang.Throwable -> L4f
            com.airbnb.epoxy.w r3 = (com.airbnb.epoxy.AbstractC3245w) r3     // Catch: java.lang.Throwable -> L4f
            r4.add(r3)     // Catch: java.lang.Throwable -> L4f
            r3 = r6
            goto L30
        L4f:
            r8 = move-exception
            goto Lcd
        L52:
            p042bi.o.z()     // Catch: java.lang.Throwable -> L4f
            r8 = 0
            throw r8     // Catch: java.lang.Throwable -> L4f
        L57:
            android.os.Handler r2 = r0.f66863c     // Catch: java.lang.Throwable -> L4f
            Ak.k r3 = new Ak.k     // Catch: java.lang.Throwable -> L4f
            r5 = 2
            r3.<init>(r0, r1, r4, r5)     // Catch: java.lang.Throwable -> L4f
            r2.post(r3)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)
            goto Lc9
        L64:
            java.util.ArrayList<com.airbnb.epoxy.w<?>> r2 = r0.f66864d     // Catch: java.lang.Throwable -> L4f
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L4f
            ui.f r2 = p425ui.j.n(r3, r2)     // Catch: java.lang.Throwable -> L4f
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L4f
        L72:
            r3 = r2
            ui.e r3 = (p425ui.e) r3     // Catch: java.lang.Throwable -> L4f
            boolean r3 = r3.f76981c     // Catch: java.lang.Throwable -> L4f
            if (r3 == 0) goto L9c
            r3 = r2
            bi.D r3 = (p042bi.D) r3     // Catch: java.lang.Throwable -> L4f
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayList<com.airbnb.epoxy.w<?>> r4 = r0.f66864d     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Throwable -> L4f
            if (r4 != 0) goto L72
            java.util.ArrayList<com.airbnb.epoxy.w<?>> r4 = r0.f66864d     // Catch: java.lang.Throwable -> L4f
            com.airbnb.epoxy.paging.PagedListEpoxyController$c r5 = r0.f66861a     // Catch: java.lang.Throwable -> L4f
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r7 = r1.get(r3)     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r5 = r5.invoke(r6, r7)     // Catch: java.lang.Throwable -> L4f
            r4.set(r3, r5)     // Catch: java.lang.Throwable -> L4f
            goto L72
        L9c:
            java.lang.Integer r1 = r0.f66865e     // Catch: java.lang.Throwable -> L4f
            if (r1 == 0) goto Lc1
            int r1 = r1.intValue()     // Catch: java.lang.Throwable -> L4f
            o6.c r2 = r0.f66867g     // Catch: java.lang.Throwable -> L4f
            androidx.paging.T r2 = r2.a()     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto Lc1
            androidx.paging.V<T> r3 = r2.f32608d     // Catch: java.lang.Throwable -> L4f
            int r4 = r3.getSize()     // Catch: java.lang.Throwable -> L4f
            if (r4 <= 0) goto Lc1
            int r3 = r3.getSize()     // Catch: java.lang.Throwable -> L4f
            int r3 = r3 + (-1)
            int r1 = java.lang.Math.min(r1, r3)     // Catch: java.lang.Throwable -> L4f
            r2.s(r1)     // Catch: java.lang.Throwable -> L4f
        Lc1:
            java.util.ArrayList<com.airbnb.epoxy.w<?>> r4 = r0.f66864d     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<com.airbnb.epoxy.EpoxyModel<*>>"
            kotlin.jvm.internal.l.e(r4, r1)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r0)
        Lc9:
            r8.addModels(r4)
            return
        Lcd:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L4f
            throw r8
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(com.airbnb.epoxy.J r1, com.airbnb.epoxy.AbstractC3245w<?> r2, int r3, com.airbnb.epoxy.AbstractC3245w<?> r4) {
            r0 = this;
            java.lang.String r4 = "holder"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r1 = "boundModel"
            kotlin.jvm.internal.l.g(r2, r1)
            o6.e<T> r0 = r0.modelCache
            o6.c r1 = r0.f66867g
            androidx.paging.T r1 = r1.a()
            if (r1 == 0) goto L29
            androidx.paging.V<T> r2 = r1.f32608d
            int r4 = r2.getSize()
            if (r4 <= 0) goto L29
            int r2 = r2.getSize()
            int r2 = r2 + (-1)
            int r2 = java.lang.Math.min(r3, r2)
            r1.s(r2)
        L29:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r0.f66865e = r1
            return
    }

    public final void requestForcedModelBuild() {
            r3 = this;
            o6.e<T> r0 = r3.modelCache
            r0.getClass()
            R1.a r1 = new R1.a
            r2 = 5
            r1.<init>(r0, r2)
            android.os.Handler r0 = r0.f66863c
            r0.post(r1)
            r3.requestModelBuild()
            return
    }

    public final void submitList(androidx.paging.T<T> r2) {
            r1 = this;
            o6.e<T> r1 = r1.modelCache
            monitor-enter(r1)
            r0 = 1
            r1.f66866f = r0     // Catch: java.lang.Throwable -> L10
            o6.c r0 = r1.f66867g     // Catch: java.lang.Throwable -> L10
            r0.d(r2)     // Catch: java.lang.Throwable -> L10
            r2 = 0
            r1.f66866f = r2     // Catch: java.lang.Throwable -> L10
            monitor-exit(r1)
            return
        L10:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }
}
