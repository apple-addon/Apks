package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends p042bi.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0<Object> f3615b;

    public e0(c0<Object> c0Var) {
        this.f3615b = c0Var;
    }

    @Override // p042bi.D
    public final int a() {
        int i10 = this.f3614a;
        this.f3614a = i10 + 1;
        return this.f3615b.f(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f3614a < this.f3615b.h();
    }
}
