package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.C16298b;
import java.io.IOException;
import java.nio.ByteBuffer;
import p035Bd.C0357f;
import p798od.AbstractC21205w;

/* JADX INFO: renamed from: zd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25825g extends AbstractC25812T<ByteBuffer> {
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (byteBuffer.hasArray()) {
            byte[] bArrArray = byteBuffer.array();
            int iArrayOffset = byteBuffer.arrayOffset();
            int iLimit = byteBuffer.limit();
            abstractC16302f.getClass();
            abstractC16302f.mo630j(C16298b.f53876b, bArrArray, iArrayOffset, iLimit);
            return;
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        if (byteBufferAsReadOnlyBuffer.position() > 0) {
            byteBufferAsReadOnlyBuffer.rewind();
        }
        C0357f c0357f = new C0357f(byteBufferAsReadOnlyBuffer);
        int iRemaining = byteBufferAsReadOnlyBuffer.remaining();
        abstractC16302f.getClass();
        abstractC16302f.mo629i(C16298b.f53876b, c0357f, iRemaining);
        c0357f.close();
    }
}
