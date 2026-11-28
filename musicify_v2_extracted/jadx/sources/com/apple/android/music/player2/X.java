package com.apple.android.music.player2;

import H.C1182p0;
import S.O0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.U f47315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f47317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f47318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f47319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f47320h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f47321j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f47322k;
    public final /* synthetic */ String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f47323x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47324y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(InterfaceC7000t0 interfaceC7000t0, FullScreenVideoViewModel fullScreenVideoViewModel, H.U u9, String str, long j10, String str2, long j11, String str3, String str4, p308oi.a aVar, String str5, p308oi.a aVar2, InterfaceC7000t0 interfaceC7000t1) {
        super(2);
        this.f47313a = interfaceC7000t0;
        this.f47314b = fullScreenVideoViewModel;
        this.f47315c = u9;
        this.f47316d = str;
        this.f47317e = j10;
        this.f47318f = str2;
        this.f47319g = j11;
        this.f47320h = str3;
        this.f47321j = str4;
        this.f47322k = aVar;
        this.l = str5;
        this.f47323x = aVar2;
        this.f47324y = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f47313a.setValue(Unit.f62964a);
            interfaceC6988n2.P(1562767692);
            float f10 = ((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35822g;
            interfaceC6988n2.P(-2027801313);
            FullScreenVideoViewModel fullScreenVideoViewModel = this.f47314b;
            boolean disableScrubbing = fullScreenVideoViewModel.getDisableScrubbing();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            O0.i.a aVar = O0.i.a.f14365a;
            H.U u9 = this.f47315c;
            if (!disableScrubbing) {
                O0.i iVarB = u9.b(p252m1.D.b(aVar, this.f47316d), C1182p0.e(null, 3), C1182p0.f(null, 3));
                interfaceC6988n2.P(-2027788409);
                boolean zC = interfaceC6988n2.C(fullScreenVideoViewModel);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == c0912a) {
                    objA = new P(fullScreenVideoViewModel);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                float f11 = H.f47262a;
                H.a aVarA = H.a(p0.f47450b, p0.f47449a, this.f47317e, 0L, interfaceC6988n2, 56);
                interfaceC6988n2 = interfaceC6988n2;
                D0.a(iVarB, false, (p308oi.a) objA, aVarA, false, interfaceC6988n2, 48, 48);
            }
            interfaceC6988n2.J();
            boolean z10 = fullScreenVideoViewModel.isPauseDisplayed() && !fullScreenVideoViewModel.isPlaybackSuppressed();
            O0.i iVarB2 = u9.b(p252m1.D.b(aVar, this.f47318f), C1182p0.e(null, 3), C1182p0.f(null, 3));
            float f12 = H.f47262a;
            InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
            H.a aVarA2 = H.a(z10 ? p0.f47452d : p0.f47453e, p0.f47451c, this.f47317e, this.f47319g, interfaceC6988n3, 48);
            InterfaceC6988n interfaceC6988n4 = interfaceC6988n3;
            boolean z11 = !fullScreenVideoViewModel.isPlaybackSuppressed();
            interfaceC6988n4.P(-2027715057);
            boolean zC2 = interfaceC6988n4.C(fullScreenVideoViewModel);
            Object objA2 = interfaceC6988n4.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new Q(fullScreenVideoViewModel);
                interfaceC6988n4.t(objA2);
            }
            interfaceC6988n4.J();
            B.a(iVarB2, z10, aVarA2, (p308oi.a) objA2, z11, interfaceC6988n4, 0);
            interfaceC6988n4.P(-2027693018);
            if (!fullScreenVideoViewModel.getDisableScrubbing()) {
                O0.i iVarB3 = u9.b(p252m1.D.b(aVar, this.f47320h), C1182p0.e(null, 3), C1182p0.f(null, 3));
                interfaceC6988n4.P(-2027678741);
                boolean zC3 = interfaceC6988n4.C(fullScreenVideoViewModel);
                Object objA3 = interfaceC6988n4.A();
                if (zC3 || objA3 == c0912a) {
                    objA3 = new S(fullScreenVideoViewModel);
                    interfaceC6988n4.t(objA3);
                }
                interfaceC6988n4.J();
                H.a aVarA3 = H.a(p0.f47450b, p0.f47449a, this.f47317e, this.f47319g, interfaceC6988n4, 48);
                interfaceC6988n4 = interfaceC6988n4;
                D0.a(iVarB3, true, (p308oi.a) objA3, aVarA3, true, interfaceC6988n4, 24624, 32);
            }
            interfaceC6988n4.J();
            O0.i iVarJ = O0.j(p252m1.D.b(aVar, this.f47321j), 0.0f, f10, f10, f10, 1);
            InterfaceC7000t0 interfaceC7000t0 = this.f47324y;
            J.a(0, this.f47317e, u9.b(iVarJ, Y.b(interfaceC7000t0) ? C1182p0.e(null, 3) : C1182p0.e(null, 3).b(C1182p0.k(null, 3)), ((Boolean) interfaceC7000t0.getValue()).booleanValue() ? C1182p0.f(null, 3) : C1182p0.f(null, 3).b(C1182p0.l(null, 3))), this.f47322k, interfaceC6988n4);
            w0.a(0, this.f47317e, u9.b(O0.j(p252m1.D.b(aVar, this.l), f10, f10, 0.0f, f10, 4), ((Boolean) interfaceC7000t0.getValue()).booleanValue() ? C1182p0.e(null, 3) : C1182p0.e(null, 3).b(C1182p0.k(null, 3)), ((Boolean) interfaceC7000t0.getValue()).booleanValue() ? C1182p0.f(null, 3) : C1182p0.f(null, 3).b(C1182p0.l(null, 3))), this.f47323x, interfaceC6988n4);
            interfaceC6988n4.J();
        }
        return Unit.f62964a;
    }
}
