package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import kg.C19941b;
import p118F9.C1357c;
import p195J3.C2446B;
import p195J3.C2456G;
import p195J3.C2495e;
import p195J3.C2519q;
import p195J3.C2521r;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9094i implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final f f31752b = new f(C9123z.f31855b);

    /* JADX INFO: renamed from: c */
    public static final d f31753c;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public int f31754a = 0;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            C9092h c9092h = (C9092h) this;
            int i10 = c9092h.f31746a;
            if (i10 >= c9092h.f31747b) {
                throw new NoSuchElementException();
            }
            c9092h.f31746a = i10 + 1;
            return Byte.valueOf(c9092h.f31748c.mo12528n(i10));
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {
        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i.d
        /* JADX INFO: renamed from: a */
        public final byte[] mo12532a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e */
        public final int f31755e;

        /* JADX INFO: renamed from: f */
        public final int f31756f;

        public c(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC9094i.m12524e(i10, i10 + i11, bArr.length);
            this.f31755e = i10;
            this.f31756f = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i.f, androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: d */
        public final byte mo12526d(int i10) {
            int i11 = this.f31756f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f31757d[this.f31755e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(C1357c.m2282a(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(C2521r.m4025d(i10, i11, "Index > length: ", ", "));
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i.f, androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: g */
        public final void mo12527g(int i10, byte[] bArr) {
            System.arraycopy(this.f31757d, this.f31755e, bArr, 0, i10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i.f, androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: n */
        public final byte mo12528n(int i10) {
            return this.f31757d[this.f31755e + i10];
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i.f, androidx.glance.appwidget.protobuf.AbstractC9094i
        public final int size() {
            return this.f31756f;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i.f
        /* JADX INFO: renamed from: u */
        public final int mo12533u() {
            return this.f31755e;
        }

        public Object writeReplace() {
            byte[] bArr;
            int size = size();
            if (size == 0) {
                bArr = C9123z.f31855b;
            } else {
                byte[] bArr2 = new byte[size];
                mo12527g(size, bArr2);
                bArr = bArr2;
            }
            return new f(bArr);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: a */
        byte[] mo12532a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends AbstractC9094i {
        private static final long serialVersionUID = 1;

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new C9092h(this);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d */
        public final byte[] f31757d;

        public f(byte[] bArr) {
            bArr.getClass();
            this.f31757d = bArr;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: d */
        public byte mo12526d(int i10) {
            return this.f31757d[i10];
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC9094i) || size() != ((AbstractC9094i) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof f)) {
                return obj.equals(this);
            }
            f fVar = (f) obj;
            int i10 = this.f31754a;
            int i11 = fVar.f31754a;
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
            int iMo12533u = mo12533u() + size;
            int iMo12533u2 = mo12533u();
            int iMo12533u3 = fVar.mo12533u();
            while (iMo12533u2 < iMo12533u) {
                if (this.f31757d[iMo12533u2] != fVar.f31757d[iMo12533u3]) {
                    return false;
                }
                iMo12533u2++;
                iMo12533u3++;
            }
            return true;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: g */
        public void mo12527g(int i10, byte[] bArr) {
            System.arraycopy(this.f31757d, 0, bArr, 0, i10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: n */
        public byte mo12528n(int i10) {
            return this.f31757d[i10];
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: q */
        public final int mo12529q(int i10, int i11) {
            int iMo12533u = mo12533u();
            Charset charset = C9123z.f31854a;
            for (int i12 = iMo12533u; i12 < iMo12533u + i11; i12++) {
                i10 = (i10 * 31) + this.f31757d[i12];
            }
            return i10;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: r */
        public final f mo12530r(int i10) {
            int iM12524e = AbstractC9094i.m12524e(0, i10, size());
            if (iM12524e == 0) {
                return AbstractC9094i.f31752b;
            }
            return new c(this.f31757d, mo12533u(), iM12524e);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i
        /* JADX INFO: renamed from: s */
        public final void mo12531s(AbstractC9100l abstractC9100l) throws IOException {
            abstractC9100l.mo12492a(this.f31757d, mo12533u(), size());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i
        public int size() {
            return this.f31757d.length;
        }

        /* JADX INFO: renamed from: u */
        public int mo12533u() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements d {
        @Override // androidx.glance.appwidget.protobuf.AbstractC9094i.d
        /* JADX INFO: renamed from: a */
        public final byte[] mo12532a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f31753c = C9084d.m12475a() ? new g() : new b();
    }

    /* JADX INFO: renamed from: e */
    public static int m12524e(int i10, int i11, int i12) {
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
    public static f m12525f(byte[] bArr, int i10, int i11) {
        m12524e(i10, i10 + i11, bArr.length);
        return new f(f31753c.mo12532a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: d */
    public abstract byte mo12526d(int i10);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: g */
    public abstract void mo12527g(int i10, byte[] bArr);

    public final int hashCode() {
        int iMo12529q = this.f31754a;
        if (iMo12529q == 0) {
            int size = size();
            iMo12529q = mo12529q(size, size);
            if (iMo12529q == 0) {
                iMo12529q = 1;
            }
            this.f31754a = iMo12529q;
        }
        return iMo12529q;
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new C9092h(this);
    }

    /* JADX INFO: renamed from: n */
    public abstract byte mo12528n(int i10);

    /* JADX INFO: renamed from: q */
    public abstract int mo12529q(int i10, int i11);

    /* JADX INFO: renamed from: r */
    public abstract f mo12530r(int i10);

    /* JADX INFO: renamed from: s */
    public abstract void mo12531s(AbstractC9100l abstractC9100l) throws IOException;

    public abstract int size();

    public final String toString() {
        String strM26409b;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strM26409b = C19941b.m26409b(this);
        } else {
            strM26409b = C19941b.m26409b(mo12530r(47)) + "...";
        }
        return C2446B.m3847a(C2456G.m3869c("<ByteString@", size, hexString, " size=", " contents=\""), strM26409b, "\">");
    }
}
