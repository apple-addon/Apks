package p920w0;

import kotlin.Unit;
import p335Q.InterfaceC4709k;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.d3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24073d3 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f80852a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f80853b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24206u5 f80854c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC6991f0 f80855d;

    public C24073d3(boolean z10, InterfaceC4709k interfaceC4709k, C24206u5 c24206u5, InterfaceC6991f0 interfaceC6991f0) {
        this.f80852a = z10;
        this.f80853b = interfaceC4709k;
        this.f80854c = c24206u5;
        this.f80855d = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C24034Y2.f80582a.m30356a(this.f80852a, false, this.f80853b, null, this.f80854c, this.f80855d, 0.0f, 0.0f, interfaceC25604n2, 100663296, 200);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
