package Je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends Je.AbstractC1521y implements java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.security.MessageDigest f9328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f9331d;

    public E() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = "SHA-256"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.security.NoSuchAlgorithmException -> L1e
            r2.f9328a = r0
            int r1 = r0.getDigestLength()
            r2.f9329b = r1
            java.lang.String r1 = "Hashing.sha256()"
            r2.f9331d = r1
            r0.clone()     // Catch: java.lang.CloneNotSupportedException -> L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            r2.f9330c = r0
            return
        L1e:
            r2 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r2)
            throw r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f9331d
            return r0
    }
}
