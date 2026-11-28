package A3;

import C3.d0;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends m {
    @Override // A3.m
    public final l.a d(l.a aVar) throws l.c {
        int i10 = aVar.f205c;
        if (i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192) {
            return i10 != 2 ? new l.a(aVar.f203a, aVar.f204b, 2) : l.a.f202e;
        }
        throw new l.c(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    @Override // A3.l
    public final void queueInput(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        int i11 = this.f209b.f205c;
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
        ByteBuffer byteBufferH = h(i10);
        int i12 = this.f209b.f205c;
        if (i12 == 3) {
            while (iPosition < iLimit) {
                byteBufferH.put((byte) 0);
                byteBufferH.put((byte) ((byteBuffer.get(iPosition) & 255) - 128));
                iPosition++;
            }
        } else if (i12 == 4) {
            while (iPosition < iLimit) {
                short sI = (short) (d0.i(byteBuffer.getFloat(iPosition), -1.0f, 1.0f) * 32767.0f);
                byteBufferH.put((byte) (sI & 255));
                byteBufferH.put((byte) ((sI >> 8) & 255));
                iPosition += 4;
            }
        } else if (i12 == 21) {
            while (iPosition < iLimit) {
                byteBufferH.put(byteBuffer.get(iPosition + 1));
                byteBufferH.put(byteBuffer.get(iPosition + 2));
                iPosition += 3;
            }
        } else if (i12 == 22) {
            while (iPosition < iLimit) {
                byteBufferH.put(byteBuffer.get(iPosition + 2));
                byteBufferH.put(byteBuffer.get(iPosition + 3));
                iPosition += 4;
            }
        } else if (i12 == 268435456) {
            while (iPosition < iLimit) {
                byteBufferH.put(byteBuffer.get(iPosition + 1));
                byteBufferH.put(byteBuffer.get(iPosition));
                iPosition += 2;
            }
        } else if (i12 == 1342177280) {
            while (iPosition < iLimit) {
                byteBufferH.put(byteBuffer.get(iPosition + 1));
                byteBufferH.put(byteBuffer.get(iPosition));
                iPosition += 3;
            }
        } else if (i12 == 1610612736) {
            while (iPosition < iLimit) {
                byteBufferH.put(byteBuffer.get(iPosition + 1));
                byteBufferH.put(byteBuffer.get(iPosition));
                iPosition += 4;
            }
        } else {
            if (i12 != 1879048192) {
                throw new IllegalStateException();
            }
            while (iPosition < iLimit) {
                short sMax = (short) (Math.max(-1.0d, Math.min(byteBuffer.getDouble(iPosition), 1.0d)) * 32767.0d);
                byteBufferH.put((byte) (sMax & 255));
                byteBufferH.put((byte) ((sMax >> 8) & 255));
                iPosition += 8;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferH.flip();
    }
}
