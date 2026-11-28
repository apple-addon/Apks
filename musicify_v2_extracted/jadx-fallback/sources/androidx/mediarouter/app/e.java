package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class e extends androidx.fragment.app.DialogFragment {
    private static final java.lang.String ARGUMENT_SELECTOR = "selector";
    private android.app.Dialog mDialog;
    private N4.l mSelector;
    private boolean mUseDynamicGroup;

    public e() {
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
    public void onConfigurationChanged(android.content.res.Configuration r5) {
            r4 = this;
            super.onConfigurationChanged(r5)
            android.app.Dialog r5 = r4.mDialog
            if (r5 != 0) goto L8
            return
        L8:
            boolean r4 = r4.mUseDynamicGroup
            r0 = -2
            if (r4 == 0) goto L38
            androidx.mediarouter.app.o r5 = (androidx.mediarouter.app.o) r5
            android.content.Context r4 = r5.f32288h
            android.content.res.Resources r1 = r4.getResources()
            r2 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r1 = r1.getBoolean(r2)
            r3 = -1
            if (r1 != 0) goto L21
            r1 = r3
            goto L25
        L21:
            int r1 = androidx.mediarouter.app.n.a(r4)
        L25:
            android.content.res.Resources r4 = r4.getResources()
            boolean r4 = r4.getBoolean(r2)
            if (r4 != 0) goto L30
            r0 = r3
        L30:
            android.view.Window r4 = r5.getWindow()
            r4.setLayout(r1, r0)
            return
        L38:
            androidx.mediarouter.app.d r5 = (androidx.mediarouter.app.d) r5
            android.view.Window r4 = r5.getWindow()
            android.content.Context r5 = r5.getContext()
            int r5 = androidx.mediarouter.app.n.a(r5)
            r4.setLayout(r5, r0)
            return
    }

    public androidx.mediarouter.app.d onCreateChooserDialog(android.content.Context r1, android.os.Bundle r2) {
            r0 = this;
            androidx.mediarouter.app.d r0 = new androidx.mediarouter.app.d
            r2 = 0
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment
    public android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            boolean r0 = r1.mUseDynamicGroup
            if (r0 == 0) goto L16
            android.content.Context r2 = r1.getContext()
            androidx.mediarouter.app.o r2 = r1.onCreateDynamicChooserDialog(r2)
            r1.mDialog = r2
            N4.l r0 = r1.getRouteSelector()
            r2.f(r0)
            goto L27
        L16:
            android.content.Context r0 = r1.getContext()
            androidx.mediarouter.app.d r2 = r1.onCreateChooserDialog(r0, r2)
            r1.mDialog = r2
            N4.l r0 = r1.getRouteSelector()
            r2.h(r0)
        L27:
            android.app.Dialog r1 = r1.mDialog
            return r1
    }

    public androidx.mediarouter.app.o onCreateDynamicChooserDialog(android.content.Context r1) {
            r0 = this;
            androidx.mediarouter.app.o r0 = new androidx.mediarouter.app.o
            r0.<init>(r1)
            return r0
    }

    public void setRouteSelector(N4.l r4) {
            r3 = this;
            if (r4 == 0) goto L38
            r3.ensureRouteSelector()
            N4.l r0 = r3.mSelector
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L37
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
            if (r0 == 0) goto L37
            boolean r3 = r3.mUseDynamicGroup
            if (r3 == 0) goto L32
            androidx.mediarouter.app.o r0 = (androidx.mediarouter.app.o) r0
            r0.f(r4)
            return
        L32:
            androidx.mediarouter.app.d r0 = (androidx.mediarouter.app.d) r0
            r0.h(r4)
        L37:
            return
        L38:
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
