package p047C3;

import android.net.Uri;
import androidx.fragment.app.AbstractC9015d0;
import androidx.room.ExecutorC9462E;
import kotlin.jvm.internal.C19981l;
import p256M3.C3600b;
import p533Zf.AbstractC8282b;
import p533Zf.C8302v;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: C3.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0509X implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1691a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1692b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1693c;

    public /* synthetic */ RunnableC0509X(Object obj, int i10, Object obj2) {
        this.f1691a = i10;
        this.f1692b = obj;
        this.f1693c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1691a) {
            case 0:
                C8302v c8302v = (C8302v) this.f1692b;
                InterfaceFutureC8297q interfaceFutureC8297q = (InterfaceFutureC8297q) this.f1693c;
                if (c8302v.f28798a instanceof AbstractC8282b.b) {
                    interfaceFutureC8297q.cancel(false);
                    return;
                }
                return;
            case 1:
                C3600b.b bVar = (C3600b.b) this.f1692b;
                bVar.f12149k = false;
                bVar.m5595b((Uri) this.f1693c);
                return;
            case 2:
                AbstractC9015d0 this$0 = (AbstractC9015d0) this.f1692b;
                C19981l.m26525g(this$0, "this$0");
                AbstractC9015d0.a aVar = (AbstractC9015d0.a) this.f1693c;
                this$0.f31515b.remove(aVar);
                this$0.f31516c.remove(aVar);
                return;
            default:
                Runnable runnable = (Runnable) this.f1692b;
                ExecutorC9462E executorC9462E = (ExecutorC9462E) this.f1693c;
                try {
                    runnable.run();
                    return;
                } finally {
                    executorC9462E.m13812a();
                }
        }
    }
}
