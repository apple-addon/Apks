package androidx.car.app.hardware.info;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class TollCard {
    public static final int TOLLCARD_STATE_INVALID = 2;
    public static final int TOLLCARD_STATE_NOT_INSERTED = 3;
    public static final int TOLLCARD_STATE_UNKNOWN = 0;
    public static final int TOLLCARD_STATE_VALID = 1;
    private final androidx.car.app.hardware.common.CarValue<java.lang.Integer> mCardState;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private TollCard() {
            r1 = this;
            r1.<init>()
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = androidx.car.app.hardware.common.CarValue.UNKNOWN_INTEGER
            r1.mCardState = r0
            return
    }

    public TollCard(androidx.car.app.hardware.info.TollCard.a r1) {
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
            boolean r0 = r2 instanceof androidx.car.app.hardware.info.TollCard
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.hardware.info.TollCard r2 = (androidx.car.app.hardware.info.TollCard) r2
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r1 = r1.mCardState
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r2 = r2.mCardState
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public androidx.car.app.hardware.common.CarValue<java.lang.Integer> getCardState() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = r0.mCardState
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r0 = r0.mCardState
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ tollcard state: "
            r0.<init>(r1)
            androidx.car.app.hardware.common.CarValue<java.lang.Integer> r2 = r2.mCardState
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
