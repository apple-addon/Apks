package p457W;

import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: W.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7307T implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7325f0 f24763a;

    public C7307T(C7325f0 c7325f0) {
        this.f24763a = c7325f0;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C7325f0 c7325f0 = this.f24763a;
        C7283D0 c7283d0 = c7325f0.f24816d;
        if (c7283d0 != null) {
            c7283d0.f24691d = false;
        }
        c7325f0.f24816d = null;
    }
}
