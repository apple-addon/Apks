package com.apple.android.music.player2;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p150H.C1824p0;
import p150H.InterfaceC1775U;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p568bc.C9927l;
import p757m1.C20464D;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13950X extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f48594a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ FullScreenVideoViewModel f48595b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC1775U f48596c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f48597d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f48598e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f48599f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long f48600g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f48601h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f48602j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21222a f48603k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f48604l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC21222a f48605x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC25623t0 f48606y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13950X(InterfaceC25623t0 interfaceC25623t0, FullScreenVideoViewModel fullScreenVideoViewModel, InterfaceC1775U interfaceC1775U, String str, long j10, String str2, long j11, String str3, String str4, InterfaceC21222a interfaceC21222a, String str5, InterfaceC21222a interfaceC21222a2, InterfaceC25623t0 interfaceC25623t1) {
        super(2);
        this.f48594a = interfaceC25623t0;
        this.f48595b = fullScreenVideoViewModel;
        this.f48596c = interfaceC1775U;
        this.f48597d = str;
        this.f48598e = j10;
        this.f48599f = str2;
        this.f48600g = j11;
        this.f48601h = str3;
        this.f48602j = str4;
        this.f48603k = interfaceC21222a;
        this.f48604l = str5;
        this.f48605x = interfaceC21222a2;
        this.f48606y = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f48594a.setValue(Unit.f64582a);
            interfaceC25604n2.mo31810P(1562767692);
            float f10 = ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36375g;
            interfaceC25604n2.mo31810P(-2027801313);
            FullScreenVideoViewModel fullScreenVideoViewModel = this.f48595b;
            boolean disableScrubbing = fullScreenVideoViewModel.getDisableScrubbing();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC1775U interfaceC1775U = this.f48596c;
            if (!disableScrubbing) {
                InterfaceC4280i interfaceC4280iMo3006b = interfaceC1775U.mo3006b(C20464D.m27011b(aVar, this.f48597d), C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3));
                interfaceC25604n2.mo31810P(-2027788409);
                boolean zMo31797C = interfaceC25604n2.mo31797C(fullScreenVideoViewModel);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C13943P(fullScreenVideoViewModel);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                float f11 = C13935H.f48542a;
                C13935H.a aVarM17544a = C13935H.m17544a(C13984p0.f48737b, C13984p0.f48736a, this.f48598e, 0L, interfaceC25604n2, 56);
                interfaceC25604n2 = interfaceC25604n2;
                C13914D0.m17531a(interfaceC4280iMo3006b, false, (InterfaceC21222a) objMo31795A, aVarM17544a, false, interfaceC25604n2, 48, 48);
            }
            interfaceC25604n2.mo31804J();
            boolean z10 = fullScreenVideoViewModel.isPauseDisplayed() && !fullScreenVideoViewModel.isPlaybackSuppressed();
            InterfaceC4280i interfaceC4280iMo3006b2 = interfaceC1775U.mo3006b(C20464D.m27011b(aVar, this.f48599f), C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3));
            float f12 = C13935H.f48542a;
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
            C13935H.a aVarM17544a2 = C13935H.m17544a(z10 ? C13984p0.f48739d : C13984p0.f48740e, C13984p0.f48738c, this.f48598e, this.f48600g, interfaceC25604n3, 48);
            InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
            boolean z11 = !fullScreenVideoViewModel.isPlaybackSuppressed();
            interfaceC25604n4.mo31810P(-2027715057);
            boolean zMo31797C2 = interfaceC25604n4.mo31797C(fullScreenVideoViewModel);
            Object objMo31795A2 = interfaceC25604n4.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C13944Q(fullScreenVideoViewModel);
                interfaceC25604n4.mo31830t(objMo31795A2);
            }
            interfaceC25604n4.mo31804J();
            C13909B.m17530a(interfaceC4280iMo3006b2, z10, aVarM17544a2, (InterfaceC21222a) objMo31795A2, z11, interfaceC25604n4, 0);
            interfaceC25604n4.mo31810P(-2027693018);
            if (!fullScreenVideoViewModel.getDisableScrubbing()) {
                InterfaceC4280i interfaceC4280iMo3006b3 = interfaceC1775U.mo3006b(C20464D.m27011b(aVar, this.f48601h), C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3));
                interfaceC25604n4.mo31810P(-2027678741);
                boolean zMo31797C3 = interfaceC25604n4.mo31797C(fullScreenVideoViewModel);
                Object objMo31795A3 = interfaceC25604n4.mo31795A();
                if (zMo31797C3 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C13945S(fullScreenVideoViewModel);
                    interfaceC25604n4.mo31830t(objMo31795A3);
                }
                interfaceC25604n4.mo31804J();
                C13935H.a aVarM17544a3 = C13935H.m17544a(C13984p0.f48737b, C13984p0.f48736a, this.f48598e, this.f48600g, interfaceC25604n4, 48);
                interfaceC25604n4 = interfaceC25604n4;
                C13914D0.m17531a(interfaceC4280iMo3006b3, true, (InterfaceC21222a) objMo31795A3, aVarM17544a3, true, interfaceC25604n4, 24624, 32);
            }
            interfaceC25604n4.mo31804J();
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C20464D.m27011b(aVar, this.f48602j), 0.0f, f10, f10, f10, 1);
            InterfaceC25623t0 interfaceC25623t0 = this.f48606y;
            C13937J.m17545a(0, this.f48598e, interfaceC1775U.mo3006b(interfaceC4280iM8152j, C13951Y.m17547b(interfaceC25623t0) ? C1824p0.m3042e(null, 3) : C1824p0.m3042e(null, 3).m2991b(C1824p0.m3048k(null, 3)), ((Boolean) interfaceC25623t0.getValue()).booleanValue() ? C1824p0.m3043f(null, 3) : C1824p0.m3043f(null, 3).m2993b(C1824p0.m3049l(null, 3))), this.f48603k, interfaceC25604n4);
            C13998w0.m17560a(0, this.f48598e, interfaceC1775U.mo3006b(C5550O0.m8152j(C20464D.m27011b(aVar, this.f48604l), f10, f10, 0.0f, f10, 4), ((Boolean) interfaceC25623t0.getValue()).booleanValue() ? C1824p0.m3042e(null, 3) : C1824p0.m3042e(null, 3).m2991b(C1824p0.m3048k(null, 3)), ((Boolean) interfaceC25623t0.getValue()).booleanValue() ? C1824p0.m3043f(null, 3) : C1824p0.m3043f(null, 3).m2993b(C1824p0.m3049l(null, 3))), this.f48605x, interfaceC25604n4);
            interfaceC25604n4.mo31804J();
        }
        return Unit.f64582a;
    }
}
