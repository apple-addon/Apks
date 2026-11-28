package p216K3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import p003A3.AbstractC0058m;
import p003A3.InterfaceC0057l;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: K3.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3159G extends AbstractC0058m {

    /* JADX INFO: renamed from: i */
    public int[] f10297i;

    /* JADX INFO: renamed from: j */
    public int[] f10298j;

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: d */
    public final InterfaceC0057l.a mo151d(InterfaceC0057l.a aVar) throws InterfaceC0057l.c {
        int[] iArr = this.f10297i;
        if (iArr == null) {
            return InterfaceC0057l.a.f163e;
        }
        int i10 = aVar.f166c;
        if (!C0519d0.m964I(i10)) {
            throw new InterfaceC0057l.c(aVar);
        }
        int length = iArr.length;
        int i11 = aVar.f165b;
        boolean z10 = i11 != length;
        int i12 = 0;
        while (i12 < iArr.length) {
            int i13 = iArr[i12];
            if (i13 >= i11) {
                throw new InterfaceC0057l.c("Channel map (" + Arrays.toString(iArr) + ") trying to access non-existent input channel.", aVar);
            }
            z10 |= i13 != i12;
            i12++;
        }
        if (z10) {
            return new InterfaceC0057l.a(aVar.f164a, iArr.length, i10);
        }
        return InterfaceC0057l.a.f163e;
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: e */
    public final void mo152e() {
        this.f10298j = this.f10297i;
    }

    @Override // p003A3.AbstractC0058m
    /* JADX INFO: renamed from: g */
    public final void mo154g() {
        this.f10298j = null;
        this.f10297i = null;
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
    @Override // p003A3.InterfaceC0057l
    public final void queueInput(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        int[] iArr = this.f10298j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferM155h = m155h(((iLimit - iPosition) / this.f170b.f167d) * this.f171c.f167d);
        while (iPosition < iLimit) {
            for (int i14 : iArr) {
                int iM1005s = (C0519d0.m1005s(this.f170b.f166c) * i14) + iPosition;
                int i15 = this.f170b.f166c;
                if (i15 == 2) {
                    byteBufferM155h.putShort(byteBuffer.getShort(iM1005s));
                } else if (i15 == 3) {
                    byteBufferM155h.put(byteBuffer.get(iM1005s));
                } else if (i15 == 4) {
                    byteBufferM155h.putFloat(byteBuffer.getFloat(iM1005s));
                } else if (i15 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i10 = iM1005s;
                    } else {
                        i10 = iM1005s + 2;
                    }
                    byte b10 = byteBuffer.get(i10);
                    byte b11 = byteBuffer.get(iM1005s + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iM1005s += 2;
                    }
                    i11 = ((((b10 << 24) & (-16777216)) | ((b11 << 16) & 16711680)) | ((byteBuffer.get(iM1005s) << 8) & 65280)) >> 8;
                    if ((i11 & (-16777216)) != 0 || (i11 & (-8388608)) == -8388608) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    C1255m.m2203q(z10, "Value out of range of 24-bit integer: %s", Integer.toHexString(i11));
                    C1255m.m2200n(byteBufferM155h.remaining() >= 3);
                    if (byteBufferM155h.order() == byteOrder) {
                        i12 = (i11 & 16711680) >> 16;
                    } else {
                        i12 = i11 & 255;
                    }
                    byte b12 = (byte) i12;
                    byte b13 = (byte) ((i11 & 65280) >> 8);
                    if (byteBufferM155h.order() == byteOrder) {
                        i13 = i11 & 255;
                    } else {
                        i13 = (i11 & 16711680) >> 16;
                    }
                    byteBufferM155h.put(b12).put(b13).put((byte) i13);
                } else if (i15 == 22) {
                    byteBufferM155h.putInt(byteBuffer.getInt(iM1005s));
                } else if (i15 == 268435456) {
                    byteBufferM155h.putShort(byteBuffer.getShort(iM1005s));
                } else if (i15 == 1342177280) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i10 = iM1005s;
                    } else {
                        i10 = iM1005s + 2;
                    }
                    byte b14 = byteBuffer.get(i10);
                    byte b15 = byteBuffer.get(iM1005s + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iM1005s += 2;
                    }
                    i11 = ((((b14 << 24) & (-16777216)) | ((b15 << 16) & 16711680)) | ((byteBuffer.get(iM1005s) << 8) & 65280)) >> 8;
                    if ((i11 & (-16777216)) != 0) {
                        z10 = true;
                    } else {
                        z10 = true;
                    }
                    C1255m.m2203q(z10, "Value out of range of 24-bit integer: %s", Integer.toHexString(i11));
                    C1255m.m2200n(byteBufferM155h.remaining() >= 3);
                    if (byteBufferM155h.order() == byteOrder) {
                        i12 = (i11 & 16711680) >> 16;
                    } else {
                        i12 = i11 & 255;
                    }
                    byte b16 = (byte) i12;
                    byte b17 = (byte) ((i11 & 65280) >> 8);
                    if (byteBufferM155h.order() == byteOrder) {
                        i13 = i11 & 255;
                    } else {
                        i13 = (i11 & 16711680) >> 16;
                    }
                    byteBufferM155h.put(b16).put(b17).put((byte) i13);
                } else if (i15 == 1610612736) {
                    byteBufferM155h.putInt(byteBuffer.getInt(iM1005s));
                } else {
                    if (i15 != 1879048192) {
                        throw new IllegalStateException("Unexpected encoding: " + this.f170b.f166c);
                    }
                    byteBufferM155h.putDouble(byteBuffer.getDouble(iM1005s));
                }
            }
            iPosition += this.f170b.f167d;
        }
        byteBuffer.position(iLimit);
        byteBufferM155h.flip();
    }
}
