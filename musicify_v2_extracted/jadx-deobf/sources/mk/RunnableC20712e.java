package mk;

import java.util.logging.Level;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;

/* JADX INFO: renamed from: mk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC20712e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20711d f67301a;

    public RunnableC20712e(C20711d c20711d) {
        this.f67301a = c20711d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC20708a abstractC20708aM27275c;
        long jNanoTime;
        while (true) {
            C20711d c20711d = this.f67301a;
            synchronized (c20711d) {
                abstractC20708aM27275c = c20711d.m27275c();
            }
            if (abstractC20708aM27275c == null) {
                return;
            }
            C20710c c20710c = abstractC20708aM27275c.f67282c;
            C19981l.m26522d(c20710c);
            C20711d c20711d2 = this.f67301a;
            boolean zIsLoggable = C20711d.f67292i.isLoggable(Level.FINE);
            if (zIsLoggable) {
                C20711d.a aVar = c20710c.f67285a.f67293a;
                jNanoTime = System.nanoTime();
                C1477b.m2529c(abstractC20708aM27275c, c20710c, "starting");
            } else {
                jNanoTime = -1;
            }
            try {
                C20711d.m27273a(c20711d2, abstractC20708aM27275c);
                try {
                    Unit unit = Unit.f64582a;
                    if (zIsLoggable) {
                        C20711d.a aVar2 = c20710c.f67285a.f67293a;
                        C1477b.m2529c(abstractC20708aM27275c, c20710c, "finished run in ".concat(C1477b.m2537k(System.nanoTime() - jNanoTime)));
                    }
                } catch (Throwable th2) {
                    if (zIsLoggable) {
                        C20711d.a aVar3 = c20710c.f67285a.f67293a;
                        C1477b.m2529c(abstractC20708aM27275c, c20710c, "failed a run in ".concat(C1477b.m2537k(System.nanoTime() - jNanoTime)));
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                c20711d2.f67293a.m27278a(this);
                throw th3;
            }
        }
    }
}
