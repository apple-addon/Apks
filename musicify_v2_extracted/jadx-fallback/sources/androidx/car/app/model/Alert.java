package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Alert {
    private static final int MAX_ACTION_COUNT = 2;
    private final java.util.List<androidx.car.app.model.Action> mActions;
    private final androidx.car.app.model.b mCallbackDelegate;
    private final long mDuration;
    private final androidx.car.app.model.CarIcon mIcon;
    private final int mId;
    private final androidx.car.app.model.CarText mSubtitle;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Alert() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.mId = r0
            java.lang.String r0 = ""
            androidx.car.app.model.CarText r0 = androidx.car.app.model.CarText.create(r0)
            r3.mTitle = r0
            r0 = 0
            r3.mSubtitle = r0
            r3.mIcon = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3.mActions = r1
            r1 = 0
            r3.mDuration = r1
            r3.mCallbackDelegate = r0
            return
    }

    public Alert(androidx.car.app.model.Alert.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.car.app.model.Alert
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Alert r4 = (androidx.car.app.model.Alert) r4
            int r3 = r3.mId
            int r4 = r4.mId
            if (r3 != r4) goto L13
            return r0
        L13:
            return r2
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActions
            return r0
    }

    public androidx.car.app.model.b getCallbackDelegate() {
            r0 = this;
            androidx.car.app.model.b r0 = r0.mCallbackDelegate
            return r0
    }

    public long getDurationMillis() {
            r2 = this;
            long r0 = r2.mDuration
            return r0
    }

    public androidx.car.app.model.CarIcon getIcon() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mIcon
            return r0
    }

    public int getId() {
            r0 = this;
            int r0 = r0.mId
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
            r0 = this;
            int r0 = r0.mId
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[id: "
            r0.<init>(r1)
            int r1 = r2.mId
            r0.append(r1)
            java.lang.String r1 = ", title: "
            r0.append(r1)
            androidx.car.app.model.CarText r1 = r2.mTitle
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
