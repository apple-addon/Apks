package p468x2;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;

/* JADX INFO: renamed from: x2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6758b {
    private static final String TAG = "ActionProvider(support)";
    private final Context mContext;
    private a mSubUiVisibilityListener;
    private InterfaceC0882b mVisibilityListener;

    /* JADX INFO: renamed from: x2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: x2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0882b {
    }

    public AbstractC6758b(Context context) {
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
        InterfaceC0882b interfaceC0882b = this.mVisibilityListener;
        isVisible();
        f fVar = h.this.f29469n;
        fVar.f29436h = true;
        fVar.p(true);
    }

    public void reset() {
        this.mVisibilityListener = null;
        this.mSubUiVisibilityListener = null;
    }

    public void setSubUiVisibilityListener(a aVar) {
        this.mSubUiVisibilityListener = aVar;
    }

    public void setVisibilityListener(InterfaceC0882b interfaceC0882b) {
        this.mVisibilityListener = interfaceC0882b;
    }

    public void subUiVisibilityChanged(boolean z10) {
        a aVar = this.mSubUiVisibilityListener;
        if (aVar != null) {
            androidx.appcompat.widget.a aVar2 = (androidx.appcompat.widget.a) aVar;
            if (z10) {
                j.a aVar3 = aVar2.f29375e;
                if (aVar3 != null) {
                    aVar3.d(aVar2.f29373c);
                    return;
                }
                return;
            }
            f fVar = aVar2.f29373c;
            if (fVar != null) {
                fVar.c(false);
            }
        }
    }

    public void onPrepareSubMenu(SubMenu subMenu) {
    }
}
