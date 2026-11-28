package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class LaneDirection {
    public static final int SHAPE_NORMAL_LEFT = 5;
    public static final int SHAPE_NORMAL_RIGHT = 6;
    public static final int SHAPE_SHARP_LEFT = 7;
    public static final int SHAPE_SHARP_RIGHT = 8;
    public static final int SHAPE_SLIGHT_LEFT = 3;
    public static final int SHAPE_SLIGHT_RIGHT = 4;
    public static final int SHAPE_STRAIGHT = 2;
    public static final int SHAPE_UNKNOWN = 1;
    public static final int SHAPE_U_TURN_LEFT = 9;
    public static final int SHAPE_U_TURN_RIGHT = 10;
    private final boolean mIsRecommended;
    private final int mShape;

    private LaneDirection() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.mShape = r0
            r0 = 0
            r1.mIsRecommended = r0
            return
    }

    private LaneDirection(int r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.mShape = r1
            r0.mIsRecommended = r2
            return
    }

    public static androidx.car.app.navigation.model.LaneDirection create(int r1, boolean r2) {
            androidx.car.app.navigation.model.LaneDirection r0 = new androidx.car.app.navigation.model.LaneDirection
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.LaneDirection
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.LaneDirection r5 = (androidx.car.app.navigation.model.LaneDirection) r5
            int r1 = r4.mShape
            int r3 = r5.mShape
            if (r1 != r3) goto L19
            boolean r4 = r4.mIsRecommended
            boolean r5 = r5.mIsRecommended
            if (r4 != r5) goto L19
            return r0
        L19:
            return r2
    }

    public int getShape() {
            r0 = this;
            int r0 = r0.mShape
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.mShape
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r1 = r1.mIsRecommended
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public boolean isRecommended() {
            r0 = this;
            boolean r0 = r0.mIsRecommended
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[shape: "
            r0.<init>(r1)
            int r1 = r2.mShape
            r0.append(r1)
            java.lang.String r1 = ", isRecommended: "
            r0.append(r1)
            boolean r2 = r2.mIsRecommended
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
