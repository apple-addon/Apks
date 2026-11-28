package p561b3;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import kotlin.Unit;
import p118F9.C1365k;
import p151H0.C1852h;
import p234L0.C3427t;
import p235L1.C3432b;
import p292Nj.C4060K;
import p480X2.C7599b;
import p480X2.InterfaceC7616s;
import p651g3.C18641a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: b3.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9777t {
    /* JADX INFO: renamed from: a */
    public static final void m14082a(final InterfaceC7616s interfaceC7616s, final int i10, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1060451148);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC7616s) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21233l) ? 256 : 128;
        }
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.m31941z0();
            if ((i11 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C9772o.f35567a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
            C18641a c18641a = new C18641a(i10, 1);
            ArrayList arrayList = new ArrayList();
            interfaceC21233l.invoke(new C9776s(arrayList));
            C1852h c1852h = new C1852h(-1119459778, new C9766i(arrayList, 0, c18641a), true);
            c25613qMo31819i.mo31836z(-683746039);
            c25613qMo31819i.mo31836z(-548224868);
            if (!(c25613qMo31819i.f88055a instanceof C7599b)) {
                C4060K.m6155g();
                throw null;
            }
            c25613qMo31819i.mo31822l();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(interfaceC21222a);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC7616s, new C9770m(0), c25613qMo31819i);
            C25528H1.m31692c(new C18641a.a(i10), new C3432b(2), c25613qMo31819i);
            c1852h.invoke(c25613qMo31819i, 0);
            C1365k.m2303g(c25613qMo31819i, true, false, false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b3.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int i13 = i10;
                    InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                    C9777t.m14082a(interfaceC7616s, i13, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14083b(final long j10, final C18641a c18641a, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1266032519);
        if ((((c25613qMo31819i.mo31816f(j10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(c18641a) ? 32 : 16)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31800F(1181514974, Long.valueOf(j10));
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C9773p.f35568a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) ((InterfaceC23818g) objMo31795A);
            c25613qMo31819i.mo31836z(-683746039);
            c25613qMo31819i.mo31836z(-548224868);
            if (!(c25613qMo31819i.f88055a instanceof C7599b)) {
                C4060K.m6155g();
                throw null;
            }
            c25613qMo31819i.mo31822l();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(interfaceC21222a);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(Long.valueOf(j10), new C3427t(2), c25613qMo31819i);
            C25528H1.m31692c(c18641a, new C9768k(0), c25613qMo31819i);
            c1852h.invoke(c25613qMo31819i, 6);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, c18641a, c1852h, i10) { // from class: b3.l

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ long f35559a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C18641a f35560b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C1852h f35561c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(385);
                    C18641a c18641a2 = this.f35560b;
                    C1852h c1852h2 = this.f35561c;
                    C9777t.m14083b(this.f35559a, c18641a2, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
