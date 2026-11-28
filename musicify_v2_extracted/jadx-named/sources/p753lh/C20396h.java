package p753lh;

/* JADX INFO: renamed from: lh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20396h {

    /* JADX INFO: renamed from: a */
    public C20395g f66159a;

    /* JADX INFO: renamed from: b */
    public C20395g f66160b;

    /* JADX INFO: renamed from: a */
    public final synchronized void m26875a(C20395g c20395g) {
        try {
            C20395g c20395g2 = this.f66160b;
            if (c20395g2 != null) {
                c20395g2.f66158c = c20395g;
                this.f66160b = c20395g;
            } else {
                if (this.f66159a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f66160b = c20395g;
                this.f66159a = c20395g;
            }
            notifyAll();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C20395g m26876b() {
        C20395g c20395g;
        c20395g = this.f66159a;
        if (c20395g != null) {
            C20395g c20395g2 = c20395g.f66158c;
            this.f66159a = c20395g2;
            if (c20395g2 == null) {
                this.f66160b = null;
            }
        }
        return c20395g;
    }
}
