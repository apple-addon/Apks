package p216K3;

import java.nio.ByteBuffer;
import p003A3.AbstractC0058m;
import p003A3.InterfaceC0057l;
import p047C3.C0519d0;

/* JADX INFO: renamed from: K3.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3174W extends AbstractC0058m {

    /* JADX INFO: renamed from: i */
    public static final int f10423i = Float.floatToIntBits(Float.NaN);

    /* JADX INFO: renamed from: i */
    public static void m5018i(int i10, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i10) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f10423i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: d */
    public final InterfaceC0057l.a mo151d(InterfaceC0057l.a aVar) throws InterfaceC0057l.c {
        int i10 = aVar.f166c;
        if (C0519d0.m963H(i10) || i10 == 2) {
            return i10 != 4 ? new InterfaceC0057l.a(aVar.f164a, aVar.f165b, 4) : InterfaceC0057l.a.f163e;
        }
        throw new InterfaceC0057l.c(aVar);
    }

    @Override // p003A3.InterfaceC0057l
    public final void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferM155h;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f170b.f166c;
        if (i11 == 2) {
            byteBufferM155h = m155h(i10 * 2);
            while (iPosition < iLimit) {
                m5018i(((byteBuffer.get(iPosition) & 255) << 16) | ((byteBuffer.get(iPosition + 1) & 255) << 24), byteBufferM155h);
                iPosition += 2;
            }
        } else if (i11 == 1342177280) {
            byteBufferM155h = m155h((i10 / 3) * 4);
            while (iPosition < iLimit) {
                m5018i(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferM155h);
                iPosition += 3;
            }
        } else if (i11 == 1610612736) {
            byteBufferM155h = m155h(i10);
            while (iPosition < iLimit) {
                m5018i((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferM155h);
                iPosition += 4;
            }
        } else if (i11 == 1879048192) {
            byteBufferM155h = m155h(i10 / 2);
            while (iPosition < iLimit) {
                byteBufferM155h.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        } else if (i11 == 21) {
            byteBufferM155h = m155h((i10 / 3) * 4);
            while (iPosition < iLimit) {
                m5018i(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferM155h);
                iPosition += 3;
            }
        } else {
            if (i11 != 22) {
                throw new IllegalStateException();
            }
            byteBufferM155h = m155h(i10);
            while (iPosition < iLimit) {
                m5018i((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferM155h);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM155h.flip();
    }
}
