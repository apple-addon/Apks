package p488Xb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.InterfaceC0965Z;
import p151H0.C1852h;
import p151H0.C1853i;
import p335Q.InterfaceC4709k;
import p377S.C5559T0;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23877B5;
import p920w0.C24206u5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Xb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7787k implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f26604a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f26605b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f26606c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f26607d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC0965Z f26608e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC4709k f26609f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f26610g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24206u5 f26611h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C25665X f26612j;

    public C7787k(String str, C1852h c1852h, String str2, boolean z10, InterfaceC0965Z interfaceC0965Z, InterfaceC4709k interfaceC4709k, InterfaceC21237p interfaceC21237p, C24206u5 c24206u5, C25665X c25665x) {
        this.f26604a = str;
        this.f26605b = c1852h;
        this.f26606c = str2;
        this.f26607d = z10;
        this.f26608e = interfaceC0965Z;
        this.f26609f = interfaceC4709k;
        this.f26610g = interfaceC21237p;
        this.f26611h = c24206u5;
        this.f26612j = c25665x;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> it = interfaceC21237p;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(it, "it");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31797C(it) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23877B5 c23877b5 = C23877B5.f79771a;
            interfaceC25604n2.mo31810P(-124199299);
            String str = this.f26604a;
            C1852h c1852hM3073c = str != null ? C1853i.m3073c(533367769, true, new C7786j(str, this.f26612j), interfaceC25604n2) : this.f26605b;
            interfaceC25604n2.mo31804J();
            float f10 = 0;
            c23877b5.m30269b(this.f26606c, it, true, this.f26607d, this.f26608e, this.f26609f, false, null, c1852hM3073c, null, this.f26610g, null, null, this.f26611h, new C5559T0(f10, f10, f10, f10), null, interfaceC25604n2, ((iIntValue << 3) & 112) | 196992, 100663296, 162496);
        }
        return Unit.f64582a;
    }
}
