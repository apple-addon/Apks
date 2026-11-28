package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.view.menu.b.d f29410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.view.menu.h f29411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.view.menu.f f29412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.view.menu.b.c f29413d;

    public c(androidx.appcompat.view.menu.b.c r1, androidx.appcompat.view.menu.b.d r2, androidx.appcompat.view.menu.h r3, androidx.appcompat.view.menu.f r4) {
            r0 = this;
            r0.<init>()
            r0.f29413d = r1
            r0.f29410a = r2
            r0.f29411b = r3
            r0.f29412c = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            androidx.appcompat.view.menu.b$d r0 = r4.f29410a
            if (r0 == 0) goto L15
            androidx.appcompat.view.menu.b$c r1 = r4.f29413d
            androidx.appcompat.view.menu.b r2 = r1.f29406a
            r3 = 1
            r2.f29393b0 = r3
            androidx.appcompat.view.menu.f r0 = r0.f29408b
            r2 = 0
            r0.c(r2)
            androidx.appcompat.view.menu.b r0 = r1.f29406a
            r0.f29393b0 = r2
        L15:
            androidx.appcompat.view.menu.h r0 = r4.f29411b
            boolean r1 = r0.isEnabled()
            if (r1 == 0) goto L2a
            boolean r1 = r0.hasSubMenu()
            if (r1 == 0) goto L2a
            androidx.appcompat.view.menu.f r4 = r4.f29412c
            r1 = 4
            r2 = 0
            r4.q(r0, r2, r1)
        L2a:
            return
    }
}
