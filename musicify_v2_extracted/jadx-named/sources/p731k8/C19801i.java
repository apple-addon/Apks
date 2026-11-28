package p731k8;

import com.apple.android.music.collection.mediaapi.viewmodel.C11066B;
import com.apple.android.music.concerts.InterfaceC12256c;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p149Gj.C1715f;
import p195J3.C2444A;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5559T0;
import p377S.C5605l;
import p389Sb.C5852E1;
import p389Sb.C6045f1;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p567b9.C9892m;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19801i {
    /* JADX INFO: renamed from: a */
    public static final void m26308a(final InterfaceC12256c uiState, final InterfaceC21238q onLockupClicked, final InterfaceC21238q onLockupLongClicked, final Object obj, InterfaceC25604n interfaceC25604n, final int i10) {
        C20704w c20704w;
        C19981l.m26525g(uiState, "uiState");
        C19981l.m26525g(onLockupClicked, "onLockupClicked");
        C19981l.m26525g(onLockupLongClicked, "onLockupLongClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1757154581);
        int i11 = i10 | (c25613qMo31819i.mo31809O(uiState) ? 4 : 2) | (c25613qMo31819i.mo31797C(onLockupClicked) ? 32 : 16) | (c25613qMo31819i.mo31797C(onLockupLongClicked) ? 256 : 128) | (c25613qMo31819i.mo31797C(obj) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-1178125418);
            boolean zMo31797C = c25613qMo31819i.mo31797C(obj);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C9892m(obj, 8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C20704w c20704wM2927m = C1715f.m2927m(c25613qMo31819i);
            if (uiState instanceof InterfaceC12256c.b) {
                c25613qMo31819i.mo31810P(-2142030107);
                C5852E1.m8325a(null, c25613qMo31819i, 0, 1);
                c25613qMo31819i.m31917Y(false);
            } else {
                if (uiState instanceof InterfaceC12256c.a) {
                    c25613qMo31819i.mo31810P(-2141923591);
                    C6045f1.m8398d(((InterfaceC12256c.a) uiState).f44082a, null, c25613qMo31819i, 0, 2);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    if (!(uiState instanceof InterfaceC12256c.c)) {
                        throw C2444A.m3845a(-1731664229, c25613qMo31819i, false);
                    }
                    c25613qMo31819i.mo31810P(-2141699399);
                    C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    C6157v.f20766a.getClass();
                    C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, c25613qMo31819i, C13449BR.showDescription, 3);
                    InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C1715f.m2925k(aVar, c20704wM2927m, 0.0f, 6), "artist_concert_room_screen", c25613qMo31819i);
                    float f10 = c5559t0M8445e.f18912c + C19805j.f64002a;
                    C25519E1 c25519e1 = C5068n.f17224c;
                    C5559T0 c5559t0 = new C5559T0(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, f10, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, c5559t0M8445e.f18914e);
                    c25613qMo31819i.mo31810P(-1731620574);
                    boolean z10 = ((i11 & 896) == 256) | ((i11 & 14) == 4) | ((i11 & 112) == 32);
                    Object objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z10 || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C11066B(uiState, onLockupClicked, onLockupLongClicked, 1);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c20704w = c20704wM2927m;
                    C6517c.m8768a(interfaceC4280iM19296b, c6509lM8762a, c5559t0, null, null, null, false, null, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 0, 504);
                    c25613qMo31819i.m31917Y(false);
                }
                C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w), C19809k.f64015b, c25613qMo31819i, 56);
                c25613qMo31819i.m31917Y(true);
            }
            c20704w = c20704wM2927m;
            C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w), C19809k.f64015b, c25613qMo31819i, 56);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(onLockupClicked, onLockupLongClicked, obj, i10) { // from class: k8.d

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21238q f63951b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21238q f63952c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ Object f63953d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21238q interfaceC21238q = this.f63952c;
                    Object obj4 = this.f63953d;
                    C19801i.m26308a(this.f63950a, this.f63951b, interfaceC21238q, obj4, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
