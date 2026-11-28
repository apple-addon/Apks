package M9;

import android.view.MenuItem;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.G;
import androidx.fragment.app.H;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.common.MainContentActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements G.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f12335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomNavigationView f12336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f12337c;

    public g(h hVar, H h3, MainContentActivity mainContentActivity, ArrayList arrayList, BottomNavigationView bottomNavigationView) {
        this.f12337c = hVar;
        this.f12335a = h3;
        this.f12336b = bottomNavigationView;
    }

    @Override // androidx.fragment.app.G.p
    public final void c() {
        ComponentCallbacksC2867o componentCallbacksC2867oE;
        H h3 = this.f12335a;
        int iH = h3.H();
        h hVar = this.f12337c;
        if (iH == 0) {
            componentCallbacksC2867oE = h3.E(hVar.f12341c);
        } else {
            componentCallbacksC2867oE = h3.E(h3.f30884d.get(h3.H() - 1).getName());
        }
        if (componentCallbacksC2867oE == null || !(componentCallbacksC2867oE instanceof NavHostFragment)) {
            return;
        }
        NavHostFragment navHostFragment = (NavHostFragment) componentCallbacksC2867oE;
        hVar.f12339a = navHostFragment.getTag();
        MenuItem menuItemFindItem = this.f12336b.getMenu().findItem(navHostFragment.d1().f14735b.g().f14644g.f16926c);
        if (menuItemFindItem != null) {
            menuItemFindItem.setChecked(true);
        }
    }
}
