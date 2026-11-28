package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class GridItem implements androidx.car.app.model.i {
    public static final int IMAGE_TYPE_ICON = 1;
    public static final int IMAGE_TYPE_LARGE = 2;
    private final androidx.car.app.model.Badge mBadge;
    private final androidx.car.app.model.CarIcon mImage;
    private final int mImageType;
    private final boolean mIsLoading;
    private final androidx.car.app.model.l mOnClickDelegate;
    private final androidx.car.app.model.CarText mText;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private GridItem() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mIsLoading = r0
            r0 = 0
            r2.mTitle = r0
            r2.mText = r0
            r2.mImage = r0
            r1 = 2
            r2.mImageType = r1
            r2.mOnClickDelegate = r0
            r2.mBadge = r0
            return
    }

    public GridItem(androidx.car.app.model.GridItem.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.GridItem
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.GridItem r5 = (androidx.car.app.model.GridItem) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L5d
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L5d
            androidx.car.app.model.CarText r1 = r4.mText
            androidx.car.app.model.CarText r3 = r5.mText
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L5d
            androidx.car.app.model.CarIcon r1 = r4.mImage
            androidx.car.app.model.CarIcon r3 = r5.mImage
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L5d
            androidx.car.app.model.l r1 = r4.mOnClickDelegate
            if (r1 != 0) goto L36
            r1 = r0
            goto L37
        L36:
            r1 = r2
        L37:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.car.app.model.l r3 = r5.mOnClickDelegate
            if (r3 != 0) goto L41
            r3 = r0
            goto L42
        L41:
            r3 = r2
        L42:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L5d
            androidx.car.app.model.Badge r1 = r4.mBadge
            androidx.car.app.model.Badge r3 = r5.mBadge
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L5d
            int r4 = r4.mImageType
            int r5 = r5.mImageType
            if (r4 != r5) goto L5d
            return r0
        L5d:
            return r2
    }

    public androidx.car.app.model.Badge getBadge() {
            r0 = this;
            androidx.car.app.model.Badge r0 = r0.mBadge
            return r0
    }

    public androidx.car.app.model.CarIcon getImage() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mImage
            return r0
    }

    public int getImageType() {
            r0 = this;
            int r0 = r0.mImageType
            return r0
    }

    public androidx.car.app.model.l getOnClickDelegate() {
            r0 = this;
            androidx.car.app.model.l r0 = r0.mOnClickDelegate
            return r0
    }

    public androidx.car.app.model.CarText getText() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mText
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r7 = this;
            boolean r0 = r7.mIsLoading
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            androidx.car.app.model.CarText r2 = r7.mTitle
            androidx.car.app.model.CarIcon r3 = r7.mImage
            int r0 = r7.mImageType
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            androidx.car.app.model.l r0 = r7.mOnClickDelegate
            if (r0 != 0) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            androidx.car.app.model.Badge r6 = r7.mBadge
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Objects.hash(r7)
            return r7
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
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
            java.lang.String r1 = ", text: "
            r0.append(r1)
            androidx.car.app.model.CarText r1 = r2.mText
            java.lang.String r1 = androidx.car.app.model.CarText.toShortString(r1)
            r0.append(r1)
            java.lang.String r1 = ", image: "
            r0.append(r1)
            androidx.car.app.model.CarIcon r1 = r2.mImage
            r0.append(r1)
            java.lang.String r1 = ", isLoading: "
            r0.append(r1)
            boolean r1 = r2.mIsLoading
            r0.append(r1)
            java.lang.String r1 = ", badge: "
            r0.append(r1)
            androidx.car.app.model.Badge r2 = r2.mBadge
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
