package p822q0;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15366C0;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p010Aa.C0100f;
import p116F7.C1343z;
import p118F9.C1356b;
import p118F9.C1360f;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2047D;
import p170I.C2075R0;
import p170I.C2098c;
import p170I.C2104e;
import p170I.C2131n;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p337Q1.C4719a;
import p377S.C5605l;
import p438V0.C6966L;
import p558b0.C9633R1;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p808p1.InterfaceC21446g;
import p921w1.C24249H;
import p921w1.C24260a;
import p921w1.C24275p;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: q0.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21750K0 {

    /* JADX INFO: renamed from: q0.K0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f70672a;

        static {
            int[] iArr = new int[EnumC21740F0.values().length];
            try {
                iArr[EnumC21740F0.Indefinite.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC21740F0.Long.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC21740F0.Short.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f70672a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28469a(final InterfaceC21738E0 interfaceC21738E0, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, int i10) {
        boolean z10;
        C1852h c1852h = C21831v.f71005a;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1354335728);
        int i11 = (i10 & 6) == 0 ? ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(interfaceC21738E0) : c25613qMo31819i.mo31797C(interfaceC21738E0) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C21768U();
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            final C21768U c21768u = (C21768U) objMo31795A;
            c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a);
            final String string = ((Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b)).getResources().getString(R.string.mc2_snackbar_pane_title);
            boolean zM26521c = C19981l.m26521c(interfaceC21738E0, c21768u.f70722a);
            ArrayList arrayList = c21768u.f70723b;
            if (zM26521c) {
                z10 = false;
                c25613qMo31819i.mo31810P(83728146);
            } else {
                c25613qMo31819i.mo31810P(93279711);
                c21768u.f70722a = interfaceC21738E0;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    arrayList2.add(((C21766T) arrayList.get(i12)).f70720a);
                }
                final ArrayList arrayListM14428O0 = C10083v.m14428O0(arrayList2);
                if (!arrayListM14428O0.contains(interfaceC21738E0)) {
                    arrayListM14428O0.add(interfaceC21738E0);
                }
                arrayList.clear();
                ArrayList arrayListM7007a = C4719a.m7007a(arrayListM14428O0);
                int size2 = arrayListM7007a.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    final InterfaceC21738E0 interfaceC21738E1 = (InterfaceC21738E0) arrayListM7007a.get(i13);
                    arrayList.add(new C21766T(interfaceC21738E1, C1853i.m3073c(-1032415134, true, new InterfaceC21238q() { // from class: q0.H0
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p803oi.InterfaceC21238q
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) obj;
                            InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= interfaceC25604n2.mo31797C(interfaceC21237p) ? 4 : 2;
                            }
                            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
                                InterfaceC21738E0 interfaceC21738E2 = interfaceC21738E0;
                                final InterfaceC21738E0 interfaceC21738E3 = interfaceC21738E1;
                                final boolean zM26521c2 = C19981l.m26521c(interfaceC21738E3, interfaceC21738E2);
                                int i14 = zM26521c2 ? 150 : 75;
                                int i15 = (!zM26521c2 || C4719a.m7007a(arrayListM14428O0).size() == 1) ? 0 : 75;
                                C2075R0 c2075r0 = new C2075R0(i14, i15, C2047D.f6662d);
                                boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC21738E3);
                                C21768U c21768u2 = c21768u;
                                boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(c21768u2);
                                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                                if (zMo31797C2 || objMo31795A2 == c26305a) {
                                    objMo31795A2 = new C1343z(interfaceC21738E3, 5, c21768u2);
                                    interfaceC25604n2.mo31830t(objMo31795A2);
                                }
                                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                                if (objMo31795A3 == c26305a) {
                                    objMo31795A3 = C2104e.m3484a(!zM26521c2 ? 1.0f : 0.0f);
                                    interfaceC25604n2.mo31830t(objMo31795A3);
                                }
                                C2098c c2098c = (C2098c) objMo31795A3;
                                Boolean boolValueOf = Boolean.valueOf(zM26521c2);
                                boolean zMo31797C3 = interfaceC25604n2.mo31797C(c2098c) | interfaceC25604n2.mo31813c(zM26521c2) | interfaceC25604n2.mo31797C(c2075r0) | interfaceC25604n2.mo31809O(interfaceC21222a);
                                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                                if (zMo31797C3 || objMo31795A4 == c26305a) {
                                    C21752L0 c21752l0 = new C21752L0(c2098c, zM26521c2, c2075r0, interfaceC21222a, null);
                                    interfaceC25604n2.mo31830t(c21752l0);
                                    objMo31795A4 = c21752l0;
                                }
                                C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A4, interfaceC25604n2);
                                C2131n<T, V> c2131n = c2098c.f6782c;
                                C2075R0 c2075r1 = new C2075R0(i14, i15, C2047D.f6659a);
                                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                                if (objMo31795A5 == c26305a) {
                                    objMo31795A5 = C2104e.m3484a(zM26521c2 ? 0.8f : 1.0f);
                                    interfaceC25604n2.mo31830t(objMo31795A5);
                                }
                                C2098c c2098c2 = (C2098c) objMo31795A5;
                                Boolean boolValueOf2 = Boolean.valueOf(zM26521c2);
                                boolean zMo31797C4 = interfaceC25604n2.mo31797C(c2098c2) | interfaceC25604n2.mo31813c(zM26521c2) | interfaceC25604n2.mo31797C(c2075r1);
                                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                                if (zMo31797C4 || objMo31795A6 == c26305a) {
                                    objMo31795A6 = new C21754M0(c2098c2, zM26521c2, c2075r1, null);
                                    interfaceC25604n2.mo31830t(objMo31795A6);
                                }
                                C25555V.m31754g(boolValueOf2, (InterfaceC21237p) objMo31795A6, interfaceC25604n2);
                                C2131n<T, V> c2131n2 = c2098c2.f6782c;
                                InterfaceC4280i interfaceC4280iM9337b = C6966L.m9337b(InterfaceC4280i.a.f14547a, ((Number) c2131n2.f6868b.getValue()).floatValue(), ((Number) c2131n2.f6868b.getValue()).floatValue(), ((Number) c2131n.f6868b.getValue()).floatValue(), 0.0f, null, 131064);
                                boolean zMo31813c = interfaceC25604n2.mo31813c(zM26521c2);
                                final String str = string;
                                boolean zMo31809O = zMo31813c | interfaceC25604n2.mo31809O(str) | interfaceC25604n2.mo31797C(interfaceC21738E3);
                                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                                if (zMo31809O || objMo31795A7 == c26305a) {
                                    objMo31795A7 = new InterfaceC21233l() { // from class: q0.I0
                                        @Override // p803oi.InterfaceC21233l
                                        public final Object invoke(Object obj4) {
                                            InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj4;
                                            if (zM26521c2) {
                                                C24249H.m30471k(interfaceC24253L, 0);
                                            }
                                            C24249H.m30472l(str, interfaceC24253L);
                                            interfaceC24253L.mo11527d(C24275p.f81999v, new C24260a(null, new C0100f(interfaceC21738E3, 15)));
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC25604n2.mo31830t(objMo31795A7);
                                }
                                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM9337b, false, (InterfaceC21233l) objMo31795A7);
                                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                                int iM31805K = interfaceC25604n2.m31805K();
                                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM30493b, interfaceC25604n2);
                                InterfaceC21000g.f68439I.getClass();
                                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                                if (interfaceC25604n2.mo31821k() == null) {
                                    C4060K.m6155g();
                                    throw null;
                                }
                                interfaceC25604n2.mo31801G();
                                if (interfaceC25604n2.mo31817g()) {
                                    interfaceC25604n2.mo31802H(aVar);
                                } else {
                                    interfaceC25604n2.mo31828r();
                                }
                                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                                if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                                    C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                                }
                                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                                interfaceC21237p.invoke(interfaceC25604n2, Integer.valueOf(iIntValue & 14));
                                interfaceC25604n2.mo31831u();
                            } else {
                                interfaceC25604n2.mo31803I();
                            }
                            return Unit.f64582a;
                        }
                    }, c25613qMo31819i)));
                }
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, z10);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280i, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C25550S0 c25550s0Mo31833w = c25613qMo31819i.mo31833w();
            if (c25550s0Mo31833w == null) {
                throw new IllegalStateException("no recompose scope found");
            }
            c25613qMo31819i.mo31825o(c25550s0Mo31833w);
            c21768u.f70724c = c25550s0Mo31833w;
            c25613qMo31819i.mo31810P(-1757732554);
            int size3 = arrayList.size();
            for (int i14 = 0; i14 < size3; i14++) {
                C21766T c21766t = (C21766T) arrayList.get(i14);
                InterfaceC21738E0 interfaceC21738E2 = c21766t.f70720a;
                c25613qMo31819i.mo31800F(-1515535286, interfaceC21738E2);
                c21766t.f70721b.invoke(C1853i.m3073c(2017516783, true, new C9633R1(interfaceC21738E2, 3), c25613qMo31819i), c25613qMo31819i, 6);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15366C0(i10, 1, interfaceC21738E0, interfaceC4280i);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m28470b(final C21756N0 c21756n0, final InterfaceC4280i.a aVar, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1351125615);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c21756n0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | C13449BR.textColorOverride;
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            aVar = InterfaceC4280i.a.f14547a;
            c1852h = C21831v.f71005a;
            InterfaceC21738E0 interfaceC21738E0 = (InterfaceC21738E0) c21756n0.f70686a.getValue();
            InterfaceC21446g interfaceC21446g = (InterfaceC21446g) c25613qMo31819i.mo31835y(C21471o0.f69644a);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC21738E0) | c25613qMo31819i.mo31797C(interfaceC21446g);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C21748J0(interfaceC21738E0, interfaceC21446g, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C25555V.m31754g(interfaceC21738E0, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
            m28469a((InterfaceC21738E0) c21756n0.f70686a.getValue(), aVar, c25613qMo31819i, i12 & 1008);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: q0.G0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC4280i.a aVar2 = aVar;
                    C1852h c1852h2 = c1852h;
                    C21750K0.m28470b(c21756n0, aVar2, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
