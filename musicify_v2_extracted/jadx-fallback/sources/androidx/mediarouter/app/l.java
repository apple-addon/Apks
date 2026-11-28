package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class l extends androidx.fragment.app.DialogFragment {
    private static final java.lang.String ARGUMENT_SELECTOR = "selector";
    private android.app.Dialog mDialog;
    private N4.l mSelector;
    private boolean mUseDynamicGroup;

    public l() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mUseDynamicGroup = r0
            r0 = 1
            r1.setCancelable(r0)
            return
    }

    private void ensureRouteSelector() {
            r2 = this;
            N4.l r0 = r2.mSelector
            if (r0 != 0) goto L1e
            android.os.Bundle r0 = r2.getArguments()
            if (r0 == 0) goto L16
            java.lang.String r1 = "selector"
            android.os.Bundle r0 = r0.getBundle(r1)
            N4.l r0 = N4.l.b(r0)
            r2.mSelector = r0
        L16:
            N4.l r0 = r2.mSelector
            if (r0 != 0) goto L1e
            N4.l r0 = N4.l.f12822c
            r2.mSelector = r0
        L1e:
            return
    }

    public N4.l getRouteSelector() {
            r0 = this;
            r0.ensureRouteSelector()
            N4.l r0 = r0.mSelector
            return r0
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o, android.content.ComponentCallbacks
    public void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            super.onConfigurationChanged(r1)
            android.app.Dialog r1 = r0.mDialog
            if (r1 == 0) goto L16
            boolean r0 = r0.mUseDynamicGroup
            if (r0 == 0) goto L11
            androidx.mediarouter.app.q r1 = (androidx.mediarouter.app.q) r1
            r1.j()
            return
        L11:
            androidx.mediarouter.app.i r1 = (androidx.mediarouter.app.i) r1
            r1.s()
        L16:
            return
    }

    public androidx.mediarouter.app.i onCreateControllerDialog(android.content.Context r1, android.os.Bundle r2) {
            r0 = this;
            androidx.mediarouter.app.i r0 = new androidx.mediarouter.app.i
            r2 = 0
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            boolean r0 = r1.mUseDynamicGroup
            if (r0 == 0) goto L14
            android.content.Context r2 = r1.getContext()
            androidx.mediarouter.app.q r2 = r1.onCreateDynamicControllerDialog(r2)
            r1.mDialog = r2
            N4.l r0 = r1.mSelector
            r2.i(r0)
            goto L1e
        L14:
            android.content.Context r0 = r1.getContext()
            androidx.mediarouter.app.i r2 = r1.onCreateControllerDialog(r0, r2)
            r1.mDialog = r2
        L1e:
            android.app.Dialog r1 = r1.mDialog
            return r1
    }

    public androidx.mediarouter.app.q onCreateDynamicControllerDialog(android.content.Context r1) {
            r0 = this;
            androidx.mediarouter.app.q r0 = new androidx.mediarouter.app.q
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public void onStop() {
            r1 = this;
            super.onStop()
            android.app.Dialog r0 = r1.mDialog
            if (r0 == 0) goto L11
            boolean r1 = r1.mUseDynamicGroup
            if (r1 != 0) goto L11
            androidx.mediarouter.app.i r0 = (androidx.mediarouter.app.i) r0
            r1 = 0
            r0.i(r1)
        L11:
            return
    }

    public void setRouteSelector(N4.l r4) {
            r3 = this;
            if (r4 == 0) goto L32
            r3.ensureRouteSelector()
            N4.l r0 = r3.mSelector
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L31
            r3.mSelector = r4
            android.os.Bundle r0 = r3.getArguments()
            if (r0 != 0) goto L1a
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
        L1a:
            java.lang.String r1 = "selector"
            android.os.Bundle r2 = r4.f12823a
            r0.putBundle(r1, r2)
            r3.setArguments(r0)
            android.app.Dialog r0 = r3.mDialog
            if (r0 == 0) goto L31
            boolean r3 = r3.mUseDynamicGroup
            if (r3 == 0) goto L31
            androidx.mediarouter.app.q r0 = (androidx.mediarouter.app.q) r0
            r0.i(r4)
        L31:
            return
        L32:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "selector must not be null"
            r3.<init>(r4)
            throw r3
    }

    public void setUseDynamicGroup(boolean r2) {
            r1 = this;
            android.app.Dialog r0 = r1.mDialog
            if (r0 != 0) goto L7
            r1.mUseDynamicGroup = r2
            return
        L7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This must be called before creating dialog"
            r1.<init>(r2)
            throw r1
    }
}
