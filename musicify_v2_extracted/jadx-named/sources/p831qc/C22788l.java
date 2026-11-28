package p831qc;

import kotlin.Unit;
import mc.C20618O;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p651g3.C18637B;
import p651g3.C18660t;
import p651g3.C18665y;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22788l implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f75928a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f75929b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f75930c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f75931d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f75932e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f75933f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f75934g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C20618O.c f75935h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f75936j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f75937k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f75938l;

    public C22788l(float f10, String str, String str2, String str3, C20618O.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f75928a = f10;
        this.f75929b = z10;
        this.f75930c = str;
        this.f75931d = str2;
        this.f75932e = str3;
        this.f75933f = z11;
        this.f75934g = z12;
        this.f75935h = cVar;
        this.f75936j = z13;
        this.f75937k = z14;
        this.f75938l = z15;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float f10 = C22795s.f75967b;
            float f11 = this.f75928a - (2 * f10);
            InterfaceC7616s interfaceC7616sM24770c = C18637B.m24770c(InterfaceC7616s.a.f25880a);
            boolean z10 = this.f75929b;
            C18665y.m24791a(C18660t.m24789d(interfaceC7616sM24770c, f10, z10 ? 0 : f10, 0.0f, z10 ? 0 : f10, 4), 0, 1, C1853i.m3073c(-82671868, true, new C22787k(f11, this.f75930c, this.f75931d, this.f75932e, this.f75935h, this.f75929b, this.f75933f, this.f75934g, this.f75936j, this.f75937k, this.f75938l), interfaceC25604n2), interfaceC25604n2, 3072, 2);
        }
        return Unit.f64582a;
    }
}
