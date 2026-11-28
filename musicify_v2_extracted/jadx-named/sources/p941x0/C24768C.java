package p941x0;

import p292Nj.C4111l;
import p920w0.C24116i6;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: x0.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24768C implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24116i6 f84320a;

    public C24768C(C24116i6 c24116i6) {
        this.f84320a = c24116i6;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C4111l c4111l = this.f84320a.f81067c;
        if (c4111l != null) {
            c4111l.mo6231q(null);
        }
    }
}
