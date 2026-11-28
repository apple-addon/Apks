package p731k8;

import ac.C8476c;
import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.collection.mediaapi.fragment.C10827J0;
import com.apple.android.music.library3.C12949S;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0324k0;
import p089E1.C0953M;
import p106Ei.C1151k0;
import p151H0.C1853i;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p379S1.C5684H;
import p568bc.C9916a;
import p568bc.C9921f;
import p581cb.C10182H0;
import p710j8.C19340c;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21240s;
import p920w0.C24133l;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19811k1 {

    /* JADX INFO: renamed from: k8.k1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21240s<InterfaceC5512A, C4292f, InterfaceC21222a<? extends Unit>, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19340c f64024a;

        public a(C19340c c19340c) {
            this.f64024a = c19340c;
        }

        @Override // p803oi.InterfaceC21240s
        /* JADX INFO: renamed from: k */
        public final Unit mo3070k(InterfaceC5512A interfaceC5512A, C4292f c4292f, InterfaceC21222a<? extends Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, Integer num) {
            int i10;
            InterfaceC5512A ModalBottomSheetDialog = interfaceC5512A;
            float f10 = c4292f.f14580a;
            InterfaceC21222a<? extends Unit> requestDismiss = interfaceC21222a;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(ModalBottomSheetDialog, "$this$ModalBottomSheetDialog");
            C19981l.m26525g(requestDismiss, "requestDismiss");
            if ((iIntValue & 48) == 0) {
                i10 = (interfaceC25604n2.mo31814d(f10) ? 32 : 16) | iIntValue;
            } else {
                i10 = iIntValue;
            }
            if ((iIntValue & C13449BR.showDescription) == 0) {
                i10 |= interfaceC25604n2.mo31797C(requestDismiss) ? 256 : 128;
            }
            if ((i10 & 1169) == 1168 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i11 = i10 << 3;
                C19758W0.m26295a(this.f64024a, false, f10, requestDismiss, interfaceC25604n2, (i11 & 896) | 48 | (i11 & 7168));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.k1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19340c f64025a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f64026b;

        public b(C19340c c19340c, InterfaceC21222a<Unit> interfaceC21222a) {
            this.f64025a = c19340c;
            this.f64026b = interfaceC21222a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8190a(aVar, C19764Y0.f63893a, C19764Y0.f63894b), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36225a);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                Configuration configuration = (Configuration) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30408a);
                interfaceC25604n2.mo31810P(10301498);
                boolean zMo31809O = interfaceC25604n2.mo31809O(configuration);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C4292f(configuration.screenHeightDp * 0.8f);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                float f10 = ((C4292f) objMo31795A).f14580a;
                interfaceC25604n2.mo31804J();
                C19758W0.m26295a(this.f64025a, true, f10, this.f64026b, interfaceC25604n2, 48);
                C0953M.m1662c(C5589f1.m8195f(aVar, C8476c.f29385a), interfaceC25604n2);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26313a(final C19340c c19340c, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final InterfaceC21222a<Unit> interfaceC21222a3;
        final InterfaceC21222a<Unit> interfaceC21222a4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1036976511);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c19340c) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a3 = interfaceC21222a;
            interfaceC21222a4 = interfaceC21222a2;
        } else {
            int i12 = i11 >> 3;
            interfaceC21222a3 = interfaceC21222a;
            interfaceC21222a4 = interfaceC21222a2;
            C1151k0.m1880c(interfaceC21222a3, interfaceC21222a4, 0L, C1853i.m3073c(-1847694838, true, new a(c19340c), c25613qMo31819i), c25613qMo31819i, (i12 & 14) | 3072 | (i12 & 112));
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.j1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C19811k1.m26313a(c19340c, interfaceC21222a3, interfaceC21222a4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26314b(C19340c c19340c, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(532695881);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c19340c) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-1878937237);
            boolean z10 = ((i11 & 896) == 256) | ((i11 & 112) == 32);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10182H0(interfaceC21222a, 2, interfaceC21222a2);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C24133l.m30392d((InterfaceC21222a) objMo31795A, null, new C5684H(false, false, null, false, false, 47), C1853i.m3073c(738142927, true, new b(c19340c, interfaceC21222a), c25613qMo31819i), c25613qMo31819i, 3456, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C12949S(c19340c, interfaceC21222a, interfaceC21222a2, i10, 1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26315c(C19340c locationPickerState, InterfaceC21222a onDismiss, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(locationPickerState, "locationPickerState");
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-77271357);
        int i11 = (c25613qMo31819i.mo31809O(locationPickerState) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(onDismiss) ? 32 : 16) | C13449BR.showDescription;
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(1910949684);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0324k0(4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            if (C5054I.m7345a(c25613qMo31819i)) {
                c25613qMo31819i.mo31810P(-890066567);
                m26314b(locationPickerState, onDismiss, interfaceC21222a, c25613qMo31819i, i11 & 1022);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(-889974156);
                m26313a(locationPickerState, onDismiss, interfaceC21222a, c25613qMo31819i, i11 & 1022);
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10827J0(locationPickerState, onDismiss, interfaceC21222a, i10);
        }
    }
}
