package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.C5605l;
import p438V0.C6981a0;
import p438V0.C7017y;
import p539a0.C8365h;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p921w1.C24249H;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6087l {
    /* JADX INFO: renamed from: a */
    public static final void m8426a(final String text, final InterfaceC21222a onClick, InterfaceC4280i.a aVar, boolean z10, final long j10, C25665X c25665x, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        int i12;
        InterfaceC4280i.a aVar2;
        C25665X c25665xM24823d;
        final boolean z11;
        C25613q c25613q;
        final C25665X c25665x2;
        final InterfaceC4280i.a aVar3;
        final boolean z12;
        C19981l.m26525g(text, "text");
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(270440586);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31809O(text) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(onClick) ? 32 : 16;
        }
        int i13 = i11 | 28032;
        if ((i10 & 196608) == 0) {
            i13 |= c25613qMo31819i.mo31816f(j10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= 524288;
        }
        if ((599187 & i13) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar3 = aVar;
            z12 = z10;
            c25613q = c25613qMo31819i;
            c25665x2 = c25665x;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i12 = i13 & (-3670017);
                aVar2 = InterfaceC4280i.a.f14547a;
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i);
                z11 = true;
            } else {
                c25613qMo31819i.mo31803I();
                i12 = i13 & (-3670017);
                aVar2 = aVar;
                z11 = z10;
                c25665xM24823d = c25665x;
            }
            int i14 = i12;
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(-1607433194);
            long jM9469b = C7017y.m9469b(C7017y.f23611h, 0.2f);
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(C3058w.m4886b(C3300f.m5179f(aVar2, C8365h.f29043a), jM9469b, C6981a0.f23513a), z11, null, null, onClick, 14);
            c25613qMo31819i.mo31810P(-1607421739);
            boolean z13 = (i14 & 7168) == 2048;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z13 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.j
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC24253L semantics = (InterfaceC24253L) obj;
                        C19981l.m26525g(semantics, "$this$semantics");
                        if (!z11) {
                            C24249H.m30461a(semantics);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8191b(C24281v.m30493b(interfaceC4280iM4801c, false, (InterfaceC21233l) objMo31795A), 0.0f, C6094m.f20570a, 1), C6094m.f20571b, C6094m.f20572c);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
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
            C23995S5.m30325b(text, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c25665xM24823d, c25613qMo31819i, (i14 & 14) | ((i14 >> 9) & 896), 24576, 114682);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
            c25665x2 = c25665xM24823d;
            aVar3 = aVar2;
            z12 = z11;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.k
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j11 = j10;
                    C25665X c25665x3 = c25665x2;
                    C6087l.m8426a(text, onClick, aVar3, z12, j11, c25665x3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
