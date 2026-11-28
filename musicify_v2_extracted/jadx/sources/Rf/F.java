package Rf;

import android.os.RemoteException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2018d f18253b;

    public F(C2018d c2018d) {
        Objects.requireNonNull(c2018d);
        this.f18253b = c2018d;
    }

    @Override // Rf.C
    public final void b() {
        C2018d c2018d = this.f18253b;
        synchronized (c2018d.f18264f) {
            try {
                if (c2018d.l.get() > 0 && c2018d.l.decrementAndGet() > 0) {
                    c2018d.f18260b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (c2018d.f18271n != null) {
                    c2018d.f18260b.b("Unbind from service.", new Object[0]);
                    c2018d.f18259a.unbindService(c2018d.f18270m);
                    c2018d.f18265g = false;
                    c2018d.f18271n = null;
                    c2018d.f18270m = null;
                }
                HashSet hashSet = c2018d.f18263e;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Ve.l) it.next()).c(new RemoteException(String.valueOf(c2018d.f18261c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
