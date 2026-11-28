package androidx.car.app.model.signin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class InputSignInMethod implements androidx.car.app.model.signin.SignInTemplate.b {
    public static final int INPUT_TYPE_DEFAULT = 1;
    public static final int INPUT_TYPE_PASSWORD = 2;
    public static final int KEYBOARD_DEFAULT = 1;
    public static final int KEYBOARD_EMAIL = 2;
    public static final int KEYBOARD_NUMBER = 4;
    public static final int KEYBOARD_PHONE = 3;
    private final androidx.car.app.model.CarText mDefaultValue;
    private final androidx.car.app.model.CarText mErrorMessage;
    private final androidx.car.app.model.CarText mHint;
    private final androidx.car.app.model.f mInputCallbackDelegate;
    private final int mInputType;
    private final int mKeyboardType;
    private final boolean mShowKeyboardByDefault;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    private InputSignInMethod() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.mHint = r0
            r2.mDefaultValue = r0
            r1 = 1
            r2.mInputType = r1
            r2.mErrorMessage = r0
            r2.mKeyboardType = r1
            r2.mInputCallbackDelegate = r0
            r0 = 0
            r2.mShowKeyboardByDefault = r0
            return
    }

    public InputSignInMethod(androidx.car.app.model.signin.InputSignInMethod.a r1) {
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
            boolean r1 = r5 instanceof androidx.car.app.model.signin.InputSignInMethod
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.signin.InputSignInMethod r5 = (androidx.car.app.model.signin.InputSignInMethod) r5
            int r1 = r4.mInputType
            int r3 = r5.mInputType
            if (r1 != r3) goto L3d
            int r1 = r4.mKeyboardType
            int r3 = r5.mKeyboardType
            if (r1 != r3) goto L3d
            boolean r1 = r4.mShowKeyboardByDefault
            boolean r3 = r5.mShowKeyboardByDefault
            if (r1 != r3) goto L3d
            androidx.car.app.model.CarText r1 = r4.mHint
            androidx.car.app.model.CarText r3 = r5.mHint
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3d
            androidx.car.app.model.CarText r1 = r4.mDefaultValue
            androidx.car.app.model.CarText r3 = r5.mDefaultValue
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L3d
            androidx.car.app.model.CarText r4 = r4.mErrorMessage
            androidx.car.app.model.CarText r5 = r5.mErrorMessage
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L3d
            return r0
        L3d:
            return r2
    }

    public androidx.car.app.model.CarText getDefaultValue() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mDefaultValue
            return r0
    }

    public androidx.car.app.model.CarText getErrorMessage() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mErrorMessage
            return r0
    }

    public androidx.car.app.model.CarText getHint() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mHint
            return r0
    }

    public androidx.car.app.model.f getInputCallbackDelegate() {
            r0 = this;
            androidx.car.app.model.f r0 = r0.mInputCallbackDelegate
            java.util.Objects.requireNonNull(r0)
            androidx.car.app.model.f r0 = (androidx.car.app.model.f) r0
            return r0
    }

    public int getInputType() {
            r0 = this;
            int r0 = r0.mInputType
            return r0
    }

    public int getKeyboardType() {
            r0 = this;
            int r0 = r0.mKeyboardType
            return r0
    }

    public int hashCode() {
            r6 = this;
            androidx.car.app.model.CarText r0 = r6.mHint
            androidx.car.app.model.CarText r1 = r6.mDefaultValue
            int r2 = r6.mInputType
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            androidx.car.app.model.CarText r3 = r6.mErrorMessage
            int r4 = r6.mKeyboardType
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r6 = r6.mShowKeyboardByDefault
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5}
            int r6 = java.util.Objects.hash(r6)
            return r6
    }

    public boolean isShowKeyboardByDefault() {
            r0 = this;
            boolean r0 = r0.mShowKeyboardByDefault
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[inputType:"
            r0.<init>(r1)
            int r1 = r2.mInputType
            r0.append(r1)
            java.lang.String r1 = ", keyboardType: "
            r0.append(r1)
            int r2 = r2.mKeyboardType
            java.lang.String r1 = "]"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
