package com.apple.android.music.library3;

import S.C2062f1;
import U5.C2449x;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p312p1.C5675o0;
import p506z0.C7004v0;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3714u0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2449x f44787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q7.e f44788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.U0 f44789c;

    public C3714u0(C2449x c2449x, Q7.e eVar, com.apple.android.music.collection.mediaapi.fragment.U0 u9) {
        this.f44787a = c2449x;
        this.f44788b = eVar;
        this.f44789c = u9;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A Card = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i iVarE = C2062f1.e(C2062f1.v(O0.i.a.f14365a, null, 3), 1.0f);
            interfaceC6988n2.P(-1003410150);
            interfaceC6988n2.P(212064437);
            interfaceC6988n2.J();
            O1.c cVar = (O1.c) interfaceC6988n2.y(C5675o0.f67966h);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new U1.F(cVar);
                interfaceC6988n2.t(objA);
            }
            U1.F f10 = (U1.F) objA;
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = new U1.n();
                interfaceC6988n2.t(objA2);
            }
            U1.n nVar = (U1.n) objA2;
            Object objA3 = interfaceC6988n2.A();
            if (objA3 == c0912a) {
                objA3 = C4.f.h(Boolean.FALSE);
                interfaceC6988n2.t(objA3);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
            Object objA4 = interfaceC6988n2.A();
            if (objA4 == c0912a) {
                objA4 = new U1.q(nVar);
                interfaceC6988n2.t(objA4);
            }
            U1.q qVar = (U1.q) objA4;
            Object objA5 = interfaceC6988n2.A();
            if (objA5 == c0912a) {
                p506z0.C0 c10 = new p506z0.C0(Unit.f62964a, C7004v0.f86196a);
                interfaceC6988n2.t(c10);
                objA5 = c10;
            }
            InterfaceC7000t0 interfaceC7000t1 = (InterfaceC7000t0) objA5;
            boolean zC = interfaceC6988n2.C(f10) | interfaceC6988n2.e(BR.isSwipingActionSupported);
            Object objA6 = interfaceC6988n2.A();
            if (zC || objA6 == c0912a) {
                objA6 = new C3707q0(interfaceC7000t1, f10, qVar, interfaceC7000t0);
                interfaceC6988n2.t(objA6);
            }
            InterfaceC5434a0 interfaceC5434a0 = (InterfaceC5434a0) objA6;
            Object objA7 = interfaceC6988n2.A();
            if (objA7 == c0912a) {
                objA7 = new C3708r0(interfaceC7000t0, qVar);
                interfaceC6988n2.t(objA7);
            }
            p308oi.a aVar = (p308oi.a) objA7;
            boolean zC2 = interfaceC6988n2.C(f10);
            Object objA8 = interfaceC6988n2.A();
            if (zC2 || objA8 == c0912a) {
                objA8 = new C3710s0(f10);
                interfaceC6988n2.t(objA8);
            }
            p252m1.L.a(p447w1.v.b(iVarE, false, (p308oi.l) objA8), H0.i.c(1200550679, true, new C3712t0(interfaceC7000t1, nVar, aVar, this.f44787a, this.f44788b, this.f44789c), interfaceC6988n2), interfaceC5434a0, interfaceC6988n2, 48);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
