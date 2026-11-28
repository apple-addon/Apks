package p418U;

import ai.C8531h;
import java.util.List;
import p292Nj.C4101g;
import p294O0.C4276e;
import p295O1.C4296j;
import p295O1.EnumC4300n;
import p356R.C4907d;
import p457W.C7276A;
import p457W.C7350s;
import p457W.C7362y;
import p457W.InterfaceC7312Y;
import p498Y0.C7880e;
import p757m1.AbstractC20556y0;

/* JADX INFO: renamed from: U.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6498A implements InterfaceC6526l, InterfaceC7312Y {

    /* JADX INFO: renamed from: a */
    public final int f21827a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC20556y0> f21828b;

    /* JADX INFO: renamed from: c */
    public final boolean f21829c;

    /* JADX INFO: renamed from: d */
    public final C4276e.a f21830d;

    /* JADX INFO: renamed from: e */
    public final C4276e.b f21831e;

    /* JADX INFO: renamed from: f */
    public final EnumC4300n f21832f;

    /* JADX INFO: renamed from: g */
    public final int f21833g;

    /* JADX INFO: renamed from: h */
    public final int f21834h;

    /* JADX INFO: renamed from: i */
    public final int f21835i;

    /* JADX INFO: renamed from: j */
    public final long f21836j;

    /* JADX INFO: renamed from: k */
    public final Object f21837k;

    /* JADX INFO: renamed from: l */
    public final Object f21838l;

    /* JADX INFO: renamed from: m */
    public final C7276A<C6498A> f21839m;

    /* JADX INFO: renamed from: n */
    public final long f21840n;

    /* JADX INFO: renamed from: o */
    public int f21841o;

    /* JADX INFO: renamed from: p */
    public final int f21842p;

    /* JADX INFO: renamed from: q */
    public final int f21843q;

    /* JADX INFO: renamed from: r */
    public final int f21844r;

    /* JADX INFO: renamed from: s */
    public final int f21845s;

    /* JADX INFO: renamed from: t */
    public boolean f21846t;

    /* JADX INFO: renamed from: u */
    public int f21847u;

    /* JADX INFO: renamed from: v */
    public int f21848v;

    /* JADX INFO: renamed from: w */
    public int f21849w;

    /* JADX INFO: renamed from: x */
    public final int[] f21850x;

    public C6498A() {
        throw null;
    }

    public C6498A(int i10, List list, boolean z10, C4276e.a aVar, C4276e.b bVar, EnumC4300n enumC4300n, int i11, int i12, int i13, long j10, Object obj, Object obj2, C7276A c7276a, long j11) {
        this.f21827a = i10;
        this.f21828b = list;
        this.f21829c = z10;
        this.f21830d = aVar;
        this.f21831e = bVar;
        this.f21832f = enumC4300n;
        this.f21833g = i11;
        this.f21834h = i12;
        this.f21835i = i13;
        this.f21836j = j10;
        this.f21837k = obj;
        this.f21838l = obj2;
        this.f21839m = c7276a;
        this.f21840n = j11;
        this.f21843q = 1;
        this.f21847u = Integer.MIN_VALUE;
        int size = list.size();
        int i14 = 0;
        int iMax = 0;
        for (int i15 = 0; i15 < size; i15++) {
            AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) list.get(i15);
            boolean z11 = this.f21829c;
            i14 += z11 ? abstractC20556y0.f66671b : abstractC20556y0.f66670a;
            iMax = Math.max(iMax, !z11 ? abstractC20556y0.f66671b : abstractC20556y0.f66670a);
        }
        this.f21842p = i14;
        int i16 = i14 + this.f21835i;
        this.f21844r = i16 >= 0 ? i16 : 0;
        this.f21845s = iMax;
        this.f21850x = new int[this.f21828b.size() * 2];
    }

    @Override // p418U.InterfaceC6526l
    /* JADX INFO: renamed from: a */
    public final int mo8727a() {
        return this.f21841o;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: b */
    public final int mo8728b() {
        return this.f21828b.size();
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: c */
    public final long mo8729c() {
        return this.f21840n;
    }

    /* JADX INFO: renamed from: d */
    public final int m8730d(long j10) {
        return (int) (this.f21829c ? j10 & 4294967295L : j10 >> 32);
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: e */
    public final int mo8731e() {
        return this.f21843q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m8732f(AbstractC20556y0.a aVar, boolean z10) {
        if (this.f21847u == Integer.MIN_VALUE) {
            C4907d.m7139a("position() should be called first");
        }
        List<AbstractC20556y0> list = this.f21828b;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC20556y0 abstractC20556y0 = list.get(i10);
            int i11 = this.f21848v;
            boolean z11 = this.f21829c;
            int i12 = i11 - (z11 ? abstractC20556y0.f66671b : abstractC20556y0.f66670a);
            int i13 = this.f21849w;
            long jMo8739m = mo8739m(i10);
            C7350s c7350sM9729a = this.f21839m.m9729a(i10, this.f21837k);
            C7880e c7880e = null;
            if (c7350sM9729a != null) {
                if (z10) {
                    c7350sM9729a.f24918r = jMo8739m;
                } else {
                    if (!C4296j.m6482b(c7350sM9729a.f24918r, C7350s.f24899s)) {
                        jMo8739m = c7350sM9729a.f24918r;
                    }
                    long jM6484d = C4296j.m6484d(jMo8739m, ((C4296j) c7350sM9729a.f24917q.getValue()).f14583a);
                    if (((m8730d(jMo8739m) <= i12 && m8730d(jM6484d) <= i12) || (m8730d(jMo8739m) >= i13 && m8730d(jM6484d) >= i13)) && ((Boolean) c7350sM9729a.f24908h.getValue()).booleanValue()) {
                        C4101g.m6221c(c7350sM9729a.f24901a, null, null, new C7362y(c7350sM9729a, null), 3);
                    }
                    jMo8739m = jM6484d;
                }
                c7880e = c7350sM9729a.f24914n;
            } else {
                list = list;
                size = size;
            }
            long jM6484d2 = C4296j.m6484d(jMo8739m, this.f21836j);
            if (!z10 && c7350sM9729a != null) {
                c7350sM9729a.f24913m = jM6484d2;
            }
            if (z11) {
                if (c7880e != null) {
                    aVar.getClass();
                    AbstractC20556y0.a.m27085b(aVar, abstractC20556y0);
                    abstractC20556y0.mo27082W(C4296j.m6484d(jM6484d2, abstractC20556y0.f66674e), 0.0f, c7880e);
                } else {
                    AbstractC20556y0.a.m27093q(aVar, abstractC20556y0, jM6484d2);
                }
            } else if (c7880e != null) {
                AbstractC20556y0.a.m27091n(aVar, abstractC20556y0, jM6484d2, c7880e);
            } else {
                AbstractC20556y0.a.m27090m(aVar, abstractC20556y0, jM6484d2);
            }
            i10++;
            list = list;
            size = size;
        }
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: g */
    public final boolean mo8733g() {
        return this.f21829c;
    }

    @Override // p418U.InterfaceC6526l, p457W.InterfaceC7312Y
    public final int getIndex() {
        return this.f21827a;
    }

    @Override // p418U.InterfaceC6526l, p457W.InterfaceC7312Y
    public final Object getKey() {
        return this.f21837k;
    }

    @Override // p418U.InterfaceC6526l
    public final int getSize() {
        return this.f21842p;
    }

    /* JADX INFO: renamed from: h */
    public final void m8734h(int i10, int i11, int i12) {
        int i13;
        this.f21841o = i10;
        boolean z10 = this.f21829c;
        this.f21847u = z10 ? i12 : i11;
        List<AbstractC20556y0> list = this.f21828b;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            AbstractC20556y0 abstractC20556y0 = list.get(i14);
            int i15 = i14 * 2;
            int[] iArr = this.f21850x;
            if (z10) {
                C4276e.a aVar = this.f21830d;
                if (aVar == null) {
                    C4907d.m7140b("null horizontalAlignment when isVertical == true");
                    throw new C8531h();
                }
                iArr[i15] = aVar.mo6429a(abstractC20556y0.f66670a, i11, this.f21832f);
                iArr[i15 + 1] = i10;
                i13 = abstractC20556y0.f66671b;
            } else {
                iArr[i15] = i10;
                int i16 = i15 + 1;
                C4276e.b bVar = this.f21831e;
                if (bVar == null) {
                    C4907d.m7140b("null verticalAlignment when isVertical == false");
                    throw new C8531h();
                }
                iArr[i16] = bVar.mo6430a(abstractC20556y0.f66671b, i12);
                i13 = abstractC20556y0.f66670a;
            }
            i10 += i13;
        }
        this.f21848v = -this.f21833g;
        this.f21849w = this.f21847u + this.f21834h;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: i */
    public final void mo8735i(int i10, int i11, int i12, int i13) {
        m8734h(i10, i12, i13);
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: j */
    public final int mo8736j() {
        return this.f21844r;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: k */
    public final Object mo8737k(int i10) {
        return this.f21828b.get(i10).mo27064d();
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: l */
    public final void mo8738l() {
        this.f21846t = true;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: m */
    public final long mo8739m(int i10) {
        if (i10 == 0 && this.f21828b.size() == 0) {
            if (!this.f21829c) {
                return (((long) this.f21841o) << 32) | (4294967295L & ((long) 0));
            }
            return (((long) this.f21841o) & 4294967295L) | (((long) 0) << 32);
        }
        int i11 = i10 * 2;
        int[] iArr = this.f21850x;
        int i12 = iArr[i11];
        return (((long) iArr[i11 + 1]) & 4294967295L) | (((long) i12) << 32);
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: n */
    public final int mo8740n() {
        return 0;
    }
}
