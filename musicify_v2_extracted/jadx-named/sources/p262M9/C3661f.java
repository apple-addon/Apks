package p262M9;

import android.view.MenuItem;
import androidx.fragment.app.C8990H;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/* JADX INFO: renamed from: M9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3661f implements BottomNavigationView.InterfaceC17555b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8990H f12484a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MainContentActivity f12485b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3663h f12486c;

    public C3661f(C3663h c3663h, C8990H c8990h, MainContentActivity mainContentActivity) {
        this.f12486c = c3663h;
        this.f12484a = c8990h;
        this.f12485b = mainContentActivity;
    }

    @Override // p900uf.AbstractC23524j.b
    /* JADX INFO: renamed from: a */
    public final boolean mo5664a(MenuItem menuItem) {
        C8990H c8990h = this.f12484a;
        if (c8990h.m12166Q()) {
            return false;
        }
        int itemId = menuItem.getItemId();
        C3663h c3663h = this.f12486c;
        String str = C3663h.f12490e.get(Integer.valueOf(itemId));
        if (c3663h.f12491a == str) {
            return false;
        }
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        EnumC13331b.m16921t(this.f12485b, ClickEvent.ClickTargetType.tab, ClickEvent.ClickActionType.NAVIGATE, str, null, null, null);
        c3663h.m5667b(c8990h, menuItem.getItemId());
        return true;
    }
}
