package p920w0;

import com.apple.android.music.R;
import kotlin.Unit;
import p025B3.C0236h;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C3039p1;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5559T0;
import p377S.C5589f1;
import p438V0.C6997i0;
import p438V0.InterfaceC6991f0;
import p558b0.C9608J;
import p558b0.C9638T0;
import p723k0.C19635e;
import p723k0.InterfaceC19634d;
import p803oi.InterfaceC21237p;
import p941x0.C24777G0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.F5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23905F5 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i.a f79945a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24206u5 f79946b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19635e f79947c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f79948d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC19634d.b f79949e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC4709k f79950f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC23933J5.b f79951g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C1852h f79952h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C5559T0 f79953j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C25665X f79954k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C9638T0 f79955l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C3039p1 f79956x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC6991f0 f79957y;

    public C23905F5(InterfaceC4280i.a aVar, C24206u5 c24206u5, C19635e c19635e, boolean z10, InterfaceC19634d.b bVar, InterfaceC4709k interfaceC4709k, AbstractC23933J5.b bVar2, C1852h c1852h, C5559T0 c5559t0, C25665X c25665x, C9638T0 c9638t0, C3039p1 c3039p1, InterfaceC6991f0 interfaceC6991f0) {
        this.f79945a = aVar;
        this.f79946b = c24206u5;
        this.f79947c = c19635e;
        this.f79948d = z10;
        this.f79949e = bVar;
        this.f79950f = interfaceC4709k;
        this.f79951g = bVar2;
        this.f79952h = c1852h;
        this.f79953j = c5559t0;
        this.f79954k = c25665x;
        this.f79955l = c9638t0;
        this.f79956x = c3039p1;
        this.f79957y = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C0236h.m491l(interfaceC25604n2, R.string.default_error_message);
            float f10 = C24777G0.f84356a;
            C23877B5 c23877b5 = C23877B5.f79771a;
            InterfaceC4280i interfaceC4280iM8190a = C5589f1.m8190a(this.f79945a, C23877B5.f79773c, C23877B5.f79772b);
            C24206u5 c24206u5 = this.f79946b;
            C6997i0 c6997i0 = new C6997i0(c24206u5.f81660i);
            InterfaceC6991f0 interfaceC6991f0 = this.f79957y;
            boolean z10 = this.f79948d;
            InterfaceC4709k interfaceC4709k = this.f79950f;
            C1852h c1852hM3073c = C1853i.m3073c(-2009308227, true, new C23993S3(z10, interfaceC4709k, c24206u5, interfaceC6991f0, 1), interfaceC25604n2);
            C19635e c19635e = this.f79947c;
            InterfaceC19634d.b bVar = this.f79949e;
            C9608J.m13974d(c19635e, interfaceC4280iM8190a, this.f79948d, this.f79954k, this.f79955l, bVar, this.f79950f, c6997i0, new C23870A5(c19635e, bVar, this.f79951g, this.f79952h, z10, interfaceC4709k, this.f79953j, c24206u5, c1852hM3073c), this.f79956x, interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
