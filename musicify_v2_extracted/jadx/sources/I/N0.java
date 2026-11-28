package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0 f6636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0.d f6637b;

    public N0(C0 c10, C0.d dVar) {
        this.f6636a = c10;
        this.f6637b = dVar;
    }

    @Override // p506z0.Q
    public final void dispose() {
        this.f6636a.f6566i.remove(this.f6637b);
    }
}
