package Ve;

import java.util.Objects;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f24216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f24217b;

    public w(x xVar, k kVar) {
        this.f24216a = kVar;
        Objects.requireNonNull(xVar);
        this.f24217b = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.f24217b;
        synchronized (xVar.f24219b) {
            try {
                InterfaceC2603f interfaceC2603f = xVar.f24220c;
                if (interfaceC2603f != null) {
                    Exception excJ = this.f24216a.j();
                    C5538m.h(excJ);
                    interfaceC2603f.onFailure(excJ);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
