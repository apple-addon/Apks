package U1;

import android.os.Trace;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21829b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f21828a = i10;
        this.f21829b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f21829b;
        switch (this.f21828a) {
            case 0:
                ((p308oi.a) obj).invoke();
                return;
            default:
                androidx.compose.ui.platform.b bVar = (androidx.compose.ui.platform.b) obj;
                Trace.beginSection("measureAndLayout");
                try {
                    bVar.f30121d.x(true);
                    Unit unit = Unit.f62964a;
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        bVar.n();
                        Trace.endSection();
                        bVar.f30136l0 = false;
                        return;
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
        }
    }
}
