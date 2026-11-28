package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MapTemplate implements androidx.car.app.model.A {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.Header mHeader;
    private final androidx.car.app.model.ItemList mItemList;
    private final androidx.car.app.navigation.model.MapController mMapController;
    private final androidx.car.app.model.Pane mPane;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private MapTemplate() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mMapController = r0
            r1.mPane = r0
            r1.mItemList = r0
            r1.mHeader = r0
            r1.mActionStrip = r0
            return
    }

    public MapTemplate(androidx.car.app.navigation.model.MapTemplate.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.MapTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.MapTemplate r5 = (androidx.car.app.navigation.model.MapTemplate) r5
            androidx.car.app.model.Pane r1 = r4.mPane
            androidx.car.app.model.Pane r3 = r5.mPane
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.ItemList r1 = r4.mItemList
            androidx.car.app.model.ItemList r3 = r5.mItemList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.Header r1 = r4.mHeader
            androidx.car.app.model.Header r3 = r5.mHeader
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.navigation.model.MapController r1 = r4.mMapController
            androidx.car.app.navigation.model.MapController r3 = r5.mMapController
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.ActionStrip r4 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r5 = r5.mActionStrip
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L3f
            return r0
        L3f:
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

    public androidx.car.app.model.ItemList getItemList() {
            r0 = this;
            androidx.car.app.model.ItemList r0 = r0.mItemList
            return r0
    }

    public androidx.car.app.navigation.model.MapController getMapController() {
            r0 = this;
            androidx.car.app.navigation.model.MapController r0 = r0.mMapController
            return r0
    }

    public androidx.car.app.model.Pane getPane() {
            r0 = this;
            androidx.car.app.model.Pane r0 = r0.mPane
            return r0
    }

    public int hashCode() {
            r4 = this;
            androidx.car.app.navigation.model.MapController r0 = r4.mMapController
            androidx.car.app.model.Pane r1 = r4.mPane
            androidx.car.app.model.ItemList r2 = r4.mItemList
            androidx.car.app.model.Header r3 = r4.mHeader
            androidx.car.app.model.ActionStrip r4 = r4.mActionStrip
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            int r4 = java.util.Objects.hash(r4)
            return r4
    }
}
