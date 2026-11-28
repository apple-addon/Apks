package p920w0;

import kotlin.Unit;
import p398T0.C6219A;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p902ui.C23535f;
import p941x0.AbstractC24786M;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.i1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24111i1 implements InterfaceC21238q<C24230y1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Long f81025a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Long f81026b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f81027c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21237p<Long, Long, Unit> f81028d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<Long, Unit> f81029e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC24786M f81030f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C23535f f81031g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC23914H0 f81032h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC24042Z3 f81033j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C23900F0 f81034k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C6219A f81035l;

    /* JADX WARN: Multi-variable type inference failed */
    public C24111i1(Long l, Long l10, long j10, InterfaceC21237p<? super Long, ? super Long, Unit> interfaceC21237p, InterfaceC21233l<? super Long, Unit> interfaceC21233l, AbstractC24786M abstractC24786M, C23535f c23535f, InterfaceC23914H0 interfaceC23914H0, InterfaceC24042Z3 interfaceC24042Z3, C23900F0 c23900f0, C6219A c6219a) {
        this.f81025a = l;
        this.f81026b = l10;
        this.f81027c = j10;
        this.f81028d = interfaceC21237p;
        this.f81029e = interfaceC21233l;
        this.f81030f = abstractC24786M;
        this.f81031g = c23535f;
        this.f81032h = interfaceC23914H0;
        this.f81033j = interfaceC24042Z3;
        this.f81034k = c23900f0;
        this.f81035l = c6219a;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C24230y1 c24230y1, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10 = c24230y1.f81813a;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31815e(i10) ? 4 : 2;
        }
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 19) != 18)) {
            C23900F0 c23900f0 = this.f81034k;
            if (i10 == 0) {
                interfaceC25604n2.mo31810P(-619517270);
                C24103h1.m30372b(this.f81025a, this.f81026b, this.f81027c, this.f81028d, this.f81029e, this.f81030f, this.f81031g, this.f81032h, this.f81033j, c23900f0, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else if (i10 == 1) {
                interfaceC25604n2.mo31810P(-619495944);
                C24039Z0.m30358a(this.f81025a, this.f81026b, this.f81028d, this.f81030f, this.f81031g, this.f81032h, this.f81033j, c23900f0, this.f81035l, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-2023979101);
                interfaceC25604n2.mo31804J();
            }
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
