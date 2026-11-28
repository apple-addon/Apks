package J4;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import kotlin.Unit;

/* JADX INFO: renamed from: J4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1374b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8432b;

    public /* synthetic */ RunnableC1374b(Object obj, int i10) {
        this.f8431a = i10;
        this.f8432b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f8432b;
        switch (this.f8431a) {
            case 0:
                C1384d c1384d = (C1384d) obj;
                c1384d.getClass();
                IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
                int i10 = Build.VERSION.SDK_INT;
                C1384d.a aVar = c1384d.f8470d;
                Context context = c1384d.f8467a;
                if (i10 >= 33) {
                    context.registerReceiver(aVar, intentFilter, 2);
                } else {
                    context.registerReceiver(aVar, intentFilter);
                }
                c1384d.a();
                return;
            case 1:
                ((N4.m.e) obj).b();
                return;
            default:
                androidx.compose.ui.platform.a aVar2 = (androidx.compose.ui.platform.a) obj;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!aVar2.f30056h.isEmpty()) {
                    try {
                        aVar2.f30056h.removeLast().invoke();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                Unit unit = Unit.f62964a;
                Trace.endSection();
                return;
        }
    }
}
