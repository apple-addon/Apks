package Tg;

import Qg.n;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f21532d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f21533e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f21534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f21535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21536c;

    public e() {
        if (Oc.c.f14928b == null) {
            Pattern pattern = n.f15855c;
            Oc.c.f14928b = new Oc.c(3);
        }
        Oc.c cVar = Oc.c.f14928b;
        if (n.f15856d == null) {
            n.f15856d = new n(cVar);
        }
        this.f21534a = n.f15856d;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    public final synchronized boolean a() {
        boolean z10;
        if (this.f21536c != 0) {
            this.f21534a.f15857a.getClass();
            if (System.currentTimeMillis() > this.f21535b) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        return z10;
    }

    public final synchronized void b(int i10) {
        long jMin;
        if ((i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404) {
            synchronized (this) {
                this.f21536c = 0;
            }
            return;
        }
        this.f21536c++;
        synchronized (this) {
            try {
                if (i10 == 429 || (i10 >= 500 && i10 < 600)) {
                    double dPow = Math.pow(2.0d, this.f21536c);
                    this.f21534a.getClass();
                    jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f21533e);
                } else {
                    jMin = f21532d;
                }
                this.f21534a.f15857a.getClass();
                this.f21535b = System.currentTimeMillis() + jMin;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return;
        throw th;
    }
}
