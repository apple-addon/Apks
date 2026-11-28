package p424uf;

import android.view.MenuItem;
import androidx.appcompat.view.menu.f;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomNavigationView f76963a;

    public i(BottomNavigationView bottomNavigationView) {
        this.f76963a = bottomNavigationView;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(f fVar, MenuItem menuItem) {
        BottomNavigationView bottomNavigationView = this.f76963a;
        if (bottomNavigationView.f76969f == null || menuItem.getItemId() != bottomNavigationView.getSelectedItemId()) {
            j.b bVar = bottomNavigationView.f76968e;
            return (bVar == null || bVar.a(menuItem)) ? false : true;
        }
        bottomNavigationView.f76969f.a(menuItem);
        return true;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(f fVar) {
    }
}
