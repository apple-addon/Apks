package p518zd;

import com.fasterxml.jackson.core.b;
import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.nio.ByteBuffer;
import p303od.w;

/* JADX INFO: renamed from: zd.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7066g extends T<ByteBuffer> {
    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (byteBuffer.hasArray()) {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset();
            int iLimit = byteBuffer.limit();
            fVar.getClass();
            fVar.j(b.f52460b, bArrArray, iArrayOffset, iLimit);
            return;
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        if (byteBufferAsReadOnlyBuffer.position() > 0) {
            byteBufferAsReadOnlyBuffer.rewind();
        }
        Bd.f fVar2 = new Bd.f(byteBufferAsReadOnlyBuffer);
        int iRemaining = byteBufferAsReadOnlyBuffer.remaining();
        fVar.getClass();
        fVar.i(b.f52460b, fVar2, iRemaining);
        fVar2.close();
    }
}
