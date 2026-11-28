package p437V;

import bi.C10083v;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p210Ji.C2933e;
import p292Nj.InterfaceC4052G;
import p293O.EnumC4150D0;
import p295O1.C4287a;
import p295O1.InterfaceC4289c;
import p457W.C7350s;
import p757m1.AbstractC20507a;
import p757m1.InterfaceC20473H0;
import p757m1.InterfaceC20510b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: V.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6907H implements InterfaceC6904E, InterfaceC20510b0 {

    /* JADX INFO: renamed from: a */
    public final C6909J f23282a;

    /* JADX INFO: renamed from: b */
    public final int f23283b;

    /* JADX INFO: renamed from: c */
    public final boolean f23284c;

    /* JADX INFO: renamed from: d */
    public final float f23285d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20510b0 f23286e;

    /* JADX INFO: renamed from: f */
    public final float f23287f;

    /* JADX INFO: renamed from: g */
    public final boolean f23288g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC4052G f23289h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC4289c f23290i;

    /* JADX INFO: renamed from: j */
    public final int f23291j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC21233l<Integer, List<Pair<Integer, C4287a>>> f23292k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC21233l<Integer, Integer> f23293l;

    /* JADX INFO: renamed from: m */
    public final Object f23294m;

    /* JADX INFO: renamed from: n */
    public final int f23295n;

    /* JADX INFO: renamed from: o */
    public final int f23296o;

    /* JADX INFO: renamed from: p */
    public final int f23297p;

    /* JADX INFO: renamed from: q */
    public final EnumC4150D0 f23298q;

    /* JADX INFO: renamed from: r */
    public final int f23299r;

    /* JADX INFO: renamed from: s */
    public final int f23300s;

    public C6907H(C6909J c6909j, int i10, boolean z10, float f10, InterfaceC20510b0 interfaceC20510b0, float f11, boolean z11, InterfaceC4052G interfaceC4052G, InterfaceC4289c interfaceC4289c, int i11, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, List list, int i12, int i13, int i14, EnumC4150D0 enumC4150D0, int i15, int i16) {
        this.f23282a = c6909j;
        this.f23283b = i10;
        this.f23284c = z10;
        this.f23285d = f10;
        this.f23286e = interfaceC20510b0;
        this.f23287f = f11;
        this.f23288g = z11;
        this.f23289h = interfaceC4052G;
        this.f23290i = interfaceC4289c;
        this.f23291j = i11;
        this.f23292k = interfaceC21233l;
        this.f23293l = interfaceC21233l2;
        this.f23294m = list;
        this.f23295n = i12;
        this.f23296o = i13;
        this.f23297p = i14;
        this.f23298q = enumC4150D0;
        this.f23299r = i15;
        this.f23300s = i16;
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: a */
    public final EnumC4150D0 mo9280a() {
        return this.f23298q;
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: b */
    public final boolean mo9281b() {
        return false;
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: c */
    public final long mo9282c() {
        InterfaceC20510b0 interfaceC20510b0 = this.f23286e;
        return (((long) interfaceC20510b0.mo8764g()) << 32) | (((long) interfaceC20510b0.mo8763e()) & 4294967295L);
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: d */
    public final int mo9283d() {
        return -this.f23295n;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: e */
    public final int mo8763e() {
        return this.f23286e.mo8763e();
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: f */
    public final int mo9284f() {
        return this.f23299r;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: g */
    public final int mo8764g() {
        return this.f23286e.mo8764g();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List<V.I>] */
    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: h */
    public final List<C6908I> mo9285h() {
        return this.f23294m;
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: i */
    public final int mo9286i() {
        return this.f23296o;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: j */
    public final Map<AbstractC20507a, Integer> mo8765j() {
        return this.f23286e.mo8765j();
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: k */
    public final int mo9287k() {
        return this.f23297p;
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: l */
    public final int mo9288l() {
        return this.f23300s;
    }

    @Override // p437V.InterfaceC6904E
    /* JADX INFO: renamed from: m */
    public final int mo9289m() {
        return this.f23295n;
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: n */
    public final void mo8766n() {
        this.f23286e.mo8766n();
    }

    @Override // p757m1.InterfaceC20510b0
    /* JADX INFO: renamed from: o */
    public final InterfaceC21233l<InterfaceC20473H0, Unit> mo8804o() {
        return this.f23286e.mo8804o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX INFO: renamed from: p */
    public final C6907H m9290p(int i10, boolean z10) {
        C6909J c6909j;
        int i11;
        ?? r14;
        int i12;
        if (this.f23288g) {
            return null;
        }
        ?? r10 = this.f23294m;
        if (r10.isEmpty() || (c6909j = this.f23282a) == null || (i11 = this.f23283b - i10) < 0 || i11 >= c6909j.f23331g) {
            return null;
        }
        C6908I c6908i = (C6908I) C10083v.m14446b0(r10);
        C6908I c6908i2 = (C6908I) C10083v.m14456l0(r10);
        if (c6908i.f23324x || c6908i2.f23324x) {
            return null;
        }
        int i13 = this.f23296o;
        int i14 = this.f23295n;
        EnumC4150D0 enumC4150D0 = this.f23298q;
        if (i10 < 0) {
            if (Math.min((C2933e.m4760f(c6908i, enumC4150D0) + c6908i.f23316p) - i14, (C2933e.m4760f(c6908i2, enumC4150D0) + c6908i2.f23316p) - i13) <= (-i10)) {
                return null;
            }
        } else if (Math.min(i14 - C2933e.m4760f(c6908i, enumC4150D0), i13 - C2933e.m4760f(c6908i2, enumC4150D0)) <= i10) {
            return null;
        }
        int size = ((Collection) r10).size();
        int i15 = 0;
        ?? r11 = r10;
        while (i15 < size) {
            C6908I c6908i3 = (C6908I) r11.get(i15);
            if (c6908i3.f23324x) {
                r14 = r11;
                i12 = size;
            } else {
                long j10 = c6908i3.f23321u;
                boolean z11 = c6908i3.f23303c;
                long j11 = 4294967295L;
                c6908i3.f23321u = (((long) (z11 ? (int) (j10 >> 32) : ((int) (j10 >> 32)) + i10)) << 32) | (((long) (z11 ? ((int) (j10 & 4294967295L)) + i10 : (int) (j10 & 4294967295L))) & 4294967295L);
                if (z10) {
                    int size2 = c6908i3.f23308h.size();
                    int i16 = 0;
                    r11 = r11;
                    while (i16 < size2) {
                        C7350s c7350sM9729a = c6908i3.f23311k.m9729a(i16, c6908i3.f23302b);
                        if (c7350sM9729a != null) {
                            long j12 = c7350sM9729a.f24912l;
                            c7350sM9729a.f24912l = (((long) (z11 ? ((int) (j12 & j11)) + i10 : (int) (j12 & j11))) & j11) | (((long) (z11 ? (int) (j12 >> 32) : ((int) (j12 >> 32)) + i10)) << 32);
                        } else {
                            j11 = j11;
                        }
                        i16++;
                        r11 = r11;
                        j11 = j11;
                        size = size;
                    }
                }
                r14 = r11;
                i12 = size;
            }
            i15++;
            i11 = i11;
            r11 = r14;
            size = i12;
        }
        return new C6907H(this.f23282a, i11, this.f23284c || i10 > 0, i10, this.f23286e, this.f23287f, this.f23288g, this.f23289h, this.f23290i, this.f23291j, this.f23292k, this.f23293l, r11, this.f23295n, this.f23296o, this.f23297p, this.f23298q, this.f23299r, this.f23300s);
    }
}
