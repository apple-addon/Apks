package p213k0;

import B0.c;
import J3.C1334e;
import J3.r;
import Nj.C1727u0;
import R.d;
import Re.M;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import p233l0.C5294n;
import p233l0.D0;
import p233l0.E0;
import p507z1.C7015c;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D0 f61729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E0 f61730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C5294n f61731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f61732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public W f61733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c<C7015c.d<C7015c.a>> f61734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Pair<g, W> f61735g;

    public a(b bVar, C5294n c5294n, D0 d10, int i10) {
        c<C7015c.d<C7015c.a>> cVar = null;
        c5294n = (i10 & 2) != 0 ? null : c5294n;
        this.f61729a = (i10 & 8) != 0 ? null : d10;
        E0 e10 = new E0();
        e10.f63031a = bVar;
        e10.f63033c = -1;
        e10.f63034d = -1;
        this.f61730b = e10;
        this.f61731c = c5294n != null ? new C5294n(c5294n) : null;
        this.f61732d = bVar.f61739d;
        this.f61733e = bVar.f61740e;
        List<C7015c.d<C7015c.a>> list = bVar.f61736a;
        List<C7015c.d<C7015c.a>> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            int size = list.size();
            C7015c.d[] dVarArr = new C7015c.d[size];
            for (int i11 = 0; i11 < size; i11++) {
                dVarArr[i11] = list.get(i11);
            }
            cVar = new c<>(size, dVarArr);
        }
        this.f61734f = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    public static b g(a aVar, long j10, W w, int i10) {
        List<C7015c.d<C7015c.a>> list;
        if ((i10 & 1) != 0) {
            j10 = aVar.f61732d;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            w = aVar.f61733e;
        }
        W w10 = w;
        c<C7015c.d<C7015c.a>> cVar = aVar.f61734f;
        if (cVar != null) {
            List<C7015c.d<C7015c.a>> listN = cVar.n();
            if (listN.isEmpty()) {
                list = null;
            } else {
                list = listN;
            }
        } else {
            list = null;
        }
        return new b(aVar.f61730b.toString(), j11, w10, null, list, null, 8);
    }

    public final C5294n a() {
        C5294n c5294n = this.f61731c;
        if (c5294n != null) {
            return c5294n;
        }
        C5294n c5294n2 = new C5294n(null);
        this.f61731c = c5294n2;
        return c5294n2;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c10) {
        E0 e10 = this.f61730b;
        b(e10.length(), e10.length(), 1);
        int length = e10.length();
        int length2 = e10.length();
        String strValueOf = String.valueOf(c10);
        e10.a(length, length2, strValueOf.length(), strValueOf);
        return this;
    }

    public final void b(int i10, int i11, int i12) {
        int i13;
        C5294n c5294nA = a();
        if (i10 != i11 || i12 != 0) {
            int iMin = Math.min(i10, i11);
            int iMax = Math.max(i10, i11);
            int i14 = i12 - (iMax - iMin);
            int i15 = 0;
            C5294n.a aVar = null;
            boolean z10 = false;
            while (true) {
                c<C5294n.a> cVar = c5294nA.f63333a;
                if (i15 >= cVar.f757c) {
                    break;
                }
                C5294n.a aVar2 = cVar.f755a[i15];
                int i16 = aVar2.f63335a;
                if ((iMin > i16 || i16 > iMax) && ((iMin > (i13 = aVar2.f63336b) || i13 > iMax) && ((iMin > i13 || i16 > iMin) && (iMax > i13 || i16 > iMax)))) {
                    if (i16 > iMax && !z10) {
                        c5294nA.a(aVar, iMin, iMax, i14);
                        z10 = true;
                    }
                    if (z10) {
                        aVar2.f63335a += i14;
                        aVar2.f63336b += i14;
                    }
                    c5294nA.f63334b.e(aVar2);
                } else if (aVar == null) {
                    aVar = aVar2;
                } else {
                    aVar.f63336b = aVar2.f63336b;
                    aVar.f63338d = aVar2.f63338d;
                }
                i15++;
            }
            if (!z10) {
                c5294nA.a(aVar, iMin, iMax, i14);
            }
            c<C5294n.a> cVar2 = c5294nA.f63333a;
            c5294nA.f63333a = c5294nA.f63334b;
            c5294nA.f63334b = cVar2;
            cVar2.o();
        }
        D0 d10 = this.f61729a;
        if (d10 != null) {
            d10.c(i10, i11, i12);
        }
        this.f61732d = M.b(i10, i11, this.f61732d, i12);
    }

    public final void c(int i10, int i11, CharSequence charSequence) {
        int length = charSequence.length();
        if (i10 > i11) {
            d.a("Expected start=" + i10 + " <= end=" + i11);
        }
        if (length < 0) {
            d.a("Expected textStart=0 <= textEnd=" + length);
        }
        b(i10, i11, length);
        this.f61730b.a(i10, i11, length, charSequence);
        e(null);
        this.f61735g = null;
    }

    public final void d(ArrayList arrayList, int i10, int i11) {
        E0 e10 = this.f61730b;
        if (i10 < 0 || i10 > e10.length()) {
            StringBuilder sbC = C1334e.c(i10, "start (", ") offset is outside of text region ");
            sbC.append(e10.length());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        if (i11 < 0 || i11 > e10.length()) {
            StringBuilder sbC2 = C1334e.c(i11, "end (", ") offset is outside of text region ");
            sbC2.append(e10.length());
            throw new IndexOutOfBoundsException(sbC2.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(r.d(i10, i11, "Do not set reversed or empty range: ", " > "));
        }
        e(new W(C1727u0.d(i10, i11)));
        c<C7015c.d<C7015c.a>> cVar = this.f61734f;
        if (cVar != null) {
            cVar.o();
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (this.f61734f == null) {
            this.f61734f = new c<>(0, new C7015c.d[16]);
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            C7015c.d dVar = (C7015c.d) arrayList.get(i12);
            c<C7015c.d<C7015c.a>> cVar2 = this.f61734f;
            if (cVar2 != null) {
                cVar2.e(C7015c.d.a(dVar, null, dVar.f86358b + i10, dVar.f86359c + i10, 9));
            }
        }
    }

    public final void e(W w) {
        if (w != null && !W.d(w.f86329a)) {
            this.f61733e = w;
            return;
        }
        this.f61733e = null;
        c<C7015c.d<C7015c.a>> cVar = this.f61734f;
        if (cVar != null) {
            cVar.o();
        }
    }

    public final void f(long j10) {
        long jD = C1727u0.d(0, this.f61730b.length());
        if (!W.a(jD, j10)) {
            d.a("Expected " + ((Object) W.i(j10)) + " to be in " + ((Object) W.i(jD)));
        }
        this.f61732d = j10;
        this.f61735g = null;
    }

    public final String toString() {
        return this.f61730b.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence != null) {
            E0 e10 = this.f61730b;
            b(e10.length(), e10.length(), charSequence.length());
            e10.a(e10.length(), e10.length(), charSequence.length(), charSequence);
        }
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i10, int i11) {
        if (charSequence != null) {
            E0 e10 = this.f61730b;
            b(e10.length(), e10.length(), i11 - i10);
            int length = e10.length();
            int length2 = e10.length();
            CharSequence charSequenceSubSequence = charSequence.subSequence(i10, i11);
            e10.a(length, length2, charSequenceSubSequence.length(), charSequenceSubSequence);
        }
        return this;
    }
}
