package p170I;

import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: I.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2066M0 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0 f6697a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2046C0.a f6698b;

    public C2066M0(C2046C0 c2046c0, C2046C0.a aVar) {
        this.f6697a = c2046c0;
        this.f6698b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C2046C0 c2046c0 = this.f6697a;
        c2046c0.getClass();
        C2046C0.a.C25966a c25966a = (C2046C0.a.C25966a) this.f6698b.f6634b.getValue();
        if (c25966a != null) {
            c2046c0.f6630i.remove(c25966a.f6636a);
        }
    }
}
