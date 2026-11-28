package p920w0;

import kotlin.Unit;
import p335Q.InterfaceC4709k;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.S3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23993S3 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f80354a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f80355b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4709k f80356c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24206u5 f80357d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC6991f0 f80358e;

    public /* synthetic */ C23993S3(boolean z10, InterfaceC4709k interfaceC4709k, C24206u5 c24206u5, InterfaceC6991f0 interfaceC6991f0, int i10) {
        this.f80354a = i10;
        this.f80355b = z10;
        this.f80356c = interfaceC4709k;
        this.f80357d = c24206u5;
        this.f80358e = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f80354a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C23877B5.f79771a.m30268a(this.f80355b, false, this.f80356c, null, this.f80357d, this.f80358e, 0.0f, 0.0f, interfaceC25604n, 100663296, 200);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (interfaceC25604n2.mo31829s(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    C23877B5.f79771a.m30268a(this.f80355b, false, this.f80356c, null, this.f80357d, this.f80358e, 0.0f, 0.0f, interfaceC25604n2, 100663296, 200);
                } else {
                    interfaceC25604n2.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }
}
