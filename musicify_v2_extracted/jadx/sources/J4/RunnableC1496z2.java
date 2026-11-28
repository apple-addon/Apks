package J4;

import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: renamed from: J4.z2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1496z2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9152b;

    public /* synthetic */ RunnableC1496z2(Object obj, int i10) {
        this.f9151a = i10;
        this.f9152b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f9152b;
        switch (this.f9151a) {
            case 0:
                G2 g10 = (G2) obj;
                AbstractServiceC1423k3.a aVar = g10.w;
                if (aVar != null) {
                    AbstractServiceC1423k3.this.g(g10.f8087k, false);
                }
                break;
            default:
                int i10 = BottomAppBar.f54330W0;
                ((View) obj).requestLayout();
                break;
        }
    }
}
