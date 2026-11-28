package com.google.crypto.tink.shaded.protobuf;

import J3.C1334e;
import J3.C1358q;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4857h implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f55442b = new f(C4873y.f55539b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f55443c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55444a = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            C4856g c4856g = (C4856g) this;
            int i10 = c4856g.f55435a;
            if (i10 >= c4856g.f55436b) {
                throw new NoSuchElementException();
            }
            c4856g.f55435a = i10 + 1;
            return Byte.valueOf(c4856g.f55437c.n(i10));
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h.d
        public final byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55445e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55446f;

        public c(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC4857h.e(i10, i10 + i11, bArr.length);
            this.f55445e = i10;
            this.f55446f = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f
        public final int D() {
            return this.f55445e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f, com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final byte d(int i10) {
            int i11 = this.f55446f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f55447d[this.f55445e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(F9.c.a(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(J3.r.d(i10, i11, "Index > length: ", ", "));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f, com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final void g(int i10, byte[] bArr) {
            System.arraycopy(this.f55447d, this.f55445e, bArr, 0, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f, com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final byte n(int i10) {
            return this.f55447d[this.f55445e + i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h.f, com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final int size() {
            return this.f55446f;
        }

        public Object writeReplace() {
            return new f(y());
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends AbstractC4857h {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55447d;

        public f(byte[] bArr) {
            bArr.getClass();
            this.f55447d = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final String A(Charset charset) {
            return new String(this.f55447d, D(), size(), charset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final void B(AbstractC4860k.a aVar) throws IOException {
            aVar.F1(this.f55447d, D(), size());
        }

        public int D() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public byte d(int i10) {
            return this.f55447d[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC4857h) || size() != ((AbstractC4857h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof f)) {
                return obj.equals(this);
            }
            f fVar = (f) obj;
            int i10 = this.f55444a;
            int i11 = fVar.f55444a;
            if (i10 != 0 && i11 != 0 && i10 != i11) {
                return false;
            }
            int size = size();
            if (size > fVar.size()) {
                throw new IllegalArgumentException("Length too large: " + size + size());
            }
            if (size > fVar.size()) {
                StringBuilder sbC = C1334e.c(size, "Ran off end of other: 0, ", ", ");
                sbC.append(fVar.size());
                throw new IllegalArgumentException(sbC.toString());
            }
            int iD = D() + size;
            int iD2 = D();
            int iD3 = fVar.D();
            while (iD2 < iD) {
                if (this.f55447d[iD2] != fVar.f55447d[iD3]) {
                    return false;
                }
                iD2++;
                iD3++;
            }
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public void g(int i10, byte[] bArr) {
            System.arraycopy(this.f55447d, 0, bArr, 0, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public byte n(int i10) {
            return this.f55447d[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final boolean q() {
            int iD = D();
            return q0.f55518a.c(this.f55447d, iD, size() + iD);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final AbstractC4858i.a r() {
            int iD = D();
            int size = size();
            AbstractC4858i.a aVar = new AbstractC4858i.a(this.f55447d, iD, size, true);
            try {
                aVar.g(size);
                return aVar;
            } catch (C4874z e10) {
                throw new IllegalArgumentException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final int s(int i10, int i11) {
            int iD = D();
            Charset charset = C4873y.f55538a;
            for (int i12 = iD; i12 < iD + i11; i12++) {
                i10 = (i10 * 31) + this.f55447d[i12];
            }
            return i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public int size() {
            return this.f55447d.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h
        public final f u(int i10) {
            int iE = AbstractC4857h.e(0, i10, size());
            if (iE == 0) {
                return AbstractC4857h.f55442b;
            }
            return new c(this.f55447d, D(), iE);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements d {
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4857h.d
        public final byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f55443c = C4853d.a() ? new g() : new b();
    }

    public static int e(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C1358q.d(i10, "Beginning index: ", " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, i11, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(J3.r.d(i11, i12, "End index: ", " >= "));
    }

    public static f f(byte[] bArr, int i10, int i11) {
        e(i10, i10 + i11, bArr.length);
        return new f(f55443c.a(bArr, i10, i11));
    }

    public abstract String A(Charset charset);

    public abstract void B(AbstractC4860k.a aVar) throws IOException;

    public abstract byte d(int i10);

    public abstract boolean equals(Object obj);

    public abstract void g(int i10, byte[] bArr);

    public final int hashCode() {
        int iS = this.f55444a;
        if (iS == 0) {
            int size = size();
            iS = s(size, size);
            if (iS == 0) {
                iS = 1;
            }
            this.f55444a = iS;
        }
        return iS;
    }

    @Override // java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new C4856g(this);
    }

    public abstract byte n(int i10);

    public abstract boolean q();

    public abstract AbstractC4858i.a r();

    public abstract int s(int i10, int i11);

    public abstract int size();

    public final String toString() {
        String strC;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strC = D0.n.c(this);
        } else {
            strC = D0.n.c(u(47)) + "...";
        }
        return J3.B.a(J3.G.c("<ByteString@", size, hexString, " size=", " contents=\""), strC, "\">");
    }

    public abstract f u(int i10);

    public final byte[] y() {
        int size = size();
        if (size == 0) {
            return C4873y.f55539b;
        }
        byte[] bArr = new byte[size];
        g(size, bArr);
        return bArr;
    }
}
