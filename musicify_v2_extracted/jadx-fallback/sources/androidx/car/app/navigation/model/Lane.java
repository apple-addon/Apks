package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Lane {
    private final java.util.List<androidx.car.app.navigation.model.LaneDirection> mDirections;

    private Lane() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.mDirections = r0
            return
    }

    public Lane(java.util.List<androidx.car.app.navigation.model.LaneDirection> r1) {
            r0 = this;
            r0.<init>()
            java.util.List r1 = Bi.e.l(r1)
            r0.mDirections = r1
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.navigation.model.Lane
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.navigation.model.Lane r2 = (androidx.car.app.navigation.model.Lane) r2
            java.util.List<androidx.car.app.navigation.model.LaneDirection> r1 = r1.mDirections
            java.util.List<androidx.car.app.navigation.model.LaneDirection> r2 = r2.mDirections
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public java.util.List<androidx.car.app.navigation.model.LaneDirection> getDirections() {
            r0 = this;
            java.util.List<androidx.car.app.navigation.model.LaneDirection> r0 = r0.mDirections
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.util.List<androidx.car.app.navigation.model.LaneDirection> r0 = r0.mDirections
            int r0 = java.util.Objects.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[direction count: "
            r0.<init>(r1)
            java.util.List<androidx.car.app.navigation.model.LaneDirection> r2 = r2.mDirections
            if (r2 == 0) goto L10
            int r2 = r2.size()
            goto L11
        L10:
            r2 = 0
        L11:
            java.lang.String r1 = "]"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
