package Le;

import android.os.RemoteException;
import java.util.HashMap;
import p245le.C5403h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f11698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f11699b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11700c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f11701d = new HashMap();

    public n(v vVar) {
        this.f11698a = vVar;
    }

    public final void a(q qVar, C5403h c5403h, Pe.j jVar) throws RemoteException {
        k kVar;
        this.f11698a.f11721a.r();
        C5403h.a aVar = c5403h.f64425c;
        if (aVar == null) {
            kVar = null;
        } else {
            synchronized (this.f11701d) {
                try {
                    k kVar2 = (k) this.f11701d.get(aVar);
                    if (kVar2 == null) {
                        kVar2 = new k(c5403h);
                    }
                    kVar = kVar2;
                    this.f11701d.put(aVar, kVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        k kVar3 = kVar;
        if (kVar3 == null) {
            return;
        }
        this.f11698a.a().A1(new s(1, qVar, null, null, kVar3, jVar));
    }

    public final void b() throws RemoteException {
        synchronized (this.f11699b) {
            try {
                for (m mVar : this.f11699b.values()) {
                    if (mVar != null) {
                        this.f11698a.a().A1(new s(2, null, mVar, null, null, null));
                    }
                }
                this.f11699b.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f11701d) {
            try {
                for (k kVar : this.f11701d.values()) {
                    if (kVar != null) {
                        this.f11698a.a().A1(new s(2, null, null, null, kVar, null));
                    }
                }
                this.f11701d.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        synchronized (this.f11700c) {
            try {
                for (l lVar : this.f11700c.values()) {
                    if (lVar != null) {
                        this.f11698a.a().U0(new z(2, null, lVar, null));
                    }
                }
                this.f11700c.clear();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
