package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.util.SparseArray<V> f16685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J3.E f16686c;

    public P(J3.E r2) {
            r1 = this;
            r1.<init>()
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>()
            r1.f16685b = r0
            r1.f16686c = r2
            r2 = -1
            r1.f16684a = r2
            return
    }

    public final V a(int r4) {
            r3 = this;
            int r0 = r3.f16684a
            r1 = -1
            if (r0 != r1) goto L8
            r0 = 0
            r3.f16684a = r0
        L8:
            int r0 = r3.f16684a
            android.util.SparseArray<V> r1 = r3.f16685b
            if (r0 <= 0) goto L1b
            int r0 = r1.keyAt(r0)
            if (r4 >= r0) goto L1b
            int r0 = r3.f16684a
            int r0 = r0 + (-1)
            r3.f16684a = r0
            goto L8
        L1b:
            int r0 = r3.f16684a
            int r2 = r1.size()
            int r2 = r2 + (-1)
            if (r0 >= r2) goto L36
            int r0 = r3.f16684a
            int r0 = r0 + 1
            int r0 = r1.keyAt(r0)
            if (r4 < r0) goto L36
            int r0 = r3.f16684a
            int r0 = r0 + 1
            r3.f16684a = r0
            goto L1b
        L36:
            int r3 = r3.f16684a
            java.lang.Object r3 = r1.valueAt(r3)
            return r3
    }
}
