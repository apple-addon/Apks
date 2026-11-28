package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Maneuver {
    public static final int TYPE_DEPART = 1;
    public static final int TYPE_DESTINATION = 39;
    public static final int TYPE_DESTINATION_LEFT = 41;
    public static final int TYPE_DESTINATION_RIGHT = 42;
    public static final int TYPE_DESTINATION_STRAIGHT = 40;
    public static final int TYPE_FERRY_BOAT = 37;
    public static final int TYPE_FERRY_BOAT_LEFT = 47;
    public static final int TYPE_FERRY_BOAT_RIGHT = 48;
    public static final int TYPE_FERRY_TRAIN = 38;
    public static final int TYPE_FERRY_TRAIN_LEFT = 49;
    public static final int TYPE_FERRY_TRAIN_RIGHT = 50;
    public static final int TYPE_FORK_LEFT = 25;
    public static final int TYPE_FORK_RIGHT = 26;
    public static final int TYPE_KEEP_LEFT = 3;
    public static final int TYPE_KEEP_RIGHT = 4;
    public static final int TYPE_MERGE_LEFT = 27;
    public static final int TYPE_MERGE_RIGHT = 28;
    public static final int TYPE_MERGE_SIDE_UNSPECIFIED = 29;
    public static final int TYPE_NAME_CHANGE = 2;
    public static final int TYPE_OFF_RAMP_NORMAL_LEFT = 23;
    public static final int TYPE_OFF_RAMP_NORMAL_RIGHT = 24;
    public static final int TYPE_OFF_RAMP_SLIGHT_LEFT = 21;
    public static final int TYPE_OFF_RAMP_SLIGHT_RIGHT = 22;
    public static final int TYPE_ON_RAMP_NORMAL_LEFT = 15;
    public static final int TYPE_ON_RAMP_NORMAL_RIGHT = 16;
    public static final int TYPE_ON_RAMP_SHARP_LEFT = 17;
    public static final int TYPE_ON_RAMP_SHARP_RIGHT = 18;
    public static final int TYPE_ON_RAMP_SLIGHT_LEFT = 13;
    public static final int TYPE_ON_RAMP_SLIGHT_RIGHT = 14;
    public static final int TYPE_ON_RAMP_U_TURN_LEFT = 19;
    public static final int TYPE_ON_RAMP_U_TURN_RIGHT = 20;
    public static final int TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW = 34;
    public static final int TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE = 35;
    public static final int TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW = 32;
    public static final int TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE = 33;
    public static final int TYPE_ROUNDABOUT_ENTER_CCW = 45;
    public static final int TYPE_ROUNDABOUT_ENTER_CW = 43;
    public static final int TYPE_ROUNDABOUT_EXIT_CCW = 46;
    public static final int TYPE_ROUNDABOUT_EXIT_CW = 44;
    public static final int TYPE_STRAIGHT = 36;
    public static final int TYPE_TURN_NORMAL_LEFT = 7;
    public static final int TYPE_TURN_NORMAL_RIGHT = 8;
    public static final int TYPE_TURN_SHARP_LEFT = 9;
    public static final int TYPE_TURN_SHARP_RIGHT = 10;
    public static final int TYPE_TURN_SLIGHT_LEFT = 5;
    public static final int TYPE_TURN_SLIGHT_RIGHT = 6;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_U_TURN_LEFT = 11;
    public static final int TYPE_U_TURN_RIGHT = 12;
    private final androidx.car.app.model.CarIcon mIcon;
    private final int mRoundaboutExitAngle;
    private final int mRoundaboutExitNumber;
    private final int mType;

    private Maneuver() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mType = r0
            r1.mRoundaboutExitNumber = r0
            r1.mRoundaboutExitAngle = r0
            r0 = 0
            r1.mIcon = r0
            return
    }

    public Maneuver(int r1, int r2, int r3, androidx.car.app.model.CarIcon r4) {
            r0 = this;
            r0.<init>()
            r0.mType = r1
            r0.mRoundaboutExitNumber = r2
            r0.mRoundaboutExitAngle = r3
            y.b r1 = p485y.b.f84176b
            r1.a(r4)
            r0.mIcon = r4
            return
    }

    public static boolean isExitNumberRequired(int r1) {
            r0 = 32
            if (r1 == r0) goto Lb
            r0 = 34
            if (r1 != r0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }

    public static boolean isValidType(int r1) {
            if (r1 < 0) goto L8
            r0 = 50
            if (r1 > r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public static boolean isValidTypeWithExitAngle(int r1) {
            r0 = 33
            if (r1 == r0) goto Lb
            r0 = 35
            if (r1 != r0) goto L9
            goto Lb
        L9:
            r1 = 0
            return r1
        Lb:
            r1 = 1
            return r1
    }

    public static boolean isValidTypeWithExitNumber(int r1) {
            r0 = 32
            if (r1 == r0) goto L13
            r0 = 34
            if (r1 == r0) goto L13
            r0 = 33
            if (r1 == r0) goto L13
            r0 = 35
            if (r1 != r0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.Maneuver
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.Maneuver r5 = (androidx.car.app.navigation.model.Maneuver) r5
            int r1 = r4.mType
            int r3 = r5.mType
            if (r1 != r3) goto L29
            int r1 = r4.mRoundaboutExitNumber
            int r3 = r5.mRoundaboutExitNumber
            if (r1 != r3) goto L29
            int r1 = r4.mRoundaboutExitAngle
            int r3 = r5.mRoundaboutExitAngle
            if (r1 != r3) goto L29
            androidx.car.app.model.CarIcon r4 = r4.mIcon
            androidx.car.app.model.CarIcon r5 = r5.mIcon
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L29
            return r0
        L29:
            return r2
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            return r0
    }

    public int getRoundaboutExitAngle() {
            r0 = this;
            int r0 = r0.mRoundaboutExitAngle
            return r0
    }

    public int getRoundaboutExitNumber() {
            r0 = this;
            int r0 = r0.mRoundaboutExitNumber
            return r0
    }

    public int getType() {
            r0 = this;
            int r0 = r0.mType
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.mType
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r3.mRoundaboutExitNumber
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r3.mRoundaboutExitAngle
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            androidx.car.app.model.CarIcon r3 = r3.mIcon
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[type: "
            r0.<init>(r1)
            int r1 = r2.mType
            r0.append(r1)
            java.lang.String r1 = ", exit #: "
            r0.append(r1)
            int r1 = r2.mRoundaboutExitNumber
            r0.append(r1)
            java.lang.String r1 = ", exit angle: "
            r0.append(r1)
            int r1 = r2.mRoundaboutExitAngle
            r0.append(r1)
            java.lang.String r1 = ", icon: "
            r0.append(r1)
            androidx.car.app.model.CarIcon r2 = r2.mIcon
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
