package p132g0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends android.view.ActionMode.Callback2 implements android.view.ActionMode.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p132g0.v f58432a;

    public p(p132g0.v r1) {
            r0 = this;
            r0.<init>()
            r0.f58432a = r1
            return
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(android.view.ActionMode r1, android.view.MenuItem r2) {
            r0 = this;
            g0.v r0 = r0.f58432a
            r0.getClass()
            r0 = 0
            return r0
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(android.view.ActionMode r1, android.view.Menu r2) {
            r0 = this;
            g0.v r0 = r0.f58432a
            boolean r0 = r0.b(r2)
            return r0
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(android.view.ActionMode r1) {
            r0 = this;
            g0.v r0 = r0.f58432a
            r0.onDestroyActionMode()
            return
    }

    @Override // android.view.ActionMode.Callback2
    public final void onGetContentRect(android.view.ActionMode r2, android.view.View r3, android.graphics.Rect r4) {
            r1 = this;
            g0.v r1 = r1.f58432a
            U0.d r1 = r1.a()
            float r2 = r1.f21745a
            int r2 = java.lang.Math.round(r2)
            float r3 = r1.f21746b
            int r3 = java.lang.Math.round(r3)
            float r0 = r1.f21747c
            int r0 = java.lang.Math.round(r0)
            float r1 = r1.f21748d
            int r1 = java.lang.Math.round(r1)
            r4.set(r2, r3, r0, r1)
            return
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(android.view.ActionMode r1, android.view.Menu r2) {
            r0 = this;
            g0.v r0 = r0.f58432a
            boolean r0 = r0.c(r2)
            return r0
    }
}
