package K3;

import C3.d0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends A3.m {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f10182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f10183j;

    @Override // A3.m
    public final A3.l.a d(A3.l.a aVar) throws A3.l.c {
        int[] iArr = this.f10182i;
        if (iArr == null) {
            return A3.l.a.f202e;
        }
        int i10 = aVar.f205c;
        if (!d0.I(i10)) {
            throw new A3.l.c(aVar);
        }
        int length = iArr.length;
        int i11 = aVar.f204b;
        boolean z10 = i11 != length;
        int i12 = 0;
        while (i12 < iArr.length) {
            int i13 = iArr[i12];
            if (i13 >= i11) {
                throw new A3.l.c("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z10 |= i13 != i12;
            i12++;
        }
        if (z10) {
            return new A3.l.a(aVar.f203a, iArr.length, i10);
        }
        return A3.l.a.f202e;
    }

    @Override // A3.m
    public final void e() {
        this.f10183j = this.f10182i;
    }

    @Override // A3.m
    public final void g() {
        this.f10183j = null;
        this.f10182i = null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009e  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:59:0x011b  */
    @Override // A3.l
    public final void queueInput(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        int[] iArr = this.f10183j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferH = h(((iLimit - iPosition) / this.f209b.f206d) * this.f210c.f206d);
        while (iPosition < iLimit) {
            for (int i14 : iArr) {
                int iS = (d0.s(this.f209b.f205c) * i14) + iPosition;
                int i15 = this.f209b.f205c;
                if (i15 == 2) {
                    byteBufferH.putShort(byteBuffer.getShort(iS));
                } else if (i15 == 3) {
                    byteBufferH.put(byteBuffer.get(iS));
                } else if (i15 == 4) {
                    byteBufferH.putFloat(byteBuffer.getFloat(iS));
                } else if (i15 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i10 = iS;
                    } else {
                        i10 = iS + 2;
                    }
                    byte b10 = byteBuffer.get(i10);
                    byte b11 = byteBuffer.get(iS + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iS += 2;
                    }
                    i11 = ((((b10 << 24) & (-16777216)) | ((b11 << 16) & 16711680)) | ((byteBuffer.get(iS) << 8) & 65280)) >> 8;
                    if ((i11 & (-16777216)) != 0 || (i11 & (-8388608)) == -8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    F3.m.q(z10, "Value out of range of 24-bit integer: %s", Integer.toHexString(i11));
                    F3.m.n(byteBufferH.remaining() >= 3);
                    if (byteBufferH.order() == byteOrder) {
                        i12 = (i11 & 16711680) >> 16;
                    } else {
                        i12 = i11 & 255;
                    }
                    byte b12 = (byte) i12;
                    byte b13 = (byte) ((i11 & 65280) >> 8);
                    if (byteBufferH.order() == byteOrder) {
                        i13 = i11 & 255;
                    } else {
                        i13 = (i11 & 16711680) >> 16;
                    }
                    byteBufferH.put(b12).put(b13).put((byte) i13);
                } else if (i15 == 22) {
                    byteBufferH.putInt(byteBuffer.getInt(iS));
                } else if (i15 == 268435456) {
                    byteBufferH.putShort(byteBuffer.getShort(iS));
                } else if (i15 == 1342177280) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i10 = iS;
                    } else {
                        i10 = iS + 2;
                    }
                    byte b14 = byteBuffer.get(i10);
                    byte b15 = byteBuffer.get(iS + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iS += 2;
                    }
                    i11 = ((((b14 << 24) & (-16777216)) | ((b15 << 16) & 16711680)) | ((byteBuffer.get(iS) << 8) & 65280)) >> 8;
                    if ((i11 & (-16777216)) != 0) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    F3.m.q(z10, "Value out of range of 24-bit integer: %s", Integer.toHexString(i11));
                    F3.m.n(byteBufferH.remaining() >= 3);
                    if (byteBufferH.order() == byteOrder) {
                        i12 = (i11 & 16711680) >> 16;
                    } else {
                        i12 = i11 & 255;
                    }
                    byte b16 = (byte) i12;
                    byte b17 = (byte) ((i11 & 65280) >> 8);
                    if (byteBufferH.order() == byteOrder) {
                        i13 = i11 & 255;
                    } else {
                        i13 = (i11 & 16711680) >> 16;
                    }
                    byteBufferH.put(b16).put(b17).put((byte) i13);
                } else if (i15 == 1610612736) {
                    byteBufferH.putInt(byteBuffer.getInt(iS));
                } else {
                    if (i15 != 1879048192) {
                        throw new IllegalStateException("Unexpected encoding: " + this.f209b.f205c);
                    }
                    byteBufferH.putDouble(byteBuffer.getDouble(iS));
                }
            }
            iPosition += this.f209b.f206d;
        }
        byteBuffer.position(iLimit);
        byteBufferH.flip();
    }
}
