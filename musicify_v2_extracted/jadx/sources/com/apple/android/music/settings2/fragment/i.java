package com.apple.android.music.settings2.fragment;

import F7.C1126e;
import Sa.e0;
import Sb.S4;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<e0> f49548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1126e f49549b;

    public i(List list, C1126e c1126e) {
        this.f49548a = list;
        this.f49549b = c1126e;
    }

    @Override // p308oi.q
    public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
        i iVar = this;
        S.A GroupedSection = a10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(GroupedSection, "$this$GroupedSection");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            List<e0> list = iVar.f49548a;
            boolean z10 = false;
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    p042bi.o.z();
                    throw null;
                }
                e0 e0Var = (e0) obj;
                int i12 = i10;
                String str = e0Var.f19284b;
                interfaceC6988n2.P(1222032581);
                C1126e c1126e = iVar.f49549b;
                boolean zO = interfaceC6988n2.O(c1126e) | interfaceC6988n2.O(e0Var);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new com.apple.android.music.collection2.fragment.c(c1126e, 2, e0Var);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                S4.a(null, str, e0Var.f19285c, true, true, false, false, (p308oi.a) objA, null, null, interfaceC6988n2, 27648, 865);
                interfaceC6988n2.P(30202585);
                if (i12 != p042bi.o.s(list)) {
                    AccountSettingsSubscriptionFragmentKt.d(interfaceC6988n2, 0);
                }
                interfaceC6988n2.J();
                iVar = this;
                z10 = false;
                i10 = i11;
            }
        }
        return Unit.f62964a;
    }
}
