package p278N4;

import android.util.SparseArray;

/* JADX INFO: renamed from: N4.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3840u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ServiceConnectionC3841v.a f13070a;

    public RunnableC3840u(ServiceConnectionC3841v.a aVar) {
        this.f13070a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SparseArray<C3832m.c> sparseArray = this.f13070a.f13087h;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.valueAt(i10).mo5891a(null);
        }
        sparseArray.clear();
    }
}
