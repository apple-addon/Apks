package p920w0;

import kotlin.Unit;
import p151H0.C1852h;
import p377S.C5559T0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24118j0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24014V3 f81070a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f81071b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f81072c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f81073d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C25665X f81074e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1852h f81075f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f81076g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C5559T0 f81077h;

    public C24118j0(C24014V3 c24014v3, boolean z10, boolean z11, C1852h c1852h, C25665X c25665x, C1852h c1852h2, float f10, C5559T0 c5559t0) {
        this.f81070a = c24014v3;
        this.f81071b = z10;
        this.f81072c = z11;
        this.f81073d = c1852h;
        this.f81074e = c25665x;
        this.f81075f = c1852h2;
        this.f81076g = f10;
        this.f81077h = c5559t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        long j10;
        long j11;
        long j12;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C24014V3 c24014v3 = this.f81070a;
            boolean z10 = this.f81071b;
            boolean z11 = this.f81072c;
            if (z10) {
                j10 = !z11 ? c24014v3.f80475b : c24014v3.f80484k;
            } else {
                j10 = c24014v3.f80479f;
            }
            long j13 = j10;
            if (z10) {
                j11 = !z11 ? c24014v3.f80476c : c24014v3.f80485l;
            } else {
                j11 = c24014v3.f80480g;
            }
            long j14 = j11;
            if (z10) {
                j12 = !z11 ? c24014v3.f80477d : c24014v3.f80486m;
            } else {
                j12 = c24014v3.f80481h;
            }
            C24134l0.m30393a(this.f81073d, this.f81074e, j13, this.f81075f, j14, j12, this.f81076g, this.f81077h, interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
