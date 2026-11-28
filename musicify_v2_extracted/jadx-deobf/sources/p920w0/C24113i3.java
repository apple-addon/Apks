package p920w0;

import com.apple.android.music.R;
import kotlin.Unit;
import p025B3.C0236h;
import p089E1.C0952L;
import p089E1.InterfaceC0965Z;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2091Z0;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5550O0;
import p377S.C5589f1;
import p438V0.C6997i0;
import p438V0.InterfaceC6991f0;
import p558b0.C9608J;
import p558b0.C9635S0;
import p558b0.C9638T0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p941x0.C24777G0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.i3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24113i3 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC0965Z f81040H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC4709k f81041L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C1852h f81042M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C1852h f81043Q;

    /* JADX INFO: renamed from: T */
    public final /* synthetic */ InterfaceC6991f0 f81044T;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f81045a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f81046b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f81047c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24206u5 f81048d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C0952L f81049e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21233l<C0952L, Unit> f81050f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f81051g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C25665X f81052h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C9638T0 f81053j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C9635S0 f81054k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f81055l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ int f81056x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ int f81057y;

    public C24113i3(InterfaceC4280i interfaceC4280i, C1852h c1852h, boolean z10, C24206u5 c24206u5, C0952L c0952l, InterfaceC21233l interfaceC21233l, boolean z11, C25665X c25665x, C9638T0 c9638t0, C9635S0 c9635s0, boolean z12, int i10, int i11, InterfaceC0965Z interfaceC0965Z, InterfaceC4709k interfaceC4709k, C1852h c1852h2, C1852h c1852h3, InterfaceC6991f0 interfaceC6991f0) {
        this.f81045a = interfaceC4280i;
        this.f81046b = c1852h;
        this.f81047c = z10;
        this.f81048d = c24206u5;
        this.f81049e = c0952l;
        this.f81050f = interfaceC21233l;
        this.f81051g = z11;
        this.f81052h = c25665x;
        this.f81053j = c9638t0;
        this.f81054k = c9635s0;
        this.f81055l = z12;
        this.f81056x = i10;
        this.f81057y = i11;
        this.f81040H = interfaceC0965Z;
        this.f81041L = interfaceC4709k;
        this.f81042M = c1852h2;
        this.f81043Q = c1852h3;
        this.f81044T = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C1852h c1852h = this.f81046b;
            InterfaceC4280i interfaceC4280iM8152j = InterfaceC4280i.a.f14547a;
            if (c1852h != null) {
                interfaceC25604n2.mo31810P(-1901539802);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C2091Z0(3);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC4280iM8152j = C5550O0.m8152j(C24281v.m30493b(interfaceC4280iM8152j, true, (InterfaceC21233l) objMo31795A), 0.0f, C24777G0.m30856g(interfaceC25604n2), 0.0f, 0.0f, 13);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1901156115);
                interfaceC25604n2.mo31804J();
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = this.f81045a.mo6436d1(interfaceC4280iM8152j);
            String strM491l = C0236h.m491l(interfaceC25604n2, R.string.default_error_message);
            boolean z10 = this.f81047c;
            InterfaceC4280i interfaceC4280iM8190a = C5589f1.m8190a(C24777G0.m30853d(interfaceC4280iMo6436d1, z10, strM491l), C24034Y2.f80584c, C24034Y2.f80583b);
            C24206u5 c24206u5 = this.f81048d;
            C6997i0 c6997i0 = new C6997i0(z10 ? c24206u5.f81661j : c24206u5.f81660i);
            InterfaceC0965Z interfaceC0965Z = this.f81040H;
            InterfaceC6991f0 interfaceC6991f0 = this.f81044T;
            C0952L c0952l = this.f81049e;
            boolean z11 = this.f81051g;
            boolean z12 = this.f81055l;
            InterfaceC4709k interfaceC4709k = this.f81041L;
            C9608J.m13971a(c0952l, this.f81050f, interfaceC4280iM8190a, z11, this.f81052h, this.f81053j, this.f81054k, z12, this.f81056x, this.f81057y, interfaceC0965Z, null, interfaceC4709k, c6997i0, C1853i.m3073c(674541106, true, new C24105h3(c0952l, z11, z12, interfaceC0965Z, interfaceC4709k, this.f81047c, this.f81046b, this.f81042M, this.f81043Q, c24206u5, interfaceC6991f0), interfaceC25604n2), interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
