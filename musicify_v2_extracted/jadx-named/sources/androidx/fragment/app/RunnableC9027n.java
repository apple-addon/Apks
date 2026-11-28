package androidx.fragment.app;

import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C10408a;
import com.airbnb.epoxy.C10410b;
import com.airbnb.epoxy.EpoxyRecyclerView;

/* JADX INFO: renamed from: androidx.fragment.app.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9027n implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f31562a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f31563b;

    public /* synthetic */ RunnableC9027n(Object obj, int i10) {
        this.f31562a = i10;
        this.f31563b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f31563b;
        switch (this.f31562a) {
            case 0:
                ((ComponentCallbacksC9028o) obj).lambda$performCreateView$0();
                break;
            default:
                C10408a c10408a = EpoxyRecyclerView.f37965u1;
                EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) obj;
                if (epoxyRecyclerView.f37971q1) {
                    epoxyRecyclerView.f37971q1 = false;
                    RecyclerView.AbstractC9405f<?> adapter = epoxyRecyclerView.getAdapter();
                    if (adapter != null) {
                        epoxyRecyclerView.mo14889G0(null, true);
                        epoxyRecyclerView.f37968n1 = adapter;
                    }
                    if (C10410b.m14939a(epoxyRecyclerView.getContext())) {
                        epoxyRecyclerView.getRecycledViewPool().mo13608a();
                    }
                }
                break;
        }
    }
}
