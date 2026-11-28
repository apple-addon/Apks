package p365rf;

import android.view.SubMenu;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends f {
    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        h hVarA = a(i10, i11, i12, charSequence);
        n nVar = new n(this.f29429a, this, hVarA);
        hVarA.f29470o = nVar;
        nVar.setHeaderTitle(hVarA.f29461e);
        return nVar;
    }
}
