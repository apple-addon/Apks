package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0299W;
import p048C4.C0558f;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p539a0.C8365h;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.v2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6160v2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m8450a(final String initials, final String str, float f10, InterfaceC4280i.a aVar, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC4280i.a aVar2;
        float f11;
        C19981l.m26525g(initials, "initials");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-129021367);
        int i11 = (c25613qMo31819i.mo31809O(initials) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str) ? 32 : 16);
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 256 : 128;
        }
        int i12 = i11 | 3072;
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            f11 = f10;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iMo6436d1 = C5589f1.m8203n(C3300f.m5179f(aVar3, C8365h.f29043a), f10).mo6436d1(aVar3);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1904490126);
            boolean z10 = (i12 & 112) == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            if (str == null || str.length() == 0 || ((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                aVar2 = aVar3;
                c25613qMo31819i.mo31810P(1090464242);
                int i13 = (i12 & 14) | ((i12 >> 3) & 112);
                f11 = f10;
                C5915N1.m8347b(initials, f11, null, c25613qMo31819i, i13);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1090590877);
                InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar3, 1.0f);
                String strM25649a = EnumC19326a.SPECIFIC_RECTANGLE.m25649a();
                InterfaceC20527k.a.C26251a c26251a = InterfaceC20527k.a.f66630a;
                c25613qMo31819i.mo31810P(-1904472868);
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C0299W(interfaceC25623t0, 1);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                aVar2 = aVar3;
                C5858F0.m8328a(interfaceC4280iM8193d, 1.0f, str, strM25649a, null, c26251a, null, null, 0, null, null, null, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, ((i12 << 3) & 896) | 196662, 0, 4048);
                c25613qMo31819i.m31917Y(false);
                f11 = f10;
            }
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final float f12 = f11;
            final InterfaceC4280i.a aVar5 = aVar2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.u2
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f13 = f12;
                    InterfaceC4280i.a aVar6 = aVar5;
                    C6160v2.m8450a(initials, str, f13, aVar6, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
