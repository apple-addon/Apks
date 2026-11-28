package com.apple.android.music.ui.modal;

import K.C1565w;
import S.C2062f1;
import S.C2076l;
import V0.C2558y;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<EnumC4126u0> f50726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f50727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f50728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f50729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50730f;

    public L0(p308oi.a aVar, p482xh.Q q2, long j10, H0.h hVar, float f10, p308oi.a aVar2) {
        this.f50725a = aVar;
        this.f50726b = q2;
        this.f50727c = j10;
        this.f50728d = hVar;
        this.f50729e = f10;
        this.f50730f = aVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            View view = (View) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29976f);
            interfaceC6988n2.P(1631190871);
            boolean zC = interfaceC6988n2.C(view);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new R4.i(view, 9);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p506z0.V.c(view, (p308oi.l) objA, interfaceC6988n2);
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarD = C2062f1.d(aVar, 1.0f);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarD, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            O0.i iVarD2 = C2062f1.d(aVar, 1.0f);
            p446w0.A a10 = p446w0.A.f77935a;
            O0.i iVarB = C1565w.b(iVarD2, p446w0.A.b(interfaceC6988n2), V0.a0.f23213a);
            interfaceC6988n2.P(579098022);
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = H4.b.b(interfaceC6988n2);
            }
            interfaceC6988n2.J();
            C2076l.a(K.U.b(iVarB, (Q.k) objA2, null, false, null, this.f50725a, 28), interfaceC6988n2, 0);
            p482xh.P pD = p482xh.N.d(this.f50726b, interfaceC6988n2);
            long j10 = C2558y.f23310h;
            p482xh.N.a(pD, H0.i.c(-871494080, true, new J0(this.f50728d, this.f50729e, this.f50730f), interfaceC6988n2), null, 0.0f, null, this.f50727c, 0L, 0.0f, 0.0f, T.f50777a, false, null, null, j10, 0L, T.f50778b, interfaceC6988n2, 805306416, 199680, 24028);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
