package p379S1;

import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: S1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5698a implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC5686J f19281a;

    public C5698a(DialogC5686J dialogC5686J) {
        this.f19281a = dialogC5686J;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        DialogC5686J dialogC5686J = this.f19281a;
        dialogC5686J.dismiss();
        dialogC5686J.f19236g.m28173d();
    }
}
