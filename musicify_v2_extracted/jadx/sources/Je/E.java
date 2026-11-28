package Je;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E extends AbstractC1521y implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageDigest f9328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9331d;

    public E() {
        boolean z10;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            this.f9328a = messageDigest;
            this.f9329b = messageDigest.getDigestLength();
            this.f9331d = "Hashing.sha256()";
            try {
                messageDigest.clone();
                z10 = true;
            } catch (CloneNotSupportedException unused) {
                z10 = false;
            }
            this.f9330c = z10;
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    public final String toString() {
        return this.f9331d;
    }
}
