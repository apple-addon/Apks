package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p377S.C5559T0;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23871B;
import p920w0.C23878C;
import p920w0.C23899F;
import p920w0.C23941L;
import p920w0.C24074d4;
import p920w0.C24158o0;
import p920w0.C24173q0;
import p963y0.C25252h;
import p963y0.C25265u;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6089l1 {
    /* JADX INFO: renamed from: a */
    public static final void m8427a(final boolean z10, final long j10, final InterfaceC21222a onClick, InterfaceC4280i.a aVar, boolean z11, final C5559T0 c5559t0, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z12;
        InterfaceC4280i.a aVar2;
        InterfaceC6991f0 interfaceC6991f0M30368b;
        C23871B c23871bM30273d;
        C23899F c23899fM30271b;
        final InterfaceC4280i.a aVar3;
        final boolean z13;
        C23871B c23871b;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1786441642);
        int i11 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | (c25613qMo31819i.mo31797C(onClick) ? 256 : 128) | 224256 | (c25613qMo31819i.mo31809O(c5559t0) ? 1048576 : 524288) | 12582912;
        if ((38347923 & i11) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar3 = aVar;
            z13 = z11;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                z12 = true;
                aVar2 = InterfaceC4280i.a.f14547a;
            } else {
                c25613qMo31819i.mo31803I();
                aVar2 = aVar;
                z12 = z11;
            }
            c25613qMo31819i.m31918Z();
            if (z10) {
                c25613qMo31819i.mo31810P(186925163);
                C5559T0 c5559t1 = C23878C.f79777a;
                interfaceC6991f0M30368b = C24074d4.m30368b(C25252h.f86420b, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(186985334);
                C5559T0 c5559t2 = C23878C.f79777a;
                interfaceC6991f0M30368b = C24074d4.m30368b(C25252h.f86420b, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            InterfaceC6991f0 interfaceC6991f0 = interfaceC6991f0M30368b;
            if (z10) {
                c25613qMo31819i.mo31810P(187065469);
                C24158o0 c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                C23871B c23871b2 = c24158o0.f81315X;
                if (c23871b2 == null) {
                    C23871B c23871b3 = new C23871B(C24173q0.m30425d(c24158o0, C25265u.f86621a), C24173q0.m30425d(c24158o0, C25265u.f86627g), C7017y.m9469b(C24173q0.m30425d(c24158o0, C25265u.f86623c), 0.12f), C7017y.m9469b(C24173q0.m30425d(c24158o0, C25265u.f86624d), 0.38f));
                    c24158o0.f81315X = c23871b3;
                    c23871b = c23871b3;
                } else {
                    c23871b = c23871b2;
                }
                c23871bM30273d = C23871B.m30261b(c23871b, j10, 0L, 14);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(187170249);
                c23871bM30273d = C23878C.m30273d((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a));
                c25613qMo31819i.m31917Y(false);
            }
            C23871B c23871b4 = c23871bM30273d;
            if (z10) {
                c25613qMo31819i.mo31810P(187264799);
                c23899fM30271b = new C23899F(C25265u.f86622b, C25265u.f86628h, C25265u.f86625e, C25265u.f86626f, 0);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(187336874);
                c23899fM30271b = C23878C.m30271b(0.0f, 31);
                c25613qMo31819i.m31917Y(false);
            }
            int i12 = ((i11 << 3) & 29360128) | ((i11 >> 6) & 1022) | 1572864 | 905969664;
            InterfaceC4280i.a aVar4 = aVar2;
            boolean z14 = z12;
            C23941L.m30292a(onClick, aVar4, z14, interfaceC6991f0, c23871b4, c23899fM30271b, null, c5559t0, null, c1852h, c25613qMo31819i, i12, 0);
            aVar3 = aVar4;
            z13 = z14;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, j10, onClick, aVar3, z13, c5559t0, c1852h, i10) { // from class: Sb.k1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f20534a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20535b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f20536c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4280i.a f20537d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f20538e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C5559T0 f20539f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1852h f20540g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(100663297);
                    C1852h c1852h2 = this.f20540g;
                    C6089l1.m8427a(this.f20534a, this.f20535b, this.f20536c, this.f20537d, this.f20538e, this.f20539f, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
