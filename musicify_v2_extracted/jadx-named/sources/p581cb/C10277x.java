package p581cb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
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

/* JADX INFO: renamed from: cb.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10277x implements InterfaceC21238q<InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit>, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f37742a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f37743b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f37744c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24206u5 f37745d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f37746e;

    /* JADX WARN: Multi-variable type inference failed */
    public C10277x(String str, InterfaceC4709k interfaceC4709k, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, C24206u5 c24206u5, String str2) {
        this.f37742a = str;
        this.f37743b = interfaceC4709k;
        this.f37744c = interfaceC21237p;
        this.f37745d = c24206u5;
        this.f37746e = str2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21237p<? super InterfaceC25604n, ? super Integer, ? extends Unit> innerTextField = interfaceC21237p;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(innerTextField, "innerTextField");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31797C(innerTextField) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23877B5 c23877b5 = C23877B5.f79771a;
            C0002c c0002c = InterfaceC0965Z.a.f3110a;
            C1852h c1852hM3073c = C1853i.m3073c(998269331, true, new C10275w(this.f37746e, 0), interfaceC25604n2);
            float f10 = C10281z.f37771d;
            c23877b5.m30269b(this.f37742a, innerTextField, true, true, c0002c, this.f37743b, false, c1852hM3073c, null, null, null, this.f37744c, null, this.f37745d, new C5559T0(f10, C10281z.f37772e, f10, C10281z.f37773f), null, interfaceC25604n2, ((iIntValue << 3) & 112) | 12807552, 100663296, 161600);
        }
        return Unit.f64582a;
    }
}
