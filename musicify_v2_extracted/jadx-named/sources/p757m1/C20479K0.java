package p757m1;

import bh.C10039a;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20479K0 {

    /* JADX INFO: renamed from: a */
    public static final a f66493a = new a();

    /* JADX INFO: renamed from: b */
    public static final Object f66494b = new Object();

    /* JADX INFO: renamed from: m1.K0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final String toString() {
            return "ReusedSlotId";
        }
    }

    /* JADX INFO: renamed from: m1.K0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4280i f66495a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21237p<InterfaceC20485N0, C4287a, InterfaceC20510b0> f66496b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f66497c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f66498d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC4280i interfaceC4280i, InterfaceC21237p<? super InterfaceC20485N0, ? super C4287a, ? extends InterfaceC20510b0> interfaceC21237p, int i10, int i11) {
            super(2);
            this.f66495a = interfaceC4280i;
            this.f66496b = interfaceC21237p;
            this.f66497c = i10;
            this.f66498d = i11;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(this.f66497c | 1);
            InterfaceC21237p<InterfaceC20485N0, C4287a, InterfaceC20510b0> interfaceC21237p = this.f66496b;
            int i10 = this.f66498d;
            C20479K0.m27022a(this.f66495a, interfaceC21237p, interfaceC25604n, iM16738m, i10);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m27022a(InterfaceC4280i interfaceC4280i, InterfaceC21237p<? super InterfaceC20485N0, ? super C4287a, ? extends InterfaceC20510b0> interfaceC21237p, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1298353104);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 32 : 16;
        }
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & 19) != 18)) {
            if (i13 != 0) {
                interfaceC4280i = InterfaceC4280i.a.f14547a;
            }
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C20483M0();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            m27023b((C20483M0) objMo31795A, interfaceC4280i, interfaceC21237p, c25613qMo31819i, (i12 << 3) & 1008);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new b(interfaceC4280i, interfaceC21237p, i10, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m27023b(C20483M0 c20483m0, InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        int i12 = 1;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-511989831);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c20483m0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            C25613q.b bVarMo31806L = c25613qMo31819i.mo31806L();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            C20956E.a aVar = C20956E.f68133v0;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c20483m0, c20483m0.f66505c, c25613qMo31819i);
            C25528H1.m31692c(bVarMo31806L, c20483m0.f66506d, c25613qMo31819i);
            C25528H1.m31692c(interfaceC21237p, c20483m0.f66507e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            c25613qMo31819i.m31917Y(true);
            if (c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.mo31810P(-1266202711);
            } else {
                c25613qMo31819i.mo31810P(-1259244916);
                boolean zMo31797C = c25613qMo31819i.mo31797C(c20483m0);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C10039a(c20483m0, i12);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                C25549S c25549s = C25555V.f87862a;
                c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C20481L0(c20483m0, interfaceC4280i, interfaceC21237p, i10);
        }
    }
}
