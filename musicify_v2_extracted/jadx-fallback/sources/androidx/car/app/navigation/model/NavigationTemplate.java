package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationTemplate implements androidx.car.app.model.A {
    private final androidx.car.app.model.ActionStrip mActionStrip;
    private final androidx.car.app.model.CarColor mBackgroundColor;
    private final androidx.car.app.navigation.model.TravelEstimate mDestinationTravelEstimate;
    private final androidx.car.app.model.ActionStrip mMapActionStrip;
    private final androidx.car.app.navigation.model.NavigationTemplate.b mNavigationInfo;
    private final androidx.car.app.navigation.model.a mPanModeDelegate;
    private final androidx.car.app.model.Toggle mPanModeToggle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    private NavigationTemplate() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mNavigationInfo = r0
            r1.mBackgroundColor = r0
            r1.mDestinationTravelEstimate = r0
            r1.mActionStrip = r0
            r1.mMapActionStrip = r0
            r1.mPanModeToggle = r0
            r1.mPanModeDelegate = r0
            return
    }

    public NavigationTemplate(androidx.car.app.navigation.model.NavigationTemplate.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.NavigationTemplate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.NavigationTemplate r5 = (androidx.car.app.navigation.model.NavigationTemplate) r5
            androidx.car.app.navigation.model.NavigationTemplate$b r1 = r4.mNavigationInfo
            androidx.car.app.navigation.model.NavigationTemplate$b r3 = r5.mNavigationInfo
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L65
            androidx.car.app.model.CarColor r1 = r4.mBackgroundColor
            androidx.car.app.model.CarColor r3 = r5.mBackgroundColor
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L65
            androidx.car.app.navigation.model.TravelEstimate r1 = r4.mDestinationTravelEstimate
            androidx.car.app.navigation.model.TravelEstimate r3 = r5.mDestinationTravelEstimate
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L65
            androidx.car.app.model.ActionStrip r1 = r4.mActionStrip
            androidx.car.app.model.ActionStrip r3 = r5.mActionStrip
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L65
            androidx.car.app.model.ActionStrip r1 = r4.mMapActionStrip
            androidx.car.app.model.ActionStrip r3 = r5.mMapActionStrip
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L65
            androidx.car.app.model.Toggle r1 = r4.mPanModeToggle
            androidx.car.app.model.Toggle r3 = r5.mPanModeToggle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L65
            androidx.car.app.navigation.model.a r4 = r4.mPanModeDelegate
            if (r4 != 0) goto L4e
            r4 = r0
            goto L4f
        L4e:
            r4 = r2
        L4f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.car.app.navigation.model.a r5 = r5.mPanModeDelegate
            if (r5 != 0) goto L59
            r5 = r0
            goto L5a
        L59:
            r5 = r2
        L5a:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L65
            return r0
        L65:
            return r2
    }

    public androidx.car.app.model.ActionStrip getActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mActionStrip
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.CarColor getBackgroundColor() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mBackgroundColor
            return r0
    }

    public androidx.car.app.navigation.model.TravelEstimate getDestinationTravelEstimate() {
            r0 = this;
            androidx.car.app.navigation.model.TravelEstimate r0 = r0.mDestinationTravelEstimate
            return r0
    }

    public androidx.car.app.model.ActionStrip getMapActionStrip() {
            r0 = this;
            androidx.car.app.model.ActionStrip r0 = r0.mMapActionStrip
            return r0
    }

    public androidx.car.app.navigation.model.NavigationTemplate.b getNavigationInfo() {
            r0 = this;
            androidx.car.app.navigation.model.NavigationTemplate$b r0 = r0.mNavigationInfo
            return r0
    }

    public androidx.car.app.navigation.model.a getPanModeDelegate() {
            r0 = this;
            androidx.car.app.navigation.model.a r0 = r0.mPanModeDelegate
            return r0
    }

    @java.lang.Deprecated
    public androidx.car.app.model.Toggle getPanModeToggle() {
            r0 = this;
            androidx.car.app.model.Toggle r0 = r0.mPanModeToggle
            return r0
    }

    public int hashCode() {
            r7 = this;
            androidx.car.app.navigation.model.NavigationTemplate$b r0 = r7.mNavigationInfo
            androidx.car.app.model.CarColor r1 = r7.mBackgroundColor
            androidx.car.app.navigation.model.TravelEstimate r2 = r7.mDestinationTravelEstimate
            androidx.car.app.model.ActionStrip r3 = r7.mActionStrip
            androidx.car.app.model.ActionStrip r4 = r7.mMapActionStrip
            androidx.car.app.model.Toggle r5 = r7.mPanModeToggle
            androidx.car.app.navigation.model.a r7 = r7.mPanModeDelegate
            if (r7 != 0) goto L12
            r7 = 1
            goto L13
        L12:
            r7 = 0
        L13:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Objects.hash(r7)
            return r7
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "NavigationTemplate"
            return r0
    }
}
