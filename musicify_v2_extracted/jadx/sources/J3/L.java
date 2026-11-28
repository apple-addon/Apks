package J3;

import android.util.Base64;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Tf.r {
    @Override // Tf.r
    public final Object get() {
        byte[] bArr = new byte[12];
        M.f7893i.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }
}
