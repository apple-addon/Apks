package p350Qe;

import android.os.BadParcelableException;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C16945C0;
import com.google.android.gms.internal.measurement.C17098Y0;
import p371Re.InterfaceC5150H1;

/* JADX INFO: renamed from: Qe.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4788a {

    /* JADX INFO: renamed from: a */
    public final C16945C0 f16018a;

    /* JADX INFO: renamed from: Qe.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends InterfaceC5150H1 {
    }

    public C4788a(C16945C0 c16945c0) {
        this.f16018a = c16945c0;
    }

    /* JADX INFO: renamed from: a */
    public final void m7065a(a aVar) {
        C16945C0 c16945c0 = this.f16018a;
        c16945c0.getClass();
        synchronized (c16945c0.f54841e) {
            for (int i10 = 0; i10 < c16945c0.f54841e.size(); i10++) {
                try {
                    if (aVar.equals(((Pair) c16945c0.f54841e.get(i10)).first)) {
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C16945C0.b bVar = new C16945C0.b(aVar);
            c16945c0.f54841e.add(new Pair(aVar, bVar));
            if (c16945c0.f54844h != null) {
                try {
                    c16945c0.f54844h.registerOnMeasurementEventListener(bVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                }
            }
            c16945c0.m20747b(new C17098Y0(c16945c0, bVar));
        }
    }
}
