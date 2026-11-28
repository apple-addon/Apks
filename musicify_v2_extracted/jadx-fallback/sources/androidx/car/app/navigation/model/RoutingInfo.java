package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RoutingInfo implements androidx.car.app.navigation.model.NavigationTemplate.b {
    private final androidx.car.app.model.Distance mCurrentDistance;
    private final androidx.car.app.navigation.model.Step mCurrentStep;
    private final boolean mIsLoading;
    private final androidx.car.app.model.CarIcon mJunctionImage;
    private final androidx.car.app.navigation.model.Step mNextStep;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private RoutingInfo() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mCurrentStep = r0
            r1.mCurrentDistance = r0
            r1.mNextStep = r0
            r1.mJunctionImage = r0
            r0 = 0
            r1.mIsLoading = r0
            return
    }

    public RoutingInfo(androidx.car.app.navigation.model.RoutingInfo.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.RoutingInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.RoutingInfo r5 = (androidx.car.app.navigation.model.RoutingInfo) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L3b
            androidx.car.app.navigation.model.Step r1 = r4.mCurrentStep
            androidx.car.app.navigation.model.Step r3 = r5.mCurrentStep
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3b
            androidx.car.app.model.Distance r1 = r4.mCurrentDistance
            androidx.car.app.model.Distance r3 = r5.mCurrentDistance
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3b
            androidx.car.app.navigation.model.Step r1 = r4.mNextStep
            androidx.car.app.navigation.model.Step r3 = r5.mNextStep
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3b
            androidx.car.app.model.CarIcon r4 = r4.mJunctionImage
            androidx.car.app.model.CarIcon r5 = r5.mJunctionImage
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L3b
            return r0
        L3b:
            return r2
    }

    public androidx.car.app.model.Distance getCurrentDistance() {
            r0 = this;
            androidx.car.app.model.Distance r0 = r0.mCurrentDistance
            return r0
    }

    public androidx.car.app.navigation.model.Step getCurrentStep() {
            r0 = this;
            androidx.car.app.navigation.model.Step r0 = r0.mCurrentStep
            return r0
    }

    public androidx.car.app.model.CarIcon getJunctionImage() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mJunctionImage
            return r0
    }

    public androidx.car.app.navigation.model.Step getNextStep() {
            r0 = this;
            androidx.car.app.navigation.model.Step r0 = r0.mNextStep
            return r0
    }

    public int hashCode() {
            r4 = this;
            androidx.car.app.navigation.model.Step r0 = r4.mCurrentStep
            androidx.car.app.model.Distance r1 = r4.mCurrentDistance
            androidx.car.app.navigation.model.Step r2 = r4.mNextStep
            androidx.car.app.model.CarIcon r3 = r4.mJunctionImage
            boolean r4 = r4.mIsLoading
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            int r4 = java.util.Objects.hash(r4)
            return r4
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "RoutingInfo"
            return r0
    }
}
