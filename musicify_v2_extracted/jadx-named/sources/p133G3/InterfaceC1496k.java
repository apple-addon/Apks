package p133G3;

import com.google.android.exoplayer2.upstream.cache.ContentMetadata;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: G3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1496k {
    /* JADX INFO: renamed from: a */
    static long m2578a(InterfaceC1496k interfaceC1496k) {
        byte[] bArr = ((C1498m) interfaceC1496k).f4635b.get(ContentMetadata.KEY_CONTENT_LENGTH);
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}
