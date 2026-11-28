package Re;

import android.util.SparseArray;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class O1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ I1 f17498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ List f17499b;

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17498a;
        i10.g();
        SparseArray<Long> sparseArrayR = i10.d().r();
        for (O3 o10 : this.f17499b) {
            if (!sparseArrayR.contains(o10.f17506c) || sparseArrayR.get(o10.f17506c).longValue() < o10.f17505b) {
                i10.C().add(o10);
            }
        }
        i10.H();
    }
}
