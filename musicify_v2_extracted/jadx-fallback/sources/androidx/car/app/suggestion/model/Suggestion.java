package androidx.car.app.suggestion.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Suggestion {
    private final android.app.PendingIntent mAction;
    private final androidx.car.app.model.CarIcon mIcon;
    private final java.lang.String mIdentifier;
    private final androidx.car.app.model.CarText mSubtitle;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Suggestion() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.mIdentifier = r0
            androidx.car.app.model.CarText r0 = androidx.car.app.model.CarText.create(r0)
            r1.mTitle = r0
            r0 = 0
            r1.mSubtitle = r0
            r1.mIcon = r0
            r1.mAction = r0
            return
    }

    public Suggestion(androidx.car.app.suggestion.model.Suggestion.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.suggestion.model.Suggestion
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.suggestion.model.Suggestion r5 = (androidx.car.app.suggestion.model.Suggestion) r5
            java.lang.String r1 = r4.mIdentifier
            java.lang.String r3 = r5.mIdentifier
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.CarText r1 = r4.mSubtitle
            androidx.car.app.model.CarText r3 = r5.mSubtitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            android.app.PendingIntent r1 = r4.mAction
            android.app.PendingIntent r3 = r5.mAction
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.CarIcon r4 = r4.mIcon
            androidx.car.app.model.CarIcon r5 = r5.mIcon
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L3f
            return r0
        L3f:
            return r2
    }

    public android.app.PendingIntent getAction() {
            r0 = this;
            android.app.PendingIntent r0 = r0.mAction
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            return r0
    }

    public java.lang.String getIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.mIdentifier
            return r0
    }

    public androidx.car.app.model.CarText getSubtitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mSubtitle
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.mIdentifier
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r2 = r4.mSubtitle
            androidx.car.app.model.CarIcon r3 = r4.mIcon
            android.app.PendingIntent r4 = r4.mAction
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            int r4 = java.util.Objects.hash(r4)
            return r4
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[id: "
            r0.<init>(r1)
            java.lang.String r1 = r2.mIdentifier
            r0.append(r1)
            java.lang.String r1 = ", title: "
            r0.append(r1)
            androidx.car.app.model.CarText r1 = r2.mTitle
            java.lang.String r1 = androidx.car.app.model.CarText.toShortString(r1)
            r0.append(r1)
            java.lang.String r1 = ", subtitle: "
            r0.append(r1)
            androidx.car.app.model.CarText r1 = r2.mSubtitle
            java.lang.String r1 = androidx.car.app.model.CarText.toShortString(r1)
            r0.append(r1)
            java.lang.String r1 = ", pendingIntent: "
            r0.append(r1)
            android.app.PendingIntent r1 = r2.mAction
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
