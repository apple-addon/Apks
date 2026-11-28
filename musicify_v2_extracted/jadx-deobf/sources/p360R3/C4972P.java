package p360R3;

import android.util.SparseArray;
import p195J3.C2452E;

/* JADX INFO: renamed from: R3.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4972P<V> {

    /* JADX INFO: renamed from: c */
    public final C2452E f16896c;

    /* JADX INFO: renamed from: b */
    public final SparseArray<V> f16895b = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public int f16894a = -1;

    public C4972P(C2452E c2452e) {
        this.f16896c = c2452e;
    }

    /* JADX INFO: renamed from: a */
    public final V m7254a(int i10) {
        SparseArray<V> sparseArray;
        if (this.f16894a == -1) {
            this.f16894a = 0;
        }
        while (true) {
            int i11 = this.f16894a;
            sparseArray = this.f16895b;
            if (i11 <= 0 || i10 >= sparseArray.keyAt(i11)) {
                break;
            }
            this.f16894a--;
        }
        while (this.f16894a < sparseArray.size() - 1 && i10 >= sparseArray.keyAt(this.f16894a + 1)) {
            this.f16894a++;
        }
        return sparseArray.valueAt(this.f16894a);
    }
}
