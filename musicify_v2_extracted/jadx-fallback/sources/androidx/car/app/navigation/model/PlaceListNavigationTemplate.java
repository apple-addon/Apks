package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class PlaceListNavigationTemplate implements androidx.car.app.model.A {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Header mHeader;

    @java.lang.Deprecated
    private final androidx.car.app.model.Action mHeaderAction;
    private final boolean mIsLoading;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.model.ActionStrip mMapActionStrip;
    private final androidx.car.app.model.o mOnContentRefreshDelegate;
    private final androidx.car.app.navigation.model.a mPanModeDelegate;

    @java.lang.Deprecated
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private PlaceListNavigationTemplate() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mTitle = r0
            r1 = 0
            r2.mIsLoading = r1
            r2.mItemList = r0
            r2.mHeader = r0
            r2.mHeaderAction = r0
            r2.mActionStrip = r0
            r2.mMapActionStrip = r0
            r2.mPanModeDelegate = r0
            r2.mOnContentRefreshDelegate = r0
            return
    }

    public PlaceListNavigationTemplate(androidx.car.app.navigation.model.PlaceListNavigationTemplate.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.PlaceListNavigationTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.PlaceListNavigationTemplate r5 = (androidx.car.app.navigation.model.PlaceListNavigationTemplate) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L87
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L87
            androidx.car.app.model.ItemList r1 = r4.mItemList
            androidx.car.app.model.ItemList r3 = r5.mItemList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L87
            androidx.car.app.model.Action r1 = r4.mHeaderAction
            androidx.car.app.model.Action r3 = r5.mHeaderAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L87
            androidx.car.app.model.ActionStrip r1 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r3 = r5.mActionStrip
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L87
            androidx.car.app.model.ActionStrip r1 = r4.mMapActionStrip
            androidx.car.app.model.ActionStrip r3 = r5.mMapActionStrip
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L87
            androidx.car.app.navigation.model.a r1 = r4.mPanModeDelegate
            if (r1 != 0) goto L4a
            r1 = r0
            goto L4b
        L4a:
            r1 = r2
        L4b:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.navigation.model.a r3 = r5.mPanModeDelegate
            if (r3 != 0) goto L55
            r3 = r0
            goto L56
        L55:
            r3 = r2
        L56:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L87
            androidx.car.app.model.o r1 = r4.mOnContentRefreshDelegate
            if (r1 != 0) goto L66
            r1 = r0
            goto L67
        L66:
            r1 = r2
        L67:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.model.o r3 = r5.mOnContentRefreshDelegate
            if (r3 != 0) goto L71
            r3 = r0
            goto L72
        L71:
            r3 = r2
        L72:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L87
            androidx.car.app.model.Header r4 = r4.mHeader
            androidx.car.app.model.Header r5 = r5.mHeader
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L87
            return r0
        L87:
            return r2
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mActionStrip
            return r0
    }

    public androidx.car.app.model.Header getHeader() {
            r0 = this;
            androidx.car.app.model.Header r0 = r0.mHeader
            return r0
    }

    @java.lang.Deprecated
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

    public androidx.car.app.model.ActionStrip getMapActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mMapActionStrip
            return r0
    }

    public androidx.car.app.model.o getOnContentRefreshDelegate() {
            r0 = this;
            androidx.car.app.model.o r0 = r0.mOnContentRefreshDelegate
            return r0
    }

    public androidx.car.app.navigation.model.a getPanModeDelegate() {
            r0 = this;
            androidx.car.app.navigation.model.a r0 = r0.mPanModeDelegate
            return r0
    }

    @java.lang.Deprecated
    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r10 = this;
            androidx.car.app.model.CarText r0 = r10.mTitle
            boolean r1 = r10.mIsLoading
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.model.ItemList r2 = r10.mItemList
            androidx.car.app.model.Action r3 = r10.mHeaderAction
            androidx.car.app.model.ActionStrip r4 = r10.mActionStrip
            androidx.car.app.model.ActionStrip r5 = r10.mMapActionStrip
            androidx.car.app.navigation.model.a r6 = r10.mPanModeDelegate
            r7 = 0
            r8 = 1
            if (r6 != 0) goto L18
            r6 = r8
            goto L19
        L18:
            r6 = r7
        L19:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            androidx.car.app.model.o r9 = r10.mOnContentRefreshDelegate
            if (r9 != 0) goto L22
            r7 = r8
        L22:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            androidx.car.app.model.Header r8 = r10.mHeader
            java.lang.Object[] r10 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            int r10 = java.util.Objects.hash(r10)
            return r10
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "PlaceListNavigationTemplate"
            return r0
    }
}
