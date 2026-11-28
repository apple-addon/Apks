package p003A3;

import java.nio.ByteBuffer;
import p047C3.C0519d0;

/* JADX INFO: renamed from: A3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0061p extends AbstractC0058m {
    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: d */
    public final InterfaceC0057l.a mo151d(InterfaceC0057l.a aVar) throws InterfaceC0057l.c {
        int i10 = aVar.f166c;
        if (i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192) {
            return i10 != 2 ? new InterfaceC0057l.a(aVar.f164a, aVar.f165b, 2) : InterfaceC0057l.a.f163e;
        }
        throw new InterfaceC0057l.c(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    @Override // p003A3.InterfaceC0057l
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f170b.f166c;
        if (i11 == 3) {
            i10 *= 2;
        } else if (i11 == 4) {
            i10 /= 2;
        } else {
            if (i11 != 21) {
                if (i11 == 22) {
                    i10 /= 2;
                } else if (i11 != 268435456) {
                    if (i11 != 1342177280) {
                        if (i11 == 1610612736) {
                            i10 /= 2;
                        } else {
                            if (i11 != 1879048192) {
                                throw new IllegalStateException();
                            }
                            i10 /= 4;
                        }
                    }
                }
            }
            i10 /= 3;
            i10 *= 2;
        }
        ByteBuffer byteBufferM155h = m155h(i10);
        int i12 = this.f170b.f166c;
        if (i12 == 3) {
            while (iPosition < iLimit) {
                byteBufferM155h.put((byte) 0);
                byteBufferM155h.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i12 == 4) {
            while (iPosition < iLimit) {
                short sM995i = (short) (C0519d0.m995i(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferM155h.put((byte) (sM995i & 255));
                byteBufferM155h.put((byte) ((sM995i >> 8) & 255));
                iPosition += 4;
            }
        } else if (i12 == 21) {
            while (iPosition < iLimit) {
                byteBufferM155h.put(byteBuffer.get(iPosition + 1));
                byteBufferM155h.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i12 == 22) {
            while (iPosition < iLimit) {
                byteBufferM155h.put(byteBuffer.get(iPosition + 2));
                byteBufferM155h.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i12 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferM155h.put(byteBuffer.get(iPosition + 1));
                byteBufferM155h.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i12 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferM155h.put(byteBuffer.get(iPosition + 1));
                byteBufferM155h.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else if (i12 == 1610612736) {
            while (iPosition < iLimit) {
                byteBufferM155h.put(byteBuffer.get(iPosition + 1));
                byteBufferM155h.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        } else {
            if (i12 != 1879048192) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                short sMax = (short) (Math.max(-1.0d, Math.min(byteBuffer.getDouble(iPosition), 1.0d)) * 32767.0d);
                byteBufferM155h.put((byte) (sMax & 255));
                byteBufferM155h.put((byte) ((sMax >> 8) & 255));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferM155h.flip();
    }
}
