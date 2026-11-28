package com.apple.android.music.player2;

import kotlin.Unit;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p377S.C5550O0;
import p757m1.C20464D;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23530a;
import p920w0.C23890D4;
import p963y0.C25234M;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25620s0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13958c0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenVideoViewModel f48662a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f48663b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f48664c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f48665d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25620s0 f48666e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f48667f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25516D1<C4292f> f48668g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f48669h;

    public C13958c0(FullScreenVideoViewModel fullScreenVideoViewModel, String str, float f10, InterfaceC25623t0 interfaceC25623t0, InterfaceC25620s0 interfaceC25620s0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25516D1 interfaceC25516D1, InterfaceC25623t0 interfaceC25623t2) {
        this.f48662a = fullScreenVideoViewModel;
        this.f48663b = str;
        this.f48664c = f10;
        this.f48665d = interfaceC25623t0;
        this.f48666e = interfaceC25620s0;
        this.f48667f = interfaceC25623t1;
        this.f48668g = interfaceC25516D1;
        this.f48669h = interfaceC25623t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        long totalDurationMillis;
        InterfaceC25516D1<C4292f> interfaceC25516D1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            FullScreenVideoViewModel fullScreenVideoViewModel = this.f48662a;
            boolean z10 = !fullScreenVideoViewModel.getDisableScrubbing();
            long totalDurationMillis2 = fullScreenVideoViewModel.getTotalDurationMillis();
            if (totalDurationMillis2 < 1) {
                totalDurationMillis2 = 1;
            }
            InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f48665d;
            boolean zBooleanValue = interfaceC25623t0.getValue().booleanValue();
            InterfaceC25620s0 interfaceC25620s0 = this.f48666e;
            if (zBooleanValue) {
                totalDurationMillis = interfaceC25620s0.mo31952m();
            } else {
                totalDurationMillis = fullScreenVideoViewModel.getDisableScrubbing() ? fullScreenVideoViewModel.getTotalDurationMillis() : ((Number) this.f48667f.getValue()).longValue();
            }
            float f10 = totalDurationMillis / totalDurationMillis2;
            C23530a c23530a = new C23530a(0.0f, 1.0f);
            InterfaceC4280i interfaceC4280iM27011b = C20464D.m27011b(InterfaceC4280i.a.f14547a, this.f48663b);
            float f11 = 2;
            float f12 = this.f48664c - (C25234M.f86170l / f11);
            InterfaceC25516D1<C4292f> interfaceC25516D2 = this.f48668g;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM27011b, (interfaceC25516D2.getValue().f14580a / f11) + f12, 0.0f, (interfaceC25516D2.getValue().f14580a / f11) + f12, (interfaceC25516D2.getValue().f14580a - C13938K.f48553b) / f11, 2);
            interfaceC25604n2.mo31810P(-1379317433);
            boolean zMo31797C = interfaceC25604n2.mo31797C(fullScreenVideoViewModel) | interfaceC25604n2.mo31816f(totalDurationMillis2);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                interfaceC25516D1 = interfaceC25516D2;
                C13952Z c13952z = new C13952Z(fullScreenVideoViewModel, totalDurationMillis2, interfaceC25623t0, this.f48669h, this.f48666e);
                interfaceC25604n2.mo31830t(c13952z);
                objMo31795A = c13952z;
            } else {
                interfaceC25516D1 = interfaceC25516D2;
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1379283094);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(fullScreenVideoViewModel);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C13954a0(fullScreenVideoViewModel, interfaceC25620s0, interfaceC25623t0);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C23890D4.m30277a(f10, interfaceC21233l, interfaceC4280iM8152j, z10, (InterfaceC21222a) objMo31795A2, null, null, 0, C13955b.f48657a, C1853i.m3073c(-809616150, true, new C13956b0(z10, interfaceC25516D1), interfaceC25604n2), c23530a, interfaceC25604n2, 905969664, 0, 224);
        }
        return Unit.f64582a;
    }
}
