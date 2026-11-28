package p808p1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.Unit;
import p108F.C1181H;

/* JADX INFO: renamed from: p1.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC21461l implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        C1181H<ViewTreeObserverOnGlobalLayoutListenerC8824a> c1181h = ViewTreeObserverOnGlobalLayoutListenerC8824a.f30436n1;
        synchronized (c1181h) {
            try {
                Object[] objArr = c1181h.f3536a;
                int i10 = c1181h.f3537b;
                for (int i11 = 0; i11 < i10; i11++) {
                    ViewTreeObserverOnGlobalLayoutListenerC8824a.m11454q(((ViewTreeObserverOnGlobalLayoutListenerC8824a) objArr[i11]).getRoot());
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
