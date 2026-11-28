package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p377S.C5605l;
import p539a0.C8365h;
import p568bc.C9916a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C24147m5;
import p958xh.C25148N;
import p958xh.C25151Q;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15458p0 {

    /* JADX INFO: renamed from: a */
    public static final float f52370a = 340;

    /* JADX INFO: renamed from: b */
    public static final float f52371b = 78;

    /* JADX INFO: renamed from: a */
    public static final void m19261a(final InterfaceC4280i modifier, final C25151Q sheetState, final long j10, final C1852h c1852h, final long j11, final C1852h c1852h2, final C1852h c1852h3, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(sheetState, "sheetState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-683982239);
        int i11 = i10 | (c25613qMo31819i.mo31809O(modifier) ? 4 : 2) | (c25613qMo31819i.mo31809O(sheetState) ? 32 : 16) | (c25613qMo31819i.mo31816f(j10) ? 256 : 128);
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            C25148N.m31283a(C25148N.m31286d(sheetState, c25613qMo31819i), C1853i.m3073c(-1493873713, true, new C15440j0(0, c1852h), c25613qMo31819i), modifier, 0.0f, null, j10, 0L, 0.0f, 0.0f, C15389O.f52118a, false, c1852h2, null, j11, 0L, c1852h3, c25613q, ((i11 << 6) & 896) | 805306416 | ((i11 << 9) & 458752), 199728, 21976);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(sheetState, j10, c1852h, j11, c1852h2, c1852h3, i10) { // from class: com.apple.android.music.ui.modal.f0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C25151Q f52269b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ long f52270c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C1852h f52271d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ long f52272e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C1852h f52273f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ C1852h f52274g;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1797121);
                    C1852h c1852h4 = this.f52271d;
                    C1852h c1852h5 = this.f52273f;
                    C1852h c1852h6 = this.f52274g;
                    C15458p0.m19261a(this.f52268a, this.f52269b, this.f52270c, c1852h4, this.f52272e, c1852h5, c1852h6, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m19262b(final int i10, final int i11, long j10, InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n) {
        long j11;
        int i12;
        InterfaceC4280i interfaceC4280i2;
        final long j12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-747717841);
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                j11 = j10;
                int i13 = c25613qMo31819i.mo31816f(j11) ? 32 : 16;
                i12 = i13 | i10;
            } else {
                j11 = j10;
            }
            i12 = i13 | i10;
        } else {
            j11 = j10;
            i12 = i10;
        }
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC4280i2 = interfaceC4280i;
            j12 = j11;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            } else if ((i11 & 2) != 0) {
                j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36164D;
                i12 &= -113;
            }
            long j13 = j11;
            c25613qMo31819i.m31918Z();
            interfaceC4280i2 = interfaceC4280i;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8211v(interfaceC4280i2, null, 3), 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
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
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C24147m5.m30401a(C5589f1.m8192c(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 0.1f), 0.2f), C8365h.m10884a(12), j13, 0L, 0.0f, 0.0f, null, C15389O.f52119b, c25613qMo31819i, ((i12 << 3) & 896) | 12582918, 120);
            c25613qMo31819i.m31917Y(true);
            j12 = j13;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.ui.modal.i0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    long j14 = j12;
                    C15458p0.m19262b(iM16738m, i11, j14, interfaceC4280i3, (InterfaceC25604n) obj);
                    return Unit.f64582a;
                }
            };
        }
    }
}
