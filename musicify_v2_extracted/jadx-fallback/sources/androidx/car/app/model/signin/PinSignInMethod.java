package androidx.car.app.model.signin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class PinSignInMethod implements androidx.car.app.model.signin.SignInTemplate.b {
    private static final int MAX_PIN_LENGTH = 12;
    private final androidx.car.app.model.CarText mPinCode;

    private PinSignInMethod() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mPinCode = r0
            return
    }

    public PinSignInMethod(java.lang.CharSequence r3) {
            r2 = this;
            r2.<init>()
            java.util.Objects.requireNonNull(r3)
            r0 = r3
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 == 0) goto L22
            r1 = 12
            if (r0 > r1) goto L1a
            androidx.car.app.model.CarText r3 = androidx.car.app.model.CarText.create(r3)
            r2.mPinCode = r3
            return
        L1a:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "PIN must not be longer than 12 characters"
            r2.<init>(r3)
            throw r2
        L22:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "PIN must not be empty"
            r2.<init>(r3)
            throw r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.signin.PinSignInMethod
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.signin.PinSignInMethod r2 = (androidx.car.app.model.signin.PinSignInMethod) r2
            androidx.car.app.model.CarText r1 = r1.mPinCode
            androidx.car.app.model.CarText r2 = r2.mPinCode
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public androidx.car.app.model.CarText getPinCode() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mPinCode
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mPinCode
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }
}
