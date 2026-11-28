package p477X;

import bi.C10083v;
import bi.C10085x;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p295O1.InterfaceC4289c;
import p314P.InterfaceC4554o;
import p757m1.AbstractC20507a;
import p757m1.InterfaceC20473H0;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: X.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7522J implements InterfaceC7514B, InterfaceC20510b0 {

    /* JADX INFO: renamed from: a */
    public final Object f25516a;

    /* JADX INFO: renamed from: b */
    public final int f25517b;

    /* JADX INFO: renamed from: c */
    public final int f25518c;

    /* JADX INFO: renamed from: d */
    public final int f25519d;

    /* JADX INFO: renamed from: e */
    public final EnumC4150D0 f25520e;

    /* JADX INFO: renamed from: f */
    public final int f25521f;

    /* JADX INFO: renamed from: g */
    public final int f25522g;

    /* JADX INFO: renamed from: h */
    public final int f25523h;

    /* JADX INFO: renamed from: i */
    public final C7549l f25524i;

    /* JADX INFO: renamed from: j */
    public final C7549l f25525j;

    /* JADX INFO: renamed from: k */
    public final float f25526k;

    /* JADX INFO: renamed from: l */
    public final int f25527l;

    /* JADX INFO: renamed from: m */
    public final boolean f25528m;

    /* JADX INFO: renamed from: n */
    public final InterfaceC4554o.a f25529n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 f25530o;

    /* JADX INFO: renamed from: p */
    public final boolean f25531p;

    /* JADX INFO: renamed from: q */
    public final List<C7549l> f25532q;

    /* JADX INFO: renamed from: r */
    public final List<C7549l> f25533r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC4052G f25534s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC4289c f25535t;

    /* JADX INFO: renamed from: u */
    public final long f25536u;

    public C7522J() {
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C7522J(int i10, int i11, int i12, EnumC4150D0 enumC4150D0, int i13, int i14, int i15, InterfaceC4554o.a aVar, InterfaceC20510b0 interfaceC20510b0, InterfaceC4052G interfaceC4052G, InterfaceC4289c interfaceC4289c, long j10) {
        C10085x c10085x = C10085x.f36819a;
        this(c10085x, i10, i11, i12, enumC4150D0, i13, i14, i15, null, null, 0.0f, 0, false, aVar, interfaceC20510b0, false, c10085x, c10085x, interfaceC4052G, interfaceC4289c, j10);
    }

    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: a */
    public final EnumC4150D0 mo9965a() {
        return this.f25520e;
    }

    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: b */
    public final boolean mo9966b() {
        return false;
    }

    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: c */
    public final long mo9967c() {
        InterfaceC20510b0 interfaceC20510b0 = this.f25530o;
        return (((long) interfaceC20510b0.mo8764g()) << 32) | (((long) interfaceC20510b0.mo8763e()) & 4294967295L);
    }

    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: d */
    public final int mo9968d() {
        return -this.f25521f;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: e */
    public final int mo8763e() {
        return this.f25530o.mo8763e();
    }

    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: f */
    public final int mo9969f() {
        return this.f25519d;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: g */
    public final int mo8764g() {
        return this.f25530o.mo8764g();
    }

    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: h */
    public final int mo9970h() {
        return this.f25517b;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<X.l>] */
    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: i */
    public final List<C7549l> mo9971i() {
        return this.f25516a;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: j */
    public final Map<AbstractC20507a, Integer> mo8765j() {
        return this.f25530o.mo8765j();
    }

    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: k */
    public final int mo9972k() {
        return this.f25518c;
    }

    @Override // p477X.InterfaceC7514B
    /* JADX INFO: renamed from: l */
    public final InterfaceC4554o mo9973l() {
        return this.f25529n;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: m */
    public final C7522J m9975m(int i10) {
        int i11;
        int i12 = this.f25517b + this.f25518c;
        if (this.f25531p) {
            return null;
        }
        ?? r10 = this.f25516a;
        if (r10.isEmpty() || this.f25524i == null || (i11 = this.f25527l - i10) < 0 || i11 >= i12) {
            return null;
        }
        float f10 = this.f25526k - (i12 != 0 ? i10 / i12 : 0.0f);
        if (this.f25525j == null || f10 >= 0.5f || f10 <= -0.5f) {
            return null;
        }
        C7549l c7549l = (C7549l) C10083v.m14446b0(r10);
        C7549l c7549l2 = (C7549l) C10083v.m14456l0(r10);
        int i13 = this.f25522g;
        int i14 = this.f25521f;
        if (i10 < 0) {
            if (Math.min((c7549l.f25666k + i12) - i14, (c7549l2.f25666k + i12) - i13) <= (-i10)) {
                return null;
            }
        } else if (Math.min(i14 - c7549l.f25666k, i13 - c7549l2.f25666k) <= i10) {
            return null;
        }
        int size = ((Collection) r10).size();
        for (int i15 = 0; i15 < size; i15++) {
            ((C7549l) r10.get(i15)).m9998b(i10);
        }
        List<C7549l> list = this.f25532q;
        int size2 = list.size();
        for (int i16 = 0; i16 < size2; i16++) {
            list.get(i16).m9998b(i10);
        }
        List<C7549l> list2 = this.f25533r;
        int size3 = list2.size();
        for (int i17 = 0; i17 < size3; i17++) {
            list2.get(i17).m9998b(i10);
        }
        return new C7522J(r10, this.f25517b, this.f25518c, this.f25519d, this.f25520e, this.f25521f, this.f25522g, this.f25523h, this.f25524i, this.f25525j, f10, i11, this.f25528m || i10 > 0, this.f25529n, this.f25530o, this.f25531p, this.f25532q, this.f25533r, this.f25534s, this.f25535t, this.f25536u);
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: n */
    public final void mo8766n() {
        this.f25530o.mo8766n();
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: o */
    public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
        return this.f25530o.mo8804o();
    }

    public C7522J(List list, int i10, int i11, int i12, EnumC4150D0 enumC4150D0, int i13, int i14, int i15, C7549l c7549l, C7549l c7549l2, float f10, int i16, boolean z10, InterfaceC4554o.a aVar, InterfaceC20510b0 interfaceC20510b0, boolean z11, List list2, List list3, InterfaceC4052G interfaceC4052G, InterfaceC4289c interfaceC4289c, long j10) {
        this.f25516a = list;
        this.f25517b = i10;
        this.f25518c = i11;
        this.f25519d = i12;
        this.f25520e = enumC4150D0;
        this.f25521f = i13;
        this.f25522g = i14;
        this.f25523h = i15;
        this.f25524i = c7549l;
        this.f25525j = c7549l2;
        this.f25526k = f10;
        this.f25527l = i16;
        this.f25528m = z10;
        this.f25529n = aVar;
        this.f25530o = interfaceC20510b0;
        this.f25531p = z11;
        this.f25532q = list2;
        this.f25533r = list3;
        this.f25534s = interfaceC4052G;
        this.f25535t = interfaceC4289c;
        this.f25536u = j10;
    }
}
