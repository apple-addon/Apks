package com.apple.android.music.settings2.fragment;

import F7.C1128g;
import Sa.d0;
import U.InterfaceC2404d;
import V0.e0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;
import p507z1.C7026n;
import p507z1.L;
import p507z1.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f49546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1128g f49547b;

    public h(d0 d0Var, C1128g c1128g) {
        this.f49546a = d0Var;
        this.f49547b = c1128g;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            AccountSettingsSubscriptionFragmentKt.g(interfaceC6988n2, 0);
            d0 d0Var = this.f49546a;
            if (d0Var.f19280h != null) {
                interfaceC6988n2.P(263244919);
                AccountSettingsSubscriptionFragmentKt.a(d0Var.f19280h, this.f49547b, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                String str = d0Var.f19281i;
                if (str != null) {
                    interfaceC6988n2.P(263477822);
                    interfaceC6988n2.P(1719297457);
                    int i10 = C7015c.f86345e;
                    C7015c c7015cA = C7026n.a(str, new S(new L(((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J, 0L, (D1.p) null, (D1.n) null, (D1.o) null, (D1.f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, K1.i.f9876c, (e0) null, 61438), 14), 4);
                    interfaceC6988n2.J();
                    AccountSettingsSubscriptionFragmentKt.e(c7015cA, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(263560468);
                    interfaceC6988n2.J();
                }
            }
        }
        return Unit.f62964a;
    }
}
