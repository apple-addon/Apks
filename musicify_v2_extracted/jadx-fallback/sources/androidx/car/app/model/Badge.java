package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class Badge {
    private final androidx.car.app.model.CarColor mBackgroundColor;
    private final boolean mHasDot;
    private final androidx.car.app.model.CarIcon mIcon;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Badge() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mHasDot = r0
            r0 = 0
            r1.mBackgroundColor = r0
            r1.mIcon = r0
            return
    }

    public Badge(androidx.car.app.model.Badge.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.Badge
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Badge r5 = (androidx.car.app.model.Badge) r5
            boolean r1 = r4.mHasDot
            boolean r3 = r5.mHasDot
            if (r1 != r3) goto L27
            androidx.car.app.model.CarColor r1 = r4.mBackgroundColor
            androidx.car.app.model.CarColor r3 = r5.mBackgroundColor
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L27
            androidx.car.app.model.CarIcon r4 = r4.mIcon
            androidx.car.app.model.CarIcon r5 = r5.mIcon
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r2
    }

    public androidx.car.app.model.CarColor getBackgroundColor() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mBackgroundColor
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            return r0
    }

    public boolean hasDot() {
            r0 = this;
            boolean r0 = r0.mHasDot
            return r0
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.mHasDot
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            androidx.car.app.model.CarColor r1 = r2.mBackgroundColor
            androidx.car.app.model.CarIcon r2 = r2.mIcon
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[hasDot: "
            r0.<init>(r1)
            boolean r1 = r2.mHasDot
            r0.append(r1)
            java.lang.String r1 = ", backgroundColor: "
            r0.append(r1)
            androidx.car.app.model.CarColor r1 = r2.mBackgroundColor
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
