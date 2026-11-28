package R1;

import T0.C2343k;
import T0.v;
import T0.z;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends O0.i.c implements z {
    @Override // T0.z
    public final void x1(v vVar) {
        View viewA = j.a(this);
        vVar.b(this.f14367a.f14366H && j.a(this).hasFocusable());
        View viewFindFocus = viewA.findFocus();
        if (viewFindFocus != null) {
            vVar.e(C2343k.a(viewFindFocus, viewA));
        }
    }
}
