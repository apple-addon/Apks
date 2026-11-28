package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23915H1;
import p920w0.C23922I1;
import p920w0.C23957N1;
import p920w0.C24158o0;
import p920w0.C24173q0;
import p963y0.C25266v;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6075j1 {
    /* JADX INFO: renamed from: a */
    public static final void m8425a(final boolean z10, final long j10, final InterfaceC21222a onClick, InterfaceC4280i.a aVar, boolean z11, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        C23915H1 c23915h1M30287a;
        final boolean z12;
        C25613q c25613q;
        final InterfaceC4280i.a aVar2;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-729977701);
        int i11 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | (c25613qMo31819i.mo31797C(onClick) ? 256 : 128) | 27648;
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            c25613q = c25613qMo31819i;
            z12 = z11;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (z10) {
                c25613qMo31819i.mo31810P(-1673783332);
                C24158o0 c24158o0 = (C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a);
                C23915H1 c23915h1 = c24158o0.f81331g0;
                if (c23915h1 == null) {
                    c23915h1 = new C23915H1(C24173q0.m30425d(c24158o0, C25266v.f86629a), C24173q0.m30425d(c24158o0, C25266v.f86634f), C7017y.m9469b(C24173q0.m30425d(c24158o0, C25266v.f86630b), C25266v.f86631c), C7017y.m9469b(C24173q0.m30425d(c24158o0, C25266v.f86632d), C25266v.f86633e));
                    c24158o0.f81331g0 = c23915h1;
                }
                c23915h1M30287a = C23915H1.m30286a(c23915h1, j10, 0L, 0L, 14);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-1673670740);
                c23915h1M30287a = C23922I1.m30287a(c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            C23957N1.m30299a(onClick, null, c23915h1M30287a, c1852h, c25613qMo31819i, ((i11 >> 6) & 1022) | 1572864);
            z12 = true;
            c25613q = c25613qMo31819i;
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, j10, onClick, aVar2, z12, c1852h, i10) { // from class: Sb.i1

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f20462a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20463b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f20464c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC4280i.a f20465d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f20466e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C1852h f20467f;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(196609);
                    C1852h c1852h2 = this.f20467f;
                    C6075j1.m8425a(this.f20462a, this.f20463b, this.f20464c, this.f20465d, this.f20466e, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
