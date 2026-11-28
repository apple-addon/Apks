package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class PlaceListMapTemplate implements androidx.car.app.model.A {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Place mAnchor;
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.model.o mOnContentRefreshDelegate;
    private final boolean mShowCurrentLocation;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private PlaceListMapTemplate() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mShowCurrentLocation = r0
            r1.mIsLoading = r0
            r0 = 0
            r1.mTitle = r0
            r1.mItemList = r0
            r1.mHeaderAction = r0
            r1.mActionStrip = r0
            r1.mAnchor = r0
            r1.mOnContentRefreshDelegate = r0
            return
    }

    public PlaceListMapTemplate(androidx.car.app.model.PlaceListMapTemplate.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.PlaceListMapTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.PlaceListMapTemplate r5 = (androidx.car.app.model.PlaceListMapTemplate) r5
            boolean r1 = r4.mShowCurrentLocation
            boolean r3 = r5.mShowCurrentLocation
            if (r1 != r3) goto L67
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L67
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L67
            androidx.car.app.model.ItemList r1 = r4.mItemList
            androidx.car.app.model.ItemList r3 = r5.mItemList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L67
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            androidx.car.app.model.Action r3 = r5.mHeaderAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L67
            androidx.car.app.model.ActionStrip r1 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r3 = r5.mActionStrip
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L67
            androidx.car.app.model.Place r1 = r4.mAnchor
            androidx.car.app.model.Place r3 = r5.mAnchor
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L67
            androidx.car.app.model.o r4 = r4.mOnContentRefreshDelegate
            if (r4 != 0) goto L50
            r4 = r0
            goto L51
        L50:
            r4 = r2
        L51:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.car.app.model.o r5 = r5.mOnContentRefreshDelegate
            if (r5 != 0) goto L5b
            r5 = r0
            goto L5c
        L5b:
            r5 = r2
        L5c:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L67
            return r0
        L67:
            return r2
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mActionStrip
            return r0
    }

    public androidx.car.app.model.Place getAnchor() {
            r0 = this;
            androidx.car.app.model.Place r0 = r0.mAnchor
            return r0
    }

    public androidx.car.app.model.Action getHeaderAction() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mHeaderAction
            return r0
    }

    public androidx.car.app.model.ItemList getItemList() {
            r0 = this;
            androidx.car.app.model.ItemList r0 = r0.mItemList
            return r0
    }

    public androidx.car.app.model.o getOnContentRefreshDelegate() {
            r0 = this;
            androidx.car.app.model.o r0 = r0.mOnContentRefreshDelegate
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r9 = this;
            boolean r0 = r9.mShowCurrentLocation
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r9.mIsLoading
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            androidx.car.app.model.CarText r3 = r9.mTitle
            androidx.car.app.model.ItemList r4 = r9.mItemList
            androidx.car.app.model.Action r5 = r9.mHeaderAction
            androidx.car.app.model.ActionStrip r6 = r9.mActionStrip
            androidx.car.app.model.Place r7 = r9.mAnchor
            androidx.car.app.model.o r9 = r9.mOnContentRefreshDelegate
            if (r9 != 0) goto L1c
            r9 = 1
            goto L1d
        L1c:
            r9 = 0
        L1d:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7, r8}
            int r9 = java.util.Objects.hash(r9)
            return r9
    }

    public boolean isCurrentLocationEnabled() {
            r0 = this;
            boolean r0 = r0.mShowCurrentLocation
            return r0
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "PlaceListMapTemplate"
            return r0
    }
}
