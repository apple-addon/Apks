package com.google.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import p000A.C0004e;
import p118F9.C1357c;
import p195J3.C2446B;
import p195J3.C2456G;
import p195J3.C2519q;
import p195J3.C2521r;

/* JADX INFO: renamed from: com.google.protobuf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17989h implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final h f57332b = new h(C17949K.f57252c);

    /* JADX INFO: renamed from: c */
    public static final e f57333c;

    /* JADX INFO: renamed from: a */
    public int f57334a = 0;

    /* JADX INFO: renamed from: com.google.protobuf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends b {

        /* JADX INFO: renamed from: a */
        public int f57335a = 0;

        /* JADX INFO: renamed from: b */
        public final int f57336b;

        public a() {
            this.f57336b = AbstractC17989h.this.size();
        }

        @Override // com.google.protobuf.AbstractC17989h.f
        /* JADX INFO: renamed from: e */
        public final byte mo23448e() {
            int i10 = this.f57335a;
            if (i10 >= this.f57336b) {
                throw new NoSuchElementException();
            }
            this.f57335a = i10 + 1;
            return AbstractC17989h.this.mo23443q(i10);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57335a < this.f57336b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b implements f {
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(mo23448e());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements e {
        @Override // com.google.protobuf.AbstractC17989h.e
        /* JADX INFO: renamed from: a */
        public final byte[] mo23449a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e */
        public final int f57338e;

        /* JADX INFO: renamed from: f */
        public final int f57339f;

        public d(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC17989h.m23434e(i10, i10 + i11, bArr.length);
            this.f57338e = i10;
            this.f57339f = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.AbstractC17989h.h
        /* JADX INFO: renamed from: F */
        public final int mo23450F() {
            return this.f57338e;
        }

        @Override // com.google.protobuf.AbstractC17989h.h, com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: d */
        public final byte mo23441d(int i10) {
            int i11 = this.f57339f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f57340d[this.f57338e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(C1357c.m2282a(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Index > length: ", ", "));
        }

        @Override // com.google.protobuf.AbstractC17989h.h, com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: n */
        public final void mo23442n(int i10, int i11, int i12, byte[] bArr) {
            System.arraycopy(this.f57340d, this.f57338e + i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.AbstractC17989h.h, com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: q */
        public final byte mo23443q(int i10) {
            return this.f57340d[this.f57338e + i10];
        }

        @Override // com.google.protobuf.AbstractC17989h.h, com.google.protobuf.AbstractC17989h
        public final int size() {
            return this.f57339f;
        }

        public Object writeReplace() {
            return new h(m23437A());
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {
        /* JADX INFO: renamed from: a */
        byte[] mo23449a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f extends Iterator<Byte> {
        /* JADX INFO: renamed from: e */
        byte mo23448e();
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g extends AbstractC17989h {
        @Override // com.google.protobuf.AbstractC17989h, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new a();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends g {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d */
        public final byte[] f57340d;

        public h(byte[] bArr) {
            bArr.getClass();
            this.f57340d = bArr;
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: D */
        public final String mo23439D(Charset charset) {
            return new String(this.f57340d, mo23450F(), size(), charset);
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: E */
        public final void mo23440E(AbstractC17995k abstractC17995k) throws IOException {
            abstractC17995k.mo23433a(this.f57340d, mo23450F(), size());
        }

        /* JADX INFO: renamed from: F */
        public int mo23450F() {
            return 0;
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: d */
        public byte mo23441d(int i10) {
            return this.f57340d[i10];
        }

        @Override // com.google.protobuf.AbstractC17989h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if ((obj instanceof AbstractC17989h) && size() == ((AbstractC17989h) obj).size()) {
                if (size() == 0) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return obj.equals(this);
                }
                h hVar = (h) obj;
                int i10 = this.f57334a;
                int i11 = hVar.f57334a;
                if (i10 == 0 || i11 == 0 || i10 == i11) {
                    int size = size();
                    if (size > hVar.size()) {
                        throw new IllegalArgumentException("Length too large: " + size + size());
                    }
                    int i12 = 0 + size;
                    if (i12 > hVar.size()) {
                        StringBuilder sbM31d = C0004e.m31d("Ran off end of other: ", 0, ", ", size, ", ");
                        sbM31d.append(hVar.size());
                        throw new IllegalArgumentException(sbM31d.toString());
                    }
                    if (!(hVar instanceof h)) {
                        return hVar.mo23447y(0, i12).equals(mo23447y(0, size));
                    }
                    int iMo23450F = mo23450F() + size;
                    int iMo23450F2 = mo23450F();
                    int iMo23450F3 = hVar.mo23450F() + 0;
                    while (iMo23450F2 < iMo23450F) {
                        if (this.f57340d[iMo23450F2] != hVar.f57340d[iMo23450F3]) {
                            return false;
                        }
                        iMo23450F2++;
                        iMo23450F3++;
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: n */
        public void mo23442n(int i10, int i11, int i12, byte[] bArr) {
            System.arraycopy(this.f57340d, i10, bArr, i11, i12);
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: q */
        public byte mo23443q(int i10) {
            return this.f57340d[i10];
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: r */
        public final boolean mo23444r() {
            int iMo23450F = mo23450F();
            return C17965S0.f57296a.m23396e(this.f57340d, iMo23450F, size() + iMo23450F);
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: s */
        public final AbstractC17991i mo23445s() {
            return AbstractC17991i.m23453h(this.f57340d, mo23450F(), size(), true);
        }

        @Override // com.google.protobuf.AbstractC17989h
        public int size() {
            return this.f57340d.length;
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: u */
        public final int mo23446u(int i10, int i11, int i12) {
            int iMo23450F = mo23450F() + i11;
            Charset charset = C17949K.f57250a;
            for (int i13 = iMo23450F; i13 < iMo23450F + i12; i13++) {
                i10 = (i10 * 31) + this.f57340d[i13];
            }
            return i10;
        }

        @Override // com.google.protobuf.AbstractC17989h
        /* JADX INFO: renamed from: y */
        public final AbstractC17989h mo23447y(int i10, int i11) {
            int iM23434e = AbstractC17989h.m23434e(i10, i11, size());
            if (iM23434e == 0) {
                return AbstractC17989h.f57332b;
            }
            return new d(this.f57340d, mo23450F() + i10, iM23434e);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements e {
        @Override // com.google.protobuf.AbstractC17989h.e
        /* JADX INFO: renamed from: a */
        public final byte[] mo23449a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f57333c = C17983e.m23430a() ? new i() : new c();
    }

    /* JADX INFO: renamed from: e */
    public static int m23434e(int i10, int i11, int i12) {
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
    public static h m23435f(byte[] bArr, int i10, int i11) {
        m23434e(i10, i10 + i11, bArr.length);
        return new h(f57333c.mo23449a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: g */
    public static h m23436g(String str) {
        return new h(str.getBytes(C17949K.f57250a));
    }

    /* JADX INFO: renamed from: A */
    public final byte[] m23437A() {
        int size = size();
        if (size == 0) {
            return C17949K.f57252c;
        }
        byte[] bArr = new byte[size];
        mo23442n(0, 0, size, bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: B */
    public final String m23438B(Charset charset) {
        return size() == 0 ? "" : mo23439D(charset);
    }

    /* JADX INFO: renamed from: D */
    public abstract String mo23439D(Charset charset);

    /* JADX INFO: renamed from: E */
    public abstract void mo23440E(AbstractC17995k abstractC17995k) throws IOException;

    /* JADX INFO: renamed from: d */
    public abstract byte mo23441d(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo23446u = this.f57334a;
        if (iMo23446u == 0) {
            int size = size();
            iMo23446u = mo23446u(size, 0, size);
            if (iMo23446u == 0) {
                iMo23446u = 1;
            }
            this.f57334a = iMo23446u;
        }
        return iMo23446u;
    }

    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo23442n(int i10, int i11, int i12, byte[] bArr);

    /* JADX INFO: renamed from: q */
    public abstract byte mo23443q(int i10);

    /* JADX INFO: renamed from: r */
    public abstract boolean mo23444r();

    /* JADX INFO: renamed from: s */
    public abstract AbstractC17991i mo23445s();

    public abstract int size();

    public final String toString() {
        String strM23241a;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strM23241a = C17944H0.m23241a(this);
        } else {
            strM23241a = C17944H0.m23241a(mo23447y(0, 47)) + "...";
        }
        return C2446B.m3847a(C2456G.m3869c("<ByteString@", size, hexString, " size=", " contents=\""), strM23241a, "\">");
    }

    /* JADX INFO: renamed from: u */
    public abstract int mo23446u(int i10, int i11, int i12);

    /* JADX INFO: renamed from: y */
    public abstract AbstractC17989h mo23447y(int i10, int i11);
}
