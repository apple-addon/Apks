package androidx.glance.appwidget.protobuf;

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

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2886i implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f31288b = new f(C2902z.f31390b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f31289c;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31290a = 0;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements Iterator {
        @Override // java.util.Iterator
        public final Object next() {
            C2885h c2885h = (C2885h) this;
            int i10 = c2885h.f31282a;
            if (i10 >= c2885h.f31283b) {
                throw new NoSuchElementException();
            }
            c2885h.f31282a = i10 + 1;
            return Byte.valueOf(c2885h.f31284c.n(i10));
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {
        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.d
        public final byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends f {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f31291e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f31292f;

        public c(byte[] bArr, int i10, int i11) {
            super(bArr);
            AbstractC2886i.e(i10, i10 + i11, bArr.length);
            this.f31291e = i10;
            this.f31292f = i11;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f, androidx.glance.appwidget.protobuf.AbstractC2886i
        public final byte d(int i10) {
            int i11 = this.f31292f;
            if (((i11 - (i10 + 1)) | i10) >= 0) {
                return this.f31293d[this.f31291e + i10];
            }
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException(F9.c.a(i10, "Index < 0: "));
            }
            throw new ArrayIndexOutOfBoundsException(J3.r.d(i10, i11, "Index > length: ", ", "));
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f, androidx.glance.appwidget.protobuf.AbstractC2886i
        public final void g(int i10, byte[] bArr) {
            System.arraycopy(this.f31293d, this.f31291e, bArr, 0, i10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f, androidx.glance.appwidget.protobuf.AbstractC2886i
        public final byte n(int i10) {
            return this.f31293d[this.f31291e + i10];
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f, androidx.glance.appwidget.protobuf.AbstractC2886i
        public final int size() {
            return this.f31292f;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.f
        public final int u() {
            return this.f31291e;
        }

        public Object writeReplace() {
            byte[] bArr;
            int size = size();
            if (size == 0) {
                bArr = C2902z.f31390b;
            } else {
                byte[] bArr2 = new byte[size];
                g(size, bArr2);
                bArr = bArr2;
            }
            return new f(bArr);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e extends AbstractC2886i {
        private static final long serialVersionUID = 1;

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i, java.lang.Iterable
        public final Iterator<Byte> iterator() {
            return new C2885h(this);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends e {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final byte[] f31293d;

        public f(byte[] bArr) {
            bArr.getClass();
            this.f31293d = bArr;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public byte d(int i10) {
            return this.f31293d[i10];
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC2886i) || size() != ((AbstractC2886i) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof f)) {
                return obj.equals(this);
            }
            f fVar = (f) obj;
            int i10 = this.f31290a;
            int i11 = fVar.f31290a;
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
            int iU = u() + size;
            int iU2 = u();
            int iU3 = fVar.u();
            while (iU2 < iU) {
                if (this.f31293d[iU2] != fVar.f31293d[iU3]) {
                    return false;
                }
                iU2++;
                iU3++;
            }
            return true;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public void g(int i10, byte[] bArr) {
            System.arraycopy(this.f31293d, 0, bArr, 0, i10);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public byte n(int i10) {
            return this.f31293d[i10];
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public final int q(int i10, int i11) {
            int iU = u();
            Charset charset = C2902z.f31389a;
            for (int i12 = iU; i12 < iU + i11; i12++) {
                i10 = (i10 * 31) + this.f31293d[i12];
            }
            return i10;
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public final f r(int i10) {
            int iE = AbstractC2886i.e(0, i10, size());
            if (iE == 0) {
                return AbstractC2886i.f31288b;
            }
            return new c(this.f31293d, u(), iE);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public final void s(AbstractC2889l abstractC2889l) throws IOException {
            abstractC2889l.a(this.f31293d, u(), size());
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i
        public int size() {
            return this.f31293d.length;
        }

        public int u() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.i$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements d {
        @Override // androidx.glance.appwidget.protobuf.AbstractC2886i.d
        public final byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }
    }

    static {
        f31289c = C2881d.a() ? new g() : new b();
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
        return new f(f31289c.a(bArr, i10, i11));
    }

    public abstract byte d(int i10);

    public abstract boolean equals(Object obj);

    public abstract void g(int i10, byte[] bArr);

    public final int hashCode() {
        int iQ = this.f31290a;
        if (iQ == 0) {
            int size = size();
            iQ = q(size, size);
            if (iQ == 0) {
                iQ = 1;
            }
            this.f31290a = iQ;
        }
        return iQ;
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new C2885h(this);
    }

    public abstract byte n(int i10);

    public abstract int q(int i10, int i11);

    public abstract f r(int i10);

    public abstract void s(AbstractC2889l abstractC2889l) throws IOException;

    public abstract int size();

    public final String toString() {
        String strB;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strB = p229kg.b.b(this);
        } else {
            strB = p229kg.b.b(r(47)) + "...";
        }
        return J3.B.a(J3.G.c("<ByteString@", size, hexString, " size=", " contents=\""), strB, "\">");
    }
}
