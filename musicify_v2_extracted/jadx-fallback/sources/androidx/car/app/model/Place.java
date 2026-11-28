package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Place {
    private final androidx.car.app.model.CarLocation mLocation;
    private final androidx.car.app.model.PlaceMarker mMarker;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private Place() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mLocation = r0
            r1.mMarker = r0
            return
    }

    public Place(androidx.car.app.model.Place.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.Place
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.Place r5 = (androidx.car.app.model.Place) r5
            androidx.car.app.model.CarLocation r1 = r4.mLocation
            androidx.car.app.model.CarLocation r3 = r5.mLocation
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L21
            androidx.car.app.model.PlaceMarker r4 = r4.mMarker
            androidx.car.app.model.PlaceMarker r5 = r5.mMarker
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public androidx.car.app.model.CarLocation getLocation() {
            r0 = this;
            androidx.car.app.model.CarLocation r0 = r0.mLocation
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.PlaceMarker getMarker() {
            r0 = this;
            androidx.car.app.model.PlaceMarker r0 = r0.mMarker
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.car.app.model.CarLocation r0 = r1.mLocation
            androidx.car.app.model.PlaceMarker r1 = r1.mMarker
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ location: "
            r0.<init>(r1)
            androidx.car.app.model.CarLocation r1 = r2.mLocation
            r0.append(r1)
            java.lang.String r1 = ", marker: "
            r0.append(r1)
            androidx.car.app.model.PlaceMarker r2 = r2.mMarker
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
