package androidx.fragment.app;

import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C3224a;
import com.airbnb.epoxy.C3225b;
import com.airbnb.epoxy.EpoxyRecyclerView;

/* JADX INFO: renamed from: androidx.fragment.app.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2866n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31101b;

    public /* synthetic */ RunnableC2866n(Object obj, int i10) {
        this.f31100a = i10;
        this.f31101b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f31101b;
        switch (this.f31100a) {
            case 0:
                ((ComponentCallbacksC2867o) obj).lambda$performCreateView$0();
                break;
            default:
                C3224a c3224a = EpoxyRecyclerView.f37379u1;
                EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) obj;
                if (epoxyRecyclerView.f37385q1) {
                    epoxyRecyclerView.f37385q1 = false;
                    RecyclerView.f<?> adapter = epoxyRecyclerView.getAdapter();
                    if (adapter != null) {
                        epoxyRecyclerView.G0(null, true);
                        epoxyRecyclerView.f37382n1 = adapter;
                    }
                    if (C3225b.a(epoxyRecyclerView.getContext())) {
                        epoxyRecyclerView.getRecycledViewPool().a();
                    }
                }
                break;
        }
    }
}
