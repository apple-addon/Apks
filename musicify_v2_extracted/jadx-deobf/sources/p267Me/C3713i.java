package p267Me;

import android.os.RemoteException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Me.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3713i extends AbstractRunnableC3709e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3718n f12618b;

    public C3713i(C3718n c3718n) {
        Objects.requireNonNull(c3718n);
        this.f12618b = c3718n;
    }

    @Override // p267Me.AbstractRunnableC3709e
    /* JADX INFO: renamed from: b */
    public final void mo5196b() {
        C3718n c3718n = this.f12618b;
        synchronized (c3718n.f12629f) {
            try {
                if (c3718n.f12634k.get() > 0 && c3718n.f12634k.decrementAndGet() > 0) {
                    c3718n.f12625b.m5730c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (c3718n.f12636m != null) {
                    c3718n.f12625b.m5730c("Unbind from service.", new Object[0]);
                    c3718n.f12624a.unbindService(c3718n.f12635l);
                    c3718n.f12630g = false;
                    c3718n.f12636m = null;
                    c3718n.f12635l = null;
                }
                HashSet hashSet = c3718n.f12628e;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((C7202l) it.next()).m9687c(new RemoteException(String.valueOf(c3718n.f12626c).concat(" : Binder has died.")));
                }
                hashSet.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
