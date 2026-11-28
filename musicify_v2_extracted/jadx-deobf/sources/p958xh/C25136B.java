package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21237p;
import p920w0.C24147m5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: xh.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25136B extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f85769a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f85770b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f85771c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f85772d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4289c f85773e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f85774f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25136B(InterfaceC4280i interfaceC4280i, long j10, long j11, C1852h c1852h, InterfaceC4289c interfaceC4289c, int i10) {
        super(2);
        this.f85769a = interfaceC4280i;
        this.f85770b = j10;
        this.f85771c = j11;
        this.f85772d = c1852h;
        this.f85773e = interfaceC4289c;
        this.f85774f = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 11) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C24147m5.m30401a(this.f85769a, null, this.f85770b, this.f85771c, 0.0f, 0.0f, null, C1853i.m3072b(interfaceC25604n2, 82878254, new C25135A(this.f85772d, this.f85773e, this.f85774f)), interfaceC25604n2, 12582912, 114);
        }
        return Unit.f64582a;
    }
}
