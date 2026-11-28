package p437V;

import java.util.List;
import p292Nj.C4101g;
import p295O1.C4296j;
import p295O1.EnumC4300n;
import p356R.C4907d;
import p457W.C7276A;
import p457W.C7350s;
import p457W.C7362y;
import p457W.InterfaceC7312Y;
import p498Y0.C7880e;
import p757m1.AbstractC20556y0;

/* JADX INFO: renamed from: V.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6908I implements InterfaceC6942n, InterfaceC7312Y {

    /* JADX INFO: renamed from: a */
    public final int f23301a;

    /* JADX INFO: renamed from: b */
    public final Object f23302b;

    /* JADX INFO: renamed from: c */
    public final boolean f23303c;

    /* JADX INFO: renamed from: d */
    public final int f23304d;

    /* JADX INFO: renamed from: e */
    public final EnumC4300n f23305e;

    /* JADX INFO: renamed from: f */
    public final int f23306f;

    /* JADX INFO: renamed from: g */
    public final int f23307g;

    /* JADX INFO: renamed from: h */
    public final List<AbstractC20556y0> f23308h;

    /* JADX INFO: renamed from: i */
    public final long f23309i;

    /* JADX INFO: renamed from: j */
    public final Object f23310j;

    /* JADX INFO: renamed from: k */
    public final C7276A<C6908I> f23311k;

    /* JADX INFO: renamed from: l */
    public final long f23312l;

    /* JADX INFO: renamed from: m */
    public final int f23313m;

    /* JADX INFO: renamed from: n */
    public final int f23314n;

    /* JADX INFO: renamed from: o */
    public final int f23315o;

    /* JADX INFO: renamed from: p */
    public final int f23316p;

    /* JADX INFO: renamed from: q */
    public int f23317q;

    /* JADX INFO: renamed from: r */
    public int f23318r;

    /* JADX INFO: renamed from: s */
    public int f23319s;

    /* JADX INFO: renamed from: t */
    public final long f23320t;

    /* JADX INFO: renamed from: u */
    public long f23321u;

    /* JADX INFO: renamed from: v */
    public int f23322v;

    /* JADX INFO: renamed from: w */
    public int f23323w;

    /* JADX INFO: renamed from: x */
    public boolean f23324x;

    public C6908I() {
        throw null;
    }

    public C6908I(int i10, Object obj, int i11, int i12, EnumC4300n enumC4300n, int i13, int i14, List list, long j10, Object obj2, C7276A c7276a, long j11, int i15, int i16) {
        this.f23301a = i10;
        this.f23302b = obj;
        this.f23303c = true;
        this.f23304d = i11;
        this.f23305e = enumC4300n;
        this.f23306f = i13;
        this.f23307g = i14;
        this.f23308h = list;
        this.f23309i = j10;
        this.f23310j = obj2;
        this.f23311k = c7276a;
        this.f23312l = j11;
        this.f23313m = i15;
        this.f23314n = i16;
        this.f23317q = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i17 = 0; i17 < size; i17++) {
            AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) list.get(i17);
            iMax = Math.max(iMax, this.f23303c ? abstractC20556y0.f66671b : abstractC20556y0.f66670a);
        }
        this.f23315o = iMax;
        int i18 = i12 + iMax;
        this.f23316p = i18 >= 0 ? i18 : 0;
        this.f23320t = this.f23303c ? (((long) iMax) & 4294967295L) | (((long) this.f23304d) << 32) : (((long) this.f23304d) & 4294967295L) | (((long) iMax) << 32);
        this.f23321u = 0L;
        this.f23322v = -1;
        this.f23323w = -1;
    }

    @Override // p437V.InterfaceC6942n
    /* JADX INFO: renamed from: a */
    public final long mo9291a() {
        return this.f23320t;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: b */
    public final int mo8728b() {
        return this.f23308h.size();
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: c */
    public final long mo8729c() {
        return this.f23312l;
    }

    @Override // p437V.InterfaceC6942n
    /* JADX INFO: renamed from: d */
    public final long mo9292d() {
        return this.f23321u;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: e */
    public final int mo8731e() {
        return this.f23314n;
    }

    @Override // p437V.InterfaceC6942n
    /* JADX INFO: renamed from: f */
    public final int mo9293f() {
        return this.f23322v;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: g */
    public final boolean mo8733g() {
        return this.f23303c;
    }

    @Override // p437V.InterfaceC6942n, p457W.InterfaceC7312Y
    public final int getIndex() {
        return this.f23301a;
    }

    @Override // p437V.InterfaceC6942n, p457W.InterfaceC7312Y
    public final Object getKey() {
        return this.f23302b;
    }

    @Override // p437V.InterfaceC6942n
    /* JADX INFO: renamed from: h */
    public final int mo9294h() {
        return this.f23323w;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: i */
    public final void mo8735i(int i10, int i11, int i12, int i13) {
        m9297q(i10, i11, i12, i13, -1, -1);
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: j */
    public final int mo8736j() {
        return this.f23316p;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: k */
    public final Object mo8737k(int i10) {
        return this.f23308h.get(i10).mo27064d();
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: l */
    public final void mo8738l() {
        this.f23324x = true;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: m */
    public final long mo8739m(int i10) {
        return this.f23321u;
    }

    @Override // p457W.InterfaceC7312Y
    /* JADX INFO: renamed from: n */
    public final int mo8740n() {
        return this.f23313m;
    }

    /* JADX INFO: renamed from: o */
    public final int m9295o(long j10) {
        return (int) (this.f23303c ? j10 & 4294967295L : j10 >> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final void m9296p(AbstractC20556y0.a aVar, boolean z10) {
        if (this.f23317q == Integer.MIN_VALUE) {
            C4907d.m7139a("position() should be called first");
        }
        List<AbstractC20556y0> list = this.f23308h;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            AbstractC20556y0 abstractC20556y0 = list.get(i10);
            int i11 = this.f23318r;
            boolean z11 = this.f23303c;
            int i12 = i11 - (z11 ? abstractC20556y0.f66671b : abstractC20556y0.f66670a);
            int i13 = this.f23319s;
            long j10 = this.f23321u;
            C7350s c7350sM9729a = this.f23311k.m9729a(i10, this.f23302b);
            C7880e c7880e = null;
            if (c7350sM9729a != null) {
                if (z10) {
                    c7350sM9729a.f24918r = j10;
                } else {
                    long jM6484d = C4296j.m6484d(!C4296j.m6482b(c7350sM9729a.f24918r, C7350s.f24899s) ? c7350sM9729a.f24918r : j10, ((C4296j) c7350sM9729a.f24917q.getValue()).f14583a);
                    if (((m9295o(j10) <= i12 && m9295o(jM6484d) <= i12) || (m9295o(j10) >= i13 && m9295o(jM6484d) >= i13)) && ((Boolean) c7350sM9729a.f24908h.getValue()).booleanValue()) {
                        C4101g.m6221c(c7350sM9729a.f24901a, null, null, new C7362y(c7350sM9729a, null), 3);
                    }
                    j10 = jM6484d;
                }
                c7880e = c7350sM9729a.f24914n;
            } else {
                list = list;
                size = size;
            }
            long jM6484d2 = C4296j.m6484d(j10, this.f23309i);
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

    /* JADX INFO: renamed from: q */
    public final void m9297q(int i10, int i11, int i12, int i13, int i14, int i15) {
        long j10;
        long j11;
        boolean z10 = this.f23303c;
        int i16 = z10 ? i13 : i12;
        this.f23317q = i16;
        if (!z10) {
            i12 = i13;
        }
        if (z10 && this.f23305e == EnumC4300n.Rtl) {
            i11 = (i12 - i11) - this.f23304d;
        }
        if (z10) {
            j10 = ((long) i11) << 32;
            j11 = i10;
        } else {
            j10 = ((long) i10) << 32;
            j11 = i11;
        }
        this.f23321u = (j11 & 4294967295L) | j10;
        this.f23322v = i14;
        this.f23323w = i15;
        this.f23318r = -this.f23306f;
        this.f23319s = i16 + this.f23307g;
    }
}
