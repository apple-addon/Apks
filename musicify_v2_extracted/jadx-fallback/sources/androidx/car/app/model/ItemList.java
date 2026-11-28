package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ItemList {
    private final java.util.List<androidx.car.app.model.i> mItems;
    private final androidx.car.app.model.CarText mNoItemsMessage;
    private final androidx.car.app.model.r mOnItemVisibilityChangedDelegate;
    private final androidx.car.app.model.t mOnSelectedDelegate;
    private final int mSelectedIndex;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f29892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.car.app.model.t f29894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.car.app.model.r f29895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.car.app.model.CarText f29896e;

        public a(androidx.car.app.model.ItemList r2) {
                r1 = this;
                r1.<init>()
                int r0 = r2.getSelectedIndex()
                r1.f29893b = r0
                androidx.car.app.model.t r0 = r2.getOnSelectedDelegate()
                r1.f29894c = r0
                androidx.car.app.model.r r0 = r2.getOnItemVisibilityChangedDelegate()
                r1.f29895d = r0
                androidx.car.app.model.CarText r0 = r2.getNoItemsMessage()
                r1.f29896e = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List r2 = r2.getItems()
                r0.<init>(r2)
                r1.f29892a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
    }

    private ItemList() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mSelectedIndex = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.mItems = r0
            r0 = 0
            r1.mNoItemsMessage = r0
            r1.mOnSelectedDelegate = r0
            r1.mOnItemVisibilityChangedDelegate = r0
            return
    }

    public ItemList(androidx.car.app.model.ItemList.a r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.f29893b
            r1.mSelectedIndex = r0
            java.util.ArrayList r0 = r2.f29892a
            java.util.List r0 = Bi.e.l(r0)
            r1.mItems = r0
            androidx.car.app.model.CarText r0 = r2.f29896e
            r1.mNoItemsMessage = r0
            androidx.car.app.model.t r0 = r2.f29894c
            r1.mOnSelectedDelegate = r0
            androidx.car.app.model.r r2 = r2.f29895d
            r1.mOnItemVisibilityChangedDelegate = r2
            return
    }

    public static androidx.car.app.model.l getOnClickDelegate(androidx.car.app.model.i r1) {
            boolean r0 = r1 instanceof androidx.car.app.model.Row
            if (r0 == 0) goto Lb
            androidx.car.app.model.Row r1 = (androidx.car.app.model.Row) r1
            androidx.car.app.model.l r1 = r1.getOnClickDelegate()
            return r1
        Lb:
            boolean r0 = r1 instanceof androidx.car.app.model.GridItem
            if (r0 == 0) goto L16
            androidx.car.app.model.GridItem r1 = (androidx.car.app.model.GridItem) r1
            androidx.car.app.model.l r1 = r1.getOnClickDelegate()
            return r1
        L16:
            r1 = 0
            return r1
    }

    public static androidx.car.app.model.Toggle getToggle(androidx.car.app.model.i r1) {
            boolean r0 = r1 instanceof androidx.car.app.model.Row
            if (r0 == 0) goto Lb
            androidx.car.app.model.Row r1 = (androidx.car.app.model.Row) r1
            androidx.car.app.model.Toggle r1 = r1.getToggle()
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.ItemList
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.ItemList r5 = (androidx.car.app.model.ItemList) r5
            int r1 = r4.mSelectedIndex
            int r3 = r5.mSelectedIndex
            if (r1 != r3) goto L5f
            java.util.List<androidx.car.app.model.i> r1 = r4.mItems
            java.util.List<androidx.car.app.model.i> r3 = r5.mItems
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L5f
            androidx.car.app.model.t r1 = r4.mOnSelectedDelegate
            if (r1 != 0) goto L22
            r1 = r0
            goto L23
        L22:
            r1 = r2
        L23:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.model.t r3 = r5.mOnSelectedDelegate
            if (r3 != 0) goto L2d
            r3 = r0
            goto L2e
        L2d:
            r3 = r2
        L2e:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L5f
            androidx.car.app.model.r r1 = r4.mOnItemVisibilityChangedDelegate
            if (r1 != 0) goto L3e
            r1 = r0
            goto L3f
        L3e:
            r1 = r2
        L3f:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.model.r r3 = r5.mOnItemVisibilityChangedDelegate
            if (r3 != 0) goto L49
            r3 = r0
            goto L4a
        L49:
            r3 = r2
        L4a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L5f
            androidx.car.app.model.CarText r4 = r4.mNoItemsMessage
            androidx.car.app.model.CarText r5 = r5.mNoItemsMessage
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L5f
            return r0
        L5f:
            return r2
    }

    public java.util.List<androidx.car.app.model.i> getItems() {
            r0 = this;
            java.util.List<androidx.car.app.model.i> r0 = r0.mItems
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public androidx.car.app.model.CarText getNoItemsMessage() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mNoItemsMessage
            return r0
    }

    public androidx.car.app.model.r getOnItemVisibilityChangedDelegate() {
            r0 = this;
            androidx.car.app.model.r r0 = r0.mOnItemVisibilityChangedDelegate
            return r0
    }

    public androidx.car.app.model.t getOnSelectedDelegate() {
            r0 = this;
            androidx.car.app.model.t r0 = r0.mOnSelectedDelegate
            return r0
    }

    public int getSelectedIndex() {
            r0 = this;
            int r0 = r0.mSelectedIndex
            return r0
    }

    public int hashCode() {
            r6 = this;
            int r0 = r6.mSelectedIndex
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List<androidx.car.app.model.i> r1 = r6.mItems
            androidx.car.app.model.t r2 = r6.mOnSelectedDelegate
            r3 = 0
            r4 = 1
            if (r2 != 0) goto L10
            r2 = r4
            goto L11
        L10:
            r2 = r3
        L11:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.car.app.model.r r5 = r6.mOnItemVisibilityChangedDelegate
            if (r5 != 0) goto L1a
            r3 = r4
        L1a:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            androidx.car.app.model.CarText r6 = r6.mNoItemsMessage
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r6}
            int r6 = java.util.Objects.hash(r6)
            return r6
    }

    public androidx.car.app.model.ItemList.a toBuilder() {
            r1 = this;
            androidx.car.app.model.ItemList$a r0 = new androidx.car.app.model.ItemList$a
            r0.<init>(r1)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ items: "
            r0.<init>(r1)
            java.util.List<androidx.car.app.model.i> r1 = r2.mItems
            if (r1 == 0) goto L10
            java.lang.String r1 = r1.toString()
            goto L11
        L10:
            r1 = 0
        L11:
            r0.append(r1)
            java.lang.String r1 = ", selected: "
            r0.append(r1)
            int r2 = r2.mSelectedIndex
            java.lang.String r1 = "]"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
