package p731k8;

import android.os.Build;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p111F2.C1236a;
import p112F3.C1255m;
import p152H1.C1878n;
import p170I.C2085W0;
import p195J3.C2533x;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5522D0;
import p377S.C5589f1;
import p377S.C5605l;
import p389Sb.C5858F0;
import p438V0.C6955A;
import p438V0.C6956B;
import p438V0.C6966L;
import p438V0.C7017y;
import p478X0.InterfaceC7568e;
import p568bc.C9916a;
import p709j7.EnumC19326a;
import p746l6.C20128a;
import p757m1.InterfaceC20508a0;
import p763m7.C20584c;
import p763m7.C20587f;
import p771n2.C20727a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p984z0.C25528H1;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19839t {
    /* JADX INFO: renamed from: a */
    public static final void m26326a(final int i10, final int i11, InterfaceC4280i interfaceC4280i, final String str, final String str2, InterfaceC25604n interfaceC25604n) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        Pair pair;
        C25613q c25613q;
        boolean z10;
        boolean z11;
        final InterfaceC4280i interfaceC4280i3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(279893715);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2);
        }
        int i14 = i12 | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(str2) ? 256 : 128);
        if ((i14 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            interfaceC4280i3 = interfaceC4280i2;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (i13 != 0) {
                interfaceC4280i2 = aVar;
            }
            c25613qMo31819i.mo31810P(-1473390599);
            if (str != null) {
                pair = new Pair(new C7017y(C1255m.m2189c(C15493F.m19335o(str))), Float.valueOf(((float) C20727a.m27289e(C15493F.m19335o(str))) * 0.4f));
            } else {
                pair = new Pair(new C7017y(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36206p), Float.valueOf(0.0f));
            }
            c25613qMo31819i.m31917Y(false);
            final long j10 = ((C7017y) pair.component1()).f23614a;
            final float fFloatValue = ((Number) pair.component2()).floatValue();
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C5589f1.m8193d(aVar, 1.0f).mo6436d1(interfaceC4280i2), "concert_details_background", c25613qMo31819i);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FloatingElementsViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            C7017y c7017y = new C7017y(j10);
            Float fValueOf = Float.valueOf(fFloatValue);
            c25613qMo31819i.mo31810P(501511861);
            boolean zMo31797C = c25613qMo31819i.mo31797C(floatingElementsViewModel) | c25613qMo31819i.mo31814d(fFloatValue) | c25613qMo31819i.mo31816f(j10);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21233l() { // from class: k8.q
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C25549S DisposableEffect = (C25549S) obj;
                        C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                        int i15 = C20587f.f66800k;
                        int iM2187L = C1255m.m2187L(C1255m.m2176A(C7017y.m9469b(C7017y.f23605b, fFloatValue), j10));
                        C20584c.f66765g.getClass();
                        floatingElementsViewModel.propagate(new C20587f(C20584c.a.m27130b(iM2187L, null), iM2187L, iM2187L, iM2187L, 0));
                        return new C19839t.a();
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31748a(c7017y, fValueOf, (InterfaceC21233l) objMo31795A, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            c25613qMo31819i.mo31810P(501525148);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C2085W0(7);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM8193d, (InterfaceC21233l) objMo31795A2);
            c25613qMo31819i.mo31810P(501528281);
            boolean zMo31816f = c25613qMo31819i.mo31816f(j10) | c25613qMo31819i.mo31814d(fFloatValue);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31816f || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: k8.r
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                        C19981l.m26525g(Canvas, "$this$Canvas");
                        InterfaceC7568e.m10047u1(Canvas, j10, 0L, 0L, 0.0f, 0, 126);
                        InterfaceC7568e.m10047u1(Canvas, C7017y.f23605b, 0L, 0L, fFloatValue, 16, 54);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C1878n.m3120c(interfaceC4280iM9336a, (InterfaceC21233l) objMo31795A3, c25613qMo31819i, 6);
            c25613qMo31819i.mo31810P(501536206);
            if (Build.VERSION.SDK_INT >= 31) {
                float[] fArrM9329a = C6955A.m9329a();
                C6955A.m9330b(1.4f, fArrM9329a);
                InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar, 1.0f);
                float f10 = C19842u.f64143b;
                InterfaceC4280i interfaceC4280iM2150b = C1236a.m2150b(interfaceC4280iM8193d2, f10, f10, null);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM2150b, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                int i15 = (i14 & 896) | 54;
                z10 = true;
                z11 = false;
                C5858F0.m8328a(C5033b.m7328d(C5522D0.m8129c(C5589f1.m8200k(aVar, C19842u.f64144c), 0.0f, C19842u.f64142a, 1), 0.2f), 1.0f, str2, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), null, null, null, new C6956B(fArrM9329a), 0, C0354c.m568l(new C20128a()), null, null, null, c25613qMo31819i, i15, 0, 7536);
                c25613q = c25613qMo31819i;
                c25613q.m31917Y(true);
            } else {
                c25613q = c25613qMo31819i;
                z10 = true;
                z11 = false;
            }
            c25613q.m31917Y(z11);
            c25613q.m31917Y(z10);
            interfaceC4280i3 = interfaceC4280i4;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, i11, interfaceC4280i3, str, str2) { // from class: k8.s

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC4280i f64124a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f64125b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f64126c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ int f64127d;

                {
                    this.f64124a = interfaceC4280i3;
                    this.f64125b = str;
                    this.f64126c = str2;
                    this.f64127d = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    String str3 = this.f64126c;
                    C19839t.m26326a(iM16738m, this.f64127d, this.f64124a, this.f64125b, str3, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: k8.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC25546Q {
        @Override // p984z0.InterfaceC25546Q
        public final void dispose() {
        }
    }
}
