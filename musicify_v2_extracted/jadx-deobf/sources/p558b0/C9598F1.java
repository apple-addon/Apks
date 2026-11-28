package p558b0;

import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.F1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9598F1 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f34757a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f34758b;

    public C9598F1(InterfaceC4709k interfaceC4709k, InterfaceC25623t0 interfaceC25623t0) {
        this.f34757a = interfaceC25623t0;
        this.f34758b = interfaceC4709k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        InterfaceC25623t0 interfaceC25623t0 = this.f34757a;
        InterfaceC4711m.b bVar = (InterfaceC4711m.b) interfaceC25623t0.getValue();
        if (bVar != null) {
            InterfaceC4711m.a aVar = new InterfaceC4711m.a(bVar);
            InterfaceC4709k interfaceC4709k = this.f34758b;
            if (interfaceC4709k != null) {
                interfaceC4709k.mo6985a(aVar);
            }
            interfaceC25623t0.setValue(null);
        }
    }
}
