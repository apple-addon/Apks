package com.apple.android.music.onboarding.fragments;

import Ck.d0;
import Q9.m;
import android.os.Bundle;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WhatsNewAndGDPRFragment f45690a;

    public a(WhatsNewAndGDPRFragment whatsNewAndGDPRFragment) {
        this.f45690a = whatsNewAndGDPRFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            WhatsNewAndGDPRFragment whatsNewAndGDPRFragment = this.f45690a;
            Bundle arguments = whatsNewAndGDPRFragment.getArguments();
            boolean z10 = arguments != null ? arguments.getBoolean("needs_privacy_acceptance", false) : false;
            Bundle arguments2 = whatsNewAndGDPRFragment.getArguments();
            boolean z11 = arguments2 != null ? arguments2.getBoolean("show_whats_new", false) : false;
            Bundle arguments3 = whatsNewAndGDPRFragment.getArguments();
            boolean z12 = arguments3 != null ? arguments3.getBoolean("debug_ui_mode", false) : false;
            interfaceC6988n2.P(1816944130);
            boolean zC = interfaceC6988n2.C(whatsNewAndGDPRFragment);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new d0(whatsNewAndGDPRFragment, 2);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            m.b(z11, z10, z12, (p308oi.a) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
