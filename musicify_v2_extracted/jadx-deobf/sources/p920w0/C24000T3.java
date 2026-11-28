package p920w0;

import com.apple.android.music.R;
import kotlin.Unit;
import p025B3.C0236h;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p377S.C5559T0;
import p377S.C5589f1;
import p438V0.C6997i0;
import p438V0.InterfaceC6991f0;
import p558b0.C9638T0;
import p558b0.C9713r;
import p723k0.C19635e;
import p723k0.InterfaceC19634d;
import p803oi.InterfaceC21237p;
import p941x0.C24777G0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w0.T3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24000T3 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i.a f80394a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24206u5 f80395b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19635e f80396c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f80397d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4709k f80398e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC23933J5.b f80399f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1852h f80400g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C5559T0 f80401h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C25665X f80402j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C9638T0 f80403k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f80404l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ char f80405x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC6991f0 f80406y;

    public C24000T3(InterfaceC4280i.a aVar, C24206u5 c24206u5, C19635e c19635e, boolean z10, InterfaceC4709k interfaceC4709k, AbstractC23933J5.b bVar, C1852h c1852h, C5559T0 c5559t0, C25665X c25665x, C9638T0 c9638t0, int i10, char c10, InterfaceC6991f0 interfaceC6991f0) {
        this.f80394a = aVar;
        this.f80395b = c24206u5;
        this.f80396c = c19635e;
        this.f80397d = z10;
        this.f80398e = interfaceC4709k;
        this.f80399f = bVar;
        this.f80400g = c1852h;
        this.f80401h = c5559t0;
        this.f80402j = c25665x;
        this.f80403k = c9638t0;
        this.f80404l = i10;
        this.f80405x = c10;
        this.f80406y = interfaceC6991f0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C0236h.m491l(interfaceC25604n2, R.string.default_error_message);
            float f10 = C24777G0.f84356a;
            C23877B5 c23877b5 = C23877B5.f79771a;
            InterfaceC4280i interfaceC4280iM8190a = C5589f1.m8190a(this.f80394a, C23877B5.f79773c, C23877B5.f79772b);
            C24206u5 c24206u5 = this.f80395b;
            C6997i0 c6997i0 = new C6997i0(c24206u5.f81660i);
            InterfaceC19634d.c cVar = InterfaceC19634d.c.f63349b;
            InterfaceC6991f0 interfaceC6991f0 = this.f80406y;
            boolean z10 = this.f80397d;
            InterfaceC4709k interfaceC4709k = this.f80398e;
            C1852h c1852hM3073c = C1853i.m3073c(-43781811, true, new C23993S3(z10, interfaceC4709k, c24206u5, interfaceC6991f0, 0), interfaceC25604n2);
            C19635e c19635e = this.f80396c;
            C9713r.m14035a(c19635e, interfaceC4280iM8190a, this.f80397d, this.f80402j, this.f80403k, this.f80398e, c6997i0, new C23870A5(c19635e, cVar, this.f80399f, this.f80400g, z10, interfaceC4709k, this.f80401h, c24206u5, c1852hM3073c), this.f80404l, this.f80405x, interfaceC25604n2, 0);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
