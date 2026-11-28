package M9;

import android.view.MenuItem;
import androidx.fragment.app.H;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements BottomNavigationView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f12332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainContentActivity f12333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f12334c;

    public f(h hVar, H h3, MainContentActivity mainContentActivity) {
        this.f12334c = hVar;
        this.f12332a = h3;
        this.f12333b = mainContentActivity;
    }

    @Override // uf.j.b
    public final boolean a(MenuItem menuItem) {
        H h3 = this.f12332a;
        if (h3.Q()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        h hVar = this.f12334c;
        String str = h.f12338e.get(Integer.valueOf(itemId));
        if (hVar.f12339a == str) {
            return false;
        }
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.b.t(this.f12333b, ClickEvent.ClickTargetType.tab, ClickEvent.ClickActionType.NAVIGATE, str, null, null, null);
        hVar.b(h3, menuItem.getItemId());
        return true;
    }
}
