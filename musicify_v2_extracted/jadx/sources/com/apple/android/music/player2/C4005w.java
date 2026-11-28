package com.apple.android.music.player2;

import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.Y0;
import U.InterfaceC2404d;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.R1;
import p446w0.S5;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: com.apple.android.music.player2.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4005w implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnumC3996m[] f47479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<l0, Integer, Unit> f47480b;

    /* JADX WARN: Multi-variable type inference failed */
    public C4005w(EnumC3996m[] enumC3996mArr, p308oi.p<? super l0, ? super Integer, Unit> pVar) {
        this.f47479a = enumC3996mArr;
        this.f47480b = pVar;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        InterfaceC2404d items = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        kotlin.jvm.internal.l.g(items, "$this$items");
        if ((iIntValue2 & 48) == 0) {
            iIntValue2 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if ((iIntValue2 & BR.footerAction) == 144 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            EnumC3996m enumC3996m = this.f47479a[iIntValue];
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            interfaceC6988n2.P(1673868896);
            p308oi.p<l0, Integer, Unit> pVar = this.f47480b;
            boolean zO = interfaceC6988n2.O(pVar) | interfaceC6988n2.O(enumC3996m);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new L1.i(pVar, 3, enumC3996m);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarC = K.U.c(iVarE, false, null, null, (p308oi.a) objA, 15);
            C2047a1 c2047a1A = Y0.a(C2057e.f18737g, O0.c.a.f14349k, interfaceC6988n2, 54);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC2 = O0.h.c(iVarC, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            String strS = O1.q.s(interfaceC6988n2, enumC3996m.getTitle());
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2);
            E1 e10 = Rb.n.f17009d;
            S5.b(strS, null, ((p036bc.a) interfaceC6988n2.y(e10)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, xD, interfaceC6988n2, 0, 0, 131066);
            R1.c(p411u1.f.b(enumC3996m.e(), interfaceC6988n2, 6), O1.q.s(interfaceC6988n2, enumC3996m.getTitle()), null, ((p036bc.a) interfaceC6988n2.y(e10)).f35667z, interfaceC6988n2, 0, 4);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
