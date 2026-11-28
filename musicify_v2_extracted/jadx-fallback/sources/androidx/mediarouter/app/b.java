package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b extends p468x2.AbstractC6758b {
    private static final java.lang.String TAG = "MRActionProvider";
    private androidx.mediarouter.app.c mButton;
    private androidx.mediarouter.app.m mDialogFactory;
    private final N4.m mRouter;
    private N4.l mSelector;

    public b(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            N4.l r0 = N4.l.f12822c
            r1.mSelector = r0
            androidx.mediarouter.app.m r0 = androidx.mediarouter.app.m.getDefault()
            r1.mDialogFactory = r0
            N4.m r2 = N4.m.d(r2)
            r1.mRouter = r2
            return
    }

    @java.lang.Deprecated
    public void enableDynamicGroup() {
            r2 = this;
            N4.m r0 = r2.mRouter
            r0.getClass()
            N4.m.b()
            N4.a r0 = N4.m.c()
            N4.q r0 = r0.f12737v
            if (r0 != 0) goto L16
            N4.q$a r0 = new N4.q$a
            r0.<init>()
            goto L1c
        L16:
            N4.q$a r1 = new N4.q$a
            r1.<init>(r0)
            r0 = r1
        L1c:
            r1 = 2
            r0.f12884a = r1
            N4.m r2 = r2.mRouter
            N4.q r1 = new N4.q
            r1.<init>(r0)
            r2.getClass()
            N4.m.l(r1)
            return
    }

    public androidx.mediarouter.app.m getDialogFactory() {
            r0 = this;
            androidx.mediarouter.app.m r0 = r0.mDialogFactory
            return r0
    }

    public androidx.mediarouter.app.c getMediaRouteButton() {
            r0 = this;
            androidx.mediarouter.app.c r0 = r0.mButton
            return r0
    }

    public N4.l getRouteSelector() {
            r0 = this;
            N4.l r0 = r0.mSelector
            return r0
    }

    @Override // p468x2.AbstractC6758b
    public android.view.View onCreateActionView() {
            r4 = this;
            androidx.mediarouter.app.c r0 = r4.onCreateMediaRouteButton()
            r4.mButton = r0
            r1 = 1
            r0.setCheatSheetEnabled(r1)
            androidx.mediarouter.app.c r0 = r4.mButton
            N4.l r1 = r4.mSelector
            r0.setRouteSelector(r1)
            androidx.mediarouter.app.c r0 = r4.mButton
            androidx.mediarouter.app.m r1 = r4.mDialogFactory
            r0.setDialogFactory(r1)
            androidx.mediarouter.app.c r0 = r4.mButton
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r2 = -2
            r3 = -1
            r1.<init>(r2, r3)
            r0.setLayoutParams(r1)
            androidx.mediarouter.app.c r4 = r4.mButton
            return r4
    }

    public androidx.mediarouter.app.c onCreateMediaRouteButton() {
            r1 = this;
            androidx.mediarouter.app.c r0 = new androidx.mediarouter.app.c
            android.content.Context r1 = r1.getContext()
            r0.<init>(r1)
            return r0
    }

    @Override // p468x2.AbstractC6758b
    public boolean onPerformDefaultAction() {
            r0 = this;
            androidx.mediarouter.app.c r0 = r0.mButton
            if (r0 == 0) goto L9
            boolean r0 = r0.showDialog()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @java.lang.Deprecated
    public void setAlwaysVisible(boolean r1) {
            r0 = this;
            return
    }

    public void setDialogFactory(androidx.mediarouter.app.m r2) {
            r1 = this;
            if (r2 == 0) goto L10
            androidx.mediarouter.app.m r0 = r1.mDialogFactory
            if (r0 == r2) goto Lf
            r1.mDialogFactory = r2
            androidx.mediarouter.app.c r1 = r1.mButton
            if (r1 == 0) goto Lf
            r1.setDialogFactory(r2)
        Lf:
            return
        L10:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "factory must not be null"
            r1.<init>(r2)
            throw r1
    }

    public void setRouteSelector(N4.l r2) {
            r1 = this;
            if (r2 == 0) goto L14
            N4.l r0 = r1.mSelector
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L13
            r1.mSelector = r2
            androidx.mediarouter.app.c r1 = r1.mButton
            if (r1 == 0) goto L13
            r1.setRouteSelector(r2)
        L13:
            return
        L14:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "selector must not be null"
            r1.<init>(r2)
            throw r1
    }
}
