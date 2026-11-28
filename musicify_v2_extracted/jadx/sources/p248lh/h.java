package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f64513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f64514b;

    public final synchronized void a(g gVar) {
        try {
            g gVar2 = this.f64514b;
            if (gVar2 != null) {
                gVar2.f64512c = gVar;
                this.f64514b = gVar;
            } else {
                if (this.f64513a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f64514b = gVar;
                this.f64513a = gVar;
            }
            notifyAll();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized g b() {
        g gVar;
        gVar = this.f64513a;
        if (gVar != null) {
            g gVar2 = gVar.f64512c;
            this.f64513a = gVar2;
            if (gVar2 == null) {
                this.f64514b = null;
            }
        }
        return gVar;
    }
}
