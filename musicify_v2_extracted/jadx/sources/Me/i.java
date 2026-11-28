package Me;

import android.os.RemoteException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f12466b;

    public i(n nVar) {
        Objects.requireNonNull(nVar);
        this.f12466b = nVar;
    }

    @Override // Me.e
    public final void b() {
        n nVar = this.f12466b;
        synchronized (nVar.f12477f) {
            try {
                if (nVar.f12482k.get() > 0 && nVar.f12482k.decrementAndGet() > 0) {
                    nVar.f12473b.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (nVar.f12483m != null) {
                    nVar.f12473b.c("Unbind from service.", new Object[0]);
                    nVar.f12472a.unbindService(nVar.l);
                    nVar.f12478g = false;
                    nVar.f12483m = null;
                    nVar.l = null;
                }
                HashSet hashSet = nVar.f12476e;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Ve.l) it.next()).c(new RemoteException(String.valueOf(nVar.f12474c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
