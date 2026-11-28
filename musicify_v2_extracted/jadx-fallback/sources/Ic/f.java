package Ic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f7587a = null;

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            Ic.f.f7587a = r0
            return
    }

    void b(java.security.MessageDigest r1);

    boolean equals(java.lang.Object r1);

    int hashCode();
}
