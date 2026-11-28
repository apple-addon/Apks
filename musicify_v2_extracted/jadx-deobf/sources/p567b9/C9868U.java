package p567b9;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p089E1.C0953M;
import p214K1.C3076h;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5589f1;
import p568bc.C9916a;
import p656g8.C18688a;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b9.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9868U {
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x00df  */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m14173a(final String str, final C18688a c18688a, InterfaceC4280i.a aVar, float f10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        final float fM1665f;
        int i12;
        int i13;
        float f11;
        InterfaceC4280i.a aVar2;
        C25613q c25613q;
        final InterfaceC4280i.a aVar3;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-789619376);
        int i14 = i10 | (c25613qMo31819i.mo31809O(str) ? 4 : 2) | (c25613qMo31819i.mo31797C(c18688a) ? 32 : 16) | C13449BR.showDescription;
        if ((i11 & 8) == 0) {
            fM1665f = f10;
            int i15 = c25613qMo31819i.mo31814d(fM1665f) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            i12 = i14 | i15;
            if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
                    if ((i11 & 8) != 0) {
                        fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.padding_14);
                        i12 &= -7169;
                    }
                    i13 = i12;
                    f11 = fM1665f;
                    aVar2 = aVar4;
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    i13 = i12;
                    f11 = fM1665f;
                    aVar2 = aVar;
                }
                c25613qMo31819i.m31918Z();
                c25613q = c25613qMo31819i;
                C23995S5.m30325b(str, C5550O0.m8152j(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), f11, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, 8), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c18688a.m24823d(c25613qMo31819i), c25613q, i13 & 14, 0, 130040);
                aVar3 = aVar2;
                fM1665f = f11;
            } else {
                c25613qMo31819i.mo31803I();
                aVar3 = aVar;
                c25613q = c25613qMo31819i;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p(str, c18688a, aVar3, fM1665f, i10, i11) { // from class: b9.T

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ String f35992a;

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ C18688a f35993b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ InterfaceC4280i.a f35994c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ float f35995d;

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f35996e;

                    {
                        this.f35996e = i11;
                    }

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        C18688a c18688a2 = this.f35993b;
                        float f12 = this.f35995d;
                        int i16 = this.f35996e;
                        C9868U.m14173a(this.f35992a, c18688a2, this.f35994c, f12, (InterfaceC25604n) obj, iM16738m, i16);
                        return Unit.f64582a;
                    }
                };
            }
        }
        fM1665f = f10;
        i12 = i14 | i15;
        if ((i12 & 1171) == 1170) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                InterfaceC4280i.a aVar5 = InterfaceC4280i.a.f14547a;
                if ((i11 & 8) != 0) {
                    fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.padding_14);
                    i12 &= -7169;
                }
                i13 = i12;
                f11 = fM1665f;
                aVar2 = aVar5;
            } else {
                InterfaceC4280i.a aVar6 = InterfaceC4280i.a.f14547a;
                if ((i11 & 8) != 0) {
                    fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.padding_14);
                    i12 &= -7169;
                }
                i13 = i12;
                f11 = fM1665f;
                aVar2 = aVar6;
            }
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(str, C5550O0.m8152j(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), f11, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, 8), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c18688a.m24823d(c25613qMo31819i), c25613q, i13 & 14, 0, 130040);
            aVar3 = aVar2;
            fM1665f = f11;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                InterfaceC4280i.a aVar7 = InterfaceC4280i.a.f14547a;
                if ((i11 & 8) != 0) {
                    fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.padding_14);
                    i12 &= -7169;
                }
                i13 = i12;
                f11 = fM1665f;
                aVar2 = aVar7;
            } else {
                InterfaceC4280i.a aVar8 = InterfaceC4280i.a.f14547a;
                if ((i11 & 8) != 0) {
                    fM1665f = C0953M.m1665f(c25613qMo31819i, R.dimen.padding_14);
                    i12 &= -7169;
                }
                i13 = i12;
                f11 = fM1665f;
                aVar2 = aVar8;
            }
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(str, C5550O0.m8152j(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), f11, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, 8), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c18688a.m24823d(c25613qMo31819i), c25613q, i13 & 14, 0, 130040);
            aVar3 = aVar2;
            fM1665f = f11;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, c18688a, aVar3, fM1665f, i10, i11) { // from class: b9.T

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f35992a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C18688a f35993b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i.a f35994c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f35995d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f35996e;

                {
                    this.f35996e = i11;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C18688a c18688a2 = this.f35993b;
                    float f12 = this.f35995d;
                    int i16 = this.f35996e;
                    C9868U.m14173a(this.f35992a, c18688a2, this.f35994c, f12, (InterfaceC25604n) obj, iM16738m, i16);
                    return Unit.f64582a;
                }
            };
        }
    }
}
