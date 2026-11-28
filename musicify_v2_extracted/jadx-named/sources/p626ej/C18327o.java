package p626ej;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p047C3.C0517c0;
import p195J3.C2446B;
import p306Oc.C4446c;

/* JADX INFO: renamed from: ej.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18327o extends AbstractC18315c {

    /* JADX INFO: renamed from: b */
    public final byte[] f58923b;

    /* JADX INFO: renamed from: c */
    public int f58924c = 0;

    /* JADX INFO: renamed from: ej.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements AbstractC18315c.a {

        /* JADX INFO: renamed from: a */
        public int f58925a = 0;

        /* JADX INFO: renamed from: b */
        public final int f58926b;

        public a() {
            this.f58926b = C18327o.this.f58923b.length;
        }

        /* JADX INFO: renamed from: e */
        public final byte m24437e() {
            try {
                byte[] bArr = C18327o.this.f58923b;
                int i10 = this.f58925a;
                this.f58925a = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f58925a < this.f58926b;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(m24437e());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C18327o(byte[] bArr) {
        this.f58923b = bArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r6[r8] > (-65)) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r6[r8] > (-65)) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0092, code lost:
    
        if (r6[r7] > (-65)) goto L59;
     */
    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo24340A(int i10, int i11, int i12) {
        byte b10;
        int i13;
        int i14;
        int i15 = i12 + i11;
        byte[] bArr = this.f58923b;
        if (i10 != 0) {
            if (i11 >= i15) {
                return i10;
            }
            byte b11 = (byte) i10;
            if (b11 < -32) {
                if (b11 >= -62) {
                    i14 = i11 + 1;
                }
                return -1;
            }
            if (b11 < -16) {
                byte b12 = (byte) (~(i10 >> 8));
                if (b12 == 0) {
                    int i16 = i11 + 1;
                    byte b13 = bArr[i11];
                    if (i16 >= i15) {
                        return C4446c.m6771i(b11, b13);
                    }
                    i11 = i16;
                    b12 = b13;
                }
                if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                    i14 = i11 + 1;
                }
            } else {
                byte b14 = (byte) (~(i10 >> 8));
                if (b14 == 0) {
                    i13 = i11 + 1;
                    b14 = bArr[i11];
                    if (i13 >= i15) {
                        return C4446c.m6771i(b11, b14);
                    }
                    b10 = 0;
                } else {
                    b10 = (byte) (i10 >> 16);
                    i13 = i11;
                }
                if (b10 == 0) {
                    int i17 = i13 + 1;
                    byte b15 = bArr[i13];
                    if (i17 >= i15) {
                        if (b11 > -12 || b14 > -65 || b15 > -65) {
                            return -1;
                        }
                        return ((b14 << 8) ^ b11) ^ (b15 << 16);
                    }
                    b10 = b15;
                    i13 = i17;
                }
                if (b14 <= -65) {
                    if ((((b14 + 112) + (b11 << 28)) >> 30) == 0 && b10 <= -65) {
                        i11 = i13 + 1;
                    }
                }
            }
            return -1;
        }
        return C4446c.m6774l(bArr, i11, i15);
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: B */
    public final int mo24341B() {
        return this.f58924c;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: D */
    public final String mo24342D() throws UnsupportedEncodingException {
        byte[] bArr = this.f58923b;
        return new String(bArr, 0, bArr.length, C16311C.UTF8_NAME);
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: F */
    public final void mo24344F(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f58923b, i10, i11);
    }

    /* JADX INFO: renamed from: H */
    public final boolean m24436H(C18327o c18327o, int i10, int i11) {
        byte[] bArr = c18327o.f58923b;
        int length = bArr.length;
        byte[] bArr2 = this.f58923b;
        if (i11 > length) {
            int length2 = bArr2.length;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i12 = i10 + i11;
        int length3 = bArr.length;
        byte[] bArr3 = c18327o.f58923b;
        if (i12 <= length3) {
            int i13 = 0;
            while (i13 < i11) {
                if (bArr2[i13] != bArr3[i10]) {
                    return false;
                }
                i13++;
                i10++;
            }
            return true;
        }
        int length4 = bArr3.length;
        StringBuilder sb3 = new StringBuilder(59);
        sb3.append("Ran off end of other: ");
        sb3.append(i10);
        sb3.append(", ");
        sb3.append(i11);
        throw new IllegalArgumentException(C0517c0.m955a(length4, ", ", sb3));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC18315c) || size() != ((AbstractC18315c) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof C18327o) {
            return m24436H((C18327o) obj, 0, size());
        }
        if (obj instanceof C18331s) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        throw new IllegalArgumentException(C2446B.m3847a(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: g */
    public void mo24347g(int i10, int i11, int i12, byte[] bArr) {
        System.arraycopy(this.f58923b, i10, bArr, i11, i12);
    }

    public final int hashCode() {
        int iMo24352y = this.f58924c;
        if (iMo24352y == 0) {
            int size = size();
            iMo24352y = mo24352y(size, 0, size);
            if (iMo24352y == 0) {
                iMo24352y = 1;
            }
            this.f58924c = iMo24352y;
        }
        return iMo24352y;
    }

    @Override // p626ej.AbstractC18315c, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: n */
    public final int mo24348n() {
        return 0;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: q */
    public final boolean mo24349q() {
        return true;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: r */
    public final boolean mo24350r() {
        byte[] bArr = this.f58923b;
        return C4446c.m6774l(bArr, 0, bArr.length) == 0;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: s */
    public AbstractC18315c.a iterator() {
        return new a();
    }

    @Override // p626ej.AbstractC18315c
    public int size() {
        return this.f58923b.length;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: y */
    public final int mo24352y(int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + this.f58923b[i13];
        }
        return i10;
    }
}
