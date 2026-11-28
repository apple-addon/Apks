package p196J4;

import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: renamed from: J4.z2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2821z2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9263b;

    public /* synthetic */ RunnableC2821z2(Object obj, int i10) {
        this.f9262a = i10;
        this.f9263b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f9263b;
        switch (this.f9262a) {
            case 0:
                C2572G2 c2572g2 = (C2572G2) obj;
                AbstractServiceC2732k3.a aVar = c2572g2.f8190w;
                if (aVar != null) {
                    AbstractServiceC2732k3.this.m4480g(c2572g2.f8178k, false);
                }
                break;
            default:
                int i10 = BottomAppBar.f55778W0;
                ((View) obj).requestLayout();
                break;
        }
    }
}
