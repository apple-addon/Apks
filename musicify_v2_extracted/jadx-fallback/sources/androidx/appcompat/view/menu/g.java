package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements android.content.DialogInterface.OnKeyListener, android.content.DialogInterface.OnClickListener, android.content.DialogInterface.OnDismissListener, androidx.appcompat.view.menu.j.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.appcompat.view.menu.m f29451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.d f29452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.view.menu.d f29453c;

    @Override // androidx.appcompat.view.menu.j.a
    public final void c(androidx.appcompat.view.menu.f r1, boolean r2) {
            r0 = this;
            if (r2 != 0) goto L6
            androidx.appcompat.view.menu.m r2 = r0.f29451a
            if (r1 != r2) goto Ld
        L6:
            androidx.appcompat.app.d r0 = r0.f29452b
            if (r0 == 0) goto Ld
            r0.dismiss()
        Ld:
            return
    }

    @Override // androidx.appcompat.view.menu.j.a
    public final boolean d(androidx.appcompat.view.menu.f r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface r2, int r3) {
            r1 = this;
            androidx.appcompat.view.menu.d r2 = r1.f29453c
            androidx.appcompat.view.menu.d$a r0 = r2.f29419f
            if (r0 != 0) goto Ld
            androidx.appcompat.view.menu.d$a r0 = new androidx.appcompat.view.menu.d$a
            r0.<init>(r2)
            r2.f29419f = r0
        Ld:
            androidx.appcompat.view.menu.d$a r2 = r2.f29419f
            androidx.appcompat.view.menu.h r2 = r2.c(r3)
            androidx.appcompat.view.menu.m r1 = r1.f29451a
            r3 = 0
            r0 = 0
            r1.q(r2, r0, r3)
            return
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(android.content.DialogInterface r2) {
            r1 = this;
            androidx.appcompat.view.menu.d r2 = r1.f29453c
            androidx.appcompat.view.menu.m r1 = r1.f29451a
            r0 = 1
            r2.c(r1, r0)
            return
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(android.content.DialogInterface r4, int r5, android.view.KeyEvent r6) {
            r3 = this;
            androidx.appcompat.view.menu.m r0 = r3.f29451a
            r1 = 82
            if (r5 == r1) goto L9
            r1 = 4
            if (r5 != r1) goto L5b
        L9:
            int r1 = r6.getAction()
            r2 = 1
            if (r1 != 0) goto L2e
            int r1 = r6.getRepeatCount()
            if (r1 != 0) goto L2e
            androidx.appcompat.app.d r4 = r3.f29452b
            android.view.Window r4 = r4.getWindow()
            if (r4 == 0) goto L5b
            android.view.View r4 = r4.getDecorView()
            if (r4 == 0) goto L5b
            android.view.KeyEvent$DispatcherState r4 = r4.getKeyDispatcherState()
            if (r4 == 0) goto L5b
            r4.startTracking(r6, r3)
            return r2
        L2e:
            int r1 = r6.getAction()
            if (r1 != r2) goto L5b
            boolean r1 = r6.isCanceled()
            if (r1 != 0) goto L5b
            androidx.appcompat.app.d r3 = r3.f29452b
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto L5b
            android.view.View r3 = r3.getDecorView()
            if (r3 == 0) goto L5b
            android.view.KeyEvent$DispatcherState r3 = r3.getKeyDispatcherState()
            if (r3 == 0) goto L5b
            boolean r3 = r3.isTracking(r6)
            if (r3 == 0) goto L5b
            r0.c(r2)
            r4.dismiss()
            return r2
        L5b:
            r3 = 0
            boolean r3 = r0.performShortcut(r5, r6, r3)
            return r3
    }
}
