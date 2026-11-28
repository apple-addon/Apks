package p920w0;

import com.apple.android.music.R;
import kotlin.Unit;
import p000A.C0002c;
import p025B3.C0236h;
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

/* JADX INFO: renamed from: w0.H5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23919H5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC4709k f80029H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f80030L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ InterfaceC6991f0 f80031M;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f80032a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f80033b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24206u5 f80034c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f80035d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f80036e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f80037f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C25665X f80038g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9638T0 f80039h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C9635S0 f80040j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f80041k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f80042l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ int f80043x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C0002c f80044y;

    public C23919H5(InterfaceC4280i interfaceC4280i, boolean z10, C24206u5 c24206u5, String str, InterfaceC21233l interfaceC21233l, boolean z11, C25665X c25665x, C9638T0 c9638t0, C9635S0 c9635s0, boolean z12, int i10, int i11, C0002c c0002c, InterfaceC4709k interfaceC4709k, InterfaceC21237p interfaceC21237p, InterfaceC6991f0 interfaceC6991f0) {
        this.f80032a = interfaceC4280i;
        this.f80033b = z10;
        this.f80034c = c24206u5;
        this.f80035d = str;
        this.f80036e = interfaceC21233l;
        this.f80037f = z11;
        this.f80038g = c25665x;
        this.f80039h = c9638t0;
        this.f80040j = c9635s0;
        this.f80041k = z12;
        this.f80042l = i10;
        this.f80043x = i11;
        this.f80044y = c0002c;
        this.f80029H = interfaceC4709k;
        this.f80030L = interfaceC21237p;
        this.f80031M = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            String strM491l = C0236h.m491l(interfaceC25604n2, R.string.default_error_message);
            InterfaceC4280i interfaceC4280i = this.f80032a;
            boolean z10 = this.f80033b;
            InterfaceC4280i interfaceC4280iM8190a = C5589f1.m8190a(C24777G0.m30853d(interfaceC4280i, z10, strM491l), C23877B5.f79773c, C23877B5.f79772b);
            C24206u5 c24206u5 = this.f80034c;
            C6997i0 c6997i0 = new C6997i0(z10 ? c24206u5.f81661j : c24206u5.f81660i);
            InterfaceC6991f0 interfaceC6991f0 = this.f80031M;
            String str = this.f80035d;
            boolean z11 = this.f80037f;
            boolean z12 = this.f80041k;
            C0002c c0002c = this.f80044y;
            InterfaceC4709k interfaceC4709k = this.f80029H;
            C9608J.m13972b(str, this.f80036e, interfaceC4280iM8190a, z11, this.f80038g, this.f80039h, this.f80040j, z12, this.f80042l, this.f80043x, c0002c, null, interfaceC4709k, c6997i0, C1853i.m3073c(1451491557, true, new C23912G5(str, z11, z12, c0002c, interfaceC4709k, this.f80033b, this.f80030L, interfaceC6991f0, c24206u5), interfaceC25604n2), interfaceC25604n2, 0, 196608, 4096);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
