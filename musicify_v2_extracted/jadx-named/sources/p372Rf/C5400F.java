package p372Rf;

import android.os.RemoteException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Rf.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5400F extends AbstractRunnableC5397C {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5405d f18489b;

    public C5400F(C5405d c5405d) {
        Objects.requireNonNull(c5405d);
        this.f18489b = c5405d;
    }

    @Override // p372Rf.AbstractRunnableC5397C
    /* JADX INFO: renamed from: b */
    public final void mo5747b() {
        C5405d c5405d = this.f18489b;
        synchronized (c5405d.f18500f) {
            try {
                if (c5405d.f18506l.get() > 0 && c5405d.f18506l.decrementAndGet() > 0) {
                    c5405d.f18496b.m8026b("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (c5405d.f18508n != null) {
                    c5405d.f18496b.m8026b("Unbind from service.", new Object[0]);
                    c5405d.f18495a.unbindService(c5405d.f18507m);
                    c5405d.f18501g = false;
                    c5405d.f18508n = null;
                    c5405d.f18507m = null;
                }
                HashSet hashSet = c5405d.f18499e;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((C7202l) it.next()).m9687c(new RemoteException(String.valueOf(c5405d.f18497c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
