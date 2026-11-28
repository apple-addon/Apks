package p358R1;

import android.view.View;
import p294O0.InterfaceC4280i;
import p398T0.C6247k;
import p398T0.InterfaceC6258v;
import p398T0.InterfaceC6262z;

/* JADX INFO: renamed from: R1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4938q extends InterfaceC4280i.c implements InterfaceC6262z {
    @Override // p398T0.InterfaceC6262z
    /* JADX INFO: renamed from: x1 */
    public final void mo7177x1(InterfaceC6258v interfaceC6258v) {
        View viewM7175a = C4931j.m7175a(this);
        interfaceC6258v.mo8583b(this.f14549a.f14548H && C4931j.m7175a(this).hasFocusable());
        View viewFindFocus = viewM7175a.findFocus();
        if (viewFindFocus != null) {
            interfaceC6258v.mo8586e(C6247k.m8550a(viewFindFocus, viewM7175a));
        }
    }
}
