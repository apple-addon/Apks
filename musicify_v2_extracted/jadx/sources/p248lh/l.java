package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f64523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f64524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f64525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f64526d = true;

    public l(Object obj, j jVar, int i10) {
        this.f64523a = obj;
        this.f64524b = jVar;
        this.f64525c = i10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f64523a == lVar.f64523a && this.f64524b.equals(lVar.f64524b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f64524b.f64520d.hashCode() + this.f64523a.hashCode();
    }
}
