package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MapController {
    private final androidx.car.app.model.ActionStrip mMapActionStrip;
    private final androidx.car.app.navigation.model.a mPanModeDelegate;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private MapController() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mPanModeDelegate = r0
            r1.mMapActionStrip = r0
            return
    }

    public MapController(androidx.car.app.navigation.model.MapController.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.MapController
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.MapController r5 = (androidx.car.app.navigation.model.MapController) r5
            androidx.car.app.navigation.model.a r1 = r4.mPanModeDelegate
            if (r1 != 0) goto L12
            r1 = r0
            goto L13
        L12:
            r1 = r2
        L13:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.navigation.model.a r3 = r5.mPanModeDelegate
            if (r3 != 0) goto L1d
            r3 = r0
            goto L1e
        L1d:
            r3 = r2
        L1e:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L33
            androidx.car.app.model.ActionStrip r4 = r4.mMapActionStrip
            androidx.car.app.model.ActionStrip r5 = r5.mMapActionStrip
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L33
            return r0
        L33:
            return r2
    }

    public androidx.car.app.model.ActionStrip getMapActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mMapActionStrip
            return r0
    }

    public androidx.car.app.navigation.model.a getPanModeDelegate() {
            r0 = this;
            androidx.car.app.navigation.model.a r0 = r0.mPanModeDelegate
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.car.app.navigation.model.a r0 = r1.mPanModeDelegate
            androidx.car.app.model.ActionStrip r1 = r1.mMapActionStrip
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }
}
