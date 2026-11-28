package p064Ck;

import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p335Q.C4700b;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0696j implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a f2356a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f2357b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f2358c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4052G f2359d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4709k f2360e;

    public C0696j(InterfaceC4052G interfaceC4052G, InterfaceC4709k interfaceC4709k, InterfaceC21222a interfaceC21222a, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1) {
        this.f2356a = interfaceC21222a;
        this.f2357b = interfaceC25623t0;
        this.f2358c = interfaceC25623t1;
        this.f2359d = interfaceC4052G;
        this.f2360e = interfaceC4709k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        InterfaceC25623t0 interfaceC25623t0 = this.f2357b;
        if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
            C4700b c4700b = (C4700b) this.f2358c.getValue();
            if (c4700b != null) {
                C4101g.m6221c(this.f2359d, null, null, new C0686e(this.f2360e, c4700b, null), 3);
            }
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                this.f2356a.invoke();
            }
            interfaceC25623t0.setValue(Boolean.FALSE);
        }
    }
}
