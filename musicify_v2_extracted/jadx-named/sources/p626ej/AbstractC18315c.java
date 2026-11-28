package p626ej;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import p195J3.C2519q;

/* JADX INFO: renamed from: ej.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18315c implements Iterable<Byte> {

    /* JADX INFO: renamed from: a */
    public static final C18327o f58871a = new C18327o(new byte[0]);

    /* JADX INFO: renamed from: ej.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends Iterator<Byte> {
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC18315c m24338d(Iterator<AbstractC18315c> it, int i10) {
        if (i10 == 1) {
            return it.next();
        }
        int i11 = i10 >>> 1;
        return m24338d(it, i11).m24345e(m24338d(it, i10 - i11));
    }

    /* JADX INFO: renamed from: u */
    public static b m24339u() {
        return new b();
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo24340A(int i10, int i11, int i12);

    /* JADX INFO: renamed from: B */
    public abstract int mo24341B();

    /* JADX INFO: renamed from: D */
    public abstract String mo24342D() throws UnsupportedEncodingException;

    /* JADX INFO: renamed from: E */
    public final String m24343E() {
        try {
            return mo24342D();
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo24344F(OutputStream outputStream, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: e */
    public final AbstractC18315c m24345e(AbstractC18315c abstractC18315c) {
        int size = size();
        int size2 = abstractC18315c.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("ByteString would be too long: ");
            sb2.append(size);
            sb2.append("+");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int[] iArr = C18331s.f58928h;
        C18331s c18331s = this instanceof C18331s ? (C18331s) this : null;
        if (abstractC18315c.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return abstractC18315c;
        }
        int size3 = abstractC18315c.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = abstractC18315c.size();
            byte[] bArr = new byte[size4 + size5];
            m24346f(0, 0, size4, bArr);
            abstractC18315c.m24346f(0, size4, size5, bArr);
            return new C18327o(bArr);
        }
        if (c18331s != null) {
            AbstractC18315c abstractC18315c2 = c18331s.f58931d;
            if (abstractC18315c.size() + abstractC18315c2.size() < 128) {
                int size6 = abstractC18315c2.size();
                int size7 = abstractC18315c.size();
                byte[] bArr2 = new byte[size6 + size7];
                abstractC18315c2.m24346f(0, 0, size6, bArr2);
                abstractC18315c.m24346f(0, size6, size7, bArr2);
                return new C18331s(c18331s.f58930c, new C18327o(bArr2));
            }
        }
        if (c18331s != null) {
            AbstractC18315c abstractC18315c3 = c18331s.f58930c;
            int iMo24348n = abstractC18315c3.mo24348n();
            AbstractC18315c abstractC18315c4 = c18331s.f58931d;
            if (iMo24348n > abstractC18315c4.mo24348n()) {
                if (c18331s.f58933f > abstractC18315c.mo24348n()) {
                    return new C18331s(abstractC18315c3, new C18331s(abstractC18315c4, abstractC18315c));
                }
            }
        }
        if (size3 >= C18331s.f58928h[Math.max(mo24348n(), abstractC18315c.mo24348n()) + 1]) {
            return new C18331s(this, abstractC18315c);
        }
        C18331s.a aVar = new C18331s.a();
        aVar.m24438a(this);
        aVar.m24438a(abstractC18315c);
        Stack<AbstractC18315c> stack = aVar.f58935a;
        AbstractC18315c abstractC18315cPop = stack.pop();
        while (!stack.isEmpty()) {
            abstractC18315cPop = new C18331s(stack.pop(), abstractC18315cPop);
        }
        return abstractC18315cPop;
    }

    /* JADX INFO: renamed from: f */
    public final void m24346f(int i10, int i11, int i12, byte[] bArr) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C2519q.m4020b(30, i10, "Source offset < 0: "));
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(C2519q.m4020b(30, i11, "Target offset < 0: "));
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException(C2519q.m4020b(23, i12, "Length < 0: "));
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            throw new IndexOutOfBoundsException(C2519q.m4020b(34, i13, "Source end offset < 0: "));
        }
        int i14 = i11 + i12;
        if (i14 > bArr.length) {
            throw new IndexOutOfBoundsException(C2519q.m4020b(34, i14, "Target end offset < 0: "));
        }
        if (i12 > 0) {
            mo24347g(i10, i11, i12, bArr);
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo24347g(int i10, int i11, int i12, byte[] bArr);

    /* JADX INFO: renamed from: n */
    public abstract int mo24348n();

    /* JADX INFO: renamed from: q */
    public abstract boolean mo24349q();

    /* JADX INFO: renamed from: r */
    public abstract boolean mo24350r();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public abstract a iterator();

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* JADX INFO: renamed from: y */
    public abstract int mo24352y(int i10, int i11, int i12);

    /* JADX INFO: renamed from: ej.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: f */
        public static final byte[] f58872f = new byte[0];

        /* JADX INFO: renamed from: c */
        public int f58875c;

        /* JADX INFO: renamed from: e */
        public int f58877e;

        /* JADX INFO: renamed from: a */
        public final int f58873a = 128;

        /* JADX INFO: renamed from: b */
        public final ArrayList<AbstractC18315c> f58874b = new ArrayList<>();

        /* JADX INFO: renamed from: d */
        public byte[] f58876d = new byte[128];

        /* JADX INFO: renamed from: a */
        public final void m24353a(int i10) {
            this.f58874b.add(new C18327o(this.f58876d));
            int length = this.f58875c + this.f58876d.length;
            this.f58875c = length;
            this.f58876d = new byte[Math.max(this.f58873a, Math.max(i10, length >>> 1))];
            this.f58877e = 0;
        }

        /* JADX INFO: renamed from: b */
        public final void m24354b() {
            int i10 = this.f58877e;
            byte[] bArr = this.f58876d;
            int length = bArr.length;
            ArrayList<AbstractC18315c> arrayList = this.f58874b;
            if (i10 >= length) {
                arrayList.add(new C18327o(this.f58876d));
                this.f58876d = f58872f;
            } else if (i10 > 0) {
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
                arrayList.add(new C18327o(bArr2));
            }
            this.f58875c += this.f58877e;
            this.f58877e = 0;
        }

        /* JADX INFO: renamed from: c */
        public final synchronized AbstractC18315c m24355c() {
            ArrayList<AbstractC18315c> arrayList;
            m24354b();
            arrayList = this.f58874b;
            if (arrayList == null) {
                ArrayList<AbstractC18315c> arrayList2 = new ArrayList<>();
                Iterator<AbstractC18315c> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                arrayList = arrayList2;
            }
            return arrayList.isEmpty() ? AbstractC18315c.f58871a : AbstractC18315c.m24338d(arrayList.iterator(), arrayList.size());
        }

        public final String toString() {
            int i10;
            String hexString = Integer.toHexString(System.identityHashCode(this));
            synchronized (this) {
                i10 = this.f58875c + this.f58877e;
            }
            return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i10));
        }

        @Override // java.io.OutputStream
        public final synchronized void write(int i10) {
            try {
                if (this.f58877e == this.f58876d.length) {
                    m24353a(1);
                }
                byte[] bArr = this.f58876d;
                int i11 = this.f58877e;
                this.f58877e = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // java.io.OutputStream
        public final synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f58876d;
                int length = bArr2.length;
                int i12 = this.f58877e;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f58877e += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    m24353a(i13);
                    System.arraycopy(bArr, i10 + length2, this.f58876d, 0, i13);
                    this.f58877e = i13;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
