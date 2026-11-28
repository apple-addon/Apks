package p943x2;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C8606f;
import androidx.appcompat.view.menu.C8608h;
import androidx.appcompat.view.menu.InterfaceC8610j;
import androidx.appcompat.widget.C8657a;

/* JADX INFO: renamed from: x2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC24880b {
    private static final String TAG = "ActionProvider(support)";
    private final Context mContext;
    private a mSubUiVisibilityListener;
    private b mVisibilityListener;

    /* JADX INFO: renamed from: x2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: x2.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    public AbstractC24880b(Context context) {
        this.mContext = context;
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean isVisible() {
        return true;
    }

    public abstract View onCreateActionView();

    public View onCreateActionView(MenuItem menuItem) {
        return onCreateActionView();
    }

    public boolean onPerformDefaultAction() {
        return false;
    }

    public boolean overridesItemVisibility() {
        return false;
    }

    public void refreshVisibility() {
        if (this.mVisibilityListener == null || !overridesItemVisibility()) {
            return;
        }
        b bVar = this.mVisibilityListener;
        isVisible();
        C8606f c8606f = C8608h.this.f29895n;
        c8606f.f29859h = true;
        c8606f.mo11248p(true);
    }

    public void reset() {
        this.mVisibilityListener = null;
        this.mSubUiVisibilityListener = null;
    }

    public void setSubUiVisibilityListener(a aVar) {
        this.mSubUiVisibilityListener = aVar;
    }

    public void setVisibilityListener(b bVar) {
        this.mVisibilityListener = bVar;
    }

    public void subUiVisibilityChanged(boolean z10) {
        a aVar = this.mSubUiVisibilityListener;
        if (aVar != null) {
            C8657a c8657a = (C8657a) aVar;
            if (z10) {
                InterfaceC8610j.a aVar2 = c8657a.f29797e;
                if (aVar2 != null) {
                    aVar2.mo11261d(c8657a.f29795c);
                    return;
                }
                return;
            }
            C8606f c8606f = c8657a.f29795c;
            if (c8606f != null) {
                c8606f.m11235c(false);
            }
        }
    }

    public void onPrepareSubMenu(SubMenu subMenu) {
    }
}
