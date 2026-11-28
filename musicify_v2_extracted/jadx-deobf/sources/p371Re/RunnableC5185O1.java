package p371Re;

import android.util.SparseArray;
import java.util.List;

/* JADX INFO: renamed from: Re.O1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC5185O1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ C5155I1 f17724a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ List f17725b;

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f17724a;
        c5155i1.mo7517g();
        SparseArray<Long> sparseArrayM7990r = c5155i1.m7964d().m7990r();
        for (C5187O3 c5187o3 : this.f17725b) {
            if (!sparseArrayM7990r.contains(c5187o3.f17732c) || sparseArrayM7990r.get(c5187o3.f17732c).longValue() < c5187o3.f17731b) {
                c5155i1.m7461C().add(c5187o3);
            }
        }
        c5155i1.m7466H();
    }
}
