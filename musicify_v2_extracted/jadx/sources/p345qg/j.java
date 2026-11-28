package p345qg;

import android.annotation.SuppressLint;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"RestrictedApi"})
public final class j<V> extends T1.b<V> implements ScheduledFuture<V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledFuture<?> f74360h;

    /* JADX INFO: compiled from: MusicApp */
    public class a {
        public a() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        ScheduledFuture a(a aVar);
    }

    public j(b<V> bVar) {
        this.f74360h = bVar.a(new a());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f74360h.compareTo(delayed);
    }

    @Override // T1.b
    public final void e() {
        ScheduledFuture<?> scheduledFuture = this.f74360h;
        Object obj = this.f20761a;
        scheduledFuture.cancel((obj instanceof T1.b.C0207b) && ((T1.b.C0207b) obj).f20766a);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f74360h.getDelay(timeUnit);
    }
}
