package p283ne;

/* JADX INFO: renamed from: ne.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5539n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static C5539n f66034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C5540o f66035c = new C5540o(0, 0, 0, false, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C5540o f66036a;

    public static synchronized C5539n a() {
        try {
            if (f66034b == null) {
                f66034b = new C5539n();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f66034b;
    }
}
