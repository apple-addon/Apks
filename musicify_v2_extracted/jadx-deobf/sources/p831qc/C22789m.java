package p831qc;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import mc.C20618O;
import p151H0.C1853i;
import p480X2.InterfaceC7616s;
import p520Z2.C8063H;
import p651g3.C18637B;
import p651g3.C18646f;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: qc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C22789m implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f75939a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f75940b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f75941c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f75942d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f75943e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f75944f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f75945g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C20618O.c f75946h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f75947j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f75948k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f75949l;

    public C22789m(float f10, String str, String str2, String str3, C20618O.c cVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f75939a = f10;
        this.f75940b = z10;
        this.f75941c = str;
        this.f75942d = str2;
        this.f75943e = str3;
        this.f75944f = z11;
        this.f75945g = z12;
        this.f75946h = cVar;
        this.f75947j = z13;
        this.f75948k = z14;
        this.f75949l = z15;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC7616s interfaceC7616sM10616a = C8063H.m10616a(C18637B.m24771d(C18637B.m24770c(InterfaceC7616s.a.f25880a), this.f75939a), C22795s.f75966a);
            String str = this.f75941c;
            String str2 = this.f75942d;
            boolean z10 = this.f75948k;
            boolean z11 = this.f75949l;
            float f10 = this.f75939a;
            boolean z12 = this.f75940b;
            C18646f.m24781a(interfaceC7616sM10616a, null, C1853i.m3073c(-1954465816, true, new C22788l(f10, str, str2, this.f75943e, this.f75946h, z12, this.f75944f, this.f75945g, this.f75947j, z10, z11), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription, 2);
        }
        return Unit.f64582a;
    }
}
