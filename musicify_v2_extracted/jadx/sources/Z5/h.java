package Z5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28169a;

        static {
            int[] iArr = new int[p198j6.f.values().length];
            try {
                iArr[p198j6.f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p198j6.f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28169a = iArr;
        }
    }

    public static final double a(int i10, int i11, int i12, int i13, p198j6.f fVar) {
        double d10 = ((double) i12) / ((double) i10);
        double d11 = ((double) i13) / ((double) i11);
        int i14 = a.f28169a[fVar.ordinal()];
        if (i14 == 1) {
            return Math.max(d10, d11);
        }
        if (i14 == 2) {
            return Math.min(d10, d11);
        }
        throw new p020ai.n();
    }
}
