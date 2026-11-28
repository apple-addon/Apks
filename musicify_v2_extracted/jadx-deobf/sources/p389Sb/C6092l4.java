package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p212K.C2949E;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p656g8.C18688a;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.l4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6092l4 {
    /* JADX INFO: renamed from: a */
    public static final void m8428a(C18688a c18688a, long j10, C8364g c8364g, float f10, C5559T0 c5559t0, InterfaceC25604n interfaceC25604n, final int i10) {
        C18688a c18688a2;
        long j11;
        C8364g c8364g2;
        float f11;
        C5559T0 c5559t1;
        final C18688a c18688a3;
        final long j12;
        final C8364g c8364g3;
        final float f12;
        final C5559T0 c5559t2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-822937772);
        if (((i10 | 27794) & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c18688a3 = c18688a;
            j12 = j10;
            c8364g3 = c8364g;
            f12 = f10;
            c5559t2 = c5559t0;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                C18688a c18688a4 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36239C;
                long j13 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                C8364g c8364g4 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36229e;
                float f13 = C6064h4.f20455a;
                float f14 = C6064h4.f20456b;
                float f15 = C6064h4.f20457c;
                c18688a2 = c18688a4;
                j11 = j13;
                c8364g2 = c8364g4;
                f11 = f13;
                c5559t1 = new C5559T0(f14, f15, f14, f15);
            } else {
                c25613qMo31819i.mo31803I();
                c18688a2 = c18688a;
                j11 = j10;
                c8364g2 = c8364g;
                f11 = f10;
                c5559t1 = c5559t0;
            }
            c25613qMo31819i.m31918Z();
            m8429b(C4303q.m6520s(c25613qMo31819i, R.string.show_cc), c18688a2, j11, c8364g2, f11, c5559t1, c25613qMo31819i, 221184);
            c18688a3 = c18688a2;
            j12 = j11;
            c8364g3 = c8364g2;
            f12 = f11;
            c5559t2 = c5559t1;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j12, c8364g3, f12, c5559t2, i10) { // from class: Sb.i4

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20470b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C8364g f20471c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f20472d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C5559T0 f20473e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    float f16 = this.f20472d;
                    C5559T0 c5559t3 = this.f20473e;
                    C6092l4.m8428a(this.f20469a, this.f20470b, this.f20471c, f16, c5559t3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m8429b(final String str, final C18688a c18688a, final long j10, final C8364g c8364g, final float f10, final C5559T0 c5559t0, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1369055820);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c18688a) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31816f(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c8364g) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c5559t0) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i11) == 74898 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0 && !c25613qMo31819i.m31925g0()) {
                c25613qMo31819i.mo31803I();
            }
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(str, C5550O0.m8147e(C2949E.m4782a(f10, j10, InterfaceC4280i.a.f14547a, c8364g), c5559t0), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c18688a.m24823d(c25613qMo31819i), c25613q, i11 & 910, 24576, 114680);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.k4
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f11 = f10;
                    C5559T0 c5559t1 = c5559t0;
                    C6092l4.m8429b(str, c18688a, j10, c8364g, f11, c5559t1, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m8430c(C18688a c18688a, long j10, C8364g c8364g, float f10, C5559T0 c5559t0, InterfaceC25604n interfaceC25604n, final int i10) {
        C18688a c18688a2;
        long j11;
        C8364g c8364g2;
        float f11;
        C5559T0 c5559t1;
        final C18688a c18688a3;
        final long j12;
        final C8364g c8364g3;
        final float f12;
        final C5559T0 c5559t2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-435420340);
        if (((i10 | 27794) & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c18688a3 = c18688a;
            j12 = j10;
            c8364g3 = c8364g;
            f12 = f10;
            c5559t2 = c5559t0;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                C18688a c18688a4 = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36239C;
                long j13 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                C8364g c8364g4 = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36229e;
                float f13 = C6064h4.f20455a;
                float f14 = C6064h4.f20456b;
                float f15 = C6064h4.f20457c;
                c18688a2 = c18688a4;
                j11 = j13;
                c8364g2 = c8364g4;
                f11 = f13;
                c5559t1 = new C5559T0(f14, f15, f14, f15);
            } else {
                c25613qMo31819i.mo31803I();
                c18688a2 = c18688a;
                j11 = j10;
                c8364g2 = c8364g;
                f11 = f10;
                c5559t1 = c5559t0;
            }
            c25613qMo31819i.m31918Z();
            m8429b(C4303q.m6520s(c25613qMo31819i, R.string.show_hasSDH), c18688a2, j11, c8364g2, f11, c5559t1, c25613qMo31819i, 221184);
            c18688a3 = c18688a2;
            j12 = j11;
            c8364g3 = c8364g2;
            f12 = f11;
            c5559t2 = c5559t1;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j12, c8364g3, f12, c5559t2, i10) { // from class: Sb.j4

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20518b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C8364g f20519c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f20520d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C5559T0 f20521e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    float f16 = this.f20520d;
                    C5559T0 c5559t3 = this.f20521e;
                    C6092l4.m8430c(this.f20517a, this.f20518b, this.f20519c, f16, c5559t3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
