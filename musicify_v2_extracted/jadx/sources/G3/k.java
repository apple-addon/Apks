package G3;

import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface k {
    static long a(k kVar) {
        byte[] bArr = ((m) kVar).f4614b.get(ContentMetadata.KEY_CONTENT_LENGTH);
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}
