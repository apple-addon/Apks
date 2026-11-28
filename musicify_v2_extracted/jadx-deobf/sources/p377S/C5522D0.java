package p377S;

import bi.C10082u;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21233l;
import p808p1.C21394I0;

/* JADX INFO: renamed from: S.D0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5522D0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m8127a(InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super InterfaceC4289c, C4296j> interfaceC21233l) {
        return interfaceC4280i.mo6436d1(new C5531G0(interfaceC21233l, new C5516B0(interfaceC21233l, 0)));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [S.C0] */
    /* JADX INFO: renamed from: b */
    public static final InterfaceC4280i m8128b(InterfaceC4280i interfaceC4280i, final float f10, final float f11) {
        return interfaceC4280i.mo6436d1(new C5513A0(f10, f11, new InterfaceC21233l() { // from class: S.C0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C21394I0 c21394i0 = (C21394I0) obj;
                c21394i0.getClass();
                C4292f c4292f = new C4292f(f10);
                C10082u c10082u = c21394i0.f69491a;
                c10082u.m14413c("x", c4292f);
                c10082u.m14413c("y", new C4292f(f11));
                return Unit.f64582a;
            }
        }));
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4280i m8129c(InterfaceC4280i interfaceC4280i, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return m8128b(interfaceC4280i, f10, f11);
    }
}
