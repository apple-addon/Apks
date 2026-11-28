package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import p066D0.C0744n;
import p118F9.C1357c;
import p195J3.C2446B;
import p195J3.C2456G;
import p195J3.C2495e;
import p195J3.C2519q;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17746h implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final f f56916b = new f(C17776y.f57013b);

    /* JADX INFO: renamed from: c */
    public static final d f56917c;

    /* JADX INFO: renamed from: a */
    public int f56918a = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            C17744g c17744g = (C17744g) this;
            int i10 = c17744g.f56909a;
            if (i10 >= c17744g.f56910b) {
                throw new NoSuchElementException();
            }
            c17744g.f56909a = i10 + 1;
            return Byte.valueOf(c17744g.f56911c.mo22799n(i10));
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h.d
        /* JADX INFO: renamed from: a */
        public final byte[] mo22805a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e */
        public final int f56919e;

        /* JADX INFO: renamed from: f */
        public final int f56920f;

        public c(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC17746h.m22793e(i10, i10 + i11, bArr.length);
            this.f56919e = i10;
            this.f56920f = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h.f
        /* JADX INFO: renamed from: D */
        public final int mo22806D() {
            return this.f56919e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h.f, com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: d */
        public final byte mo22797d(int i10) {
            int i11 = this.f56920f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f56921d[this.f56919e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(C1357c.m2282a(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Index > length: ", ", "));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h.f, com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: g */
        public final void mo22798g(int i10, byte[] bArr) {
            System.arraycopy(this.f56921d, this.f56919e, bArr, 0, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h.f, com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: n */
        public final byte mo22799n(int i10) {
            return this.f56921d[this.f56919e + i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h.f, com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        public final int size() {
            return this.f56920f;
        }

        public Object writeReplace() {
            return new f(m22804y());
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        byte[] mo22805a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends AbstractC17746h {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d */
        public final byte[] f56921d;

        public f(byte[] bArr) {
            bArr.getClass();
            this.f56921d = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: A */
        public final String mo22795A(Charset charset) {
            return new String(this.f56921d, mo22806D(), size(), charset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: B */
        public final void mo22796B(AbstractC17752k.a aVar) throws IOException {
            aVar.m22874F1(this.f56921d, mo22806D(), size());
        }

        /* JADX INFO: renamed from: D */
        public int mo22806D() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: d */
        public byte mo22797d(int i10) {
            return this.f56921d[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC17746h) || size() != ((AbstractC17746h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof f)) {
                return obj.equals(this);
            }
            f fVar = (f) obj;
            int i10 = this.f56918a;
            int i11 = fVar.f56918a;
            if (i10 != 0 && i11 != 0 && i10 != i11) {
                return false;
            }
            int size = size();
            if (size > fVar.size()) {
                throw new IllegalArgumentException("Length too large: " + size + size());
            }
            if (size > fVar.size()) {
                StringBuilder sbM3981c = C2495e.m3981c(size, "Ran off end of other: 0, ", ", ");
                sbM3981c.append(fVar.size());
                throw new IllegalArgumentException(sbM3981c.toString());
            }
            int iMo22806D = mo22806D() + size;
            int iMo22806D2 = mo22806D();
            int iMo22806D3 = fVar.mo22806D();
            while (iMo22806D2 < iMo22806D) {
                if (this.f56921d[iMo22806D2] != fVar.f56921d[iMo22806D3]) {
                    return false;
                }
                iMo22806D2++;
                iMo22806D3++;
            }
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: g */
        public void mo22798g(int i10, byte[] bArr) {
            System.arraycopy(this.f56921d, 0, bArr, 0, i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: n */
        public byte mo22799n(int i10) {
            return this.f56921d[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: q */
        public final boolean mo22800q() {
            int iMo22806D = mo22806D();
            return C17765q0.f56992a.m22981c(this.f56921d, iMo22806D, size() + iMo22806D);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: r */
        public final AbstractC17748i.a mo22801r() {
            int iMo22806D = mo22806D();
            int size = size();
            AbstractC17748i.a aVar = new AbstractC17748i.a(this.f56921d, iMo22806D, size, true);
            try {
                aVar.mo22814g(size);
                return aVar;
            } catch (C17777z e10) {
                throw new IllegalArgumentException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: s */
        public final int mo22802s(int i10, int i11) {
            int iMo22806D = mo22806D();
            Charset charset = C17776y.f57012a;
            for (int i12 = iMo22806D; i12 < iMo22806D + i11; i12++) {
                i10 = (i10 * 31) + this.f56921d[i12];
            }
            return i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        public int size() {
            return this.f56921d.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h
        /* JADX INFO: renamed from: u */
        public final f mo22803u(int i10) {
            int iM22793e = AbstractC17746h.m22793e(0, i10, size());
            if (iM22793e == 0) {
                return AbstractC17746h.f56916b;
            }
            return new c(this.f56921d, mo22806D(), iM22793e);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements d {
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17746h.d
        /* JADX INFO: renamed from: a */
        public final byte[] mo22805a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f56917c = C17738d.m22692a() ? new g() : new b();
    }

    /* JADX INFO: renamed from: e */
    public static int m22793e(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C2519q.m4021d(i10, "Beginning index: ", " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(C2521r.m4025d(i11, i12, "End index: ", " >= "));
    }

    /* JADX INFO: renamed from: f */
    public static f m22794f(byte[] bArr, int i10, int i11) {
        m22793e(i10, i10 + i11, bArr.length);
        return new f(f56917c.mo22805a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo22795A(Charset charset);

    /* JADX INFO: renamed from: B */
    public abstract void mo22796B(AbstractC17752k.a aVar) throws IOException;

    /* JADX INFO: renamed from: d */
    public abstract byte mo22797d(int i10);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract void mo22798g(int i10, byte[] bArr);

    public final int hashCode() {
        int iMo22802s = this.f56918a;
        if (iMo22802s == 0) {
            int size = size();
            iMo22802s = mo22802s(size, size);
            if (iMo22802s == 0) {
                iMo22802s = 1;
            }
            this.f56918a = iMo22802s;
        }
        return iMo22802s;
    }

    @Override // java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new C17744g(this);
    }

    /* JADX INFO: renamed from: n */
    public abstract byte mo22799n(int i10);

    /* JADX INFO: renamed from: q */
    public abstract boolean mo22800q();

    /* JADX INFO: renamed from: r */
    public abstract AbstractC17748i.a mo22801r();

    /* JADX INFO: renamed from: s */
    public abstract int mo22802s(int i10, int i11);

    public abstract int size();

    public final String toString() {
        String strM1352c;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strM1352c = C0744n.m1352c(this);
        } else {
            strM1352c = C0744n.m1352c(mo22803u(47)) + "...";
        }
        return C2446B.m3847a(C2456G.m3869c("<ByteString@", size, hexString, " size=", " contents=\""), strM1352c, "\">");
    }

    /* JADX INFO: renamed from: u */
    public abstract f mo22803u(int i10);

    /* JADX INFO: renamed from: y */
    public final byte[] m22804y() {
        int size = size();
        if (size == 0) {
            return C17776y.f57013b;
        }
        byte[] bArr = new byte[size];
        mo22798g(size, bArr);
        return bArr;
    }
}
