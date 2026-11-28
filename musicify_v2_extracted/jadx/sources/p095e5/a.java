package p095e5;

import androidx.room.w;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w.f f57113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f57114b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f57115c = new AtomicBoolean(false);

    public a(w.f fVar) {
        this.f57113a = fVar;
    }

    public final boolean a() {
        synchronized (this) {
            if (this.f57115c.get()) {
                return false;
            }
            this.f57114b.incrementAndGet();
            return true;
        }
    }

    public final void b() {
        synchronized (this) {
            this.f57114b.decrementAndGet();
            if (this.f57114b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            Unit unit = Unit.f62964a;
        }
    }
}
