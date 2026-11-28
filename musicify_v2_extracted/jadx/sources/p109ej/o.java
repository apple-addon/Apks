package p109ej;

import C3.c0;
import J3.B;
import Oc.c;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class o extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f57402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57403c = 0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57404a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57405b;

        public a() {
            this.f57405b = o.this.f57402b.length;
        }

        public final byte e() {
            try {
                byte[] bArr = o.this.f57402b;
                int i10 = this.f57404a;
                this.f57404a = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57404a < this.f57405b;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(e());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public o(byte[] bArr) {
        this.f57402b = bArr;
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
    @Override // p109ej.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A(int r7, int r8, int r9) {
        /*
            r6 = this;
            int r9 = r9 + r8
            byte[] r6 = r6.f57402b
            if (r7 == 0) goto L95
            if (r8 < r9) goto L8
            return r7
        L8:
            byte r0 = (byte) r7
            r1 = -1
            r2 = -65
            r3 = -32
            if (r0 >= r3) goto L1f
            r7 = -62
            if (r0 < r7) goto L94
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r8 <= r2) goto L1c
            goto L94
        L1c:
            r8 = r7
            goto L95
        L1f:
            r4 = -16
            if (r0 >= r4) goto L4c
            int r7 = r7 >> 8
            int r7 = ~r7
            byte r7 = (byte) r7
            if (r7 != 0) goto L37
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r7 < r9) goto L34
            int r6 = Oc.c.i(r0, r8)
            return r6
        L34:
            r5 = r8
            r8 = r7
            r7 = r5
        L37:
            if (r7 > r2) goto L94
            r4 = -96
            if (r0 != r3) goto L3f
            if (r7 < r4) goto L94
        L3f:
            r3 = -19
            if (r0 != r3) goto L45
            if (r7 >= r4) goto L94
        L45:
            int r7 = r8 + 1
            r8 = r6[r8]
            if (r8 <= r2) goto L1c
            goto L94
        L4c:
            int r3 = r7 >> 8
            int r3 = ~r3
            byte r3 = (byte) r3
            if (r3 != 0) goto L5f
            int r7 = r8 + 1
            r3 = r6[r8]
            if (r7 < r9) goto L5d
            int r6 = Oc.c.i(r0, r3)
            return r6
        L5d:
            r8 = 0
            goto L65
        L5f:
            int r7 = r7 >> 16
            byte r7 = (byte) r7
            r5 = r8
            r8 = r7
            r7 = r5
        L65:
            if (r8 != 0) goto L81
            int r8 = r7 + 1
            r7 = r6[r7]
            if (r8 < r9) goto L7e
            r6 = -12
            if (r0 > r6) goto L7d
            if (r3 > r2) goto L7d
            if (r7 <= r2) goto L76
            goto L7d
        L76:
            int r6 = r3 << 8
            r6 = r6 ^ r0
            int r7 = r7 << 16
            r6 = r6 ^ r7
            return r6
        L7d:
            return r1
        L7e:
            r5 = r8
            r8 = r7
            r7 = r5
        L81:
            if (r3 > r2) goto L94
            int r0 = r0 << 28
            int r3 = r3 + 112
            int r3 = r3 + r0
            int r0 = r3 >> 30
            if (r0 != 0) goto L94
            if (r8 > r2) goto L94
            int r8 = r7 + 1
            r7 = r6[r7]
            if (r7 <= r2) goto L95
        L94:
            return r1
        L95:
            int r6 = Oc.c.l(r6, r8, r9)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p109ej.o.A(int, int, int):int");
    }

    @Override // p109ej.c
    public final int B() {
        return this.f57403c;
    }

    @Override // p109ej.c
    public final String D() throws UnsupportedEncodingException {
        byte[] bArr = this.f57402b;
        return new String(bArr, 0, bArr.length, C.UTF8_NAME);
    }

    @Override // p109ej.c
    public final void F(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f57402b, i10, i11);
    }

    public final boolean H(o oVar, int i10, int i11) {
        byte[] bArr = oVar.f57402b;
        int length = bArr.length;
        byte[] bArr2 = this.f57402b;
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
        byte[] bArr3 = oVar.f57402b;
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
        throw new IllegalArgumentException(c0.a(length4, ", ", sb3));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c) || size() != ((c) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof o) {
            return H((o) obj, 0, size());
        }
        if (obj instanceof s) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        throw new IllegalArgumentException(B.a(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
    }

    @Override // p109ej.c
    public void g(int i10, int i11, int i12, byte[] bArr) {
        System.arraycopy(this.f57402b, i10, bArr, i11, i12);
    }

    public final int hashCode() {
        int iY = this.f57403c;
        if (iY == 0) {
            int size = size();
            iY = y(size, 0, size);
            if (iY == 0) {
                iY = 1;
            }
            this.f57403c = iY;
        }
        return iY;
    }

    @Override // p109ej.c, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    @Override // p109ej.c
    public final int n() {
        return 0;
    }

    @Override // p109ej.c
    public final boolean q() {
        return true;
    }

    @Override // p109ej.c
    public final boolean r() {
        byte[] bArr = this.f57402b;
        return c.l(bArr, 0, bArr.length) == 0;
    }

    @Override // p109ej.c
    /* JADX INFO: renamed from: s */
    public c.a iterator() {
        return new a();
    }

    @Override // p109ej.c
    public int size() {
        return this.f57402b.length;
    }

    @Override // p109ej.c
    public final int y(int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + this.f57402b[i13];
        }
        return i10;
    }
}
