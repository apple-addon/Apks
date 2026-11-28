package p196J4;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.Unit;
import p278N4.C3832m;

/* JADX INFO: renamed from: J4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2674b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8526a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8527b;

    public /* synthetic */ RunnableC2674b(Object obj, int i10) {
        this.f8526a = i10;
        this.f8527b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8527b;
        switch (this.f8526a) {
            case 0:
                C2686d c2686d = (C2686d) obj;
                c2686d.getClass();
                IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
                int i10 = Build.VERSION.SDK_INT;
                C2686d.a aVar = c2686d.f8565d;
                Context context = c2686d.f8562a;
                if (i10 >= 33) {
                    context.registerReceiver(aVar, intentFilter, 2);
                } else {
                    context.registerReceiver(aVar, intentFilter);
                }
                c2686d.m4320a();
                return;
            case 1:
                ((C3832m.e) obj).m5897b();
                return;
            default:
                ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = (ViewTreeObserverOnGlobalLayoutListenerC8824a) obj;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!viewTreeObserverOnGlobalLayoutListenerC8824a.f30494h.isEmpty()) {
                    try {
                        viewTreeObserverOnGlobalLayoutListenerC8824a.f30494h.removeLast().invoke();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                Unit unit = Unit.f64582a;
                Trace.endSection();
                return;
        }
    }
}
