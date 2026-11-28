package p035Bd;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: Bd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0357f extends InputStream {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f1226a;

    public C0357f(ByteBuffer byteBuffer) {
        this.f1226a = byteBuffer;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f1226a.remaining();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        ByteBuffer byteBuffer = this.f1226a;
        if (byteBuffer.hasRemaining()) {
            return byteBuffer.get() & 255;
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        ByteBuffer byteBuffer = this.f1226a;
        if (!byteBuffer.hasRemaining()) {
            return -1;
        }
        int iMin = Math.min(i11, byteBuffer.remaining());
        byteBuffer.get(bArr, i10, iMin);
        return iMin;
    }
}
