package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Row implements androidx.car.app.model.i {
    public static final int IMAGE_TYPE_ICON = 4;
    public static final int IMAGE_TYPE_LARGE = 2;
    public static final int IMAGE_TYPE_SMALL = 1;
    public static final int NO_DECORATION = -1;
    private static final java.lang.String YOUR_BOAT = "🚣";
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.model.CarIcon mImage;
    private final boolean mIsBrowsable;
    private final boolean mIsEnabled;
    private final androidx.car.app.model.Metadata mMetadata;
    private final int mNumericDecoration;
    private final androidx.car.app.model.l mOnClickDelegate;
    private final int mRowImageType;
    private final java.util.List<androidx.car.app.model.CarText> mTexts;
    private final androidx.car.app.model.CarText mTitle;
    private final androidx.car.app.model.Toggle mToggle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Row() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mTitle = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.mTexts = r1
            r2.mImage = r0
            r2.mActions = r1
            r1 = -1
            r2.mNumericDecoration = r1
            r2.mToggle = r0
            r2.mOnClickDelegate = r0
            androidx.car.app.model.Metadata r0 = androidx.car.app.model.Metadata.EMPTY_METADATA
            r2.mMetadata = r0
            r0 = 0
            r2.mIsBrowsable = r0
            r0 = 1
            r2.mRowImageType = r0
            r2.mIsEnabled = r0
            return
    }

    public Row(androidx.car.app.model.Row.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.Row
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Row r5 = (androidx.car.app.model.Row) r5
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L6f
            java.util.List<androidx.car.app.model.CarText> r1 = r4.mTexts
            java.util.List<androidx.car.app.model.CarText> r3 = r5.mTexts
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L6f
            androidx.car.app.model.CarIcon r1 = r4.mImage
            androidx.car.app.model.CarIcon r3 = r5.mImage
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L6f
            androidx.car.app.model.Toggle r1 = r4.mToggle
            androidx.car.app.model.Toggle r3 = r5.mToggle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L6f
            androidx.car.app.model.l r1 = r4.mOnClickDelegate
            if (r1 != 0) goto L3a
            r1 = r0
            goto L3b
        L3a:
            r1 = r2
        L3b:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.model.l r3 = r5.mOnClickDelegate
            if (r3 != 0) goto L45
            r3 = r0
            goto L46
        L45:
            r3 = r2
        L46:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L6f
            androidx.car.app.model.Metadata r1 = r4.mMetadata
            androidx.car.app.model.Metadata r3 = r5.mMetadata
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L6f
            boolean r1 = r4.mIsBrowsable
            boolean r3 = r5.mIsBrowsable
            if (r1 != r3) goto L6f
            int r1 = r4.mRowImageType
            int r3 = r5.mRowImageType
            if (r1 != r3) goto L6f
            boolean r4 = r4.mIsEnabled
            boolean r5 = r5.isEnabled()
            if (r4 != r5) goto L6f
            return r0
        L6f:
            return r2
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActions
            return r0
    }

    public androidx.car.app.model.CarIcon getImage() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mImage
            return r0
    }

    public androidx.car.app.model.Metadata getMetadata() {
            r0 = this;
            androidx.car.app.model.Metadata r0 = r0.mMetadata
            return r0
    }

    public int getNumericDecoration() {
            r0 = this;
            int r0 = r0.mNumericDecoration
            return r0
    }

    public androidx.car.app.model.l getOnClickDelegate() {
            r0 = this;
            androidx.car.app.model.l r0 = r0.mOnClickDelegate
            return r0
    }

    public int getRowImageType() {
            r0 = this;
            int r0 = r0.mRowImageType
            return r0
    }

    public java.util.List<androidx.car.app.model.CarText> getTexts() {
            r0 = this;
            java.util.List<androidx.car.app.model.CarText> r0 = r0.mTexts
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public androidx.car.app.model.Toggle getToggle() {
            r0 = this;
            androidx.car.app.model.Toggle r0 = r0.mToggle
            return r0
    }

    public int hashCode() {
            r9 = this;
            androidx.car.app.model.CarText r0 = r9.mTitle
            java.util.List<androidx.car.app.model.CarText> r1 = r9.mTexts
            androidx.car.app.model.CarIcon r2 = r9.mImage
            androidx.car.app.model.Toggle r3 = r9.mToggle
            androidx.car.app.model.l r4 = r9.mOnClickDelegate
            if (r4 != 0) goto Le
            r4 = 1
            goto Lf
        Le:
            r4 = 0
        Lf:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.car.app.model.Metadata r5 = r9.mMetadata
            boolean r6 = r9.mIsBrowsable
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            int r7 = r9.mRowImageType
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            boolean r9 = r9.mIsEnabled
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            int r9 = java.util.Objects.hash(r9)
            return r9
    }

    public boolean isBrowsable() {
            r0 = this;
            boolean r0 = r0.mIsBrowsable
            return r0
    }

    public boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.mIsEnabled
            return r0
    }

    public androidx.car.app.model.Row row() {
            r0 = this;
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[title: "
            r0.<init>(r1)
            androidx.car.app.model.CarText r1 = r2.mTitle
            java.lang.String r1 = androidx.car.app.model.CarText.toShortString(r1)
            r0.append(r1)
            java.lang.String r1 = ", text count: "
            r0.append(r1)
            java.util.List<androidx.car.app.model.CarText> r1 = r2.mTexts
            if (r1 == 0) goto L1e
            int r1 = r1.size()
            goto L1f
        L1e:
            r1 = 0
        L1f:
            r0.append(r1)
            java.lang.String r1 = ", image: "
            r0.append(r1)
            androidx.car.app.model.CarIcon r1 = r2.mImage
            r0.append(r1)
            java.lang.String r1 = ", isBrowsable: "
            r0.append(r1)
            boolean r1 = r2.mIsBrowsable
            r0.append(r1)
            java.lang.String r1 = ", isEnabled: "
            r0.append(r1)
            boolean r2 = r2.mIsEnabled
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }

    public java.lang.CharSequence yourBoat() {
            r0 = this;
            java.lang.String r0 = "🚣"
            return r0
    }
}
