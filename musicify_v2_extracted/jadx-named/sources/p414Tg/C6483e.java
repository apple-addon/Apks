package p414Tg;

import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p306Oc.C4446c;
import p352Qg.C4803n;

/* JADX INFO: renamed from: Tg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6483e {

    /* JADX INFO: renamed from: d */
    public static final long f21799d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e */
    public static final long f21800e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a */
    public final C4803n f21801a;

    /* JADX INFO: renamed from: b */
    public long f21802b;

    /* JADX INFO: renamed from: c */
    public int f21803c;

    public C6483e() {
        if (C4446c.f15117b == null) {
            Pattern pattern = C4803n.f16052c;
            C4446c.f15117b = new C4446c(3);
        }
        C4446c c4446c = C4446c.f15117b;
        if (C4803n.f16053d == null) {
            C4803n.f16053d = new C4803n(c4446c);
        }
        this.f21801a = C4803n.f16053d;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX INFO: renamed from: a */
    public final synchronized boolean m8724a() {
        boolean z10;
        if (this.f21803c != 0) {
            this.f21801a.f16054a.getClass();
            if (System.currentTimeMillis() > this.f21802b) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8725b(int i10) {
        long jMin;
        if ((i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404) {
            synchronized (this) {
                this.f21803c = 0;
            }
            return;
        }
        this.f21803c++;
        synchronized (this) {
            try {
                if (i10 == 429 || (i10 >= 500 && i10 < 600)) {
                    double dPow = Math.pow(2.0d, this.f21803c);
                    this.f21801a.getClass();
                    jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f21800e);
                } else {
                    jMin = f21799d;
                }
                this.f21801a.f16054a.getClass();
                this.f21802b = System.currentTimeMillis() + jMin;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return;
        throw th;
    }
}
