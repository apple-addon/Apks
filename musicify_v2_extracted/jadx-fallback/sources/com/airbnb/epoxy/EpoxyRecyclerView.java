package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001:\u00046789B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\f2\b\b\u0001\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0011J\u0017\u0010\u001d\u001a\u00020\f2\b\b\u0001\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0011J\u0019\u0010\u001f\u001a\u00020\f2\b\b\u0001\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0011J!\u0010#\u001a\u00020\f2\u0010\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030!0 H\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\f2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b)\u0010(J\u001d\u0010,\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010*H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0002H\u0002¢\u0006\u0004\b.\u0010/R\u001a\u00105\u001a\u0002008\u0004X\u0084\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u0006:"}, d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "removeAdapterWhenDetachedFromWindow", "", "setRemoveAdapterWhenDetachedFromWindow", "(Z)V", "delayMsWhenRemovingAdapterOnDetach", "setDelayMsWhenRemovingAdapterOnDetach", "(I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "setLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)V", "Landroidx/recyclerview/widget/RecyclerView$n;", "layout", "setLayoutManager", "(Landroidx/recyclerview/widget/RecyclerView$n;)V", "itemSpacingRes", "setItemSpacingRes", "dp", "setItemSpacingDp", "spacingPx", "setItemSpacingPx", "", "Lcom/airbnb/epoxy/w;", "models", "setModels", "(Ljava/util/List;)V", "Lcom/airbnb/epoxy/r;", "controller", "setController", "(Lcom/airbnb/epoxy/r;)V", "setControllerAndBuildModels", "Landroidx/recyclerview/widget/RecyclerView$f;", "adapter", "setAdapter", "(Landroidx/recyclerview/widget/RecyclerView$f;)V", "getContextForSharedViewPool", "()Landroid/content/Context;", "Lcom/airbnb/epoxy/v;", "l1", "Lcom/airbnb/epoxy/v;", "getSpacingDecorator", "()Lcom/airbnb/epoxy/v;", "spacingDecorator", "a", "ModelBuilderCallbackController", "b", "WithModelsController", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class EpoxyRecyclerView extends androidx.recyclerview.widget.RecyclerView {

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final com.airbnb.epoxy.C3224a f37379u1 = null;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final com.airbnb.epoxy.C3244v f37380l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public com.airbnb.epoxy.r f37381m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView.f<?> f37382n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public boolean f37383o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public int f37384p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public boolean f37385q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public final androidx.fragment.app.RunnableC2866n f37386r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public final java.util.ArrayList f37387s1;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public final java.util.ArrayList f37388t1;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView$ModelBuilderCallbackController;", "Lcom/airbnb/epoxy/r;", "<init>", "()V", "", "buildModels", "Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "callback", "Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "getCallback", "()Lcom/airbnb/epoxy/EpoxyRecyclerView$a;", "setCallback", "(Lcom/airbnb/epoxy/EpoxyRecyclerView$a;)V", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ModelBuilderCallbackController extends com.airbnb.epoxy.r {
        private com.airbnb.epoxy.EpoxyRecyclerView.a callback;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements com.airbnb.epoxy.EpoxyRecyclerView.a {
            @Override // com.airbnb.epoxy.EpoxyRecyclerView.a
            public final void a(com.airbnb.epoxy.r r1) {
                    r0 = this;
                    return
            }
        }

        public ModelBuilderCallbackController() {
                r1 = this;
                r1.<init>()
                com.airbnb.epoxy.EpoxyRecyclerView$ModelBuilderCallbackController$a r0 = new com.airbnb.epoxy.EpoxyRecyclerView$ModelBuilderCallbackController$a
                r0.<init>()
                r1.callback = r0
                return
        }

        @Override // com.airbnb.epoxy.r
        public void buildModels() {
                r1 = this;
                com.airbnb.epoxy.EpoxyRecyclerView$a r0 = r1.callback
                r0.a(r1)
                return
        }

        public final com.airbnb.epoxy.EpoxyRecyclerView.a getCallback() {
                r0 = this;
                com.airbnb.epoxy.EpoxyRecyclerView$a r0 = r0.callback
                return r0
        }

        public final void setCallback(com.airbnb.epoxy.EpoxyRecyclerView.a r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.callback = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/airbnb/epoxy/EpoxyRecyclerView$WithModelsController;", "Lcom/airbnb/epoxy/r;", "<init>", "()V", "", "buildModels", "Lkotlin/Function1;", "callback", "Loi/l;", "getCallback", "()Loi/l;", "setCallback", "(Loi/l;)V", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class WithModelsController extends com.airbnb.epoxy.r {
        private p308oi.l<? super com.airbnb.epoxy.r, kotlin.Unit> callback;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.l<com.airbnb.epoxy.r, kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final com.airbnb.epoxy.EpoxyRecyclerView.WithModelsController.a f37389a = null;

            static {
                    com.airbnb.epoxy.EpoxyRecyclerView$WithModelsController$a r0 = new com.airbnb.epoxy.EpoxyRecyclerView$WithModelsController$a
                    r1 = 1
                    r0.<init>(r1)
                    com.airbnb.epoxy.EpoxyRecyclerView.WithModelsController.a.f37389a = r0
                    return
            }

            @Override // p308oi.l
            public final kotlin.Unit invoke(com.airbnb.epoxy.r r1) {
                    r0 = this;
                    com.airbnb.epoxy.r r1 = (com.airbnb.epoxy.r) r1
                    java.lang.String r0 = "$this$null"
                    kotlin.jvm.internal.l.g(r1, r0)
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public WithModelsController() {
                r1 = this;
                r1.<init>()
                com.airbnb.epoxy.EpoxyRecyclerView$WithModelsController$a r0 = com.airbnb.epoxy.EpoxyRecyclerView.WithModelsController.a.f37389a
                r1.callback = r0
                return
        }

        @Override // com.airbnb.epoxy.r
        public void buildModels() {
                r1 = this;
                oi.l<? super com.airbnb.epoxy.r, kotlin.Unit> r0 = r1.callback
                r0.invoke(r1)
                return
        }

        public final p308oi.l<com.airbnb.epoxy.r, kotlin.Unit> getCallback() {
                r0 = this;
                oi.l<? super com.airbnb.epoxy.r, kotlin.Unit> r0 = r0.callback
                return r0
        }

        public final void setCallback(p308oi.l<? super com.airbnb.epoxy.r, kotlin.Unit> r2) {
                r1 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.callback = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(com.airbnb.epoxy.r r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T extends com.airbnb.epoxy.AbstractC3245w<?>, U, P extends p317p6.c> {
    }

    static {
            com.airbnb.epoxy.a r0 = new com.airbnb.epoxy.a
            r0.<init>()
            com.airbnb.epoxy.EpoxyRecyclerView.f37379u1 = r0
            return
    }

    public EpoxyRecyclerView(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public EpoxyRecyclerView(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public EpoxyRecyclerView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3, r4, r5)
            com.airbnb.epoxy.v r0 = new com.airbnb.epoxy.v
            r0.<init>()
            r1 = 0
            r0.f37581a = r1
            r2.f37380l1 = r0
            r0 = 1
            r2.f37383o1 = r0
            r0 = 2000(0x7d0, float:2.803E-42)
            r2.f37384p1 = r0
            androidx.fragment.app.n r0 = new androidx.fragment.app.n
            r1 = 1
            r0.<init>(r2, r1)
            r2.f37386r1 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f37387s1 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f37388t1 = r0
            if (r4 == 0) goto L47
            int[] r0 = p356r6.a.f74826a
            r1 = 0
            android.content.res.TypedArray r3 = r3.obtainStyledAttributes(r4, r0, r5, r1)
            java.lang.String r4 = "context.obtainStyledAttr…tyleAttr, 0\n            )"
            kotlin.jvm.internal.l.f(r3, r4)
            int r4 = r3.getDimensionPixelSize(r1, r1)
            r2.setItemSpacingPx(r4)
            r3.recycle()
        L47:
            r2.D0()
            return
    }

    public /* synthetic */ EpoxyRecyclerView(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    private final android.content.Context getContextForSharedViewPool() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
        L4:
            boolean r1 = r0 instanceof android.content.ContextWrapper
            if (r1 == 0) goto L14
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto Ld
            return r0
        Ld:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            goto L4
        L14:
            android.content.Context r2 = r2.getContext()
            java.lang.String r0 = "this.context"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    public final void A0() {
            r1 = this;
            r0 = 0
            r1.f37382n1 = r0
            boolean r0 = r1.f37385q1
            if (r0 == 0) goto Lf
            androidx.fragment.app.n r0 = r1.f37386r1
            r1.removeCallbacks(r0)
            r0 = 0
            r1.f37385q1 = r0
        Lf:
            return
    }

    public androidx.recyclerview.widget.LinearLayoutManager B0() {
            r3 = this;
            android.view.ViewGroup$LayoutParams r0 = r3.getLayoutParams()
            int r1 = r0.height
            r2 = -1
            if (r1 == r2) goto L16
            if (r1 != 0) goto Lc
            goto L16
        Lc:
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r3.getContext()
            r3 = 0
            r0.<init>(r3)
            return r0
        L16:
            int r0 = r0.width
            r1 = 1
            if (r0 == r2) goto L1d
            if (r0 != 0) goto L20
        L1d:
            r3.setHasFixedSize(r1)
        L20:
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r3.getContext()
            r0.<init>(r1)
            return r0
    }

    public final int C0(int r2) {
            r1 = this;
            float r2 = (float) r2
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            r0 = 1
            float r1 = android.util.TypedValue.applyDimension(r0, r2, r1)
            int r1 = (int) r1
            return r1
    }

    public void D0() {
            r9 = this;
            r0 = 0
            r9.setClipToPadding(r0)
            boolean r0 = r9.F0()
            if (r0 != 0) goto L13
            com.airbnb.epoxy.l0 r0 = new com.airbnb.epoxy.l0
            r0.<init>()
            r9.setRecycledViewPool(r0)
            return
        L13:
            android.content.Context r0 = r9.getContextForSharedViewPool()
            com.airbnb.epoxy.E r1 = new com.airbnb.epoxy.E
            r1.<init>(r9)
            com.airbnb.epoxy.a r2 = com.airbnb.epoxy.EpoxyRecyclerView.f37379u1
            r2.getClass()
            java.lang.String r3 = "context"
            kotlin.jvm.internal.l.g(r0, r3)
            java.util.ArrayList<com.airbnb.epoxy.j0> r3 = r2.f37460a
            java.util.Iterator r4 = r3.iterator()
            java.lang.String r5 = "pools.iterator()"
            kotlin.jvm.internal.l.f(r4, r5)
            r5 = 0
        L32:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L6e
            java.lang.Object r6 = r4.next()
            java.lang.String r7 = "iterator.next()"
            kotlin.jvm.internal.l.f(r6, r7)
            com.airbnb.epoxy.j0 r6 = (com.airbnb.epoxy.j0) r6
            java.lang.ref.WeakReference<android.content.Context> r7 = r6.f37498c
            java.lang.Object r8 = r7.get()
            android.content.Context r8 = (android.content.Context) r8
            if (r8 != r0) goto L59
            if (r5 != 0) goto L51
            r5 = r6
            goto L32
        L51:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "A pool was already found"
            r9.<init>(r0)
            throw r9
        L59:
            java.lang.Object r7 = r7.get()
            android.content.Context r7 = (android.content.Context) r7
            boolean r7 = com.airbnb.epoxy.C3225b.a(r7)
            if (r7 == 0) goto L32
            androidx.recyclerview.widget.RecyclerView$t r6 = r6.f37496a
            r6.a()
            r4.remove()
            goto L32
        L6e:
            if (r5 != 0) goto L87
            com.airbnb.epoxy.j0 r5 = new com.airbnb.epoxy.j0
            java.lang.Object r1 = r1.invoke()
            androidx.recyclerview.widget.RecyclerView$t r1 = (androidx.recyclerview.widget.RecyclerView.t) r1
            r5.<init>(r0, r1, r2)
            androidx.lifecycle.u r0 = com.airbnb.epoxy.C3224a.a(r0)
            if (r0 == 0) goto L84
            r0.a(r5)
        L84:
            r3.add(r5)
        L87:
            androidx.recyclerview.widget.RecyclerView$t r0 = r5.f37496a
            r9.setRecycledViewPool(r0)
            return
    }

    public final int E0(int r1) {
            r0 = this;
            android.content.res.Resources r0 = r0.getResources()
            int r0 = r0.getDimensionPixelOffset(r1)
            return r0
    }

    public boolean F0() {
            r0 = this;
            r0 = 1
            return r0
    }

    public void G0(androidx.recyclerview.widget.RecyclerView.f<?> r2, boolean r3) {
            r1 = this;
            r0 = 0
            r1.setLayoutFrozen(r0)
            r0 = 1
            r1.r0(r2, r0, r3)
            r1.e0(r0)
            r1.requestLayout()
            r1.A0()
            r1.I0()
            return
    }

    public final void H0() {
            r3 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r3.getLayoutManager()
            com.airbnb.epoxy.r r3 = r3.f37381m1
            boolean r1 = r0 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r1 == 0) goto L29
            if (r3 == 0) goto L29
            int r1 = r3.getSpanCount()
            androidx.recyclerview.widget.GridLayoutManager r0 = (androidx.recyclerview.widget.GridLayoutManager) r0
            int r2 = r0.f33058i0
            if (r1 != r2) goto L1e
            androidx.recyclerview.widget.GridLayoutManager$c r1 = r0.f33063n0
            androidx.recyclerview.widget.GridLayoutManager$c r2 = r3.getSpanSizeLookup()
            if (r1 == r2) goto L29
        L1e:
            int r1 = r0.f33058i0
            r3.setSpanCount(r1)
            androidx.recyclerview.widget.GridLayoutManager$c r3 = r3.getSpanSizeLookup()
            r0.f33063n0 = r3
        L29:
            return
    }

    public final void I0() {
            r7 = this;
            java.util.ArrayList r0 = r7.f37387s1
            java.util.Iterator r1 = r0.iterator()
        L6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L16
            java.lang.Object r2 = r1.next()
            p6.b r2 = (p317p6.b) r2
            r7.l0(r2)
            goto L6
        L16:
            r0.clear()
            androidx.recyclerview.widget.RecyclerView$f r0 = r7.getAdapter()
            if (r0 != 0) goto L20
            goto L71
        L20:
            java.util.ArrayList r1 = r7.f37388t1
            java.util.Iterator r1 = r1.iterator()
        L26:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L71
            java.lang.Object r2 = r1.next()
            com.airbnb.epoxy.EpoxyRecyclerView$b r2 = (com.airbnb.epoxy.EpoxyRecyclerView.b) r2
            boolean r3 = r0 instanceof com.airbnb.epoxy.AbstractC3239p
            r4 = 0
            java.lang.String r5 = "errorHandler"
            java.lang.String r6 = "requestHolderFactory"
            if (r3 != 0) goto L5c
            com.airbnb.epoxy.r r3 = r7.f37381m1
            if (r3 != 0) goto L40
            goto L26
        L40:
            r2.getClass()
            java.util.List r7 = Bd.c.l(r4)
            kotlin.jvm.internal.l.g(r4, r6)
            kotlin.jvm.internal.l.g(r4, r5)
            p6.b r0 = new p6.b
            com.airbnb.epoxy.s r1 = r3.getAdapter()
            java.lang.String r2 = "epoxyController.adapter"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1, r7)
            throw r4
        L5c:
            com.airbnb.epoxy.p r0 = (com.airbnb.epoxy.AbstractC3239p) r0
            r2.getClass()
            java.util.List r7 = Bd.c.l(r4)
            kotlin.jvm.internal.l.g(r4, r6)
            kotlin.jvm.internal.l.g(r4, r5)
            p6.b r1 = new p6.b
            r1.<init>(r0, r7)
            throw r4
        L71:
            return
    }

    public final com.airbnb.epoxy.C3244v getSpacingDecorator() {
            r0 = this;
            com.airbnb.epoxy.v r0 = r0.f37380l1
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
            r2 = this;
            super.onAttachedToWindow()
            androidx.recyclerview.widget.RecyclerView$f<?> r0 = r2.f37382n1
            if (r0 == 0) goto Lb
            r1 = 0
            r2.G0(r0, r1)
        Lb:
            r2.A0()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
            r4 = this;
            super.onDetachedFromWindow()
            java.util.ArrayList r0 = r4.f37387s1
            java.util.Iterator r0 = r0.iterator()
        L9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f
            java.lang.Object r1 = r0.next()
            p6.b r1 = (p317p6.b) r1
            com.google.android.gms.internal.cast.B0 r1 = r1.f68108f
            java.lang.Object r1 = r1.f52868a
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L9
            java.lang.Object r2 = r1.next()
            p6.c r2 = (p317p6.c) r2
            r2.clear()
            goto L1f
        L2f:
            boolean r0 = r4.f37383o1
            if (r0 == 0) goto L5e
            int r0 = r4.f37384p1
            r1 = 1
            if (r0 <= 0) goto L41
            r4.f37385q1 = r1
            androidx.fragment.app.n r1 = r4.f37386r1
            long r2 = (long) r0
            r4.postDelayed(r1, r2)
            goto L5e
        L41:
            androidx.recyclerview.widget.RecyclerView$f r0 = r4.getAdapter()
            if (r0 == 0) goto L4d
            r2 = 0
            r4.G0(r2, r1)
            r4.f37382n1 = r0
        L4d:
            android.content.Context r0 = r4.getContext()
            boolean r0 = com.airbnb.epoxy.C3225b.a(r0)
            if (r0 == 0) goto L5e
            androidx.recyclerview.widget.RecyclerView$t r0 = r4.getRecycledViewPool()
            r0.a()
        L5e:
            android.content.Context r0 = r4.getContext()
            boolean r0 = com.airbnb.epoxy.C3225b.a(r0)
            if (r0 == 0) goto L6f
            androidx.recyclerview.widget.RecyclerView$t r4 = r4.getRecycledViewPool()
            r4.a()
        L6f:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
            r0 = this;
            r0.H0()
            super.requestLayout()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(androidx.recyclerview.widget.RecyclerView.f<?> r1) {
            r0 = this;
            super.setAdapter(r1)
            r0.A0()
            r0.I0()
            return
    }

    public final void setController(com.airbnb.epoxy.r r2) {
            r1 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.f37381m1 = r2
            com.airbnb.epoxy.s r2 = r2.getAdapter()
            r1.setAdapter(r2)
            r1.H0()
            return
    }

    public final void setControllerAndBuildModels(com.airbnb.epoxy.r r2) {
            r1 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.requestModelBuild()
            r1.setController(r2)
            return
    }

    public final void setDelayMsWhenRemovingAdapterOnDetach(int r1) {
            r0 = this;
            r0.f37384p1 = r1
            return
    }

    public final void setItemSpacingDp(int r1) {
            r0 = this;
            int r1 = r0.C0(r1)
            r0.setItemSpacingPx(r1)
            return
    }

    public void setItemSpacingPx(int r2) {
            r1 = this;
            com.airbnb.epoxy.v r0 = r1.f37380l1
            r1.i0(r0)
            r0.f37581a = r2
            if (r2 <= 0) goto Lc
            r1.g(r0)
        Lc:
            return
    }

    public final void setItemSpacingRes(int r1) {
            r0 = this;
            int r1 = r0.E0(r1)
            r0.setItemSpacingPx(r1)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(androidx.recyclerview.widget.RecyclerView.n r1) {
            r0 = this;
            super.setLayoutManager(r1)
            r0.H0()
            return
    }

    @Override // android.view.View
    public void setLayoutParams(android.view.ViewGroup.LayoutParams r2) {
            r1 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.g(r2, r0)
            android.view.ViewGroup$LayoutParams r0 = r1.getLayoutParams()
            if (r0 != 0) goto Ld
            r0 = 1
            goto Le
        Ld:
            r0 = 0
        Le:
            super.setLayoutParams(r2)
            if (r0 == 0) goto L20
            androidx.recyclerview.widget.RecyclerView$n r2 = r1.getLayoutManager()
            if (r2 != 0) goto L20
            androidx.recyclerview.widget.LinearLayoutManager r2 = r1.B0()
            r1.setLayoutManager(r2)
        L20:
            return
    }

    public void setModels(java.util.List<? extends com.airbnb.epoxy.AbstractC3245w<?>> r3) {
            r2 = this;
            java.lang.String r0 = "models"
            kotlin.jvm.internal.l.g(r3, r0)
            com.airbnb.epoxy.r r0 = r2.f37381m1
            boolean r1 = r0 instanceof com.airbnb.epoxy.SimpleEpoxyController
            if (r1 == 0) goto Le
            com.airbnb.epoxy.SimpleEpoxyController r0 = (com.airbnb.epoxy.SimpleEpoxyController) r0
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 != 0) goto L19
            com.airbnb.epoxy.SimpleEpoxyController r0 = new com.airbnb.epoxy.SimpleEpoxyController
            r0.<init>()
            r2.setController(r0)
        L19:
            r0.setModels(r3)
            return
    }

    public final void setRemoveAdapterWhenDetachedFromWindow(boolean r1) {
            r0 = this;
            r0.f37383o1 = r1
            return
    }

    public void z0() {
            r2 = this;
            com.airbnb.epoxy.r r0 = r2.f37381m1
            if (r0 == 0) goto L7
            r0.cancelPendingModelBuild()
        L7:
            r0 = 0
            r2.f37381m1 = r0
            r1 = 1
            r2.G0(r0, r1)
            return
    }
}
