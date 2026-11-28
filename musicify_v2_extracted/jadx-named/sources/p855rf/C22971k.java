package p855rf;

import android.view.SubMenu;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;

/* JADX INFO: renamed from: rf.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22971k extends C8606f {
    @Override // androidx.appcompat.view.menu.C8606f, android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        C8608h c8608hMo11233a = mo11233a(i10, i11, i12, charSequence);
        C22974n c22974n = new C22974n(this.f29852a, this, c8608hMo11233a);
        c8608hMo11233a.f29896o = c22974n;
        c22974n.setHeaderTitle(c8608hMo11233a.f29886e);
        return c22974n;
    }
}
