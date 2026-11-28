package com.apple.android.music.player2;

import S.O0;
import kotlin.Unit;
import p446w0.D4;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6998s0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3985c0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f47379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f47380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6998s0 f47381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ D1<O1.f> f47383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f47384h;

    public C3985c0(FullScreenVideoViewModel fullScreenVideoViewModel, String str, float f10, InterfaceC7000t0 interfaceC7000t0, InterfaceC6998s0 interfaceC6998s0, InterfaceC7000t0 interfaceC7000t1, D1 d10, InterfaceC7000t0 interfaceC7000t2) {
        this.f47377a = fullScreenVideoViewModel;
        this.f47378b = str;
        this.f47379c = f10;
        this.f47380d = interfaceC7000t0;
        this.f47381e = interfaceC6998s0;
        this.f47382f = interfaceC7000t1;
        this.f47383g = d10;
        this.f47384h = interfaceC7000t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        long totalDurationMillis;
        D1<O1.f> d10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            FullScreenVideoViewModel fullScreenVideoViewModel = this.f47377a;
            boolean z10 = !fullScreenVideoViewModel.getDisableScrubbing();
            long totalDurationMillis2 = fullScreenVideoViewModel.getTotalDurationMillis();
            if (totalDurationMillis2 < 1) {
                totalDurationMillis2 = 1;
            }
            InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f47380d;
            boolean zBooleanValue = interfaceC7000t0.getValue().booleanValue();
            InterfaceC6998s0 interfaceC6998s0 = this.f47381e;
            if (zBooleanValue) {
                totalDurationMillis = interfaceC6998s0.m();
            } else {
                totalDurationMillis = fullScreenVideoViewModel.getDisableScrubbing() ? fullScreenVideoViewModel.getTotalDurationMillis() : ((Number) this.f47382f.getValue()).longValue();
            }
            float f10 = totalDurationMillis / totalDurationMillis2;
            p425ui.a aVar = new p425ui.a(0.0f, 1.0f);
            O0.i iVarB = p252m1.D.b(O0.i.a.f14365a, this.f47378b);
            float f11 = 2;
            float f12 = this.f47379c - (p486y0.M.l / f11);
            D1<O1.f> d11 = this.f47383g;
            O0.i iVarJ = O0.j(iVarB, (d11.getValue().f14397a / f11) + f12, 0.0f, (d11.getValue().f14397a / f11) + f12, (d11.getValue().f14397a - K.f47273b) / f11, 2);
            interfaceC6988n2.P(-1379317433);
            boolean zC = interfaceC6988n2.C(fullScreenVideoViewModel) | interfaceC6988n2.f(totalDurationMillis2);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                d10 = d11;
                Z z11 = new Z(fullScreenVideoViewModel, totalDurationMillis2, interfaceC7000t0, this.f47384h, this.f47381e);
                interfaceC6988n2.t(z11);
                objA = z11;
            } else {
                d10 = d11;
            }
            p308oi.l lVar = (p308oi.l) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1379283094);
            boolean zC2 = interfaceC6988n2.C(fullScreenVideoViewModel);
            Object objA2 = interfaceC6988n2.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new C3981a0(fullScreenVideoViewModel, interfaceC6998s0, interfaceC7000t0);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            D4.a(f10, lVar, iVarJ, z10, (p308oi.a) objA2, null, null, 0, C3982b.f47372a, H0.i.c(-809616150, true, new C3983b0(z10, d10), interfaceC6988n2), aVar, interfaceC6988n2, 905969664, 0, 224);
        }
        return Unit.f62964a;
    }
}
