package mk;

import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f65645a;

    public e(d dVar) {
        this.f65645a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVarC;
        long jNanoTime;
        while (true) {
            d dVar = this.f65645a;
            synchronized (dVar) {
                aVarC = dVar.c();
            }
            if (aVarC == null) {
                return;
            }
            c cVar = aVarC.f65626c;
            l.d(cVar);
            d dVar2 = this.f65645a;
            boolean zIsLoggable = d.f65636i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                d.a aVar = cVar.f65629a.f65637a;
                jNanoTime = System.nanoTime();
                G.b.c(aVarC, cVar, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                d.a(dVar2, aVarC);
                try {
                    Unit unit = Unit.f62964a;
                    if (zIsLoggable) {
                        d.a aVar2 = cVar.f65629a.f65637a;
                        G.b.c(aVarC, cVar, "finished run in ".concat(G.b.k(System.nanoTime() - jNanoTime)));
                    }
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        d.a aVar3 = cVar.f65629a.f65637a;
                        G.b.c(aVarC, cVar, "failed a run in ".concat(G.b.k(System.nanoTime() - jNanoTime)));
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                dVar2.f65637a.a(this);
                throw th3;
            }
        }
    }
}
