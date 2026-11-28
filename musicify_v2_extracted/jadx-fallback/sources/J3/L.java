package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Tf.r {
    @Override // Tf.r
    public final java.lang.Object get() {
            r1 = this;
            r1 = 12
            byte[] r1 = new byte[r1]
            java.util.Random r0 = J3.M.f7893i
            r0.nextBytes(r1)
            r0 = 10
            java.lang.String r1 = android.util.Base64.encodeToString(r1, r0)
            return r1
    }
}
