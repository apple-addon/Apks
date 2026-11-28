package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f3610a = new Object();

    public static final void a(c0 c0Var) {
        int i10 = c0Var.f3598d;
        int[] iArr = c0Var.f3596b;
        Object[] objArr = c0Var.f3597c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f3610a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        c0Var.f3595a = false;
        c0Var.f3598d = i11;
    }
}
