package com.apple.android.music.player2;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.EnumC4300n;
import p757m1.C20464D;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p920w0.C24019W1;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25620s0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13966g0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f48700a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f48701b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f48702c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0 f48703d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25620s0 f48704e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0 f48705f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ FullScreenVideoViewModel f48706g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f48707h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f48708j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC25516D1 f48709k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC25623t0 f48710l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13966g0(InterfaceC25623t0 interfaceC25623t0, String str, String str2, InterfaceC25623t0 interfaceC25623t1, InterfaceC25620s0 interfaceC25620s0, InterfaceC25623t0 interfaceC25623t2, FullScreenVideoViewModel fullScreenVideoViewModel, String str3, float f10, InterfaceC25516D1 interfaceC25516D1, InterfaceC25623t0 interfaceC25623t3) {
        super(2);
        this.f48700a = interfaceC25623t0;
        this.f48701b = str;
        this.f48702c = str2;
        this.f48703d = interfaceC25623t1;
        this.f48704e = interfaceC25620s0;
        this.f48705f = interfaceC25623t2;
        this.f48706g = fullScreenVideoViewModel;
        this.f48707h = str3;
        this.f48708j = f10;
        this.f48709k = interfaceC25516D1;
        this.f48710l = interfaceC25623t3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f48700a.setValue(Unit.f64582a);
            interfaceC25604n2.mo31810P(1368859021);
            InterfaceC25623t0 interfaceC25623t0 = this.f48703d;
            long jMo31952m = ((Boolean) interfaceC25623t0.getValue()).booleanValue() ? this.f48704e.mo31952m() : ((Number) this.f48705f.getValue()).longValue();
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C13970i0.m17549a(C20464D.m27011b(aVar, this.f48701b), jMo31952m, interfaceC25604n2, 0);
            C13988r0.m17556a(C20464D.m27011b(aVar, this.f48702c), jMo31952m, interfaceC25604n2, 0);
            C25520F.m31682b(new C25545P0[]{C24019W1.f80496c.mo31680b(new C4292f(Float.NaN)), C21471o0.f69657n.mo31680b(EnumC4300n.Ltr)}, C1853i.m3073c(-1960438137, true, new C13958c0(this.f48706g, this.f48707h, this.f48708j, interfaceC25623t0, this.f48704e, this.f48705f, this.f48709k, this.f48710l), interfaceC25604n2), interfaceC25604n2, 56);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
