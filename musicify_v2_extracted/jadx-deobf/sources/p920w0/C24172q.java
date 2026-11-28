package p920w0;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p151H0.C1852h;
import p170I.C2096b0;
import p212K.C3039p1;
import p294O0.InterfaceC4280i;
import p438V0.C7003l0;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: w0.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24172q implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f81440a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2096b0<Boolean> f81441b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<C7003l0> f81442c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3039p1 f81443d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC6991f0 f81444e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f81445f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f81446g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f81447h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C1852h f81448j;

    public C24172q(InterfaceC4280i interfaceC4280i, C2096b0 c2096b0, InterfaceC25623t0 interfaceC25623t0, C3039p1 c3039p1, InterfaceC6991f0 interfaceC6991f0, long j10, float f10, float f11, C1852h c1852h) {
        this.f81440a = interfaceC4280i;
        this.f81441b = c2096b0;
        this.f81442c = interfaceC25623t0;
        this.f81443d = c3039p1;
        this.f81444e = interfaceC6991f0;
        this.f81445f = j10;
        this.f81446g = f10;
        this.f81447h = f11;
        this.f81448j = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C24120j2.m30382a(this.f81440a, this.f81441b, this.f81442c, this.f81443d, this.f81444e, this.f81445f, this.f81446g, this.f81447h, this.f81448j, interfaceC25604n2, C13449BR.showDescription);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
