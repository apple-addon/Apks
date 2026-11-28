package p312p1;

import com.google.android.material.search.SearchView;
import p308oi.a;

/* JADX INFO: renamed from: p1.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5678q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f68009b;

    public /* synthetic */ RunnableC5678q(Object obj, int i10) {
        this.f68008a = i10;
        this.f68009b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f68008a) {
            case 0:
                ((a) this.f68009b).invoke();
                break;
            default:
                ((SearchView) this.f68009b).i();
                break;
        }
    }
}
