package androidx.appcompat.view.menu;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.d f29410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f29411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f29412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b.c f29413d;

    public c(b.c cVar, b.d dVar, h hVar, f fVar) {
        this.f29413d = cVar;
        this.f29410a = dVar;
        this.f29411b = hVar;
        this.f29412c = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.d dVar = this.f29410a;
        if (dVar != null) {
            b.c cVar = this.f29413d;
            b.this.f29393b0 = true;
            dVar.f29408b.c(false);
            b.this.f29393b0 = false;
        }
        h hVar = this.f29411b;
        if (hVar.isEnabled() && hVar.hasSubMenu()) {
            this.f29412c.q(hVar, null, 4);
        }
    }
}
