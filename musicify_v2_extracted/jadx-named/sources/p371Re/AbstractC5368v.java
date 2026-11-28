package p371Re;

import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC17181j0;
import ne.C20856m;

/* JADX INFO: renamed from: Re.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5368v {

    /* JADX INFO: renamed from: d */
    public static volatile HandlerC17181j0 f18387d;

    /* JADX INFO: renamed from: a */
    public final InterfaceC5376w1 f18388a;

    /* JADX INFO: renamed from: b */
    public final RunnableC5390z f18389b;

    /* JADX INFO: renamed from: c */
    public volatile long f18390c;

    public AbstractC5368v(InterfaceC5376w1 interfaceC5376w1) {
        C20856m.m27427h(interfaceC5376w1);
        this.f18388a = interfaceC5376w1;
        this.f18389b = new RunnableC5390z(this, interfaceC5376w1);
    }

    /* JADX INFO: renamed from: a */
    public final void m7967a() {
        this.f18390c = 0L;
        m7969d().removeCallbacks(this.f18389b);
    }

    /* JADX INFO: renamed from: b */
    public final void m7968b(long j10) {
        m7967a();
        if (j10 >= 0) {
            this.f18390c = this.f18388a.mo7586b().m29486a();
            if (m7969d().postDelayed(this.f18389b, j10)) {
                return;
            }
            this.f18388a.mo7589j().f18224f.m7867a(Long.valueOf(j10), "Failed to schedule delayed post. time");
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo7454c();

    /* JADX INFO: renamed from: d */
    public final Handler m7969d() {
        HandlerC17181j0 handlerC17181j0;
        if (f18387d != null) {
            return f18387d;
        }
        synchronized (AbstractC5368v.class) {
            try {
                if (f18387d == null) {
                    f18387d = new HandlerC17181j0(this.f18388a.mo7585a().getMainLooper());
                }
                handlerC17181j0 = f18387d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handlerC17181j0;
    }
}
