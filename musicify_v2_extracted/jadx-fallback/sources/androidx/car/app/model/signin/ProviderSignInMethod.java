package androidx.car.app.model.signin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ProviderSignInMethod implements androidx.car.app.model.signin.SignInTemplate.b {
    private final androidx.car.app.model.Action mAction;

    private ProviderSignInMethod() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mAction = r0
            return
    }

    public ProviderSignInMethod(androidx.car.app.model.Action r3) {
            r2 = this;
            r2.<init>()
            java.util.Objects.requireNonNull(r3)
            int r0 = r3.getType()
            r1 = 1
            if (r0 != r1) goto L27
            androidx.car.app.model.l r0 = r3.getOnClickDelegate()
            java.util.Objects.requireNonNull(r0)
            androidx.car.app.model.l r0 = (androidx.car.app.model.l) r0
            boolean r0 = r0.isParkedOnly()
            if (r0 == 0) goto L1f
            r2.mAction = r3
            return
        L1f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The action must use a ParkedOnlyOnClickListener"
            r2.<init>(r3)
            throw r2
        L27:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "The action must not be a standard action"
            r2.<init>(r3)
            throw r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.signin.ProviderSignInMethod
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.signin.ProviderSignInMethod r2 = (androidx.car.app.model.signin.ProviderSignInMethod) r2
            androidx.car.app.model.Action r1 = r1.mAction
            androidx.car.app.model.Action r2 = r2.mAction
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public androidx.car.app.model.Action getAction() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mAction
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r0 = this;
            androidx.car.app.model.Action r0 = r0.mAction
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[action:"
            r0.<init>(r1)
            androidx.car.app.model.Action r2 = r2.mAction
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
