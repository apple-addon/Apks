package p377S;

import bi.C10082u;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Unit;
import p170I.C2089Y0;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p581cb.C10251l;
import p803oi.InterfaceC21233l;
import p808p1.C21394I0;

/* JADX INFO: renamed from: S.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5550O0 {
    /* JADX INFO: renamed from: a */
    public static C5559T0 m8143a(float f10, int i10) {
        float f11 = C10251l.f37627c;
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return new C5559T0(f10, f11, f10, f11);
    }

    /* JADX INFO: renamed from: b */
    public static C5559T0 m8144b(float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return new C5559T0(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: c */
    public static final float m8145c(InterfaceC5555R0 interfaceC5555R0, EnumC4300n enumC4300n) {
        return enumC4300n == EnumC4300n.Ltr ? interfaceC5555R0.mo8154b(enumC4300n) : interfaceC5555R0.mo8155c(enumC4300n);
    }

    /* JADX INFO: renamed from: d */
    public static final float m8146d(InterfaceC5555R0 interfaceC5555R0, EnumC4300n enumC4300n) {
        return enumC4300n == EnumC4300n.Ltr ? interfaceC5555R0.mo8155c(enumC4300n) : interfaceC5555R0.mo8154b(enumC4300n);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC4280i m8147e(InterfaceC4280i interfaceC4280i, InterfaceC5555R0 interfaceC5555R0) {
        return interfaceC4280i.mo6436d1(new C5557S0(interfaceC5555R0, new C5546M0(interfaceC5555R0, 0)));
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4280i m8148f(InterfaceC4280i interfaceC4280i, float f10) {
        return interfaceC4280i.mo6436d1(new C5542K0(f10, f10, f10, f10, new C2089Y0(3)));
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4280i m8149g(InterfaceC4280i interfaceC4280i, final float f10, final float f11) {
        return interfaceC4280i.mo6436d1(new C5542K0(f10, f11, f10, f11, new InterfaceC21233l() { // from class: S.N0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C21394I0 c21394i0 = (C21394I0) obj;
                c21394i0.getClass();
                C4292f c4292f = new C4292f(f10);
                C10082u c10082u = c21394i0.f69491a;
                c10082u.m14413c("horizontal", c4292f);
                c10082u.m14413c("vertical", new C4292f(f11));
                return Unit.f64582a;
            }
        }));
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC4280i m8150h(InterfaceC4280i interfaceC4280i, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return m8149g(interfaceC4280i, f10, f11);
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC4280i m8151i(InterfaceC4280i interfaceC4280i, final float f10, final float f11, final float f12, final float f13) {
        return interfaceC4280i.mo6436d1(new C5542K0(f10, f11, f12, f13, new InterfaceC21233l() { // from class: S.L0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C21394I0 c21394i0 = (C21394I0) obj;
                c21394i0.getClass();
                C4292f c4292f = new C4292f(f10);
                C10082u c10082u = c21394i0.f69491a;
                c10082u.m14413c(TtmlNode.START, c4292f);
                c10082u.m14413c("top", new C4292f(f11));
                c10082u.m14413c(TtmlNode.END, new C4292f(f12));
                c10082u.m14413c("bottom", new C4292f(f13));
                return Unit.f64582a;
            }
        }));
    }

    /* JADX INFO: renamed from: j */
    public static InterfaceC4280i m8152j(InterfaceC4280i interfaceC4280i, float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return m8151i(interfaceC4280i, f10, f11, f12, f13);
    }
}
