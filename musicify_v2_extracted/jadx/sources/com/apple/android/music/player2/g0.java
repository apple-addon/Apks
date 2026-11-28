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
public final class g0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f47417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6998s0 f47419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f47422h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f47423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D1 f47424k;
    public final /* synthetic */ InterfaceC7000t0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(InterfaceC7000t0 interfaceC7000t0, String str, String str2, InterfaceC7000t0 interfaceC7000t1, InterfaceC6998s0 interfaceC6998s0, InterfaceC7000t0 interfaceC7000t2, FullScreenVideoViewModel fullScreenVideoViewModel, String str3, float f10, D1 d10, InterfaceC7000t0 interfaceC7000t3) {
        super(2);
        this.f47415a = interfaceC7000t0;
        this.f47416b = str;
        this.f47417c = str2;
        this.f47418d = interfaceC7000t1;
        this.f47419e = interfaceC6998s0;
        this.f47420f = interfaceC7000t2;
        this.f47421g = fullScreenVideoViewModel;
        this.f47422h = str3;
        this.f47423j = f10;
        this.f47424k = d10;
        this.l = interfaceC7000t3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f47415a.setValue(Unit.f62964a);
            interfaceC6988n2.P(1368859021);
            InterfaceC7000t0 interfaceC7000t0 = this.f47418d;
            long jM = ((Boolean) interfaceC7000t0.getValue()).booleanValue() ? this.f47419e.m() : ((Number) this.f47420f.getValue()).longValue();
            O0.i.a aVar = O0.i.a.f14365a;
            i0.a(p252m1.D.b(aVar, this.f47416b), jM, interfaceC6988n2, 0);
            r0.a(p252m1.D.b(aVar, this.f47417c), jM, interfaceC6988n2, 0);
            p506z0.F.b(new P0[]{W1.f78710c.b(new O1.f(Float.NaN)), C5675o0.f67971n.b(O1.n.Ltr)}, H0.i.c(-1960438137, true, new C3985c0(this.f47421g, this.f47422h, this.f47423j, interfaceC7000t0, this.f47419e, this.f47420f, this.f47424k, this.l), interfaceC6988n2), interfaceC6988n2, 56);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
