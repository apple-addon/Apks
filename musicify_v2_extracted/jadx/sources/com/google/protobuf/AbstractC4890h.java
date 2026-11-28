package com.google.protobuf;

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

/* JADX INFO: renamed from: com.google.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4890h implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0647h f55854b = new C0647h(K.f55774c);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f55855c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55856a = 0;

    /* JADX INFO: renamed from: com.google.protobuf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55857a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f55858b;

        public a() {
            this.f55858b = AbstractC4890h.this.size();
        }

        @Override // com.google.protobuf.AbstractC4890h.f
        public final byte e() {
            int i10 = this.f55857a;
            if (i10 >= this.f55858b) {
                throw new NoSuchElementException();
            }
            this.f55857a = i10 + 1;
            return AbstractC4890h.this.q(i10);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f55857a < this.f55858b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b implements f {
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(e());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements e {
        @Override // com.google.protobuf.AbstractC4890h.e
        public final byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends C0647h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f55860e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f55861f;

        public d(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC4890h.e(i10, i10 + i11, bArr.length);
            this.f55860e = i10;
            this.f55861f = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h
        public final int F() {
            return this.f55860e;
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h, com.google.protobuf.AbstractC4890h
        public final byte d(int i10) {
            int i11 = this.f55861f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f55862d[this.f55860e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(F9.c.a(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(J3.r.d(i10, i11, "Index > length: ", ", "));
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h, com.google.protobuf.AbstractC4890h
        public final void n(int i10, int i11, int i12, byte[] bArr) {
            System.arraycopy(this.f55862d, this.f55860e + i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h, com.google.protobuf.AbstractC4890h
        public final byte q(int i10) {
            return this.f55862d[this.f55860e + i10];
        }

        @Override // com.google.protobuf.AbstractC4890h.C0647h, com.google.protobuf.AbstractC4890h
        public final int size() {
            return this.f55861f;
        }

        public Object writeReplace() {
            return new C0647h(A());
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f extends Iterator<Byte> {
        byte e();
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g extends AbstractC4890h {
        @Override // com.google.protobuf.AbstractC4890h, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0647h extends g {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f55862d;

        public C0647h(byte[] bArr) {
            bArr.getClass();
            this.f55862d = bArr;
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final String D(Charset charset) {
            return new String(this.f55862d, F(), size(), charset);
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final void E(AbstractC4896k abstractC4896k) throws IOException {
            abstractC4896k.a(this.f55862d, F(), size());
        }

        public int F() {
            return 0;
        }

        @Override // com.google.protobuf.AbstractC4890h
        public byte d(int i10) {
            return this.f55862d[i10];
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if ((obj instanceof AbstractC4890h) && size() == ((AbstractC4890h) obj).size()) {
                if (size() == 0) {
                    return true;
                }
                if (!(obj instanceof C0647h)) {
                    return obj.equals(this);
                }
                C0647h c0647h = (C0647h) obj;
                int i10 = this.f55856a;
                int i11 = c0647h.f55856a;
                if (i10 == 0 || i11 == 0 || i10 == i11) {
                    int size = size();
                    if (size > c0647h.size()) {
                        throw new IllegalArgumentException("Length too large: " + size + size());
                    }
                    int i12 = 0 + size;
                    if (i12 > c0647h.size()) {
                        StringBuilder sbD = A.e.d("Ran off end of other: ", 0, ", ", size, ", ");
                        sbD.append(c0647h.size());
                        throw new IllegalArgumentException(sbD.toString());
                    }
                    if (!(c0647h instanceof C0647h)) {
                        return c0647h.y(0, i12).equals(y(0, size));
                    }
                    int iF = F() + size;
                    int iF2 = F();
                    int iF3 = c0647h.F() + 0;
                    while (iF2 < iF) {
                        if (this.f55862d[iF2] != c0647h.f55862d[iF3]) {
                            return false;
                        }
                        iF2++;
                        iF3++;
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractC4890h
        public void n(int i10, int i11, int i12, byte[] bArr) {
            System.arraycopy(this.f55862d, i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.AbstractC4890h
        public byte q(int i10) {
            return this.f55862d[i10];
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final boolean r() {
            int iF = F();
            return S0.f55818a.e(this.f55862d, iF, size() + iF);
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final AbstractC4892i s() {
            return AbstractC4892i.h(this.f55862d, F(), size(), true);
        }

        @Override // com.google.protobuf.AbstractC4890h
        public int size() {
            return this.f55862d.length;
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final int u(int i10, int i11, int i12) {
            int iF = F() + i11;
            Charset charset = K.f55772a;
            for (int i13 = iF; i13 < iF + i12; i13++) {
                i10 = (i10 * 31) + this.f55862d[i13];
            }
            return i10;
        }

        @Override // com.google.protobuf.AbstractC4890h
        public final AbstractC4890h y(int i10, int i11) {
            int iE = AbstractC4890h.e(i10, i11, size());
            if (iE == 0) {
                return AbstractC4890h.f55854b;
            }
            return new d(this.f55862d, F() + i10, iE);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements e {
        @Override // com.google.protobuf.AbstractC4890h.e
        public final byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f55855c = C4884e.a() ? new i() : new c();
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

    public static C0647h f(byte[] bArr, int i10, int i11) {
        e(i10, i10 + i11, bArr.length);
        return new C0647h(f55855c.a(bArr, i10, i11));
    }

    public static C0647h g(String str) {
        return new C0647h(str.getBytes(K.f55772a));
    }

    public final byte[] A() {
        int size = size();
        if (size == 0) {
            return K.f55774c;
        }
        byte[] bArr = new byte[size];
        n(0, 0, size, bArr);
        return bArr;
    }

    public final String B(Charset charset) {
        return size() == 0 ? "" : D(charset);
    }

    public abstract String D(Charset charset);

    public abstract void E(AbstractC4896k abstractC4896k) throws IOException;

    public abstract byte d(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iU = this.f55856a;
        if (iU == 0) {
            int size = size();
            iU = u(size, 0, size);
            if (iU == 0) {
                iU = 1;
            }
            this.f55856a = iU;
        }
        return iU;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    public abstract void n(int i10, int i11, int i12, byte[] bArr);

    public abstract byte q(int i10);

    public abstract boolean r();

    public abstract AbstractC4892i s();

    public abstract int size();

    public final String toString() {
        String strA;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strA = H0.a(this);
        } else {
            strA = H0.a(y(0, 47)) + "...";
        }
        return J3.B.a(J3.G.c("<ByteString@", size, hexString, " size=", " contents=\""), strA, "\">");
    }

    public abstract int u(int i10, int i11, int i12);

    public abstract AbstractC4890h y(int i10, int i11);
}
