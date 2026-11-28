package Qe;

import Re.H1;
import android.os.BadParcelableException;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C0;
import com.google.android.gms.internal.measurement.Y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f15822a;

    /* JADX INFO: renamed from: Qe.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0171a extends H1 {
    }

    public a(C0 c10) {
        this.f15822a = c10;
    }

    public final void a(InterfaceC0171a interfaceC0171a) {
        C0 c10 = this.f15822a;
        c10.getClass();
        synchronized (c10.f53400e) {
            for (int i10 = 0; i10 < c10.f53400e.size(); i10++) {
                try {
                    if (interfaceC0171a.equals(((Pair) c10.f53400e.get(i10)).first)) {
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C0.b bVar = new C0.b(interfaceC0171a);
            c10.f53400e.add(new Pair(interfaceC0171a, bVar));
            if (c10.f53403h != null) {
                try {
                    c10.f53403h.registerOnMeasurementEventListener(bVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                }
            }
            c10.b(new Y0(c10, bVar));
        }
    }
}
