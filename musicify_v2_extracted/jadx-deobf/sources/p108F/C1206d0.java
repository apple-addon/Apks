package p108F;

/* JADX INFO: renamed from: F.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1206d0 {

    /* JADX INFO: renamed from: a */
    public static final Object f3620a = new Object();

    /* JADX INFO: renamed from: a */
    public static final void m2109a(C1204c0 c1204c0) {
        int i10 = c1204c0.f3608d;
        int[] iArr = c1204c0.f3606b;
        Object[] objArr = c1204c0.f3607c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f3620a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        c1204c0.f3605a = false;
        c1204c0.f3608d = i11;
    }
}
