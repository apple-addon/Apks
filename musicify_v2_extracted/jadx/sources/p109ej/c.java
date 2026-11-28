package p109ej;

import J3.C1358q;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f57350a = new o(new byte[0]);

    /* JADX INFO: compiled from: MusicApp */
    public interface a extends Iterator<Byte> {
    }

    public static c d(Iterator<c> it, int i10) {
        if (i10 == 1) {
            return it.next();
        }
        int i11 = i10 >>> 1;
        return d(it, i11).e(d(it, i10 - i11));
    }

    public static b u() {
        return new b();
    }

    public abstract int A(int i10, int i11, int i12);

    public abstract int B();

    public abstract String D() throws UnsupportedEncodingException;

    public final String E() {
        try {
            return D();
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    public abstract void F(OutputStream outputStream, int i10, int i11) throws IOException;

    public final c e(c cVar) {
        int size = size();
        int size2 = cVar.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("ByteString would be too long: ");
            sb2.append(size);
            sb2.append("+");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int[] iArr = s.f57407h;
        s sVar = this instanceof s ? (s) this : null;
        if (cVar.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return cVar;
        }
        int size3 = cVar.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = cVar.size();
            byte[] bArr = new byte[size4 + size5];
            f(0, 0, size4, bArr);
            cVar.f(0, size4, size5, bArr);
            return new o(bArr);
        }
        if (sVar != null) {
            c cVar2 = sVar.f57410d;
            if (cVar.size() + cVar2.size() < 128) {
                int size6 = cVar2.size();
                int size7 = cVar.size();
                byte[] bArr2 = new byte[size6 + size7];
                cVar2.f(0, 0, size6, bArr2);
                cVar.f(0, size6, size7, bArr2);
                return new s(sVar.f57409c, new o(bArr2));
            }
        }
        if (sVar != null) {
            c cVar3 = sVar.f57409c;
            int iN = cVar3.n();
            c cVar4 = sVar.f57410d;
            if (iN > cVar4.n()) {
                if (sVar.f57412f > cVar.n()) {
                    return new s(cVar3, new s(cVar4, cVar));
                }
            }
        }
        if (size3 >= s.f57407h[Math.max(n(), cVar.n()) + 1]) {
            return new s(this, cVar);
        }
        s.a aVar = new s.a();
        aVar.a(this);
        aVar.a(cVar);
        Stack<c> stack = aVar.f57414a;
        c cVarPop = stack.pop();
        while (!stack.isEmpty()) {
            cVarPop = new s(stack.pop(), cVarPop);
        }
        return cVarPop;
    }

    public final void f(int i10, int i11, int i12, byte[] bArr) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C1358q.b(30, i10, "Source offset < 0: "));
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(C1358q.b(30, i11, "Target offset < 0: "));
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException(C1358q.b(23, i12, "Length < 0: "));
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            throw new IndexOutOfBoundsException(C1358q.b(34, i13, "Source end offset < 0: "));
        }
        int i14 = i11 + i12;
        if (i14 > bArr.length) {
            throw new IndexOutOfBoundsException(C1358q.b(34, i14, "Target end offset < 0: "));
        }
        if (i12 > 0) {
            g(i10, i11, i12, bArr);
        }
    }

    public abstract void g(int i10, int i11, int i12, byte[] bArr);

    public abstract int n();

    public abstract boolean q();

    public abstract boolean r();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public abstract a iterator();

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract int y(int i10, int i11, int i12);

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f57351f = new byte[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57354c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57356e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57352a = 128;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<c> f57353b = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f57355d = new byte[128];

        public final void a(int i10) {
            this.f57353b.add(new o(this.f57355d));
            int length = this.f57354c + this.f57355d.length;
            this.f57354c = length;
            this.f57355d = new byte[Math.max(this.f57352a, Math.max(i10, length >>> 1))];
            this.f57356e = 0;
        }

        public final void b() {
            int i10 = this.f57356e;
            byte[] bArr = this.f57355d;
            int length = bArr.length;
            ArrayList<c> arrayList = this.f57353b;
            if (i10 >= length) {
                arrayList.add(new o(this.f57355d));
                this.f57355d = f57351f;
            } else if (i10 > 0) {
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
                arrayList.add(new o(bArr2));
            }
            this.f57354c += this.f57356e;
            this.f57356e = 0;
        }

        public final synchronized c c() {
            ArrayList<c> arrayList;
            b();
            arrayList = this.f57353b;
            if (arrayList == null) {
                ArrayList<c> arrayList2 = new ArrayList<>();
                Iterator<c> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                arrayList = arrayList2;
            }
            return arrayList.isEmpty() ? c.f57350a : c.d(arrayList.iterator(), arrayList.size());
        }

        public final String toString() {
            int i10;
            String hexString = Integer.toHexString(System.identityHashCode(this));
            synchronized (this) {
                i10 = this.f57354c + this.f57356e;
            }
            return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i10));
        }

        @Override // java.io.OutputStream
        public final synchronized void write(int i10) {
            try {
                if (this.f57356e == this.f57355d.length) {
                    a(1);
                }
                byte[] bArr = this.f57355d;
                int i11 = this.f57356e;
                this.f57356e = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // java.io.OutputStream
        public final synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f57355d;
                int length = bArr2.length;
                int i12 = this.f57356e;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f57356e += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    a(i13);
                    System.arraycopy(bArr, i10 + length2, this.f57355d, 0, i13);
                    this.f57356e = i13;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
