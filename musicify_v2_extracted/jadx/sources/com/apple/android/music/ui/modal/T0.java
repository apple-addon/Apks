package com.apple.android.music.ui.modal;

import I.C1231c;
import I.C1255o;
import S.C2062f1;
import S.C2076l;
import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p312p1.InterfaceC5645a1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class T0 implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f50781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f50783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ T0.A f50784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f50785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f50786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5645a1 f50787g;

    /* JADX WARN: Multi-variable type inference failed */
    public T0(p308oi.a<Unit> aVar, InterfaceC7000t0<String> interfaceC7000t0, p308oi.l<? super String, Unit> lVar, T0.A a10, String str, C1231c<Float, C1255o> c1231c, InterfaceC5645a1 interfaceC5645a1) {
        this.f50781a = aVar;
        this.f50782b = interfaceC7000t0;
        this.f50783c = lVar;
        this.f50784d = a10;
        this.f50785e = str;
        this.f50786f = c1231c;
        this.f50787g = interfaceC5645a1;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        S.A AppleAlertDialog = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(AppleAlertDialog, "$this$AppleAlertDialog");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(AppleAlertDialog) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarJ = S.O0.j(AppleAlertDialog.b(aVar, O0.c.a.f14351n), 0.0f, X0.f50827f, 0.0f, X0.f50826e, 5);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarJ, interfaceC6988n2);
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
            InterfaceC7000t0<String> interfaceC7000t0 = this.f50782b;
            String value = interfaceC7000t0.getValue();
            interfaceC6988n2.P(1185083395);
            boolean zO = interfaceC6988n2.O(interfaceC7000t0);
            p308oi.l<String, Unit> lVar = this.f50783c;
            boolean zO2 = zO | interfaceC6988n2.O(lVar);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO2 || objA == c0912a) {
                objA = new Q5.c(lVar, 4, interfaceC7000t0);
                interfaceC6988n2.t(objA);
            }
            p308oi.l lVar2 = (p308oi.l) objA;
            interfaceC6988n2.J();
            O0.i iVarD = R6.b.d(C2062f1.n(aVar, 1), 0.0f);
            T0.A a11 = this.f50784d;
            O0.i iVarB = ExtensionsKt.b(T0.D.a(iVarD, a11), "pin_input", interfaceC6988n2);
            interfaceC6988n2.P(1185102279);
            String str = this.f50785e;
            boolean zO3 = interfaceC6988n2.O(str);
            Object objA2 = interfaceC6988n2.A();
            if (zO3 || objA2 == c0912a) {
                objA2 = new Ba.W(str, 8);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            p024b0.J.b(value, lVar2, p447w1.v.b(iVarB, false, (p308oi.l) objA2), false, null, new p024b0.T0(0, 3, 0, 121), null, false, 0, 0, null, null, null, null, null, interfaceC6988n2, 0, 0, 65464);
            int length = interfaceC7000t0.getValue().length();
            interfaceC6988n2.P(1185134489);
            C1231c<Float, C1255o> c1231c = this.f50786f;
            boolean zC = interfaceC6988n2.C(c1231c);
            Object objA3 = interfaceC6988n2.A();
            if (zC || objA3 == c0912a) {
                objA3 = new Ba.X(c1231c, 8);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            O0.i iVarA = S.D0.a(aVar, (p308oi.l) objA3);
            interfaceC6988n2.P(1185140041);
            InterfaceC5645a1 interfaceC5645a1 = this.f50787g;
            boolean zO4 = interfaceC6988n2.O(interfaceC5645a1);
            Object objA4 = interfaceC6988n2.A();
            if (zO4 || objA4 == c0912a) {
                objA4 = new Ck.E(a11, 4, interfaceC5645a1);
                interfaceC6988n2.t(objA4);
            }
            interfaceC6988n2.J();
            X0.b(K.U.c(iVarA, false, null, null, (p308oi.a) objA4, 15), interfaceC6988n2, length, 0);
            interfaceC6988n2.u();
            p014ac.b.a(O1.q.s(interfaceC6988n2, R.string.cancel), this.f50781a, AppleAlertDialog.b(aVar, O0.c.a.f14352o), 0L, null, interfaceC6988n2, 0, 24);
        }
        return Unit.f62964a;
    }
}
