package androidx.datastore.preferences.protobuf;

import com.apple.android.music.library3.C12960X0;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import p118F9.C1357c;
import p195J3.C2446B;
import p195J3.C2456G;
import p195J3.C2495e;
import p195J3.C2519q;
import p195J3.C2521r;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8930h implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final f f31122b = new f(C8959y.f31225b);

    /* JADX INFO: renamed from: c */
    public static final d f31123c;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public int f31124a = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            C8928g c8928g = (C8928g) this;
            int i10 = c8928g.f31116a;
            if (i10 >= c8928g.f31117b) {
                throw new NoSuchElementException();
            }
            c8928g.f31116a = i10 + 1;
            return Byte.valueOf(c8928g.f31118c.mo11849n(i10));
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {
        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h.d
        /* JADX INFO: renamed from: a */
        public final byte[] mo11853a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e */
        public final int f31125e;

        /* JADX INFO: renamed from: f */
        public final int f31126f;

        public c(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC8930h.m11845e(i10, i10 + i11, bArr.length);
            this.f31125e = i10;
            this.f31126f = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h.f, androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: d */
        public final byte mo11847d(int i10) {
            int i11 = this.f31126f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f31127d[this.f31125e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(C1357c.m2282a(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Index > length: ", ", "));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h.f, androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: g */
        public final void mo11848g(int i10, byte[] bArr) {
            System.arraycopy(this.f31127d, this.f31125e, bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h.f, androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: n */
        public final byte mo11849n(int i10) {
            return this.f31127d[this.f31125e + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h.f, androidx.datastore.preferences.protobuf.AbstractC8930h
        public final int size() {
            return this.f31126f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h.f
        /* JADX INFO: renamed from: u */
        public final int mo11854u() {
            return this.f31125e;
        }

        public Object writeReplace() {
            byte[] bArr;
            int size = size();
            if (size == 0) {
                bArr = C8959y.f31225b;
            } else {
                byte[] bArr2 = new byte[size];
                mo11848g(size, bArr2);
                bArr = bArr2;
            }
            return new f(bArr);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        byte[] mo11853a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends AbstractC8930h {
        private static final long serialVersionUID = 1;

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new C8928g(this);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d */
        public final byte[] f31127d;

        public f(byte[] bArr) {
            bArr.getClass();
            this.f31127d = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: d */
        public byte mo11847d(int i10) {
            return this.f31127d[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC8930h) || size() != ((AbstractC8930h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof f)) {
                return obj.equals(this);
            }
            f fVar = (f) obj;
            int i10 = this.f31124a;
            int i11 = fVar.f31124a;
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
            int iMo11854u = mo11854u() + size;
            int iMo11854u2 = mo11854u();
            int iMo11854u3 = fVar.mo11854u();
            while (iMo11854u2 < iMo11854u) {
                if (this.f31127d[iMo11854u2] != fVar.f31127d[iMo11854u3]) {
                    return false;
                }
                iMo11854u2++;
                iMo11854u3++;
            }
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: g */
        public void mo11848g(int i10, byte[] bArr) {
            System.arraycopy(this.f31127d, 0, bArr, 0, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: n */
        public byte mo11849n(int i10) {
            return this.f31127d[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: q */
        public final int mo11850q(int i10, int i11) {
            int iMo11854u = mo11854u();
            Charset charset = C8959y.f31224a;
            for (int i12 = iMo11854u; i12 < iMo11854u + i11; i12++) {
                i10 = (i10 * 31) + this.f31127d[i12];
            }
            return i10;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: r */
        public final f mo11851r(int i10) {
            int iM11845e = AbstractC8930h.m11845e(0, i10, size());
            if (iM11845e == 0) {
                return AbstractC8930h.f31122b;
            }
            return new c(this.f31127d, mo11854u(), iM11845e);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h
        /* JADX INFO: renamed from: s */
        public final void mo11852s(AbstractC8936k abstractC8936k) throws IOException {
            abstractC8936k.mo11813a(this.f31127d, mo11854u(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h
        public int size() {
            return this.f31127d.length;
        }

        /* JADX INFO: renamed from: u */
        public int mo11854u() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements d {
        @Override // androidx.datastore.preferences.protobuf.AbstractC8930h.d
        /* JADX INFO: renamed from: a */
        public final byte[] mo11853a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f31123c = C8922d.m11809a() ? new g() : new b();
    }

    /* JADX INFO: renamed from: e */
    public static int m11845e(int i10, int i11, int i12) {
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
    public static f m11846f(byte[] bArr, int i10, int i11) {
        m11845e(i10, i10 + i11, bArr.length);
        return new f(f31123c.mo11853a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: d */
    public abstract byte mo11847d(int i10);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract void mo11848g(int i10, byte[] bArr);

    public final int hashCode() {
        int iMo11850q = this.f31124a;
        if (iMo11850q == 0) {
            int size = size();
            iMo11850q = mo11850q(size, size);
            if (iMo11850q == 0) {
                iMo11850q = 1;
            }
            this.f31124a = iMo11850q;
        }
        return iMo11850q;
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new C8928g(this);
    }

    /* JADX INFO: renamed from: n */
    public abstract byte mo11849n(int i10);

    /* JADX INFO: renamed from: q */
    public abstract int mo11850q(int i10, int i11);

    /* JADX INFO: renamed from: r */
    public abstract f mo11851r(int i10);

    /* JADX INFO: renamed from: s */
    public abstract void mo11852s(AbstractC8936k abstractC8936k) throws IOException;

    public abstract int size();

    public final String toString() {
        String strM16702c;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strM16702c = C12960X0.m16702c(this);
        } else {
            strM16702c = C12960X0.m16702c(mo11851r(47)) + "...";
        }
        return C2446B.m3847a(C2456G.m3869c("<ByteString@", size, hexString, " size=", " contents=\""), strM16702c, "\">");
    }
}
