package androidx.car.app.model.signin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class QRCodeSignInMethod implements androidx.car.app.model.signin.SignInTemplate.b {
    private final android.net.Uri mUri;

    private QRCodeSignInMethod() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mUri = r0
            return
    }

    public QRCodeSignInMethod(android.net.Uri r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.mUri = r1
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof androidx.car.app.model.signin.QRCodeSignInMethod
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            androidx.car.app.model.signin.QRCodeSignInMethod r2 = (androidx.car.app.model.signin.QRCodeSignInMethod) r2
            android.net.Uri r1 = r1.mUri
            android.net.Uri r2 = r2.mUri
            boolean r1 = java.util.Objects.equals(r1, r2)
            return r1
    }

    public android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.mUri
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r0 = this;
            android.net.Uri r0 = r0.mUri
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }
}
