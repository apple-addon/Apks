package p970y7;

import kotlin.Unit;
import p073D7.C0802h;
import p073D7.C0808n;
import p073D7.InterfaceC0815u;
import p294O0.InterfaceC4280i;
import p389Sb.C6191z5;
import p389Sb.InterfaceC5828A5;
import p389Sb.InterfaceC5835B5;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25316j implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0808n f86885a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f86886b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC0815u f86887c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C25306Q f86888d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25305P f86889e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C0802h f86890f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C6191z5 f86891g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC5835B5 f86892h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC5828A5 f86893j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21233l<InterfaceC25297H, Unit> f86894k;

    /* JADX WARN: Multi-variable type inference failed */
    public C25316j(C0808n c0808n, InterfaceC4280i interfaceC4280i, InterfaceC0815u interfaceC0815u, C25306Q c25306q, C25305P c25305p, C0802h c0802h, C6191z5 c6191z5, InterfaceC5835B5 interfaceC5835B5, InterfaceC5828A5 interfaceC5828A5, InterfaceC21233l<? super InterfaceC25297H, Unit> interfaceC21233l) {
        this.f86885a = c0808n;
        this.f86886b = interfaceC4280i;
        this.f86887c = interfaceC0815u;
        this.f86888d = c25306q;
        this.f86889e = c25305p;
        this.f86890f = c0802h;
        this.f86891g = c6191z5;
        this.f86892h = interfaceC5835B5;
        this.f86893j = interfaceC5828A5;
        this.f86894k = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0808n c0808n = this.f86885a;
            C25305P c25305p = this.f86889e;
            C25306Q c25306q = this.f86888d;
            if (c0808n.f2722j) {
                interfaceC25604n2.mo31810P(1130859492);
                C25314h.m31374b(this.f86886b, this.f86887c, c25306q, c25305p, this.f86890f, this.f86891g, this.f86892h, this.f86893j, this.f86894k, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(1131246093);
                C25294E.m31365b(this.f86886b, this.f86887c, c25306q, c25305p, this.f86890f, this.f86891g, this.f86892h, this.f86893j, this.f86894k, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
