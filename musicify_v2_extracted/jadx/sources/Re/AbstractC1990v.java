package Re;

import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC4623j0;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1990v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile HandlerC4623j0 f18152d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1997w1 f18153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RunnableC2010z f18154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f18155c;

    public AbstractC1990v(InterfaceC1997w1 interfaceC1997w1) {
        C5538m.h(interfaceC1997w1);
        this.f18153a = interfaceC1997w1;
        this.f18154b = new RunnableC2010z(this, interfaceC1997w1);
    }

    public final void a() {
        this.f18155c = 0L;
        d().removeCallbacks(this.f18154b);
    }

    public final void b(long j10) {
        a();
        if (j10 >= 0) {
            this.f18155c = this.f18153a.b().a();
            if (d().postDelayed(this.f18154b, j10)) {
                return;
            }
            this.f18153a.j().f17991f.a(Long.valueOf(j10), "Failed to schedule delayed post. time");
        }
    }

    public abstract void c();

    public final Handler d() {
        HandlerC4623j0 handlerC4623j0;
        if (f18152d != null) {
            return f18152d;
        }
        synchronized (AbstractC1990v.class) {
            try {
                if (f18152d == null) {
                    f18152d = new HandlerC4623j0(this.f18153a.a().getMainLooper());
                }
                handlerC4623j0 = f18152d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handlerC4623j0;
    }
}
