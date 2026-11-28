package com.airbnb.epoxy.paging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public abstract class PagingEpoxyController<T> extends com.airbnb.epoxy.r {
    private static final androidx.paging.T.d DEFAULT_CONFIG = null;
    private final androidx.paging.T.b callback;
    private androidx.paging.T.d customConfig;
    private boolean hasNotifiedInsufficientPageSize;
    private boolean isFirstBuildForList;
    private int lastBoundPositionWithinList;
    private int lastBuiltLowerBound;
    private int lastBuiltUpperBound;
    private java.util.List<T> list;
    private androidx.paging.T<T> pagedList;
    private boolean scrollingTowardsEnd;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.paging.T.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.airbnb.epoxy.paging.PagingEpoxyController f37518a;

        public a(com.airbnb.epoxy.paging.PagingEpoxyController r1) {
                r0 = this;
                r0.f37518a = r1
                r0.<init>()
                return
        }

        @Override // androidx.paging.T.b
        public final void a(int r1, int r2) {
                r0 = this;
                com.airbnb.epoxy.paging.PagingEpoxyController r0 = r0.f37518a
                com.airbnb.epoxy.paging.PagingEpoxyController.access$000(r0)
                return
        }

        @Override // androidx.paging.T.b
        public final void b(int r1, int r2) {
                r0 = this;
                com.airbnb.epoxy.paging.PagingEpoxyController r0 = r0.f37518a
                com.airbnb.epoxy.paging.PagingEpoxyController.access$000(r0)
                return
        }

        @Override // androidx.paging.T.b
        public final void c(int r1, int r2) {
                r0 = this;
                com.airbnb.epoxy.paging.PagingEpoxyController r0 = r0.f37518a
                com.airbnb.epoxy.paging.PagingEpoxyController.access$000(r0)
                return
        }
    }

    static {
            androidx.paging.T$d$a r0 = new androidx.paging.T$d$a
            r0.<init>()
            r1 = 0
            r0.f32621d = r1
            r1 = 100
            r0.b(r1)
            r0.f32620c = r1
            r1 = 20
            r0.f32619b = r1
            androidx.paging.T$d r0 = r0.a()
            com.airbnb.epoxy.paging.PagingEpoxyController.DEFAULT_CONFIG = r0
            return
    }

    public PagingEpoxyController() {
            r2 = this;
            r2.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r2.list = r0
            r0 = 0
            r2.lastBoundPositionWithinList = r0
            r1 = 1
            r2.scrollingTowardsEnd = r1
            r2.lastBuiltLowerBound = r0
            r2.lastBuiltUpperBound = r0
            r0 = 0
            r2.customConfig = r0
            r2.isFirstBuildForList = r1
            com.airbnb.epoxy.paging.PagingEpoxyController$a r0 = new com.airbnb.epoxy.paging.PagingEpoxyController$a
            r0.<init>(r2)
            r2.callback = r0
            return
    }

    public static /* synthetic */ void access$000(com.airbnb.epoxy.paging.PagingEpoxyController r0) {
            r0.updatePagedListSnapshot()
            return
    }

    private androidx.paging.T.d config() {
            r1 = this;
            androidx.paging.T$d r0 = r1.customConfig
            if (r0 == 0) goto L5
            return r0
        L5:
            androidx.paging.T<T> r1 = r1.pagedList
            if (r1 == 0) goto Lc
            androidx.paging.T$d r1 = r1.f32609e
            return r1
        Lc:
            androidx.paging.T$d r1 = com.airbnb.epoxy.paging.PagingEpoxyController.DEFAULT_CONFIG
            return r1
    }

    private boolean hasBuiltFirstItem() {
            r0 = this;
            int r0 = r0.lastBuiltLowerBound
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    private boolean hasBuiltLastItem() {
            r1 = this;
            int r0 = r1.lastBuiltUpperBound
            int r1 = r1.totalListSize()
            if (r0 < r1) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    private void updatePagedListSnapshot() {
            r2 = this;
            androidx.paging.T<T> r0 = r2.pagedList
            if (r0 != 0) goto L7
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            goto L14
        L7:
            boolean r1 = r0.r()
            if (r1 == 0) goto Le
            goto L14
        Le:
            androidx.paging.m0 r1 = new androidx.paging.m0
            r1.<init>(r0)
            r0 = r1
        L14:
            r2.list = r0
            r2.requestModelBuild()
            return
    }

    @Override // com.airbnb.epoxy.r
    public final void buildModels() {
            r6 = this;
            boolean r0 = r6.isFirstBuildForList
            if (r0 == 0) goto Lb
            androidx.paging.T$d r0 = r6.config()
            int r0 = r0.f32617d
            goto L11
        Lb:
            androidx.paging.T$d r0 = r6.config()
            int r0 = r0.f32614a
        L11:
            java.util.List<T> r1 = r6.list
            boolean r1 = r1.isEmpty()
            r2 = 0
            if (r1 != 0) goto L1c
            r6.isFirstBuildForList = r2
        L1c:
            com.airbnb.epoxy.s r1 = r6.getAdapter()
            com.airbnb.epoxy.h r1 = r1.f37487f
            F.u<com.airbnb.epoxy.J> r1 = r1.f37491a
            int r1 = r1.k()
            boolean r3 = r6.hasNotifiedInsufficientPageSize
            r4 = 1
            if (r3 != 0) goto L3b
            if (r1 <= r0) goto L3b
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r3 = "The page size specified in your PagedList config is smaller than the number of items shown on screen. Increase your page size and/or initial load size."
            r1.<init>(r3)
            r6.onExceptionSwallowed(r1)
            r6.hasNotifiedInsufficientPageSize = r4
        L3b:
            boolean r1 = r6.scrollingTowardsEnd
            if (r1 == 0) goto L43
            r1 = 1060320051(0x3f333333, float:0.7)
            goto L46
        L43:
            r1 = 1050253722(0x3e99999a, float:0.3)
        L46:
            float r3 = (float) r0
            float r3 = r3 * r1
            int r1 = (int) r3
            int r0 = r0 - r1
            java.util.List<T> r3 = r6.list
            int r3 = r3.size()
            int r5 = r6.lastBoundPositionWithinList
            int r3 = r3 - r5
            int r3 = r3 - r4
            int r3 = r1 - r3
            if (r3 <= 0) goto L5a
            int r0 = r0 + r3
            int r1 = r1 - r3
        L5a:
            int r3 = r0 - r5
            if (r3 <= 0) goto L60
            int r0 = r0 - r3
            int r1 = r1 + r3
        L60:
            int r5 = r5 - r0
            int r0 = java.lang.Math.max(r5, r2)
            r6.lastBuiltLowerBound = r0
            int r0 = r6.lastBoundPositionWithinList
            int r0 = r0 + r1
            java.util.List<T> r1 = r6.list
            int r1 = r1.size()
            int r0 = java.lang.Math.min(r0, r1)
            r6.lastBuiltUpperBound = r0
            java.util.List<T> r1 = r6.list
            int r2 = r6.lastBuiltLowerBound
            java.util.List r0 = r1.subList(r2, r0)
            r6.buildModels(r0)
            return
    }

    public abstract void buildModels(java.util.List<T> r1);

    public java.util.List<T> getCurrentList() {
            r0 = this;
            java.util.List<T> r0 = r0.list
            return r0
    }

    public androidx.paging.T<T> getPagedList() {
            r0 = this;
            androidx.paging.T<T> r0 = r0.pagedList
            return r0
    }

    @Override // com.airbnb.epoxy.r
    public void onModelBound(com.airbnb.epoxy.J r1, com.airbnb.epoxy.AbstractC3245w<?> r2, int r3, com.airbnb.epoxy.AbstractC3245w<?> r4) {
            r0 = this;
            int r1 = r0.lastBuiltLowerBound
            int r1 = r1 + r3
            androidx.paging.T<T> r2 = r0.pagedList
            if (r2 == 0) goto L12
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L12
            androidx.paging.T<T> r2 = r0.pagedList
            r2.s(r1)
        L12:
            int r2 = r0.lastBoundPositionWithinList
            if (r2 >= r1) goto L18
            r2 = 1
            goto L19
        L18:
            r2 = 0
        L19:
            r0.scrollingTowardsEnd = r2
            r0.lastBoundPositionWithinList = r1
            androidx.paging.T$d r1 = r0.config()
            int r1 = r1.f32615b
            com.airbnb.epoxy.s r2 = r0.getAdapter()
            int r2 = r2.l
            int r2 = r2 - r3
            if (r2 >= r1) goto L36
            boolean r2 = r0.hasBuiltLastItem()
            if (r2 != 0) goto L36
            boolean r2 = r0.scrollingTowardsEnd
            if (r2 != 0) goto L42
        L36:
            if (r3 >= r1) goto L45
            boolean r1 = r0.hasBuiltFirstItem()
            if (r1 != 0) goto L45
            boolean r1 = r0.scrollingTowardsEnd
            if (r1 != 0) goto L45
        L42:
            r0.requestModelBuild()
        L45:
            return
    }

    public void setConfig(androidx.paging.T.d r1) {
            r0 = this;
            r0.customConfig = r1
            return
    }

    public void setList(androidx.paging.T<T> r3) {
            r2 = this;
            androidx.paging.T<T> r0 = r2.pagedList
            if (r3 != r0) goto L5
            return
        L5:
            r2.pagedList = r3
            if (r0 == 0) goto Le
            androidx.paging.T$b r1 = r2.callback
            r0.B(r1)
        Le:
            if (r3 == 0) goto L1a
            androidx.paging.T$b r0 = r2.callback
            java.lang.String r1 = "callback"
            kotlin.jvm.internal.l.g(r0, r1)
            r3.d(r0)
        L1a:
            r3 = 1
            r2.isFirstBuildForList = r3
            r2.updatePagedListSnapshot()
            return
    }

    public void setList(java.util.List<T> r2) {
            r1 = this;
            java.util.List<T> r0 = r1.list
            if (r2 != r0) goto L5
            return
        L5:
            androidx.paging.T<T> r0 = r1.pagedList
            if (r0 == 0) goto Ld
            r0 = 0
            r1.setList(r0)
        Ld:
            if (r2 != 0) goto L11
            java.util.List r2 = java.util.Collections.EMPTY_LIST
        L11:
            r1.list = r2
            r2 = 1
            r1.isFirstBuildForList = r2
            r1.requestModelBuild()
            return
    }

    public int totalListSize() {
            r1 = this;
            androidx.paging.T<T> r0 = r1.pagedList
            if (r0 == 0) goto Lb
            androidx.paging.V<T> r1 = r0.f32608d
            int r1 = r1.getSize()
            return r1
        Lb:
            java.util.List<T> r1 = r1.list
            int r1 = r1.size()
            return r1
    }
}
