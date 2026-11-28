package p206Je;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: Je.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2870E extends AbstractC2914y implements Serializable {

    /* JADX INFO: renamed from: a */
    public final MessageDigest f9440a;

    /* JADX INFO: renamed from: b */
    public final int f9441b;

    /* JADX INFO: renamed from: c */
    public final boolean f9442c;

    /* JADX INFO: renamed from: d */
    public final String f9443d;

    public C2870E() {
        boolean z10;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            this.f9440a = messageDigest;
            this.f9441b = messageDigest.getDigestLength();
            this.f9443d = "Hashing.sha256()";
            try {
                messageDigest.clone();
                z10 = true;
            } catch (CloneNotSupportedException unused) {
                z10 = false;
            }
            this.f9442c = z10;
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    public final String toString() {
        return this.f9443d;
    }
}
