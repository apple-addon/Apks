package androidx.car.app.navigation.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Step {
    private final androidx.car.app.model.CarText mCue;
    private final java.util.List<androidx.car.app.navigation.model.Lane> mLanes;
    private final androidx.car.app.model.CarIcon mLanesImage;
    private final androidx.car.app.navigation.model.Maneuver mManeuver;
    private final androidx.car.app.model.CarText mRoad;

    private Step() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mManeuver = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.mLanes = r1
            r2.mLanesImage = r0
            r2.mCue = r0
            r2.mRoad = r0
            return
    }

    public Step(androidx.car.app.navigation.model.Maneuver r1, java.util.List<androidx.car.app.navigation.model.Lane> r2, androidx.car.app.model.CarIcon r3, androidx.car.app.model.CarText r4, androidx.car.app.model.CarText r5) {
            r0 = this;
            r0.<init>()
            r0.mManeuver = r1
            java.util.List r1 = Bi.e.l(r2)
            r0.mLanes = r1
            y.b r1 = p485y.b.f84176b
            r1.a(r3)
            r0.mLanesImage = r3
            r0.mCue = r4
            r0.mRoad = r5
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.navigation.model.Step
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.navigation.model.Step r5 = (androidx.car.app.navigation.model.Step) r5
            androidx.car.app.navigation.model.Maneuver r1 = r4.mManeuver
            androidx.car.app.navigation.model.Maneuver r3 = r5.mManeuver
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            java.util.List<androidx.car.app.navigation.model.Lane> r1 = r4.mLanes
            java.util.List<androidx.car.app.navigation.model.Lane> r3 = r5.mLanes
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.CarIcon r1 = r4.mLanesImage
            androidx.car.app.model.CarIcon r3 = r5.mLanesImage
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.CarText r1 = r4.mCue
            androidx.car.app.model.CarText r3 = r5.mCue
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3f
            androidx.car.app.model.CarText r4 = r4.mRoad
            androidx.car.app.model.CarText r5 = r5.mRoad
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L3f
            return r0
        L3f:
            return r2
    }

    public androidx.car.app.model.CarText getCue() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mCue
            return r0
    }

    public java.util.List<androidx.car.app.navigation.model.Lane> getLanes() {
            r0 = this;
            java.util.List<androidx.car.app.navigation.model.Lane> r0 = r0.mLanes
            if (r0 == 0) goto L5
            return r0
        L5:
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            return r0
    }

    public androidx.car.app.model.CarIcon getLanesImage() {
            r0 = this;
            androidx.car.app.model.CarIcon r0 = r0.mLanesImage
            return r0
    }

    public androidx.car.app.navigation.model.Maneuver getManeuver() {
            r0 = this;
            androidx.car.app.navigation.model.Maneuver r0 = r0.mManeuver
            return r0
    }

    public androidx.car.app.model.CarText getRoad() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mRoad
            return r0
    }

    public int hashCode() {
            r4 = this;
            androidx.car.app.navigation.model.Maneuver r0 = r4.mManeuver
            java.util.List<androidx.car.app.navigation.model.Lane> r1 = r4.mLanes
            androidx.car.app.model.CarIcon r2 = r4.mLanesImage
            androidx.car.app.model.CarText r3 = r4.mCue
            androidx.car.app.model.CarText r4 = r4.mRoad
            java.lang.Object[] r4 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            int r4 = java.util.Objects.hash(r4)
            return r4
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[maneuver: "
            r0.<init>(r1)
            androidx.car.app.navigation.model.Maneuver r1 = r2.mManeuver
            r0.append(r1)
            java.lang.String r1 = ", lane count: "
            r0.append(r1)
            java.util.List<androidx.car.app.navigation.model.Lane> r1 = r2.mLanes
            if (r1 == 0) goto L1a
            int r1 = r1.size()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            r0.append(r1)
            java.lang.String r1 = ", lanes image: "
            r0.append(r1)
            androidx.car.app.model.CarIcon r1 = r2.mLanesImage
            r0.append(r1)
            java.lang.String r1 = ", cue: "
            r0.append(r1)
            androidx.car.app.model.CarText r1 = r2.mCue
            java.lang.String r1 = androidx.car.app.model.CarText.toShortString(r1)
            r0.append(r1)
            java.lang.String r1 = ", road: "
            r0.append(r1)
            androidx.car.app.model.CarText r2 = r2.mRoad
            java.lang.String r2 = androidx.car.app.model.CarText.toShortString(r2)
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
