package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class TravelEstimate {
    public static final long REMAINING_TIME_UNKNOWN = -1;
    private final androidx.car.app.model.DateTimeWithZone mArrivalTimeAtDestination;
    private final androidx.car.app.model.Distance mRemainingDistance;
    private final androidx.car.app.model.CarColor mRemainingDistanceColor;
    private final androidx.car.app.model.CarColor mRemainingTimeColor;
    private final long mRemainingTimeSeconds;
    private final androidx.car.app.model.CarIcon mTripIcon;
    private final androidx.car.app.model.CarText mTripText;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private TravelEstimate() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.mRemainingDistance = r0
            r1 = 0
            r3.mRemainingTimeSeconds = r1
            r3.mArrivalTimeAtDestination = r0
            androidx.car.app.model.CarColor r1 = androidx.car.app.model.CarColor.DEFAULT
            r3.mRemainingTimeColor = r1
            r3.mRemainingDistanceColor = r1
            r3.mTripText = r0
            r3.mTripIcon = r0
            return
    }

    public TravelEstimate(androidx.car.app.navigation.model.TravelEstimate.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.car.app.navigation.model.TravelEstimate
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.TravelEstimate r8 = (androidx.car.app.navigation.model.TravelEstimate) r8
            androidx.car.app.model.Distance r1 = r7.mRemainingDistance
            androidx.car.app.model.Distance r3 = r8.mRemainingDistance
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            long r3 = r7.mRemainingTimeSeconds
            long r5 = r8.mRemainingTimeSeconds
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L51
            androidx.car.app.model.DateTimeWithZone r1 = r7.mArrivalTimeAtDestination
            androidx.car.app.model.DateTimeWithZone r3 = r8.mArrivalTimeAtDestination
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            androidx.car.app.model.CarColor r1 = r7.mRemainingTimeColor
            androidx.car.app.model.CarColor r3 = r8.mRemainingTimeColor
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            androidx.car.app.model.CarColor r1 = r7.mRemainingDistanceColor
            androidx.car.app.model.CarColor r3 = r8.mRemainingDistanceColor
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            androidx.car.app.model.CarText r1 = r7.mTripText
            androidx.car.app.model.CarText r3 = r8.mTripText
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L51
            androidx.car.app.model.CarIcon r7 = r7.mTripIcon
            androidx.car.app.model.CarIcon r8 = r8.mTripIcon
            boolean r7 = java.util.Objects.equals(r7, r8)
            if (r7 == 0) goto L51
            return r0
        L51:
            return r2
    }

    public androidx.car.app.model.DateTimeWithZone getArrivalTimeAtDestination() {
            r0 = this;
            androidx.car.app.model.DateTimeWithZone r0 = r0.mArrivalTimeAtDestination
            return r0
    }

    public androidx.car.app.model.Distance getRemainingDistance() {
            r0 = this;
            androidx.car.app.model.Distance r0 = r0.mRemainingDistance
            return r0
    }

    public androidx.car.app.model.CarColor getRemainingDistanceColor() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mRemainingDistanceColor
            return r0
    }

    public androidx.car.app.model.CarColor getRemainingTimeColor() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mRemainingTimeColor
            return r0
    }

    public long getRemainingTimeSeconds() {
            r4 = this;
            long r0 = r4.mRemainingTimeSeconds
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L9
            return r0
        L9:
            r0 = -1
            return r0
    }

    public androidx.car.app.model.CarIcon getTripIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mTripIcon
            return r0
    }

    public androidx.car.app.model.CarText getTripText() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTripText
            return r0
    }

    public int hashCode() {
            r7 = this;
            androidx.car.app.model.Distance r0 = r7.mRemainingDistance
            long r1 = r7.mRemainingTimeSeconds
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            androidx.car.app.model.DateTimeWithZone r2 = r7.mArrivalTimeAtDestination
            androidx.car.app.model.CarColor r3 = r7.mRemainingTimeColor
            androidx.car.app.model.CarColor r4 = r7.mRemainingDistanceColor
            androidx.car.app.model.CarText r5 = r7.mTripText
            androidx.car.app.model.CarIcon r6 = r7.mTripIcon
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Objects.hash(r7)
            return r7
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ remaining distance: "
            r0.<init>(r1)
            androidx.car.app.model.Distance r1 = r3.mRemainingDistance
            r0.append(r1)
            java.lang.String r1 = ", time (s): "
            r0.append(r1)
            long r1 = r3.mRemainingTimeSeconds
            r0.append(r1)
            java.lang.String r1 = ", ETA: "
            r0.append(r1)
            androidx.car.app.model.DateTimeWithZone r3 = r3.mArrivalTimeAtDestination
            r0.append(r3)
            java.lang.String r3 = "]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
