package K3;

import C3.d0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends A3.m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f10305i = Float.floatToIntBits(Float.NaN);

    public static void i(int i10, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i10) * 4.656612875245797E-10d));
        if (iFloatToIntBits == f10305i) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // A3.m
    public final A3.l.a d(A3.l.a aVar) throws A3.l.c {
        int i10 = aVar.f205c;
        if (d0.H(i10) || i10 == 2) {
            return i10 != 4 ? new A3.l.a(aVar.f203a, aVar.f204b, 4) : A3.l.a.f202e;
        }
        throw new A3.l.c(aVar);
    }

    @Override // A3.l
    public final void queueInput(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferH;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f209b.f205c;
        if (i11 == 2) {
            byteBufferH = h(i10 * 2);
            while (iPosition < iLimit) {
                i(((byteBuffer.get(iPosition) & 255) << 16) | ((byteBuffer.get(iPosition + 1) & 255) << 24), byteBufferH);
                iPosition += 2;
            }
        } else if (i11 == 1342177280) {
            byteBufferH = h((i10 / 3) * 4);
            while (iPosition < iLimit) {
                i(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferH);
                iPosition += 3;
            }
        } else if (i11 == 1610612736) {
            byteBufferH = h(i10);
            while (iPosition < iLimit) {
                i((byteBuffer.get(iPosition + 3) & 255) | ((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferH);
                iPosition += 4;
            }
        } else if (i11 == 1879048192) {
            byteBufferH = h(i10 / 2);
            while (iPosition < iLimit) {
                byteBufferH.putFloat((float) byteBuffer.getDouble(iPosition));
                iPosition += 8;
            }
        } else if (i11 == 21) {
            byteBufferH = h((i10 / 3) * 4);
            while (iPosition < iLimit) {
                i(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferH);
                iPosition += 3;
            }
        } else {
            if (i11 != 22) {
                throw new IllegalStateException();
            }
            byteBufferH = h(i10);
            while (iPosition < iLimit) {
                i((byteBuffer.get(iPosition) & 255) | ((byteBuffer.get(iPosition + 1) & 255) << 8) | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferH);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferH.flip();
    }
}
