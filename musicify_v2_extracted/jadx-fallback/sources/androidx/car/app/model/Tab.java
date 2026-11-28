package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Tab {
    private static final java.lang.String EMPTY_TAB_CONTENT_ID = "EMPTY_TAB_CONTENT_ID";
    private final java.lang.String mContentId;
    private final androidx.car.app.model.CarIcon mIcon;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Tab() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mTitle = r0
            java.lang.String r1 = "EMPTY_TAB_CONTENT_ID"
            r2.mContentId = r1
            r2.mIcon = r0
            return
    }

    public Tab(androidx.car.app.model.Tab.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.Tab
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Tab r5 = (androidx.car.app.model.Tab) r5
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            java.lang.String r1 = r4.mContentId
            java.lang.String r3 = r5.mContentId
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            androidx.car.app.model.CarIcon r4 = r4.mIcon
            androidx.car.app.model.CarIcon r5 = r5.mIcon
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L2b
            return r0
        L2b:
            return r2
    }

    public java.lang.String getContentId() {
            r0 = this;
            java.lang.String r0 = r0.mContentId
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.car.app.model.CarText r0 = r2.mTitle
            java.lang.String r1 = r2.mContentId
            androidx.car.app.model.CarIcon r2 = r2.mIcon
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[title: "
            r0.<init>(r1)
            androidx.car.app.model.CarText r1 = r2.mTitle
            java.lang.String r1 = androidx.car.app.model.CarText.toShortString(r1)
            r0.append(r1)
            java.lang.String r1 = ", contentId: "
            r0.append(r1)
            java.lang.String r1 = r2.mContentId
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
