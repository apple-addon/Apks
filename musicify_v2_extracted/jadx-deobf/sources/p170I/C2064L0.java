package p170I;

import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: I.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2064L0 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0 f6692a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2046C0 f6693b;

    public C2064L0(C2046C0 c2046c0, C2046C0 c2046c1) {
        this.f6692a = c2046c0;
        this.f6693b = c2046c1;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        this.f6692a.f6631j.remove(this.f6693b);
    }
}
