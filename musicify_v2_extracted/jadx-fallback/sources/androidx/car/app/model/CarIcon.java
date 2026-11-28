package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CarIcon {
    public static final androidx.car.app.model.CarIcon ALERT = null;
    public static final androidx.car.app.model.CarIcon APP_ICON = null;
    public static final androidx.car.app.model.CarIcon BACK = null;
    public static final androidx.car.app.model.CarIcon COMPOSE_MESSAGE = null;
    public static final androidx.car.app.model.CarIcon ERROR = null;
    public static final androidx.car.app.model.CarIcon PAN = null;
    public static final int TYPE_ALERT = 4;
    public static final int TYPE_APP_ICON = 5;
    public static final int TYPE_BACK = 3;
    public static final int TYPE_COMPOSE_MESSAGE = 8;
    public static final int TYPE_CUSTOM = 1;
    public static final int TYPE_ERROR = 6;
    public static final int TYPE_PAN = 7;
    private static final int TYPE_RESOURCE = 2;
    private static final int TYPE_URI = 4;
    private final androidx.core.graphics.drawable.IconCompat mIcon;
    private final androidx.car.app.model.CarColor mTint;
    private final int mType;

    static {
            r0 = 5
            androidx.car.app.model.CarIcon r0 = forStandardType(r0)
            androidx.car.app.model.CarIcon.APP_ICON = r0
            r0 = 3
            androidx.car.app.model.CarIcon r0 = forStandardType(r0)
            androidx.car.app.model.CarIcon.BACK = r0
            r0 = 4
            androidx.car.app.model.CarIcon r0 = forStandardType(r0)
            androidx.car.app.model.CarIcon.ALERT = r0
            r0 = 6
            androidx.car.app.model.CarIcon r0 = forStandardType(r0)
            androidx.car.app.model.CarIcon.ERROR = r0
            r0 = 7
            androidx.car.app.model.CarIcon r0 = forStandardType(r0)
            androidx.car.app.model.CarIcon.PAN = r0
            r0 = 8
            androidx.car.app.model.CarIcon r0 = forStandardType(r0)
            androidx.car.app.model.CarIcon.COMPOSE_MESSAGE = r0
            return
    }

    private CarIcon() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.mType = r0
            r0 = 0
            r1.mIcon = r0
            r1.mTint = r0
            return
    }

    public CarIcon(androidx.core.graphics.drawable.IconCompat r1, androidx.car.app.model.CarColor r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.mType = r3
            r0.mIcon = r1
            r0.mTint = r2
            return
    }

    private static androidx.car.app.model.CarIcon forStandardType(int r1) {
            androidx.car.app.model.CarColor r0 = androidx.car.app.model.CarColor.DEFAULT
            androidx.car.app.model.CarIcon r1 = forStandardType(r1, r0)
            return r1
    }

    private static androidx.car.app.model.CarIcon forStandardType(int r2, androidx.car.app.model.CarColor r3) {
            androidx.car.app.model.CarIcon r0 = new androidx.car.app.model.CarIcon
            r1 = 0
            r0.<init>(r1, r3, r2)
            return r0
    }

    private boolean iconCompatEquals(androidx.core.graphics.drawable.IconCompat r5) {
            r4 = this;
            androidx.core.graphics.drawable.IconCompat r0 = r4.mIcon
            r1 = 1
            r2 = 0
            if (r0 != 0) goto La
            if (r5 != 0) goto L9
            return r1
        L9:
            return r2
        La:
            if (r5 != 0) goto Ld
            return r2
        Ld:
            int r0 = r0.f()
            int r3 = r5.f()
            if (r0 == r3) goto L18
            return r2
        L18:
            r3 = 2
            if (r0 != r3) goto L39
            androidx.core.graphics.drawable.IconCompat r0 = r4.mIcon
            java.lang.String r0 = r0.e()
            java.lang.String r3 = r5.e()
            boolean r0 = java.util.Objects.equals(r0, r3)
            if (r0 == 0) goto L38
            androidx.core.graphics.drawable.IconCompat r4 = r4.mIcon
            int r4 = r4.d()
            int r5 = r5.d()
            if (r4 != r5) goto L38
            return r1
        L38:
            return r2
        L39:
            r2 = 4
            if (r0 != r2) goto L4b
            androidx.core.graphics.drawable.IconCompat r4 = r4.mIcon
            android.net.Uri r4 = r4.g()
            android.net.Uri r5 = r5.g()
            boolean r4 = java.util.Objects.equals(r4, r5)
            return r4
        L4b:
            return r1
    }

    private java.lang.Object iconCompatHash() {
            r2 = this;
            androidx.core.graphics.drawable.IconCompat r0 = r2.mIcon
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            int r0 = r0.f()
            r1 = 2
            if (r0 != r1) goto L29
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            androidx.core.graphics.drawable.IconCompat r1 = r2.mIcon
            java.lang.String r1 = r1.e()
            r0.append(r1)
            androidx.core.graphics.drawable.IconCompat r2 = r2.mIcon
            int r2 = r2.d()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L29:
            r1 = 4
            if (r0 != r1) goto L33
            androidx.core.graphics.drawable.IconCompat r2 = r2.mIcon
            android.net.Uri r2 = r2.g()
            return r2
        L33:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
    }

    private static java.lang.String typeToString(int r0) {
            switch(r0) {
                case 1: goto L18;
                case 2: goto L3;
                case 3: goto L15;
                case 4: goto L12;
                case 5: goto Lf;
                case 6: goto Lc;
                case 7: goto L9;
                case 8: goto L6;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = "<unknown>"
            return r0
        L6:
            java.lang.String r0 = "COMPOSE_MESSAGE"
            return r0
        L9:
            java.lang.String r0 = "PAN"
            return r0
        Lc:
            java.lang.String r0 = "ERROR"
            return r0
        Lf:
            java.lang.String r0 = "APP"
            return r0
        L12:
            java.lang.String r0 = "ALERT"
            return r0
        L15:
            java.lang.String r0 = "BACK"
            return r0
        L18:
            java.lang.String r0 = "CUSTOM"
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.CarIcon
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.CarIcon r5 = (androidx.car.app.model.CarIcon) r5
            int r1 = r4.mType
            int r3 = r5.mType
            if (r1 != r3) goto L25
            androidx.car.app.model.CarColor r1 = r4.mTint
            androidx.car.app.model.CarColor r3 = r5.mTint
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L25
            androidx.core.graphics.drawable.IconCompat r5 = r5.mIcon
            boolean r4 = r4.iconCompatEquals(r5)
            if (r4 == 0) goto L25
            return r0
        L25:
            return r2
    }

    public androidx.core.graphics.drawable.IconCompat getIcon() {
            r0 = this;
            androidx.core.graphics.drawable.IconCompat r0 = r0.mIcon
            return r0
    }

    public androidx.car.app.model.CarColor getTint() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mTint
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
            androidx.car.app.model.CarColor r1 = r2.mTint
            java.lang.Object r2 = r2.iconCompatHash()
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
            java.lang.String r1 = ", tint: "
            r0.append(r1)
            androidx.car.app.model.CarColor r2 = r2.mTint
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
