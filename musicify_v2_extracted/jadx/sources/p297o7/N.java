package p297o7;

import Nj.C1699g;
import Nj.H;
import Qj.o0;
import android.os.Handler;
import android.os.Looper;
import p413u3.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f66901a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o0 f66903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f66904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f66905e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f66902b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K f66906f = new Runnable() { // from class: o7.K
        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            N n10 = this.f66897a;
            if (jCurrentTimeMillis > n10.f66904d + 500) {
                a aVar = n10.f66901a;
                if (H.g(aVar)) {
                    C1699g.c(aVar, null, null, new M(n10, null), 3);
                }
            }
        }
    };

    /* JADX WARN: Type inference failed for: r2v2, types: [o7.K] */
    public N(a aVar) {
        this.f66901a = aVar;
    }
}
