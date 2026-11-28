package p293O;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0687e0;
import p170I.C2075R0;
import p170I.C2156v0;
import p170I.InterfaceC2125l;
import p170I.InterfaceC2164y;
import p212K.EnumC2970O0;
import p235L1.C3437g;
import p292Nj.C4054H;
import p389Sb.C5827A4;
import p389Sb.EnumC5841C4;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: O.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4224k {
    /* JADX INFO: renamed from: a */
    public static final Object m6380a(C4239p c4239p, float f10, InterfaceC4197b interfaceC4197b, InterfaceC4190Y interfaceC4190Y, Object obj, InterfaceC2125l interfaceC2125l, AbstractC18781i abstractC18781i) {
        Object objM3531a;
        float fMo6361c = interfaceC4190Y.mo6361c(obj);
        C19961C c19961c = new C19961C();
        c19961c.f64584a = Float.isNaN(c4239p.f14348j.mo31756a()) ? 0.0f : c4239p.f14348j.mo31756a();
        if (!Float.isNaN(fMo6361c)) {
            float f11 = c19961c.f64584a;
            if (f11 != fMo6361c && (objM3531a = C2156v0.m3531a(f11, fMo6361c, f10, interfaceC2125l, new C3437g(interfaceC4197b, 1, c19961c), abstractC18781i)) == EnumC18475a.COROUTINE_SUSPENDED) {
                return objM3531a;
            }
        }
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m6381b(C0687e0 c0687e0, C4233n.a aVar, AbstractC18775c abstractC18775c) {
        C4215h c4215h;
        if (abstractC18775c instanceof C4215h) {
            c4215h = (C4215h) abstractC18775c;
            int i10 = c4215h.f14183b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4215h.f14183b = i10 - Integer.MIN_VALUE;
            } else {
                c4215h = new C4215h(abstractC18775c);
            }
        } else {
            c4215h = new C4215h(abstractC18775c);
        }
        Object obj = c4215h.f14182a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4215h.f14183b;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                C4218i c4218i = new C4218i(c0687e0, aVar, null);
                c4215h.f14183b = 1;
                if (C4054H.m6146e(c4218i, c4215h) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
        } catch (C4194a unused) {
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: c */
    public static Object m6382c(C4239p c4239p, EnumC5841C4 enumC5841C4, AbstractC18781i abstractC18781i) {
        C2075R0 c2075r0;
        if (c4239p.m6415d()) {
            c2075r0 = c4239p.f14342d;
            if (c2075r0 == null) {
                C19981l.m26531m("snapAnimationSpec");
                throw null;
            }
        } else {
            c2075r0 = C4200c.f14133a;
        }
        Object objM6412a = c4239p.m6412a(enumC5841C4, EnumC2970O0.Default, new C4206e(c4239p, c2075r0, null), abstractC18781i);
        return objM6412a == EnumC18475a.COROUTINE_SUSPENDED ? objM6412a : Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m6383d(C4239p c4239p, Object obj, InterfaceC2125l interfaceC2125l, InterfaceC2164y interfaceC2164y, AbstractC18775c abstractC18775c) {
        C4209f c4209f;
        C19961C c19961c;
        if (abstractC18775c instanceof C4209f) {
            c4209f = (C4209f) abstractC18775c;
            int i10 = c4209f.f14169c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4209f.f14169c = i10 - Integer.MIN_VALUE;
            } else {
                c4209f = new C4209f(abstractC18775c);
            }
        } else {
            c4209f = new C4209f(abstractC18775c);
        }
        Object obj2 = c4209f.f14168b;
        Object obj3 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4209f.f14169c;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            C19961C c19961c2 = new C19961C();
            c19961c2.f64584a = 0.0f;
            InterfaceC21239r c4212g = new C4212g(c4239p, interfaceC2125l, c19961c2, interfaceC2164y, null);
            c4209f.f14167a = c19961c2;
            c4209f.f14169c = 1;
            if (c4239p.m6412a(obj, EnumC2970O0.Default, c4212g, c4209f) == obj3) {
                return obj3;
            }
            c19961c = c19961c2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19961c = c4209f.f14167a;
            C8541r.m11034b(obj2);
        }
        return new Float(0.0f - c19961c.f64584a);
    }

    /* JADX INFO: renamed from: e */
    public static Object m6384e(C4239p c4239p, Object obj, C5827A4.a.C26023a c26023a) {
        C2075R0 c2075r0;
        InterfaceC2164y interfaceC2164y;
        if (c4239p.m6415d()) {
            c2075r0 = c4239p.f14342d;
            if (c2075r0 == null) {
                C19981l.m26531m("snapAnimationSpec");
                throw null;
            }
        } else {
            c2075r0 = C4200c.f14133a;
        }
        if (c4239p.m6415d()) {
            interfaceC2164y = c4239p.f14343e;
            if (interfaceC2164y == null) {
                C19981l.m26531m("decayAnimationSpec");
                throw null;
            }
        } else {
            interfaceC2164y = C4200c.f14134b;
        }
        return m6383d(c4239p, obj, c2075r0, interfaceC2164y, c26023a);
    }
}
