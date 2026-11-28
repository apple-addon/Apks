package p262M9;

import android.view.MenuItem;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.common.MainContentActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;

/* JADX INFO: renamed from: M9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3662g implements AbstractC8989G.p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8990H f12487a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BottomNavigationView f12488b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3663h f12489c;

    public C3662g(C3663h c3663h, C8990H c8990h, MainContentActivity mainContentActivity, ArrayList arrayList, BottomNavigationView bottomNavigationView) {
        this.f12489c = c3663h;
        this.f12487a = c8990h;
        this.f12488b = bottomNavigationView;
    }

    @Override // androidx.fragment.app.AbstractC8989G.p
    /* JADX INFO: renamed from: c */
    public final void mo5665c() {
        ComponentCallbacksC9028o componentCallbacksC9028oM12158E;
        C8990H c8990h = this.f12487a;
        int iM12160H = c8990h.m12160H();
        C3663h c3663h = this.f12489c;
        if (iM12160H == 0) {
            componentCallbacksC9028oM12158E = c8990h.m12158E(c3663h.f12493c);
        } else {
            componentCallbacksC9028oM12158E = c8990h.m12158E(c8990h.f31341d.get(c8990h.m12160H() - 1).getName());
        }
        if (componentCallbacksC9028oM12158E == null || !(componentCallbacksC9028oM12158E instanceof NavHostFragment)) {
            return;
        }
        NavHostFragment navHostFragment = (NavHostFragment) componentCallbacksC9028oM12158E;
        c3663h.f12491a = navHostFragment.getTag();
        MenuItem menuItemFindItem = this.f12488b.getMenu().findItem(navHostFragment.m13112d1().f14923b.m7308g().f14831g.f17142c);
        if (menuItemFindItem != null) {
            menuItemFindItem.setChecked(true);
        }
    }
}
