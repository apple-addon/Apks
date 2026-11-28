package p835qg;

import android.annotation.SuppressLint;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p399T1.AbstractC6264b;

/* JADX INFO: renamed from: qg.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public final class ScheduledFutureC22821j<V> extends AbstractC6264b<V> implements ScheduledFuture<V> {

    /* JADX INFO: renamed from: h */
    public final ScheduledFuture<?> f76074h;

    /* JADX INFO: renamed from: qg.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: renamed from: qg.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        ScheduledFuture mo29130a(a aVar);
    }

    public ScheduledFutureC22821j(b<V> bVar) {
        this.f76074h = bVar.mo29130a(new a());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f76074h.compareTo(delayed);
    }

    @Override // p399T1.AbstractC6264b
    /* JADX INFO: renamed from: e */
    public final void mo8593e() {
        ScheduledFuture<?> scheduledFuture = this.f76074h;
        Object obj = this.f21024a;
        scheduledFuture.cancel((obj instanceof AbstractC6264b.b) && ((AbstractC6264b.b) obj).f21029a);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f76074h.getDelay(timeUnit);
    }
}
