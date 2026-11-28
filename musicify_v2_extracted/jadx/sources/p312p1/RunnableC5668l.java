package p312p1;

import F.H;
import androidx.compose.ui.platform.a;
import kotlin.Unit;

/* JADX INFO: renamed from: p1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC5668l implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        H<a> h3 = a.f29998n1;
        synchronized (h3) {
            try {
                Object[] objArr = h3.f3526a;
                int i10 = h3.f3527b;
                for (int i11 = 0; i11 < i10; i11++) {
                    a.q(((a) objArr[i11]).getRoot());
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
