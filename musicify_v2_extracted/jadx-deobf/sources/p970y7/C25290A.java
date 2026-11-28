package p970y7;

import ai.C8537n;
import kotlin.Unit;
import p073D7.C0808n;
import p073D7.InterfaceC0814t;
import p073D7.InterfaceC0815u;
import p389Sb.C6191z5;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25290A implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC0814t f86769a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0808n f86770b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0815u f86771c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6191z5 f86772d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f86773e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f86774f;

    public C25290A(InterfaceC0814t interfaceC0814t, C0808n c0808n, InterfaceC0815u interfaceC0815u, C6191z5 c6191z5, boolean z10, boolean z11) {
        this.f86769a = interfaceC0814t;
        this.f86770b = c0808n;
        this.f86771c = interfaceC0815u;
        this.f86772d = c6191z5;
        this.f86773e = z10;
        this.f86774f = z11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC0814t interfaceC0814t = this.f86769a;
            boolean z10 = interfaceC0814t instanceof InterfaceC0814t.a;
            C0808n c0808n = this.f86770b;
            if (z10) {
                interfaceC25604n2.mo31810P(2090205514);
                C25294E.m31364a(c0808n.f2717e, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                if (!(interfaceC0814t instanceof InterfaceC0814t.c) && !(interfaceC0814t instanceof InterfaceC0814t.b)) {
                    interfaceC25604n2.mo31810P(2090204071);
                    interfaceC25604n2.mo31804J();
                    throw new C8537n();
                }
                interfaceC25604n2.mo31810P(2090213420);
                C25294E.m31366c(null, interfaceC0814t, c0808n, this.f86771c, this.f86772d, this.f86773e, this.f86774f, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
