package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Trip {
    private final androidx.car.app.model.CarText mCurrentRoad;
    private final java.util.List<androidx.car.app.navigation.model.TravelEstimate> mDestinationTravelEstimates;
    private final java.util.List<androidx.car.app.navigation.model.Destination> mDestinations;
    private final boolean mIsLoading;
    private final java.util.List<androidx.car.app.navigation.model.TravelEstimate> mStepTravelEstimates;
    private final java.util.List<androidx.car.app.navigation.model.Step> mSteps;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Trip() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.mDestinations = r0
            r1.mSteps = r0
            r1.mDestinationTravelEstimates = r0
            r1.mStepTravelEstimates = r0
            r0 = 0
            r1.mCurrentRoad = r0
            r0 = 0
            r1.mIsLoading = r0
            return
    }

    public Trip(androidx.car.app.navigation.model.Trip.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.Trip
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.Trip r5 = (androidx.car.app.navigation.model.Trip) r5
            java.util.List<androidx.car.app.navigation.model.Destination> r1 = r4.mDestinations
            java.util.List<androidx.car.app.navigation.model.Destination> r3 = r5.mDestinations
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            java.util.List<androidx.car.app.navigation.model.Step> r1 = r4.mSteps
            java.util.List<androidx.car.app.navigation.model.Step> r3 = r5.mSteps
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r1 = r4.mDestinationTravelEstimates
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r3 = r5.mDestinationTravelEstimates
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r1 = r4.mStepTravelEstimates
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r3 = r5.mStepTravelEstimates
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            androidx.car.app.model.CarText r1 = r4.mCurrentRoad
            androidx.car.app.model.CarText r3 = r5.mCurrentRoad
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            boolean r4 = r4.mIsLoading
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r5 = r5.mIsLoading
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L51
            return r0
        L51:
            return r2
    }

    public androidx.car.app.model.CarText getCurrentRoad() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mCurrentRoad
            return r0
    }

    public java.util.List<androidx.car.app.navigation.model.TravelEstimate> getDestinationTravelEstimates() {
            r0 = this;
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r0 = r0.mDestinationTravelEstimates
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public java.util.List<androidx.car.app.navigation.model.Destination> getDestinations() {
            r0 = this;
            java.util.List<androidx.car.app.navigation.model.Destination> r0 = r0.mDestinations
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public java.util.List<androidx.car.app.navigation.model.TravelEstimate> getStepTravelEstimates() {
            r0 = this;
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r0 = r0.mStepTravelEstimates
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public java.util.List<androidx.car.app.navigation.model.Step> getSteps() {
            r0 = this;
            java.util.List<androidx.car.app.navigation.model.Step> r0 = r0.mSteps
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.util.List<androidx.car.app.navigation.model.Destination> r0 = r4.mDestinations
            java.util.List<androidx.car.app.navigation.model.Step> r1 = r4.mSteps
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r2 = r4.mDestinationTravelEstimates
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r3 = r4.mStepTravelEstimates
            androidx.car.app.model.CarText r4 = r4.mCurrentRoad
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
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ destinations : "
            r0.<init>(r1)
            java.util.List<androidx.car.app.navigation.model.Destination> r1 = r2.mDestinations
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = ", steps: "
            r0.append(r1)
            java.util.List<androidx.car.app.navigation.model.Step> r1 = r2.mSteps
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = ", dest estimates: "
            r0.append(r1)
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r1 = r2.mDestinationTravelEstimates
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = ", step estimates: "
            r0.append(r1)
            java.util.List<androidx.car.app.navigation.model.TravelEstimate> r1 = r2.mStepTravelEstimates
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.String r1 = ", road: "
            r0.append(r1)
            androidx.car.app.model.CarText r1 = r2.mCurrentRoad
            java.lang.String r1 = androidx.car.app.model.CarText.toShortString(r1)
            r0.append(r1)
            java.lang.String r1 = ", isLoading: "
            r0.append(r1)
            boolean r2 = r2.mIsLoading
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
