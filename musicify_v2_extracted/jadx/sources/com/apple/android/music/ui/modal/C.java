package com.apple.android.music.ui.modal;

import S.C2062f1;
import Sb.P2;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f50658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<e1> f50659b;

    public C(b1 b1Var, List<e1> list) {
        this.f50658a = b1Var;
        this.f50659b = list;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            b1 b1Var = this.f50658a;
            if (b1Var != null) {
                interfaceC6988n2.P(-2130369711);
                D.b(S.O0.g(aVar, ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35822g, H.f50680a), b1Var, interfaceC6988n2, 0);
                J.a(null, interfaceC6988n2, 0);
                X x10 = b1Var.f50854c;
                if (x10 != null) {
                    D.c(x10, interfaceC6988n2, 0);
                    J.a(null, interfaceC6988n2, 0);
                }
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-2129713968);
                E1.M.c(C2062f1.f(aVar, H.f50688i), interfaceC6988n2);
                interfaceC6988n2.J();
            }
            List<e1> list = this.f50659b;
            List<e1> list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                P2.a(list, interfaceC6988n2, 0);
                J.a(null, interfaceC6988n2, 0);
            }
        }
        return Unit.f62964a;
    }
}
