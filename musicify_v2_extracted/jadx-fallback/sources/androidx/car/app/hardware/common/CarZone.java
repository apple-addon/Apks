package androidx.car.app.hardware.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarZone {
    public static final int CAR_ZONE_COLUMN_ALL = 16;
    public static final int CAR_ZONE_COLUMN_CENTER = 48;
    public static final int CAR_ZONE_COLUMN_DRIVER = 80;
    public static final int CAR_ZONE_COLUMN_LEFT = 32;
    public static final int CAR_ZONE_COLUMN_PASSENGER = 96;
    public static final int CAR_ZONE_COLUMN_RIGHT = 64;
    public static final androidx.car.app.hardware.common.CarZone CAR_ZONE_GLOBAL = null;
    public static final int CAR_ZONE_ROW_ALL = 0;
    public static final int CAR_ZONE_ROW_EXCLUDE_FIRST = 4;
    public static final int CAR_ZONE_ROW_FIRST = 1;
    public static final int CAR_ZONE_ROW_SECOND = 2;
    public static final int CAR_ZONE_ROW_THIRD = 3;
    private final int mColumn;
    private final int mRow;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            androidx.car.app.hardware.common.CarZone$a r0 = new androidx.car.app.hardware.common.CarZone$a
            r0.<init>()
            androidx.car.app.hardware.common.CarZone r1 = new androidx.car.app.hardware.common.CarZone
            r1.<init>(r0)
            androidx.car.app.hardware.common.CarZone.CAR_ZONE_GLOBAL = r1
            return
    }

    private CarZone() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mRow = r0
            r1.mColumn = r0
            return
    }

    public CarZone(androidx.car.app.hardware.common.CarZone.a r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r1 = 0
            r0.mRow = r1
            r1 = 16
            r0.mColumn = r1
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.hardware.common.CarZone
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.hardware.common.CarZone r5 = (androidx.car.app.hardware.common.CarZone) r5
            int r1 = r4.mColumn
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r3 = r5.getColumn()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L35
            int r4 = r4.mRow
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            int r5 = r5.getRow()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L35
            return r0
        L35:
            return r2
    }

    public int getColumn() {
            r0 = this;
            int r0 = r0.mColumn
            return r0
    }

    public int getRow() {
            r0 = this;
            int r0 = r0.mRow
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.mRow
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r1.mColumn
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            int r0 = r4.mRow
            java.lang.String r1 = "UNKNOWN"
            if (r0 == 0) goto L20
            r2 = 1
            if (r0 == r2) goto L1d
            r2 = 2
            if (r0 == r2) goto L1a
            r2 = 3
            if (r0 == r2) goto L17
            r2 = 4
            if (r0 == r2) goto L14
            r0 = r1
            goto L22
        L14:
            java.lang.String r0 = "CAR_ZONE_ROW_EXCLUDE_FIRST"
            goto L22
        L17:
            java.lang.String r0 = "CAR_ZONE_ROW_THIRD"
            goto L22
        L1a:
            java.lang.String r0 = "CAR_ZONE_ROW_SECOND"
            goto L22
        L1d:
            java.lang.String r0 = "CAR_ZONE_ROW_FIRST"
            goto L22
        L20:
            java.lang.String r0 = "CAR_ZONE_ROW_ALL"
        L22:
            int r4 = r4.mColumn
            r2 = 16
            if (r4 == r2) goto L4c
            r2 = 32
            if (r4 == r2) goto L49
            r2 = 48
            if (r4 == r2) goto L46
            r2 = 64
            if (r4 == r2) goto L43
            r2 = 80
            if (r4 == r2) goto L40
            r2 = 96
            if (r4 == r2) goto L3d
            goto L4e
        L3d:
            java.lang.String r1 = "CAR_ZONE_COLUMN_PASSENGER"
            goto L4e
        L40:
            java.lang.String r1 = "CAR_ZONE_COLUMN_DRIVER"
            goto L4e
        L43:
            java.lang.String r1 = "CAR_ZONE_COLUMN_RIGHT"
            goto L4e
        L46:
            java.lang.String r1 = "CAR_ZONE_COLUMN_CENTER"
            goto L4e
        L49:
            java.lang.String r1 = "CAR_ZONE_COLUMN_LEFT"
            goto L4e
        L4c:
            java.lang.String r1 = "CAR_ZONE_COLUMN_ALL"
        L4e:
            java.lang.String r4 = "[CarZone row value: "
            java.lang.String r2 = ", column value: "
            java.lang.String r3 = "]"
            java.lang.String r4 = J3.C1344j.e(r4, r0, r2, r1, r3)
            return r4
    }
}
