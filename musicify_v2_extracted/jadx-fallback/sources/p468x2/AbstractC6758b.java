package p468x2;

/* JADX INFO: renamed from: x2.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6758b {
    private static final java.lang.String TAG = "ActionProvider(support)";
    private final android.content.Context mContext;
    private p468x2.AbstractC6758b.a mSubUiVisibilityListener;
    private p468x2.AbstractC6758b.InterfaceC0882b mVisibilityListener;

    /* JADX INFO: renamed from: x2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: x2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0882b {
    }

    public AbstractC6758b(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.mContext = r1
            return
    }

    public android.content.Context getContext() {
            r0 = this;
            android.content.Context r0 = r0.mContext
            return r0
    }

    public boolean hasSubMenu() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isVisible() {
            r0 = this;
            r0 = 1
            return r0
    }

    public abstract android.view.View onCreateActionView();

    public android.view.View onCreateActionView(android.view.MenuItem r1) {
            r0 = this;
            android.view.View r0 = r0.onCreateActionView()
            return r0
    }

    public boolean onPerformDefaultAction() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void onPrepareSubMenu(android.view.SubMenu r1) {
            r0 = this;
            return
    }

    public boolean overridesItemVisibility() {
            r0 = this;
            r0 = 0
            return r0
    }

    public void refreshVisibility() {
            r1 = this;
            x2.b$b r0 = r1.mVisibilityListener
            if (r0 == 0) goto L1b
            boolean r0 = r1.overridesItemVisibility()
            if (r0 == 0) goto L1b
            x2.b$b r0 = r1.mVisibilityListener
            r1.isVisible()
            androidx.appcompat.view.menu.h$a r0 = (androidx.appcompat.view.menu.h.a) r0
            androidx.appcompat.view.menu.h r1 = r0.f29481a
            androidx.appcompat.view.menu.f r1 = r1.f29469n
            r0 = 1
            r1.f29436h = r0
            r1.p(r0)
        L1b:
            return
    }

    public void reset() {
            r1 = this;
            r0 = 0
            r1.mVisibilityListener = r0
            r1.mSubUiVisibilityListener = r0
            return
    }

    public void setSubUiVisibilityListener(p468x2.AbstractC6758b.a r1) {
            r0 = this;
            r0.mSubUiVisibilityListener = r1
            return
    }

    public void setVisibilityListener(p468x2.AbstractC6758b.InterfaceC0882b r1) {
            r0 = this;
            r0.mVisibilityListener = r1
            return
    }

    public void subUiVisibilityChanged(boolean r1) {
            r0 = this;
            x2.b$a r0 = r0.mSubUiVisibilityListener
            if (r0 == 0) goto L1a
            androidx.appcompat.widget.a r0 = (androidx.appcompat.widget.a) r0
            if (r1 == 0) goto L12
            androidx.appcompat.view.menu.j$a r1 = r0.f29375e
            if (r1 == 0) goto L1a
            androidx.appcompat.view.menu.f r0 = r0.f29373c
            r1.d(r0)
            return
        L12:
            androidx.appcompat.view.menu.f r0 = r0.f29373c
            if (r0 == 0) goto L1a
            r1 = 0
            r0.c(r1)
        L1a:
            return
    }
}
