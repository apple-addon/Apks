package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Header {
    private final java.util.List<androidx.car.app.model.Action> mEndHeaderActions;
    private final androidx.car.app.model.Action mStartHeaderAction;
    private final androidx.car.app.model.CarText mTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Header() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mTitle = r0
            r1.mStartHeaderAction = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.mEndHeaderActions = r0
            return
    }

    public Header(androidx.car.app.model.Header.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.Header
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Header r5 = (androidx.car.app.model.Header) r5
            androidx.car.app.model.CarText r1 = r4.mTitle
            androidx.car.app.model.CarText r3 = r5.mTitle
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            java.util.List<androidx.car.app.model.Action> r1 = r4.mEndHeaderActions
            java.util.List<androidx.car.app.model.Action> r3 = r5.mEndHeaderActions
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L2b
            androidx.car.app.model.Action r4 = r4.mStartHeaderAction
            androidx.car.app.model.Action r5 = r5.mStartHeaderAction
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L2b
            return r0
        L2b:
            return r2
    }

    public java.util.List<androidx.car.app.model.Action> getEndHeaderActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mEndHeaderActions
            return r0
    }

    public androidx.car.app.model.Action getStartHeaderAction() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mStartHeaderAction
            return r0
    }

    public androidx.car.app.model.CarText getTitle() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mTitle
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.car.app.model.CarText r0 = r2.mTitle
            java.util.List<androidx.car.app.model.Action> r1 = r2.mEndHeaderActions
            androidx.car.app.model.Action r2 = r2.mStartHeaderAction
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            int r2 = java.util.Objects.hash(r2)
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Header: "
            r0.<init>(r1)
            androidx.car.app.model.CarText r2 = r2.mTitle
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
