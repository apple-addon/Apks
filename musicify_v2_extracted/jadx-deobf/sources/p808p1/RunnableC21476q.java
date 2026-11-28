package p808p1;

import com.google.android.material.search.SearchView;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: p1.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC21476q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f69695a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f69696b;

    public /* synthetic */ RunnableC21476q(Object obj, int i10) {
        this.f69695a = i10;
        this.f69696b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f69695a) {
            case 0:
                ((InterfaceC21222a) this.f69696b).invoke();
                break;
            default:
                ((SearchView) this.f69696b).m22457i();
                break;
        }
    }
}
