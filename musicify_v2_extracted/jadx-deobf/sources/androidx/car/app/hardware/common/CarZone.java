package androidx.car.app.hardware.common;

import java.util.Objects;
import p195J3.C2505j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarZone {
    public static final int CAR_ZONE_COLUMN_ALL = 16;
    public static final int CAR_ZONE_COLUMN_CENTER = 48;
    public static final int CAR_ZONE_COLUMN_DRIVER = 80;
    public static final int CAR_ZONE_COLUMN_LEFT = 32;
    public static final int CAR_ZONE_COLUMN_PASSENGER = 96;
    public static final int CAR_ZONE_COLUMN_RIGHT = 64;
    public static final CarZone CAR_ZONE_GLOBAL = new CarZone(new C8687a());
    public static final int CAR_ZONE_ROW_ALL = 0;
    public static final int CAR_ZONE_ROW_EXCLUDE_FIRST = 4;
    public static final int CAR_ZONE_ROW_FIRST = 1;
    public static final int CAR_ZONE_ROW_SECOND = 2;
    public static final int CAR_ZONE_ROW_THIRD = 3;
    private final int mColumn;
    private final int mRow;

    /* JADX INFO: renamed from: androidx.car.app.hardware.common.CarZone$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8687a {
    }

    public CarZone(C8687a c8687a) {
        c8687a.getClass();
        this.mRow = 0;
        this.mColumn = 16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CarZone)) {
            return false;
        }
        CarZone carZone = (CarZone) obj;
        return Integer.valueOf(this.mColumn).equals(Integer.valueOf(carZone.getColumn())) && Integer.valueOf(this.mRow).equals(Integer.valueOf(carZone.getRow()));
    }

    public int getColumn() {
        return this.mColumn;
    }

    public int getRow() {
        return this.mRow;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mRow), Integer.valueOf(this.mColumn));
    }

    public String toString() {
        String str;
        int i10 = this.mRow;
        String str2 = "UNKNOWN";
        if (i10 == 0) {
            str = "CAR_ZONE_ROW_ALL";
        } else if (i10 == 1) {
            str = "CAR_ZONE_ROW_FIRST";
        } else if (i10 == 2) {
            str = "CAR_ZONE_ROW_SECOND";
        } else if (i10 != 3) {
            str = i10 != 4 ? "UNKNOWN" : "CAR_ZONE_ROW_EXCLUDE_FIRST";
        } else {
            str = "CAR_ZONE_ROW_THIRD";
        }
        int i11 = this.mColumn;
        if (i11 == 16) {
            str2 = "CAR_ZONE_COLUMN_ALL";
        } else if (i11 == 32) {
            str2 = "CAR_ZONE_COLUMN_LEFT";
        } else if (i11 == 48) {
            str2 = "CAR_ZONE_COLUMN_CENTER";
        } else if (i11 == 64) {
            str2 = "CAR_ZONE_COLUMN_RIGHT";
        } else if (i11 == 80) {
            str2 = "CAR_ZONE_COLUMN_DRIVER";
        } else if (i11 == 96) {
            str2 = "CAR_ZONE_COLUMN_PASSENGER";
        }
        return C2505j.m3999e("[CarZone row value: ", str, ", column value: ", str2, "]");
    }

    private CarZone() {
        this.mRow = 0;
        this.mColumn = 0;
    }
}
