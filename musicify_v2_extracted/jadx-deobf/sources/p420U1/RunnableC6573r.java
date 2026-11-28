package p420U1;

import android.os.Trace;
import androidx.compose.p555ui.platform.ViewOnAttachStateChangeListenerC8825b;
import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: U1.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6573r implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22105a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22106b;

    public /* synthetic */ RunnableC6573r(Object obj, int i10) {
        this.f22105a = i10;
        this.f22106b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f22106b;
        switch (this.f22105a) {
            case 0:
                ((InterfaceC21222a) obj).invoke();
                return;
            default:
                ViewOnAttachStateChangeListenerC8825b viewOnAttachStateChangeListenerC8825b = (ViewOnAttachStateChangeListenerC8825b) obj;
                Trace.beginSection("measureAndLayout");
                try {
                    viewOnAttachStateChangeListenerC8825b.f30560d.m11485x(true);
                    Unit unit = Unit.f64582a;
                    Trace.endSection();
                    Trace.beginSection("checkForSemanticsChanges");
                    try {
                        viewOnAttachStateChangeListenerC8825b.m11516n();
                        Trace.endSection();
                        viewOnAttachStateChangeListenerC8825b.f30576l0 = false;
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
