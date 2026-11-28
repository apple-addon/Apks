package p920w0;

import com.apple.android.music.R;
import kotlin.Unit;
import p000A.C0002c;
import p025B3.C0236h;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5589f1;
import p438V0.C6997i0;
import p438V0.InterfaceC6991f0;
import p558b0.C9608J;
import p558b0.C9635S0;
import p558b0.C9638T0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p941x0.C24777G0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.f3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24089f3 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC6991f0 f80929H;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f80930a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24206u5 f80931b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f80932c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f80933d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f80934e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C25665X f80935f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C9638T0 f80936g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9635S0 f80937h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f80938j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f80939k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C0002c f80940l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC4709k f80941x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C1852h f80942y;

    public C24089f3(InterfaceC4280i interfaceC4280i, C24206u5 c24206u5, String str, InterfaceC21233l interfaceC21233l, boolean z10, C25665X c25665x, C9638T0 c9638t0, C9635S0 c9635s0, int i10, int i11, C0002c c0002c, InterfaceC4709k interfaceC4709k, C1852h c1852h, InterfaceC6991f0 interfaceC6991f0) {
        this.f80930a = interfaceC4280i;
        this.f80931b = c24206u5;
        this.f80932c = str;
        this.f80933d = interfaceC21233l;
        this.f80934e = z10;
        this.f80935f = c25665x;
        this.f80936g = c9638t0;
        this.f80937h = c9635s0;
        this.f80938j = i10;
        this.f80939k = i11;
        this.f80940l = c0002c;
        this.f80941x = interfaceC4709k;
        this.f80942y = c1852h;
        this.f80929H = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            interfaceC25604n2.mo31810P(-903106918);
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iMo6436d1 = this.f80930a.mo6436d1(InterfaceC4280i.a.f14547a);
            C0236h.m491l(interfaceC25604n2, R.string.default_error_message);
            float f10 = C24777G0.f84356a;
            InterfaceC4280i interfaceC4280iM8190a = C5589f1.m8190a(interfaceC4280iMo6436d1, C24034Y2.f80584c, C24034Y2.f80583b);
            C24206u5 c24206u5 = this.f80931b;
            C6997i0 c6997i0 = new C6997i0(c24206u5.f81660i);
            InterfaceC6991f0 interfaceC6991f0 = this.f80929H;
            String str = this.f80932c;
            boolean z10 = this.f80934e;
            C0002c c0002c = this.f80940l;
            InterfaceC4709k interfaceC4709k = this.f80941x;
            C9608J.m13972b(str, this.f80933d, interfaceC4280iM8190a, z10, this.f80935f, this.f80936g, this.f80937h, false, this.f80938j, this.f80939k, c0002c, null, interfaceC4709k, c6997i0, C1853i.m3073c(-1189274459, true, new C24081e3(str, z10, c0002c, interfaceC4709k, this.f80942y, c24206u5, interfaceC6991f0), interfaceC25604n2), interfaceC25604n2, 0, 196608, 4096);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
