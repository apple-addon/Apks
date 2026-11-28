package com.apple.android.music.onboarding.fragments;

import android.os.Bundle;
import kotlin.Unit;
import p064Ck.C0685d0;
import p345Q9.C4769m;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.onboarding.fragments.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13445a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WhatsNewAndGDPRFragment f46940a;

    public C13445a(WhatsNewAndGDPRFragment whatsNewAndGDPRFragment) {
        this.f46940a = whatsNewAndGDPRFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            WhatsNewAndGDPRFragment whatsNewAndGDPRFragment = this.f46940a;
            Bundle arguments = whatsNewAndGDPRFragment.getArguments();
            boolean z10 = arguments != null ? arguments.getBoolean("needs_privacy_acceptance", false) : false;
            Bundle arguments2 = whatsNewAndGDPRFragment.getArguments();
            boolean z11 = arguments2 != null ? arguments2.getBoolean("show_whats_new", false) : false;
            Bundle arguments3 = whatsNewAndGDPRFragment.getArguments();
            boolean z12 = arguments3 != null ? arguments3.getBoolean("debug_ui_mode", false) : false;
            interfaceC25604n2.mo31810P(1816944130);
            boolean zMo31797C = interfaceC25604n2.mo31797C(whatsNewAndGDPRFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0685d0(whatsNewAndGDPRFragment, 2);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C4769m.m7043b(z11, z10, z12, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
