package Ve;

import com.google.android.gms.internal.cast.Z;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24221a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24223c;

    public /* synthetic */ y(Z z10, N4.l lVar) {
        this.f24222b = z10;
        this.f24223c = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24221a) {
            case 0:
                z zVar = (z) this.f24223c;
                synchronized (zVar.f24225b) {
                    try {
                        g gVar = zVar.f24226c;
                        if (gVar != null) {
                            gVar.onSuccess(((k) this.f24222b).k());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                ((Z) this.f24222b).N3((N4.l) this.f24223c);
                return;
        }
    }

    public y(z zVar, k kVar) {
        this.f24222b = kVar;
        Objects.requireNonNull(zVar);
        this.f24223c = zVar;
    }
}
