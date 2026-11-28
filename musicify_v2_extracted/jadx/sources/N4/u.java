package N4;

import android.util.SparseArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v.a f12909a;

    public u(v.a aVar) {
        this.f12909a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SparseArray<m.c> sparseArray = this.f12909a.f12925h;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.valueAt(i10).a(null);
        }
        sparseArray.clear();
    }
}
