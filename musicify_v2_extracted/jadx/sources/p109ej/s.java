package p109ej;

import J3.B;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import ej.o.a;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p109ej.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f57407h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p109ej.c f57409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p109ej.c f57410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f57411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f57412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f57413g = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<p109ej.c> f57414a = new Stack<>();

        public final void a(p109ej.c cVar) {
            if (!cVar.q()) {
                if (!(cVar instanceof s)) {
                    String strValueOf = String.valueOf(cVar.getClass());
                    throw new IllegalArgumentException(B.a(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                }
                s sVar = (s) cVar;
                a(sVar.f57409c);
                a(sVar.f57410d);
                return;
            }
            int size = cVar.size();
            int[] iArr = s.f57407h;
            int iBinarySearch = Arrays.binarySearch(iArr, size);
            if (iBinarySearch < 0) {
                iBinarySearch = (-(iBinarySearch + 1)) - 1;
            }
            int i10 = iArr[iBinarySearch + 1];
            Stack<p109ej.c> stack = this.f57414a;
            if (stack.isEmpty() || stack.peek().size() >= i10) {
                stack.push(cVar);
                return;
            }
            int i11 = iArr[iBinarySearch];
            p109ej.c cVarPop = stack.pop();
            while (!stack.isEmpty() && stack.peek().size() < i11) {
                cVarPop = new s(stack.pop(), cVarPop);
            }
            s sVar2 = new s(cVarPop, cVar);
            while (!stack.isEmpty()) {
                int[] iArr2 = s.f57407h;
                int iBinarySearch2 = Arrays.binarySearch(iArr2, sVar2.f57408b);
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
                }
                if (stack.peek().size() >= iArr2[iBinarySearch2 + 1]) {
                    break;
                } else {
                    sVar2 = new s(stack.pop(), sVar2);
                }
            }
            stack.push(sVar2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Iterator<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Stack<s> f57415a = new Stack<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o f57416b;

        public b(p109ej.c cVar) {
            while (cVar instanceof s) {
                s sVar = (s) cVar;
                this.f57415a.push(sVar);
                cVar = sVar.f57409c;
            }
            this.f57416b = (o) cVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o next() {
            o oVar;
            o oVar2 = this.f57416b;
            if (oVar2 == null) {
                throw new NoSuchElementException();
            }
            do {
                Stack<s> stack = this.f57415a;
                if (stack.isEmpty()) {
                    oVar = null;
                    break;
                }
                p109ej.c cVar = stack.pop().f57410d;
                while (cVar instanceof s) {
                    s sVar = (s) cVar;
                    stack.push(sVar);
                    cVar = sVar.f57409c;
                }
                oVar = (o) cVar;
            } while (oVar.f57402b.length == 0);
            this.f57416b = oVar;
            return oVar2;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57416b != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements ej.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f57417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o.a f57418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57419c;

        public c(s sVar) {
            b bVar = new b(sVar);
            this.f57417a = bVar;
            this.f57418b = bVar.next().new a();
            this.f57419c = sVar.f57408b;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f57419c > 0;
        }

        @Override // java.util.Iterator
        public final Byte next() {
            if (!this.f57418b.hasNext()) {
                this.f57418b = this.f57417a.next().new a();
            }
            this.f57419c--;
            return Byte.valueOf(this.f57418b.e());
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
        f57407h = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f57407h;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    public s(p109ej.c cVar, p109ej.c cVar2) {
        this.f57409c = cVar;
        this.f57410d = cVar2;
        int size = cVar.size();
        this.f57411e = size;
        this.f57408b = cVar2.size() + size;
        this.f57412f = Math.max(cVar.n(), cVar2.n()) + 1;
    }

    @Override // p109ej.c
    public final int A(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        p109ej.c cVar = this.f57409c;
        int i14 = this.f57411e;
        if (i13 <= i14) {
            return cVar.A(i10, i11, i12);
        }
        p109ej.c cVar2 = this.f57410d;
        if (i11 >= i14) {
            return cVar2.A(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return cVar2.A(cVar.A(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p109ej.c
    public final int B() {
        return this.f57413g;
    }

    @Override // p109ej.c
    public final String D() throws UnsupportedEncodingException {
        byte[] bArr;
        int i10 = this.f57408b;
        if (i10 == 0) {
            bArr = i.f57395a;
        } else {
            byte[] bArr2 = new byte[i10];
            g(0, 0, i10, bArr2);
            bArr = bArr2;
        }
        return new String(bArr, C.UTF8_NAME);
    }

    @Override // p109ej.c
    public final void F(OutputStream outputStream, int i10, int i11) throws IOException {
        int i12 = i10 + i11;
        p109ej.c cVar = this.f57409c;
        int i13 = this.f57411e;
        if (i12 <= i13) {
            cVar.F(outputStream, i10, i11);
            return;
        }
        p109ej.c cVar2 = this.f57410d;
        if (i10 >= i13) {
            cVar2.F(outputStream, i10 - i13, i11);
            return;
        }
        int i14 = i13 - i10;
        cVar.F(outputStream, i10, i14);
        cVar2.F(outputStream, 0, i11 - i14);
    }

    public final boolean equals(Object obj) {
        int iB;
        if (obj == this) {
            return true;
        }
        if (obj instanceof p109ej.c) {
            p109ej.c cVar = (p109ej.c) obj;
            int size = cVar.size();
            int i10 = this.f57408b;
            if (i10 == size) {
                if (i10 == 0) {
                    return true;
                }
                if (this.f57413g == 0 || (iB = cVar.B()) == 0 || this.f57413g == iB) {
                    b bVar = new b(this);
                    o next = bVar.next();
                    b bVar2 = new b(cVar);
                    o next2 = bVar2.next();
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        int length = next.f57402b.length - i11;
                        int length2 = next2.f57402b.length - i12;
                        int iMin = Math.min(length, length2);
                        if (!(i11 == 0 ? next.H(next2, i12, iMin) : next2.H(next, i11, iMin))) {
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

    @Override // p109ej.c
    public final void g(int i10, int i11, int i12, byte[] bArr) {
        int i13 = i10 + i12;
        p109ej.c cVar = this.f57409c;
        int i14 = this.f57411e;
        if (i13 <= i14) {
            cVar.g(i10, i11, i12, bArr);
            return;
        }
        p109ej.c cVar2 = this.f57410d;
        if (i10 >= i14) {
            cVar2.g(i10 - i14, i11, i12, bArr);
            return;
        }
        int i15 = i14 - i10;
        cVar.g(i10, i11, i15, bArr);
        cVar2.g(0, i11 + i15, i12 - i15, bArr);
    }

    public final int hashCode() {
        int iY = this.f57413g;
        if (iY == 0) {
            int i10 = this.f57408b;
            iY = y(i10, 0, i10);
            if (iY == 0) {
                iY = 1;
            }
            this.f57413g = iY;
        }
        return iY;
    }

    @Override // p109ej.c, java.lang.Iterable
    public final Iterator<Byte> iterator() {
        return new c(this);
    }

    @Override // p109ej.c
    public final int n() {
        return this.f57412f;
    }

    @Override // p109ej.c
    public final boolean q() {
        return this.f57408b >= f57407h[this.f57412f];
    }

    @Override // p109ej.c
    public final boolean r() {
        int iA = this.f57409c.A(0, 0, this.f57411e);
        p109ej.c cVar = this.f57410d;
        return cVar.A(iA, 0, cVar.size()) == 0;
    }

    @Override // p109ej.c
    /* JADX INFO: renamed from: s */
    public final ej.c.a iterator() {
        return new c(this);
    }

    @Override // p109ej.c
    public final int size() {
        return this.f57408b;
    }

    @Override // p109ej.c
    public final int y(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        p109ej.c cVar = this.f57409c;
        int i14 = this.f57411e;
        if (i13 <= i14) {
            return cVar.y(i10, i11, i12);
        }
        p109ej.c cVar2 = this.f57410d;
        if (i11 >= i14) {
            return cVar2.y(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return cVar2.y(cVar.y(i10, i11, i15), 0, i12 - i15);
    }
}
