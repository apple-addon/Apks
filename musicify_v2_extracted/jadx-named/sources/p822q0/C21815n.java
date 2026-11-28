package p822q0;

import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p010Aa.C0101g;
import p048C4.C0558f;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2098c;
import p170I.C2118i1;
import p170I.C2131n;
import p195J3.C2505j;
import p253M0.C3584q;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p335Q.C4702d;
import p335Q.C4705g;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p363R6.C5033b;
import p377S.InterfaceC5555R0;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p710j8.C19347j;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p984z0.C25520F;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: q0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21815n {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m28493a(final InterfaceC21222a interfaceC21222a, final InterfaceC4280i interfaceC4280i, final C5033b c5033b, final InterfaceC6991f0 interfaceC6991f0, final C21837y c21837y, final InterfaceC5555R0 interfaceC5555R0, C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        final C1852h c1852h2;
        C25613q c25613q;
        C2098c c2098c;
        int i11;
        C2131n c2131n;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1084573925);
        int i12 = (c25613qMo31819i.mo31809O(interfaceC5555R0) ? 67108864 : 33554432) | i10 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2) | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16) | (c25613qMo31819i.mo31813c(true) ? 256 : 128) | (c25613qMo31819i.mo31809O(null) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(c5033b) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31809O(interfaceC6991f0) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31809O(null) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(c21837y) ? 8388608 : 4194304);
        if (c25613qMo31819i.mo31829s(i12 & 1, (306783379 & i12) != 306783378)) {
            c25613qMo31819i.m31941z0();
            int i13 = i10 & 1;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (i13 != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            c25613qMo31819i.mo31810P(497721888);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = C2505j.m3997c(c25613qMo31819i);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            int i14 = i12 >> 6;
            c21837y.getClass();
            c25613qMo31819i.mo31810P(-2133647540);
            final InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(new C7017y(c21837y.f71045b), c25613qMo31819i);
            c25613qMo31819i.mo31804J();
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C0101g(7);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280i, false, (InterfaceC21233l) objMo31795A2);
            c25613qMo31819i.mo31810P(-655254499);
            InterfaceC25623t0 interfaceC25623t0M1095j2 = C0558f.m1095j(new C7017y(c21837y.f71044a), c25613qMo31819i);
            c25613qMo31819i.mo31804J();
            long j10 = ((C7017y) interfaceC25623t0M1095j2.getValue()).f23614a;
            long jM9469b = C7017y.m9469b(((C7017y) interfaceC25623t0M1095j.getValue()).f23614a, 1.0f);
            if (c5033b == null) {
                c25613qMo31819i.mo31810P(498128545);
                c25613qMo31819i.m31917Y(false);
                interfaceC4709k = interfaceC4709k;
                i11 = i14;
                c2131n = null;
            } else {
                c25613qMo31819i.mo31810P(1401541984);
                c25613qMo31819i.mo31810P(-1588756907);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = new C3584q();
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                C3584q c3584q = (C3584q) objMo31795A3;
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC4709k);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C21839z(interfaceC4709k, c3584q, null);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                C25555V.m31754g(interfaceC4709k, (InterfaceC21237p) objMo31795A4, c25613qMo31819i);
                InterfaceC4708j interfaceC4708j = (InterfaceC4708j) C10083v.m14457m0(c3584q);
                if (!(interfaceC4708j instanceof InterfaceC4711m.b) && !(interfaceC4708j instanceof C4705g)) {
                    boolean z10 = interfaceC4708j instanceof C4702d;
                }
                Object objMo31795A5 = c25613qMo31819i.mo31795A();
                if (objMo31795A5 == c26305a) {
                    objMo31795A5 = new C2098c(new C4292f(0.0f), C2118i1.f6835c, null, 12);
                    c25613qMo31819i.mo31830t(objMo31795A5);
                }
                C2098c c2098c2 = (C2098c) objMo31795A5;
                C4292f c4292f = new C4292f(0.0f);
                boolean zMo31797C = ((((i14 & 896) ^ C13449BR.showDescription) > 256 && c25613qMo31819i.mo31809O(c5033b)) || (i14 & C13449BR.showDescription) == 256) | ((((i14 & 14) ^ 6) > 4 && c25613qMo31819i.mo31813c(true)) || (i14 & 6) == 4) | c25613qMo31819i.mo31797C(c2098c2) | c25613qMo31819i.mo31814d(0.0f) | c25613qMo31819i.mo31797C(interfaceC4708j);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A6 == c26305a) {
                    c2098c = c2098c2;
                    i11 = i14;
                    C21729A c21729a = new C21729A(c2098c, 0.0f, c5033b, interfaceC4708j, null);
                    c25613qMo31819i.mo31830t(c21729a);
                    objMo31795A6 = c21729a;
                } else {
                    c2098c = c2098c2;
                    i11 = i14;
                }
                C25555V.m31754g(c4292f, (InterfaceC21237p) objMo31795A6, c25613qMo31819i);
                c2131n = c2098c.f6782c;
                c25613qMo31819i.mo31804J();
                c25613qMo31819i.m31917Y(false);
            }
            c1852h2 = c1852h;
            c25613q = c25613qMo31819i;
            C21788c1.m28483b(interfaceC21222a, interfaceC4280iM30493b, true, interfaceC6991f0, j10, jM9469b, c2131n != null ? ((C4292f) c2131n.f6868b.getValue()).f14580a : 0, interfaceC4709k, C1853i.m3073c(-20345758, true, new InterfaceC21237p() { // from class: q0.l
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        C25520F.m31681a(C21833w.f71025a.mo31680b(Float.valueOf(C7017y.m9471d(((C7017y) interfaceC25623t0M1095j.getValue()).f23614a))), C1853i.m3073c(-869936862, true, new C19347j(interfaceC5555R0, c1852h2), interfaceC25604n2), interfaceC25604n2, 56);
                    } else {
                        interfaceC25604n2.mo31803I();
                    }
                    return Unit.f64582a;
                }
            }, c25613qMo31819i), c25613q, (i12 & 14) | C16311C.ENCODING_PCM_32BIT | (i12 & 896) | (i11 & 7168) | (3670016 & i12), 0);
        } else {
            c1852h2 = c1852h;
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C1852h c1852h3 = c1852h2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC4280i, c5033b, interfaceC6991f0, c21837y, interfaceC5555R0, c1852h3, i10) { // from class: q0.m

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC4280i f70921b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC6991f0 f70922c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C21837y f70923d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC5555R0 f70924e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C1852h f70925f;

                {
                    this.f70922c = interfaceC6991f0;
                    this.f70923d = c21837y;
                    this.f70924e = interfaceC5555R0;
                    this.f70925f = c1852h3;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(805306369);
                    C21837y c21837y2 = this.f70923d;
                    C1852h c1852h4 = this.f70925f;
                    C21815n.m28493a(this.f70920a, this.f70921b, null, this.f70922c, c21837y2, this.f70924e, c1852h4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
