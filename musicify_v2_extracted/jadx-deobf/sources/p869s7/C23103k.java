package p869s7;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p089E1.InterfaceC0965Z;
import p151H0.C1852h;
import p151H0.C1853i;
import p335Q.InterfaceC4709k;
import p377S.C5559T0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23877B5;
import p920w0.C24206u5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: s7.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23103k implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f77112a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f77113b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4709k f77114c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f77115d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24206u5 f77116e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f77117f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long f77118g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f77119h;

    public C23103k(String str, boolean z10, InterfaceC4709k interfaceC4709k, C1852h c1852h, C24206u5 c24206u5, int i10, long j10, InterfaceC21233l interfaceC21233l) {
        this.f77112a = str;
        this.f77113b = z10;
        this.f77114c = interfaceC4709k;
        this.f77115d = c1852h;
        this.f77116e = c24206u5;
        this.f77117f = i10;
        this.f77118g = j10;
        this.f77119h = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> innerText = interfaceC21237p;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(innerText, "innerText");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31797C(innerText) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23877B5 c23877b5 = C23877B5.f79771a;
            C0002c c0002c = InterfaceC0965Z.a.f3110a;
            float f10 = 0;
            float f11 = C23106n.f77133a;
            C5559T0 c5559t0 = new C5559T0(f10, f11, f10, f11);
            C1852h c1852hM3073c = C1853i.m3073c(-283272516, true, new C23101i(this.f77117f, this.f77118g), interfaceC25604n2);
            InterfaceC21233l<String, Unit> interfaceC21233l = this.f77119h;
            long j10 = this.f77118g;
            c23877b5.m30269b(this.f77112a, innerText, true, this.f77113b, c0002c, this.f77114c, false, null, this.f77115d, c1852hM3073c, C1853i.m3073c(1133608970, true, new C23102j(this.f77112a, this.f77113b, interfaceC21233l, j10), interfaceC25604n2), null, null, this.f77116e, c5559t0, null, interfaceC25604n2, ((iIntValue << 3) & 112) | 805527936, 100663302, 161984);
        }
        return Unit.f64582a;
    }
}
