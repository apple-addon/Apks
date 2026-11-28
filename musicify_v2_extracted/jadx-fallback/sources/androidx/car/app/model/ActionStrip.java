package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ActionStrip {
    private final java.util.List<androidx.car.app.model.Action> mActions;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private ActionStrip() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.mActions = r0
            return
    }

    public ActionStrip(androidx.car.app.model.ActionStrip.a r1) {
            r0 = this;
            r0.<init>()
            r0 = 0
            throw r0
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.ActionStrip
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.ActionStrip r2 = (androidx.car.app.model.ActionStrip) r2
            java.util.List<androidx.car.app.model.Action> r1 = r1.mActions
            java.util.List<androidx.car.app.model.Action> r2 = r2.mActions
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public java.util.List<androidx.car.app.model.Action> getActions() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActions
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public androidx.car.app.model.Action getFirstActionOfType(int r3) {
            r2 = this;
            java.util.List<androidx.car.app.model.Action> r2 = r2.mActions
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r2.next()
            boolean r1 = r0 instanceof androidx.car.app.model.Action
            if (r1 == 0) goto L6
            androidx.car.app.model.Action r0 = (androidx.car.app.model.Action) r0
            int r1 = r0.getType()
            if (r1 != r3) goto L6
            return r0
        L1d:
            r2 = 0
            return r2
    }

    public int hashCode() {
            r0 = this;
            java.util.List<androidx.car.app.model.Action> r0 = r0.mActions
            int r0 = java.util.Objects.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[action count: "
            r0.<init>(r1)
            java.util.List<androidx.car.app.model.Action> r2 = r2.mActions
            int r2 = r2.size()
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
