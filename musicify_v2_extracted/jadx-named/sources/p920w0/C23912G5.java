package p920w0;

import kotlin.Unit;
import p000A.C0002c;
import p335Q.InterfaceC4709k;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.G5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23912G5 implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f79989a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f79990b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f79991c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0002c f79992d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4709k f79993e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f79994f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f79995g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC6991f0 f79996h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C24206u5 f79997j;

    public C23912G5(String str, boolean z10, boolean z11, C0002c c0002c, InterfaceC4709k interfaceC4709k, boolean z12, InterfaceC21237p interfaceC21237p, InterfaceC6991f0 interfaceC6991f0, C24206u5 c24206u5) {
        this.f79989a = str;
        this.f79990b = z10;
        this.f79991c = z11;
        this.f79992d = c0002c;
        this.f79993e = interfaceC4709k;
        this.f79994f = z12;
        this.f79995g = interfaceC21237p;
        this.f79996h = interfaceC6991f0;
        this.f79997j = c24206u5;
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
            C23877B5.f79771a.m30269b(this.f79989a, interfaceC21237p2, this.f79990b, this.f79991c, this.f79992d, this.f79993e, this.f79994f, null, this.f79995g, null, null, null, this.f79996h, this.f79997j, null, null, interfaceC25604n2, (iIntValue << 3) & 112, 100663296, 196608);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
