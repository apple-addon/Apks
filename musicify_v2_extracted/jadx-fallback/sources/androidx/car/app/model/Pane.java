package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Pane {
    private final java.util.List<androidx.car.app.model.Action> mActionList;
    private final androidx.car.app.model.CarIcon mImage;
    private final boolean mIsLoading;
    private final java.util.List<androidx.car.app.model.Row> mRows;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Pane() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.mRows = r0
            r1.mActionList = r0
            r0 = 0
            r1.mIsLoading = r0
            r0 = 0
            r1.mImage = r0
            return
    }

    public Pane(androidx.car.app.model.Pane.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.Pane
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Pane r5 = (androidx.car.app.model.Pane) r5
            boolean r1 = r4.mIsLoading
            boolean r3 = r5.mIsLoading
            if (r1 != r3) goto L31
            java.util.List<androidx.car.app.model.Action> r1 = r4.mActionList
            java.util.List<androidx.car.app.model.Action> r3 = r5.mActionList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L31
            java.util.List<androidx.car.app.model.Row> r1 = r4.mRows
            java.util.List<androidx.car.app.model.Row> r3 = r5.mRows
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L31
            androidx.car.app.model.CarIcon r4 = r4.mImage
            androidx.car.app.model.CarIcon r5 = r5.mImage
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r2
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActionList
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public androidx.car.app.model.CarIcon getImage() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mImage
            return r0
    }

    public java.util.List<androidx.car.app.model.Row> getRows() {
            r0 = this;
            java.util.List<androidx.car.app.model.Row> r0 = r0.mRows
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.util.List<androidx.car.app.model.Row> r0 = r3.mRows
            java.util.List<androidx.car.app.model.Action> r1 = r3.mActionList
            boolean r2 = r3.mIsLoading
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.car.app.model.CarIcon r3 = r3.mImage
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    public boolean isLoading() {
            r0 = this;
            boolean r0 = r0.mIsLoading
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ rows: "
            r0.<init>(r1)
            java.util.List<androidx.car.app.model.Row> r1 = r2.mRows
            if (r1 == 0) goto L10
            java.lang.String r1 = r1.toString()
            goto L11
        L10:
            r1 = 0
        L11:
            r0.append(r1)
            java.lang.String r1 = ", action list: "
            r0.append(r1)
            java.util.List<androidx.car.app.model.Action> r2 = r2.mActionList
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
