package androidx.mediarouter.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import p468x2.AbstractC6758b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends AbstractC6758b {
    private static final String TAG = "MRActionProvider";
    private c mButton;
    private m mDialogFactory;
    private final N4.m mRouter;
    private N4.l mSelector;

    public b(Context context) {
        super(context);
        this.mSelector = N4.l.f12822c;
        this.mDialogFactory = m.getDefault();
        this.mRouter = N4.m.d(context);
    }

    @Deprecated
    public void enableDynamicGroup() {
        this.mRouter.getClass();
        N4.m.b();
        N4.q qVar = N4.m.c().f12737v;
        N4.q.a aVar = qVar == null ? new N4.q.a() : new N4.q.a(qVar);
        aVar.f12884a = 2;
        N4.m mVar = this.mRouter;
        N4.q qVar2 = new N4.q(aVar);
        mVar.getClass();
        N4.m.l(qVar2);
    }

    public m getDialogFactory() {
        return this.mDialogFactory;
    }

    public c getMediaRouteButton() {
        return this.mButton;
    }

    public N4.l getRouteSelector() {
        return this.mSelector;
    }

    @Override // p468x2.AbstractC6758b
    public View onCreateActionView() {
        c cVarOnCreateMediaRouteButton = onCreateMediaRouteButton();
        this.mButton = cVarOnCreateMediaRouteButton;
        cVarOnCreateMediaRouteButton.setCheatSheetEnabled(true);
        this.mButton.setRouteSelector(this.mSelector);
        this.mButton.setDialogFactory(this.mDialogFactory);
        this.mButton.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        return this.mButton;
    }

    public c onCreateMediaRouteButton() {
        return new c(getContext());
    }

    @Override // p468x2.AbstractC6758b
    public boolean onPerformDefaultAction() {
        c cVar = this.mButton;
        if (cVar != null) {
            return cVar.showDialog();
        }
        return false;
    }

    public void setDialogFactory(m mVar) {
        if (mVar == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        if (this.mDialogFactory != mVar) {
            this.mDialogFactory = mVar;
            c cVar = this.mButton;
            if (cVar != null) {
                cVar.setDialogFactory(mVar);
            }
        }
    }

    public void setRouteSelector(N4.l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.mSelector.equals(lVar)) {
            return;
        }
        this.mSelector = lVar;
        c cVar = this.mButton;
        if (cVar != null) {
            cVar.setRouteSelector(lVar);
        }
    }

    @Deprecated
    public void setAlwaysVisible(boolean z10) {
    }
}
