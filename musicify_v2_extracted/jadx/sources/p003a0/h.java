package p003a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f28635a;

    static {
        e eVar = new e(50);
        f28635a = new g(eVar, eVar, eVar, eVar);
    }

    public static final g a(float f10) {
        c cVar = new c(f10);
        return new g(cVar, cVar, cVar, cVar);
    }

    public static g b(float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return new g(new c(f10), new c(f11), new c(f12), new c(f13));
    }
}
