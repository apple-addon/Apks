package p379S1;

import p204Jc.C2859a;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: S1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5709l implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5688L f19303a;

    public C5709l(C5688L c5688l) {
        this.f19303a = c5688l;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        C5688L c5688l = this.f19303a;
        c5688l.m28173d();
        C2859a.m4707e(c5688l, null);
        c5688l.f19243M.removeViewImmediate(c5688l);
    }
}
