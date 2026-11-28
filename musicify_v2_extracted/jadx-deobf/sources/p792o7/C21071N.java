package p792o7;

import android.os.Handler;
import android.os.Looper;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p355Qj.C4881o0;
import p890u3.C23408a;

/* JADX INFO: renamed from: o7.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21071N {

    /* JADX INFO: renamed from: a */
    public final C23408a f68575a;

    /* JADX INFO: renamed from: c */
    public C4881o0 f68577c;

    /* JADX INFO: renamed from: d */
    public long f68578d;

    /* JADX INFO: renamed from: e */
    public String f68579e;

    /* JADX INFO: renamed from: b */
    public final Handler f68576b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f */
    public final RunnableC21068K f68580f = new Runnable() { // from class: o7.K
        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C21071N c21071n = this.f68571a;
            if (jCurrentTimeMillis > c21071n.f68578d + 500) {
                C23408a c23408a = c21071n.f68575a;
                if (C4054H.m6148g(c23408a)) {
                    C4101g.m6221c(c23408a, null, null, new C21070M(c21071n, null), 3);
                }
            }
        }
    };

    /* JADX WARN: Type inference failed for: r2v2, types: [o7.K] */
    public C21071N(C23408a c23408a) {
        this.f68575a = c23408a;
    }
}
