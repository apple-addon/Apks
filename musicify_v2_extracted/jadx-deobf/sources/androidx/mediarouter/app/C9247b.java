package androidx.mediarouter.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import p278N4.C3831l;
import p278N4.C3832m;
import p278N4.C3836q;
import p943x2.AbstractC24880b;

/* JADX INFO: renamed from: androidx.mediarouter.app.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C9247b extends AbstractC24880b {
    private static final String TAG = "MRActionProvider";
    private C9248c mButton;
    private C9258m mDialogFactory;
    private final C3832m mRouter;
    private C3831l mSelector;

    public C9247b(Context context) {
        super(context);
        this.mSelector = C3831l.f12980c;
        this.mDialogFactory = C9258m.getDefault();
        this.mRouter = C3832m.m5880d(context);
    }

    @Deprecated
    public void enableDynamicGroup() {
        this.mRouter.getClass();
        C3832m.m5878b();
        C3836q c3836q = C3832m.m5879c().f12892v;
        C3836q.a aVar = c3836q == null ? new C3836q.a() : new C3836q.a(c3836q);
        aVar.f13044a = 2;
        C3832m c3832m = this.mRouter;
        C3836q c3836q2 = new C3836q(aVar);
        c3832m.getClass();
        C3832m.m5887l(c3836q2);
    }

    public C9258m getDialogFactory() {
        return this.mDialogFactory;
    }

    public C9248c getMediaRouteButton() {
        return this.mButton;
    }

    public C3831l getRouteSelector() {
        return this.mSelector;
    }

    @Override // p943x2.AbstractC24880b
    public View onCreateActionView() {
        C9248c c9248cOnCreateMediaRouteButton = onCreateMediaRouteButton();
        this.mButton = c9248cOnCreateMediaRouteButton;
        c9248cOnCreateMediaRouteButton.setCheatSheetEnabled(true);
        this.mButton.setRouteSelector(this.mSelector);
        this.mButton.setDialogFactory(this.mDialogFactory);
        this.mButton.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        return this.mButton;
    }

    public C9248c onCreateMediaRouteButton() {
        return new C9248c(getContext());
    }

    @Override // p943x2.AbstractC24880b
    public boolean onPerformDefaultAction() {
        C9248c c9248c = this.mButton;
        if (c9248c != null) {
            return c9248c.showDialog();
        }
        return false;
    }

    public void setDialogFactory(C9258m c9258m) {
        if (c9258m == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        if (this.mDialogFactory != c9258m) {
            this.mDialogFactory = c9258m;
            C9248c c9248c = this.mButton;
            if (c9248c != null) {
                c9248c.setDialogFactory(c9258m);
            }
        }
    }

    public void setRouteSelector(C3831l c3831l) {
        if (c3831l == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.mSelector.equals(c3831l)) {
            return;
        }
        this.mSelector = c3831l;
        C9248c c9248c = this.mButton;
        if (c9248c != null) {
            c9248c.setRouteSelector(c3831l);
        }
    }

    @Deprecated
    public void setAlwaysVisible(boolean z10) {
    }
}
