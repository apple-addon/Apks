package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class GridTemplate implements androidx.car.app.model.A {
    public static final int ITEM_IMAGE_SHAPE_CIRCLE = 2;
    public static final int ITEM_IMAGE_SHAPE_UNSET = 1;
    public static final int ITEM_SIZE_LARGE = 4;
    public static final int ITEM_SIZE_MEDIUM = 2;
    public static final int ITEM_SIZE_SMALL = 1;
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final int mItemImageShape;
    private final int mItemSize;
    private final androidx.car.app.model.ItemList mSingleList;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private GridTemplate() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mIsLoading = r0
            r0 = 0
            r1.mTitle = r0
            r1.mHeaderAction = r0
            r1.mSingleList = r0
            r1.mActionStrip = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.mActions = r0
            r0 = 1
            r1.mItemSize = r0
            r1.mItemImageShape = r0
            return
    }

    public GridTemplate(androidx.car.app.model.GridTemplate.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.GridTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.GridTemplate r5 = (androidx.car.app.model.GridTemplate) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L51
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            androidx.car.app.model.Action r3 = r5.mHeaderAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            androidx.car.app.model.ItemList r1 = r4.mSingleList
            androidx.car.app.model.ItemList r3 = r5.mSingleList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            androidx.car.app.model.ActionStrip r1 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r3 = r5.mActionStrip
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            java.util.List<androidx.car.app.model.Action> r1 = r4.mActions
            java.util.List<androidx.car.app.model.Action> r3 = r5.mActions
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            int r1 = r4.mItemSize
            int r3 = r5.mItemSize
            if (r1 != r3) goto L51
            int r4 = r4.mItemImageShape
            int r5 = r5.mItemImageShape
            if (r4 != r5) goto L51
            return r0
        L51:
            return r2
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mActionStrip
            return r0
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActions
            return r0
    }

    public androidx.car.app.model.Action getHeaderAction() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mHeaderAction
            return r0
    }

    public int getItemImageShape() {
            r0 = this;
            int r0 = r0.mItemImageShape
            return r0
    }

    public int getItemSize() {
            r0 = this;
            int r0 = r0.mItemSize
            return r0
    }

    public androidx.car.app.model.ItemList getSingleList() {
            r0 = this;
            androidx.car.app.model.ItemList r0 = r0.mSingleList
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r8 = this;
            boolean r0 = r8.mIsLoading
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            androidx.car.app.model.CarText r2 = r8.mTitle
            androidx.car.app.model.Action r3 = r8.mHeaderAction
            androidx.car.app.model.ItemList r4 = r8.mSingleList
            androidx.car.app.model.ActionStrip r5 = r8.mActionStrip
            int r0 = r8.mItemSize
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            int r8 = r8.mItemImageShape
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r8 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7}
            int r8 = java.util.Objects.hash(r8)
            return r8
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "GridTemplate"
            return r0
    }
}
