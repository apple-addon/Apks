package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k {
    static long a(G3.k r2) {
            G3.m r2 = (G3.m) r2
            java.util.Map<java.lang.String, byte[]> r2 = r2.f4614b
            java.lang.String r0 = "exo_len"
            java.lang.Object r2 = r2.get(r0)
            byte[] r2 = (byte[]) r2
            if (r2 == 0) goto L17
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)
            long r0 = r2.getLong()
            return r0
        L17:
            r0 = -1
            return r0
    }
}
