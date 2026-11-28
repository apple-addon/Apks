package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H0 implements InterfaceC5296o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0 f63052a = new H0();

    @Override // p233l0.InterfaceC5296o
    public final int a(int i10, int i11) {
        if (i11 == 10) {
            return 32;
        }
        if (i11 == 13) {
            return 65279;
        }
        return i11;
    }

    public final String toString() {
        return "SingleLineCodepointTransformation";
    }
}
