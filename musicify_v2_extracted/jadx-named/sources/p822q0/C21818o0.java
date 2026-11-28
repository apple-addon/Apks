package p822q0;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p152H1.C1878n;
import p170I.C2045C;
import p170I.C2047D;
import p170I.C2069O;
import p170I.C2079T0;
import p170I.C2082V;
import p170I.C2118i1;
import p170I.C2128m;
import p170I.C2158w;
import p212K.C3009f1;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p377S.C5589f1;
import p388Sa.C5767D;
import p388Sa.C5768E;
import p438V0.C7017y;
import p478X0.C7573j;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p921w1.C24281v;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21818o0 {

    /* JADX INFO: renamed from: a */
    public static final float f70952a;

    /* JADX INFO: renamed from: b */
    public static final C2158w f70953b;

    static {
        int i10 = C21812l0.f70919a;
        f70952a = 40;
        new C2158w(0.2f, 0.0f, 0.8f, 1.0f);
        new C2158w(0.4f, 0.0f, 1.0f, 1.0f);
        new C2158w(0.0f, 0.0f, 0.65f, 1.0f);
        new C2158w(0.1f, 0.0f, 0.45f, 1.0f);
        f70953b = new C2158w(0.4f, 0.0f, 0.2f, 1.0f);
    }

    /* JADX INFO: renamed from: a */
    public static final void m28498a(final InterfaceC4280i interfaceC4280i, final long j10, final float f10, long j11, int i10, InterfaceC25604n interfaceC25604n, final int i11) {
        C25613q c25613q;
        final long j12;
        final int i12;
        int i13;
        long j13;
        int i14;
        final long j14;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1119119072);
        int i15 = i11 | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | 11264;
        if (c25613qMo31819i.mo31829s(i15 & 1, (i15 & 9363) != 9362)) {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i13 = i15 & (-57345);
                j13 = C7017y.f23611h;
                i14 = 2;
            } else {
                c25613qMo31819i.mo31803I();
                i13 = i15 & (-57345);
                j13 = j11;
                i14 = i10;
            }
            c25613qMo31819i.m31918Z();
            final C7573j c7573j = new C7573j(i14, 0, ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6312A1(f10), 0.0f, 26);
            C2069O c2069oM3469c = C2082V.m3469c(null, c25613qMo31819i, 1);
            C2079T0 c2079t0 = C2118i1.f6834b;
            C2045C c2045c = C2047D.f6662d;
            final C2069O.a aVarM3468b = C2082V.m3468b(c2069oM3469c, 0, 5, c2079t0, C2128m.m3504a(C2128m.m3509f(6660, 0, c2045c, 2), null, 6), null, c25613qMo31819i, 33208, 16);
            final C2069O.a aVarM3467a = C2082V.m3467a(c2069oM3469c, 0.0f, 286.0f, C2128m.m3504a(C2128m.m3509f(1332, 0, c2045c, 2), null, 6), null, c25613qMo31819i, 4536, 8);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C5767D(5);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final C2069O.a aVarM3467a2 = C2082V.m3467a(c2069oM3469c, 0.0f, 290.0f, C2128m.m3504a(C2128m.m3505b((InterfaceC21233l) objMo31795A), null, 6), null, c25613qMo31819i, 4536, 8);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C5768E(6);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final C2069O.a aVarM3467a3 = C2082V.m3467a(c2069oM3469c, 0.0f, 290.0f, C2128m.m3504a(C2128m.m3505b((InterfaceC21233l) objMo31795A2), null, 6), null, c25613qMo31819i, 4536, 8);
            c25613q = c25613qMo31819i;
            boolean z10 = true;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(C24281v.m30493b(interfaceC4280i, true, new C3009f1(0)), f70952a);
            boolean zMo31797C = c25613q.mo31797C(c7573j) | c25613q.mo31809O(aVarM3468b) | c25613q.mo31809O(aVarM3467a2) | c25613q.mo31809O(aVarM3467a3) | c25613q.mo31809O(aVarM3467a);
            if ((((i13 & 112) ^ 48) <= 32 || !c25613q.mo31816f(j10)) && (i13 & 48) != 32) {
                z10 = false;
            }
            boolean z11 = zMo31797C | z10;
            Object objMo31795A3 = c25613q.mo31795A();
            if (z11 || objMo31795A3 == c26305a) {
                j14 = j13;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: q0.m0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        float f11;
                        InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                        C7573j c7573j2 = c7573j;
                        C21818o0.m28499b(interfaceC7568e, 0.0f, 360.0f, j14, c7573j2);
                        float fIntValue = (((Number) aVarM3468b.f6710d.getValue()).intValue() * 216.0f) % 360.0f;
                        float fFloatValue = ((Number) aVarM3467a2.f6710d.getValue()).floatValue();
                        C2069O.a aVar = aVarM3467a3;
                        float fAbs = Math.abs(fFloatValue - ((Number) aVar.f6710d.getValue()).floatValue());
                        float fFloatValue2 = ((Number) aVar.f6710d.getValue()).floatValue() + ((Number) aVarM3467a.f6710d.getValue()).floatValue() + (fIntValue - 90.0f);
                        if (c7573j2.f25728c == 0) {
                            f11 = 0.0f;
                        } else {
                            f11 = ((f10 / (C21818o0.f70952a / 2)) * 57.29578f) / 2.0f;
                        }
                        C21818o0.m28499b(interfaceC7568e, fFloatValue2 + f11, Math.max(fAbs, 0.1f), j10, c7573j2);
                        return Unit.f64582a;
                    }
                };
                c25613q.mo31830t(interfaceC21233l);
                objMo31795A3 = interfaceC21233l;
            } else {
                j14 = j13;
            }
            C1878n.m3120c(interfaceC4280iM8203n, (InterfaceC21233l) objMo31795A3, c25613q, 0);
            j12 = j14;
            i12 = i14;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            j12 = j11;
            i12 = i10;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, f10, j12, i12, i11) { // from class: q0.n0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f70935b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f70936c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ long f70937d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f70938e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(391);
                    long j15 = this.f70937d;
                    int i16 = this.f70938e;
                    C21818o0.m28498a(this.f70934a, this.f70935b, this.f70936c, j15, i16, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m28499b(InterfaceC7568e interfaceC7568e, float f10, float f11, long j10, C7573j c7573j) {
        float f12 = 2;
        float f13 = c7573j.f25726a / f12;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)) - (f12 * f13);
        InterfaceC7568e.m10049w1(interfaceC7568e, j10, f10, f11, false, (((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (Float.floatToRawIntBits(f13) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, c7573j, 0, 832);
    }
}
