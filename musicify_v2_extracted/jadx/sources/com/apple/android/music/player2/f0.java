package com.apple.android.music.player2;

import kotlin.Unit;
import p312p1.C5675o0;
import p446w0.W1;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6998s0;
import p506z0.InterfaceC7000t0;
import p506z0.P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f47404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6998s0 f47407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f47410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f47411h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D1 f47412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47413k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(String str, String str2, InterfaceC7000t0 interfaceC7000t0, InterfaceC6998s0 interfaceC6998s0, InterfaceC7000t0 interfaceC7000t1, FullScreenVideoViewModel fullScreenVideoViewModel, String str3, float f10, D1 d10, InterfaceC7000t0 interfaceC7000t2) {
        super(2);
        this.f47404a = str;
        this.f47405b = str2;
        this.f47406c = interfaceC7000t0;
        this.f47407d = interfaceC6998s0;
        this.f47408e = interfaceC7000t1;
        this.f47409f = fullScreenVideoViewModel;
        this.f47410g = str3;
        this.f47411h = f10;
        this.f47412j = d10;
        this.f47413k = interfaceC7000t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(1368859021);
            InterfaceC7000t0 interfaceC7000t0 = this.f47406c;
            long jM = ((Boolean) interfaceC7000t0.getValue()).booleanValue() ? this.f47407d.m() : ((Number) this.f47408e.getValue()).longValue();
            O0.i.a aVar = O0.i.a.f14365a;
            i0.a(p252m1.D.b(aVar, this.f47404a), jM, interfaceC6988n2, 0);
            r0.a(p252m1.D.b(aVar, this.f47405b), jM, interfaceC6988n2, 0);
            p506z0.F.b(new P0[]{W1.f78710c.b(new O1.f(Float.NaN)), C5675o0.f67971n.b(O1.n.Ltr)}, H0.i.c(-1960438137, true, new C3985c0(this.f47409f, this.f47410g, this.f47411h, interfaceC7000t0, this.f47407d, this.f47408e, this.f47412j, this.f47413k), interfaceC6988n2), interfaceC6988n2, 56);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
