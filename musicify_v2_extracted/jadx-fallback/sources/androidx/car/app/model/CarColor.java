package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarColor {
    public static final androidx.car.app.model.CarColor BLUE = null;
    public static final androidx.car.app.model.CarColor DEFAULT = null;
    public static final androidx.car.app.model.CarColor GREEN = null;
    public static final androidx.car.app.model.CarColor PRIMARY = null;
    public static final androidx.car.app.model.CarColor RED = null;
    public static final androidx.car.app.model.CarColor SECONDARY = null;
    public static final int TYPE_BLUE = 6;
    public static final int TYPE_CUSTOM = 0;
    public static final int TYPE_DEFAULT = 1;
    public static final int TYPE_GREEN = 5;
    public static final int TYPE_PRIMARY = 2;
    public static final int TYPE_RED = 4;
    public static final int TYPE_SECONDARY = 3;
    public static final int TYPE_YELLOW = 7;
    public static final androidx.car.app.model.CarColor YELLOW = null;
    private final int mColor;
    private final int mColorDark;
    private final int mType;

    static {
            r0 = 1
            androidx.car.app.model.CarColor r0 = create(r0)
            androidx.car.app.model.CarColor.DEFAULT = r0
            r0 = 2
            androidx.car.app.model.CarColor r0 = create(r0)
            androidx.car.app.model.CarColor.PRIMARY = r0
            r0 = 3
            androidx.car.app.model.CarColor r0 = create(r0)
            androidx.car.app.model.CarColor.SECONDARY = r0
            r0 = 4
            androidx.car.app.model.CarColor r0 = create(r0)
            androidx.car.app.model.CarColor.RED = r0
            r0 = 5
            androidx.car.app.model.CarColor r0 = create(r0)
            androidx.car.app.model.CarColor.GREEN = r0
            r0 = 6
            androidx.car.app.model.CarColor r0 = create(r0)
            androidx.car.app.model.CarColor.BLUE = r0
            r0 = 7
            androidx.car.app.model.CarColor r0 = create(r0)
            androidx.car.app.model.CarColor.YELLOW = r0
            return
    }

    private CarColor() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.mType = r0
            r0 = 0
            r1.mColor = r0
            r1.mColorDark = r0
            return
    }

    private CarColor(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.mType = r1
            r0.mColor = r2
            r0.mColorDark = r3
            return
    }

    private static androidx.car.app.model.CarColor create(int r2) {
            androidx.car.app.model.CarColor r0 = new androidx.car.app.model.CarColor
            r1 = 0
            r0.<init>(r2, r1, r1)
            return r0
    }

    public static androidx.car.app.model.CarColor createCustom(int r2, int r3) {
            androidx.car.app.model.CarColor r0 = new androidx.car.app.model.CarColor
            r1 = 0
            r0.<init>(r1, r2, r3)
            return r0
    }

    private static java.lang.String typeToString(int r0) {
            switch(r0) {
                case 0: goto L1b;
                case 1: goto L18;
                case 2: goto L15;
                case 3: goto L12;
                case 4: goto Lf;
                case 5: goto Lc;
                case 6: goto L9;
                case 7: goto L6;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = "<unknown>"
            return r0
        L6:
            java.lang.String r0 = "YELLOW"
            return r0
        L9:
            java.lang.String r0 = "BLUE"
            return r0
        Lc:
            java.lang.String r0 = "GREEN"
            return r0
        Lf:
            java.lang.String r0 = "RED"
            return r0
        L12:
            java.lang.String r0 = "SECONDARY"
            return r0
        L15:
            java.lang.String r0 = "PRIMARY"
            return r0
        L18:
            java.lang.String r0 = "DEFAULT"
            return r0
        L1b:
            java.lang.String r0 = "CUSTOM"
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.CarColor
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.CarColor r5 = (androidx.car.app.model.CarColor) r5
            int r1 = r4.mColor
            int r3 = r5.mColor
            if (r1 != r3) goto L1f
            int r1 = r4.mColorDark
            int r3 = r5.mColorDark
            if (r1 != r3) goto L1f
            int r4 = r4.mType
            int r5 = r5.mType
            if (r4 != r5) goto L1f
            return r0
        L1f:
            return r2
    }

    public int getColor() {
            r0 = this;
            int r0 = r0.mColor
            return r0
    }

    public int getColorDark() {
            r0 = this;
            int r0 = r0.mColorDark
            return r0
    }

    public int getType() {
            r0 = this;
            int r0 = r0.mType
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.mType
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r2.mColor
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r2.mColorDark
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[type: "
            r0.<init>(r1)
            int r1 = r2.mType
            java.lang.String r1 = typeToString(r1)
            r0.append(r1)
            java.lang.String r1 = ", color: "
            r0.append(r1)
            int r1 = r2.mColor
            r0.append(r1)
            java.lang.String r1 = ", dark: "
            r0.append(r1)
            int r2 = r2.mColorDark
            java.lang.String r1 = "]"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
