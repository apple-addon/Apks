package p920w0;

import kotlin.Unit;
import p089E1.C0952L;
import p089E1.InterfaceC0965Z;
import p151H0.C1852h;
import p151H0.C1853i;
import p335Q.InterfaceC4709k;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.h3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24105h3 implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0952L f80998a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f80999b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f81000c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC0965Z f81001d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4709k f81002e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f81003f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1852h f81004g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C1852h f81005h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1852h f81006j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C24206u5 f81007k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC6991f0 f81008l;

    public C24105h3(C0952L c0952l, boolean z10, boolean z11, InterfaceC0965Z interfaceC0965Z, InterfaceC4709k interfaceC4709k, boolean z12, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C24206u5 c24206u5, InterfaceC6991f0 interfaceC6991f0) {
        this.f80998a = c0952l;
        this.f80999b = z10;
        this.f81000c = z11;
        this.f81001d = interfaceC0965Z;
        this.f81002e = interfaceC4709k;
        this.f81003f = z12;
        this.f81004g = c1852h;
        this.f81005h = c1852h2;
        this.f81006j = c1852h3;
        this.f81007k = c24206u5;
        this.f81008l = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p2 = interfaceC21237p;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31797C(interfaceC21237p2) ? 4 : 2;
        }
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C24034Y2 c24034y2 = C24034Y2.f80582a;
            String str = this.f80998a.f3074a.f88265b;
            C24206u5 c24206u5 = this.f81007k;
            InterfaceC6991f0 interfaceC6991f0 = this.f81008l;
            boolean z10 = this.f80999b;
            boolean z11 = this.f81003f;
            InterfaceC4709k interfaceC4709k = this.f81002e;
            c24034y2.m30357b(str, interfaceC21237p2, z10, this.f81000c, this.f81001d, interfaceC4709k, z11, this.f81004g, this.f81005h, this.f81006j, c24206u5, null, C1853i.m3073c(1409265477, true, new C24097g3(z10, z11, interfaceC4709k, c24206u5, interfaceC6991f0), interfaceC25604n2), interfaceC25604n2, (iIntValue << 3) & 112);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
