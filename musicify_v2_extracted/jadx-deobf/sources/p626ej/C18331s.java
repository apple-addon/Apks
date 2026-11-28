package p626ej;

import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;
import p195J3.C2446B;
import p626ej.C18327o.a;

/* JADX INFO: renamed from: ej.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18331s extends AbstractC18315c {

    /* JADX INFO: renamed from: h */
    public static final int[] f58928h;

    /* JADX INFO: renamed from: b */
    public final int f58929b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18315c f58930c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18315c f58931d;

    /* JADX INFO: renamed from: e */
    public final int f58932e;

    /* JADX INFO: renamed from: f */
    public final int f58933f;

    /* JADX INFO: renamed from: g */
    public int f58934g = 0;

    /* JADX INFO: renamed from: ej.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Stack<AbstractC18315c> f58935a = new Stack<>();

        /* JADX INFO: renamed from: a */
        public final void m24438a(AbstractC18315c abstractC18315c) {
            if (!abstractC18315c.mo24349q()) {
                if (!(abstractC18315c instanceof C18331s)) {
                    String strValueOf = String.valueOf(abstractC18315c.getClass());
                    throw new IllegalArgumentException(C2446B.m3847a(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                }
                C18331s c18331s = (C18331s) abstractC18315c;
                m24438a(c18331s.f58930c);
                m24438a(c18331s.f58931d);
                return;
            }
            int size = abstractC18315c.size();
            int[] iArr = C18331s.f58928h;
            int iBinarySearch = Arrays.binarySearch(iArr, size);
            if (iBinarySearch < 0) {
                iBinarySearch = (-(iBinarySearch + 1)) - 1;
            }
            int i10 = iArr[iBinarySearch + 1];
            Stack<AbstractC18315c> stack = this.f58935a;
            if (stack.isEmpty() || stack.peek().size() >= i10) {
                stack.push(abstractC18315c);
                return;
            }
            int i11 = iArr[iBinarySearch];
            AbstractC18315c abstractC18315cPop = stack.pop();
            while (!stack.isEmpty() && stack.peek().size() < i11) {
                abstractC18315cPop = new C18331s(stack.pop(), abstractC18315cPop);
            }
            C18331s c18331s2 = new C18331s(abstractC18315cPop, abstractC18315c);
            while (!stack.isEmpty()) {
                int[] iArr2 = C18331s.f58928h;
                int iBinarySearch2 = Arrays.binarySearch(iArr2, c18331s2.f58929b);
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
                }
                if (stack.peek().size() >= iArr2[iBinarySearch2 + 1]) {
                    break;
                } else {
                    c18331s2 = new C18331s(stack.pop(), c18331s2);
                }
            }
            stack.push(c18331s2);
        }
    }

    /* JADX INFO: renamed from: ej.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Iterator<C18327o> {

        /* JADX INFO: renamed from: a */
        public final Stack<C18331s> f58936a = new Stack<>();

        /* JADX INFO: renamed from: b */
        public C18327o f58937b;

        public b(AbstractC18315c abstractC18315c) {
            while (abstractC18315c instanceof C18331s) {
                C18331s c18331s = (C18331s) abstractC18315c;
                this.f58936a.push(c18331s);
                abstractC18315c = c18331s.f58930c;
            }
            this.f58937b = (C18327o) abstractC18315c;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C18327o next() {
            C18327o c18327o;
            C18327o c18327o2 = this.f58937b;
            if (c18327o2 == null) {
                throw new NoSuchElementException();
            }
            do {
                Stack<C18331s> stack = this.f58936a;
                if (stack.isEmpty()) {
                    c18327o = null;
                    break;
                }
                AbstractC18315c abstractC18315c = stack.pop().f58931d;
                while (abstractC18315c instanceof C18331s) {
                    C18331s c18331s = (C18331s) abstractC18315c;
                    stack.push(c18331s);
                    abstractC18315c = c18331s.f58930c;
                }
                c18327o = (C18327o) abstractC18315c;
            } while (c18327o.f58923b.length == 0);
            this.f58937b = c18327o;
            return c18327o2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f58937b != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: ej.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements AbstractC18315c.a {

        /* JADX INFO: renamed from: a */
        public final b f58938a;

        /* JADX INFO: renamed from: b */
        public C18327o.a f58939b;

        /* JADX INFO: renamed from: c */
        public int f58940c;

        public c(C18331s c18331s) {
            b bVar = new b(c18331s);
            this.f58938a = bVar;
            this.f58939b = bVar.next().new a();
            this.f58940c = c18331s.f58929b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f58940c > 0;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            if (!this.f58939b.hasNext()) {
                this.f58939b = this.f58938a.next().new a();
            }
            this.f58940c--;
            return Byte.valueOf(this.f58939b.m24437e());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.valueOf(Log.LOG_LEVEL_OFF));
        f58928h = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f58928h;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    public C18331s(AbstractC18315c abstractC18315c, AbstractC18315c abstractC18315c2) {
        this.f58930c = abstractC18315c;
        this.f58931d = abstractC18315c2;
        int size = abstractC18315c.size();
        this.f58932e = size;
        this.f58929b = abstractC18315c2.size() + size;
        this.f58933f = Math.max(abstractC18315c.mo24348n(), abstractC18315c2.mo24348n()) + 1;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: A */
    public final int mo24340A(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        AbstractC18315c abstractC18315c = this.f58930c;
        int i14 = this.f58932e;
        if (i13 <= i14) {
            return abstractC18315c.mo24340A(i10, i11, i12);
        }
        AbstractC18315c abstractC18315c2 = this.f58931d;
        if (i11 >= i14) {
            return abstractC18315c2.mo24340A(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return abstractC18315c2.mo24340A(abstractC18315c.mo24340A(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: B */
    public final int mo24341B() {
        return this.f58934g;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: D */
    public final String mo24342D() throws UnsupportedEncodingException {
        byte[] bArr;
        int i10 = this.f58929b;
        if (i10 == 0) {
            bArr = C18321i.f58916a;
        } else {
            byte[] bArr2 = new byte[i10];
            mo24347g(0, 0, i10, bArr2);
            bArr = bArr2;
        }
        return new String(bArr, C16311C.UTF8_NAME);
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: F */
    public final void mo24344F(OutputStream outputStream, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        AbstractC18315c abstractC18315c = this.f58930c;
        int i13 = this.f58932e;
        if (i12 <= i13) {
            abstractC18315c.mo24344F(outputStream, i10, i11);
            return;
        }
        AbstractC18315c abstractC18315c2 = this.f58931d;
        if (i10 >= i13) {
            abstractC18315c2.mo24344F(outputStream, i10 - i13, i11);
            return;
        }
        int i14 = i13 - i10;
        abstractC18315c.mo24344F(outputStream, i10, i14);
        abstractC18315c2.mo24344F(outputStream, 0, i11 - i14);
    }

    public final boolean equals(Object obj) {
        int iMo24341B;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC18315c) {
            AbstractC18315c abstractC18315c = (AbstractC18315c) obj;
            int size = abstractC18315c.size();
            int i10 = this.f58929b;
            if (i10 == size) {
                if (i10 == 0) {
                    return true;
                }
                if (this.f58934g == 0 || (iMo24341B = abstractC18315c.mo24341B()) == 0 || this.f58934g == iMo24341B) {
                    b bVar = new b(this);
                    C18327o next = bVar.next();
                    b bVar2 = new b(abstractC18315c);
                    C18327o next2 = bVar2.next();
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        int length = next.f58923b.length - i11;
                        int length2 = next2.f58923b.length - i12;
                        int iMin = Math.min(length, length2);
                        if (!(i11 == 0 ? next.m24436H(next2, i12, iMin) : next2.m24436H(next, i11, iMin))) {
                            break;
                        }
                        i13 += iMin;
                        if (i13 >= i10) {
                            if (i13 == i10) {
                                return true;
                            }
                            throw new IllegalStateException();
                        }
                        if (iMin == length) {
                            next = bVar.next();
                            i11 = 0;
                        } else {
                            i11 += iMin;
                        }
                        if (iMin == length2) {
                            next2 = bVar2.next();
                            i12 = 0;
                        } else {
                            i12 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: g */
    public final void mo24347g(int i10, int i11, int i12, byte[] bArr) {
        int i13 = i10 + i12;
        AbstractC18315c abstractC18315c = this.f58930c;
        int i14 = this.f58932e;
        if (i13 <= i14) {
            abstractC18315c.mo24347g(i10, i11, i12, bArr);
            return;
        }
        AbstractC18315c abstractC18315c2 = this.f58931d;
        if (i10 >= i14) {
            abstractC18315c2.mo24347g(i10 - i14, i11, i12, bArr);
            return;
        }
        int i15 = i14 - i10;
        abstractC18315c.mo24347g(i10, i11, i15, bArr);
        abstractC18315c2.mo24347g(0, i11 + i15, i12 - i15, bArr);
    }

    public final int hashCode() {
        int iMo24352y = this.f58934g;
        if (iMo24352y == 0) {
            int i10 = this.f58929b;
            iMo24352y = mo24352y(i10, 0, i10);
            if (iMo24352y == 0) {
                iMo24352y = 1;
            }
            this.f58934g = iMo24352y;
        }
        return iMo24352y;
    }

    @Override // p626ej.AbstractC18315c, java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new c(this);
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: n */
    public final int mo24348n() {
        return this.f58933f;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: q */
    public final boolean mo24349q() {
        return this.f58929b >= f58928h[this.f58933f];
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: r */
    public final boolean mo24350r() {
        int iMo24340A = this.f58930c.mo24340A(0, 0, this.f58932e);
        AbstractC18315c abstractC18315c = this.f58931d;
        return abstractC18315c.mo24340A(iMo24340A, 0, abstractC18315c.size()) == 0;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: s */
    public final AbstractC18315c.a iterator() {
        return new c(this);
    }

    @Override // p626ej.AbstractC18315c
    public final int size() {
        return this.f58929b;
    }

    @Override // p626ej.AbstractC18315c
    /* JADX INFO: renamed from: y */
    public final int mo24352y(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        AbstractC18315c abstractC18315c = this.f58930c;
        int i14 = this.f58932e;
        if (i13 <= i14) {
            return abstractC18315c.mo24352y(i10, i11, i12);
        }
        AbstractC18315c abstractC18315c2 = this.f58931d;
        if (i11 >= i14) {
            return abstractC18315c2.mo24352y(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return abstractC18315c2.mo24352y(abstractC18315c.mo24352y(i10, i11, i15), 0, i12 - i15);
    }
}
