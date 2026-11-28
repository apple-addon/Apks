package androidx.appcompat.view.menu;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8603c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnKeyListenerC8602b.d f29833a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8608h f29834b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8606f f29835c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ViewOnKeyListenerC8602b.c f29836d;

    public RunnableC8603c(ViewOnKeyListenerC8602b.c cVar, ViewOnKeyListenerC8602b.d dVar, C8608h c8608h, C8606f c8606f) {
        this.f29836d = cVar;
        this.f29833a = dVar;
        this.f29834b = c8608h;
        this.f29835c = c8606f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewOnKeyListenerC8602b.d dVar = this.f29833a;
        if (dVar != null) {
            ViewOnKeyListenerC8602b.c cVar = this.f29836d;
            ViewOnKeyListenerC8602b.this.f29815b0 = true;
            dVar.f29831b.m11235c(false);
            ViewOnKeyListenerC8602b.this.f29815b0 = false;
        }
        C8608h c8608h = this.f29834b;
        if (c8608h.isEnabled() && c8608h.hasSubMenu()) {
            this.f29835c.m11249q(c8608h, null, 4);
        }
    }
}
