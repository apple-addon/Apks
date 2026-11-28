package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class PlaceMarker {
    private static final int MAX_LABEL_LENGTH = 3;
    public static final int TYPE_ICON = 0;
    public static final int TYPE_IMAGE = 1;
    private final androidx.car.app.model.CarColor mColor;
    private final androidx.car.app.model.CarIcon mIcon;
    private final int mIconType;
    private final androidx.car.app.model.CarText mLabel;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private PlaceMarker() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mIcon = r0
            r1 = 0
            r2.mIconType = r1
            r2.mLabel = r0
            r2.mColor = r0
            return
    }

    public PlaceMarker(androidx.car.app.model.PlaceMarker.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.PlaceMarker
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.PlaceMarker r5 = (androidx.car.app.model.PlaceMarker) r5
            androidx.car.app.model.CarIcon r1 = r4.mIcon
            androidx.car.app.model.CarIcon r3 = r5.mIcon
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L31
            androidx.car.app.model.CarText r1 = r4.mLabel
            androidx.car.app.model.CarText r3 = r5.mLabel
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L31
            androidx.car.app.model.CarColor r1 = r4.mColor
            androidx.car.app.model.CarColor r3 = r5.mColor
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L31
            int r4 = r4.mIconType
            int r5 = r5.mIconType
            if (r4 != r5) goto L31
            return r0
        L31:
            return r2
    }

    public androidx.car.app.model.CarColor getColor() {
            r0 = this;
            androidx.car.app.model.CarColor r0 = r0.mColor
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            return r0
    }

    public int getIconType() {
            r0 = this;
            int r0 = r0.mIconType
            return r0
    }

    public androidx.car.app.model.CarText getLabel() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mLabel
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.car.app.model.CarIcon r0 = r3.mIcon
            androidx.car.app.model.CarText r1 = r3.mLabel
            androidx.car.app.model.CarColor r2 = r3.mColor
            int r3 = r3.mIconType
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            androidx.car.app.model.CarIcon r1 = r2.mIcon
            if (r1 == 0) goto L10
            java.lang.String r2 = r1.toString()
            goto L1d
        L10:
            androidx.car.app.model.CarText r1 = r2.mLabel
            if (r1 == 0) goto L19
            java.lang.String r2 = androidx.car.app.model.CarText.toShortString(r1)
            goto L1d
        L19:
            java.lang.String r2 = super.toString()
        L1d:
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
