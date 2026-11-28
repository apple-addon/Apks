package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Metadata {
    public static final androidx.car.app.model.Metadata EMPTY_METADATA = null;
    private final androidx.car.app.model.Place mPlace;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            androidx.car.app.model.Metadata$a r0 = new androidx.car.app.model.Metadata$a
            r0.<init>()
            androidx.car.app.model.Metadata r1 = new androidx.car.app.model.Metadata
            r1.<init>(r0)
            androidx.car.app.model.Metadata.EMPTY_METADATA = r1
            return
    }

    private Metadata() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mPlace = r0
            return
    }

    public Metadata(androidx.car.app.model.Metadata.a r1) {
            r0 = this;
            r0.<init>()
            r1.getClass()
            r1 = 0
            r0.mPlace = r1
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.Metadata
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.Metadata r2 = (androidx.car.app.model.Metadata) r2
            androidx.car.app.model.Place r1 = r1.mPlace
            androidx.car.app.model.Place r2 = r2.mPlace
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public androidx.car.app.model.Place getPlace() {
            r0 = this;
            androidx.car.app.model.Place r0 = r0.mPlace
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.model.Place r0 = r0.mPlace
            int r0 = java.util.Objects.hashCode(r0)
            return r0
    }
}
