package W;

/* JADX INFO: renamed from: W.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2641g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r.a f24505c;

    public C2641g(int i10, int i11, r.a aVar) {
        this.f24503a = i10;
        this.f24504b = i11;
        this.f24505c = aVar;
        if (i10 < 0) {
            R.d.a("startIndex should be >= 0");
        }
        if (i11 > 0) {
            return;
        }
        R.d.a("size should be > 0");
    }
}
