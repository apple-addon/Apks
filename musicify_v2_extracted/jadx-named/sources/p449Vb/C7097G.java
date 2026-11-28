package p449Vb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p114F5.C1288j;
import p212K.C2980U;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p568bc.C9916a;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23880C1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7097G {
    /* JADX INFO: renamed from: a */
    public static final void m9619a(InterfaceC4280i.a aVar, final String str, final boolean z10, final InterfaceC21222a onLinkClicked, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z11;
        final InterfaceC4280i.a aVar2;
        C19981l.m26525g(onLinkClicked, "onLinkClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(981480772);
        int i11 = i10 | 6 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31813c(z10) ? 256 : 128) | (c25613qMo31819i.mo31797C(onLinkClicked) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8194e(aVar3, 1.0f), C7099H.f24069a, 0.0f, 2);
            c25613qMo31819i.mo31810P(706433558);
            boolean z12 = (i11 & 7168) == 2048;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1288j(onLinkClicked, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8197h, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(2125295037);
            if (z10) {
                z11 = true;
                C23880C1.m30274a(null, C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36169I, c25613qMo31819i, 0, 1);
            } else {
                z11 = true;
            }
            c25613qMo31819i.m31917Y(false);
            float f10 = C7099H.f24070b;
            C23995S5.m30325b(str, C5550O0.m8152j(aVar3, 0.0f, f10, C7099H.f24071c, f10, 1), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), c25613qMo31819i, (i11 >> 3) & 14, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(z11);
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, z10, onLinkClicked, i10) { // from class: Vb.F

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f24065b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f24066c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f24067d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str2 = this.f24065b;
                    boolean z13 = this.f24066c;
                    InterfaceC21222a interfaceC21222a = this.f24067d;
                    C7097G.m9619a(this.f24064a, str2, z13, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
