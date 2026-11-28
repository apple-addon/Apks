package p900uf;

import android.view.MenuItem;
import androidx.appcompat.view.menu.C8606f;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: renamed from: uf.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23523i implements C8606f.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BottomNavigationView f78719a;

    public C23523i(BottomNavigationView bottomNavigationView) {
        this.f78719a = bottomNavigationView;
    }

    @Override // androidx.appcompat.view.menu.C8606f.a
    /* JADX INFO: renamed from: a */
    public final boolean mo11258a(C8606f c8606f, MenuItem menuItem) {
        BottomNavigationView bottomNavigationView = this.f78719a;
        if (bottomNavigationView.f78725f == null || menuItem.getItemId() != bottomNavigationView.getSelectedItemId()) {
            AbstractC23524j.b bVar = bottomNavigationView.f78724e;
            return (bVar == null || bVar.mo5664a(menuItem)) ? false : true;
        }
        bottomNavigationView.f78725f.mo2604a(menuItem);
        return true;
    }

    @Override // androidx.appcompat.view.menu.C8606f.a
    /* JADX INFO: renamed from: b */
    public final void mo11259b(C8606f c8606f) {
    }
}
