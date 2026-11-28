package p170I;

import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: I.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2068N0 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0 f6701a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2046C0.d f6702b;

    public C2068N0(C2046C0 c2046c0, C2046C0.d dVar) {
        this.f6701a = c2046c0;
        this.f6702b = dVar;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        this.f6701a.f6630i.remove(this.f6702b);
    }
}
