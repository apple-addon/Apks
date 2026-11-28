package p196J4;

import android.os.Bundle;
import gi.AbstractC18781i;
import p258M5.C3637p;
import p258M5.EnumC3629h;
import p258M5.RunnableC3635n;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4124r0;
import p399T1.C6265c;
import p399T1.C6268f;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: J4.N2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2607N2 implements C2672a3.g, C6265c.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f8293a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8294b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8295c;

    public /* synthetic */ C2607N2(C2672a3 c2672a3, C2775r4 c2775r4, Bundle bundle) {
        this.f8293a = c2672a3;
        this.f8294b = c2775r4;
        this.f8295c = bundle;
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f8293a).f8482f.m4229t(eVar, (C2775r4) this.f8294b, (Bundle) this.f8295c);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [gi.i, oi.p] */
    @Override // p399T1.C6265c.c
    /* JADX INFO: renamed from: g */
    public Object mo833g(C6265c.a aVar) {
        InterfaceC4124r0.a aVar2 = InterfaceC4124r0.a.f13827a;
        InterfaceC18310e interfaceC18310e = (InterfaceC18310e) this.f8293a;
        RunnableC3635n runnableC3635n = new RunnableC3635n((InterfaceC4124r0) interfaceC18310e.get(aVar2), 0);
        EnumC3629h enumC3629h = EnumC3629h.INSTANCE;
        C6268f<Void> c6268f = aVar.f21046c;
        if (c6268f != null) {
            c6268f.mo8594o(runnableC3635n, enumC3629h);
        }
        return C4101g.m6221c(C4054H.m6142a(interfaceC18310e), null, (EnumC4056I) this.f8294b, new C3637p((AbstractC18781i) this.f8295c, aVar, null), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C2607N2(InterfaceC18310e interfaceC18310e, EnumC4056I enumC4056I, InterfaceC21237p interfaceC21237p) {
        this.f8293a = interfaceC18310e;
        this.f8294b = enumC4056I;
        this.f8295c = (AbstractC18781i) interfaceC21237p;
    }
}
