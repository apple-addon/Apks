package R3;

import android.util.SparseArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J3.E f16686c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<V> f16685b = new SparseArray<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16684a = -1;

    public P(J3.E e10) {
        this.f16686c = e10;
    }

    public final V a(int i10) {
        SparseArray<V> sparseArray;
        if (this.f16684a == -1) {
            this.f16684a = 0;
        }
        while (true) {
            int i11 = this.f16684a;
            sparseArray = this.f16685b;
            if (i11 <= 0 || i10 >= sparseArray.keyAt(i11)) {
                break;
            }
            this.f16684a--;
        }
        while (this.f16684a < sparseArray.size() - 1 && i10 >= sparseArray.keyAt(this.f16684a + 1)) {
            this.f16684a++;
        }
        return sparseArray.valueAt(this.f16684a);
    }
}
