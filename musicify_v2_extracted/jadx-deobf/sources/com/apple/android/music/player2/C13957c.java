package com.apple.android.music.player2;

import kotlin.Unit;
import p032Ba.C0287J;
import p032Ba.C0288K;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13957c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenVideoActivity f48661a;

    public C13957c(FullScreenVideoActivity fullScreenVideoActivity) {
        this.f48661a = fullScreenVideoActivity;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-838425546);
            FullScreenVideoActivity fullScreenVideoActivity = this.f48661a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(fullScreenVideoActivity);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C0287J(fullScreenVideoActivity, 5);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-838405404);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(fullScreenVideoActivity);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0288K(fullScreenVideoActivity, 3);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C13951Y.m17546a(interfaceC21222a, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 0);
            C13995v.m17559b(interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
